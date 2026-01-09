package com.onedrive.sdk.authentication;

import android.app.Activity;
import android.content.SharedPreferences;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import com.microsoft.aad.adal.AuthenticationCallback;
import com.microsoft.aad.adal.AuthenticationCancelError;
import com.microsoft.aad.adal.AuthenticationContext;
import com.microsoft.aad.adal.AuthenticationException;
import com.microsoft.aad.adal.AuthenticationResult;
import com.microsoft.aad.adal.PromptBehavior;
import com.onedrive.sdk.authentication.adal.BrokerPermissionsChecker;
import com.onedrive.sdk.concurrency.ICallback;
import com.onedrive.sdk.concurrency.IExecutors;
import com.onedrive.sdk.concurrency.SimpleWaiter;
import com.onedrive.sdk.core.ClientException;
import com.onedrive.sdk.core.OneDriveErrorCodes;
import com.onedrive.sdk.extensions.IOneDriveClient;
import com.onedrive.sdk.http.BaseRequest;
import com.onedrive.sdk.http.HttpMethod;
import com.onedrive.sdk.http.IHttpProvider;
import com.onedrive.sdk.logger.ILogger;
import com.onedrive.sdk.options.HeaderOption;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import javax.crypto.NoSuchPaddingException;
/* loaded from: classes3.dex */
public abstract class ADALAuthenticator implements IAuthenticator {
    private static final String ADAL_AUTHENTICATOR_PREFS = "ADALAuthenticatorPrefs";
    private static final String DISCOVERY_SERVICE_URL = "https://api.office.com/discovery/v2.0/me/Services";
    private static final String DISCOVER_SERVICE_RESOURCE_ID = "https://api.office.com/discovery/";
    private static final String LOGIN_AUTHORITY = "https://login.windows.net/common/oauth2/authorize";
    private static final String RESOURCE_URL_KEY = "resourceUrl";
    private static final String SERVICE_INFO_KEY = "serviceInfo";
    private static final String USER_ID_KEY = "userId";
    private static final boolean VALIDATE_AUTHORITY = true;
    private static final String VERSION_CODE_KEY = "versionCode";
    private Activity mActivity;
    private AuthenticationContext mAdalContext;
    private IExecutors mExecutors;
    private IHttpProvider mHttpProvider;
    private boolean mInitialized;
    private ILogger mLogger;
    private final AtomicReference<String> mResourceUrl = new AtomicReference<>();
    private final AtomicReference<String> mUserId = new AtomicReference<>();
    private final AtomicReference<ServiceInfo> mOneDriveServiceInfo = new AtomicReference<>();
    private final AtomicReference<IAccountInfo> mAccountInfo = new AtomicReference<>();

    /* renamed from: com.onedrive.sdk.authentication.ADALAuthenticator$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ String val$emailAddressHint;
        final /* synthetic */ ICallback val$loginCallback;

        AnonymousClass1(ICallback iCallback, String str) {
            this.val$loginCallback = iCallback;
            this.val$emailAddressHint = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.val$loginCallback.success(ADALAuthenticator.this.login(this.val$emailAddressHint));
            } catch (ClientException e10) {
                this.val$loginCallback.failure(e10);
            }
        }
    }

    /* renamed from: com.onedrive.sdk.authentication.ADALAuthenticator$2  reason: invalid class name */
    /* loaded from: classes3.dex */
    class AnonymousClass2 implements Runnable {
        final /* synthetic */ ICallback val$loginCallback;

        AnonymousClass2(ICallback iCallback) {
            this.val$loginCallback = iCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ADALAuthenticator.this.mExecutors.performOnForeground((IExecutors) ADALAuthenticator.this.loginSilent(), (ICallback<IExecutors>) this.val$loginCallback);
            } catch (ClientException e10) {
                ADALAuthenticator.this.mExecutors.performOnForeground(e10, this.val$loginCallback);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.onedrive.sdk.authentication.ADALAuthenticator$3  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass3 implements AuthenticationCallback<AuthenticationResult> {
        final /* synthetic */ AtomicReference val$authResult;
        final /* synthetic */ AtomicReference val$error;
        final /* synthetic */ SimpleWaiter val$loginSilentWaiter;

        AnonymousClass3(AtomicReference atomicReference, SimpleWaiter simpleWaiter, AtomicReference atomicReference2) {
            this.val$authResult = atomicReference;
            this.val$loginSilentWaiter = simpleWaiter;
            this.val$error = atomicReference2;
        }

        public void onError(Exception exc) {
            String str = "Silent authentication failure from ADAL";
            if (exc instanceof AuthenticationException) {
                str = String.format("%s; Code %s", "Silent authentication failure from ADAL", ((AuthenticationException) exc).getCode().getDescription());
            }
            ADALAuthenticator.this.mLogger.logDebug(str);
            this.val$error.set(new ClientAuthenticatorException(str, exc, OneDriveErrorCodes.AuthenticationFailure));
            this.val$loginSilentWaiter.signal();
        }

        public void onSuccess(AuthenticationResult authenticationResult) {
            ADALAuthenticator.this.mLogger.logDebug(String.format("Successful silent auth for user id '%s', tenant id '%s'", authenticationResult.getUserInfo() == null ? "Invalid User Id" : authenticationResult.getUserInfo().getUserId(), authenticationResult.getTenantId()));
            this.val$authResult.set(authenticationResult);
            this.val$loginSilentWaiter.signal();
        }
    }

    /* renamed from: com.onedrive.sdk.authentication.ADALAuthenticator$4  reason: invalid class name */
    /* loaded from: classes3.dex */
    class AnonymousClass4 implements Runnable {
        final /* synthetic */ ICallback val$logoutCallback;

        AnonymousClass4(ICallback iCallback) {
            this.val$logoutCallback = iCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ADALAuthenticator.this.logout();
                ADALAuthenticator.this.mExecutors.performOnForeground((IExecutors) null, this.val$logoutCallback);
            } catch (ClientException unused) {
                ADALAuthenticator.this.mExecutors.performOnForeground((IExecutors) null, this.val$logoutCallback);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.onedrive.sdk.authentication.ADALAuthenticator$5  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass5 implements AuthenticationCallback<AuthenticationResult> {
        final /* synthetic */ SimpleWaiter val$discoveryCallbackWaiter;
        final /* synthetic */ AtomicReference val$discoveryServiceToken;
        final /* synthetic */ AtomicReference val$error;

        AnonymousClass5(AtomicReference atomicReference, SimpleWaiter simpleWaiter, AtomicReference atomicReference2) {
            this.val$discoveryServiceToken = atomicReference;
            this.val$discoveryCallbackWaiter = simpleWaiter;
            this.val$error = atomicReference2;
        }

        public void onError(Exception exc) {
            OneDriveErrorCodes oneDriveErrorCodes = OneDriveErrorCodes.AuthenticationFailure;
            if (exc instanceof AuthenticationCancelError) {
                oneDriveErrorCodes = OneDriveErrorCodes.AuthenticationCancelled;
            }
            String str = "Error while retrieving the discovery service auth token";
            if (exc instanceof AuthenticationException) {
                str = String.format("%s; Code %s", "Error while retrieving the discovery service auth token", ((AuthenticationException) exc).getCode().getDescription());
            }
            this.val$error.set(new ClientAuthenticatorException(str, exc, oneDriveErrorCodes));
            ADALAuthenticator.this.mLogger.logError("Error while attempting to login interactively", (Throwable) this.val$error.get());
            this.val$discoveryCallbackWaiter.signal();
        }

        public void onSuccess(AuthenticationResult authenticationResult) {
            ADALAuthenticator.this.mLogger.logDebug(String.format("Successful response from the discover service for user id '%s', tenant id '%s'", authenticationResult.getUserInfo() == null ? "Invalid User Id" : authenticationResult.getUserInfo().getUserId(), authenticationResult.getTenantId()));
            this.val$discoveryServiceToken.set(authenticationResult);
            this.val$discoveryCallbackWaiter.signal();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.onedrive.sdk.authentication.ADALAuthenticator$6  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass6 extends BaseRequest {
        AnonymousClass6(String str, IOneDriveClient iOneDriveClient, List list, Class cls) {
            super(str, iOneDriveClient, list, cls);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.onedrive.sdk.authentication.ADALAuthenticator$7  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass7 implements AuthenticationCallback<AuthenticationResult> {
        final /* synthetic */ SimpleWaiter val$authorityCallbackWaiter;
        final /* synthetic */ AtomicReference val$error;
        final /* synthetic */ AtomicReference val$oneDriveServiceAuthToken;

        AnonymousClass7(AtomicReference atomicReference, SimpleWaiter simpleWaiter, AtomicReference atomicReference2) {
            this.val$oneDriveServiceAuthToken = atomicReference;
            this.val$authorityCallbackWaiter = simpleWaiter;
            this.val$error = atomicReference2;
        }

        public void onError(Exception exc) {
            OneDriveErrorCodes oneDriveErrorCodes = OneDriveErrorCodes.AuthenticationFailure;
            if (exc instanceof AuthenticationCancelError) {
                oneDriveErrorCodes = OneDriveErrorCodes.AuthenticationCancelled;
            }
            String str = "Error while retrieving the service specific auth token";
            if (exc instanceof AuthenticationException) {
                str = String.format("%s; Code %s", "Error while retrieving the service specific auth token", ((AuthenticationException) exc).getCode().getDescription());
            }
            this.val$error.set(new ClientAuthenticatorException(str, exc, oneDriveErrorCodes));
            ADALAuthenticator.this.mLogger.logError("Unable to refresh token into OneDrive service access token", (Throwable) this.val$error.get());
            this.val$authorityCallbackWaiter.signal();
        }

        public void onSuccess(AuthenticationResult authenticationResult) {
            ADALAuthenticator.this.mLogger.logDebug("Successful refreshed the OneDrive service authentication token");
            this.val$oneDriveServiceAuthToken.set(authenticationResult);
            this.val$authorityCallbackWaiter.signal();
        }
    }

    private AuthenticationResult getDiscoveryServiceAuthResult(String str) {
        SimpleWaiter simpleWaiter = new SimpleWaiter();
        AtomicReference atomicReference = new AtomicReference();
        AtomicReference atomicReference2 = new AtomicReference();
        AnonymousClass5 anonymousClass5 = new AnonymousClass5(atomicReference2, simpleWaiter, atomicReference);
        this.mLogger.logDebug("Starting interactive login for the discover service access token");
        this.mAdalContext.acquireToken(DISCOVER_SERVICE_RESOURCE_ID, getClientId(), getRedirectUrl(), str, PromptBehavior.Auto, (String) null, anonymousClass5);
        this.mLogger.logDebug("Waiting for interactive login to complete");
        simpleWaiter.waitForSignal();
        if (atomicReference.get() == null) {
            return (AuthenticationResult) atomicReference2.get();
        }
        throw ((ClientException) atomicReference.get());
    }

    private ServiceInfo getOneDriveApiService(ServiceInfo[] serviceInfoArr) {
        for (ServiceInfo serviceInfo : serviceInfoArr) {
            this.mLogger.logDebug(String.format("Service info resource id%s capabilities %s version %s", serviceInfo.serviceResourceId, serviceInfo.capability, serviceInfo.serviceApiVersion));
            if (serviceInfo.capability.equalsIgnoreCase("MyFiles") && serviceInfo.serviceApiVersion.equalsIgnoreCase("v2.0")) {
                return serviceInfo;
            }
        }
        throw new ClientAuthenticatorException("Unable to file the files services from the directory provider", OneDriveErrorCodes.AuthenticationFailure);
    }

    private AuthenticationResult getOneDriveServiceAuthResult(ServiceInfo serviceInfo) {
        SimpleWaiter simpleWaiter = new SimpleWaiter();
        AtomicReference atomicReference = new AtomicReference();
        AtomicReference atomicReference2 = new AtomicReference();
        AnonymousClass7 anonymousClass7 = new AnonymousClass7(atomicReference2, simpleWaiter, atomicReference);
        this.mLogger.logDebug("Starting OneDrive resource refresh token request");
        this.mAdalContext.acquireToken(this.mActivity, serviceInfo.serviceResourceId, getClientId(), getRedirectUrl(), PromptBehavior.Auto, anonymousClass7);
        this.mLogger.logDebug("Waiting for token refresh");
        simpleWaiter.waitForSignal();
        if (atomicReference.get() == null) {
            return (AuthenticationResult) atomicReference2.get();
        }
        throw ((ClientException) atomicReference.get());
    }

    private ServiceInfo getOneDriveServiceInfoFromDiscoveryService(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new HeaderOption("Authorization", AuthorizationInterceptor.OAUTH_BEARER_PREFIX + str));
        this.mLogger.logDebug("Starting discovery service request");
        AnonymousClass6 anonymousClass6 = new AnonymousClass6(DISCOVERY_SERVICE_URL, null, arrayList, null);
        anonymousClass6.setHttpMethod(HttpMethod.GET);
        return getOneDriveApiService(((DiscoveryServiceResponse) this.mHttpProvider.send(anonymousClass6, DiscoveryServiceResponse.class, null)).services);
    }

    private SharedPreferences getSharedPreferences() {
        return this.mActivity.getSharedPreferences(ADAL_AUTHENTICATOR_PREFS, 0);
    }

    @Override // com.onedrive.sdk.authentication.IAuthenticator
    public IAccountInfo getAccountInfo() {
        return this.mAccountInfo.get();
    }

    protected abstract String getClientId();

    protected abstract String getRedirectUrl();

    @Override // com.onedrive.sdk.authentication.IAuthenticator
    public synchronized void init(IExecutors iExecutors, IHttpProvider iHttpProvider, Activity activity, ILogger iLogger) {
        if (this.mInitialized) {
            return;
        }
        this.mExecutors = iExecutors;
        this.mHttpProvider = iHttpProvider;
        this.mActivity = activity;
        this.mLogger = iLogger;
        new BrokerPermissionsChecker(activity, iLogger).check();
        try {
            this.mAdalContext = new AuthenticationContext(activity, LOGIN_AUTHORITY, true);
            SharedPreferences sharedPreferences = getSharedPreferences();
            ServiceInfo serviceInfo = null;
            this.mUserId.set(sharedPreferences.getString("userId", null));
            this.mResourceUrl.set(sharedPreferences.getString(RESOURCE_URL_KEY, null));
            String string = sharedPreferences.getString(SERVICE_INFO_KEY, null);
            if (string != null) {
                try {
                    serviceInfo = (ServiceInfo) this.mHttpProvider.getSerializer().deserializeObject(string, ServiceInfo.class);
                } catch (Exception e10) {
                    this.mLogger.logError("Unable to parse serviceInfo from saved preferences", e10);
                }
            }
            this.mOneDriveServiceInfo.set(serviceInfo);
            this.mInitialized = true;
            if (this.mUserId.get() != null || this.mResourceUrl.get() != null || this.mOneDriveServiceInfo.get() != null) {
                this.mLogger.logDebug("Found existing login information");
                if (this.mUserId.get() == null || this.mResourceUrl.get() == null || this.mOneDriveServiceInfo.get() == null) {
                    this.mLogger.logDebug("Existing login information was incompletely, flushing sign in state");
                    logout();
                }
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e11) {
            ClientAuthenticatorException clientAuthenticatorException = new ClientAuthenticatorException("Unable to access required cryptographic libraries for ADAL", e11, OneDriveErrorCodes.AuthenticationFailure);
            this.mLogger.logError("Problem creating the AuthenticationContext for ADAL", clientAuthenticatorException);
            throw clientAuthenticatorException;
        }
    }

    @Override // com.onedrive.sdk.authentication.IAuthenticator
    public void login(String str, ICallback<IAccountInfo> iCallback) {
        if (!this.mInitialized) {
            throw new IllegalStateException("init must be called");
        }
        if (iCallback != null) {
            this.mLogger.logDebug("Starting login async");
            this.mExecutors.performOnBackground(new AnonymousClass1(iCallback, str));
            return;
        }
        throw new IllegalArgumentException("loginCallback");
    }

    @Override // com.onedrive.sdk.authentication.IAuthenticator
    public void loginSilent(ICallback<IAccountInfo> iCallback) {
        if (!this.mInitialized) {
            throw new IllegalStateException("init must be called");
        }
        if (iCallback != null) {
            this.mLogger.logDebug("Starting login silent async");
            this.mExecutors.performOnBackground(new AnonymousClass2(iCallback));
            return;
        }
        throw new IllegalArgumentException("loginCallback");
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
        throw new IllegalArgumentException("logoutCallback");
    }

    @Override // com.onedrive.sdk.authentication.IAuthenticator
    public synchronized IAccountInfo login(String str) {
        if (this.mInitialized) {
            this.mLogger.logDebug("Starting login");
            AuthenticationResult discoveryServiceAuthResult = getDiscoveryServiceAuthResult(str);
            if (discoveryServiceAuthResult.getStatus() == AuthenticationResult.AuthenticationStatus.Succeeded) {
                ServiceInfo oneDriveServiceInfoFromDiscoveryService = getOneDriveServiceInfoFromDiscoveryService(discoveryServiceAuthResult.getAccessToken());
                AuthenticationResult oneDriveServiceAuthResult = getOneDriveServiceAuthResult(oneDriveServiceInfoFromDiscoveryService);
                String serializeObject = this.mHttpProvider.getSerializer().serializeObject(oneDriveServiceInfoFromDiscoveryService);
                this.mLogger.logDebug("Successful login, saving information for silent re-auth");
                SharedPreferences sharedPreferences = getSharedPreferences();
                this.mResourceUrl.set(oneDriveServiceInfoFromDiscoveryService.serviceEndpointUri);
                this.mUserId.set(discoveryServiceAuthResult.getUserInfo().getUserId());
                this.mOneDriveServiceInfo.set(oneDriveServiceInfoFromDiscoveryService);
                sharedPreferences.edit().putString(RESOURCE_URL_KEY, this.mResourceUrl.get()).putString("userId", this.mUserId.get()).putString(SERVICE_INFO_KEY, serializeObject).putInt("versionCode", 10301).apply();
                this.mLogger.logDebug("Successfully retrieved login information");
                ILogger iLogger = this.mLogger;
                iLogger.logDebug("   Resource Url: " + this.mResourceUrl.get());
                ILogger iLogger2 = this.mLogger;
                iLogger2.logDebug("   User ID: " + this.mUserId.get());
                ILogger iLogger3 = this.mLogger;
                iLogger3.logDebug("   Service Info: " + serializeObject);
                this.mAccountInfo.set(new ADALAccountInfo(this, oneDriveServiceAuthResult, oneDriveServiceInfoFromDiscoveryService, this.mLogger));
            } else {
                ClientAuthenticatorException clientAuthenticatorException = new ClientAuthenticatorException("Unable to authenticate user with ADAL, Error Code: " + discoveryServiceAuthResult.getErrorCode() + " Error Message" + discoveryServiceAuthResult.getErrorDescription(), OneDriveErrorCodes.AuthenticationFailure);
                this.mLogger.logError("Unsuccessful login attempt", clientAuthenticatorException);
                throw clientAuthenticatorException;
            }
        } else {
            throw new IllegalStateException("init must be called");
        }
        return this.mAccountInfo.get();
    }

    @Override // com.onedrive.sdk.authentication.IAuthenticator
    public synchronized IAccountInfo loginSilent() {
        if (this.mInitialized) {
            this.mLogger.logDebug("Starting login silent");
            if (this.mResourceUrl.get() == null) {
                this.mLogger.logDebug("No login information found for silent authentication");
                return null;
            }
            SimpleWaiter simpleWaiter = new SimpleWaiter();
            AtomicReference atomicReference = new AtomicReference();
            AtomicReference atomicReference2 = new AtomicReference();
            this.mAdalContext.acquireTokenSilent(this.mOneDriveServiceInfo.get().serviceResourceId, getClientId(), this.mUserId.get(), new AnonymousClass3(atomicReference, simpleWaiter, atomicReference2));
            simpleWaiter.waitForSignal();
            if (atomicReference2.get() == null) {
                this.mAccountInfo.set(new ADALAccountInfo(this, (AuthenticationResult) atomicReference.get(), this.mOneDriveServiceInfo.get(), this.mLogger));
                return this.mAccountInfo.get();
            }
            throw ((ClientException) atomicReference2.get());
        }
        throw new IllegalStateException("init must be called");
    }

    @Override // com.onedrive.sdk.authentication.IAuthenticator
    public synchronized void logout() {
        if (this.mInitialized) {
            this.mLogger.logDebug("Starting logout");
            this.mLogger.logDebug("Clearing ADAL cache");
            this.mAdalContext.getCache().removeAll();
            this.mLogger.logDebug("Clearing all webview cookies");
            CookieSyncManager.createInstance(this.mActivity);
            CookieManager.getInstance().removeAllCookie();
            CookieSyncManager.getInstance().sync();
            this.mLogger.logDebug("Clearing all ADAL Authenticator shared preferences");
            getSharedPreferences().edit().clear().putInt("versionCode", 10301).apply();
            this.mUserId.set(null);
            this.mResourceUrl.set(null);
        } else {
            throw new IllegalStateException("init must be called");
        }
    }
}
