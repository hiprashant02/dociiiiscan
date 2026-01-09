package com.inmobi.media;

import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.SystemClock;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
/* loaded from: classes4.dex */
public final class Za extends W1 {

    /* renamed from: f  reason: collision with root package name */
    public final C0885fb f22210f;

    /* renamed from: g  reason: collision with root package name */
    public final Oa f22211g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f22212h;

    /* renamed from: i  reason: collision with root package name */
    public final String f22213i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Za(C0885fb c0885fb, InterfaceC0879f5 interfaceC0879f5, Oa onRenderViewProcessGone) {
        super(interfaceC0879f5);
        kotlin.jvm.internal.r.g(onRenderViewProcessGone, "onRenderViewProcessGone");
        this.f22210f = c0885fb;
        this.f22211g = onRenderViewProcessGone;
        this.f22213i = "redirect";
    }

    public final boolean a(WebView webView, String str) {
        boolean z10;
        InterfaceC0879f5 interfaceC0879f5 = this.f22043a;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("RenderViewClient", AbstractC0889g0.a("onShouldOverrideUrlLoading  - url - ", str));
        }
        if (webView instanceof Ya) {
            Ya ya2 = (Ya) webView;
            z10 = true;
            if (ya2.f22157s) {
                webView.loadUrl(str);
                return true;
            } else if (!ya2.k()) {
                ya2.a(this.f22213i);
                return true;
            } else {
                InterfaceC0879f5 interfaceC0879f52 = this.f22043a;
                if (interfaceC0879f52 != null) {
                    ((C0894g5) interfaceC0879f52).a("RenderViewClient", "Placement type:  " + ((int) ya2.getPlacementType()) + "  url:" + str);
                }
                InterfaceC0879f5 interfaceC0879f53 = this.f22043a;
                if (interfaceC0879f53 != null) {
                    ((C0894g5) interfaceC0879f53).a("RenderViewClient", AbstractC0889g0.a("Override URL loading :", str));
                }
                ya2.i();
                C0985m6 a10 = C1015o6.a(ya2.getLandingPageHandler(), this.f22213i, null, str, null, false, 24);
                InterfaceC0879f5 interfaceC0879f54 = this.f22043a;
                if (interfaceC0879f54 != null) {
                    ((C0894g5) interfaceC0879f54).a("RenderViewClient", "Current Index :" + ya2.copyBackForwardList().getCurrentIndex() + " Original Url :" + ya2.getOriginalUrl() + " URL: " + str);
                }
                InterfaceC0879f5 interfaceC0879f55 = this.f22043a;
                if (interfaceC0879f55 != null) {
                    ((C0894g5) interfaceC0879f55).c("RenderViewClient", "landingPage process result - " + a10.f22710a);
                }
            }
        } else {
            z10 = false;
        }
        InterfaceC0879f5 interfaceC0879f56 = this.f22043a;
        if (interfaceC0879f56 != null) {
            ((C0894g5) interfaceC0879f56).a("RenderViewClient", "Override URL loading :" + str + " returned " + z10);
        }
        return z10;
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        boolean K;
        InterfaceC0879f5 interfaceC0879f5 = this.f22043a;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("RenderViewClient", AbstractC0889g0.a("Resource loading:", str));
        }
        if (webView instanceof Ya) {
            Ya ya2 = (Ya) webView;
            String url = ya2.getUrl();
            if (str != null && url != null) {
                K = kotlin.text.u.K(url, "file:", false, 2, null);
                if (!K) {
                    a(ya2);
                }
            }
        }
    }

    @Override // com.inmobi.media.W1, android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        C0885fb c0885fb = this.f22210f;
        if (c0885fb != null) {
            Map a10 = c0885fb.a();
            long j10 = c0885fb.f22464b;
            ScheduledExecutorService scheduledExecutorService = Xc.f22080a;
            a10.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j10));
            C0931ic c0931ic = C0931ic.f22580a;
            C0931ic.b("WebViewLoadFinished", a10, EnumC0991mc.f22736a);
        }
        InterfaceC0879f5 interfaceC0879f5 = this.f22043a;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("RenderViewClient", AbstractC0889g0.a("Page load finished:", str));
        }
        if (webView instanceof Ya) {
            Ya ya2 = (Ya) webView;
            a(ya2);
            if (kotlin.jvm.internal.r.b("Loading", ya2.f22149o)) {
                ya2.b("window.imaiview.broadcastEvent('ready');");
                ya2.b("window.mraidview.broadcastEvent('ready');");
                ya2.y();
            }
        }
        InterfaceC0879f5 interfaceC0879f52 = this.f22043a;
        if (interfaceC0879f52 != null) {
            ((C0894g5) interfaceC0879f52).a("RenderViewClient", "==== CHECKPOINT REACHED - PAGE FINISHED ====");
        }
        InterfaceC0879f5 interfaceC0879f53 = this.f22043a;
        if (interfaceC0879f53 != null) {
            ((C0894g5) interfaceC0879f53).b();
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        C0885fb c0885fb = this.f22210f;
        if (c0885fb != null) {
            Map a10 = c0885fb.a();
            long j10 = c0885fb.f22464b;
            ScheduledExecutorService scheduledExecutorService = Xc.f22080a;
            a10.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j10));
            C0931ic c0931ic = C0931ic.f22580a;
            C0931ic.b("PageStarted", a10, EnumC0991mc.f22736a);
        }
        InterfaceC0879f5 interfaceC0879f5 = this.f22043a;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("RenderViewClient", AbstractC0889g0.a("Page load started:", str));
        }
        if (webView instanceof Ya) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22043a;
            if (interfaceC0879f52 != null) {
                ((C0894g5) interfaceC0879f52).a("RenderViewClient", "Page load started renderview: " + ((Ya) webView).getMarkupType());
            }
            Ya ya2 = (Ya) webView;
            a(ya2);
            ya2.setAndUpdateViewState("Loading");
        }
        InterfaceC0879f5 interfaceC0879f53 = this.f22043a;
        if (interfaceC0879f53 != null) {
            ((C0894g5) interfaceC0879f53).a("RenderViewClient", "==== CHECKPOINT REACHED - PAGE STARTED ====");
        }
        InterfaceC0879f5 interfaceC0879f54 = this.f22043a;
        if (interfaceC0879f54 != null) {
            ((C0894g5) interfaceC0879f54).b();
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView view, int i10, String description, String failingUrl) {
        kotlin.jvm.internal.r.g(view, "view");
        kotlin.jvm.internal.r.g(description, "description");
        kotlin.jvm.internal.r.g(failingUrl, "failingUrl");
        InterfaceC0879f5 interfaceC0879f5 = this.f22043a;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).b("RenderViewClient", "OnReceivedError - errorCode - " + i10 + ", description - " + description + ", url - " + failingUrl);
        }
        super.onReceivedError(view, i10, description, failingUrl);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        String str;
        Integer num;
        Uri uri;
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        InterfaceC0879f5 interfaceC0879f5 = this.f22043a;
        if (interfaceC0879f5 != null) {
            StringBuilder sb2 = new StringBuilder("ReceivedHttpError - error - ");
            Boolean bool = null;
            if (webResourceResponse != null) {
                str = webResourceResponse.getReasonPhrase();
            } else {
                str = null;
            }
            sb2.append(str);
            sb2.append(", statusCode - ");
            if (webResourceResponse != null) {
                num = Integer.valueOf(webResourceResponse.getStatusCode());
            } else {
                num = null;
            }
            sb2.append(num);
            sb2.append(" url - ");
            if (webResourceRequest != null) {
                uri = webResourceRequest.getUrl();
            } else {
                uri = null;
            }
            sb2.append(uri);
            sb2.append(" isMainFrame - ");
            if (webResourceRequest != null) {
                bool = Boolean.valueOf(webResourceRequest.isForMainFrame());
            }
            sb2.append(bool);
            ((C0894g5) interfaceC0879f5).b("RenderViewClient", sb2.toString());
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        Integer num;
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        InterfaceC0879f5 interfaceC0879f5 = this.f22043a;
        if (interfaceC0879f5 != null) {
            StringBuilder sb2 = new StringBuilder("onReceivedSSLError - error - ");
            String str = null;
            if (sslError != null) {
                num = Integer.valueOf(sslError.getPrimaryError());
            } else {
                num = null;
            }
            sb2.append(num);
            sb2.append(" - url - ");
            if (sslError != null) {
                str = sslError.getUrl();
            }
            sb2.append(str);
            ((C0894g5) interfaceC0879f5).b("RenderViewClient", sb2.toString());
        }
    }

    @Override // com.inmobi.media.W1, android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
        boolean didCrash;
        boolean didCrash2;
        int rendererPriorityAtExit;
        kotlin.jvm.internal.r.g(view, "view");
        kotlin.jvm.internal.r.g(detail, "detail");
        if (Build.VERSION.SDK_INT >= 26) {
            InterfaceC0879f5 interfaceC0879f5 = this.f22043a;
            if (interfaceC0879f5 != null) {
                StringBuilder sb2 = new StringBuilder("onRenderProcessGone detail did crash- ");
                didCrash2 = detail.didCrash();
                sb2.append(didCrash2);
                sb2.append(" priority - ");
                rendererPriorityAtExit = detail.rendererPriorityAtExit();
                sb2.append(rendererPriorityAtExit);
                ((C0894g5) interfaceC0879f5).c("RenderViewClient", sb2.toString());
            }
            Oa oa2 = this.f22211g;
            didCrash = detail.didCrash();
            oa2.invoke(Boolean.valueOf(didCrash));
        } else {
            InterfaceC0879f5 interfaceC0879f52 = this.f22043a;
            if (interfaceC0879f52 != null) {
                ((C0894g5) interfaceC0879f52).c("RenderViewClient", "onRenderProcessGone");
            }
        }
        return super.onRenderProcessGone(view, detail);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
        kotlin.jvm.internal.r.g(view, "view");
        kotlin.jvm.internal.r.g(request, "request");
        InterfaceC0879f5 interfaceC0879f5 = this.f22043a;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("RenderViewClient", "shouldOverrideUrlLoading Called");
        }
        if (E3.G()) {
            String uri = request.getUrl().toString();
            kotlin.jvm.internal.r.f(uri, "toString(...)");
            return a(view, uri);
        }
        return false;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
        kotlin.jvm.internal.r.g(view, "view");
        kotlin.jvm.internal.r.g(request, "request");
        kotlin.jvm.internal.r.g(error, "error");
        super.onReceivedError(view, request, error);
        InterfaceC0879f5 interfaceC0879f5 = this.f22043a;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).b("RenderViewClient", "OnReceivedError - errorCode - " + error.getErrorCode() + ", description - " + ((Object) error.getDescription()) + ", url - " + request.getUrl() + ", method - " + request.getMethod() + ", isMainFrame - " + request.isForMainFrame());
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView view, String url) {
        kotlin.jvm.internal.r.g(view, "view");
        kotlin.jvm.internal.r.g(url, "url");
        InterfaceC0879f5 interfaceC0879f5 = this.f22043a;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("RenderViewClient", AbstractC0889g0.a("shouldOverrideUrlLoading Called ", url));
        }
        return a(view, url);
    }

    public final void a(Ya ya2) {
        if (this.f22212h || ya2.f22129e) {
            return;
        }
        this.f22212h = true;
        InterfaceC0879f5 interfaceC0879f5 = this.f22043a;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("RenderViewClient", "Injecting MRAID javascript for two piece creatives.");
        }
        ya2.b(ya2.getMraidJsString());
    }
}
