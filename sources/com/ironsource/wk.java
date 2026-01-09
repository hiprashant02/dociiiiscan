package com.ironsource;

import android.os.Build;
import android.webkit.WebView;
/* loaded from: classes4.dex */
public interface wk {

    /* loaded from: classes4.dex */
    public static final class a implements wk {

        /* renamed from: a  reason: collision with root package name */
        private WebView f28291a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f28292b;

        public a() {
            this(0, 1, null);
        }

        private final void b(String str) {
            WebView webView = this.f28291a;
            if (webView != null) {
                webView.evaluateJavascript(str, null);
            }
        }

        private final void c(String str) {
            WebView webView = this.f28291a;
            if (webView != null) {
                webView.loadUrl("javascript:" + str);
            }
        }

        @Override // com.ironsource.wk
        public void a(WebView webView) {
            kotlin.jvm.internal.r.g(webView, "webView");
            this.f28291a = webView;
        }

        public a(int i10) {
            this.f28292b = i10 >= 19;
        }

        @Override // com.ironsource.wk
        public void a(String script) {
            kotlin.jvm.internal.r.g(script, "script");
            try {
                if (this.f28292b) {
                    b(script);
                } else {
                    c(script);
                }
            } catch (Throwable th2) {
                o9.d().a(th2);
                this.f28292b = false;
                c(script);
            }
        }

        public /* synthetic */ a(int i10, int i11, kotlin.jvm.internal.j jVar) {
            this((i11 & 1) != 0 ? Build.VERSION.SDK_INT : i10);
        }

        @Override // com.ironsource.wk
        public boolean a() {
            return this.f28291a != null;
        }
    }

    void a(WebView webView);

    void a(String str);

    boolean a();
}
