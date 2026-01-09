package com.vungle.ads.internal.ui;

import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebViewRenderProcess;
import android.webkit.WebViewRenderProcessClient;
import com.ironsource.b9;
import com.ironsource.ge;
import com.vungle.ads.EvaluateJsError;
import com.vungle.ads.internal.ui.view.d;
import com.vungle.ads.internal.util.o;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.r;
import kotlinx.serialization.json.u;
import kotlinx.serialization.json.v;
/* compiled from: VungleWebClient.kt */
/* loaded from: classes5.dex */
public final class j extends WebViewClient implements com.vungle.ads.internal.ui.view.d {
    public static final a Companion = new a(null);
    private static final String TAG = "VungleWebClient";
    private final com.vungle.ads.internal.model.a advertisement;
    private boolean collectConsent;
    private d.b errorHandler;
    private String gdprAccept;
    private String gdprBody;
    private String gdprDeny;
    private String gdprTitle;
    private Boolean isViewable;
    private WebView loadedWebView;
    private d.a mraidDelegate;
    private final ExecutorService offloadExecutor;
    private final com.vungle.ads.internal.model.i placement;
    private final com.vungle.ads.internal.platform.d platform;
    private boolean ready;
    private final com.vungle.ads.internal.signals.b signalManager;
    private com.vungle.ads.internal.omsdk.e webViewObserver;

    /* compiled from: VungleWebClient.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    /* compiled from: VungleWebClient.kt */
    /* loaded from: classes5.dex */
    public static final class b extends WebViewRenderProcessClient {
        private d.b errorHandler;

        public b(d.b bVar) {
            this.errorHandler = bVar;
        }

        @Override // android.webkit.WebViewRenderProcessClient
        public void onRenderProcessResponsive(WebView webView, WebViewRenderProcess webViewRenderProcess) {
            r.g(webView, "webView");
        }

        @Override // android.webkit.WebViewRenderProcessClient
        public void onRenderProcessUnresponsive(WebView webView, WebViewRenderProcess webViewRenderProcess) {
            boolean z10;
            r.g(webView, "webView");
            o.a aVar = o.Companion;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("onRenderProcessUnresponsive(Title = ");
            sb2.append(webView.getTitle());
            sb2.append(", URL = ");
            sb2.append(webView.getOriginalUrl());
            sb2.append(", (webViewRenderProcess != null) = ");
            if (webViewRenderProcess != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            sb2.append(z10);
            aVar.w(j.TAG, sb2.toString());
            d.b bVar = this.errorHandler;
            if (bVar != null) {
                bVar.onRenderProcessUnresponsive(webView, webViewRenderProcess);
            }
        }
    }

    public /* synthetic */ j(com.vungle.ads.internal.model.a aVar, com.vungle.ads.internal.model.i iVar, ExecutorService executorService, com.vungle.ads.internal.signals.b bVar, com.vungle.ads.internal.platform.d dVar, int i10, kotlin.jvm.internal.j jVar) {
        this(aVar, iVar, executorService, (i10 & 8) != 0 ? null : bVar, (i10 & 16) != 0 ? null : dVar);
    }

    private final void handleWebViewError(String str, String str2, boolean z10) {
        String str3 = str2 + ' ' + str;
        d.b bVar = this.errorHandler;
        if (bVar != null) {
            bVar.onReceivedError(str3, z10);
        }
    }

    private final boolean isCriticalAsset(String str) {
        boolean z10;
        if (str.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return false;
        }
        return this.advertisement.isCriticalAsset(str);
    }

    private final void runJavascriptOnWebView(WebView webView, String str) {
        try {
            o.a aVar = o.Companion;
            aVar.w(TAG, "mraid Injecting JS " + str);
            if (webView != null) {
                webView.evaluateJavascript(str, null);
            }
        } catch (Throwable th2) {
            new EvaluateJsError("Evaluate js failed " + th2.getLocalizedMessage()).setLogEntry$vungle_ads_release(this.advertisement.getLogEntry$vungle_ads_release()).logErrorNoReturnValue$vungle_ads_release();
        }
    }

    /* renamed from: shouldOverrideUrlLoading$lambda-6$lambda-1 */
    public static final void m94shouldOverrideUrlLoading$lambda6$lambda1(j this$0, Handler handler, WebView webView) {
        r.g(this$0, "this$0");
        r.g(handler, "$handler");
        u createMRAIDArgs = this$0.advertisement.createMRAIDArgs();
        handler.post(new g(this$0, webView, "window.vungle.mraidBridge.notifyReadyEvent(" + createMRAIDArgs + ')'));
    }

    /* renamed from: shouldOverrideUrlLoading$lambda-6$lambda-1$lambda-0 */
    public static final void m95shouldOverrideUrlLoading$lambda6$lambda1$lambda0(j this$0, WebView webView, String injectJs) {
        r.g(this$0, "this$0");
        r.g(injectJs, "$injectJs");
        this$0.runJavascriptOnWebView(webView, injectJs);
    }

    /* renamed from: shouldOverrideUrlLoading$lambda-6$lambda-5$lambda-4 */
    public static final void m96shouldOverrideUrlLoading$lambda6$lambda5$lambda4(d.a it2, String command, u args, Handler handler, j this$0, WebView webView) {
        r.g(it2, "$it");
        r.g(command, "$command");
        r.g(args, "$args");
        r.g(handler, "$handler");
        r.g(this$0, "this$0");
        if (it2.processCommand(command, args)) {
            handler.post(new f(this$0, webView));
        }
    }

    /* renamed from: shouldOverrideUrlLoading$lambda-6$lambda-5$lambda-4$lambda-3 */
    public static final void m97shouldOverrideUrlLoading$lambda6$lambda5$lambda4$lambda3(j this$0, WebView webView) {
        r.g(this$0, "this$0");
        this$0.runJavascriptOnWebView(webView, "window.vungle.mraidBridge.notifyCommandComplete()");
    }

    public final boolean getCollectConsent$vungle_ads_release() {
        return this.collectConsent;
    }

    public final d.b getErrorHandler$vungle_ads_release() {
        return this.errorHandler;
    }

    public final String getGdprAccept$vungle_ads_release() {
        return this.gdprAccept;
    }

    public final String getGdprBody$vungle_ads_release() {
        return this.gdprBody;
    }

    public final String getGdprDeny$vungle_ads_release() {
        return this.gdprDeny;
    }

    public final String getGdprTitle$vungle_ads_release() {
        return this.gdprTitle;
    }

    public final WebView getLoadedWebView$vungle_ads_release() {
        return this.loadedWebView;
    }

    public final d.a getMraidDelegate$vungle_ads_release() {
        return this.mraidDelegate;
    }

    public final boolean getReady$vungle_ads_release() {
        return this.ready;
    }

    public final com.vungle.ads.internal.omsdk.e getWebViewObserver$vungle_ads_release() {
        return this.webViewObserver;
    }

    public final Boolean isViewable$vungle_ads_release() {
        return this.isViewable;
    }

    public final void notifyDiskAvailableSize(long j10) {
        WebView webView = this.loadedWebView;
        if (webView != null) {
            runJavascriptOnWebView(webView, "window.vungle.mraidBridgeExt.notifyAvailableDiskSpace(" + j10 + ')');
        }
    }

    @Override // com.vungle.ads.internal.ui.view.d
    public void notifyPropertiesChange(boolean z10) {
        String str;
        WebView webView = this.loadedWebView;
        if (webView != null) {
            v vVar = new v();
            v vVar2 = new v();
            kotlinx.serialization.json.i.b(vVar2, "width", Integer.valueOf(webView.getWidth()));
            kotlinx.serialization.json.i.b(vVar2, "height", Integer.valueOf(webView.getHeight()));
            u a10 = vVar2.a();
            v vVar3 = new v();
            boolean z11 = false;
            kotlinx.serialization.json.i.b(vVar3, "x", 0);
            kotlinx.serialization.json.i.b(vVar3, "y", 0);
            kotlinx.serialization.json.i.b(vVar3, "width", Integer.valueOf(webView.getWidth()));
            kotlinx.serialization.json.i.b(vVar3, "height", Integer.valueOf(webView.getHeight()));
            u a11 = vVar3.a();
            v vVar4 = new v();
            Boolean bool = Boolean.FALSE;
            kotlinx.serialization.json.i.a(vVar4, "sms", bool);
            kotlinx.serialization.json.i.a(vVar4, "tel", bool);
            kotlinx.serialization.json.i.a(vVar4, "calendar", bool);
            kotlinx.serialization.json.i.a(vVar4, "storePicture", bool);
            kotlinx.serialization.json.i.a(vVar4, "inlineVideo", bool);
            u a12 = vVar4.a();
            vVar.b("maxSize", a10);
            vVar.b("screenSize", a10);
            vVar.b("defaultPosition", a11);
            vVar.b("currentPosition", a11);
            vVar.b("supports", a12);
            kotlinx.serialization.json.i.c(vVar, "placementType", this.advertisement.templateType());
            Boolean bool2 = this.isViewable;
            if (bool2 != null) {
                kotlinx.serialization.json.i.a(vVar, b9.h.f23636o, Boolean.valueOf(bool2.booleanValue()));
            }
            kotlinx.serialization.json.i.c(vVar, ge.E, "android");
            kotlinx.serialization.json.i.c(vVar, "osVersion", String.valueOf(Build.VERSION.SDK_INT));
            kotlinx.serialization.json.i.a(vVar, "incentivized", Boolean.valueOf(this.placement.isRewardedVideo()));
            kotlinx.serialization.json.i.c(vVar, "version", "1.0");
            com.vungle.ads.internal.platform.d dVar = this.platform;
            if (dVar != null) {
                kotlinx.serialization.json.i.a(vVar, "isSilent", Boolean.valueOf(dVar.isSilentModeEnabled()));
            }
            if (this.collectConsent) {
                kotlinx.serialization.json.i.a(vVar, "consentRequired", Boolean.TRUE);
                kotlinx.serialization.json.i.c(vVar, "consentTitleText", this.gdprTitle);
                kotlinx.serialization.json.i.c(vVar, "consentBodyText", this.gdprBody);
                kotlinx.serialization.json.i.c(vVar, "consentAcceptButtonText", this.gdprAccept);
                kotlinx.serialization.json.i.c(vVar, "consentDenyButtonText", this.gdprDeny);
            } else {
                kotlinx.serialization.json.i.a(vVar, "consentRequired", bool);
            }
            if (!com.vungle.ads.internal.d.INSTANCE.signalsDisabled()) {
                com.vungle.ads.internal.signals.b bVar = this.signalManager;
                String str2 = null;
                if (bVar != null) {
                    str = bVar.getUuid();
                } else {
                    str = null;
                }
                if (!((str == null || str.length() == 0) ? true : true)) {
                    com.vungle.ads.internal.signals.b bVar2 = this.signalManager;
                    if (bVar2 != null) {
                        str2 = bVar2.getUuid();
                    }
                    kotlinx.serialization.json.i.c(vVar, "sessionId", str2);
                }
            }
            kotlinx.serialization.json.i.c(vVar, "sdkVersion", "7.5.0");
            runJavascriptOnWebView(webView, "window.vungle.mraidBridge.notifyPropertiesChange(" + vVar.a() + ',' + z10 + ')');
        }
    }

    public final void notifySilentModeChange(boolean z10) {
        WebView webView = this.loadedWebView;
        if (webView != null) {
            v vVar = new v();
            kotlinx.serialization.json.i.a(vVar, "isSilent", Boolean.valueOf(z10));
            u a10 = vVar.a();
            runJavascriptOnWebView(webView, "window.vungle.mraidBridge.notifyPropertiesChange(" + a10 + ')');
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        if (webView == null) {
            return;
        }
        this.loadedWebView = webView;
        webView.setVisibility(0);
        notifyPropertiesChange(true);
        if (Build.VERSION.SDK_INT >= 29) {
            webView.setWebViewRenderProcessClient(d.a(new b(this.errorHandler)));
        }
        com.vungle.ads.internal.omsdk.e eVar = this.webViewObserver;
        if (eVar != null) {
            eVar.onPageFinished(webView);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i10, String description, String failingUrl) {
        r.g(description, "description");
        r.g(failingUrl, "failingUrl");
        super.onReceivedError(webView, i10, description, failingUrl);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        Integer num;
        boolean z10;
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        Uri uri = null;
        if (webResourceResponse != null) {
            num = Integer.valueOf(webResourceResponse.getStatusCode());
        } else {
            num = null;
        }
        String valueOf = String.valueOf(num);
        if (webResourceRequest != null) {
            uri = webResourceRequest.getUrl();
        }
        String valueOf2 = String.valueOf(uri);
        boolean z11 = true;
        if (webResourceRequest != null && webResourceRequest.isForMainFrame()) {
            z10 = true;
        } else {
            z10 = false;
        }
        o.Companion.e(TAG, "Http Error desc " + valueOf + ' ' + z10 + " for URL " + valueOf2);
        if (!isCriticalAsset(valueOf2) || !z10) {
            z11 = false;
        }
        handleWebViewError(valueOf, valueOf2, z11);
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        String str;
        Boolean bool;
        boolean didCrash;
        boolean didCrash2;
        Boolean bool2 = null;
        String str2 = null;
        this.loadedWebView = null;
        if (Build.VERSION.SDK_INT < 26) {
            o.a aVar = o.Companion;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("onRenderProcessGone url: ");
            if (webView != null) {
                str2 = webView.getUrl();
            }
            sb2.append(str2);
            aVar.w(TAG, sb2.toString());
            d.b bVar = this.errorHandler;
            if (bVar != null) {
                return bVar.onWebRenderingProcessGone(webView, Boolean.TRUE);
            }
            return true;
        }
        o.a aVar2 = o.Companion;
        StringBuilder sb3 = new StringBuilder();
        sb3.append("onRenderProcessGone url: ");
        if (webView != null) {
            str = webView.getUrl();
        } else {
            str = null;
        }
        sb3.append(str);
        sb3.append(", did crash: ");
        if (renderProcessGoneDetail != null) {
            didCrash2 = renderProcessGoneDetail.didCrash();
            bool = Boolean.valueOf(didCrash2);
        } else {
            bool = null;
        }
        sb3.append(bool);
        aVar2.w(TAG, sb3.toString());
        d.b bVar2 = this.errorHandler;
        if (bVar2 != null) {
            if (renderProcessGoneDetail != null) {
                didCrash = renderProcessGoneDetail.didCrash();
                bool2 = Boolean.valueOf(didCrash);
            }
            return bVar2.onWebRenderingProcessGone(webView, bool2);
        }
        return super.onRenderProcessGone(webView, renderProcessGoneDetail);
    }

    @Override // com.vungle.ads.internal.ui.view.d
    public void setAdVisibility(boolean z10) {
        this.isViewable = Boolean.valueOf(z10);
        notifyPropertiesChange(false);
    }

    public final void setCollectConsent$vungle_ads_release(boolean z10) {
        this.collectConsent = z10;
    }

    @Override // com.vungle.ads.internal.ui.view.d
    public void setConsentStatus(boolean z10, String str, String str2, String str3, String str4) {
        this.collectConsent = z10;
        this.gdprTitle = str;
        this.gdprBody = str2;
        this.gdprAccept = str3;
        this.gdprDeny = str4;
    }

    @Override // com.vungle.ads.internal.ui.view.d
    public void setErrorHandler(d.b errorHandler) {
        r.g(errorHandler, "errorHandler");
        this.errorHandler = errorHandler;
    }

    public final void setErrorHandler$vungle_ads_release(d.b bVar) {
        this.errorHandler = bVar;
    }

    public final void setGdprAccept$vungle_ads_release(String str) {
        this.gdprAccept = str;
    }

    public final void setGdprBody$vungle_ads_release(String str) {
        this.gdprBody = str;
    }

    public final void setGdprDeny$vungle_ads_release(String str) {
        this.gdprDeny = str;
    }

    public final void setGdprTitle$vungle_ads_release(String str) {
        this.gdprTitle = str;
    }

    public final void setLoadedWebView$vungle_ads_release(WebView webView) {
        this.loadedWebView = webView;
    }

    @Override // com.vungle.ads.internal.ui.view.d
    public void setMraidDelegate(d.a aVar) {
        this.mraidDelegate = aVar;
    }

    public final void setMraidDelegate$vungle_ads_release(d.a aVar) {
        this.mraidDelegate = aVar;
    }

    public final void setReady$vungle_ads_release(boolean z10) {
        this.ready = z10;
    }

    public final void setViewable$vungle_ads_release(Boolean bool) {
        this.isViewable = bool;
    }

    @Override // com.vungle.ads.internal.ui.view.d
    public void setWebViewObserver(com.vungle.ads.internal.omsdk.e eVar) {
        this.webViewObserver = eVar;
    }

    public final void setWebViewObserver$vungle_ads_release(com.vungle.ads.internal.omsdk.e eVar) {
        this.webViewObserver = eVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x00c6, code lost:
        if (r4 != false) goto L37;
     */
    @Override // android.webkit.WebViewClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean shouldOverrideUrlLoading(android.webkit.WebView r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.ui.j.shouldOverrideUrlLoading(android.webkit.WebView, java.lang.String):boolean");
    }

    public j(com.vungle.ads.internal.model.a advertisement, com.vungle.ads.internal.model.i placement, ExecutorService offloadExecutor, com.vungle.ads.internal.signals.b bVar, com.vungle.ads.internal.platform.d dVar) {
        r.g(advertisement, "advertisement");
        r.g(placement, "placement");
        r.g(offloadExecutor, "offloadExecutor");
        this.advertisement = advertisement;
        this.placement = placement;
        this.offloadExecutor = offloadExecutor;
        this.signalManager = bVar;
        this.platform = dVar;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        String valueOf = String.valueOf(webResourceError != null ? webResourceError.getDescription() : null);
        String valueOf2 = String.valueOf(webResourceRequest != null ? webResourceRequest.getUrl() : null);
        boolean z10 = true;
        boolean z11 = webResourceRequest != null && webResourceRequest.isForMainFrame();
        o.Companion.e(TAG, "Error desc " + valueOf + ' ' + z11 + " for URL " + valueOf2);
        if (!isCriticalAsset(valueOf2) || !z11) {
            z10 = false;
        }
        handleWebViewError(valueOf, valueOf2, z10);
    }

    public static /* synthetic */ void getCollectConsent$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getErrorHandler$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getGdprAccept$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getGdprBody$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getGdprDeny$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getGdprTitle$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getLoadedWebView$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getMraidDelegate$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getReady$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getWebViewObserver$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void isViewable$vungle_ads_release$annotations() {
    }
}
