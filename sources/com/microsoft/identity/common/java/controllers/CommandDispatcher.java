package com.microsoft.identity.common.java.controllers;

import com.inmobi.commons.core.configs.CrashConfig;
import com.microsoft.identity.common.java.AuthenticationConstants;
import com.microsoft.identity.common.java.commands.BaseCommand;
import com.microsoft.identity.common.java.commands.ICommandResult;
import com.microsoft.identity.common.java.commands.InteractiveTokenCommand;
import com.microsoft.identity.common.java.commands.SilentTokenCommand;
import com.microsoft.identity.common.java.commands.parameters.BrokerInteractiveTokenCommandParameters;
import com.microsoft.identity.common.java.commands.parameters.CommandParameters;
import com.microsoft.identity.common.java.commands.parameters.SilentTokenCommandParameters;
import com.microsoft.identity.common.java.configuration.LibraryConfiguration;
import com.microsoft.identity.common.java.eststelemetry.EstsTelemetry;
import com.microsoft.identity.common.java.exception.BaseException;
import com.microsoft.identity.common.java.exception.ClientException;
import com.microsoft.identity.common.java.exception.ErrorStrings;
import com.microsoft.identity.common.java.exception.UserCancelException;
import com.microsoft.identity.common.java.logging.DiagnosticContext;
import com.microsoft.identity.common.java.logging.Logger;
import com.microsoft.identity.common.java.logging.RequestContext;
import com.microsoft.identity.common.java.marker.CodeMarkerManager;
import com.microsoft.identity.common.java.marker.PerfConstants;
import com.microsoft.identity.common.java.opentelemetry.OtelContextExtension;
import com.microsoft.identity.common.java.request.SdkType;
import com.microsoft.identity.common.java.result.AcquireTokenResult;
import com.microsoft.identity.common.java.result.FinalizableResultFuture;
import com.microsoft.identity.common.java.result.ILocalAuthenticationResult;
import com.microsoft.identity.common.java.result.LocalAuthenticationResult;
import com.microsoft.identity.common.java.result.VoidResult;
import com.microsoft.identity.common.java.telemetry.Telemetry;
import com.microsoft.identity.common.java.util.BiConsumer;
import com.microsoft.identity.common.java.util.IPlatformUtil;
import com.microsoft.identity.common.java.util.ObjectMapper;
import com.microsoft.identity.common.java.util.StringUtil;
import com.microsoft.identity.common.java.util.ported.LocalBroadcaster;
import com.microsoft.identity.common.java.util.ported.PropertyBag;
import java.io.PrintStream;
import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class CommandDispatcher {
    private static final int SILENT_REQUEST_THREAD_POOL_SIZE = 5;
    private static final String TAG = "CommandDispatcher";
    private static ExecutorService sInteractiveExecutor = Executors.newSingleThreadExecutor();
    private static ExecutorService sSilentExecutor = Executors.newFixedThreadPool(5);
    private static final Object sLock = new Object();
    private static InteractiveTokenCommand sCommand = null;
    private static final CommandResultCache sCommandResultCache = new CommandResultCache();
    private static final Object mapAccessLock = new Object();
    private static ConcurrentMap<BaseCommand, FinalizableResultFuture<CommandResult>> sExecutingCommandMap = new ConcurrentHashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.java.controllers.CommandDispatcher$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ CodeMarkerManager val$codeMarkerManager;
        final /* synthetic */ BaseCommand val$command;
        final /* synthetic */ CommandParameters val$commandParameters;
        final /* synthetic */ String val$correlationId;
        final /* synthetic */ FinalizableResultFuture val$finalFuture;

        AnonymousClass1(CodeMarkerManager codeMarkerManager, String str, CommandParameters commandParameters, BaseCommand baseCommand, FinalizableResultFuture finalizableResultFuture) {
            this.val$codeMarkerManager = codeMarkerManager;
            this.val$correlationId = str;
            this.val$commandParameters = commandParameters;
            this.val$command = baseCommand;
            this.val$finalFuture = finalizableResultFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            SdkType sdkType;
            this.val$codeMarkerManager.markCode(PerfConstants.CodeMarkerConstants.ACQUIRE_TOKEN_SILENT_EXECUTOR_START);
            try {
                String str = this.val$correlationId;
                if (this.val$commandParameters.getSdkType() == null) {
                    sdkType = SdkType.UNKNOWN;
                } else {
                    sdkType = this.val$commandParameters.getSdkType();
                }
                CommandDispatcher.initializeDiagnosticContext(str, sdkType.getProductName(), this.val$commandParameters.getSdkVersion());
                CommandDispatcher.initTelemetryForCommand(this.val$command);
                EstsTelemetry.getInstance().emitApiId(this.val$command.getPublicApiId());
                if (this.val$command.getParameters() instanceof SilentTokenCommandParameters) {
                    EstsTelemetry.getInstance().emitForceRefresh(((SilentTokenCommandParameters) this.val$command.getParameters()).isForceRefresh());
                }
                this.val$codeMarkerManager.markCode(PerfConstants.CodeMarkerConstants.ACQUIRE_TOKEN_SILENT_COMMAND_EXECUTION_START);
                CommandResult executeCommand = CommandDispatcher.executeCommand(this.val$command);
                this.val$codeMarkerManager.markCode(PerfConstants.CodeMarkerConstants.ACQUIRE_TOKEN_SILENT_COMMAND_EXECUTION_END);
                Logger.info(CommandDispatcher.TAG + ":submitSilent", "Completed silent request as owner for correlation id : **" + this.val$correlationId + ", with the status : " + executeCommand.getStatus().getLogStatus() + " is cacheable : " + this.val$command.isEligibleForCaching());
                EstsTelemetry.getInstance().flush(this.val$command, executeCommand);
                this.val$finalFuture.setResult(executeCommand);
                synchronized (CommandDispatcher.mapAccessLock) {
                    if (this.val$command.isEligibleForCaching() && ((FinalizableResultFuture) CommandDispatcher.sExecutingCommandMap.remove(this.val$command)) == null) {
                        Logger.error(CommandDispatcher.TAG, "The command in the map has mutated " + this.val$command.getClass().getCanonicalName() + " the calling application was " + this.val$command.getParameters().getApplicationName(), null);
                        CommandDispatcher.cleanMap(this.val$command);
                    }
                    this.val$finalFuture.setCleanedUp();
                }
            } catch (Throwable th2) {
                try {
                    Logger.info(CommandDispatcher.TAG + ":submitSilent", "Request encountered an exception with correlation id : **" + this.val$correlationId);
                    this.val$finalFuture.setException(new ExecutionException(th2));
                    synchronized (CommandDispatcher.mapAccessLock) {
                        if (this.val$command.isEligibleForCaching() && ((FinalizableResultFuture) CommandDispatcher.sExecutingCommandMap.remove(this.val$command)) == null) {
                            Logger.error(CommandDispatcher.TAG, "The command in the map has mutated " + this.val$command.getClass().getCanonicalName() + " the calling application was " + this.val$command.getParameters().getApplicationName(), null);
                            CommandDispatcher.cleanMap(this.val$command);
                        }
                        this.val$finalFuture.setCleanedUp();
                    }
                } catch (Throwable th3) {
                    synchronized (CommandDispatcher.mapAccessLock) {
                        if (this.val$command.isEligibleForCaching() && ((FinalizableResultFuture) CommandDispatcher.sExecutingCommandMap.remove(this.val$command)) == null) {
                            Logger.error(CommandDispatcher.TAG, "The command in the map has mutated " + this.val$command.getClass().getCanonicalName() + " the calling application was " + this.val$command.getParameters().getApplicationName(), null);
                            CommandDispatcher.cleanMap(this.val$command);
                        }
                        this.val$finalFuture.setCleanedUp();
                        DiagnosticContext.INSTANCE.clear();
                        throw th3;
                    }
                }
            }
            DiagnosticContext.INSTANCE.clear();
            this.val$codeMarkerManager.markCode(PerfConstants.CodeMarkerConstants.ACQUIRE_TOKEN_SILENT_FUTURE_OBJECT_CREATION_END);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.java.controllers.CommandDispatcher$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ BaseCommand val$command;
        final /* synthetic */ CommandParameters val$commandParameters;
        final /* synthetic */ String val$correlationId;
        final /* synthetic */ FinalizableResultFuture val$finalFuture;

        AnonymousClass2(String str, CommandParameters commandParameters, BaseCommand baseCommand, FinalizableResultFuture finalizableResultFuture) {
            this.val$correlationId = str;
            this.val$commandParameters = commandParameters;
            this.val$command = baseCommand;
            this.val$finalFuture = finalizableResultFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            SdkType sdkType;
            try {
                String str = this.val$correlationId;
                if (this.val$commandParameters.getSdkType() == null) {
                    sdkType = SdkType.UNKNOWN;
                } else {
                    sdkType = this.val$commandParameters.getSdkType();
                }
                CommandDispatcher.initializeDiagnosticContext(str, sdkType.getProductName(), this.val$commandParameters.getSdkVersion());
                EstsTelemetry.getInstance().initTelemetryForCommand(this.val$command);
                EstsTelemetry.getInstance().emitApiId(this.val$command.getPublicApiId());
                CommandResult executeCommand = CommandDispatcher.executeCommand(this.val$command);
                Logger.info(CommandDispatcher.TAG + ":submit", "Completed as owner for correlation id : **" + this.val$correlationId + CommandDispatcher.statusMsg(executeCommand.getStatus().getLogStatus()) + " is cacheable : " + this.val$command.isEligibleForCaching());
                EstsTelemetry.getInstance().flush(this.val$command, executeCommand);
                this.val$finalFuture.setResult(executeCommand);
            } finally {
                try {
                } finally {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.java.controllers.CommandDispatcher$3  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass3 implements BiConsumer<CommandResult, Throwable> {
        final /* synthetic */ BaseCommand val$command;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.microsoft.identity.common.java.controllers.CommandDispatcher$3$1  reason: invalid class name */
        /* loaded from: classes4.dex */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ Throwable val$throwable;

            AnonymousClass1(Throwable th2) {
                this.val$throwable = th2;
            }

            @Override // java.lang.Runnable
            public void run() {
                CommandDispatcher.commandCallBackOnError(AnonymousClass3.this.val$command, this.val$throwable);
            }
        }

        AnonymousClass3(BaseCommand baseCommand) {
            this.val$command = baseCommand;
        }

        @Override // com.microsoft.identity.common.java.util.BiConsumer
        public void accept(CommandResult commandResult, Throwable th2) {
            if (th2 != null) {
                Logger.info(CommandDispatcher.TAG + ":getCommandResultConsumer", "Request encountered an exception (this maybe a duplicate request which caries the exception encountered by the original request)");
                this.val$command.getParameters().getPlatformComponents().getPlatformUtil().postCommandResult(new AnonymousClass1(th2));
                return;
            }
            if (!StringUtil.isNullOrEmpty(commandResult.getCorrelationId()) && !this.val$command.getParameters().getCorrelationId().equals(commandResult.getCorrelationId())) {
                Logger.info(CommandDispatcher.TAG + ":getCommandResultConsumer", "Completed duplicate request with correlation id : **" + this.val$command.getParameters().getCorrelationId() + ", having the same result as : " + commandResult.getCorrelationId() + ", with the status : " + commandResult.getStatus().getLogStatus());
            }
            CommandDispatcher.returnCommandResult(this.val$command, commandResult);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.java.controllers.CommandDispatcher$4  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass4 implements Runnable {
        final /* synthetic */ BaseCommand val$command;
        final /* synthetic */ CommandResult val$result;

        AnonymousClass4(CommandResult commandResult, BaseCommand baseCommand) {
            this.val$result = commandResult;
            this.val$command = baseCommand;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10 = AnonymousClass6.$SwitchMap$com$microsoft$identity$common$java$commands$ICommandResult$ResultStatus[this.val$result.getStatus().ordinal()];
            if (i10 == 1) {
                CommandDispatcher.commandCallbackOnError(this.val$command, this.val$result);
            } else if (i10 == 2) {
                CommandDispatcher.commandCallbackOnTaskCompleted(this.val$command, this.val$result);
            } else if (i10 == 3) {
                this.val$command.getCallback().onCancel();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.java.controllers.CommandDispatcher$5  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass5 implements Runnable {
        final /* synthetic */ InteractiveTokenCommand val$command;

        /* renamed from: com.microsoft.identity.common.java.controllers.CommandDispatcher$5$1  reason: invalid class name */
        /* loaded from: classes4.dex */
        class AnonymousClass1 implements LocalBroadcaster.IReceiverCallback {
            AnonymousClass1() {
            }

            @Override // com.microsoft.identity.common.java.util.ported.LocalBroadcaster.IReceiverCallback
            public void onReceive(@NonNull PropertyBag propertyBag) {
                if (propertyBag != null) {
                    CommandDispatcher.completeInteractive(propertyBag);
                    return;
                }
                throw new NullPointerException("dataBag is marked non-null but is null");
            }
        }

        AnonymousClass5(InteractiveTokenCommand interactiveTokenCommand) {
            this.val$command = interactiveTokenCommand;
        }

        @Override // java.lang.Runnable
        public void run() {
            SdkType sdkType;
            CommandParameters parameters = this.val$command.getParameters();
            String correlationId = parameters.getCorrelationId();
            if (parameters.getSdkType() == null) {
                sdkType = SdkType.UNKNOWN;
            } else {
                sdkType = parameters.getSdkType();
            }
            String initializeDiagnosticContext = CommandDispatcher.initializeDiagnosticContext(correlationId, sdkType.getProductName(), parameters.getSdkVersion());
            try {
                parameters.setCorrelationId(initializeDiagnosticContext);
                CommandDispatcher.logParameters(CommandDispatcher.TAG + ":beginInteractive", initializeDiagnosticContext, parameters, this.val$command.getPublicApiId());
                CommandDispatcher.initTelemetryForCommand(this.val$command);
                EstsTelemetry.getInstance().emitApiId(this.val$command.getPublicApiId());
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                LocalBroadcaster localBroadcaster = LocalBroadcaster.INSTANCE;
                localBroadcaster.registerCallback(AuthenticationConstants.LocalBroadcasterAliases.RETURN_AUTHORIZATION_REQUEST_RESULT, anonymousClass1);
                InteractiveTokenCommand unused = CommandDispatcher.sCommand = this.val$command;
                CommandResult executeCommand = CommandDispatcher.executeCommand(this.val$command);
                InteractiveTokenCommand unused2 = CommandDispatcher.sCommand = null;
                localBroadcaster.unregisterCallback(AuthenticationConstants.LocalBroadcasterAliases.RETURN_AUTHORIZATION_REQUEST_RESULT);
                Logger.info(CommandDispatcher.TAG + ":beginInteractive", "Completed interactive request for correlation id : **" + initializeDiagnosticContext + CommandDispatcher.statusMsg(executeCommand.getStatus().getLogStatus()));
                EstsTelemetry.getInstance().flush(this.val$command, executeCommand);
                CommandDispatcher.returnCommandResult(this.val$command, executeCommand);
            } finally {
                DiagnosticContext.INSTANCE.clear();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.java.controllers.CommandDispatcher$6  reason: invalid class name */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class AnonymousClass6 {
        static final /* synthetic */ int[] $SwitchMap$com$microsoft$identity$common$java$commands$ICommandResult$ResultStatus;

        static {
            int[] iArr = new int[ICommandResult.ResultStatus.values().length];
            $SwitchMap$com$microsoft$identity$common$java$commands$ICommandResult$ResultStatus = iArr;
            try {
                iArr[ICommandResult.ResultStatus.ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$microsoft$identity$common$java$commands$ICommandResult$ResultStatus[ICommandResult.ResultStatus.COMPLETED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$microsoft$identity$common$java$commands$ICommandResult$ResultStatus[ICommandResult.ResultStatus.CANCEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static void beginInteractive(InteractiveTokenCommand interactiveTokenCommand) {
        synchronized (sLock) {
            if (LibraryConfiguration.getInstance().isAuthorizationInCurrentTask() || (interactiveTokenCommand.getParameters() instanceof BrokerInteractiveTokenCommandParameters)) {
                LocalBroadcaster localBroadcaster = LocalBroadcaster.INSTANCE;
                if (localBroadcaster.hasReceivers(AuthenticationConstants.LocalBroadcasterAliases.CANCEL_AUTHORIZATION_REQUEST)) {
                    localBroadcaster.broadcast(AuthenticationConstants.LocalBroadcasterAliases.CANCEL_AUTHORIZATION_REQUEST, new PropertyBag());
                } else if (localBroadcaster.hasReceivers(AuthenticationConstants.LocalBroadcasterAliases.RETURN_AUTHORIZATION_REQUEST_RESULT)) {
                    StringBuilder sb2 = new StringBuilder();
                    String str = TAG;
                    sb2.append(str);
                    sb2.append(":beginInteractive");
                    Logger.info(sb2.toString(), "The previous interactive request was queued but never got processed and is blocking the interactive thread. Restarting the interactive executor service to enable processing interactive requests again.");
                    List<Runnable> shutdownNow = sInteractiveExecutor.shutdownNow();
                    sInteractiveExecutor = Executors.newSingleThreadExecutor();
                    Logger.info(str + ":beginInteractive", "Cancelled execution of " + shutdownNow.size() + " interactive requests.");
                }
            }
            sInteractiveExecutor.execute(OtelContextExtension.wrap(new AnonymousClass5(interactiveTokenCommand)));
        }
    }

    private static void cacheCommandResult(BaseCommand baseCommand, CommandResult commandResult) {
        if (baseCommand.isEligibleForCaching() && eligibleToCache(commandResult)) {
            sCommandResultCache.put(baseCommand, commandResult);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void cleanMap(BaseCommand baseCommand) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (Map.Entry<BaseCommand, FinalizableResultFuture<CommandResult>> entry : sExecutingCommandMap.entrySet()) {
            if (baseCommand != entry.getKey()) {
                concurrentHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        sExecutingCommandMap = concurrentHashMap;
    }

    public static void clearCommandCache() {
        sCommandResultCache.clear();
    }

    public static void clearState() {
        synchronized (mapAccessLock) {
            sExecutingCommandMap.clear();
        }
        sSilentExecutor.shutdownNow();
        sInteractiveExecutor.shutdownNow();
        Field declaredField = CommandDispatcher.class.getDeclaredField("sSilentExecutor");
        declaredField.setAccessible(true);
        declaredField.set(null, Executors.newFixedThreadPool(5));
        declaredField.setAccessible(false);
        Field declaredField2 = CommandDispatcher.class.getDeclaredField("sInteractiveExecutor");
        declaredField2.setAccessible(true);
        declaredField2.set(null, Executors.newSingleThreadExecutor());
        declaredField2.setAccessible(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void commandCallBackOnError(@NonNull BaseCommand baseCommand, Throwable th2) {
        if (baseCommand != null) {
            baseCommand.getCallback().onError(ExceptionAdapter.baseExceptionFromException(th2));
            return;
        }
        throw new NullPointerException("command is marked non-null but is null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void commandCallbackOnError(BaseCommand baseCommand, CommandResult commandResult) {
        baseCommand.getCallback().onError(ExceptionAdapter.baseExceptionFromException((Throwable) commandResult.getResult()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void commandCallbackOnTaskCompleted(BaseCommand baseCommand, CommandResult commandResult) {
        baseCommand.getCallback().onTaskCompleted(commandResult.getResult());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void completeInteractive(PropertyBag propertyBag) {
        int intValue = ((Integer) propertyBag.getOrDefault(AuthenticationConstants.LocalBroadcasterFields.REQUEST_CODE, -1)).intValue();
        int intValue2 = ((Integer) propertyBag.getOrDefault(AuthenticationConstants.LocalBroadcasterFields.RESULT_CODE, -1)).intValue();
        InteractiveTokenCommand interactiveTokenCommand = sCommand;
        if (interactiveTokenCommand != null) {
            interactiveTokenCommand.onFinishAuthorizationSession(intValue, intValue2, propertyBag);
            return;
        }
        Logger.warn(TAG + ":completeInteractive", "sCommand is null, No interactive call in progress to complete.");
    }

    private static boolean eligibleToCache(@NonNull CommandResult commandResult) {
        if (commandResult != null) {
            int i10 = AnonymousClass6.$SwitchMap$com$microsoft$identity$common$java$commands$ICommandResult$ResultStatus[commandResult.getStatus().ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    return true;
                }
                return false;
            } else if (commandResult.getResult() instanceof BaseException) {
                return ((BaseException) commandResult.getResult()).isCacheable();
            } else {
                Logger.warn(TAG + ":eligibleToCache", "Get status ERROR, but result is not a BaseException");
                return true;
            }
        }
        throw new NullPointerException("commandResult is marked non-null but is null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static CommandResult executeCommand(BaseCommand baseCommand) {
        BaseException baseExceptionFromException;
        Object obj;
        CommandResult<Void> commandResult;
        BaseException baseException = null;
        try {
            obj = baseCommand.execute();
        } catch (Exception e10) {
            if (e10 instanceof BaseException) {
                baseExceptionFromException = (BaseException) e10;
            } else {
                baseExceptionFromException = ExceptionAdapter.baseExceptionFromException(e10);
            }
            BaseException baseException2 = baseExceptionFromException;
            obj = null;
            baseException = baseException2;
        }
        String correlationId = baseCommand.getParameters().getCorrelationId();
        if (baseException != null) {
            if (baseException instanceof UserCancelException) {
                commandResult = CommandResult.ofNull(ICommandResult.ResultStatus.CANCEL, correlationId);
            } else {
                commandResult = CommandResult.of(ICommandResult.ResultStatus.ERROR, baseException, correlationId);
            }
        } else if (obj != null && (obj instanceof AcquireTokenResult)) {
            commandResult = getCommandResultFromTokenResult((AcquireTokenResult) obj, baseCommand.getParameters());
        } else if (obj instanceof VoidResult) {
            commandResult = new CommandResult<>(ICommandResult.ResultStatus.VOID, obj, baseCommand.getParameters().getCorrelationId());
        } else if (obj == null) {
            commandResult = CommandResult.ofNull(ICommandResult.ResultStatus.COMPLETED, correlationId);
        } else {
            commandResult = new CommandResult<>(ICommandResult.ResultStatus.COMPLETED, obj, correlationId);
        }
        setCorrelationIdOnResult(commandResult, correlationId);
        setTelemetryOnResultAndFlush(commandResult, correlationId);
        return commandResult;
    }

    public static int getCachedResultCount() {
        return sCommandResultCache.getSize();
    }

    private static BiConsumer<CommandResult, Throwable> getCommandResultConsumer(@NonNull BaseCommand baseCommand) {
        if (baseCommand != null) {
            return new AnonymousClass3(baseCommand);
        }
        throw new NullPointerException("command is marked non-null but is null");
    }

    private static CommandResult getCommandResultFromTokenResult(@NonNull AcquireTokenResult acquireTokenResult, @NonNull CommandParameters commandParameters) {
        if (acquireTokenResult != null) {
            if (commandParameters != null) {
                if (acquireTokenResult.getSucceeded().booleanValue()) {
                    return new CommandResult(ICommandResult.ResultStatus.COMPLETED, acquireTokenResult.getLocalAuthenticationResult(), commandParameters.getCorrelationId());
                }
                BaseException exceptionFromAcquireTokenResult = ExceptionAdapter.exceptionFromAcquireTokenResult(acquireTokenResult, commandParameters);
                if (exceptionFromAcquireTokenResult instanceof UserCancelException) {
                    return CommandResult.ofNull(ICommandResult.ResultStatus.CANCEL, commandParameters.getCorrelationId());
                }
                return new CommandResult(ICommandResult.ResultStatus.ERROR, exceptionFromAcquireTokenResult, commandParameters.getCorrelationId());
            }
            throw new NullPointerException("commandParameters is marked non-null but is null");
        }
        throw new NullPointerException("result is marked non-null but is null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void initTelemetryForCommand(@NonNull BaseCommand<?> baseCommand) {
        if (baseCommand != null) {
            EstsTelemetry.getInstance().setUp(baseCommand.getParameters().getPlatformComponents());
            EstsTelemetry.getInstance().initTelemetryForCommand(baseCommand);
            return;
        }
        throw new NullPointerException("command is marked non-null but is null");
    }

    public static String initializeDiagnosticContext(String str, String str2, String str3) {
        if (StringUtil.isNullOrEmpty(str)) {
            str = UUID.randomUUID().toString();
        }
        RequestContext requestContext = new RequestContext();
        requestContext.put("correlation_id", str);
        requestContext.put("x-client-SKU", str2);
        requestContext.put("x-client-Ver", str3);
        DiagnosticContext.INSTANCE.setRequestContext(requestContext);
        Logger.verbose(TAG + ":initializeDiagnosticContext", "Initialized new DiagnosticContext");
        return str;
    }

    public static boolean isCommandOutstanding(BaseCommand baseCommand) {
        synchronized (mapAccessLock) {
            for (Map.Entry<BaseCommand, FinalizableResultFuture<CommandResult>> entry : sExecutingCommandMap.entrySet()) {
                if (entry.getKey() == baseCommand) {
                    PrintStream printStream = System.out;
                    printStream.println("Command out there " + baseCommand);
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void logParameters(@NonNull String str, @NonNull String str2, @NonNull Object obj, String str3) {
        if (str != null) {
            if (str2 != null) {
                if (obj != null) {
                    String str4 = str + ":" + obj.getClass().getSimpleName();
                    Logger.info(str4, "Starting request with request context: " + DiagnosticContext.INSTANCE.getRequestContext().toJsonString() + ", with PublicApiId: " + str3);
                    if (Logger.isAllowPii()) {
                        Logger.infoPII(str4, ObjectMapper.serializeObjectToJsonString(obj));
                        return;
                    } else {
                        Logger.info(str4, ObjectMapper.serializeExposedFieldsOfObjectToJsonString(obj));
                        return;
                    }
                }
                throw new NullPointerException("parameters is marked non-null but is null");
            }
            throw new NullPointerException("correlationId is marked non-null but is null");
        }
        throw new NullPointerException("tag is marked non-null but is null");
    }

    public static int outstandingCommands() {
        int size;
        synchronized (mapAccessLock) {
            size = sExecutingCommandMap.size();
        }
        return size;
    }

    public static void resetSilentRequestExecutor() {
        Logger.info(TAG + ":resetSilentRequestExecutor", "Resetting silent Executor");
        sSilentExecutor = Executors.newFixedThreadPool(5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void returnCommandResult(@NonNull BaseCommand baseCommand, @NonNull CommandResult commandResult) {
        if (baseCommand != null) {
            if (commandResult != null) {
                IPlatformUtil platformUtil = baseCommand.getParameters().getPlatformComponents().getPlatformUtil();
                platformUtil.onReturnCommandResult(baseCommand);
                platformUtil.postCommandResult(new AnonymousClass4(commandResult, baseCommand));
                return;
            }
            throw new NullPointerException("result is marked non-null but is null");
        }
        throw new NullPointerException("command is marked non-null but is null");
    }

    private static void setCorrelationIdOnResult(@NonNull CommandResult commandResult, @NonNull String str) {
        if (commandResult != null) {
            if (str != null) {
                if (commandResult.getResult() != null && (commandResult.getResult() instanceof LocalAuthenticationResult)) {
                    ((LocalAuthenticationResult) commandResult.getResult()).setCorrelationId(str);
                    return;
                }
                return;
            }
            throw new NullPointerException("correlationId is marked non-null but is null");
        }
        throw new NullPointerException("commandResult is marked non-null but is null");
    }

    private static void setTelemetryOnResultAndFlush(@NonNull CommandResult commandResult, @NonNull String str) {
        if (commandResult != null) {
            if (str != null) {
                List<Map<String, String>> map = Telemetry.getInstance().getMap(str);
                commandResult.setTelemetryMap(map);
                if (commandResult.getResult() instanceof LocalAuthenticationResult) {
                    ((LocalAuthenticationResult) commandResult.getResult()).setTelemetry(map);
                } else if (commandResult.getResult() instanceof BaseException) {
                    ((BaseException) commandResult.getResult()).setTelemetry(map);
                } else if (commandResult.getResult() != null) {
                    Logger.verbose(TAG + ":setTelemetryOnResult", "Not setting telemetry on result as result type is " + commandResult.getResult().getClass().getCanonicalName() + " and doesn't support telemetry at this time.");
                }
                Telemetry.getInstance().flush(str);
                return;
            }
            throw new NullPointerException("correlationId is marked non-null but is null");
        }
        throw new NullPointerException("commandResult is marked non-null but is null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String statusMsg(String str) {
        return ", with the status : " + str;
    }

    public static void stopSilentRequestExecutor() {
        String str = TAG + ":stopSilentRequestExecutor";
        Logger.info(str, "shutting down..");
        sSilentExecutor.shutdown();
        try {
            if (!sSilentExecutor.awaitTermination(1000L, TimeUnit.MILLISECONDS)) {
                Logger.warn(str, "terminating now");
                sSilentExecutor.shutdownNow();
            }
        } catch (InterruptedException unused) {
            Logger.warn(str, "terminating again");
            sSilentExecutor.shutdownNow();
        }
    }

    public static ILocalAuthenticationResult submitAcquireTokenSilentSync(@NonNull SilentTokenCommand silentTokenCommand) {
        if (silentTokenCommand != null) {
            try {
                CommandResult commandResult = submitSilentReturningFuture(silentTokenCommand).get(CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL, TimeUnit.MILLISECONDS);
                if (commandResult.getStatus() == ICommandResult.ResultStatus.COMPLETED) {
                    return (ILocalAuthenticationResult) commandResult.getResult();
                }
                if (commandResult.getStatus() != ICommandResult.ResultStatus.ERROR) {
                    if (commandResult.getStatus() == ICommandResult.ResultStatus.CANCEL) {
                        throw new UserCancelException(ErrorStrings.USER_CANCELLED, "Request cancelled by user");
                    }
                    throw new ClientException("unknown_error", "Unexpected CommandResult status");
                }
                throw ExceptionAdapter.baseExceptionFromException((Throwable) commandResult.getResult());
            } catch (InterruptedException | ExecutionException | TimeoutException e10) {
                throw ExceptionAdapter.baseExceptionFromException(e10);
            }
        }
        throw new NullPointerException("command is marked non-null but is null");
    }

    public static void submitAndForget(@NonNull BaseCommand baseCommand) {
        if (baseCommand != null) {
            submitAndForgetReturningFuture(baseCommand);
            return;
        }
        throw new NullPointerException("command is marked non-null but is null");
    }

    public static FinalizableResultFuture<CommandResult> submitAndForgetReturningFuture(@NonNull BaseCommand baseCommand) {
        String productName;
        FinalizableResultFuture<CommandResult> finalizableResultFuture;
        if (baseCommand != null) {
            CommandParameters parameters = baseCommand.getParameters();
            String correlationId = parameters.getCorrelationId();
            if (parameters.getSdkType() == null) {
                productName = SdkType.UNKNOWN.getProductName();
            } else {
                productName = parameters.getSdkType().getProductName();
            }
            String initializeDiagnosticContext = initializeDiagnosticContext(correlationId, productName, parameters.getSdkVersion());
            parameters.setCorrelationId(initializeDiagnosticContext);
            StringBuilder sb2 = new StringBuilder();
            String str = TAG;
            sb2.append(str);
            sb2.append(":submit");
            logParameters(sb2.toString(), initializeDiagnosticContext, parameters, baseCommand.getPublicApiId());
            Logger.info(str, "RefreshOnCommand with CorrelationId: " + initializeDiagnosticContext);
            synchronized (mapAccessLock) {
                finalizableResultFuture = new FinalizableResultFuture<>();
                finalizableResultFuture.whenComplete(getCommandResultConsumer(baseCommand));
                sSilentExecutor.execute(OtelContextExtension.wrap(new AnonymousClass2(initializeDiagnosticContext, parameters, baseCommand, finalizableResultFuture)));
            }
            return finalizableResultFuture;
        }
        throw new NullPointerException("command is marked non-null but is null");
    }

    public static void submitSilent(@NonNull BaseCommand baseCommand) {
        if (baseCommand != null) {
            submitSilentReturningFuture(baseCommand);
            return;
        }
        throw new NullPointerException("command is marked non-null but is null");
    }

    public static FinalizableResultFuture<CommandResult> submitSilentReturningFuture(@NonNull BaseCommand baseCommand) {
        String productName;
        FinalizableResultFuture<CommandResult> finalizableResultFuture;
        if (baseCommand != null) {
            CodeMarkerManager codeMarkerManager = CodeMarkerManager.getInstance();
            codeMarkerManager.markCode(PerfConstants.CodeMarkerConstants.ACQUIRE_TOKEN_SILENT_START);
            CommandParameters parameters = baseCommand.getParameters();
            String correlationId = parameters.getCorrelationId();
            if (parameters.getSdkType() == null) {
                productName = SdkType.UNKNOWN.getProductName();
            } else {
                productName = parameters.getSdkType().getProductName();
            }
            String initializeDiagnosticContext = initializeDiagnosticContext(correlationId, productName, parameters.getSdkVersion());
            parameters.setCorrelationId(initializeDiagnosticContext);
            logParameters(TAG + ":submitSilent", initializeDiagnosticContext, parameters, baseCommand.getPublicApiId());
            synchronized (mapAccessLock) {
                if (baseCommand.isEligibleForCaching()) {
                    FinalizableResultFuture<CommandResult> finalizableResultFuture2 = sExecutingCommandMap.get(baseCommand);
                    if (finalizableResultFuture2 == null) {
                        finalizableResultFuture = new FinalizableResultFuture<>();
                        FinalizableResultFuture<CommandResult> putIfAbsent = sExecutingCommandMap.putIfAbsent(baseCommand, finalizableResultFuture);
                        if (putIfAbsent == null) {
                            finalizableResultFuture.whenComplete(getCommandResultConsumer(baseCommand));
                        } else {
                            putIfAbsent.whenComplete(getCommandResultConsumer(baseCommand));
                            return putIfAbsent;
                        }
                    } else {
                        finalizableResultFuture2.whenComplete(getCommandResultConsumer(baseCommand));
                        return finalizableResultFuture2;
                    }
                } else {
                    finalizableResultFuture = new FinalizableResultFuture<>();
                    finalizableResultFuture.whenComplete(getCommandResultConsumer(baseCommand));
                }
                FinalizableResultFuture<CommandResult> finalizableResultFuture3 = finalizableResultFuture;
                sSilentExecutor.execute(OtelContextExtension.wrap(new AnonymousClass1(codeMarkerManager, initializeDiagnosticContext, parameters, baseCommand, finalizableResultFuture3)));
                return finalizableResultFuture3;
            }
        }
        throw new NullPointerException("command is marked non-null but is null");
    }
}
