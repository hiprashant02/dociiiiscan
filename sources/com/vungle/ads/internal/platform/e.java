package com.vungle.ads.internal.platform;

import android.content.Context;
import android.util.AndroidRuntimeException;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.vungle.ads.internal.model.a;
import com.vungle.ads.internal.util.o;
import kotlin.jvm.internal.r;
/* compiled from: WebViewUtil.kt */
/* loaded from: classes5.dex */
public final class e {
    public static final e INSTANCE = new e();
    private static final String TAG = "WebViewUtil";

    private e() {
    }

    public final void applyWebSettings(WebView webView, a.k kVar) {
        boolean z10;
        boolean z11;
        Boolean allowUniversalAccessFromFileUrls;
        Boolean allowFileAccessFromFileUrls;
        r.g(webView, "webView");
        WebSettings settings = webView.getSettings();
        r.f(settings, "webView.settings");
        settings.setBuiltInZoomControls(false);
        settings.setJavaScriptEnabled(true);
        settings.setLoadWithOverviewMode(true);
        settings.setSaveFormData(true);
        settings.setUseWideViewPort(false);
        settings.setAllowFileAccess(true);
        if (kVar != null && (allowFileAccessFromFileUrls = kVar.getAllowFileAccessFromFileUrls()) != null) {
            z10 = allowFileAccessFromFileUrls.booleanValue();
        } else {
            z10 = false;
        }
        settings.setAllowFileAccessFromFileURLs(z10);
        if (kVar != null && (allowUniversalAccessFromFileUrls = kVar.getAllowUniversalAccessFromFileUrls()) != null) {
            z11 = allowUniversalAccessFromFileUrls.booleanValue();
        } else {
            z11 = false;
        }
        settings.setAllowUniversalAccessFromFileURLs(z11);
        webView.setVisibility(4);
        settings.setMediaPlaybackRequiresUserGesture(false);
    }

    public final void getUserAgent(Context context, androidx.core.util.a<String> consumer) {
        r.g(context, "context");
        r.g(consumer, "consumer");
        try {
            consumer.accept(WebSettings.getDefaultUserAgent(context));
        } catch (Exception e10) {
            if (e10 instanceof AndroidRuntimeException) {
                o.Companion.e(TAG, "WebView could be missing here");
            }
            consumer.accept(null);
        }
    }
}
