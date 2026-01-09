package com.microsoft.identity.client;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.Fragment;
import com.microsoft.identity.client.IMultipleAccountPublicClientApplication;
import com.microsoft.identity.client.IPublicClientApplication;
import com.microsoft.identity.client.PublicClientApplication;
import com.microsoft.identity.client.claims.ClaimsRequest;
import com.microsoft.identity.client.exception.MsalArgumentException;
import com.microsoft.identity.client.exception.MsalClientException;
import com.microsoft.identity.client.exception.MsalException;
import com.microsoft.identity.client.internal.AsyncResult;
import com.microsoft.identity.client.internal.CommandParametersAdapter;
import com.microsoft.identity.client.internal.MsalUtils;
import com.microsoft.identity.client.internal.controllers.MSALControllerFactory;
import com.microsoft.identity.client.internal.controllers.MsalExceptionAdapter;
import com.microsoft.identity.common.internal.commands.LoadAccountCommand;
import com.microsoft.identity.common.internal.commands.RemoveAccountCommand;
import com.microsoft.identity.common.internal.migration.TokenMigrationCallback;
import com.microsoft.identity.common.java.cache.ICacheRecord;
import com.microsoft.identity.common.java.commands.CommandCallback;
import com.microsoft.identity.common.java.controllers.CommandDispatcher;
import com.microsoft.identity.common.java.dto.AccountRecord;
import com.microsoft.identity.common.java.eststelemetry.PublicApiId;
import com.microsoft.identity.common.java.exception.BaseException;
import com.microsoft.identity.common.java.util.ResultFuture;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
/* loaded from: classes4.dex */
public class MultipleAccountPublicClientApplication extends PublicClientApplication implements IMultipleAccountPublicClientApplication {
    private static final String TAG = "MultipleAccountPublicClientApplication";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.client.MultipleAccountPublicClientApplication$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements TokenMigrationCallback {
        final /* synthetic */ IPublicClientApplication.LoadAccountsCallback val$callback;
        final /* synthetic */ String val$publicApiId;

        /* renamed from: com.microsoft.identity.client.MultipleAccountPublicClientApplication$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: classes4.dex */
        class RunnableC04331 implements Runnable {
            final /* synthetic */ MsalClientException val$e;

            RunnableC04331(MsalClientException msalClientException) {
                this.val$e = msalClientException;
            }

            @Override // java.lang.Runnable
            public void run() {
                AnonymousClass1.this.val$callback.onError((MsalException) this.val$e);
            }
        }

        AnonymousClass1(IPublicClientApplication.LoadAccountsCallback loadAccountsCallback, String str) {
            this.val$callback = loadAccountsCallback;
            this.val$publicApiId = str;
        }

        @Override // com.microsoft.identity.common.internal.migration.TokenMigrationCallback
        public void onMigrationFinished(int i10) {
            Handler handler;
            if (Looper.myLooper() != null && Looper.getMainLooper() != Looper.myLooper()) {
                handler = new Handler(Looper.myLooper());
            } else {
                handler = new Handler(Looper.getMainLooper());
            }
            try {
                PublicClientApplicationConfiguration publicClientApplicationConfiguration = MultipleAccountPublicClientApplication.this.mPublicClientConfiguration;
                CommandDispatcher.submitSilent(new LoadAccountCommand(CommandParametersAdapter.createCommandParameters(publicClientApplicationConfiguration, publicClientApplicationConfiguration.getOAuth2TokenCache()), MSALControllerFactory.getAllControllers(MultipleAccountPublicClientApplication.this.mPublicClientConfiguration.getAppContext(), MultipleAccountPublicClientApplication.this.mPublicClientConfiguration.getDefaultAuthority(), MultipleAccountPublicClientApplication.this.mPublicClientConfiguration), PublicClientApplication.getLoadAccountsCallback(this.val$callback), this.val$publicApiId));
            } catch (MsalClientException e10) {
                handler.post(new RunnableC04331(e10));
            }
        }
    }

    /* renamed from: com.microsoft.identity.client.MultipleAccountPublicClientApplication$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass2 implements IPublicClientApplication.LoadAccountsCallback {
        final /* synthetic */ ResultFuture val$future;

        AnonymousClass2(ResultFuture resultFuture) {
            this.val$future = resultFuture;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.microsoft.identity.client.IPublicClientApplication.LoadAccountsCallback, com.microsoft.identity.common.java.util.TaskCompletedCallbackWithError
        public void onError(MsalException msalException) {
            this.val$future.setResult(new AsyncResult(null, msalException));
        }

        @Override // com.microsoft.identity.client.IPublicClientApplication.LoadAccountsCallback, com.microsoft.identity.common.java.util.TaskCompletedCallback
        public void onTaskCompleted(List<IAccount> list) {
            this.val$future.setResult(new AsyncResult(list, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.client.MultipleAccountPublicClientApplication$3  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass3 implements TokenMigrationCallback {
        final /* synthetic */ IMultipleAccountPublicClientApplication.GetAccountCallback val$callback;
        final /* synthetic */ String val$identifier;
        final /* synthetic */ String val$methodTag;
        final /* synthetic */ String val$publicApiId;

        /* renamed from: com.microsoft.identity.client.MultipleAccountPublicClientApplication$3$1  reason: invalid class name */
        /* loaded from: classes4.dex */
        class AnonymousClass1 implements CommandCallback<List<ICacheRecord>, BaseException> {
            AnonymousClass1() {
            }

            @Override // com.microsoft.identity.common.java.util.TaskCompletedCallbackWithError
            public void onError(BaseException baseException) {
                com.microsoft.identity.common.logging.Logger.error(AnonymousClass3.this.val$methodTag, baseException.getMessage(), baseException);
                AnonymousClass3.this.val$callback.onError(MsalExceptionAdapter.msalExceptionFromBaseException(baseException));
            }

            @Override // com.microsoft.identity.common.java.util.TaskCompletedCallback
            public void onTaskCompleted(List<ICacheRecord> list) {
                if (list != null && list.size() != 0) {
                    List<IAccount> adapt = AccountAdapter.adapt(list);
                    String trim = AnonymousClass3.this.val$identifier.trim();
                    MultipleAccountPublicClientApplication multipleAccountPublicClientApplication = MultipleAccountPublicClientApplication.this;
                    PublicClientApplication.AccountMatcher accountMatcher = new PublicClientApplication.AccountMatcher(multipleAccountPublicClientApplication.homeAccountMatcher, multipleAccountPublicClientApplication.localAccountMatcher, multipleAccountPublicClientApplication.usernameMatcher);
                    for (IAccount iAccount : adapt) {
                        if (accountMatcher.matches(trim, iAccount)) {
                            AnonymousClass3.this.val$callback.onTaskCompleted(iAccount);
                            return;
                        }
                    }
                    AnonymousClass3.this.val$callback.onTaskCompleted((IAccount) null);
                    return;
                }
                com.microsoft.identity.common.logging.Logger.verbose(AnonymousClass3.this.val$methodTag, "No account found.");
                AnonymousClass3.this.val$callback.onTaskCompleted((IAccount) null);
            }

            @Override // com.microsoft.identity.common.java.commands.CommandCallback
            public void onCancel() {
            }
        }

        AnonymousClass3(String str, IMultipleAccountPublicClientApplication.GetAccountCallback getAccountCallback, String str2, String str3) {
            this.val$methodTag = str;
            this.val$callback = getAccountCallback;
            this.val$identifier = str2;
            this.val$publicApiId = str3;
        }

        @Override // com.microsoft.identity.common.internal.migration.TokenMigrationCallback
        public void onMigrationFinished(int i10) {
            com.microsoft.identity.common.logging.Logger.verbose(this.val$methodTag, "Get account with the identifier.");
            try {
                PublicClientApplicationConfiguration publicClientApplicationConfiguration = MultipleAccountPublicClientApplication.this.mPublicClientConfiguration;
                CommandDispatcher.submitSilent(new LoadAccountCommand(CommandParametersAdapter.createCommandParameters(publicClientApplicationConfiguration, publicClientApplicationConfiguration.getOAuth2TokenCache()), MSALControllerFactory.getAllControllers(MultipleAccountPublicClientApplication.this.mPublicClientConfiguration.getAppContext(), MultipleAccountPublicClientApplication.this.mPublicClientConfiguration.getDefaultAuthority(), MultipleAccountPublicClientApplication.this.mPublicClientConfiguration), new AnonymousClass1(), this.val$publicApiId));
            } catch (MsalClientException e10) {
                com.microsoft.identity.common.logging.Logger.error(this.val$methodTag, e10.getMessage(), e10);
                this.val$callback.onError((MsalException) e10);
            }
        }
    }

    /* renamed from: com.microsoft.identity.client.MultipleAccountPublicClientApplication$4  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass4 implements IMultipleAccountPublicClientApplication.GetAccountCallback {
        final /* synthetic */ ResultFuture val$future;

        AnonymousClass4(ResultFuture resultFuture) {
            this.val$future = resultFuture;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.microsoft.identity.client.IMultipleAccountPublicClientApplication.GetAccountCallback, com.microsoft.identity.common.java.util.TaskCompletedCallbackWithError
        public void onError(MsalException msalException) {
            this.val$future.setResult(new AsyncResult(null, msalException));
        }

        @Override // com.microsoft.identity.client.IMultipleAccountPublicClientApplication.GetAccountCallback, com.microsoft.identity.common.java.util.TaskCompletedCallback
        public void onTaskCompleted(IAccount iAccount) {
            this.val$future.setResult(new AsyncResult(iAccount, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.client.MultipleAccountPublicClientApplication$5  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass5 implements CommandCallback<Boolean, BaseException> {
        final /* synthetic */ IMultipleAccountPublicClientApplication.RemoveAccountCallback val$callback;

        AnonymousClass5(IMultipleAccountPublicClientApplication.RemoveAccountCallback removeAccountCallback) {
            this.val$callback = removeAccountCallback;
        }

        @Override // com.microsoft.identity.common.java.util.TaskCompletedCallbackWithError
        public void onError(BaseException baseException) {
            this.val$callback.onError(MsalExceptionAdapter.msalExceptionFromBaseException(baseException));
        }

        @Override // com.microsoft.identity.common.java.util.TaskCompletedCallback
        public void onTaskCompleted(Boolean bool) {
            this.val$callback.onRemoved();
        }

        @Override // com.microsoft.identity.common.java.commands.CommandCallback
        public void onCancel() {
        }
    }

    /* renamed from: com.microsoft.identity.client.MultipleAccountPublicClientApplication$6  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass6 implements IMultipleAccountPublicClientApplication.RemoveAccountCallback {
        final /* synthetic */ ResultFuture val$future;

        AnonymousClass6(ResultFuture resultFuture) {
            this.val$future = resultFuture;
        }

        @Override // com.microsoft.identity.client.IMultipleAccountPublicClientApplication.RemoveAccountCallback
        public void onError(MsalException msalException) {
            this.val$future.setResult(new AsyncResult(Boolean.FALSE, msalException));
        }

        @Override // com.microsoft.identity.client.IMultipleAccountPublicClientApplication.RemoveAccountCallback
        public void onRemoved() {
            this.val$future.setResult(new AsyncResult(Boolean.TRUE, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public MultipleAccountPublicClientApplication(PublicClientApplicationConfiguration publicClientApplicationConfiguration) {
        super(publicClientApplicationConfiguration);
    }

    private void getAccountInternal(String str, IMultipleAccountPublicClientApplication.GetAccountCallback getAccountCallback, String str2) {
        String str3 = TAG + ":getAccountInternal";
        if (getAccountCallback != null) {
            try {
                MsalUtils.validateNonNullArg(str, "identifier");
            } catch (MsalArgumentException e10) {
                getAccountCallback.onError((MsalException) e10);
            }
            performMigration(new AnonymousClass3(str3, getAccountCallback, str, str2));
            return;
        }
        throw new IllegalArgumentException("callback cannot be null or empty");
    }

    private void getAccountsInternal(IPublicClientApplication.LoadAccountsCallback loadAccountsCallback, String str) {
        performMigration(new AnonymousClass1(loadAccountsCallback, str));
    }

    private void removeAccountInternal(IAccount iAccount, IMultipleAccountPublicClientApplication.RemoveAccountCallback removeAccountCallback, String str) {
        String str2 = TAG + ":removeAccountInternal";
        MultiTenantAccount multiTenantAccount = (MultiTenantAccount) iAccount;
        if (multiTenantAccount == null) {
            com.microsoft.identity.common.logging.Logger.warn(str2, "Requisite IAccount or IAccount fields were null. Insufficient criteria to remove IAccount.");
            removeAccountCallback.onError(new MsalClientException(MsalClientException.INVALID_PARAMETER));
            return;
        }
        AccountRecord accountRecord = new AccountRecord();
        accountRecord.setEnvironment(multiTenantAccount.getEnvironment());
        accountRecord.setHomeAccountId(multiTenantAccount.getHomeAccountId());
        PublicClientApplicationConfiguration publicClientApplicationConfiguration = this.mPublicClientConfiguration;
        try {
            CommandDispatcher.submitSilent(new RemoveAccountCommand(CommandParametersAdapter.createRemoveAccountCommandParameters(publicClientApplicationConfiguration, publicClientApplicationConfiguration.getOAuth2TokenCache(), accountRecord), MSALControllerFactory.getAllControllers(this.mPublicClientConfiguration.getAppContext(), this.mPublicClientConfiguration.getDefaultAuthority(), this.mPublicClientConfiguration), new AnonymousClass5(removeAccountCallback), str));
        } catch (MsalClientException e10) {
            removeAccountCallback.onError(e10);
        }
    }

    @Override // com.microsoft.identity.client.PublicClientApplication, com.microsoft.identity.client.IPublicClientApplication
    public void acquireToken(AcquireTokenParameters acquireTokenParameters) {
        acquireTokenInternal(acquireTokenParameters, PublicApiId.MULTIPLE_ACCOUNT_PCA_ACQUIRE_TOKEN_WITH_PARAMETERS);
    }

    @Override // com.microsoft.identity.client.PublicClientApplication, com.microsoft.identity.client.IPublicClientApplication
    public IAuthenticationResult acquireTokenSilent(AcquireTokenSilentParameters acquireTokenSilentParameters) {
        return acquireTokenSilentInternal(acquireTokenSilentParameters, PublicApiId.MULTIPLE_ACCOUNT_PCA_ACQUIRE_TOKEN_SILENT_WITH_PARAMETERS);
    }

    @Override // com.microsoft.identity.client.PublicClientApplication, com.microsoft.identity.client.IPublicClientApplication
    public void acquireTokenSilentAsync(AcquireTokenSilentParameters acquireTokenSilentParameters) {
        acquireTokenSilentAsyncInternal(acquireTokenSilentParameters, PublicApiId.MULTIPLE_ACCOUNT_PCA_ACQUIRE_TOKEN_SILENT_ASYNC_WITH_PARAMETERS);
    }

    @Override // com.microsoft.identity.client.IMultipleAccountPublicClientApplication
    public void getAccount(String str, IMultipleAccountPublicClientApplication.GetAccountCallback getAccountCallback) {
        getAccountInternal(str, getAccountCallback, PublicApiId.MULTIPLE_ACCOUNT_PCA_GET_ACCOUNT_WITH_IDENTIFIER_CALLBACK);
    }

    @Override // com.microsoft.identity.client.IMultipleAccountPublicClientApplication
    public void getAccounts(IPublicClientApplication.LoadAccountsCallback loadAccountsCallback) {
        getAccountsInternal(loadAccountsCallback, PublicApiId.MULTIPLE_ACCOUNT_PCA_GET_ACCOUNTS_WITH_CALLBACK);
    }

    @Override // com.microsoft.identity.client.IMultipleAccountPublicClientApplication
    public void removeAccount(IAccount iAccount, IMultipleAccountPublicClientApplication.RemoveAccountCallback removeAccountCallback) {
        removeAccountInternal(iAccount, removeAccountCallback, PublicApiId.MULTIPLE_ACCOUNT_PCA_REMOVE_ACCOUNT_WITH_ACCOUNT_CALLBACK);
    }

    @Override // com.microsoft.identity.client.IMultipleAccountPublicClientApplication
    @Deprecated
    public void acquireToken(Activity activity, String[] strArr, String str, AuthenticationCallback authenticationCallback) {
        acquireTokenInternal(buildAcquireTokenParameters(activity, (Fragment) null, Arrays.asList(strArr), (IAccount) null, (Prompt) null, (List<Map.Entry<String, String>>) null, (String[]) null, (String) null, authenticationCallback, str, (ClaimsRequest) null), PublicApiId.MULTIPLE_ACCOUNT_PCA_ACQUIRE_TOKEN_WITH_ACTIVITY_SCOPES_LOGINHINT_CALLBACK);
    }

    @Override // com.microsoft.identity.client.IMultipleAccountPublicClientApplication
    @Deprecated
    public IAuthenticationResult acquireTokenSilent(String[] strArr, IAccount iAccount, String str) {
        return acquireTokenSilentSyncInternal(strArr, str, iAccount, false, PublicApiId.MULTIPLE_ACCOUNT_PCA_ACQUIRE_TOKEN_SILENT_WITH_SCOPES_ACCOUNT_AUTHORITY);
    }

    @Override // com.microsoft.identity.client.IMultipleAccountPublicClientApplication
    @Deprecated
    public void acquireTokenSilentAsync(String[] strArr, IAccount iAccount, String str, SilentAuthenticationCallback silentAuthenticationCallback) {
        acquireTokenSilentAsyncInternal(buildAcquireTokenSilentParameters(strArr, iAccount, str, false, null, silentAuthenticationCallback), PublicApiId.MULTIPLE_ACCOUNT_PCA_ACQUIRE_TOKEN_SILENT_ASYNC_WITH_SCOPES_ACCOUNT_AUTHORITY_CALLBACK);
    }

    @Override // com.microsoft.identity.client.IMultipleAccountPublicClientApplication
    public IAccount getAccount(String str) {
        MsalUtils.throwOnMainThread("getAccount");
        ResultFuture resultFuture = new ResultFuture();
        getAccountInternal(str, new AnonymousClass4(resultFuture), PublicApiId.MULTIPLE_ACCOUNT_PCA_GET_ACCOUNT_WITH_IDENTIFIER);
        try {
            AsyncResult asyncResult = (AsyncResult) resultFuture.get();
            if (asyncResult.getSuccess()) {
                return (IAccount) asyncResult.getResult();
            }
            throw asyncResult.getException();
        } catch (ExecutionException e10) {
            throw new MsalClientException("unknown_error", "Unexpected error while loading account", e10);
        }
    }

    @Override // com.microsoft.identity.client.IMultipleAccountPublicClientApplication
    public List<IAccount> getAccounts() {
        MsalUtils.throwOnMainThread("getAccounts");
        ResultFuture resultFuture = new ResultFuture();
        getAccountsInternal(new AnonymousClass2(resultFuture), PublicApiId.MULTIPLE_ACCOUNT_PCA_GET_ACCOUNTS);
        try {
            AsyncResult asyncResult = (AsyncResult) resultFuture.get();
            if (asyncResult.getSuccess()) {
                return (List) asyncResult.getResult();
            }
            throw asyncResult.getException();
        } catch (ExecutionException e10) {
            throw new MsalClientException("unknown_error", "Unexpected error while loading accounts.", e10);
        }
    }

    @Override // com.microsoft.identity.client.IMultipleAccountPublicClientApplication
    public boolean removeAccount(IAccount iAccount) {
        ResultFuture resultFuture = new ResultFuture();
        removeAccountInternal(iAccount, new AnonymousClass6(resultFuture), PublicApiId.MULTIPLE_ACCOUNT_PCA_REMOVE_ACCOUNT_WITH_ACCOUNT);
        try {
            AsyncResult asyncResult = (AsyncResult) resultFuture.get();
            if (asyncResult.getSuccess()) {
                return ((Boolean) asyncResult.getResult()).booleanValue();
            }
            throw asyncResult.getException();
        } catch (ExecutionException e10) {
            throw new MsalClientException("unknown_error", "Unexpected error while removing account.", e10);
        }
    }
}
