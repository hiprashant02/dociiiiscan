package com.inmobi.media;

import android.webkit.WebSettings;
import android.webkit.WebView;
import java.lang.ref.WeakReference;
/* renamed from: com.inmobi.media.g9  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC0898g9 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference f22497a;

    public RunnableC0898g9(WebView webView) {
        kotlin.jvm.internal.r.g(webView, "webView");
        this.f22497a = new WeakReference(webView);
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebSettings webSettings;
        WebView webView = (WebView) this.f22497a.get();
        if (webView != null) {
            webSettings = webView.getSettings();
        } else {
            webSettings = null;
        }
        if (webSettings != null) {
            webSettings.setBlockNetworkLoads(true);
        }
    }
}
