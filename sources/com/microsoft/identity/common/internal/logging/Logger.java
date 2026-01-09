package com.microsoft.identity.common.internal.logging;

import com.microsoft.identity.common.java.telemetry.Telemetry;
import com.microsoft.identity.common.java.telemetry.events.DeprecatedApiUsageEvent;
import com.microsoft.identity.common.logging.Logger;
/* loaded from: classes4.dex */
public class Logger extends com.microsoft.identity.common.logging.Logger {
    private static final Logger INSTANCE = new Logger();
    private static boolean sEmitDeprecationEvent = true;
    private final com.microsoft.identity.common.logging.Logger mInstanceDelegate = com.microsoft.identity.common.logging.Logger.getInstance();

    /* renamed from: com.microsoft.identity.common.internal.logging.Logger$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 implements com.microsoft.identity.common.logging.ILoggerCallback {
        final /* synthetic */ ILoggerCallback val$externalLogger;

        AnonymousClass1(ILoggerCallback iLoggerCallback) {
            this.val$externalLogger = iLoggerCallback;
        }

        @Override // com.microsoft.identity.common.logging.ILoggerCallback
        public void log(String str, Logger.LogLevel logLevel, String str2, boolean z10) {
            this.val$externalLogger.log(str, Logger.adapt(logLevel), str2, z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.internal.logging.Logger$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$microsoft$identity$common$internal$logging$Logger$LogLevel;
        static final /* synthetic */ int[] $SwitchMap$com$microsoft$identity$common$logging$Logger$LogLevel;

        static {
            int[] iArr = new int[LogLevel.values().length];
            $SwitchMap$com$microsoft$identity$common$internal$logging$Logger$LogLevel = iArr;
            try {
                iArr[LogLevel.ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$microsoft$identity$common$internal$logging$Logger$LogLevel[LogLevel.WARN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$microsoft$identity$common$internal$logging$Logger$LogLevel[LogLevel.INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$microsoft$identity$common$internal$logging$Logger$LogLevel[LogLevel.VERBOSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[Logger.LogLevel.values().length];
            $SwitchMap$com$microsoft$identity$common$logging$Logger$LogLevel = iArr2;
            try {
                iArr2[Logger.LogLevel.ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$microsoft$identity$common$logging$Logger$LogLevel[Logger.LogLevel.WARN.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$microsoft$identity$common$logging$Logger$LogLevel[Logger.LogLevel.INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$microsoft$identity$common$logging$Logger$LogLevel[Logger.LogLevel.VERBOSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* loaded from: classes4.dex */
    public enum LogLevel {
        ERROR,
        WARN,
        INFO,
        VERBOSE
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static LogLevel adapt(Logger.LogLevel logLevel) {
        int i10 = AnonymousClass2.$SwitchMap$com$microsoft$identity$common$logging$Logger$LogLevel[logLevel.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        return LogLevel.VERBOSE;
                    }
                    throw new RuntimeException("Unknown or invalid log level");
                }
                return LogLevel.INFO;
            }
            return LogLevel.WARN;
        }
        return LogLevel.ERROR;
    }

    private static void emitDeprecationEvent() {
        if (sEmitDeprecationEvent) {
            sEmitDeprecationEvent = false;
            Telemetry.emit(new DeprecatedApiUsageEvent().putDeprecatedClassUsage(Logger.class));
        }
    }

    public static void error(String str, String str2, Throwable th2) {
        emitDeprecationEvent();
        com.microsoft.identity.common.logging.Logger.error(str, str2, th2);
    }

    public static void errorPII(String str, String str2, Throwable th2) {
        emitDeprecationEvent();
        com.microsoft.identity.common.logging.Logger.errorPII(str, str2, th2);
    }

    public static boolean getAllowLogcat() {
        emitDeprecationEvent();
        return com.microsoft.identity.common.logging.Logger.getAllowLogcat();
    }

    public static boolean getAllowPii() {
        emitDeprecationEvent();
        return com.microsoft.identity.common.logging.Logger.getAllowPii();
    }

    public static String getDiagnosticContextMetadata() {
        emitDeprecationEvent();
        return com.microsoft.identity.common.logging.Logger.getDiagnosticContextMetadata();
    }

    public static Logger getInstance() {
        emitDeprecationEvent();
        return INSTANCE;
    }

    public static void info(String str, String str2) {
        emitDeprecationEvent();
        com.microsoft.identity.common.logging.Logger.info(str, str2);
    }

    public static void infoPII(String str, String str2) {
        emitDeprecationEvent();
        com.microsoft.identity.common.logging.Logger.infoPII(str, str2);
    }

    public static void setAllowLogcat(boolean z10) {
        emitDeprecationEvent();
        com.microsoft.identity.common.logging.Logger.setAllowLogcat(z10);
    }

    public static void setAllowPii(boolean z10) {
        emitDeprecationEvent();
        com.microsoft.identity.common.logging.Logger.setAllowPii(z10);
    }

    public static void verbose(String str, String str2) {
        emitDeprecationEvent();
        com.microsoft.identity.common.logging.Logger.verbose(str, str2);
    }

    public static void verbosePII(String str, String str2) {
        emitDeprecationEvent();
        com.microsoft.identity.common.logging.Logger.verbosePII(str, str2);
    }

    public static void warn(String str, String str2) {
        emitDeprecationEvent();
        com.microsoft.identity.common.logging.Logger.warn(str, str2);
    }

    public static void warnPII(String str, String str2) {
        emitDeprecationEvent();
        com.microsoft.identity.common.logging.Logger.warnPII(str, str2);
    }

    public void setExternalLogger(ILoggerCallback iLoggerCallback) {
        emitDeprecationEvent();
        this.mInstanceDelegate.setExternalLogger(new AnonymousClass1(iLoggerCallback));
    }

    public void setLogLevel(LogLevel logLevel) {
        emitDeprecationEvent();
        this.mInstanceDelegate.setLogLevel(adapt(logLevel));
    }

    public static void error(String str, String str2, String str3, Throwable th2) {
        emitDeprecationEvent();
        com.microsoft.identity.common.logging.Logger.error(str, str2, str3, th2);
    }

    public static void errorPII(String str, String str2, String str3, Throwable th2) {
        emitDeprecationEvent();
        com.microsoft.identity.common.logging.Logger.errorPII(str, str2, str3, th2);
    }

    public static void info(String str, String str2, String str3) {
        emitDeprecationEvent();
        com.microsoft.identity.common.logging.Logger.info(str, str2, str3);
    }

    public static void infoPII(String str, String str2, String str3) {
        emitDeprecationEvent();
        com.microsoft.identity.common.logging.Logger.infoPII(str, str2, str3);
    }

    public static void verbose(String str, String str2, String str3) {
        emitDeprecationEvent();
        com.microsoft.identity.common.logging.Logger.verbose(str, str2, str3);
    }

    public static void verbosePII(String str, String str2, String str3) {
        emitDeprecationEvent();
        com.microsoft.identity.common.logging.Logger.verbosePII(str, str2, str3);
    }

    public static void warn(String str, String str2, String str3) {
        emitDeprecationEvent();
        com.microsoft.identity.common.logging.Logger.warn(str, str2, str3);
    }

    public static void warnPII(String str, String str2, String str3) {
        emitDeprecationEvent();
        com.microsoft.identity.common.logging.Logger.warnPII(str, str2, str3);
    }

    private static Logger.LogLevel adapt(LogLevel logLevel) {
        int i10 = AnonymousClass2.$SwitchMap$com$microsoft$identity$common$internal$logging$Logger$LogLevel[logLevel.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        return Logger.LogLevel.VERBOSE;
                    }
                    throw new RuntimeException("Unknown or invalid log level");
                }
                return Logger.LogLevel.INFO;
            }
            return Logger.LogLevel.WARN;
        }
        return Logger.LogLevel.ERROR;
    }
}
