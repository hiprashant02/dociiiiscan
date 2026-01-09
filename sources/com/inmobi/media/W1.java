package com.inmobi.media;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.inmobi.media.W1;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes4.dex */
public abstract class W1 extends WebViewClient {

    /* renamed from: a  reason: collision with root package name */
    public final InterfaceC0879f5 f22043a;

    /* renamed from: c  reason: collision with root package name */
    public boolean f22045c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f22046d;

    /* renamed from: b  reason: collision with root package name */
    public int f22044b = -1;

    /* renamed from: e  reason: collision with root package name */
    public final AtomicBoolean f22047e = new AtomicBoolean(false);

    public W1(InterfaceC0879f5 interfaceC0879f5) {
        this.f22043a = interfaceC0879f5;
    }

    public final void a(WebView view) {
        kotlin.jvm.internal.r.g(view, "view");
        this.f22047e.set(true);
        view.postDelayed(new Runnable() { // from class: af.u3
            @Override // java.lang.Runnable
            public final void run() {
                W1.a(W1.this);
            }
        }, 1000L);
    }

    public final void b(WebView webView) {
        short s10;
        Y y10;
        String b10;
        String str;
        Y y11;
        String m10;
        R0 r02;
        int i10 = this.f22044b;
        if (-1 != i10) {
            if (i10 > 0) {
                this.f22044b = i10 - 1;
            } else if (!this.f22045c) {
                new Handler(Looper.getMainLooper()).post(new RunnableC0898g9(webView));
                this.f22045c = true;
                if (webView instanceof Ya) {
                    Ya ya2 = (Ya) webView;
                    InterfaceC0879f5 interfaceC0879f5 = ya2.f22137i;
                    if (interfaceC0879f5 != null) {
                        String str2 = Ya.P0;
                        ((C0894g5) interfaceC0879f5).a(str2, Wa.a(ya2, str2, "TAG", "sendTelemetryEventForNetworkLoad "));
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    String creativeId = ya2.getCreativeId();
                    if (creativeId != null) {
                        linkedHashMap.put(ImpressionData.IMPRESSION_DATA_KEY_CREATIVE_ID, creativeId);
                    }
                    String impressionId = ya2.getImpressionId();
                    if (impressionId != null) {
                        linkedHashMap.put("impressionId", impressionId);
                    }
                    if (ya2.f22146m0) {
                        s10 = 2212;
                    } else {
                        s10 = 2211;
                    }
                    linkedHashMap.put("errorCode", Short.valueOf(s10));
                    C0825bb c0825bb = ya2.f22135h;
                    if (c0825bb != null && (r02 = c0825bb.f22283i) != null) {
                        linkedHashMap.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - r02.f21920a.f21945c));
                    }
                    C0825bb c0825bb2 = ya2.f22135h;
                    if (c0825bb2 != null && (y11 = c0825bb2.f22275a) != null && (m10 = y11.m()) != null) {
                        linkedHashMap.put("plType", m10);
                    }
                    C0825bb c0825bb3 = ya2.f22135h;
                    if (c0825bb3 != null) {
                        linkedHashMap.put("creativeType", c0825bb3.f22279e);
                    }
                    C0825bb c0825bb4 = ya2.f22135h;
                    if (c0825bb4 != null && (str = c0825bb4.f22276b) != null) {
                        linkedHashMap.put("markupType", str);
                    }
                    C0825bb c0825bb5 = ya2.f22135h;
                    if (c0825bb5 != null && (y10 = c0825bb5.f22275a) != null && (b10 = y10.b()) != null) {
                        linkedHashMap.put("adType", b10);
                    }
                    C0825bb c0825bb6 = ya2.f22135h;
                    if (c0825bb6 != null) {
                        linkedHashMap.put("metadataBlob", c0825bb6.f22277c);
                    }
                    C0825bb c0825bb7 = ya2.f22135h;
                    if (c0825bb7 != null) {
                        linkedHashMap.put("isRewarded", Boolean.valueOf(c0825bb7.f22281g));
                    }
                    InterfaceC0879f5 interfaceC0879f52 = ya2.f22137i;
                    if (interfaceC0879f52 != null) {
                        String str3 = Ya.P0;
                        ((C0894g5) interfaceC0879f52).a(str3, Wa.a(ya2, str3, "TAG", "processTelemetryEvent "));
                    }
                    ya2.getListener().a("NetworkLoadLimitExceeded", linkedHashMap);
                }
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        if (this.f22046d) {
            this.f22046d = false;
            if (webView != null) {
                webView.clearHistory();
            }
        }
        super.onPageFinished(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
        kotlin.jvm.internal.r.g(view, "view");
        kotlin.jvm.internal.r.g(detail, "detail");
        if (Build.VERSION.SDK_INT < 26) {
            return false;
        }
        I6.a((byte) 1, "BaseWebViewClient", "WebView crash detected, destroying ad");
        view.destroy();
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView view, String url) {
        kotlin.jvm.internal.r.g(view, "view");
        kotlin.jvm.internal.r.g(url, "url");
        WebResourceResponse a10 = Dd.a(url, this.f22043a);
        return a10 == null ? super.shouldInterceptRequest(view, url) : a10;
    }

    public static final void a(W1 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.f22047e.set(false);
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
        boolean x10;
        WebResourceResponse a10;
        kotlin.jvm.internal.r.g(view, "view");
        kotlin.jvm.internal.r.g(request, "request");
        b(view);
        InterfaceC0879f5 interfaceC0879f5 = this.f22043a;
        kotlin.jvm.internal.r.g(request, "request");
        kotlin.jvm.internal.r.g(request, "<this>");
        x10 = kotlin.text.u.x("GET", request.getMethod(), true);
        if (x10) {
            String uri = request.getUrl().toString();
            kotlin.jvm.internal.r.f(uri, "toString(...)");
            a10 = Dd.a(uri, interfaceC0879f5);
        } else {
            a10 = null;
        }
        return a10 == null ? super.shouldInterceptRequest(view, request) : a10;
    }
}
