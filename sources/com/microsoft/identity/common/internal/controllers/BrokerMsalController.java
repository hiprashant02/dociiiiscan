package com.microsoft.identity.common.internal.controllers;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.microsoft.identity.common.PropertyBagUtil;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import com.microsoft.identity.common.components.AndroidPlatformComponentsFactory;
import com.microsoft.identity.common.internal.broker.BrokerActivity;
import com.microsoft.identity.common.internal.broker.BrokerResult;
import com.microsoft.identity.common.internal.broker.BrokerValidator;
import com.microsoft.identity.common.internal.broker.MicrosoftAuthClient;
import com.microsoft.identity.common.internal.broker.ipc.BoundServiceStrategy;
import com.microsoft.identity.common.internal.broker.ipc.BrokerOperationBundle;
import com.microsoft.identity.common.internal.broker.ipc.ContentProviderStrategy;
import com.microsoft.identity.common.internal.broker.ipc.IIpcStrategy;
import com.microsoft.identity.common.internal.cache.HelloCache;
import com.microsoft.identity.common.internal.commands.parameters.AndroidActivityInteractiveTokenCommandParameters;
import com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor;
import com.microsoft.identity.common.internal.request.MsalBrokerRequestAdapter;
import com.microsoft.identity.common.internal.result.MsalBrokerResultAdapter;
import com.microsoft.identity.common.internal.telemetry.events.ApiEndEvent;
import com.microsoft.identity.common.internal.telemetry.events.ApiStartEvent;
import com.microsoft.identity.common.internal.util.StringUtil;
import com.microsoft.identity.common.java.AuthenticationConstants;
import com.microsoft.identity.common.java.authorities.AzureActiveDirectoryAudience;
import com.microsoft.identity.common.java.authscheme.PopAuthenticationSchemeWithClientKeyInternal;
import com.microsoft.identity.common.java.cache.ICacheRecord;
import com.microsoft.identity.common.java.cache.MsalOAuth2TokenCache;
import com.microsoft.identity.common.java.commands.AcquirePrtSsoTokenResult;
import com.microsoft.identity.common.java.commands.parameters.AcquirePrtSsoTokenCommandParameters;
import com.microsoft.identity.common.java.commands.parameters.CommandParameters;
import com.microsoft.identity.common.java.commands.parameters.DeviceCodeFlowCommandParameters;
import com.microsoft.identity.common.java.commands.parameters.GenerateShrCommandParameters;
import com.microsoft.identity.common.java.commands.parameters.InteractiveTokenCommandParameters;
import com.microsoft.identity.common.java.commands.parameters.RemoveAccountCommandParameters;
import com.microsoft.identity.common.java.commands.parameters.RopcTokenCommandParameters;
import com.microsoft.identity.common.java.commands.parameters.SilentTokenCommandParameters;
import com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters;
import com.microsoft.identity.common.java.controllers.BaseController;
import com.microsoft.identity.common.java.exception.BaseException;
import com.microsoft.identity.common.java.exception.ClientException;
import com.microsoft.identity.common.java.exception.ServiceException;
import com.microsoft.identity.common.java.interfaces.IPlatformComponents;
import com.microsoft.identity.common.java.providers.microsoft.MicrosoftRefreshToken;
import com.microsoft.identity.common.java.providers.microsoft.azureactivedirectory.ClientInfo;
import com.microsoft.identity.common.java.providers.microsoft.microsoftsts.MicrosoftStsAccount;
import com.microsoft.identity.common.java.providers.oauth2.AuthorizationResult;
import com.microsoft.identity.common.java.providers.oauth2.IDToken;
import com.microsoft.identity.common.java.result.AcquireTokenResult;
import com.microsoft.identity.common.java.result.GenerateShrResult;
import com.microsoft.identity.common.java.telemetry.Telemetry;
import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
import com.microsoft.identity.common.java.util.BrokerProtocolVersionUtil;
import com.microsoft.identity.common.java.util.ResultFuture;
import com.microsoft.identity.common.java.util.ported.LocalBroadcaster;
import com.microsoft.identity.common.java.util.ported.PropertyBag;
import com.microsoft.identity.common.logging.Logger;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class BrokerMsalController extends BaseController {
    private static final String TAG = "BrokerMsalController";
    private final String mActiveBrokerPackageName;
    private final Context mApplicationContext;
    private final BrokerOperationExecutor mBrokerOperationExecutor;
    private ResultFuture<Bundle> mBrokerResultFuture;
    private final IPlatformComponents mComponents;
    private final HelloCache mHelloCache;
    protected final MsalBrokerRequestAdapter mRequestAdapter = new MsalBrokerRequestAdapter();
    protected final MsalBrokerResultAdapter mResultAdapter = new MsalBrokerResultAdapter();

    /* renamed from: com.microsoft.identity.common.internal.controllers.BrokerMsalController$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 implements LocalBroadcaster.IReceiverCallback {
        final /* synthetic */ String val$methodTag;

        AnonymousClass1(String str) {
            this.val$methodTag = str;
        }

        @Override // com.microsoft.identity.common.java.util.ported.LocalBroadcaster.IReceiverCallback
        public void onReceive(PropertyBag propertyBag) {
            Logger.verbose(this.val$methodTag, "Received result from Broker...");
            Telemetry.emit(new ApiStartEvent().putApiId(TelemetryEventStrings.Api.BROKER_COMPLETE_ACQUIRE_TOKEN_INTERACTIVE).put(TelemetryEventStrings.Key.REQUEST_CODE, ((Integer) propertyBag.getOrDefault(AuthenticationConstants.LocalBroadcasterFields.REQUEST_CODE, -1)).toString()).put(TelemetryEventStrings.Key.RESULT_CODE, ((Integer) propertyBag.getOrDefault(AuthenticationConstants.LocalBroadcasterFields.RESULT_CODE, -1)).toString()));
            BrokerMsalController.this.mBrokerResultFuture.setResult(PropertyBagUtil.toBundle(propertyBag));
            Telemetry.emit(new ApiEndEvent().putApiId(TelemetryEventStrings.Api.BROKER_COMPLETE_ACQUIRE_TOKEN_INTERACTIVE));
            LocalBroadcaster.INSTANCE.unregisterCallback(AuthenticationConstants.LocalBroadcasterAliases.RETURN_BROKER_INTERACTIVE_ACQUIRE_TOKEN_RESULT);
        }
    }

    /* renamed from: com.microsoft.identity.common.internal.controllers.BrokerMsalController$10  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass10 implements BrokerOperationExecutor.BrokerOperation<AcquirePrtSsoTokenResult> {
        private String negotiatedBrokerProtocolVersion;
        final /* synthetic */ AcquirePrtSsoTokenCommandParameters val$parameters;

        AnonymousClass10(AcquirePrtSsoTokenCommandParameters acquirePrtSsoTokenCommandParameters) {
            this.val$parameters = acquirePrtSsoTokenCommandParameters;
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public BrokerOperationBundle getBundle() {
            return new BrokerOperationBundle(BrokerOperationBundle.Operation.MSAL_SSO_TOKEN, BrokerMsalController.this.mActiveBrokerPackageName, BrokerMsalController.this.mRequestAdapter.getRequestBundleForSsoToken(this.val$parameters, this.negotiatedBrokerProtocolVersion));
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public String getMethodName() {
            return ":getSsoToken";
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public String getTelemetryApiId() {
            return null;
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public void performPrerequisites(IIpcStrategy iIpcStrategy) {
            this.negotiatedBrokerProtocolVersion = BrokerMsalController.this.hello(iIpcStrategy, this.val$parameters.getRequiredBrokerProtocolVersion());
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public void putValueInSuccessEvent(ApiEndEvent apiEndEvent, AcquirePrtSsoTokenResult acquirePrtSsoTokenResult) {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public AcquirePrtSsoTokenResult extractResultBundle(Bundle bundle) {
            if (bundle != null) {
                return BrokerMsalController.this.mResultAdapter.getAcquirePrtSsoTokenResultFromBundle(bundle);
            }
            throw BrokerMsalController.this.mResultAdapter.getExceptionForEmptyResultBundle();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.internal.controllers.BrokerMsalController$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass2 implements BrokerOperationExecutor.BrokerOperation<Intent> {
        private String negotiatedBrokerProtocolVersion;
        final /* synthetic */ InteractiveTokenCommandParameters val$parameters;

        AnonymousClass2(InteractiveTokenCommandParameters interactiveTokenCommandParameters) {
            this.val$parameters = interactiveTokenCommandParameters;
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public BrokerOperationBundle getBundle() {
            return new BrokerOperationBundle(BrokerOperationBundle.Operation.MSAL_GET_INTENT_FOR_INTERACTIVE_REQUEST, BrokerMsalController.this.mActiveBrokerPackageName, null);
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public String getMethodName() {
            return ":getBrokerAuthorizationIntent";
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public String getTelemetryApiId() {
            return null;
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public void performPrerequisites(IIpcStrategy iIpcStrategy) {
            BrokerMsalController.this.verifyTokenParametersAreSupported(this.val$parameters);
            this.negotiatedBrokerProtocolVersion = BrokerMsalController.this.hello(iIpcStrategy, this.val$parameters.getRequiredBrokerProtocolVersion());
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public void putValueInSuccessEvent(ApiEndEvent apiEndEvent, Intent intent) {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public Intent extractResultBundle(Bundle bundle) {
            if (bundle != null) {
                Intent intentForInteractiveRequestFromResultBundle = BrokerMsalController.this.mResultAdapter.getIntentForInteractiveRequestFromResultBundle(bundle, this.negotiatedBrokerProtocolVersion);
                intentForInteractiveRequestFromResultBundle.putExtras(BrokerMsalController.this.mRequestAdapter.getRequestBundleForAcquireTokenInteractive(this.val$parameters, this.negotiatedBrokerProtocolVersion));
                return intentForInteractiveRequestFromResultBundle;
            }
            throw BrokerMsalController.this.mResultAdapter.getExceptionForEmptyResultBundle();
        }
    }

    /* renamed from: com.microsoft.identity.common.internal.controllers.BrokerMsalController$3  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass3 implements BrokerOperationExecutor.BrokerOperation<AcquireTokenResult> {
        private String negotiatedBrokerProtocolVersion;
        final /* synthetic */ SilentTokenCommandParameters val$parameters;

        AnonymousClass3(SilentTokenCommandParameters silentTokenCommandParameters) {
            this.val$parameters = silentTokenCommandParameters;
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public BrokerOperationBundle getBundle() {
            BrokerOperationBundle.Operation operation = BrokerOperationBundle.Operation.MSAL_ACQUIRE_TOKEN_SILENT;
            String str = BrokerMsalController.this.mActiveBrokerPackageName;
            BrokerMsalController brokerMsalController = BrokerMsalController.this;
            return new BrokerOperationBundle(operation, str, brokerMsalController.mRequestAdapter.getRequestBundleForAcquireTokenSilent(brokerMsalController.mApplicationContext, this.val$parameters, this.negotiatedBrokerProtocolVersion));
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public String getMethodName() {
            return ":acquireTokenSilent";
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public String getTelemetryApiId() {
            return TelemetryEventStrings.Api.BROKER_ACQUIRE_TOKEN_SILENT;
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public void performPrerequisites(IIpcStrategy iIpcStrategy) {
            BrokerMsalController.this.verifyTokenParametersAreSupported(this.val$parameters);
            this.negotiatedBrokerProtocolVersion = BrokerMsalController.this.hello(iIpcStrategy, this.val$parameters.getRequiredBrokerProtocolVersion());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public AcquireTokenResult extractResultBundle(Bundle bundle) {
            if (bundle != null) {
                return BrokerMsalController.this.mResultAdapter.getAcquireTokenResultFromResultBundle(bundle);
            }
            throw BrokerMsalController.this.mResultAdapter.getExceptionForEmptyResultBundle();
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public void putValueInSuccessEvent(ApiEndEvent apiEndEvent, AcquireTokenResult acquireTokenResult) {
            apiEndEvent.putResult(acquireTokenResult);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.internal.controllers.BrokerMsalController$4  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass4 implements BrokerOperationExecutor.BrokerOperation<List<ICacheRecord>> {
        private String negotiatedBrokerProtocolVersion;
        final /* synthetic */ CommandParameters val$parameters;

        AnonymousClass4(CommandParameters commandParameters) {
            this.val$parameters = commandParameters;
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public BrokerOperationBundle getBundle() {
            return new BrokerOperationBundle(BrokerOperationBundle.Operation.MSAL_GET_ACCOUNTS, BrokerMsalController.this.mActiveBrokerPackageName, BrokerMsalController.this.mRequestAdapter.getRequestBundleForGetAccounts(this.val$parameters, this.negotiatedBrokerProtocolVersion));
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public String getMethodName() {
            return ":getAccounts";
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public String getTelemetryApiId() {
            return TelemetryEventStrings.Api.BROKER_GET_ACCOUNTS;
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public void performPrerequisites(IIpcStrategy iIpcStrategy) {
            this.negotiatedBrokerProtocolVersion = BrokerMsalController.this.hello(iIpcStrategy, this.val$parameters.getRequiredBrokerProtocolVersion());
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public List<ICacheRecord> extractResultBundle(Bundle bundle) {
            if (bundle != null) {
                return BrokerMsalController.this.mResultAdapter.getAccountsFromResultBundle(bundle);
            }
            throw BrokerMsalController.this.mResultAdapter.getExceptionForEmptyResultBundle();
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public void putValueInSuccessEvent(ApiEndEvent apiEndEvent, List<ICacheRecord> list) {
            apiEndEvent.put(TelemetryEventStrings.Key.ACCOUNTS_NUMBER, Integer.toString(list.size()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.internal.controllers.BrokerMsalController$5  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass5 implements BrokerOperationExecutor.BrokerOperation<Boolean> {
        private String negotiatedBrokerProtocolVersion;
        final /* synthetic */ RemoveAccountCommandParameters val$parameters;

        AnonymousClass5(RemoveAccountCommandParameters removeAccountCommandParameters) {
            this.val$parameters = removeAccountCommandParameters;
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public BrokerOperationBundle getBundle() {
            return new BrokerOperationBundle(BrokerOperationBundle.Operation.MSAL_REMOVE_ACCOUNT, BrokerMsalController.this.mActiveBrokerPackageName, BrokerMsalController.this.mRequestAdapter.getRequestBundleForRemoveAccount(this.val$parameters, this.negotiatedBrokerProtocolVersion));
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public String getMethodName() {
            return ":removeAccount";
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public String getTelemetryApiId() {
            return TelemetryEventStrings.Api.BROKER_REMOVE_ACCOUNT;
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public void performPrerequisites(IIpcStrategy iIpcStrategy) {
            this.negotiatedBrokerProtocolVersion = BrokerMsalController.this.hello(iIpcStrategy, this.val$parameters.getRequiredBrokerProtocolVersion());
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public void putValueInSuccessEvent(ApiEndEvent apiEndEvent, Boolean bool) {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public Boolean extractResultBundle(Bundle bundle) {
            BrokerMsalController.this.mResultAdapter.verifyRemoveAccountResultFromBundle(bundle);
            return Boolean.TRUE;
        }
    }

    /* renamed from: com.microsoft.identity.common.internal.controllers.BrokerMsalController$6  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass6 implements BrokerOperationExecutor.BrokerOperation<Boolean> {
        AnonymousClass6() {
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public BrokerOperationBundle getBundle() {
            return new BrokerOperationBundle(BrokerOperationBundle.Operation.MSAL_GET_DEVICE_MODE, BrokerMsalController.this.mActiveBrokerPackageName, null);
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public String getMethodName() {
            return ":getDeviceMode";
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public String getTelemetryApiId() {
            return TelemetryEventStrings.Api.GET_BROKER_DEVICE_MODE;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public Boolean extractResultBundle(Bundle bundle) {
            if (bundle != null) {
                return Boolean.valueOf(BrokerMsalController.this.mResultAdapter.getDeviceModeFromResultBundle(bundle));
            }
            throw BrokerMsalController.this.mResultAdapter.getExceptionForEmptyResultBundle();
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public void putValueInSuccessEvent(ApiEndEvent apiEndEvent, Boolean bool) {
            apiEndEvent.put(TelemetryEventStrings.Key.IS_DEVICE_SHARED, Boolean.toString(bool.booleanValue()));
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public void performPrerequisites(IIpcStrategy iIpcStrategy) {
        }
    }

    /* renamed from: com.microsoft.identity.common.internal.controllers.BrokerMsalController$7  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass7 implements BrokerOperationExecutor.BrokerOperation<List<ICacheRecord>> {
        private String negotiatedBrokerProtocolVersion;
        final /* synthetic */ CommandParameters val$parameters;

        AnonymousClass7(CommandParameters commandParameters) {
            this.val$parameters = commandParameters;
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public BrokerOperationBundle getBundle() {
            return new BrokerOperationBundle(BrokerOperationBundle.Operation.MSAL_GET_CURRENT_ACCOUNT_IN_SHARED_DEVICE, BrokerMsalController.this.mActiveBrokerPackageName, BrokerMsalController.this.mRequestAdapter.getRequestBundleForGetAccounts(this.val$parameters, this.negotiatedBrokerProtocolVersion));
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public String getMethodName() {
            return ":getCurrentAccount";
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public String getTelemetryApiId() {
            return TelemetryEventStrings.Api.BROKER_GET_CURRENT_ACCOUNT;
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public void performPrerequisites(IIpcStrategy iIpcStrategy) {
            this.negotiatedBrokerProtocolVersion = BrokerMsalController.this.hello(iIpcStrategy, this.val$parameters.getRequiredBrokerProtocolVersion());
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public List<ICacheRecord> extractResultBundle(Bundle bundle) {
            if (bundle != null) {
                return BrokerMsalController.this.mResultAdapter.getAccountsFromResultBundle(bundle);
            }
            throw BrokerMsalController.this.mResultAdapter.getExceptionForEmptyResultBundle();
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public void putValueInSuccessEvent(ApiEndEvent apiEndEvent, List<ICacheRecord> list) {
            apiEndEvent.put(TelemetryEventStrings.Key.ACCOUNTS_NUMBER, Integer.toString(list.size()));
        }
    }

    /* renamed from: com.microsoft.identity.common.internal.controllers.BrokerMsalController$8  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass8 implements BrokerOperationExecutor.BrokerOperation<Boolean> {
        private String negotiatedBrokerProtocolVersion;
        final /* synthetic */ RemoveAccountCommandParameters val$parameters;

        AnonymousClass8(RemoveAccountCommandParameters removeAccountCommandParameters) {
            this.val$parameters = removeAccountCommandParameters;
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public BrokerOperationBundle getBundle() {
            return new BrokerOperationBundle(BrokerOperationBundle.Operation.MSAL_SIGN_OUT_FROM_SHARED_DEVICE, BrokerMsalController.this.mActiveBrokerPackageName, BrokerMsalController.this.mRequestAdapter.getRequestBundleForRemoveAccountFromSharedDevice(this.val$parameters, this.negotiatedBrokerProtocolVersion));
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public String getMethodName() {
            return ":removeCurrentAccount";
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public String getTelemetryApiId() {
            return TelemetryEventStrings.Api.BROKER_REMOVE_ACCOUNT_FROM_SHARED_DEVICE;
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public void performPrerequisites(IIpcStrategy iIpcStrategy) {
            this.negotiatedBrokerProtocolVersion = BrokerMsalController.this.hello(iIpcStrategy, this.val$parameters.getRequiredBrokerProtocolVersion());
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public void putValueInSuccessEvent(ApiEndEvent apiEndEvent, Boolean bool) {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public Boolean extractResultBundle(Bundle bundle) {
            BrokerMsalController.this.mResultAdapter.verifyRemoveAccountResultFromBundle(bundle);
            return Boolean.TRUE;
        }
    }

    /* renamed from: com.microsoft.identity.common.internal.controllers.BrokerMsalController$9  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass9 implements BrokerOperationExecutor.BrokerOperation<GenerateShrResult> {
        private String negotiatedBrokerProtocolVersion;
        final /* synthetic */ GenerateShrCommandParameters val$parameters;

        AnonymousClass9(GenerateShrCommandParameters generateShrCommandParameters) {
            this.val$parameters = generateShrCommandParameters;
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public BrokerOperationBundle getBundle() {
            return new BrokerOperationBundle(BrokerOperationBundle.Operation.MSAL_GENERATE_SHR, BrokerMsalController.this.mActiveBrokerPackageName, BrokerMsalController.this.mRequestAdapter.getRequestBundleForGenerateShr(this.val$parameters, this.negotiatedBrokerProtocolVersion));
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public String getMethodName() {
            return ":generateSignedHttpRequest";
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public String getTelemetryApiId() {
            return null;
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public void performPrerequisites(IIpcStrategy iIpcStrategy) {
            this.negotiatedBrokerProtocolVersion = BrokerMsalController.this.hello(iIpcStrategy, this.val$parameters.getRequiredBrokerProtocolVersion());
        }

        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public void putValueInSuccessEvent(ApiEndEvent apiEndEvent, GenerateShrResult generateShrResult) {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.microsoft.identity.common.internal.controllers.BrokerOperationExecutor.BrokerOperation
        public GenerateShrResult extractResultBundle(Bundle bundle) {
            if (bundle != null) {
                return BrokerMsalController.this.mResultAdapter.getGenerateShrResultFromResultBundle(bundle);
            }
            throw BrokerMsalController.this.mResultAdapter.getExceptionForEmptyResultBundle();
        }
    }

    public BrokerMsalController(Context context, IPlatformComponents iPlatformComponents) {
        this.mComponents = iPlatformComponents;
        this.mApplicationContext = context;
        String activeBrokerPackageName = getActiveBrokerPackageName();
        this.mActiveBrokerPackageName = activeBrokerPackageName;
        if (!StringUtil.isEmpty(activeBrokerPackageName)) {
            this.mBrokerOperationExecutor = new BrokerOperationExecutor(getIpcStrategies(context, activeBrokerPackageName));
            this.mHelloCache = getHelloCache();
            return;
        }
        throw new IllegalStateException("Active Broker not found. This class should not be initialized.");
    }

    private Intent getBrokerAuthorizationIntent(InteractiveTokenCommandParameters interactiveTokenCommandParameters) {
        return (Intent) this.mBrokerOperationExecutor.execute(interactiveTokenCommandParameters, new AnonymousClass2(interactiveTokenCommandParameters));
    }

    private void msalOAuth2TokenCacheSetSingleSignOnState(MsalOAuth2TokenCache msalOAuth2TokenCache, MicrosoftStsAccount microsoftStsAccount, MicrosoftRefreshToken microsoftRefreshToken) {
        msalOAuth2TokenCache.setSingleSignOnState(microsoftStsAccount, microsoftRefreshToken);
    }

    private void saveMsaAccountToCache(Bundle bundle, MsalOAuth2TokenCache msalOAuth2TokenCache) {
        String str = TAG + ":saveMsaAccountToCache";
        BrokerResult brokerResultFromBundle = new MsalBrokerResultAdapter().brokerResultFromBundle(bundle);
        if (bundle.getBoolean(AuthenticationConstants.Broker.BROKER_REQUEST_V2_SUCCESS) && AzureActiveDirectoryAudience.MSA_MEGA_TENANT_ID.equalsIgnoreCase(brokerResultFromBundle.getTenantId())) {
            Logger.info(str, "Result returned for MSA Account, saving to cache");
            if (!StringUtil.isEmpty(brokerResultFromBundle.getClientInfo())) {
                try {
                    ClientInfo clientInfo = new ClientInfo(brokerResultFromBundle.getClientInfo());
                    MicrosoftStsAccount microsoftStsAccount = new MicrosoftStsAccount(new IDToken(brokerResultFromBundle.getIdToken()), clientInfo);
                    microsoftStsAccount.setEnvironment(brokerResultFromBundle.getEnvironment());
                    msalOAuth2TokenCacheSetSingleSignOnState(msalOAuth2TokenCache, microsoftStsAccount, new MicrosoftRefreshToken(brokerResultFromBundle.getRefreshToken(), clientInfo, brokerResultFromBundle.getScope(), brokerResultFromBundle.getClientId(), brokerResultFromBundle.getEnvironment(), brokerResultFromBundle.getFamilyId()));
                    return;
                } catch (ServiceException e10) {
                    Logger.errorPII(str, "Exception while creating Idtoken or ClientInfo, cannot save MSA account tokens", e10);
                    throw new ClientException("invalid_jwt", e10.getMessage(), e10);
                }
            }
            Logger.error(str, "ClientInfo is empty.", null);
            throw new ClientException("unknown_error", "ClientInfo is empty.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void verifyTokenParametersAreSupported(TokenCommandParameters tokenCommandParameters) {
        String requiredBrokerProtocolVersion = tokenCommandParameters.getRequiredBrokerProtocolVersion();
        if ((tokenCommandParameters.getAuthenticationScheme() instanceof PopAuthenticationSchemeWithClientKeyInternal) && !BrokerProtocolVersionUtil.canSupportPopAuthenticationSchemeWithClientKey(requiredBrokerProtocolVersion)) {
            throw new ClientException(ClientException.AUTH_SCHEME_NOT_SUPPORTED, "The min broker protocol version for PopAuthenticationSchemeWithClientKey should be equal or more than 11.0. Current required version is set to: " + tokenCommandParameters.getRequiredBrokerProtocolVersion());
        }
    }

    @Override // com.microsoft.identity.common.java.controllers.BaseController
    public AcquireTokenResult acquireDeviceCodeFlowToken(AuthorizationResult authorizationResult, DeviceCodeFlowCommandParameters deviceCodeFlowCommandParameters) {
        throw new ClientException("acquireDeviceCodeFlowToken() not supported in BrokerMsalController");
    }

    @Override // com.microsoft.identity.common.java.controllers.BaseController
    public AcquireTokenResult acquireToken(InteractiveTokenCommandParameters interactiveTokenCommandParameters) {
        Activity activity;
        String str = TAG + ":acquireToken";
        Telemetry.emit(new ApiStartEvent().putProperties(interactiveTokenCommandParameters).putApiId(TelemetryEventStrings.Api.BROKER_ACQUIRE_TOKEN_INTERACTIVE));
        this.mBrokerResultFuture = new ResultFuture<>();
        Intent brokerAuthorizationIntent = getBrokerAuthorizationIntent(interactiveTokenCommandParameters);
        if (interactiveTokenCommandParameters instanceof AndroidActivityInteractiveTokenCommandParameters) {
            activity = ((AndroidActivityInteractiveTokenCommandParameters) interactiveTokenCommandParameters).getActivity();
        } else {
            activity = null;
        }
        Intent intent = new Intent(this.mApplicationContext, BrokerActivity.class);
        intent.putExtra(BrokerActivity.BROKER_INTENT, brokerAuthorizationIntent);
        LocalBroadcaster.INSTANCE.registerCallback(AuthenticationConstants.LocalBroadcasterAliases.RETURN_BROKER_INTERACTIVE_ACQUIRE_TOKEN_RESULT, new AnonymousClass1(str));
        if (activity == null) {
            intent.addFlags(268435456);
            this.mApplicationContext.startActivity(intent);
        } else {
            activity.startActivity(intent);
        }
        try {
            Bundle bundle = this.mBrokerResultFuture.get();
            if (interactiveTokenCommandParameters.getOAuth2TokenCache() != null) {
                saveMsaAccountToCache(bundle, (MsalOAuth2TokenCache) interactiveTokenCommandParameters.getOAuth2TokenCache());
            }
            AcquireTokenResult acquireTokenResultFromResultBundle = new MsalBrokerResultAdapter().getAcquireTokenResultFromResultBundle(bundle);
            Telemetry.emit(new ApiEndEvent().putResult(acquireTokenResultFromResultBundle).putApiId(TelemetryEventStrings.Api.BROKER_ACQUIRE_TOKEN_INTERACTIVE));
            return acquireTokenResultFromResultBundle;
        } catch (BaseException | ExecutionException e10) {
            Telemetry.emit(new ApiEndEvent().putException(e10).putApiId(TelemetryEventStrings.Api.BROKER_ACQUIRE_TOKEN_INTERACTIVE));
            throw e10;
        }
    }

    @Override // com.microsoft.identity.common.java.controllers.BaseController
    public AcquireTokenResult acquireTokenSilent(SilentTokenCommandParameters silentTokenCommandParameters) {
        return (AcquireTokenResult) this.mBrokerOperationExecutor.execute(silentTokenCommandParameters, new AnonymousClass3(silentTokenCommandParameters));
    }

    @Override // com.microsoft.identity.common.java.controllers.BaseController
    public AcquireTokenResult acquireTokenWithPassword(@NonNull RopcTokenCommandParameters ropcTokenCommandParameters) {
        if (ropcTokenCommandParameters == null) {
            throw new NullPointerException("parameters is marked non-null but is null");
        }
        throw new ClientException("acquireTokenWithPassword() not supported in BrokerMsalController");
    }

    @Override // com.microsoft.identity.common.java.controllers.BaseController
    protected boolean canEqual(Object obj) {
        return obj instanceof BrokerMsalController;
    }

    @Override // com.microsoft.identity.common.java.controllers.BaseController
    public AuthorizationResult deviceCodeFlowAuthRequest(DeviceCodeFlowCommandParameters deviceCodeFlowCommandParameters) {
        throw new ClientException("deviceCodeFlowAuthRequest() not supported in BrokerMsalController");
    }

    @Override // com.microsoft.identity.common.java.controllers.BaseController
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof BrokerMsalController) && ((BrokerMsalController) obj).canEqual(this) && super.equals(obj)) {
            return true;
        }
        return false;
    }

    @Override // com.microsoft.identity.common.java.controllers.BaseController
    public GenerateShrResult generateSignedHttpRequest(GenerateShrCommandParameters generateShrCommandParameters) {
        return (GenerateShrResult) this.mBrokerOperationExecutor.execute(generateShrCommandParameters, new AnonymousClass9(generateShrCommandParameters));
    }

    @Override // com.microsoft.identity.common.java.controllers.BaseController
    public List<ICacheRecord> getAccounts(CommandParameters commandParameters) {
        return (List) this.mBrokerOperationExecutor.execute(commandParameters, new AnonymousClass4(commandParameters));
    }

    public String getActiveBrokerPackageName() {
        return new BrokerValidator(this.mApplicationContext).getCurrentActiveBrokerPackageName();
    }

    @Override // com.microsoft.identity.common.java.controllers.BaseController
    public List<ICacheRecord> getCurrentAccount(CommandParameters commandParameters) {
        if (!commandParameters.isSharedDevice()) {
            Logger.verbose(TAG + ":getCurrentAccount", "Not a shared device, invoke getAccounts() instead of getCurrentAccount()");
            return getAccounts(commandParameters);
        }
        return (List) this.mBrokerOperationExecutor.execute(commandParameters, new AnonymousClass7(commandParameters));
    }

    @Override // com.microsoft.identity.common.java.controllers.BaseController
    public boolean getDeviceMode(CommandParameters commandParameters) {
        return ((Boolean) this.mBrokerOperationExecutor.execute(commandParameters, new AnonymousClass6())).booleanValue();
    }

    public HelloCache getHelloCache() {
        return new HelloCache(this.mApplicationContext, AuthenticationConstants.Broker.MSAL_TO_BROKER_PROTOCOL_NAME, this.mActiveBrokerPackageName, this.mComponents);
    }

    protected List<IIpcStrategy> getIpcStrategies(Context context, String str) {
        String str2 = TAG + ":getIpcStrategies";
        ArrayList arrayList = new ArrayList();
        StringBuilder sb2 = new StringBuilder(100);
        sb2.append("Broker Strategies added : ");
        ContentProviderStrategy contentProviderStrategy = new ContentProviderStrategy(context);
        if (contentProviderStrategy.isBrokerContentProviderAvailable(str)) {
            sb2.append("ContentProviderStrategy, ");
            arrayList.add(contentProviderStrategy);
        }
        MicrosoftAuthClient microsoftAuthClient = new MicrosoftAuthClient(context);
        if (microsoftAuthClient.isBoundServiceSupported(str)) {
            sb2.append("BoundServiceStrategy, ");
            arrayList.add(new BoundServiceStrategy(microsoftAuthClient));
        }
        Logger.info(str2, sb2.toString());
        return arrayList;
    }

    public AcquirePrtSsoTokenResult getSsoToken(AcquirePrtSsoTokenCommandParameters acquirePrtSsoTokenCommandParameters) {
        return (AcquirePrtSsoTokenResult) this.mBrokerOperationExecutor.execute(acquirePrtSsoTokenCommandParameters, new AnonymousClass10(acquirePrtSsoTokenCommandParameters));
    }

    @Override // com.microsoft.identity.common.java.controllers.BaseController
    public int hashCode() {
        return super.hashCode();
    }

    public String hello(IIpcStrategy iIpcStrategy, String str) {
        String tryGetNegotiatedProtocolVersion = this.mHelloCache.tryGetNegotiatedProtocolVersion(str, AuthenticationConstants.Broker.MSAL_TO_BROKER_PROTOCOL_VERSION_CODE);
        if (!StringUtil.isEmpty(tryGetNegotiatedProtocolVersion)) {
            return tryGetNegotiatedProtocolVersion;
        }
        Bundle bundle = new Bundle();
        bundle.putString(AuthenticationConstants.Broker.CLIENT_ADVERTISED_MAXIMUM_BP_VERSION_KEY, AuthenticationConstants.Broker.MSAL_TO_BROKER_PROTOCOL_VERSION_CODE);
        if (!StringUtil.isEmpty(str)) {
            bundle.putString(AuthenticationConstants.Broker.CLIENT_CONFIGURED_MINIMUM_BP_VERSION_KEY, str);
        }
        String verifyHelloFromResultBundle = this.mResultAdapter.verifyHelloFromResultBundle(this.mActiveBrokerPackageName, iIpcStrategy.communicateToBroker(new BrokerOperationBundle(BrokerOperationBundle.Operation.MSAL_HELLO, this.mActiveBrokerPackageName, bundle)));
        this.mHelloCache.saveNegotiatedProtocolVersion(str, AuthenticationConstants.Broker.MSAL_TO_BROKER_PROTOCOL_VERSION_CODE, verifyHelloFromResultBundle);
        return verifyHelloFromResultBundle;
    }

    @Override // com.microsoft.identity.common.java.controllers.BaseController
    public void onFinishAuthorizationSession(int i10, int i11, PropertyBag propertyBag) {
        throw new UnsupportedOperationException();
    }

    @Override // com.microsoft.identity.common.java.controllers.BaseController
    public boolean removeAccount(RemoveAccountCommandParameters removeAccountCommandParameters) {
        return ((Boolean) this.mBrokerOperationExecutor.execute(removeAccountCommandParameters, new AnonymousClass5(removeAccountCommandParameters))).booleanValue();
    }

    @Override // com.microsoft.identity.common.java.controllers.BaseController
    public boolean removeCurrentAccount(RemoveAccountCommandParameters removeAccountCommandParameters) {
        if (!removeAccountCommandParameters.isSharedDevice()) {
            Logger.verbose(":removeCurrentAccount", "Not a shared device, invoke removeAccount() instead of removeCurrentAccount()");
            return removeAccount(removeAccountCommandParameters);
        }
        return ((Boolean) this.mBrokerOperationExecutor.execute(removeAccountCommandParameters, new AnonymousClass8(removeAccountCommandParameters))).booleanValue();
    }

    public BrokerMsalController(Context context) {
        this.mComponents = AndroidPlatformComponentsFactory.createFromContext(context);
        this.mApplicationContext = context;
        String activeBrokerPackageName = getActiveBrokerPackageName();
        this.mActiveBrokerPackageName = activeBrokerPackageName;
        if (!TextUtils.isEmpty(activeBrokerPackageName)) {
            this.mBrokerOperationExecutor = new BrokerOperationExecutor(getIpcStrategies(context, activeBrokerPackageName));
            this.mHelloCache = getHelloCache();
            return;
        }
        throw new IllegalStateException("Active Broker not found. This class should not be initialized.");
    }
}
