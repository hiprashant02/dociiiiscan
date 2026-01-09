package com.microsoft.identity.client;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.microsoft.identity.client.AcquireTokenParameters;
import com.microsoft.identity.client.AcquireTokenSilentParameters;
import com.microsoft.identity.client.IPublicClientApplication;
import com.microsoft.identity.client.Logger;
import com.microsoft.identity.client.claims.ClaimsRequest;
import com.microsoft.identity.client.configuration.AccountMode;
import com.microsoft.identity.client.configuration.LoggerConfiguration;
import com.microsoft.identity.client.exception.MsalClientException;
import com.microsoft.identity.client.exception.MsalException;
import com.microsoft.identity.client.exception.MsalUiRequiredException;
import com.microsoft.identity.client.helper.BrokerHelperActivity;
import com.microsoft.identity.client.internal.AsyncResult;
import com.microsoft.identity.client.internal.CommandParametersAdapter;
import com.microsoft.identity.client.internal.MsalUtils;
import com.microsoft.identity.client.internal.controllers.MSALControllerFactory;
import com.microsoft.identity.client.internal.controllers.MsalExceptionAdapter;
import com.microsoft.identity.common.AndroidPlatformComponents;
import com.microsoft.identity.common.adal.internal.tokensharing.TokenShareUtility;
import com.microsoft.identity.common.crypto.AndroidAuthSdkStorageEncryptionManager;
import com.microsoft.identity.common.internal.cache.SharedPreferencesFileManager;
import com.microsoft.identity.common.internal.commands.DeviceCodeFlowCommand;
import com.microsoft.identity.common.internal.commands.DeviceCodeFlowCommandCallback;
import com.microsoft.identity.common.internal.commands.GenerateShrCommand;
import com.microsoft.identity.common.internal.commands.GetDeviceModeCommand;
import com.microsoft.identity.common.internal.controllers.LocalMSALController;
import com.microsoft.identity.common.internal.migration.AdalMigrationAdapter;
import com.microsoft.identity.common.internal.migration.TokenMigrationCallback;
import com.microsoft.identity.common.internal.migration.TokenMigrationUtility;
import com.microsoft.identity.common.internal.net.cache.HttpCache;
import com.microsoft.identity.common.internal.telemetry.Telemetry;
import com.microsoft.identity.common.java.authorities.Authority;
import com.microsoft.identity.common.java.authorities.AzureActiveDirectoryB2CAuthority;
import com.microsoft.identity.common.java.cache.ICacheRecord;
import com.microsoft.identity.common.java.cache.IShareSingleSignOnState;
import com.microsoft.identity.common.java.cache.MsalOAuth2TokenCache;
import com.microsoft.identity.common.java.commands.CommandCallback;
import com.microsoft.identity.common.java.commands.InteractiveTokenCommand;
import com.microsoft.identity.common.java.commands.SilentTokenCommand;
import com.microsoft.identity.common.java.commands.parameters.InteractiveTokenCommandParameters;
import com.microsoft.identity.common.java.commands.parameters.SilentTokenCommandParameters;
import com.microsoft.identity.common.java.controllers.CommandDispatcher;
import com.microsoft.identity.common.java.controllers.ExceptionAdapter;
import com.microsoft.identity.common.java.eststelemetry.PublicApiId;
import com.microsoft.identity.common.java.exception.BaseException;
import com.microsoft.identity.common.java.exception.ClientException;
import com.microsoft.identity.common.java.exception.ErrorStrings;
import com.microsoft.identity.common.java.opentelemetry.OtelContextExtension;
import com.microsoft.identity.common.java.providers.microsoft.azureactivedirectory.AzureActiveDirectory;
import com.microsoft.identity.common.java.providers.oauth2.OAuth2TokenCache;
import com.microsoft.identity.common.java.result.GenerateShrResult;
import com.microsoft.identity.common.java.result.ILocalAuthenticationResult;
import com.microsoft.identity.common.java.result.LocalAuthenticationResult;
import com.microsoft.identity.common.java.util.ResultFuture;
import com.microsoft.identity.common.java.util.SchemaUtil;
import com.microsoft.identity.msal.BuildConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
/* loaded from: classes4.dex */
public class PublicClientApplication implements IPublicClientApplication, ITokenShare {
    private static final String ACCESS_NETWORK_STATE_PERMISSION = "android.permission.ACCESS_NETWORK_STATE";
    private static final String INTERNET_PERMISSION = "android.permission.INTERNET";
    private static final String TAG = "PublicClientApplication";
    private static final String TSL_MSG_FAILED_TO_SAVE = "Failed to save FRT - see getCause() for additional Exception info";
    private static final String TSM_MSG_FAILED_TO_RETRIEVE = "Failed to retrieve FRT - see getCause() for additional Exception info";
    private static final ExecutorService sBackgroundExecutor = Executors.newCachedThreadPool();
    protected PublicClientApplicationConfiguration mPublicClientConfiguration;
    protected TokenShareUtility mTokenShareUtility;
    protected AccountMatcher homeAccountMatcher = new AnonymousClass20();
    protected AccountMatcher localAccountMatcher = new AnonymousClass21();
    protected AccountMatcher usernameMatcher = new AnonymousClass22();

    /* renamed from: com.microsoft.identity.client.PublicClientApplication$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ int val$configFileResourceId;
        final /* synthetic */ Context val$context;
        final /* synthetic */ IPublicClientApplication.ApplicationCreatedListener val$listener;

        AnonymousClass1(Context context, int i10, IPublicClientApplication.ApplicationCreatedListener applicationCreatedListener) {
            this.val$context = context;
            this.val$configFileResourceId = i10;
            this.val$listener = applicationCreatedListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            PublicClientApplication.create(PublicClientApplicationConfigurationFactory.initializeConfiguration(this.val$context, this.val$configFileResourceId), (String) null, (String) null, (String) null, this.val$listener);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.client.PublicClientApplication$10  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass10 implements IPublicClientApplication.ApplicationCreatedListener {
        final /* synthetic */ IPublicClientApplication.IMultipleAccountApplicationCreatedListener val$listener;

        AnonymousClass10(IPublicClientApplication.IMultipleAccountApplicationCreatedListener iMultipleAccountApplicationCreatedListener) {
            this.val$listener = iMultipleAccountApplicationCreatedListener;
        }

        @Override // com.microsoft.identity.client.IPublicClientApplication.ApplicationCreatedListener
        public void onCreated(IPublicClientApplication iPublicClientApplication) {
            if (iPublicClientApplication instanceof IMultipleAccountPublicClientApplication) {
                this.val$listener.onCreated((IMultipleAccountPublicClientApplication) iPublicClientApplication);
            } else if (iPublicClientApplication.getConfiguration().getAccountMode() == AccountMode.MULTIPLE && iPublicClientApplication.isSharedDevice()) {
                this.val$listener.onError(new MsalClientException(ErrorStrings.MULTIPLE_ACCOUNT_PCA_INIT_FAIL_ON_SHARED_DEVICE_ERROR_CODE, ErrorStrings.MULTIPLE_ACCOUNT_PCA_INIT_FAIL_ON_SHARED_DEVICE_ERROR_MESSAGE));
            } else {
                this.val$listener.onError(new MsalClientException(ErrorStrings.MULTIPLE_ACCOUNT_PCA_INIT_FAIL_UNKNOWN_REASON_ERROR_CODE, ErrorStrings.MULTIPLE_ACCOUNT_PCA_INIT_FAIL_UNKNOWN_REASON_ERROR_MESSAGE));
            }
        }

        @Override // com.microsoft.identity.client.IPublicClientApplication.ApplicationCreatedListener
        public void onError(MsalException msalException) {
            this.val$listener.onError(msalException);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.client.PublicClientApplication$11  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass11 implements IPublicClientApplication.ApplicationCreatedListener {
        final /* synthetic */ IPublicClientApplication.ISingleAccountApplicationCreatedListener val$listener;

        AnonymousClass11(IPublicClientApplication.ISingleAccountApplicationCreatedListener iSingleAccountApplicationCreatedListener) {
            this.val$listener = iSingleAccountApplicationCreatedListener;
        }

        @Override // com.microsoft.identity.client.IPublicClientApplication.ApplicationCreatedListener
        public void onCreated(IPublicClientApplication iPublicClientApplication) {
            if (iPublicClientApplication instanceof ISingleAccountPublicClientApplication) {
                this.val$listener.onCreated((ISingleAccountPublicClientApplication) iPublicClientApplication);
            } else if (iPublicClientApplication.getConfiguration().getAccountMode() != AccountMode.SINGLE) {
                this.val$listener.onError(new MsalClientException(ErrorStrings.SINGLE_ACCOUNT_PCA_INIT_FAIL_ACCOUNT_MODE_ERROR_CODE, ErrorStrings.SINGLE_ACCOUNT_PCA_INIT_FAIL_ACCOUNT_MODE_ERROR_MESSAGE));
            } else {
                this.val$listener.onError(new MsalClientException(ErrorStrings.SINGLE_ACCOUNT_PCA_INIT_FAIL_UNKNOWN_REASON_ERROR_CODE, ErrorStrings.SINGLE_ACCOUNT_PCA_INIT_FAIL_UNKNOWN_REASON_ERROR_MESSAGE));
            }
        }

        @Override // com.microsoft.identity.client.IPublicClientApplication.ApplicationCreatedListener
        public void onError(MsalException msalException) {
            this.val$listener.onError(msalException);
        }
    }

    /* renamed from: com.microsoft.identity.client.PublicClientApplication$12  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass12 implements CommandCallback<GenerateShrResult, BaseException> {
        final /* synthetic */ ResultFuture val$future;

        AnonymousClass12(ResultFuture resultFuture) {
            this.val$future = resultFuture;
        }

        @Override // com.microsoft.identity.common.java.util.TaskCompletedCallbackWithError
        public void onError(BaseException baseException) {
            this.val$future.setResult(new AsyncResult(null, PublicClientApplication.this.baseExceptionToMsalException(baseException)));
        }

        @Override // com.microsoft.identity.common.java.util.TaskCompletedCallback
        public void onTaskCompleted(GenerateShrResult generateShrResult) {
            this.val$future.setResult(new AsyncResult(generateShrResult, null));
        }

        @Override // com.microsoft.identity.common.java.commands.CommandCallback
        public void onCancel() {
        }
    }

    /* renamed from: com.microsoft.identity.client.PublicClientApplication$13  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass13 implements CommandCallback<GenerateShrResult, BaseException> {
        final /* synthetic */ IPublicClientApplication.SignedHttpRequestRequestCallback val$callback;

        AnonymousClass13(IPublicClientApplication.SignedHttpRequestRequestCallback signedHttpRequestRequestCallback) {
            this.val$callback = signedHttpRequestRequestCallback;
        }

        @Override // com.microsoft.identity.common.java.util.TaskCompletedCallbackWithError
        public void onError(BaseException baseException) {
            this.val$callback.onError(PublicClientApplication.this.baseExceptionToMsalException(baseException));
        }

        @Override // com.microsoft.identity.common.java.util.TaskCompletedCallback
        public void onTaskCompleted(GenerateShrResult generateShrResult) {
            this.val$callback.onTaskCompleted(generateShrResult.getShr());
        }

        @Override // com.microsoft.identity.common.java.commands.CommandCallback
        public void onCancel() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.client.PublicClientApplication$14  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass14 implements Runnable {
        final /* synthetic */ AcquireTokenParameters val$acquireTokenParameters;
        final /* synthetic */ String val$publicApiId;

        /* renamed from: com.microsoft.identity.client.PublicClientApplication$14$1  reason: invalid class name */
        /* loaded from: classes4.dex */
        class AnonymousClass1 implements Runnable {
            final /* synthetic */ BaseException val$baseException;
            final /* synthetic */ CommandCallback val$localAuthenticationCallback;

            AnonymousClass1(CommandCallback commandCallback, BaseException baseException) {
                this.val$localAuthenticationCallback = commandCallback;
                this.val$baseException = baseException;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.val$localAuthenticationCallback.onError(this.val$baseException);
            }
        }

        AnonymousClass14(AcquireTokenParameters acquireTokenParameters, String str) {
            this.val$acquireTokenParameters = acquireTokenParameters;
            this.val$publicApiId = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            CommandCallback commandCallback = PublicClientApplication.this.getCommandCallback(this.val$acquireTokenParameters.getCallback(), this.val$acquireTokenParameters);
            try {
                PublicClientApplication.this.validateAcquireTokenParameters(this.val$acquireTokenParameters);
                AcquireTokenParameters acquireTokenParameters = this.val$acquireTokenParameters;
                PublicClientApplication publicClientApplication = PublicClientApplication.this;
                acquireTokenParameters.setAccountRecord(publicClientApplication.selectAccountRecordForTokenRequest(publicClientApplication.mPublicClientConfiguration, acquireTokenParameters));
                PublicClientApplicationConfiguration publicClientApplicationConfiguration = PublicClientApplication.this.mPublicClientConfiguration;
                InteractiveTokenCommandParameters createInteractiveTokenCommandParameters = CommandParametersAdapter.createInteractiveTokenCommandParameters(publicClientApplicationConfiguration, publicClientApplicationConfiguration.getOAuth2TokenCache(), this.val$acquireTokenParameters);
                CommandDispatcher.beginInteractive(new InteractiveTokenCommand(createInteractiveTokenCommandParameters, MSALControllerFactory.getDefaultController(PublicClientApplication.this.mPublicClientConfiguration.getAppContext(), createInteractiveTokenCommandParameters.getAuthority(), PublicClientApplication.this.mPublicClientConfiguration), commandCallback, this.val$publicApiId));
            } catch (Exception e10) {
                new Handler(Looper.getMainLooper()).post(new AnonymousClass1(commandCallback, ExceptionAdapter.baseExceptionFromException(e10)));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.client.PublicClientApplication$15  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass15 implements Runnable {
        final /* synthetic */ AcquireTokenSilentParameters val$acquireTokenSilentParameters;
        final /* synthetic */ String val$publicApiId;

        /* renamed from: com.microsoft.identity.client.PublicClientApplication$15$1  reason: invalid class name */
        /* loaded from: classes4.dex */
        class AnonymousClass1 implements Runnable {
            final /* synthetic */ BaseException val$baseException;
            final /* synthetic */ CommandCallback val$callback;

            AnonymousClass1(CommandCallback commandCallback, BaseException baseException) {
                this.val$callback = commandCallback;
                this.val$baseException = baseException;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.val$callback.onError(this.val$baseException);
            }
        }

        AnonymousClass15(AcquireTokenSilentParameters acquireTokenSilentParameters, String str) {
            this.val$acquireTokenSilentParameters = acquireTokenSilentParameters;
            this.val$publicApiId = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            CommandCallback commandCallback = PublicClientApplication.this.getCommandCallback(this.val$acquireTokenSilentParameters.getCallback(), this.val$acquireTokenSilentParameters);
            try {
                PublicClientApplication.this.validateAcquireTokenSilentParameters(this.val$acquireTokenSilentParameters);
                AcquireTokenSilentParameters acquireTokenSilentParameters = this.val$acquireTokenSilentParameters;
                PublicClientApplication publicClientApplication = PublicClientApplication.this;
                acquireTokenSilentParameters.setAccountRecord(publicClientApplication.selectAccountRecordForTokenRequest(publicClientApplication.mPublicClientConfiguration, acquireTokenSilentParameters));
                PublicClientApplicationConfiguration publicClientApplicationConfiguration = PublicClientApplication.this.mPublicClientConfiguration;
                SilentTokenCommandParameters createSilentTokenCommandParameters = CommandParametersAdapter.createSilentTokenCommandParameters(publicClientApplicationConfiguration, publicClientApplicationConfiguration.getOAuth2TokenCache(), this.val$acquireTokenSilentParameters);
                CommandDispatcher.submitSilent(new SilentTokenCommand(createSilentTokenCommandParameters, MSALControllerFactory.getAllControllers(PublicClientApplication.this.mPublicClientConfiguration.getAppContext(), createSilentTokenCommandParameters.getAuthority(), PublicClientApplication.this.mPublicClientConfiguration), commandCallback, this.val$publicApiId));
            } catch (Exception e10) {
                new Handler(Looper.getMainLooper()).post(new AnonymousClass1(commandCallback, ExceptionAdapter.baseExceptionFromException(e10)));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.client.PublicClientApplication$16  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass16 implements SilentAuthenticationCallback {
        final /* synthetic */ ResultFuture val$future;

        AnonymousClass16(ResultFuture resultFuture) {
            this.val$future = resultFuture;
        }

        @Override // com.microsoft.identity.client.SilentAuthenticationCallback
        public void onError(MsalException msalException) {
            this.val$future.setResult(new AsyncResult(null, msalException));
        }

        @Override // com.microsoft.identity.client.SilentAuthenticationCallback
        public void onSuccess(IAuthenticationResult iAuthenticationResult) {
            this.val$future.setResult(new AsyncResult(iAuthenticationResult, null));
        }
    }

    /* renamed from: com.microsoft.identity.client.PublicClientApplication$17  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass17 implements CommandCallback<List<ICacheRecord>, BaseException> {
        final /* synthetic */ IPublicClientApplication.LoadAccountsCallback val$loadAccountsCallback;

        AnonymousClass17(IPublicClientApplication.LoadAccountsCallback loadAccountsCallback) {
            this.val$loadAccountsCallback = loadAccountsCallback;
        }

        @Override // com.microsoft.identity.common.java.util.TaskCompletedCallbackWithError
        public void onError(BaseException baseException) {
            this.val$loadAccountsCallback.onError(MsalExceptionAdapter.msalExceptionFromBaseException(baseException));
        }

        @Override // com.microsoft.identity.common.java.util.TaskCompletedCallback
        public void onTaskCompleted(List<ICacheRecord> list) {
            if (list == null) {
                this.val$loadAccountsCallback.onTaskCompleted((List<IAccount>) null);
            } else {
                this.val$loadAccountsCallback.onTaskCompleted(AccountAdapter.adapt(list));
            }
        }

        @Override // com.microsoft.identity.common.java.commands.CommandCallback
        public void onCancel() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.client.PublicClientApplication$18  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass18 implements CommandCallback<ILocalAuthenticationResult, BaseException> {
        final /* synthetic */ SilentAuthenticationCallback val$authenticationCallback;
        final /* synthetic */ TokenParameters val$tokenParameters;

        AnonymousClass18(TokenParameters tokenParameters, SilentAuthenticationCallback silentAuthenticationCallback) {
            this.val$tokenParameters = tokenParameters;
            this.val$authenticationCallback = silentAuthenticationCallback;
        }

        @Override // com.microsoft.identity.common.java.commands.CommandCallback
        public void onCancel() {
            SilentAuthenticationCallback silentAuthenticationCallback = this.val$authenticationCallback;
            if (silentAuthenticationCallback instanceof AuthenticationCallback) {
                ((AuthenticationCallback) silentAuthenticationCallback).onCancel();
                return;
            }
            throw new IllegalStateException("Silent requests cannot be cancelled.");
        }

        @Override // com.microsoft.identity.common.java.util.TaskCompletedCallbackWithError
        public void onError(BaseException baseException) {
            MsalException msalExceptionFromBaseException = MsalExceptionAdapter.msalExceptionFromBaseException(baseException);
            SilentAuthenticationCallback silentAuthenticationCallback = this.val$authenticationCallback;
            if (silentAuthenticationCallback != null) {
                silentAuthenticationCallback.onError(msalExceptionFromBaseException);
                return;
            }
            throw new IllegalStateException("callback cannot be null or empty");
        }

        @Override // com.microsoft.identity.common.java.util.TaskCompletedCallback
        public void onTaskCompleted(ILocalAuthenticationResult iLocalAuthenticationResult) {
            PublicClientApplication.this.postAuthResult(iLocalAuthenticationResult, this.val$tokenParameters, this.val$authenticationCallback);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.client.PublicClientApplication$19  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass19 implements DeviceCodeFlowCommandCallback<LocalAuthenticationResult, BaseException> {
        final /* synthetic */ IPublicClientApplication.DeviceCodeFlowCallback val$callback;

        AnonymousClass19(IPublicClientApplication.DeviceCodeFlowCallback deviceCodeFlowCallback) {
            this.val$callback = deviceCodeFlowCallback;
        }

        @Override // com.microsoft.identity.common.internal.commands.DeviceCodeFlowCommandCallback
        public void onUserCodeReceived(String str, String str2, String str3, Date date) {
            this.val$callback.onUserCodeReceived(str, str2, str3, date);
        }

        @Override // com.microsoft.identity.common.java.util.TaskCompletedCallbackWithError
        public void onError(BaseException baseException) {
            this.val$callback.onError(MsalExceptionAdapter.msalExceptionFromBaseException(baseException));
        }

        @Override // com.microsoft.identity.common.java.util.TaskCompletedCallback
        public void onTaskCompleted(LocalAuthenticationResult localAuthenticationResult) {
            this.val$callback.onTokenReceived(AuthenticationResultAdapter.adapt(localAuthenticationResult));
        }

        @Override // com.microsoft.identity.common.java.commands.CommandCallback
        public void onCancel() {
        }
    }

    /* renamed from: com.microsoft.identity.client.PublicClientApplication$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass2 implements Runnable {
        final /* synthetic */ File val$configFile;
        final /* synthetic */ Context val$context;
        final /* synthetic */ IPublicClientApplication.ApplicationCreatedListener val$listener;

        AnonymousClass2(Context context, File file, IPublicClientApplication.ApplicationCreatedListener applicationCreatedListener) {
            this.val$context = context;
            this.val$configFile = file;
            this.val$listener = applicationCreatedListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            PublicClientApplication.create(PublicClientApplicationConfigurationFactory.initializeConfiguration(this.val$context, this.val$configFile), (String) null, (String) null, (String) null, this.val$listener);
        }
    }

    /* renamed from: com.microsoft.identity.client.PublicClientApplication$20  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass20 extends AccountMatcher {
        AnonymousClass20() {
            super();
        }

        @Override // com.microsoft.identity.client.PublicClientApplication.AccountMatcher
        boolean matches(String str, IAccount iAccount) {
            return str.contains(iAccount.getId());
        }
    }

    /* renamed from: com.microsoft.identity.client.PublicClientApplication$21  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass21 extends AccountMatcher {
        AnonymousClass21() {
            super();
        }

        @Override // com.microsoft.identity.client.PublicClientApplication.AccountMatcher
        boolean matches(String str, IAccount iAccount) {
            Map<String, ITenantProfile> tenantProfiles;
            if (str.contains(iAccount.getId())) {
                return true;
            }
            if ((iAccount instanceof MultiTenantAccount) && (tenantProfiles = ((MultiTenantAccount) iAccount).getTenantProfiles()) != null && !tenantProfiles.isEmpty()) {
                for (Map.Entry<String, ITenantProfile> entry : tenantProfiles.entrySet()) {
                    if (!TextUtils.isEmpty(entry.getValue().getId()) && str.contains(entry.getValue().getId())) {
                        return true;
                    }
                }
                return false;
            }
            return false;
        }
    }

    /* renamed from: com.microsoft.identity.client.PublicClientApplication$22  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass22 extends AccountMatcher {
        AnonymousClass22() {
            super();
        }

        @Override // com.microsoft.identity.client.PublicClientApplication.AccountMatcher
        boolean matches(String str, IAccount iAccount) {
            ArrayList<IClaimable> arrayList = new ArrayList();
            if (iAccount.getClaims() != null) {
                arrayList.add(iAccount);
            }
            if (iAccount instanceof MultiTenantAccount) {
                for (Map.Entry<String, ITenantProfile> entry : ((MultiTenantAccount) iAccount).getTenantProfiles().entrySet()) {
                    if (entry.getValue().getClaims() != null) {
                        arrayList.add(entry.getValue());
                    }
                }
            }
            for (IClaimable iClaimable : arrayList) {
                if (iClaimable.getClaims() != null && str.equalsIgnoreCase(SchemaUtil.getDisplayableId(iClaimable.getClaims()))) {
                    return true;
                }
            }
            return false;
        }
    }

    /* renamed from: com.microsoft.identity.client.PublicClientApplication$23  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass23 implements SilentAuthenticationCallback {
        final /* synthetic */ ResultFuture val$future;

        AnonymousClass23(ResultFuture resultFuture) {
            this.val$future = resultFuture;
        }

        @Override // com.microsoft.identity.client.SilentAuthenticationCallback
        public void onError(MsalException msalException) {
            this.val$future.setResult(new AsyncResult(null, msalException));
        }

        @Override // com.microsoft.identity.client.SilentAuthenticationCallback
        public void onSuccess(IAuthenticationResult iAuthenticationResult) {
            this.val$future.setResult(new AsyncResult(iAuthenticationResult, null));
        }
    }

    /* renamed from: com.microsoft.identity.client.PublicClientApplication$3  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass3 implements Runnable {
        final /* synthetic */ String val$authority;
        final /* synthetic */ String val$clientId;
        final /* synthetic */ Context val$context;
        final /* synthetic */ IPublicClientApplication.ApplicationCreatedListener val$listener;
        final /* synthetic */ String val$redirectUri;

        AnonymousClass3(Context context, String str, String str2, String str3, IPublicClientApplication.ApplicationCreatedListener applicationCreatedListener) {
            this.val$context = context;
            this.val$clientId = str;
            this.val$authority = str2;
            this.val$redirectUri = str3;
            this.val$listener = applicationCreatedListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            PublicClientApplication.create(PublicClientApplicationConfigurationFactory.initializeConfiguration(this.val$context), this.val$clientId, this.val$authority, this.val$redirectUri, this.val$listener);
        }
    }

    /* renamed from: com.microsoft.identity.client.PublicClientApplication$4  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass4 implements Runnable {
        final /* synthetic */ int val$configFileResourceId;
        final /* synthetic */ Context val$context;
        final /* synthetic */ IPublicClientApplication.IMultipleAccountApplicationCreatedListener val$listener;

        AnonymousClass4(Context context, int i10, IPublicClientApplication.IMultipleAccountApplicationCreatedListener iMultipleAccountApplicationCreatedListener) {
            this.val$context = context;
            this.val$configFileResourceId = i10;
            this.val$listener = iMultipleAccountApplicationCreatedListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            PublicClientApplication.createMultipleAccountPublicClientApplication(PublicClientApplicationConfigurationFactory.initializeConfiguration(this.val$context, this.val$configFileResourceId), this.val$listener);
        }
    }

    /* renamed from: com.microsoft.identity.client.PublicClientApplication$5  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass5 implements Runnable {
        final /* synthetic */ File val$configFile;
        final /* synthetic */ Context val$context;
        final /* synthetic */ IPublicClientApplication.IMultipleAccountApplicationCreatedListener val$listener;

        AnonymousClass5(Context context, File file, IPublicClientApplication.IMultipleAccountApplicationCreatedListener iMultipleAccountApplicationCreatedListener) {
            this.val$context = context;
            this.val$configFile = file;
            this.val$listener = iMultipleAccountApplicationCreatedListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            PublicClientApplication.createMultipleAccountPublicClientApplication(PublicClientApplicationConfigurationFactory.initializeConfiguration(this.val$context, this.val$configFile), this.val$listener);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.client.PublicClientApplication$6  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass6 implements Runnable {
        final /* synthetic */ int val$configFileResourceId;
        final /* synthetic */ Context val$context;
        final /* synthetic */ IPublicClientApplication.ISingleAccountApplicationCreatedListener val$listener;

        AnonymousClass6(Context context, int i10, IPublicClientApplication.ISingleAccountApplicationCreatedListener iSingleAccountApplicationCreatedListener) {
            this.val$context = context;
            this.val$configFileResourceId = i10;
            this.val$listener = iSingleAccountApplicationCreatedListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            PublicClientApplication.createSingleAccountPublicClientApplication(PublicClientApplicationConfigurationFactory.initializeConfiguration(this.val$context, this.val$configFileResourceId), this.val$listener);
        }
    }

    /* renamed from: com.microsoft.identity.client.PublicClientApplication$7  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass7 implements Runnable {
        final /* synthetic */ File val$configFile;
        final /* synthetic */ Context val$context;
        final /* synthetic */ IPublicClientApplication.ISingleAccountApplicationCreatedListener val$listener;

        AnonymousClass7(Context context, File file, IPublicClientApplication.ISingleAccountApplicationCreatedListener iSingleAccountApplicationCreatedListener) {
            this.val$context = context;
            this.val$configFile = file;
            this.val$listener = iSingleAccountApplicationCreatedListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            PublicClientApplication.createSingleAccountPublicClientApplication(PublicClientApplicationConfigurationFactory.initializeConfiguration(this.val$context, this.val$configFile), this.val$listener);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.client.PublicClientApplication$8  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass8 implements IPublicClientApplication.ApplicationCreatedListener {
        final /* synthetic */ ResultFuture val$future;

        AnonymousClass8(ResultFuture resultFuture) {
            this.val$future = resultFuture;
        }

        @Override // com.microsoft.identity.client.IPublicClientApplication.ApplicationCreatedListener
        public void onCreated(IPublicClientApplication iPublicClientApplication) {
            this.val$future.setResult(new AsyncResult(iPublicClientApplication, null));
        }

        @Override // com.microsoft.identity.client.IPublicClientApplication.ApplicationCreatedListener
        public void onError(MsalException msalException) {
            this.val$future.setResult(new AsyncResult(null, msalException));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.client.PublicClientApplication$9  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass9 implements CommandCallback<Boolean, BaseException> {
        final /* synthetic */ PublicClientApplicationConfiguration val$config;
        final /* synthetic */ IPublicClientApplication.ApplicationCreatedListener val$listener;

        AnonymousClass9(IPublicClientApplication.ApplicationCreatedListener applicationCreatedListener, PublicClientApplicationConfiguration publicClientApplicationConfiguration) {
            this.val$listener = applicationCreatedListener;
            this.val$config = publicClientApplicationConfiguration;
        }

        @Override // com.microsoft.identity.common.java.util.TaskCompletedCallbackWithError
        public void onError(BaseException baseException) {
            this.val$listener.onError(MsalExceptionAdapter.msalExceptionFromBaseException(baseException));
        }

        @Override // com.microsoft.identity.common.java.util.TaskCompletedCallback
        public void onTaskCompleted(Boolean bool) {
            this.val$config.setIsSharedDevice(bool.booleanValue());
            try {
                if (this.val$config.getAccountMode() != AccountMode.SINGLE && !bool.booleanValue()) {
                    this.val$listener.onCreated(new MultipleAccountPublicClientApplication(this.val$config));
                }
                this.val$listener.onCreated(new SingleAccountPublicClientApplication(this.val$config));
            } catch (MsalClientException e10) {
                this.val$listener.onError(e10);
            }
        }

        @Override // com.microsoft.identity.common.java.commands.CommandCallback
        public void onCancel() {
        }
    }

    /* loaded from: classes4.dex */
    public interface BrokerDeviceModeCallback {
        void onError(MsalException msalException);

        void onGetMode(boolean z10);
    }

    /* loaded from: classes4.dex */
    static class NONNULL_CONSTANTS {
        static final String ACCOUNT = "account";
        static final String ACTIVITY = "activity";
        static final String AUTHORITY = "authority";
        static final String CALLBACK = "callback";
        static final String CLIENT_ID = "client_id";
        static final String CONFIG_FILE = "config_file";
        static final String CONTEXT = "context";
        static final String LISTENER = "listener";
        static final String NULL_ERROR_SUFFIX = " cannot be null or empty";
        static final String REDIRECT_URI = "redirect_uri";
        static final String SCOPES = "scopes";

        NONNULL_CONSTANTS() {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public PublicClientApplication(PublicClientApplicationConfiguration publicClientApplicationConfiguration) {
        this.mPublicClientConfiguration = publicClientApplicationConfiguration;
        initializeApplication();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MsalException baseExceptionToMsalException(BaseException baseException) {
        if ("no_account_found".equalsIgnoreCase(baseException.getErrorCode())) {
            return new MsalUiRequiredException("no_account_found", "The supplied account could not be located.");
        }
        return new MsalClientException(baseException.getErrorCode(), baseException.getMessage());
    }

    private void checkInternetPermission() {
        PackageManager packageManager = this.mPublicClientConfiguration.getAppContext().getPackageManager();
        if (packageManager.checkPermission(INTERNET_PERMISSION, this.mPublicClientConfiguration.getAppContext().getPackageName()) == 0 && packageManager.checkPermission(ACCESS_NETWORK_STATE_PERMISSION, this.mPublicClientConfiguration.getAppContext().getPackageName()) == 0) {
            return;
        }
        throw new IllegalStateException("android.permission.Internet or android.permission.ACCESS_NETWORK_STATE is missing");
    }

    public static void create(Context context, int i10, IPublicClientApplication.ApplicationCreatedListener applicationCreatedListener) {
        MsalUtils.validateNonNullArgument(context, "context");
        MsalUtils.validateNonNullArgument(applicationCreatedListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        runOnBackground(new AnonymousClass1(context, i10, applicationCreatedListener));
    }

    private GenerateShrCommand createGenerateShrCommand(IAccount iAccount, PoPAuthenticationScheme poPAuthenticationScheme, CommandCallback<GenerateShrResult, BaseException> commandCallback, String str) {
        PublicClientApplicationConfiguration publicClientApplicationConfiguration = this.mPublicClientConfiguration;
        return new GenerateShrCommand(CommandParametersAdapter.createGenerateShrCommandParameters(publicClientApplicationConfiguration, publicClientApplicationConfiguration.getOAuth2TokenCache(), ((Account) iAccount).getHomeAccountId(), poPAuthenticationScheme), MSALControllerFactory.getAllControllers(this.mPublicClientConfiguration.getAppContext(), this.mPublicClientConfiguration.getDefaultAuthority(), this.mPublicClientConfiguration), commandCallback, str);
    }

    public static void createMultipleAccountPublicClientApplication(Context context, int i10, IPublicClientApplication.IMultipleAccountApplicationCreatedListener iMultipleAccountApplicationCreatedListener) {
        MsalUtils.validateNonNullArgument(context, "context");
        MsalUtils.validateNonNullArgument(iMultipleAccountApplicationCreatedListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        runOnBackground(new AnonymousClass4(context, i10, iMultipleAccountApplicationCreatedListener));
    }

    public static void createSingleAccountPublicClientApplication(Context context, int i10, IPublicClientApplication.ISingleAccountApplicationCreatedListener iSingleAccountApplicationCreatedListener) {
        MsalUtils.validateNonNullArgument(context, "context");
        MsalUtils.validateNonNullArgument(iSingleAccountApplicationCreatedListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        runOnBackground(new AnonymousClass6(context, i10, iSingleAccountApplicationCreatedListener));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static CommandCallback<List<ICacheRecord>, BaseException> getLoadAccountsCallback(IPublicClientApplication.LoadAccountsCallback loadAccountsCallback) {
        return new AnonymousClass17(loadAccountsCallback);
    }

    private OAuth2TokenCache<?, ?, ?> getOAuth2TokenCache() {
        return MsalOAuth2TokenCache.create(AndroidPlatformComponents.createFromContext(this.mPublicClientConfiguration.getAppContext()));
    }

    public static String getSdkVersion() {
        return BuildConfig.VERSION_NAME;
    }

    private void initializeApplication() {
        Context appContext = this.mPublicClientConfiguration.getAppContext();
        setupTelemetry(appContext, this.mPublicClientConfiguration);
        AzureActiveDirectory.setEnvironment(this.mPublicClientConfiguration.getEnvironment());
        Authority.addKnownAuthorities(this.mPublicClientConfiguration.getAuthorities());
        initializeLoggerSettings(this.mPublicClientConfiguration.getLoggerConfiguration());
        initializeTokenSharingLibrary();
        this.mPublicClientConfiguration.checkIntentFilterAddedToAppManifestForBrokerFlow();
        checkInternetPermission();
        HttpCache.initialize(appContext.getCacheDir());
        com.microsoft.identity.common.logging.Logger.info(TAG + ":initializeApplication", "Create new public client application.");
    }

    private void initializeLoggerSettings(LoggerConfiguration loggerConfiguration) {
        if (loggerConfiguration != null) {
            Logger.LogLevel logLevel = loggerConfiguration.getLogLevel();
            boolean isPiiEnabled = loggerConfiguration.isPiiEnabled();
            boolean isLogcatEnabled = loggerConfiguration.isLogcatEnabled();
            Logger logger = Logger.getInstance();
            if (logLevel != null) {
                logger.setLogLevel(logLevel);
            }
            logger.setEnablePII(isPiiEnabled);
            logger.setEnableLogcatLog(isLogcatEnabled);
        }
    }

    private void initializeTokenSharingLibrary() {
        if (this.mPublicClientConfiguration.getOAuth2TokenCache() instanceof MsalOAuth2TokenCache) {
            this.mTokenShareUtility = new TokenShareUtility(this.mPublicClientConfiguration.getClientId(), this.mPublicClientConfiguration.getRedirectUri(), (MsalOAuth2TokenCache) this.mPublicClientConfiguration.getOAuth2TokenCache());
            return;
        }
        throw new IllegalStateException("TSL support mandates use of the MsalOAuth2TokenCache");
    }

    private static boolean isAccountHomeTenant(Map<String, ?> map, String str) {
        if (map != null && !map.isEmpty()) {
            return map.get("tid").equals(str);
        }
        return false;
    }

    private static void runOnBackground(Runnable runnable) {
        new Thread(runnable).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.microsoft.identity.common.java.dto.AccountRecord selectAccountRecordForTokenRequest(com.microsoft.identity.client.PublicClientApplicationConfiguration r9, com.microsoft.identity.client.TokenParameters r10) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.identity.client.PublicClientApplication.selectAccountRecordForTokenRequest(com.microsoft.identity.client.PublicClientApplicationConfiguration, com.microsoft.identity.client.TokenParameters):com.microsoft.identity.common.java.dto.AccountRecord");
    }

    private void setupTelemetry(Context context, PublicClientApplicationConfiguration publicClientApplicationConfiguration) {
        String str = TAG + ":setupTelemetry";
        if (publicClientApplicationConfiguration.getTelemetryConfiguration() != null) {
            com.microsoft.identity.common.logging.Logger.verbose(str, "Telemetry configuration is set. Telemetry is enabled.");
        } else {
            com.microsoft.identity.common.logging.Logger.verbose(str, "Telemetry configuration is null. Telemetry is disabled.");
        }
        new Telemetry.Builder().withContext(context).defaultConfiguration(publicClientApplicationConfiguration.getTelemetryConfiguration()).build();
    }

    public static void showExpectedMsalRedirectUriInfo(Activity activity) {
        activity.startActivity(BrokerHelperActivity.createStartIntent(activity.getApplicationContext()));
    }

    private static void validateAccountModeConfiguration(PublicClientApplicationConfiguration publicClientApplicationConfiguration) {
        String str = TAG + ":validateAccountModeConfiguration";
        if (publicClientApplicationConfiguration.getAccountMode() == AccountMode.SINGLE && publicClientApplicationConfiguration.getDefaultAuthority() != null && (publicClientApplicationConfiguration.getDefaultAuthority() instanceof AzureActiveDirectoryB2CAuthority)) {
            com.microsoft.identity.common.logging.Logger.warn(str, "Warning! B2C applications should use MultipleAccountPublicClientApplication. Use of SingleAccount mode with multiple IEF policies is unsupported.");
            if (publicClientApplicationConfiguration.getAuthorities().size() > 1) {
                throw new MsalClientException(MsalClientException.SAPCA_USE_WITH_MULTI_POLICY_B2C);
            }
        }
    }

    private void validateBrokerNotInUse() {
        if (!MSALControllerFactory.brokerEligible(this.mPublicClientConfiguration.getAppContext(), this.mPublicClientConfiguration.getDefaultAuthority(), this.mPublicClientConfiguration)) {
            return;
        }
        throw new MsalClientException("Cannot perform this action - broker is enabled.");
    }

    @Override // com.microsoft.identity.client.IPublicClientApplication
    @Deprecated
    public void acquireToken(Activity activity, String[] strArr, AuthenticationCallback authenticationCallback) {
        acquireTokenInternal(buildAcquireTokenParameters(activity, (Fragment) null, Arrays.asList(strArr), (IAccount) null, (Prompt) null, (List<Map.Entry<String, String>>) null, (String[]) null, (String) null, authenticationCallback, (String) null, (ClaimsRequest) null), PublicApiId.PCA_ACQUIRE_TOKEN_WITH_ACTIVITY_SCOPES_CALLBACK);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void acquireTokenInternal(AcquireTokenParameters acquireTokenParameters, String str) {
        sBackgroundExecutor.submit(OtelContextExtension.wrap(new AnonymousClass14(acquireTokenParameters, str)));
    }

    @Override // com.microsoft.identity.client.IPublicClientApplication
    public IAuthenticationResult acquireTokenSilent(AcquireTokenSilentParameters acquireTokenSilentParameters) {
        return acquireTokenSilentInternal(acquireTokenSilentParameters, PublicApiId.PCA_ACQUIRE_TOKEN_SILENT_WITH_PARAMETERS);
    }

    @Override // com.microsoft.identity.client.IPublicClientApplication
    public void acquireTokenSilentAsync(AcquireTokenSilentParameters acquireTokenSilentParameters) {
        acquireTokenSilentAsyncInternal(acquireTokenSilentParameters, PublicApiId.PCA_ACQUIRE_TOKEN_SILENT_ASYNC_WITH_PARAMETERS);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void acquireTokenSilentAsyncInternal(AcquireTokenSilentParameters acquireTokenSilentParameters, String str) {
        sBackgroundExecutor.submit(OtelContextExtension.wrap(new AnonymousClass15(acquireTokenSilentParameters, str)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public IAuthenticationResult acquireTokenSilentInternal(AcquireTokenSilentParameters acquireTokenSilentParameters, String str) {
        if (acquireTokenSilentParameters.getCallback() == null) {
            ResultFuture resultFuture = new ResultFuture();
            acquireTokenSilentParameters.setCallback(new AnonymousClass16(resultFuture));
            acquireTokenSilentAsyncInternal(acquireTokenSilentParameters, str);
            try {
                AsyncResult asyncResult = (AsyncResult) resultFuture.get();
                if (asyncResult.getSuccess()) {
                    return (IAuthenticationResult) asyncResult.getResult();
                }
                throw asyncResult.getException();
            } catch (ExecutionException e10) {
                throw new MsalClientException("unknown_error", "Unexpected error while acquiring token.", e10);
            }
        }
        throw new IllegalArgumentException("Do not provide callback for synchronous methods");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public IAuthenticationResult acquireTokenSilentSyncInternal(String[] strArr, String str, IAccount iAccount, boolean z10, String str2) {
        MsalUtils.throwOnMainThread("acquireTokenSilent");
        ResultFuture resultFuture = new ResultFuture();
        acquireTokenSilentAsyncInternal(buildAcquireTokenSilentParameters(strArr, iAccount, str, z10, null, new AnonymousClass23(resultFuture)), str2);
        try {
            AsyncResult asyncResult = (AsyncResult) resultFuture.get();
            if (asyncResult.getSuccess()) {
                return (IAuthenticationResult) asyncResult.getResult();
            }
            throw asyncResult.getException();
        } catch (ExecutionException e10) {
            throw new MsalClientException("unknown_error", "Unexpected error while acquiring token.", e10);
        }
    }

    @Override // com.microsoft.identity.client.IPublicClientApplication
    public void acquireTokenWithDeviceCode(List<String> list, IPublicClientApplication.DeviceCodeFlowCallback deviceCodeFlowCallback) {
        PublicClientApplicationConfiguration publicClientApplicationConfiguration = this.mPublicClientConfiguration;
        CommandDispatcher.submitSilent(new DeviceCodeFlowCommand(CommandParametersAdapter.createDeviceCodeFlowCommandParameters(publicClientApplicationConfiguration, publicClientApplicationConfiguration.getOAuth2TokenCache(), list), new LocalMSALController(), getDeviceCodeFlowCommandCallback(deviceCodeFlowCallback), PublicApiId.DEVICE_CODE_FLOW_WITH_CALLBACK));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AcquireTokenParameters buildAcquireTokenParameters(Activity activity, Fragment fragment, List<String> list, IAccount iAccount, Prompt prompt, List<Map.Entry<String, String>> list2, String[] strArr, String str, AuthenticationCallback authenticationCallback, String str2, ClaimsRequest claimsRequest) {
        MsalUtils.validateNonNullArgument(activity, "activity");
        MsalUtils.validateNonNullArgument(list, "scopes");
        MsalUtils.validateNonNullArgument(authenticationCallback, "callback");
        AcquireTokenParameters.Builder withAuthorizationQueryStringParameters = new AcquireTokenParameters.Builder().startAuthorizationFromActivity(activity).withFragment(fragment).forAccount(iAccount).withScopes(list).withPrompt(prompt).withAuthorizationQueryStringParameters(list2);
        if (strArr == null) {
            strArr = new String[0];
        }
        return withAuthorizationQueryStringParameters.withOtherScopesToAuthorize(Arrays.asList(strArr)).fromAuthority(str).withCallback(authenticationCallback).withLoginHint(str2).withClaims(claimsRequest).build();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AcquireTokenSilentParameters buildAcquireTokenSilentParameters(String[] strArr, IAccount iAccount, String str, boolean z10, ClaimsRequest claimsRequest, SilentAuthenticationCallback silentAuthenticationCallback) {
        MsalUtils.validateNonNullArgument(iAccount, "account");
        MsalUtils.validateNonNullArgument(silentAuthenticationCallback, "callback");
        return new AcquireTokenSilentParameters.Builder().withScopes(Arrays.asList(strArr)).forAccount(iAccount).fromAuthority(str).forceRefresh(z10).withClaims(claimsRequest).withCallback(silentAuthenticationCallback).build();
    }

    @Override // com.microsoft.identity.client.IPublicClientApplication
    public String generateSignedHttpRequest(IAccount iAccount, PoPAuthenticationScheme poPAuthenticationScheme) {
        ResultFuture resultFuture = new ResultFuture();
        CommandDispatcher.submitSilent(createGenerateShrCommand(iAccount, poPAuthenticationScheme, new AnonymousClass12(resultFuture), PublicApiId.PCA_GENERATE_SIGNED_HTTP_REQUEST));
        try {
            AsyncResult asyncResult = (AsyncResult) resultFuture.get();
            if (asyncResult.getSuccess()) {
                return ((GenerateShrResult) asyncResult.getResult()).getShr();
            }
            throw asyncResult.getException();
        } catch (InterruptedException | ExecutionException e10) {
            throw new MsalClientException("unknown_error", "Unexpected error while generating SHR.", e10);
        }
    }

    protected CommandCallback getCommandCallback(SilentAuthenticationCallback silentAuthenticationCallback, TokenParameters tokenParameters) {
        return new AnonymousClass18(tokenParameters, silentAuthenticationCallback);
    }

    @Override // com.microsoft.identity.client.IPublicClientApplication
    public PublicClientApplicationConfiguration getConfiguration() {
        return this.mPublicClientConfiguration;
    }

    protected DeviceCodeFlowCommandCallback getDeviceCodeFlowCommandCallback(IPublicClientApplication.DeviceCodeFlowCallback deviceCodeFlowCallback) {
        return new AnonymousClass19(deviceCodeFlowCallback);
    }

    @Override // com.microsoft.identity.client.ITokenShare, com.microsoft.identity.common.adal.internal.tokensharing.ITokenShareInternal
    public String getMsaFamilyRefreshToken(String str) {
        return getMsaFamilyRefreshTokenWithMetadata(str).getRefreshToken();
    }

    @Override // com.microsoft.identity.client.ITokenShare, com.microsoft.identity.common.adal.internal.tokensharing.ITokenShareInternal
    public String getOrgIdFamilyRefreshToken(String str) {
        return getOrgIdFamilyRefreshTokenWithMetadata(str).getRefreshToken();
    }

    @Override // com.microsoft.identity.client.IPublicClientApplication
    public boolean isSharedDevice() {
        return this.mPublicClientConfiguration.getIsSharedDevice();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void performMigration(TokenMigrationCallback tokenMigrationCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put(this.mPublicClientConfiguration.getClientId(), this.mPublicClientConfiguration.getRedirectUri());
        AdalMigrationAdapter adalMigrationAdapter = new AdalMigrationAdapter(this.mPublicClientConfiguration.getAppContext(), hashMap, false);
        if (adalMigrationAdapter.getMigrationStatus()) {
            tokenMigrationCallback.onMigrationFinished(0);
            return;
        }
        new TokenMigrationUtility()._import(adalMigrationAdapter, new SharedPreferencesFileManager(this.mPublicClientConfiguration.getAppContext(), "com.microsoft.aad.adal.cache", new AndroidAuthSdkStorageEncryptionManager(this.mPublicClientConfiguration.getAppContext(), null)).getAll(), (IShareSingleSignOnState) this.mPublicClientConfiguration.getOAuth2TokenCache(), tokenMigrationCallback);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void postAuthResult(ILocalAuthenticationResult iLocalAuthenticationResult, TokenParameters tokenParameters, SilentAuthenticationCallback silentAuthenticationCallback) {
        if (silentAuthenticationCallback != null) {
            List<String> declinedScopes = AuthenticationResultAdapter.getDeclinedScopes(Arrays.asList(iLocalAuthenticationResult.getScope()), tokenParameters.getScopes());
            if (!declinedScopes.isEmpty()) {
                silentAuthenticationCallback.onError(AuthenticationResultAdapter.declinedScopeExceptionFromResult(iLocalAuthenticationResult, declinedScopes, tokenParameters));
                return;
            } else {
                silentAuthenticationCallback.onSuccess(AuthenticationResultAdapter.adapt(iLocalAuthenticationResult));
                return;
            }
        }
        throw new IllegalStateException("callback cannot be null or empty");
    }

    @Override // com.microsoft.identity.client.ITokenShare, com.microsoft.identity.common.adal.internal.tokensharing.ITokenShareInternal
    public void saveMsaFamilyRefreshToken(String str) {
        MsalUtils.validateNonNullArgument(str, "refreshToken");
        try {
            this.mTokenShareUtility.saveMsaFamilyRefreshToken(str);
        } catch (Exception e10) {
            throw new MsalClientException(ClientException.TOKEN_SHARING_MSA_PERSISTENCE_ERROR, TSL_MSG_FAILED_TO_SAVE, e10);
        }
    }

    @Override // com.microsoft.identity.client.ITokenShare, com.microsoft.identity.common.adal.internal.tokensharing.ITokenShareInternal
    public void saveOrgIdFamilyRefreshToken(String str) {
        MsalUtils.validateNonNullArgument(str, "SsoStateSerializerBlob");
        validateBrokerNotInUse();
        try {
            this.mTokenShareUtility.saveOrgIdFamilyRefreshToken(str);
        } catch (Exception e10) {
            throw new MsalClientException(ClientException.TOKEN_SHARING_DESERIALIZATION_ERROR, TSL_MSG_FAILED_TO_SAVE, e10);
        }
    }

    protected void validateAcquireTokenParameters(AcquireTokenParameters acquireTokenParameters) {
        Activity activity = acquireTokenParameters.getActivity();
        List<String> scopes = acquireTokenParameters.getScopes();
        AuthenticationCallback callback = acquireTokenParameters.getCallback();
        MsalUtils.validateNonNullArg(activity, "activity");
        MsalUtils.validateNonNullArg(scopes, "scopes");
        MsalUtils.validateNonNullArg(callback, "callback");
    }

    protected void validateAcquireTokenSilentParameters(AcquireTokenSilentParameters acquireTokenSilentParameters) {
        String authority = acquireTokenSilentParameters.getAuthority();
        IAccount account = acquireTokenSilentParameters.getAccount();
        List<String> scopes = acquireTokenSilentParameters.getScopes();
        SilentAuthenticationCallback callback = acquireTokenSilentParameters.getCallback();
        MsalUtils.validateNonNullArg(authority, "authority");
        MsalUtils.validateNonNullArg(account, "account");
        MsalUtils.validateNonNullArg(callback, "callback");
        MsalUtils.validateNonNullArg(scopes, "scopes");
    }

    /* loaded from: classes4.dex */
    protected class AccountMatcher {
        private final AccountMatcher[] mDelegateMatchers;

        AccountMatcher() {
            this.mDelegateMatchers = new AccountMatcher[0];
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean matches(String str, IAccount iAccount) {
            boolean z10 = false;
            for (AccountMatcher accountMatcher : this.mDelegateMatchers) {
                z10 = accountMatcher.matches(str, iAccount);
                if (z10) {
                    break;
                }
            }
            return z10;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public AccountMatcher(AccountMatcher... accountMatcherArr) {
            this.mDelegateMatchers = accountMatcherArr;
        }
    }

    @Override // com.microsoft.identity.client.ITokenShare, com.microsoft.identity.common.adal.internal.tokensharing.ITokenShareInternal
    public TokenShareResult getMsaFamilyRefreshTokenWithMetadata(String str) {
        MsalUtils.validateNonNullArgument(str, "identifier");
        validateBrokerNotInUse();
        try {
            return new TokenShareResult(this.mTokenShareUtility.getMsaFamilyRefreshTokenWithMetadata(str));
        } catch (Exception e10) {
            throw new MsalClientException(ClientException.TOKEN_CACHE_ITEM_NOT_FOUND, TSM_MSG_FAILED_TO_RETRIEVE, e10);
        }
    }

    @Override // com.microsoft.identity.client.ITokenShare, com.microsoft.identity.common.adal.internal.tokensharing.ITokenShareInternal
    public TokenShareResult getOrgIdFamilyRefreshTokenWithMetadata(String str) {
        MsalUtils.validateNonNullArgument(str, "identifier");
        validateBrokerNotInUse();
        try {
            return new TokenShareResult(this.mTokenShareUtility.getOrgIdFamilyRefreshTokenWithMetadata(str));
        } catch (Exception e10) {
            throw new MsalClientException(ClientException.TOKEN_CACHE_ITEM_NOT_FOUND, TSM_MSG_FAILED_TO_RETRIEVE, e10);
        }
    }

    public static void create(Context context, File file, IPublicClientApplication.ApplicationCreatedListener applicationCreatedListener) {
        MsalUtils.validateNonNullArgument(context, "context");
        MsalUtils.validateNonNullArgument(applicationCreatedListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        runOnBackground(new AnonymousClass2(context, file, applicationCreatedListener));
    }

    public static void createMultipleAccountPublicClientApplication(Context context, File file, IPublicClientApplication.IMultipleAccountApplicationCreatedListener iMultipleAccountApplicationCreatedListener) {
        MsalUtils.validateNonNullArgument(context, "context");
        MsalUtils.validateNonNullArgument(iMultipleAccountApplicationCreatedListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        runOnBackground(new AnonymousClass5(context, file, iMultipleAccountApplicationCreatedListener));
    }

    public static void createSingleAccountPublicClientApplication(Context context, File file, IPublicClientApplication.ISingleAccountApplicationCreatedListener iSingleAccountApplicationCreatedListener) {
        MsalUtils.validateNonNullArgument(context, "context");
        MsalUtils.validateNonNullArgument(file, "config_file");
        MsalUtils.validateNonNullArgument(iSingleAccountApplicationCreatedListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        runOnBackground(new AnonymousClass7(context, file, iSingleAccountApplicationCreatedListener));
    }

    @Override // com.microsoft.identity.client.IPublicClientApplication
    public void acquireToken(AcquireTokenParameters acquireTokenParameters) {
        acquireTokenInternal(acquireTokenParameters, PublicApiId.PCA_ACQUIRE_TOKEN_WITH_PARAMETERS);
    }

    public static void create(Context context, String str, String str2, String str3, IPublicClientApplication.ApplicationCreatedListener applicationCreatedListener) {
        MsalUtils.validateNonNullArgument(context, "context");
        MsalUtils.validateNonNullArgument(str, "client_id");
        MsalUtils.validateNonNullArgument(str3, "redirect_uri");
        MsalUtils.validateNonNullArgument(applicationCreatedListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        runOnBackground(new AnonymousClass3(context, str, str2, str3, applicationCreatedListener));
    }

    public static IMultipleAccountPublicClientApplication createMultipleAccountPublicClientApplication(Context context, int i10) {
        MsalUtils.validateNonNullArgument(context, "context");
        return createMultipleAccountPublicClientApplication(PublicClientApplicationConfigurationFactory.initializeConfiguration(context, i10));
    }

    @Override // com.microsoft.identity.client.IPublicClientApplication
    @Deprecated
    public void acquireTokenWithDeviceCode(String[] strArr, IPublicClientApplication.DeviceCodeFlowCallback deviceCodeFlowCallback) {
        PublicClientApplicationConfiguration publicClientApplicationConfiguration = this.mPublicClientConfiguration;
        CommandDispatcher.submitSilent(new DeviceCodeFlowCommand(CommandParametersAdapter.createDeviceCodeFlowCommandParameters(publicClientApplicationConfiguration, publicClientApplicationConfiguration.getOAuth2TokenCache(), Arrays.asList(strArr)), new LocalMSALController(), getDeviceCodeFlowCommandCallback(deviceCodeFlowCallback), PublicApiId.DEVICE_CODE_FLOW_WITH_CALLBACK));
    }

    public static ISingleAccountPublicClientApplication createSingleAccountPublicClientApplication(Context context, int i10) {
        MsalUtils.validateNonNullArgument(context, "context");
        return createSingleAccountPublicClientApplication(PublicClientApplicationConfigurationFactory.initializeConfiguration(context, i10));
    }

    @Override // com.microsoft.identity.client.IPublicClientApplication
    public void generateSignedHttpRequest(IAccount iAccount, PoPAuthenticationScheme poPAuthenticationScheme, IPublicClientApplication.SignedHttpRequestRequestCallback signedHttpRequestRequestCallback) {
        try {
            CommandDispatcher.submitSilent(createGenerateShrCommand(iAccount, poPAuthenticationScheme, new AnonymousClass13(signedHttpRequestRequestCallback), PublicApiId.PCA_GENERATE_SIGNED_HTTP_REQUEST_ASYNC));
        } catch (MsalClientException e10) {
            signedHttpRequestRequestCallback.onError((MsalException) new MsalClientException("unknown_error", "Unexpected error while generating SHR.", e10));
        }
    }

    public static IMultipleAccountPublicClientApplication createMultipleAccountPublicClientApplication(Context context, File file) {
        MsalUtils.validateNonNullArgument(context, "context");
        MsalUtils.validateNonNullArgument(file, "configFile");
        return createMultipleAccountPublicClientApplication(PublicClientApplicationConfigurationFactory.initializeConfiguration(context, file));
    }

    public static ISingleAccountPublicClientApplication createSingleAccountPublicClientApplication(Context context, File file) {
        MsalUtils.validateNonNullArgument(context, "context");
        return createSingleAccountPublicClientApplication(PublicClientApplicationConfigurationFactory.initializeConfiguration(context, file));
    }

    public static IPublicClientApplication create(Context context, int i10) {
        MsalUtils.validateNonNullArgument(context, "context");
        return create(PublicClientApplicationConfigurationFactory.initializeConfiguration(context, i10));
    }

    private static IPublicClientApplication create(PublicClientApplicationConfiguration publicClientApplicationConfiguration) {
        MsalUtils.validateNonNullArgument(publicClientApplicationConfiguration, "configuration");
        MsalUtils.throwOnMainThread("createPublicClientApplication");
        ResultFuture resultFuture = new ResultFuture();
        create(publicClientApplicationConfiguration, (String) null, (String) null, (String) null, new AnonymousClass8(resultFuture));
        try {
            AsyncResult asyncResult = (AsyncResult) resultFuture.get();
            if (asyncResult.getSuccess()) {
                return (IPublicClientApplication) asyncResult.getResult();
            }
            throw asyncResult.getException();
        } catch (ExecutionException e10) {
            throw new MsalClientException("unknown_error", "Unexpected error while initializing PCA.", e10);
        }
    }

    private static IMultipleAccountPublicClientApplication createMultipleAccountPublicClientApplication(PublicClientApplicationConfiguration publicClientApplicationConfiguration) {
        AccountMode accountMode = publicClientApplicationConfiguration.getAccountMode();
        AccountMode accountMode2 = AccountMode.MULTIPLE;
        if (accountMode == accountMode2) {
            IPublicClientApplication create = create(publicClientApplicationConfiguration);
            if (create instanceof IMultipleAccountPublicClientApplication) {
                return (IMultipleAccountPublicClientApplication) create;
            }
            if (publicClientApplicationConfiguration.getAccountMode() == accountMode2 && create.isSharedDevice()) {
                throw new MsalClientException(ErrorStrings.MULTIPLE_ACCOUNT_PCA_INIT_FAIL_ON_SHARED_DEVICE_ERROR_CODE, ErrorStrings.MULTIPLE_ACCOUNT_PCA_INIT_FAIL_ON_SHARED_DEVICE_ERROR_MESSAGE);
            }
            throw new MsalClientException(ErrorStrings.MULTIPLE_ACCOUNT_PCA_INIT_FAIL_UNKNOWN_REASON_ERROR_CODE, ErrorStrings.MULTIPLE_ACCOUNT_PCA_INIT_FAIL_UNKNOWN_REASON_ERROR_MESSAGE);
        }
        throw new MsalClientException(ErrorStrings.MULTIPLE_ACCOUNT_PCA_INIT_FAIL_ACCOUNT_MODE_ERROR_CODE, ErrorStrings.MULTIPLE_ACCOUNT_PCA_INIT_FAIL_ACCOUNT_MODE_ERROR_MESSAGE);
    }

    private static ISingleAccountPublicClientApplication createSingleAccountPublicClientApplication(PublicClientApplicationConfiguration publicClientApplicationConfiguration) {
        IPublicClientApplication create = create(publicClientApplicationConfiguration);
        if (create instanceof ISingleAccountPublicClientApplication) {
            return (ISingleAccountPublicClientApplication) create;
        }
        if (publicClientApplicationConfiguration.getAccountMode() != AccountMode.SINGLE) {
            throw new MsalClientException(ErrorStrings.SINGLE_ACCOUNT_PCA_INIT_FAIL_ACCOUNT_MODE_ERROR_CODE, ErrorStrings.SINGLE_ACCOUNT_PCA_INIT_FAIL_ACCOUNT_MODE_ERROR_MESSAGE);
        }
        throw new MsalClientException(ErrorStrings.SINGLE_ACCOUNT_PCA_INIT_FAIL_UNKNOWN_REASON_ERROR_CODE, ErrorStrings.SINGLE_ACCOUNT_PCA_INIT_FAIL_UNKNOWN_REASON_ERROR_MESSAGE);
    }

    @Deprecated
    AcquireTokenParameters buildAcquireTokenParameters(Activity activity, Fragment fragment, String[] strArr, IAccount iAccount, Prompt prompt, List<Map.Entry<String, String>> list, String[] strArr2, String str, AuthenticationCallback authenticationCallback, String str2, ClaimsRequest claimsRequest) {
        MsalUtils.validateNonNullArgument(activity, "activity");
        MsalUtils.validateNonNullArgument(strArr, "scopes");
        MsalUtils.validateNonNullArgument(authenticationCallback, "callback");
        AcquireTokenParameters.Builder withAuthorizationQueryStringParameters = new AcquireTokenParameters.Builder().startAuthorizationFromActivity(activity).withFragment(fragment).forAccount(iAccount).withScopes(Arrays.asList(strArr)).withPrompt(prompt).withAuthorizationQueryStringParameters(list);
        if (strArr2 == null) {
            strArr2 = new String[0];
        }
        return withAuthorizationQueryStringParameters.withOtherScopesToAuthorize(Arrays.asList(strArr2)).fromAuthority(str).withCallback(authenticationCallback).withLoginHint(str2).withClaims(claimsRequest).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void createSingleAccountPublicClientApplication(PublicClientApplicationConfiguration publicClientApplicationConfiguration, IPublicClientApplication.ISingleAccountApplicationCreatedListener iSingleAccountApplicationCreatedListener) {
        create(publicClientApplicationConfiguration, (String) null, (String) null, (String) null, new AnonymousClass11(iSingleAccountApplicationCreatedListener));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void createMultipleAccountPublicClientApplication(PublicClientApplicationConfiguration publicClientApplicationConfiguration, IPublicClientApplication.IMultipleAccountApplicationCreatedListener iMultipleAccountApplicationCreatedListener) {
        create(publicClientApplicationConfiguration, (String) null, (String) null, (String) null, new AnonymousClass10(iMultipleAccountApplicationCreatedListener));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void create(PublicClientApplicationConfiguration publicClientApplicationConfiguration, String str, String str2, String str3, IPublicClientApplication.ApplicationCreatedListener applicationCreatedListener) {
        if (str != null) {
            publicClientApplicationConfiguration.setClientId(str);
        }
        if (str2 != null) {
            publicClientApplicationConfiguration.getAuthorities().clear();
            Authority authorityFromAuthorityUrl = Authority.getAuthorityFromAuthorityUrl(str2);
            authorityFromAuthorityUrl.setDefault(Boolean.TRUE);
            publicClientApplicationConfiguration.getAuthorities().add(authorityFromAuthorityUrl);
        }
        if (str3 != null) {
            publicClientApplicationConfiguration.setRedirectUri(str3);
        }
        try {
            validateAccountModeConfiguration(publicClientApplicationConfiguration);
            try {
                CommandDispatcher.submitSilent(new GetDeviceModeCommand(CommandParametersAdapter.createCommandParameters(publicClientApplicationConfiguration, publicClientApplicationConfiguration.getOAuth2TokenCache()), MSALControllerFactory.getDefaultController(publicClientApplicationConfiguration.getAppContext(), publicClientApplicationConfiguration.getDefaultAuthority(), publicClientApplicationConfiguration), new AnonymousClass9(applicationCreatedListener, publicClientApplicationConfiguration), PublicApiId.PCA_GET_DEVICE_MODE));
            } catch (MsalClientException e10) {
                applicationCreatedListener.onError(e10);
            }
        } catch (MsalClientException e11) {
            applicationCreatedListener.onError(e11);
        }
    }
}
