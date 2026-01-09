package com.bytedance.sdk.component.utils;

import android.webkit.WebView;
/* loaded from: classes.dex */
public class jOT {
    private static final Ry Ry = new tU();

    /* loaded from: classes.dex */
    private static class Ry {
        private Ry() {
        }

        public void Ry(WebView webView, String str) {
            if (webView == null) {
                return;
            }
            try {
                webView.loadUrl(str);
            } catch (Throwable unused) {
            }
        }
    }

    /* loaded from: classes.dex */
    private static class tU extends Ry {
        private tU() {
            super();
        }

        @Override // com.bytedance.sdk.component.utils.jOT.Ry
        public void Ry(WebView webView, String str) {
            if (webView == null) {
                return;
            }
            boolean z10 = false;
            if (str != null && str.startsWith("javascript:")) {
                try {
                    webView.evaluateJavascript(str, null);
                    z10 = true;
                } catch (Throwable th2) {
                    boolean z11 = th2 instanceof IllegalStateException;
                }
            }
            if (!z10) {
                try {
                    webView.loadUrl(str);
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static void Ry(WebView webView, String str) {
        Ry.Ry(webView, str);
    }
}
