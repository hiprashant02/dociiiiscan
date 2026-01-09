package com.inmobi.media;

import android.graphics.Bitmap;
import android.os.Handler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.media.C0996n2;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
/* renamed from: com.inmobi.media.n2  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0996n2 extends WebViewClient {

    /* renamed from: a  reason: collision with root package name */
    public final AtomicBoolean f22757a = new AtomicBoolean(false);

    /* renamed from: b  reason: collision with root package name */
    public boolean f22758b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0921i2 f22759c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Handler f22760d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ C1011o2 f22761e;

    public C0996n2(C0921i2 c0921i2, C1011o2 c1011o2, Handler handler) {
        this.f22759c = c0921i2;
        this.f22760d = handler;
        this.f22761e = c1011o2;
    }

    public static final void a(C0996n2 this$0, C0921i2 click, Handler handler, C1011o2 this$1, final WebView webView) {
        AdConfig.ImaiConfig imaiConfig;
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(click, "$click");
        kotlin.jvm.internal.r.g(handler, "$handler");
        kotlin.jvm.internal.r.g(this$1, "this$1");
        try {
            imaiConfig = C1096u2.f22999g;
            Thread.sleep((imaiConfig != null ? imaiConfig.getPingInterval() : 0) * 1000);
        } catch (InterruptedException unused) {
        }
        if (this$0.f22757a.get()) {
            return;
        }
        kotlin.jvm.internal.r.f(C1096u2.f(), "access$getTAG$p(...)");
        String str = click.f22556b;
        click.f22563i.set(true);
        handler.post(new Runnable() { // from class: af.g6
            @Override // java.lang.Runnable
            public final void run() {
                C0996n2.a(webView);
            }
        });
        this$1.f22783a.a(click, EnumC0833c4.f22309e);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        this.f22757a.set(true);
        if (!this.f22758b && !this.f22759c.f22563i.get()) {
            this.f22761e.f22783a.a(this.f22759c);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(final WebView webView, String str, Bitmap bitmap) {
        this.f22758b = false;
        final C0921i2 c0921i2 = this.f22759c;
        final Handler handler = this.f22760d;
        final C1011o2 c1011o2 = this.f22761e;
        ((ScheduledThreadPoolExecutor) AbstractC0983m4.f22706b.getValue()).submit(new Runnable() { // from class: af.f6
            @Override // java.lang.Runnable
            public final void run() {
                C0996n2.a(C0996n2.this, c0921i2, handler, c1011o2, webView);
            }
        });
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView view, int i10, String description, String failingUrl) {
        kotlin.jvm.internal.r.g(view, "view");
        kotlin.jvm.internal.r.g(description, "description");
        kotlin.jvm.internal.r.g(failingUrl, "failingUrl");
        this.f22758b = true;
        this.f22761e.f22783a.a(this.f22759c, EnumC0833c4.f22309e);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView view, WebResourceRequest request, WebResourceResponse errorResponse) {
        kotlin.jvm.internal.r.g(view, "view");
        kotlin.jvm.internal.r.g(request, "request");
        kotlin.jvm.internal.r.g(errorResponse, "errorResponse");
        this.f22758b = true;
        this.f22761e.f22783a.a(this.f22759c, EnumC0833c4.f22309e);
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
        kotlin.jvm.internal.r.g(view, "view");
        kotlin.jvm.internal.r.g(detail, "detail");
        return Jd.a(view, detail, "click_mgr");
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
        kotlin.jvm.internal.r.g(view, "view");
        kotlin.jvm.internal.r.g(request, "request");
        return (this.f22759c.f22558d || kotlin.jvm.internal.r.b(request.getUrl().toString(), this.f22759c.f22556b)) ? false : true;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
        kotlin.jvm.internal.r.g(view, "view");
        kotlin.jvm.internal.r.g(request, "request");
        kotlin.jvm.internal.r.g(error, "error");
        this.f22758b = true;
        this.f22761e.f22783a.a(this.f22759c, EnumC0833c4.f22309e);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView view, String url) {
        kotlin.jvm.internal.r.g(view, "view");
        kotlin.jvm.internal.r.g(url, "url");
        C0921i2 c0921i2 = this.f22759c;
        return (c0921i2.f22558d || kotlin.jvm.internal.r.b(url, c0921i2.f22556b)) ? false : true;
    }

    public static final void a(WebView webView) {
        try {
            Gd gd2 = webView instanceof Gd ? (Gd) webView : null;
            if (gd2 == null || gd2.f21526a) {
                return;
            }
            ((Gd) webView).stopLoading();
        } catch (Throwable th2) {
            C1127w5 c1127w5 = C1127w5.f23075a;
            C0846d2 event = new C0846d2(th2);
            kotlin.jvm.internal.r.g(event, "event");
            C1127w5.f23078d.a(event);
        }
    }
}
