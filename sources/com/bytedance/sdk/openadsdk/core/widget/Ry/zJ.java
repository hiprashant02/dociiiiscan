package com.bytedance.sdk.openadsdk.core.widget.Ry;

import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.sdk.component.utils.AC;
import java.lang.ref.WeakReference;
/* loaded from: classes.dex */
public class zJ {
    private final WeakReference<Context> Ry;
    private boolean tU = true;
    private final boolean zJ = true;
    private final boolean LbE = true;
    private final boolean QlQ = false;
    private final boolean KN = true;
    private boolean ISU = true;

    private zJ(Context context) {
        this.Ry = new WeakReference<>(context);
    }

    public static zJ Ry(Context context) {
        return new zJ(context);
    }

    public zJ tU(boolean z10) {
        this.tU = z10;
        return this;
    }

    public static void tU(WebView webView) {
        try {
            webView.removeJavascriptInterface("searchBoxJavaBridge_");
            webView.removeJavascriptInterface("accessibility");
            webView.removeJavascriptInterface("accessibilityTraversal");
        } catch (Throwable th2) {
            AC.tU(th2.toString());
        }
    }

    public zJ Ry(boolean z10) {
        this.ISU = z10;
        return this;
    }

    public void Ry(WebView webView) {
        if (webView == null || this.Ry.get() == null) {
            return;
        }
        tU(webView);
        WebSettings settings = webView.getSettings();
        Ry(settings);
        if (settings == null) {
            return;
        }
        try {
            settings.setJavaScriptEnabled(true);
        } catch (Exception e10) {
            AC.Ry("SSWebSettings", e10.getMessage());
        }
        try {
            if (this.tU) {
                settings.setSupportZoom(true);
                settings.setBuiltInZoomControls(true);
            } else {
                settings.setSupportZoom(false);
            }
        } catch (Throwable th2) {
            AC.Ry("SSWebSettings", th2.getMessage());
        }
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setBlockNetworkImage(false);
        settings.setSavePassword(false);
        try {
            if (this.ISU) {
                webView.setLayerType(2, null);
            } else {
                webView.setLayerType(0, null);
            }
        } catch (Throwable th3) {
            AC.Ry("SSWebSettings", th3.getMessage());
        }
    }

    private void Ry(WebSettings webSettings) {
        try {
            webSettings.setMediaPlaybackRequiresUserGesture(false);
        } catch (Throwable th2) {
            AC.tU(th2.toString());
        }
    }

    public static void Ry(com.bytedance.sdk.component.QM.LbE lbE) {
        if (lbE == null) {
            return;
        }
        int Ry = com.bytedance.sdk.openadsdk.ri.Ry.Ry("clear_web_cache_new", 0);
        if (Ry == 0) {
            lbE.Ry(true);
        } else if (Ry == 1) {
            lbE.Ry(false);
        }
    }
}
