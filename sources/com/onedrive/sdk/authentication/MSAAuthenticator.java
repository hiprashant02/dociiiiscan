package com.onedrive.sdk.authentication;

import android.app.Activity;
import android.content.SharedPreferences;
import com.microsoft.services.msa.LiveAuthException;
import com.microsoft.services.msa.LiveStatus;
import com.microsoft.services.msa.c;
import com.microsoft.services.msa.d;
import com.microsoft.services.msa.e;
import com.onedrive.sdk.concurrency.ICallback;
import com.onedrive.sdk.concurrency.IExecutors;
import com.onedrive.sdk.concurrency.SimpleWaiter;
import com.onedrive.sdk.core.ClientException;
import com.onedrive.sdk.core.OneDriveErrorCodes;
import com.onedrive.sdk.http.IHttpProvider;
import com.onedrive.sdk.logger.ILogger;
import java.security.InvalidParameterException;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes3.dex */
public abstract class MSAAuthenticator implements IAuthenticator {
    private static final String DEFAULT_USER_ID = "@@defaultUser";
    private static final String MSA_AUTHENTICATOR_PREFS = "MSAAuthenticatorPrefs";
    private static final String SIGN_IN_CANCELLED_MESSAGE = "The user cancelled the login operation.";
    private static final String USER_ID_KEY = "userId";
    public static final String VERSION_CODE_KEY = "versionCode";
    private Activity mActivity;
    private c mAuthClient;
    private IExecutors mExecutors;
    private boolean mInitialized;
    private ILogger mLogger;
    private final AtomicReference<String> mUserId = new AtomicReference<>();

    /* renamed from: com.onedrive.sdk.authentication.MSAAuthenticator$1  reason: invalid class name */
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
                MSAAuthenticator.this.mExecutors.performOnForeground((IExecutors) MSAAuthenticator.this.login(this.val$emailAddressHint), (ICallback<IExecutors>) this.val$loginCallback);
            } catch (ClientException e10) {
                MSAAuthenticator.this.mExecutors.performOnForeground(e10, this.val$loginCallback);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.onedrive.sdk.authentication.MSAAuthenticator$2  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass2 implements d {
        final /* synthetic */ AtomicReference val$error;
        final /* synthetic */ SimpleWaiter val$waiter;

        AnonymousClass2(SimpleWaiter simpleWaiter, AtomicReference atomicReference) {
            this.val$waiter = simpleWaiter;
            this.val$error = atomicReference;
        }

        @Override // com.microsoft.services.msa.d
        public void onAuthComplete(LiveStatus liveStatus, e eVar, Object obj) {
            if (liveStatus == LiveStatus.NOT_CONNECTED) {
                MSAAuthenticator.this.mLogger.logDebug("Received invalid login failure from silent authentication with MSA, ignoring.");
                return;
            }
            MSAAuthenticator.this.mLogger.logDebug("Successful interactive login");
            this.val$waiter.signal();
        }

        @Override // com.microsoft.services.msa.d
        public void onAuthError(LiveAuthException liveAuthException, Object obj) {
            OneDriveErrorCodes oneDriveErrorCodes = OneDriveErrorCodes.AuthenticationFailure;
            if (liveAuthException.a().equals(MSAAuthenticator.SIGN_IN_CANCELLED_MESSAGE)) {
                oneDriveErrorCodes = OneDriveErrorCodes.AuthenticationCancelled;
            }
            this.val$error.set(new ClientAuthenticatorException("Unable to login with MSA", liveAuthException, oneDriveErrorCodes));
            MSAAuthenticator.this.mLogger.logError(((ClientException) this.val$error.get()).getMessage(), (Throwable) this.val$error.get());
            this.val$waiter.signal();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.onedrive.sdk.authentication.MSAAuthenticator$3  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ String val$emailAddressHint;
        final /* synthetic */ d val$listener;

        AnonymousClass3(String str, d dVar) {
            this.val$emailAddressHint = str;
            this.val$listener = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            MSAAuthenticator.this.mAuthClient.i(MSAAuthenticator.this.mActivity, null, null, this.val$emailAddressHint, this.val$listener);
        }
    }

    /* renamed from: com.onedrive.sdk.authentication.MSAAuthenticator$4  reason: invalid class name */
    /* loaded from: classes3.dex */
    class AnonymousClass4 implements Runnable {
        final /* synthetic */ ICallback val$loginCallback;

        AnonymousClass4(ICallback iCallback) {
            this.val$loginCallback = iCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                MSAAuthenticator.this.mExecutors.performOnForeground((IExecutors) MSAAuthenticator.this.loginSilent(), (ICallback<IExecutors>) this.val$loginCallback);
            } catch (ClientException e10) {
                MSAAuthenticator.this.mExecutors.performOnForeground(e10, this.val$loginCallback);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.onedrive.sdk.authentication.MSAAuthenticator$5  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass5 implements d {
        final /* synthetic */ AtomicReference val$error;
        final /* synthetic */ SimpleWaiter val$loginSilentWaiter;

        AnonymousClass5(AtomicReference atomicReference, SimpleWaiter simpleWaiter) {
            this.val$error = atomicReference;
            this.val$loginSilentWaiter = simpleWaiter;
        }

        @Override // com.microsoft.services.msa.d
        public void onAuthComplete(LiveStatus liveStatus, e eVar, Object obj) {
            if (liveStatus == LiveStatus.NOT_CONNECTED) {
                this.val$error.set(new ClientAuthenticatorException("Failed silent login, interactive login required", OneDriveErrorCodes.AuthenticationFailure));
                MSAAuthenticator.this.mLogger.logError(((ClientException) this.val$error.get()).getMessage(), (Throwable) this.val$error.get());
            } else {
                MSAAuthenticator.this.mLogger.logDebug("Successful silent login");
            }
            this.val$loginSilentWaiter.signal();
        }

        @Override // com.microsoft.services.msa.d
        public void onAuthError(LiveAuthException liveAuthException, Object obj) {
            OneDriveErrorCodes oneDriveErrorCodes = OneDriveErrorCodes.AuthenticationFailure;
            if (liveAuthException.a().equals(MSAAuthenticator.SIGN_IN_CANCELLED_MESSAGE)) {
                oneDriveErrorCodes = OneDriveErrorCodes.AuthenticationCancelled;
            }
            this.val$error.set(new ClientAuthenticatorException("Login silent authentication error", liveAuthException, oneDriveErrorCodes));
            MSAAuthenticator.this.mLogger.logError(((ClientException) this.val$error.get()).getMessage(), (Throwable) this.val$error.get());
            this.val$loginSilentWaiter.signal();
        }
    }

    /* renamed from: com.onedrive.sdk.authentication.MSAAuthenticator$6  reason: invalid class name */
    /* loaded from: classes3.dex */
    class AnonymousClass6 implements Runnable {
        final /* synthetic */ ICallback val$logoutCallback;

        AnonymousClass6(ICallback iCallback) {
            this.val$logoutCallback = iCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                MSAAuthenticator.this.logout();
                MSAAuthenticator.this.mExecutors.performOnForeground((IExecutors) null, this.val$logoutCallback);
            } catch (ClientException e10) {
                MSAAuthenticator.this.mExecutors.performOnForeground(e10, this.val$logoutCallback);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.onedrive.sdk.authentication.MSAAuthenticator$7  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass7 implements d {
        final /* synthetic */ AtomicReference val$error;
        final /* synthetic */ SimpleWaiter val$logoutWaiter;

        AnonymousClass7(SimpleWaiter simpleWaiter, AtomicReference atomicReference) {
            this.val$logoutWaiter = simpleWaiter;
            this.val$error = atomicReference;
        }

        @Override // com.microsoft.services.msa.d
        public void onAuthComplete(LiveStatus liveStatus, e eVar, Object obj) {
            MSAAuthenticator.this.mLogger.logDebug("Logout completed");
            this.val$logoutWaiter.signal();
        }

        @Override // com.microsoft.services.msa.d
        public void onAuthError(LiveAuthException liveAuthException, Object obj) {
            this.val$error.set(new ClientAuthenticatorException("MSA Logout failed", liveAuthException, OneDriveErrorCodes.AuthenticationFailure));
            MSAAuthenticator.this.mLogger.logError(((ClientException) this.val$error.get()).getMessage(), (Throwable) this.val$error.get());
            this.val$logoutWaiter.signal();
        }
    }

    private SharedPreferences getSharedPreferences() {
        return this.mActivity.getSharedPreferences(MSA_AUTHENTICATOR_PREFS, 0);
    }

    @Override // com.onedrive.sdk.authentication.IAuthenticator
    public IAccountInfo getAccountInfo() {
        e g10 = this.mAuthClient.g();
        if (g10 == null) {
            return null;
        }
        return new MSAAccountInfo(this, g10, this.mLogger);
    }

    public abstract String getClientId();

    public abstract String[] getScopes();

    @Override // com.onedrive.sdk.authentication.IAuthenticator
    public synchronized void init(IExecutors iExecutors, IHttpProvider iHttpProvider, Activity activity, ILogger iLogger) {
        if (this.mInitialized) {
            return;
        }
        this.mExecutors = iExecutors;
        this.mActivity = activity;
        this.mLogger = iLogger;
        this.mInitialized = true;
        this.mAuthClient = new c(activity, getClientId(), Arrays.asList(getScopes()));
        this.mUserId.set(getSharedPreferences().getString("userId", null));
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
            this.mExecutors.performOnBackground(new AnonymousClass4(iCallback));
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
            this.mExecutors.performOnBackground(new AnonymousClass6(iCallback));
            return;
        }
        throw new InvalidParameterException("logoutCallback");
    }

    @Override // com.onedrive.sdk.authentication.IAuthenticator
    public synchronized IAccountInfo login(String str) {
        if (this.mInitialized) {
            this.mLogger.logDebug("Starting login");
            AtomicReference atomicReference = new AtomicReference();
            SimpleWaiter simpleWaiter = new SimpleWaiter();
            this.mActivity.runOnUiThread(new AnonymousClass3(str, new AnonymousClass2(simpleWaiter, atomicReference)));
            this.mLogger.logDebug("Waiting for MSA callback");
            simpleWaiter.waitForSignal();
            ClientException clientException = (ClientException) atomicReference.get();
            if (clientException == null) {
                if (str == null) {
                    str = DEFAULT_USER_ID;
                }
                this.mUserId.set(str);
                getSharedPreferences().edit().putString("userId", this.mUserId.get()).putInt("versionCode", 10301).apply();
            } else {
                throw clientException;
            }
        } else {
            throw new IllegalStateException("init must be called");
        }
        return getAccountInfo();
    }

    @Override // com.onedrive.sdk.authentication.IAuthenticator
    public synchronized IAccountInfo loginSilent() {
        if (this.mInitialized) {
            this.mLogger.logDebug("Starting login silent");
            if (getSharedPreferences().getInt("versionCode", 0) >= 10112 && this.mUserId.get() == null) {
                this.mLogger.logDebug("No login information found for silent authentication");
                return null;
            }
            SimpleWaiter simpleWaiter = new SimpleWaiter();
            AtomicReference atomicReference = new AtomicReference();
            if (!this.mAuthClient.j(new AnonymousClass5(atomicReference, simpleWaiter)).booleanValue()) {
                this.mLogger.logDebug("MSA silent auth fast-failed");
                return null;
            }
            this.mLogger.logDebug("Waiting for MSA callback");
            simpleWaiter.waitForSignal();
            ClientException clientException = (ClientException) atomicReference.get();
            if (clientException == null) {
                return getAccountInfo();
            }
            throw clientException;
        }
        throw new IllegalStateException("init must be called");
    }

    @Override // com.onedrive.sdk.authentication.IAuthenticator
    public synchronized void logout() {
        if (this.mInitialized) {
            this.mLogger.logDebug("Starting logout");
            SimpleWaiter simpleWaiter = new SimpleWaiter();
            AtomicReference atomicReference = new AtomicReference();
            this.mAuthClient.l(new AnonymousClass7(simpleWaiter, atomicReference));
            this.mLogger.logDebug("Waiting for logout to complete");
            simpleWaiter.waitForSignal();
            this.mLogger.logDebug("Clearing all MSA Authenticator shared preferences");
            getSharedPreferences().edit().clear().putInt("versionCode", 10301).apply();
            this.mUserId.set(null);
            ClientException clientException = (ClientException) atomicReference.get();
            if (clientException != null) {
                throw clientException;
            }
        } else {
            throw new IllegalStateException("init must be called");
        }
    }
}
