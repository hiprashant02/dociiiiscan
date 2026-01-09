package com.microsoft.identity.client;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.microsoft.identity.client.IPublicClientApplication;
import com.microsoft.identity.client.ISingleAccountPublicClientApplication;
import com.microsoft.identity.client.claims.ClaimsRequest;
import com.microsoft.identity.client.exception.MsalClientException;
import com.microsoft.identity.client.exception.MsalException;
import com.microsoft.identity.client.internal.AsyncResult;
import com.microsoft.identity.client.internal.CommandParametersAdapter;
import com.microsoft.identity.client.internal.MsalUtils;
import com.microsoft.identity.client.internal.controllers.MSALControllerFactory;
import com.microsoft.identity.client.internal.controllers.MsalExceptionAdapter;
import com.microsoft.identity.common.adal.internal.util.JsonExtensions;
import com.microsoft.identity.common.adal.internal.util.StringExtensions;
import com.microsoft.identity.common.crypto.AndroidAuthSdkStorageEncryptionManager;
import com.microsoft.identity.common.internal.cache.SharedPreferencesFileManager;
import com.microsoft.identity.common.internal.commands.DeviceCodeFlowCommandCallback;
import com.microsoft.identity.common.internal.commands.GetCurrentAccountCommand;
import com.microsoft.identity.common.internal.commands.RemoveCurrentAccountCommand;
import com.microsoft.identity.common.internal.migration.TokenMigrationCallback;
import com.microsoft.identity.common.java.cache.ICacheRecord;
import com.microsoft.identity.common.java.commands.CommandCallback;
import com.microsoft.identity.common.java.controllers.CommandDispatcher;
import com.microsoft.identity.common.java.dto.AccountRecord;
import com.microsoft.identity.common.java.eststelemetry.PublicApiId;
import com.microsoft.identity.common.java.exception.BaseException;
import com.microsoft.identity.common.java.result.ILocalAuthenticationResult;
import com.microsoft.identity.common.java.result.LocalAuthenticationResult;
import com.microsoft.identity.common.java.util.ResultFuture;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
/* loaded from: classes4.dex */
public class SingleAccountPublicClientApplication extends PublicClientApplication implements ISingleAccountPublicClientApplication {
    public static final String CURRENT_ACCOUNT_SHARED_PREFERENCE_KEY = "com.microsoft.identity.client.single_account_credential_cache.current_account";
    public static final String SINGLE_ACCOUNT_CREDENTIAL_SHARED_PREFERENCES = "com.microsoft.identity.client.single_account_credential_cache";
    private static final String TAG = "SingleAccountPublicClientApplication";
    private SharedPreferencesFileManager sharedPreferencesFileManager;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.client.SingleAccountPublicClientApplication$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements TokenMigrationCallback {
        final /* synthetic */ ISingleAccountPublicClientApplication.CurrentAccountCallback val$callback;
        final /* synthetic */ String val$publicApiId;

        /* renamed from: com.microsoft.identity.client.SingleAccountPublicClientApplication$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: classes4.dex */
        class C04341 implements CommandCallback<List<ICacheRecord>, BaseException> {
            C04341() {
            }

            @Override // com.microsoft.identity.common.java.util.TaskCompletedCallbackWithError
            public void onError(BaseException baseException) {
                AnonymousClass1.this.val$callback.onError(MsalExceptionAdapter.msalExceptionFromBaseException(baseException));
            }

            @Override // com.microsoft.identity.common.java.util.TaskCompletedCallback
            public void onTaskCompleted(List<ICacheRecord> list) {
                MultiTenantAccount persistedCurrentAccount = SingleAccountPublicClientApplication.this.getPersistedCurrentAccount();
                SingleAccountPublicClientApplication.this.persistCurrentAccount(list);
                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                SingleAccountPublicClientApplication.this.checkCurrentAccountNotifyCallback(anonymousClass1.val$callback, list, persistedCurrentAccount);
            }

            @Override // com.microsoft.identity.common.java.commands.CommandCallback
            public void onCancel() {
            }
        }

        AnonymousClass1(ISingleAccountPublicClientApplication.CurrentAccountCallback currentAccountCallback, String str) {
            this.val$callback = currentAccountCallback;
            this.val$publicApiId = str;
        }

        @Override // com.microsoft.identity.common.internal.migration.TokenMigrationCallback
        public void onMigrationFinished(int i10) {
            PublicClientApplicationConfiguration publicClientApplicationConfiguration = SingleAccountPublicClientApplication.this.mPublicClientConfiguration;
            try {
                CommandDispatcher.submitSilent(new GetCurrentAccountCommand(CommandParametersAdapter.createCommandParameters(publicClientApplicationConfiguration, publicClientApplicationConfiguration.getOAuth2TokenCache()), MSALControllerFactory.getAllControllers(SingleAccountPublicClientApplication.this.mPublicClientConfiguration.getAppContext(), SingleAccountPublicClientApplication.this.mPublicClientConfiguration.getDefaultAuthority(), SingleAccountPublicClientApplication.this.mPublicClientConfiguration), new C04341(), this.val$publicApiId));
            } catch (MsalClientException e10) {
                this.val$callback.onError(e10);
            }
        }
    }

    /* renamed from: com.microsoft.identity.client.SingleAccountPublicClientApplication$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass2 implements ISingleAccountPublicClientApplication.CurrentAccountCallback {
        final /* synthetic */ ResultFuture val$future;

        AnonymousClass2(ResultFuture resultFuture) {
            this.val$future = resultFuture;
        }

        @Override // com.microsoft.identity.client.ISingleAccountPublicClientApplication.CurrentAccountCallback
        public void onAccountChanged(IAccount iAccount, IAccount iAccount2) {
            this.val$future.setResult(new AsyncResult(new CurrentAccountResult(iAccount2, iAccount, false), null));
        }

        @Override // com.microsoft.identity.client.ISingleAccountPublicClientApplication.CurrentAccountCallback
        public void onAccountLoaded(IAccount iAccount) {
            this.val$future.setResult(new AsyncResult(new CurrentAccountResult(iAccount, null, false), null));
        }

        @Override // com.microsoft.identity.client.ISingleAccountPublicClientApplication.CurrentAccountCallback
        public void onError(MsalException msalException) {
            this.val$future.setResult(new AsyncResult(null, msalException));
        }
    }

    /* renamed from: com.microsoft.identity.client.SingleAccountPublicClientApplication$3  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass3 implements CommandCallback<ILocalAuthenticationResult, BaseException> {
        final /* synthetic */ SilentAuthenticationCallback val$authenticationCallback;
        final /* synthetic */ TokenParameters val$tokenParameters;

        AnonymousClass3(SilentAuthenticationCallback silentAuthenticationCallback, TokenParameters tokenParameters) {
            this.val$authenticationCallback = silentAuthenticationCallback;
            this.val$tokenParameters = tokenParameters;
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
            if (this.val$authenticationCallback != null) {
                SingleAccountPublicClientApplication.this.persistCurrentAccount(iLocalAuthenticationResult.getCacheRecordWithTenantProfileData());
                SingleAccountPublicClientApplication.this.postAuthResult(iLocalAuthenticationResult, this.val$tokenParameters, this.val$authenticationCallback);
                return;
            }
            throw new IllegalStateException("callback cannot be null or empty");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.client.SingleAccountPublicClientApplication$4  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass4 implements CommandCallback<Boolean, BaseException> {
        final /* synthetic */ ISingleAccountPublicClientApplication.SignOutCallback val$callback;

        AnonymousClass4(ISingleAccountPublicClientApplication.SignOutCallback signOutCallback) {
            this.val$callback = signOutCallback;
        }

        @Override // com.microsoft.identity.common.java.util.TaskCompletedCallbackWithError
        public void onError(BaseException baseException) {
            this.val$callback.onError(MsalExceptionAdapter.msalExceptionFromBaseException(baseException));
        }

        @Override // com.microsoft.identity.common.java.util.TaskCompletedCallback
        public void onTaskCompleted(Boolean bool) {
            SingleAccountPublicClientApplication.this.persistCurrentAccount(null);
            this.val$callback.onSignOut();
        }

        @Override // com.microsoft.identity.common.java.commands.CommandCallback
        public void onCancel() {
        }
    }

    /* renamed from: com.microsoft.identity.client.SingleAccountPublicClientApplication$5  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass5 implements ISingleAccountPublicClientApplication.SignOutCallback {
        final /* synthetic */ ResultFuture val$future;

        AnonymousClass5(ResultFuture resultFuture) {
            this.val$future = resultFuture;
        }

        @Override // com.microsoft.identity.client.ISingleAccountPublicClientApplication.SignOutCallback
        public void onError(MsalException msalException) {
            this.val$future.setResult(new AsyncResult(Boolean.FALSE, msalException));
        }

        @Override // com.microsoft.identity.client.ISingleAccountPublicClientApplication.SignOutCallback
        public void onSignOut() {
            this.val$future.setResult(new AsyncResult(Boolean.TRUE, null));
        }
    }

    /* renamed from: com.microsoft.identity.client.SingleAccountPublicClientApplication$6  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass6 implements DeviceCodeFlowCommandCallback<LocalAuthenticationResult, BaseException> {
        final /* synthetic */ IPublicClientApplication.DeviceCodeFlowCallback val$callback;

        AnonymousClass6(IPublicClientApplication.DeviceCodeFlowCallback deviceCodeFlowCallback) {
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
            IAuthenticationResult adapt = AuthenticationResultAdapter.adapt(localAuthenticationResult);
            SingleAccountPublicClientApplication.this.persistCurrentAccount(localAuthenticationResult.getCacheRecordWithTenantProfileData());
            this.val$callback.onTokenReceived(adapt);
        }

        @Override // com.microsoft.identity.common.java.commands.CommandCallback
        public void onCancel() {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public SingleAccountPublicClientApplication(PublicClientApplicationConfiguration publicClientApplicationConfiguration) {
        super(publicClientApplicationConfiguration);
        initializeSharedPreferenceFileManager(publicClientApplicationConfiguration.getAppContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkCurrentAccountNotifyCallback(ISingleAccountPublicClientApplication.CurrentAccountCallback currentAccountCallback, List<ICacheRecord> list, MultiTenantAccount multiTenantAccount) {
        MultiTenantAccount accountFromICacheRecordList;
        if (list == null) {
            accountFromICacheRecordList = null;
        } else {
            accountFromICacheRecordList = getAccountFromICacheRecordList(list);
        }
        if (!isHomeAccountIdMatching(multiTenantAccount, accountFromICacheRecordList)) {
            currentAccountCallback.onAccountChanged(multiTenantAccount, accountFromICacheRecordList);
        }
        currentAccountCallback.onAccountLoaded(accountFromICacheRecordList);
    }

    private MultiTenantAccount getAccountFromICacheRecordList(List<ICacheRecord> list) {
        String str = TAG + ":getAccountFromICacheRecords";
        if (list != null && list.size() != 0) {
            List<IAccount> adapt = AccountAdapter.adapt(list);
            if (adapt.size() != 1) {
                com.microsoft.identity.common.logging.Logger.verbose(str, "Returned cacheRecords were adapted into multiple IAccount. This is unexpected in Single account mode.Returning the first adapted account.");
            }
            return (MultiTenantAccount) adapt.get(0);
        }
        return null;
    }

    private void getCurrentAccountAsyncInternal(ISingleAccountPublicClientApplication.CurrentAccountCallback currentAccountCallback, String str) {
        performMigration(new AnonymousClass1(currentAccountCallback, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MultiTenantAccount getPersistedCurrentAccount() {
        synchronized (SingleAccountPublicClientApplication.class) {
            String string = this.sharedPreferencesFileManager.getString(CURRENT_ACCOUNT_SHARED_PREFERENCE_KEY);
            if (StringExtensions.isNullOrBlank(string)) {
                return null;
            }
            return getAccountFromICacheRecordList(JsonExtensions.getICacheRecordListFromJsonString(string));
        }
    }

    private void initializeSharedPreferenceFileManager(Context context) {
        this.sharedPreferencesFileManager = new SharedPreferencesFileManager(context, SINGLE_ACCOUNT_CREDENTIAL_SHARED_PREFERENCES, new AndroidAuthSdkStorageEncryptionManager(context, null));
    }

    private boolean isHomeAccountIdMatching(IAccount iAccount, IAccount iAccount2) {
        MultiTenantAccount multiTenantAccount;
        String homeAccountId;
        MultiTenantAccount multiTenantAccount2 = null;
        if (iAccount instanceof MultiTenantAccount) {
            multiTenantAccount = (MultiTenantAccount) iAccount;
        } else {
            multiTenantAccount = null;
        }
        if (iAccount2 instanceof MultiTenantAccount) {
            multiTenantAccount2 = (MultiTenantAccount) iAccount2;
        }
        String str = "";
        if (multiTenantAccount == null) {
            homeAccountId = "";
        } else {
            homeAccountId = multiTenantAccount.getHomeAccountId();
        }
        if (multiTenantAccount2 != null) {
            str = multiTenantAccount2.getHomeAccountId();
        }
        return homeAccountId.equalsIgnoreCase(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void persistCurrentAccount(List<ICacheRecord> list) {
        synchronized (SingleAccountPublicClientApplication.class) {
            if (list != null) {
                if (list.size() != 0) {
                    this.sharedPreferencesFileManager.putString(CURRENT_ACCOUNT_SHARED_PREFERENCE_KEY, JsonExtensions.getJsonStringFromICacheRecordList(list));
                    return;
                }
            }
            this.sharedPreferencesFileManager.clear();
        }
    }

    @Override // com.microsoft.identity.client.PublicClientApplication, com.microsoft.identity.client.IPublicClientApplication
    public void acquireToken(AcquireTokenParameters acquireTokenParameters) {
        MultiTenantAccount persistedCurrentAccount = getPersistedCurrentAccount();
        if (persistedCurrentAccount != null) {
            if (acquireTokenParameters.getAccount() == null && StringExtensions.isNullOrBlank(acquireTokenParameters.getLoginHint())) {
                acquireTokenParameters.getCallback().onError(new MsalClientException(MsalClientException.CURRENT_ACCOUNT_MISMATCH, MsalClientException.CURRENT_ACCOUNT_MISMATCH_ERROR_MESSAGE));
                return;
            } else if (acquireTokenParameters.getAccount() != null && !isHomeAccountIdMatching(persistedCurrentAccount, acquireTokenParameters.getAccount())) {
                acquireTokenParameters.getCallback().onError(new MsalClientException(MsalClientException.CURRENT_ACCOUNT_MISMATCH, MsalClientException.CURRENT_ACCOUNT_MISMATCH_ERROR_MESSAGE));
                return;
            } else if (!StringExtensions.isNullOrBlank(acquireTokenParameters.getLoginHint()) && !persistedCurrentAccount.getUsername().equalsIgnoreCase(acquireTokenParameters.getLoginHint())) {
                acquireTokenParameters.getCallback().onError(new MsalClientException(MsalClientException.CURRENT_ACCOUNT_MISMATCH, MsalClientException.CURRENT_ACCOUNT_MISMATCH_ERROR_MESSAGE));
                return;
            }
        }
        acquireTokenInternal(acquireTokenParameters, PublicApiId.SINGLE_ACCOUNT_PCA_ACQUIRE_TOKEN_WITH_PARAMETERS);
    }

    @Override // com.microsoft.identity.client.ISingleAccountPublicClientApplication
    @Deprecated
    public IAuthenticationResult acquireTokenSilent(String[] strArr, String str) {
        MultiTenantAccount persistedCurrentAccount = getPersistedCurrentAccount();
        if (persistedCurrentAccount != null) {
            return acquireTokenSilentSyncInternal(strArr, str, persistedCurrentAccount, false, PublicApiId.SINGLE_ACCOUNT_PCA_ACQUIRE_TOKEN_SILENT_WITH_SCOPES_AUTHORITY);
        }
        throw new MsalClientException(MsalClientException.NO_CURRENT_ACCOUNT, MsalClientException.NO_CURRENT_ACCOUNT_ERROR_MESSAGE);
    }

    @Override // com.microsoft.identity.client.ISingleAccountPublicClientApplication
    @Deprecated
    public void acquireTokenSilentAsync(String[] strArr, String str, SilentAuthenticationCallback silentAuthenticationCallback) {
        MultiTenantAccount persistedCurrentAccount = getPersistedCurrentAccount();
        if (persistedCurrentAccount == null) {
            silentAuthenticationCallback.onError(new MsalClientException(MsalClientException.NO_CURRENT_ACCOUNT, MsalClientException.NO_CURRENT_ACCOUNT_ERROR_MESSAGE));
        } else {
            acquireTokenSilentAsyncInternal(buildAcquireTokenSilentParameters(strArr, persistedCurrentAccount, str, false, null, silentAuthenticationCallback), PublicApiId.SINGLE_ACCOUNT_PCA_ACQUIRE_TOKEN_SILENT_ASYNC_WITH_SCOPES_AUTHORITY_CALLBACK);
        }
    }

    @Override // com.microsoft.identity.client.PublicClientApplication
    protected CommandCallback<ILocalAuthenticationResult, BaseException> getCommandCallback(SilentAuthenticationCallback silentAuthenticationCallback, TokenParameters tokenParameters) {
        return new AnonymousClass3(silentAuthenticationCallback, tokenParameters);
    }

    @Override // com.microsoft.identity.client.ISingleAccountPublicClientApplication
    public ICurrentAccountResult getCurrentAccount() {
        MsalUtils.throwOnMainThread("getCurrentAccount");
        ResultFuture resultFuture = new ResultFuture();
        getCurrentAccountAsyncInternal(new AnonymousClass2(resultFuture), PublicApiId.SINGLE_ACCOUNT_PCA_GET_CURRENT_ACCOUNT);
        try {
            AsyncResult asyncResult = (AsyncResult) resultFuture.get();
            if (asyncResult.getSuccess()) {
                return (ICurrentAccountResult) asyncResult.getResult();
            }
            throw asyncResult.getException();
        } catch (ExecutionException e10) {
            throw new MsalClientException("unknown_error", "Unknown exception while fetching current account.", e10);
        }
    }

    @Override // com.microsoft.identity.client.ISingleAccountPublicClientApplication
    public void getCurrentAccountAsync(ISingleAccountPublicClientApplication.CurrentAccountCallback currentAccountCallback) {
        getCurrentAccountAsyncInternal(currentAccountCallback, PublicApiId.SINGLE_ACCOUNT_PCA_GET_CURRENT_ACCOUNT_ASYNC);
    }

    @Override // com.microsoft.identity.client.PublicClientApplication
    protected DeviceCodeFlowCommandCallback getDeviceCodeFlowCommandCallback(IPublicClientApplication.DeviceCodeFlowCallback deviceCodeFlowCallback) {
        return new AnonymousClass6(deviceCodeFlowCallback);
    }

    @Override // com.microsoft.identity.client.ISingleAccountPublicClientApplication
    public void signIn(SignInParameters signInParameters) {
        if (getPersistedCurrentAccount() != null) {
            signInParameters.getCallback().onError(new MsalClientException(MsalClientException.INVALID_PARAMETER, "An account is already signed in."));
            return;
        }
        AcquireTokenParameters buildAcquireTokenParameters = buildAcquireTokenParameters(signInParameters.getActivity(), (Fragment) null, signInParameters.getScopes(), (IAccount) null, signInParameters.getPrompt(), (List<Map.Entry<String, String>>) null, (String[]) null, (String) null, signInParameters.getCallback(), signInParameters.getLoginHint(), (ClaimsRequest) null);
        if (signInParameters.getPrompt() == null) {
            acquireTokenInternal(buildAcquireTokenParameters, PublicApiId.SINGLE_ACCOUNT_PCA_SIGN_IN_WITH_PARAMETERS);
        } else {
            acquireTokenInternal(buildAcquireTokenParameters, PublicApiId.SINGLE_ACCOUNT_PCA_SIGN_IN_WITH_PARAMETERS_PROMPT);
        }
    }

    @Override // com.microsoft.identity.client.ISingleAccountPublicClientApplication
    public void signInAgain(SignInParameters signInParameters) {
        MultiTenantAccount persistedCurrentAccount = getPersistedCurrentAccount();
        if (persistedCurrentAccount == null) {
            signInParameters.getCallback().onError(new MsalClientException(MsalClientException.NO_CURRENT_ACCOUNT, MsalClientException.NO_CURRENT_ACCOUNT_ERROR_MESSAGE));
            return;
        }
        AcquireTokenParameters buildAcquireTokenParameters = buildAcquireTokenParameters(signInParameters.getActivity(), (Fragment) null, signInParameters.getScopes(), persistedCurrentAccount, signInParameters.getPrompt(), (List<Map.Entry<String, String>>) null, (String[]) null, (String) null, signInParameters.getCallback(), (String) null, (ClaimsRequest) null);
        if (signInParameters.getPrompt() == null) {
            acquireTokenInternal(buildAcquireTokenParameters, PublicApiId.SINGLE_ACCOUNT_PCA_EXISTING_SIGN_IN_WITH_PARAMETERS);
        } else {
            acquireTokenInternal(buildAcquireTokenParameters, PublicApiId.SINGLE_ACCOUNT_PCA_EXISTING_SIGN_IN_WITH_PARAMETERS_PROMPT);
        }
    }

    @Override // com.microsoft.identity.client.ISingleAccountPublicClientApplication
    public void signOut(ISingleAccountPublicClientApplication.SignOutCallback signOutCallback) {
        signOutInternal(signOutCallback, PublicApiId.SINGLE_ACCOUNT_PCA_SIGN_OUT_WITH_CALLBACK);
    }

    void signOutInternal(ISingleAccountPublicClientApplication.SignOutCallback signOutCallback, String str) {
        MultiTenantAccount persistedCurrentAccount = getPersistedCurrentAccount();
        if (persistedCurrentAccount == null) {
            signOutCallback.onError(new MsalClientException(MsalClientException.NO_CURRENT_ACCOUNT, MsalClientException.NO_CURRENT_ACCOUNT_ERROR_MESSAGE));
            return;
        }
        AccountRecord accountRecord = new AccountRecord();
        accountRecord.setEnvironment(persistedCurrentAccount.getEnvironment());
        accountRecord.setHomeAccountId(persistedCurrentAccount.getHomeAccountId());
        PublicClientApplicationConfiguration publicClientApplicationConfiguration = this.mPublicClientConfiguration;
        try {
            CommandDispatcher.submitSilent(new RemoveCurrentAccountCommand(CommandParametersAdapter.createRemoveAccountCommandParameters(publicClientApplicationConfiguration, publicClientApplicationConfiguration.getOAuth2TokenCache(), accountRecord), MSALControllerFactory.getAllControllers(this.mPublicClientConfiguration.getAppContext(), this.mPublicClientConfiguration.getDefaultAuthority(), this.mPublicClientConfiguration), new AnonymousClass4(signOutCallback), str));
        } catch (MsalClientException e10) {
            signOutCallback.onError(e10);
        }
    }

    @Override // com.microsoft.identity.client.ISingleAccountPublicClientApplication
    public boolean signOut() {
        MsalUtils.throwOnMainThread("signOut");
        ResultFuture resultFuture = new ResultFuture();
        signOutInternal(new AnonymousClass5(resultFuture), PublicApiId.SINGLE_ACCOUNT_PCA_SIGN_OUT);
        try {
            AsyncResult asyncResult = (AsyncResult) resultFuture.get();
            if (asyncResult.getSuccess()) {
                return ((Boolean) asyncResult.getResult()).booleanValue();
            }
            throw asyncResult.getException();
        } catch (ExecutionException e10) {
            throw new MsalClientException("unknown_error", "Unexpected error during signOut.", e10);
        }
    }

    @Override // com.microsoft.identity.client.PublicClientApplication, com.microsoft.identity.client.IPublicClientApplication
    public IAuthenticationResult acquireTokenSilent(AcquireTokenSilentParameters acquireTokenSilentParameters) {
        MultiTenantAccount persistedCurrentAccount = getPersistedCurrentAccount();
        if (persistedCurrentAccount != null) {
            if (isHomeAccountIdMatching(persistedCurrentAccount, acquireTokenSilentParameters.getAccount())) {
                return acquireTokenSilentInternal(acquireTokenSilentParameters, PublicApiId.SINGLE_ACCOUNT_PCA_ACQUIRE_TOKEN_SILENT_WITH_PARAMETERS);
            }
            throw new MsalClientException(MsalClientException.CURRENT_ACCOUNT_MISMATCH, MsalClientException.CURRENT_ACCOUNT_MISMATCH_ERROR_MESSAGE);
        }
        throw new MsalClientException(MsalClientException.NO_CURRENT_ACCOUNT, MsalClientException.NO_CURRENT_ACCOUNT_ERROR_MESSAGE);
    }

    @Override // com.microsoft.identity.client.PublicClientApplication, com.microsoft.identity.client.IPublicClientApplication
    public void acquireTokenSilentAsync(AcquireTokenSilentParameters acquireTokenSilentParameters) {
        MultiTenantAccount persistedCurrentAccount = getPersistedCurrentAccount();
        if (persistedCurrentAccount == null) {
            acquireTokenSilentParameters.getCallback().onError(new MsalClientException(MsalClientException.NO_CURRENT_ACCOUNT, MsalClientException.NO_CURRENT_ACCOUNT_ERROR_MESSAGE));
        } else if (!isHomeAccountIdMatching(persistedCurrentAccount, acquireTokenSilentParameters.getAccount())) {
            acquireTokenSilentParameters.getCallback().onError(new MsalClientException(MsalClientException.CURRENT_ACCOUNT_MISMATCH, MsalClientException.CURRENT_ACCOUNT_MISMATCH_ERROR_MESSAGE));
        } else {
            acquireTokenSilentAsyncInternal(acquireTokenSilentParameters, PublicApiId.SINGLE_ACCOUNT_PCA_ACQUIRE_TOKEN_SILENT_ASYNC_WITH_PARAMETERS);
        }
    }

    @Override // com.microsoft.identity.client.ISingleAccountPublicClientApplication
    @Deprecated
    public void signInAgain(Activity activity, String[] strArr, Prompt prompt, AuthenticationCallback authenticationCallback) {
        MultiTenantAccount persistedCurrentAccount = getPersistedCurrentAccount();
        if (persistedCurrentAccount == null) {
            authenticationCallback.onError(new MsalClientException(MsalClientException.NO_CURRENT_ACCOUNT, MsalClientException.NO_CURRENT_ACCOUNT_ERROR_MESSAGE));
        } else {
            acquireTokenInternal(buildAcquireTokenParameters(activity, (Fragment) null, Arrays.asList(strArr), persistedCurrentAccount, prompt, (List<Map.Entry<String, String>>) null, (String[]) null, (String) null, authenticationCallback, (String) null, (ClaimsRequest) null), PublicApiId.SINGLE_ACCOUNT_PCA_EXISTING_SIGN_IN_WITH_PROMPT);
        }
    }

    @Override // com.microsoft.identity.client.ISingleAccountPublicClientApplication
    @Deprecated
    public void signIn(Activity activity, String str, String[] strArr, AuthenticationCallback authenticationCallback) {
        if (getPersistedCurrentAccount() != null) {
            authenticationCallback.onError(new MsalClientException(MsalClientException.INVALID_PARAMETER, "An account is already signed in."));
        } else {
            acquireTokenInternal(buildAcquireTokenParameters(activity, (Fragment) null, Arrays.asList(strArr), (IAccount) null, (Prompt) null, (List<Map.Entry<String, String>>) null, (String[]) null, (String) null, authenticationCallback, str, (ClaimsRequest) null), PublicApiId.SINGLE_ACCOUNT_PCA_SIGN_IN);
        }
    }

    @Override // com.microsoft.identity.client.PublicClientApplication, com.microsoft.identity.client.IPublicClientApplication
    @Deprecated
    public void acquireToken(Activity activity, String[] strArr, AuthenticationCallback authenticationCallback) {
        if (getPersistedCurrentAccount() == null) {
            authenticationCallback.onError(new MsalClientException(MsalClientException.NO_CURRENT_ACCOUNT, MsalClientException.NO_CURRENT_ACCOUNT_ERROR_MESSAGE));
        } else {
            acquireTokenInternal(buildAcquireTokenParameters(activity, (Fragment) null, Arrays.asList(strArr), getPersistedCurrentAccount(), (Prompt) null, (List<Map.Entry<String, String>>) null, (String[]) null, (String) null, authenticationCallback, (String) null, (ClaimsRequest) null), PublicApiId.SINGLE_ACCOUNT_PCA_ACQUIRE_TOKEN_WITH_ACTIVITY_SCOPES_CALLBACK);
        }
    }

    @Override // com.microsoft.identity.client.ISingleAccountPublicClientApplication
    @Deprecated
    public void signIn(Activity activity, String str, String[] strArr, Prompt prompt, AuthenticationCallback authenticationCallback) {
        if (getPersistedCurrentAccount() != null) {
            authenticationCallback.onError(new MsalClientException(MsalClientException.INVALID_PARAMETER, "An account is already signed in."));
        } else {
            acquireTokenInternal(buildAcquireTokenParameters(activity, (Fragment) null, Arrays.asList(strArr), (IAccount) null, prompt, (List<Map.Entry<String, String>>) null, (String[]) null, (String) null, authenticationCallback, str, (ClaimsRequest) null), PublicApiId.SINGLE_ACCOUNT_PCA_SIGN_IN_WITH_PROMPT);
        }
    }
}
