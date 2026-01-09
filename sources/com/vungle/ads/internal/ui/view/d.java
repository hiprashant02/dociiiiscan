package com.vungle.ads.internal.ui.view;

import android.webkit.WebView;
import android.webkit.WebViewRenderProcess;
import com.vungle.ads.internal.omsdk.e;
import kotlinx.serialization.json.u;
/* compiled from: WebViewAPI.kt */
/* loaded from: classes5.dex */
public interface d {

    /* compiled from: WebViewAPI.kt */
    /* loaded from: classes5.dex */
    public interface a {
        boolean processCommand(String str, u uVar);
    }

    /* compiled from: WebViewAPI.kt */
    /* loaded from: classes5.dex */
    public interface b {
        void onReceivedError(String str, boolean z10);

        void onRenderProcessUnresponsive(WebView webView, WebViewRenderProcess webViewRenderProcess);

        boolean onWebRenderingProcessGone(WebView webView, Boolean bool);
    }

    void notifyPropertiesChange(boolean z10);

    void setAdVisibility(boolean z10);

    void setConsentStatus(boolean z10, String str, String str2, String str3, String str4);

    void setErrorHandler(b bVar);

    void setMraidDelegate(a aVar);

    void setWebViewObserver(e eVar);
}
