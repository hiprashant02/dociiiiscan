package com.microsoft.identity.common.internal.ui.webview;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.webkit.ClientCertRequest;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import com.microsoft.identity.common.adal.internal.util.StringExtensions;
import com.microsoft.identity.common.internal.broker.PackageHelper;
import com.microsoft.identity.common.internal.ui.webview.certbasedauth.AbstractCertBasedAuthChallengeHandler;
import com.microsoft.identity.common.internal.ui.webview.certbasedauth.AbstractSmartcardCertBasedAuthChallengeHandler;
import com.microsoft.identity.common.internal.ui.webview.certbasedauth.CertBasedAuthFactory;
import com.microsoft.identity.common.internal.ui.webview.challengehandlers.PKeyAuthChallengeHandler;
import com.microsoft.identity.common.java.AuthenticationConstants;
import com.microsoft.identity.common.java.challengehandlers.PKeyAuthChallengeFactory;
import com.microsoft.identity.common.java.exception.ClientException;
import com.microsoft.identity.common.java.exception.ErrorStrings;
import com.microsoft.identity.common.java.providers.RawAuthorizationResult;
import com.microsoft.identity.common.java.ui.webview.authorization.IAuthorizationCompletionCallback;
import com.microsoft.identity.common.java.util.StringUtil;
import com.microsoft.identity.common.logging.Logger;
import java.net.URISyntaxException;
import java.util.Locale;
/* loaded from: classes4.dex */
public class AzureActiveDirectoryWebViewClient extends OAuth2WebViewClient {
    public static final String ERROR = "error";
    public static final String ERROR_DESCRIPTION = "error_description";
    public static final String ERROR_SUBCODE = "error_subcode";
    private static final String TAG = "AzureActiveDirectoryWebViewClient";
    private AbstractCertBasedAuthChallengeHandler mCertBasedAuthChallengeHandler;
    private final CertBasedAuthFactory mCertBasedAuthFactory;
    private final String mRedirectUrl;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.internal.ui.webview.AzureActiveDirectoryWebViewClient$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ String val$appLink;
        final /* synthetic */ WebView val$view;

        AnonymousClass1(String str, WebView webView) {
            this.val$appLink = str;
            this.val$view = webView;
        }

        @Override // java.lang.Runnable
        public void run() {
            AzureActiveDirectoryWebViewClient.this.getActivity().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(this.val$appLink.replace(AuthenticationConstants.Broker.BROWSER_EXT_PREFIX, AuthenticationConstants.Broker.REDIRECT_SSL_PREFIX))));
            this.val$view.stopLoading();
        }
    }

    /* renamed from: com.microsoft.identity.common.internal.ui.webview.AzureActiveDirectoryWebViewClient$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass2 implements CertBasedAuthFactory.CertBasedAuthChallengeHandlerCallback {
        final /* synthetic */ ClientCertRequest val$clientCertRequest;

        AnonymousClass2(ClientCertRequest clientCertRequest) {
            this.val$clientCertRequest = clientCertRequest;
        }

        @Override // com.microsoft.identity.common.internal.ui.webview.certbasedauth.CertBasedAuthFactory.CertBasedAuthChallengeHandlerCallback
        public void onReceived(AbstractCertBasedAuthChallengeHandler abstractCertBasedAuthChallengeHandler) {
            AzureActiveDirectoryWebViewClient.this.mCertBasedAuthChallengeHandler = abstractCertBasedAuthChallengeHandler;
            if (AzureActiveDirectoryWebViewClient.this.mCertBasedAuthChallengeHandler == null) {
                this.val$clientCertRequest.cancel();
            } else {
                AzureActiveDirectoryWebViewClient.this.mCertBasedAuthChallengeHandler.processChallenge(this.val$clientCertRequest);
            }
        }
    }

    public AzureActiveDirectoryWebViewClient(Activity activity, IAuthorizationCompletionCallback iAuthorizationCompletionCallback, OnPageLoadedCallback onPageLoadedCallback, String str) {
        super(activity, iAuthorizationCompletionCallback, onPageLoadedCallback);
        this.mRedirectUrl = str;
        this.mCertBasedAuthFactory = new CertBasedAuthFactory(activity);
    }

    private boolean handleUrl(WebView webView, String str) {
        String str2 = TAG + ":handleUrl";
        String lowerCase = str.toLowerCase(Locale.US);
        try {
            if (isPkeyAuthUrl(lowerCase)) {
                Logger.info(str2, "WebView detected request for pkeyauth challenge.");
                new PKeyAuthChallengeHandler(webView, getCompletionCallback()).processChallenge(new PKeyAuthChallengeFactory().getPKeyAuthChallengeFromWebViewRedirect(str));
                return true;
            } else if (isRedirectUrl(lowerCase)) {
                Logger.info(str2, "Navigation starts with the redirect uri.");
                processRedirectUrl(webView, str);
                return true;
            } else if (isWebsiteRequestUrl(lowerCase)) {
                Logger.info(str2, "It is an external website request");
                processWebsiteRequest(webView, str);
                return true;
            } else if (isInstallRequestUrl(lowerCase)) {
                Logger.info(str2, "It is an install request");
                processInstallRequest(webView, str);
                return true;
            } else if (isWebCpUrl(lowerCase)) {
                Logger.info(str2, "It is a request from WebCP");
                processWebCpRequest(webView, str);
                return true;
            } else if (isPlayStoreUrl(lowerCase)) {
                Logger.info(str2, "Request to open PlayStore.");
                return processPlayStoreURL(webView, str);
            } else if (isAuthAppMFAUrl(lowerCase)) {
                Logger.info(str2, "Request to link account with Authenticator.");
                processAuthAppMFAUrl(str);
                return true;
            } else if (isInvalidRedirectUri(str)) {
                Logger.info(str2, "Check for Redirect Uri.");
                processInvalidRedirectUri(webView, str);
                return true;
            } else if (isBlankPageRequest(lowerCase)) {
                Logger.info(str2, "It is an blank page request");
                return true;
            } else if (isUriSSLProtected(lowerCase)) {
                Logger.info(str2, "Check for SSL protection");
                processSSLProtectionCheck(webView, str);
                return true;
            } else {
                Logger.info(str2, "This maybe a valid URI, but no special handling for this mentioned URI, hence deferring to WebView for loading.");
                processInvalidUrl(str);
                return false;
            }
        } catch (ClientException e10) {
            Logger.error(str2, e10.getErrorCode(), null);
            Logger.errorPII(str2, e10.getMessage(), e10);
            returnError(e10.getErrorCode(), e10.getMessage());
            webView.stopLoading();
            return true;
        }
    }

    private boolean isAuthAppMFAUrl(String str) {
        return str.startsWith(AuthenticationConstants.Broker.AUTHENTICATOR_MFA_LINKING_PREFIX);
    }

    private boolean isBlankPageRequest(String str) {
        return "about:blank".equals(str);
    }

    private boolean isBrokerRequest(Intent intent) {
        if (intent != null && !StringExtensions.isNullOrBlank(intent.getStringExtra(AuthenticationConstants.Broker.BROKER_REQUEST))) {
            return true;
        }
        return false;
    }

    private boolean isInstallRequestUrl(String str) {
        return str.startsWith(AuthenticationConstants.Broker.BROWSER_EXT_INSTALL_PREFIX);
    }

    private boolean isInvalidRedirectUri(String str) {
        if (isBrokerRequest(getActivity().getIntent()) && str.startsWith("msauth")) {
            return true;
        }
        return false;
    }

    private boolean isPkeyAuthUrl(String str) {
        return str.startsWith(AuthenticationConstants.Broker.PKEYAUTH_REDIRECT.toLowerCase(Locale.ROOT));
    }

    private boolean isPlayStoreUrl(String str) {
        return str.startsWith(AuthenticationConstants.Broker.PLAY_STORE_INSTALL_PREFIX);
    }

    private boolean isRedirectUrl(String str) {
        return str.startsWith(this.mRedirectUrl.toLowerCase(Locale.US));
    }

    private boolean isUriSSLProtected(String str) {
        return !str.startsWith(AuthenticationConstants.Broker.REDIRECT_SSL_PREFIX);
    }

    private boolean isWebCpUrl(String str) {
        return str.startsWith(AuthenticationConstants.Broker.BROWSER_EXT_WEB_CP);
    }

    private boolean isWebsiteRequestUrl(String str) {
        return str.startsWith(AuthenticationConstants.Broker.BROWSER_EXT_PREFIX);
    }

    private void launchCompanyPortal() {
        Logger.verbose(TAG + ":launchCompanyPortal", "Sending intent to launch the CompanyPortal.");
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(AuthenticationConstants.Broker.COMPANY_PORTAL_APP_PACKAGE_NAME, AuthenticationConstants.Broker.COMPANY_PORTAL_APP_LAUNCH_ACTIVITY_NAME));
        intent.addFlags(268468224);
        getActivity().startActivity(intent);
        returnResult(RawAuthorizationResult.ResultCode.MDM_FLOW);
    }

    private void openLinkInBrowser(String str) {
        String str2 = TAG + ":openLinkInBrowser";
        Logger.info(str2, "Try to open url link in browser");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str.replace(AuthenticationConstants.Broker.BROWSER_EXT_PREFIX, AuthenticationConstants.Broker.REDIRECT_SSL_PREFIX)));
        if (intent.resolveActivity(getActivity().getPackageManager()) != null) {
            getActivity().startActivity(intent);
        } else {
            Logger.warn(str2, "Unable to find an app to resolve the activity.");
        }
    }

    private void processAuthAppMFAUrl(String str) {
        String str2 = TAG + ":processAuthAppMFAUrl";
        Logger.verbose(str2, "Linking Account in Broker for MFA.");
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.addFlags(268435456);
            getActivity().startActivity(intent);
        } catch (ActivityNotFoundException e10) {
            Logger.error(str2, "Failed to open the Authenticator application.", e10);
        }
    }

    private void processInstallRequest(WebView webView, String str) {
        String str2 = TAG + ":processInstallRequest";
        RawAuthorizationResult fromRedirectUri = RawAuthorizationResult.fromRedirectUri(str);
        if (fromRedirectUri.getResultCode() != RawAuthorizationResult.ResultCode.BROKER_INSTALLATION_TRIGGERED) {
            getCompletionCallback().onChallengeResponseReceived(fromRedirectUri);
            webView.stopLoading();
            return;
        }
        String str3 = StringExtensions.getUrlParameters(str).get(AuthenticationConstants.AAD.APP_LINK_KEY);
        Logger.info(str2, "Launching the link to app:" + str3);
        getCompletionCallback().onChallengeResponseReceived(fromRedirectUri);
        new Handler().postDelayed(new AnonymousClass1(str3, webView), 1000L);
        webView.stopLoading();
    }

    private void processInvalidRedirectUri(WebView webView, String str) {
        String str2 = TAG + ":processInvalidRedirectUri";
        Logger.error(str2, "The RedirectUri is not as expected.", null);
        Logger.errorPII(str2, String.format("Received %s and expected %s", str, this.mRedirectUrl), null);
        returnError(ErrorStrings.DEVELOPER_REDIRECTURI_INVALID, String.format("The RedirectUri is not as expected. Received %s and expected %s", str, this.mRedirectUrl));
        webView.stopLoading();
    }

    private void processInvalidUrl(String str) {
        Logger.infoPII(TAG + ":processInvalidUrl", "We are declining to override loading and redirect to invalid URL: '" + removeQueryParametersOrRedact(str) + "' the user's url pattern is '" + this.mRedirectUrl + "'");
    }

    private boolean processPlayStoreURL(WebView webView, String str) {
        String str2 = TAG + ":processPlayStoreURL";
        webView.stopLoading();
        if (!str.startsWith("market://details?id=com.microsoft.windowsintune.companyportal") && !str.startsWith("market://details?id=com.azure.authenticator")) {
            Logger.info(str2, "The URI is either trying to open an unknown application or contains unknown query parameters");
            return false;
        }
        String str3 = AuthenticationConstants.Broker.COMPANY_PORTAL_APP_PACKAGE_NAME;
        if (!str.contains(AuthenticationConstants.Broker.COMPANY_PORTAL_APP_PACKAGE_NAME)) {
            str3 = AuthenticationConstants.Broker.AZURE_AUTHENTICATOR_APP_PACKAGE_NAME;
        }
        Logger.info(str2, "Request to open PlayStore to install package : '" + str3 + "'");
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(AuthenticationConstants.Broker.PLAY_STORE_INSTALL_PREFIX + str3));
            intent.addFlags(268468224);
            getActivity().startActivity(intent);
            return true;
        } catch (ActivityNotFoundException e10) {
            Logger.error(str2, "PlayStore is not present on the device", e10);
            return true;
        }
    }

    private void processSSLProtectionCheck(WebView webView, String str) {
        Logger.error(TAG + ":processSSLProtectionCheck", "The webView was redirected to an unsafe URL: " + removeQueryParametersOrRedact(str), null);
        returnError(ErrorStrings.WEBVIEW_REDIRECTURL_NOT_SSL_PROTECTED, "The webView was redirected to an unsafe URL.");
        webView.stopLoading();
    }

    private void processWebCpRequest(WebView webView, String str) {
        webView.stopLoading();
        if (str.equalsIgnoreCase(AuthenticationConstants.Broker.WEBCP_LAUNCH_COMPANY_PORTAL_URL)) {
            launchCompanyPortal();
            return;
        }
        returnError(ErrorStrings.WEBCP_URI_INVALID, "Unexpected URL from WebCP: " + str);
    }

    private void processWebsiteRequest(WebView webView, String str) {
        String str2 = TAG + ":processWebsiteRequest";
        webView.stopLoading();
        if (str.contains(AuthenticationConstants.Broker.BROWSER_DEVICE_CA_URL_QUERY_STRING_PARAMETER)) {
            Logger.info(str2, "This is a device CA request.");
            PackageHelper packageHelper = new PackageHelper(getActivity().getPackageManager());
            Context applicationContext = getActivity().getApplicationContext();
            if (packageHelper.isPackageInstalledAndEnabled(applicationContext, AuthenticationConstants.Broker.IPPHONE_APP_PACKAGE_NAME) && AuthenticationConstants.Broker.IPPHONE_APP_SIGNATURE.equals(packageHelper.getCurrentSignatureForPackage(AuthenticationConstants.Broker.IPPHONE_APP_PACKAGE_NAME)) && packageHelper.isPackageInstalledAndEnabled(applicationContext, AuthenticationConstants.Broker.COMPANY_PORTAL_APP_PACKAGE_NAME)) {
                try {
                    launchCompanyPortal();
                    return;
                } catch (Exception unused) {
                    Logger.warn(str2, "Failed to launch Company Portal, falling back to browser.");
                }
            }
            openLinkInBrowser(str);
            returnResult(RawAuthorizationResult.ResultCode.MDM_FLOW);
            return;
        }
        openLinkInBrowser(str);
        returnResult(RawAuthorizationResult.ResultCode.CANCELLED);
    }

    private String removeQueryParametersOrRedact(String str) {
        String str2 = TAG + ":removeQueryParametersOrRedact";
        try {
            return StringExtensions.removeQueryParameterFromUrl(str);
        } catch (URISyntaxException e10) {
            Logger.errorPII(str2, "Redirect URI has invalid syntax, unable to parse", e10);
            return "redacted";
        }
    }

    private void returnError(String str, String str2) {
        getCompletionCallback().onChallengeResponseReceived(RawAuthorizationResult.fromException(new ClientException(str, str2)));
    }

    private void returnResult(RawAuthorizationResult.ResultCode resultCode) {
        getCompletionCallback().onChallengeResponseReceived(RawAuthorizationResult.fromResultCode(resultCode));
    }

    public void finalizeBeforeSendingResult(RawAuthorizationResult rawAuthorizationResult, ISendResultCallback iSendResultCallback) {
        AbstractCertBasedAuthChallengeHandler abstractCertBasedAuthChallengeHandler = this.mCertBasedAuthChallengeHandler;
        if (abstractCertBasedAuthChallengeHandler == null) {
            iSendResultCallback.onResultReady();
            return;
        }
        abstractCertBasedAuthChallengeHandler.emitTelemetryForCertBasedAuthResults(rawAuthorizationResult);
        AbstractCertBasedAuthChallengeHandler abstractCertBasedAuthChallengeHandler2 = this.mCertBasedAuthChallengeHandler;
        if (!(abstractCertBasedAuthChallengeHandler2 instanceof AbstractSmartcardCertBasedAuthChallengeHandler)) {
            iSendResultCallback.onResultReady();
        } else {
            ((AbstractSmartcardCertBasedAuthChallengeHandler) abstractCertBasedAuthChallengeHandler2).promptSmartcardRemovalForResult(iSendResultCallback);
        }
    }

    public void onDestroy() {
        AbstractCertBasedAuthChallengeHandler abstractCertBasedAuthChallengeHandler = this.mCertBasedAuthChallengeHandler;
        if (abstractCertBasedAuthChallengeHandler != null) {
            abstractCertBasedAuthChallengeHandler.cleanUp();
        }
        this.mCertBasedAuthFactory.onDestroy();
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedClientCertRequest(WebView webView, ClientCertRequest clientCertRequest) {
        AbstractCertBasedAuthChallengeHandler abstractCertBasedAuthChallengeHandler = this.mCertBasedAuthChallengeHandler;
        if (abstractCertBasedAuthChallengeHandler != null) {
            abstractCertBasedAuthChallengeHandler.cleanUp();
        }
        this.mCertBasedAuthFactory.createCertBasedAuthChallengeHandler(new AnonymousClass2(clientCertRequest));
    }

    protected void processRedirectUrl(WebView webView, String str) {
        Logger.info(TAG + ":processRedirectUrl", "It is pointing to redirect. Final url can be processed to get the code or error.");
        getCompletionCallback().onChallengeResponseReceived(RawAuthorizationResult.fromRedirectUri(str));
        webView.stopLoading();
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (!StringUtil.isNullOrEmpty(str)) {
            return handleUrl(webView, str);
        }
        throw new IllegalArgumentException("Redirect to empty url in web view.");
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        return handleUrl(webView, webResourceRequest.getUrl().toString());
    }
}
