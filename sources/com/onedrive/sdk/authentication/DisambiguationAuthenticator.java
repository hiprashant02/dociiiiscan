package com.onedrive.sdk.authentication;

import android.app.Activity;
import android.content.SharedPreferences;
import com.onedrive.sdk.concurrency.ICallback;
import com.onedrive.sdk.concurrency.IExecutors;
import com.onedrive.sdk.concurrency.SimpleWaiter;
import com.onedrive.sdk.core.ClientException;
import com.onedrive.sdk.core.OneDriveErrorCodes;
import com.onedrive.sdk.http.IHttpProvider;
import com.onedrive.sdk.logger.ILogger;
import java.security.InvalidParameterException;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes3.dex */
public class DisambiguationAuthenticator implements IAuthenticator {
    public static final String ACCOUNT_TYPE_KEY = "accountType";
    private static final String DISAMBIGUATION_AUTHENTICATOR_PREFS = "DisambiguationAuthenticatorPrefs";
    public static final String VERSION_CODE_KEY = "versionCode";
    private final ADALAuthenticator mADALAuthenticator;
    private final AtomicReference<IAccountInfo> mAccountInfo = new AtomicReference<>();
    private Activity mActivity;
    private IExecutors mExecutors;
    private boolean mInitialized;
    private ILogger mLogger;
    private final MSAAuthenticator mMSAAuthenticator;

    /* renamed from: com.onedrive.sdk.authentication.DisambiguationAuthenticator$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ String val$emailAddressHint;
        final /* synthetic */ ICallback val$loginCallback;

        AnonymousClass1(String str, ICallback iCallback) {
            this.val$emailAddressHint = str;
            this.val$loginCallback = iCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                DisambiguationAuthenticator.this.mExecutors.performOnForeground((IExecutors) DisambiguationAuthenticator.this.login(this.val$emailAddressHint), (ICallback<IExecutors>) this.val$loginCallback);
            } catch (ClientException e10) {
                DisambiguationAuthenticator.this.mExecutors.performOnForeground(e10, this.val$loginCallback);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.onedrive.sdk.authentication.DisambiguationAuthenticator$2  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass2 implements ICallback<DisambiguationResponse> {
        final /* synthetic */ SimpleWaiter val$disambiguationWaiter;
        final /* synthetic */ AtomicReference val$error;
        final /* synthetic */ AtomicReference val$response;

        AnonymousClass2(AtomicReference atomicReference, SimpleWaiter simpleWaiter, AtomicReference atomicReference2) {
            this.val$response = atomicReference;
            this.val$disambiguationWaiter = simpleWaiter;
            this.val$error = atomicReference2;
        }

        @Override // com.onedrive.sdk.concurrency.ICallback
        public void failure(ClientException clientException) {
            this.val$error.set(new ClientAuthenticatorException("Unable to disambiguate account type", OneDriveErrorCodes.AuthenticationFailure));
            DisambiguationAuthenticator.this.mLogger.logError(((ClientException) this.val$error.get()).getMessage(), (Throwable) this.val$error.get());
            this.val$disambiguationWaiter.signal();
        }

        @Override // com.onedrive.sdk.concurrency.ICallback
        public void success(DisambiguationResponse disambiguationResponse) {
            DisambiguationAuthenticator.this.mLogger.logDebug(String.format("Successfully disambiguated '%s' as account type '%s'", disambiguationResponse.getAccount(), disambiguationResponse.getAccountType()));
            this.val$response.set(disambiguationResponse);
            this.val$disambiguationWaiter.signal();
        }
    }

    /* renamed from: com.onedrive.sdk.authentication.DisambiguationAuthenticator$3  reason: invalid class name */
    /* loaded from: classes3.dex */
    class AnonymousClass3 implements Runnable {
        final /* synthetic */ ICallback val$loginCallback;

        AnonymousClass3(ICallback iCallback) {
            this.val$loginCallback = iCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                DisambiguationAuthenticator.this.mExecutors.performOnForeground((IExecutors) DisambiguationAuthenticator.this.loginSilent(), (ICallback<IExecutors>) this.val$loginCallback);
            } catch (ClientException e10) {
                DisambiguationAuthenticator.this.mExecutors.performOnForeground(e10, this.val$loginCallback);
            }
        }
    }

    /* renamed from: com.onedrive.sdk.authentication.DisambiguationAuthenticator$4  reason: invalid class name */
    /* loaded from: classes3.dex */
    class AnonymousClass4 implements Runnable {
        final /* synthetic */ ICallback val$logoutCallback;

        AnonymousClass4(ICallback iCallback) {
            this.val$logoutCallback = iCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            DisambiguationAuthenticator.this.logout();
            DisambiguationAuthenticator.this.mExecutors.performOnForeground((IExecutors) null, this.val$logoutCallback);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.onedrive.sdk.authentication.DisambiguationAuthenticator$5  reason: invalid class name */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] $SwitchMap$com$onedrive$sdk$authentication$AccountType;

        static {
            int[] iArr = new int[AccountType.values().length];
            $SwitchMap$com$onedrive$sdk$authentication$AccountType = iArr;
            try {
                iArr[AccountType.ActiveDirectory.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$onedrive$sdk$authentication$AccountType[AccountType.MicrosoftAccount.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public DisambiguationAuthenticator(MSAAuthenticator mSAAuthenticator, ADALAuthenticator aDALAuthenticator) {
        this.mMSAAuthenticator = mSAAuthenticator;
        this.mADALAuthenticator = aDALAuthenticator;
    }

    private AccountType getAccountTypeInPreferences() {
        String string = getSharedPreferences().getString(ACCOUNT_TYPE_KEY, null);
        if (string == null) {
            return null;
        }
        return AccountType.valueOf(string);
    }

    private SharedPreferences getSharedPreferences() {
        return this.mActivity.getSharedPreferences(DISAMBIGUATION_AUTHENTICATOR_PREFS, 0);
    }

    private void setAccountTypeInPreferences(AccountType accountType) {
        if (accountType == null) {
            return;
        }
        getSharedPreferences().edit().putString(ACCOUNT_TYPE_KEY, accountType.toString()).putInt("versionCode", 10301).commit();
    }

    @Override // com.onedrive.sdk.authentication.IAuthenticator
    public IAccountInfo getAccountInfo() {
        return this.mAccountInfo.get();
    }

    @Override // com.onedrive.sdk.authentication.IAuthenticator
    public synchronized void init(IExecutors iExecutors, IHttpProvider iHttpProvider, Activity activity, ILogger iLogger) {
        if (this.mInitialized) {
            return;
        }
        this.mExecutors = iExecutors;
        this.mActivity = activity;
        this.mLogger = iLogger;
        iLogger.logDebug("Initializing MSA and ADAL authenticators");
        this.mMSAAuthenticator.init(iExecutors, iHttpProvider, activity, iLogger);
        this.mADALAuthenticator.init(iExecutors, iHttpProvider, activity, iLogger);
        this.mInitialized = true;
    }

    @Override // com.onedrive.sdk.authentication.IAuthenticator
    public void login(String str, ICallback<IAccountInfo> iCallback) {
        if (!this.mInitialized) {
            throw new IllegalStateException("init must be called");
        }
        if (iCallback != null) {
            this.mLogger.logDebug("Starting login async");
            this.mExecutors.performOnBackground(new AnonymousClass1(str, iCallback));
            return;
        }
        throw new InvalidParameterException("loginCallback");
    }

    @Override // com.onedrive.sdk.authentication.IAuthenticator
    public void loginSilent(ICallback<IAccountInfo> iCallback) {
        if (!this.mInitialized) {
            throw new IllegalStateException("init must be called");
        }
        if (iCallback != null) {
            this.mLogger.logDebug("Starting login silent async");
            this.mExecutors.performOnBackground(new AnonymousClass3(iCallback));
            return;
        }
        throw new InvalidParameterException("loginCallback");
    }

    @Override // com.onedrive.sdk.authentication.IAuthenticator
    public void logout(ICallback<Void> iCallback) {
        if (!this.mInitialized) {
            throw new IllegalStateException("init must be called");
        }
        if (iCallback != null) {
            this.mLogger.logDebug("Starting logout async");
            this.mExecutors.performOnBackground(new AnonymousClass4(iCallback));
            return;
        }
        throw new InvalidParameterException("logoutCallback");
    }

    @Override // com.onedrive.sdk.authentication.IAuthenticator
    public synchronized IAccountInfo login(String str) {
        String account;
        IAccountInfo login;
        this.mLogger.logDebug("Starting login");
        SimpleWaiter simpleWaiter = new SimpleWaiter();
        AtomicReference atomicReference = new AtomicReference();
        AtomicReference atomicReference2 = new AtomicReference();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(atomicReference, simpleWaiter, atomicReference2);
        AccountType accountTypeInPreferences = getAccountTypeInPreferences();
        if (accountTypeInPreferences != null) {
            this.mLogger.logDebug(String.format("Found saved account information %s type of account", accountTypeInPreferences));
            account = null;
        } else {
            this.mLogger.logDebug("Creating disambiguation ui, waiting for user to sign in");
            new DisambiguationRequest(this.mActivity, anonymousClass2, this.mLogger).execute();
            simpleWaiter.waitForSignal();
            if (atomicReference2.get() == null) {
                DisambiguationResponse disambiguationResponse = (DisambiguationResponse) atomicReference.get();
                accountTypeInPreferences = disambiguationResponse.getAccountType();
                account = disambiguationResponse.getAccount();
            } else {
                throw ((ClientException) atomicReference2.get());
            }
        }
        int i10 = AnonymousClass5.$SwitchMap$com$onedrive$sdk$authentication$AccountType[accountTypeInPreferences.ordinal()];
        if (i10 == 1) {
            login = this.mADALAuthenticator.login(account);
        } else if (i10 == 2) {
            login = this.mMSAAuthenticator.login(account);
        } else {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Unrecognized account type " + accountTypeInPreferences);
            this.mLogger.logError("Unrecognized account type", unsupportedOperationException);
            throw unsupportedOperationException;
        }
        setAccountTypeInPreferences(accountTypeInPreferences);
        this.mAccountInfo.set(login);
        return this.mAccountInfo.get();
    }

    @Override // com.onedrive.sdk.authentication.IAuthenticator
    public synchronized IAccountInfo loginSilent() {
        if (this.mInitialized) {
            this.mLogger.logDebug("Starting login silent");
            AccountType accountTypeInPreferences = getAccountTypeInPreferences();
            if (accountTypeInPreferences != null) {
                this.mLogger.logDebug(String.format("Expecting %s type of account", accountTypeInPreferences));
            }
            this.mLogger.logDebug("Checking MSA");
            IAccountInfo loginSilent = this.mMSAAuthenticator.loginSilent();
            if (loginSilent != null) {
                this.mLogger.logDebug("Found account info in MSA");
                setAccountTypeInPreferences(accountTypeInPreferences);
                this.mAccountInfo.set(loginSilent);
                return loginSilent;
            }
            this.mLogger.logDebug("Checking ADAL");
            IAccountInfo loginSilent2 = this.mADALAuthenticator.loginSilent();
            this.mAccountInfo.set(loginSilent2);
            if (loginSilent2 != null) {
                this.mLogger.logDebug("Found account info in ADAL");
                setAccountTypeInPreferences(accountTypeInPreferences);
            }
            return this.mAccountInfo.get();
        }
        throw new IllegalStateException("init must be called");
    }

    @Override // com.onedrive.sdk.authentication.IAuthenticator
    public synchronized void logout() {
        if (this.mInitialized) {
            this.mLogger.logDebug("Starting logout");
            if (this.mMSAAuthenticator.getAccountInfo() != null) {
                this.mLogger.logDebug("Starting logout of MSA account");
                this.mMSAAuthenticator.logout();
            }
            if (this.mADALAuthenticator.getAccountInfo() != null) {
                this.mLogger.logDebug("Starting logout of ADAL account");
                this.mADALAuthenticator.logout();
            }
            getSharedPreferences().edit().clear().putInt("versionCode", 10301).commit();
        } else {
            throw new IllegalStateException("init must be called");
        }
    }
}
