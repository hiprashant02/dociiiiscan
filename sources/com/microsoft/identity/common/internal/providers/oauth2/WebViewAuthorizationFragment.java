package com.microsoft.identity.common.internal.providers.oauth2;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ProgressBar;
import androidx.fragment.app.j;
import com.microsoft.identity.common.R;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import com.microsoft.identity.common.adal.internal.util.StringExtensions;
import com.microsoft.identity.common.internal.ui.webview.AzureActiveDirectoryWebViewClient;
import com.microsoft.identity.common.internal.ui.webview.ISendResultCallback;
import com.microsoft.identity.common.internal.ui.webview.OnPageLoadedCallback;
import com.microsoft.identity.common.internal.ui.webview.WebViewUtil;
import com.microsoft.identity.common.java.providers.RawAuthorizationResult;
import com.microsoft.identity.common.java.ui.webview.authorization.IAuthorizationCompletionCallback;
import com.microsoft.identity.common.logging.Logger;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
/* loaded from: classes4.dex */
public class WebViewAuthorizationFragment extends AuthorizationFragment {
    private static final String PKEYAUTH_STATUS = "pkeyAuthStatus";
    private static final String TAG = "WebViewAuthorizationFragment";
    private AzureActiveDirectoryWebViewClient mAADWebViewClient;
    private Intent mAuthIntent;
    private String mAuthorizationRequestUrl;
    private boolean mPkeyAuthStatus = false;
    private String mPostPageLoadedJavascript;
    private ProgressBar mProgressBar;
    private String mRedirectUri;
    private HashMap<String, String> mRequestHeaders;
    private WebView mWebView;
    private boolean webViewZoomControlsEnabled;
    private boolean webViewZoomEnabled;

    /* renamed from: com.microsoft.identity.common.internal.providers.oauth2.WebViewAuthorizationFragment$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 implements OnPageLoadedCallback {
        final /* synthetic */ String val$methodTag;

        AnonymousClass1(String str) {
            this.val$methodTag = str;
        }

        @Override // com.microsoft.identity.common.internal.ui.webview.OnPageLoadedCallback
        public void onPageLoaded(String str) {
            String[] strArr = new String[1];
            WebViewAuthorizationFragment.this.mProgressBar.setVisibility(4);
            try {
                strArr[0] = String.format("window.expectedUrl = '%s';%n%s", URLEncoder.encode(str, "UTF-8"), WebViewAuthorizationFragment.this.mPostPageLoadedJavascript);
            } catch (UnsupportedEncodingException unused) {
                Logger.warn(this.val$methodTag, "Inject expectedUrl failed.");
            }
            if (!WebViewAuthorizationFragment.this.mAuthResultSent && !StringExtensions.isNullOrBlank(strArr[0])) {
                WebViewAuthorizationFragment.this.mWebView.evaluateJavascript(strArr[0], null);
            }
        }
    }

    /* renamed from: com.microsoft.identity.common.internal.providers.oauth2.WebViewAuthorizationFragment$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass2 implements Runnable {
        AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public void run() {
            WebViewAuthorizationFragment.this.launchWebView();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.internal.providers.oauth2.WebViewAuthorizationFragment$3  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass3 implements View.OnTouchListener {
        AnonymousClass3() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if ((action == 0 || action == 1) && !view.hasFocus()) {
                view.requestFocus();
                return false;
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.internal.providers.oauth2.WebViewAuthorizationFragment$4  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass4 implements Runnable {
        final /* synthetic */ String val$methodTag;

        AnonymousClass4(String str) {
            this.val$methodTag = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Logger.info(this.val$methodTag, "Launching embedded WebView for acquiring auth code.");
            String str = this.val$methodTag;
            Logger.infoPII(str, "The start url is " + WebViewAuthorizationFragment.this.mAuthorizationRequestUrl);
            WebViewAuthorizationFragment.this.mWebView.loadUrl(WebViewAuthorizationFragment.this.mAuthorizationRequestUrl, WebViewAuthorizationFragment.this.mRequestHeaders);
            WebViewAuthorizationFragment.this.mProgressBar.setVisibility(0);
        }
    }

    /* loaded from: classes4.dex */
    class AuthorizationCompletionCallback implements IAuthorizationCompletionCallback {

        /* renamed from: com.microsoft.identity.common.internal.providers.oauth2.WebViewAuthorizationFragment$AuthorizationCompletionCallback$1  reason: invalid class name */
        /* loaded from: classes4.dex */
        class AnonymousClass1 implements ISendResultCallback {
            final /* synthetic */ RawAuthorizationResult val$response;

            AnonymousClass1(RawAuthorizationResult rawAuthorizationResult) {
                this.val$response = rawAuthorizationResult;
            }

            @Override // com.microsoft.identity.common.internal.ui.webview.ISendResultCallback
            public void onResultReady() {
                WebViewAuthorizationFragment.this.sendResult(this.val$response);
                WebViewAuthorizationFragment.this.finish();
            }
        }

        AuthorizationCompletionCallback() {
        }

        @Override // com.microsoft.identity.common.java.ui.webview.authorization.IAuthorizationCompletionCallback
        public void onChallengeResponseReceived(RawAuthorizationResult rawAuthorizationResult) {
            Logger.info(WebViewAuthorizationFragment.TAG + ":onChallengeResponseReceived", null, "onChallengeResponseReceived:" + rawAuthorizationResult.getResultCode());
            if (WebViewAuthorizationFragment.this.mAADWebViewClient != null) {
                WebViewAuthorizationFragment.this.mAADWebViewClient.finalizeBeforeSendingResult(rawAuthorizationResult, new AnonymousClass1(rawAuthorizationResult));
                return;
            }
            WebViewAuthorizationFragment.this.sendResult(rawAuthorizationResult);
            WebViewAuthorizationFragment.this.finish();
        }

        @Override // com.microsoft.identity.common.java.ui.webview.authorization.IAuthorizationCompletionCallback
        public void setPKeyAuthStatus(boolean z10) {
            WebViewAuthorizationFragment.this.mPkeyAuthStatus = z10;
            Logger.info(WebViewAuthorizationFragment.TAG + ":setPKeyAuthStatus", null, "setPKeyAuthStatus:" + z10);
        }
    }

    private HashMap<String, String> getRequestHeaders(Bundle bundle) {
        try {
            return (HashMap) bundle.getSerializable(AuthenticationConstants.AuthorizationIntentKey.REQUEST_HEADERS);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void launchWebView() {
        this.mWebView.post(new AnonymousClass4(TAG + ":launchWebView"));
    }

    private void setUpWebView(View view, AzureActiveDirectoryWebViewClient azureActiveDirectoryWebViewClient) {
        WebView webView = (WebView) view.findViewById(R.id.common_auth_webview);
        this.mWebView = webView;
        String userAgentString = webView.getSettings().getUserAgentString();
        WebSettings settings = this.mWebView.getSettings();
        settings.setUserAgentString(userAgentString + AuthenticationConstants.Broker.CLIENT_TLS_NOT_SUPPORTED);
        this.mWebView.getSettings().setJavaScriptEnabled(true);
        this.mWebView.requestFocus(Sdk$SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR_VALUE);
        this.mWebView.setOnTouchListener(new AnonymousClass3());
        this.mWebView.getSettings().setLoadWithOverviewMode(true);
        this.mWebView.getSettings().setDomStorageEnabled(true);
        this.mWebView.getSettings().setUseWideViewPort(true);
        this.mWebView.getSettings().setBuiltInZoomControls(this.webViewZoomControlsEnabled);
        this.mWebView.getSettings().setSupportZoom(this.webViewZoomEnabled);
        this.mWebView.setVisibility(4);
        this.mWebView.setWebViewClient(azureActiveDirectoryWebViewClient);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.microsoft.identity.common.internal.providers.oauth2.AuthorizationFragment
    public void extractState(Bundle bundle) {
        super.extractState(bundle);
        this.mAuthIntent = (Intent) bundle.getParcelable(AuthenticationConstants.AuthorizationIntentKey.AUTH_INTENT);
        this.mPkeyAuthStatus = bundle.getBoolean(PKEYAUTH_STATUS, false);
        this.mAuthorizationRequestUrl = bundle.getString(AuthenticationConstants.AuthorizationIntentKey.REQUEST_URL);
        this.mRedirectUri = bundle.getString(AuthenticationConstants.AuthorizationIntentKey.REDIRECT_URI);
        this.mRequestHeaders = getRequestHeaders(bundle);
        this.mPostPageLoadedJavascript = bundle.getString(AuthenticationConstants.AuthorizationIntentKey.POST_PAGE_LOADED_URL);
        this.webViewZoomEnabled = bundle.getBoolean(AuthenticationConstants.AuthorizationIntentKey.WEB_VIEW_ZOOM_ENABLED, true);
        this.webViewZoomControlsEnabled = bundle.getBoolean(AuthenticationConstants.AuthorizationIntentKey.WEB_VIEW_ZOOM_CONTROLS_ENABLED, true);
    }

    @Override // com.microsoft.identity.common.internal.providers.oauth2.AuthorizationFragment
    public void handleBackButtonPressed() {
        Logger.info(TAG + ":handleBackButtonPressed", "Back button is pressed");
        if (this.mWebView.canGoBack()) {
            this.mWebView.goBack();
        } else {
            cancelAuthorization(true);
        }
    }

    @Override // com.microsoft.identity.common.internal.providers.oauth2.AuthorizationFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        j activity = getActivity();
        if (activity != null) {
            WebViewUtil.setDataDirectorySuffix(activity.getApplicationContext());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String str = TAG + ":onCreateView";
        View inflate = layoutInflater.inflate(R.layout.common_activity_authentication, viewGroup, false);
        this.mProgressBar = (ProgressBar) inflate.findViewById(R.id.common_auth_webview_progressbar);
        j activity = getActivity();
        if (activity == null) {
            return null;
        }
        AzureActiveDirectoryWebViewClient azureActiveDirectoryWebViewClient = new AzureActiveDirectoryWebViewClient(activity, new AuthorizationCompletionCallback(), new AnonymousClass1(str), this.mRedirectUri);
        this.mAADWebViewClient = azureActiveDirectoryWebViewClient;
        setUpWebView(inflate, azureActiveDirectoryWebViewClient);
        WebView.clearClientCertPreferences(new AnonymousClass2());
        return inflate;
    }

    @Override // com.microsoft.identity.common.internal.providers.oauth2.AuthorizationFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        String str = TAG + ":onDestroy";
        AzureActiveDirectoryWebViewClient azureActiveDirectoryWebViewClient = this.mAADWebViewClient;
        if (azureActiveDirectoryWebViewClient != null) {
            azureActiveDirectoryWebViewClient.onDestroy();
        } else {
            Logger.error(str, "Fragment destroyed, but smartcard usb discovery was unable to be stopped.", null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable(AuthenticationConstants.AuthorizationIntentKey.AUTH_INTENT, this.mAuthIntent);
        bundle.putBoolean(PKEYAUTH_STATUS, this.mPkeyAuthStatus);
        bundle.putString(AuthenticationConstants.AuthorizationIntentKey.REDIRECT_URI, this.mRedirectUri);
        bundle.putString(AuthenticationConstants.AuthorizationIntentKey.REQUEST_URL, this.mAuthorizationRequestUrl);
        bundle.putSerializable(AuthenticationConstants.AuthorizationIntentKey.REQUEST_HEADERS, this.mRequestHeaders);
        bundle.putSerializable(AuthenticationConstants.AuthorizationIntentKey.POST_PAGE_LOADED_URL, this.mPostPageLoadedJavascript);
        bundle.putBoolean(AuthenticationConstants.AuthorizationIntentKey.WEB_VIEW_ZOOM_CONTROLS_ENABLED, this.webViewZoomControlsEnabled);
        bundle.putBoolean(AuthenticationConstants.AuthorizationIntentKey.WEB_VIEW_ZOOM_ENABLED, this.webViewZoomEnabled);
    }
}
