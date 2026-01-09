package com.inmobi.media;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.view.ViewParent;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import com.box.androidsdk.content.models.BoxEvent;
import java.util.Map;
/* loaded from: classes4.dex */
public final class U3 extends W1 {

    /* renamed from: f */
    public final String f21989f;

    /* renamed from: g */
    public final kotlin.jvm.internal.s f21990g;

    /* renamed from: h */
    public final kotlin.jvm.internal.s f21991h;

    /* renamed from: i */
    public C1086t6 f21992i;

    /* renamed from: j */
    public C1045q6 f21993j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U3(String api, jk.a onUserLandingCompleted, jk.p fireLandingPageTracker, InterfaceC0879f5 interfaceC0879f5) {
        super(interfaceC0879f5);
        kotlin.jvm.internal.r.g(api, "api");
        kotlin.jvm.internal.r.g(onUserLandingCompleted, "onUserLandingCompleted");
        kotlin.jvm.internal.r.g(fireLandingPageTracker, "fireLandingPageTracker");
        this.f21989f = api;
        this.f21990g = (kotlin.jvm.internal.s) onUserLandingCompleted;
        this.f21991h = (kotlin.jvm.internal.s) fireLandingPageTracker;
    }

    public final boolean a(WebView webView, String str) {
        Integer num;
        int i10;
        T3 t32;
        Vc userLeftApplicationListener;
        if (this.f22047e.get()) {
            return true;
        }
        InterfaceC0879f5 interfaceC0879f5 = this.f22043a;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("EmbeddedBrowserViewClient", AbstractC0889g0.a("onShouldOverrideUrlLoading: ", str));
        }
        if (webView instanceof V1) {
            C0985m6 a10 = C1015o6.a(((V1) webView).getLandingPageHandler(), this.f21989f, null, str, this.f21992i, false, 16);
            num = a10.f22711b;
            i10 = a10.f22710a;
        } else {
            num = null;
            i10 = 0;
        }
        if (i10 != 1) {
            if (i10 == 2 || i10 == 3) {
                a(3, false, str, Integer.valueOf(num != null ? num.intValue() : 10));
                return true;
            }
            return false;
        }
        if (webView instanceof Y3) {
            ViewParent parent = ((Y3) webView).getParent();
            if ((parent instanceof Q3) && (userLeftApplicationListener = ((Q3) parent).getUserLeftApplicationListener()) != null) {
                userLeftApplicationListener.a();
            }
        }
        a(webView);
        if (!AbstractC1124w2.a(str)) {
            if (webView.canGoBack()) {
                webView.goBack();
            } else if (webView instanceof Y3) {
                ViewParent parent2 = ((Y3) webView).getParent();
                if ((parent2 instanceof Q3) && (t32 = ((Q3) parent2).f21900d) != null) {
                    P4.a(((O4) t32).f21784a);
                }
            }
        }
        a(this, 2, false, str, 8);
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageCommitVisible(WebView webView, String str) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22043a;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("EmbeddedBrowserViewClient", AbstractC0889g0.a("onPageCommitVisible: ", str));
        }
        a(this, 4, true, str, 8);
    }

    @Override // com.inmobi.media.W1, android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        InterfaceC0879f5 interfaceC0879f5 = this.f22043a;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("EmbeddedBrowserViewClient", AbstractC0889g0.a("onPageFinished: ", str));
        }
        a(this, 2, true, str, 8);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        InterfaceC0879f5 interfaceC0879f5 = this.f22043a;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("EmbeddedBrowserViewClient", AbstractC0889g0.a("onPageStarted: ", str));
        }
        a(this, 1, true, str, 8);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView view, int i10, String description, String failingUrl) {
        kotlin.jvm.internal.r.g(view, "view");
        kotlin.jvm.internal.r.g(description, "description");
        kotlin.jvm.internal.r.g(failingUrl, "failingUrl");
        a(3, false, failingUrl, Integer.valueOf(i10));
        InterfaceC0879f5 interfaceC0879f5 = this.f22043a;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("EmbeddedBrowserViewClient", AbstractC0889g0.a("onReceivedError: ", failingUrl));
        }
    }

    @Override // com.inmobi.media.W1, android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
        boolean didCrash;
        Map k10;
        kotlin.jvm.internal.r.g(view, "view");
        kotlin.jvm.internal.r.g(detail, "detail");
        boolean onRenderProcessGone = super.onRenderProcessGone(view, detail);
        if (Build.VERSION.SDK_INT >= 26) {
            a(3, true, null, 8007);
            xj.o a10 = xj.u.a(BoxEvent.FIELD_SOURCE, "embedded_browser");
            didCrash = detail.didCrash();
            k10 = yj.m0.k(a10, xj.u.a("isCrashed", Boolean.valueOf(didCrash)));
            C0931ic c0931ic = C0931ic.f22580a;
            C0931ic.b("WebViewRenderProcessGoneEvent", k10, EnumC0991mc.f22736a);
        }
        return onRenderProcessGone;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Uri url;
        InterfaceC0879f5 interfaceC0879f5 = this.f22043a;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("EmbeddedBrowserViewClient", "shouldOverrideUrlLoading Called");
        }
        if (E3.G()) {
            String str = (webResourceRequest == null || (url = webResourceRequest.getUrl()) == null || (str = url.toString()) == null) ? "" : "";
            if (webView == null || str.length() <= 0) {
                return false;
            }
            return a(webView, str);
        }
        return false;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
        kotlin.jvm.internal.r.g(view, "view");
        kotlin.jvm.internal.r.g(request, "request");
        kotlin.jvm.internal.r.g(error, "error");
        InterfaceC0879f5 interfaceC0879f5 = this.f22043a;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("EmbeddedBrowserViewClient", "onReceivedError: " + request.getUrl());
        }
        if (request.isForMainFrame()) {
            a(3, true, request.getUrl().toString(), Integer.valueOf(error.getErrorCode()));
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22043a;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("EmbeddedBrowserViewClient", "shouldOverrideUrlLoading Called");
        }
        if (webView == null || str == null) {
            return false;
        }
        return a(webView, str);
    }

    public static /* synthetic */ void a(U3 u32, int i10, boolean z10, String str, int i11) {
        if ((i11 & 4) != 0) {
            str = null;
        }
        u32.a(i10, z10, str, null);
    }

    /* JADX WARN: Type inference failed for: r9v11, types: [jk.p, kotlin.jvm.internal.s] */
    /* JADX WARN: Type inference failed for: r9v15, types: [jk.p, kotlin.jvm.internal.s] */
    /* JADX WARN: Type inference failed for: r9v17, types: [jk.p, kotlin.jvm.internal.s] */
    /* JADX WARN: Type inference failed for: r9v23, types: [jk.p, kotlin.jvm.internal.s] */
    /* JADX WARN: Type inference failed for: r9v3, types: [jk.p, kotlin.jvm.internal.s] */
    /* JADX WARN: Type inference failed for: r9v7, types: [kotlin.jvm.internal.s, jk.a] */
    /* JADX WARN: Type inference failed for: r9v9, types: [jk.p, kotlin.jvm.internal.s] */
    public final void a(int i10, boolean z10, String str, Integer num) {
        C1045q6 c1045q6 = this.f21993j;
        if (c1045q6 != null) {
            try {
                if (c1045q6.f22846e) {
                    return;
                }
                C1086t6 c1086t6 = c1045q6.f22842a;
                if (c1086t6 != null) {
                    c1086t6.f22940g = "IN_CUSTOM";
                }
                switch (i10) {
                    case 1:
                        if (z10) {
                            c1045q6.f22845d = str;
                            U3 u32 = c1045q6.f22843b;
                            EnumC0910h6 funnelState = EnumC0910h6.f22526h;
                            u32.getClass();
                            kotlin.jvm.internal.r.g(funnelState, "funnelState");
                            C0970l6.a(funnelState, c1086t6, (Integer) null, (jk.p) u32.f21991h);
                            break;
                        }
                        break;
                    case 2:
                        if (z10) {
                            c1045q6.f22845d = str;
                            c1045q6.f22846e = true;
                            if (!c1045q6.f22844c.contains(1)) {
                                U3 u33 = c1045q6.f22843b;
                                EnumC0910h6 funnelState2 = EnumC0910h6.f22526h;
                                C1086t6 c1086t62 = c1045q6.f22842a;
                                u33.getClass();
                                kotlin.jvm.internal.r.g(funnelState2, "funnelState");
                                C0970l6.a(funnelState2, c1086t62, (Integer) 8006, (jk.p) u33.f21991h);
                            }
                            c1045q6.f22843b.f21990g.invoke();
                            U3 u34 = c1045q6.f22843b;
                            EnumC0910h6 funnelState3 = EnumC0910h6.f22527i;
                            C1086t6 c1086t63 = c1045q6.f22842a;
                            u34.getClass();
                            kotlin.jvm.internal.r.g(funnelState3, "funnelState");
                            C0970l6.a(funnelState3, c1086t63, (Integer) null, (jk.p) u34.f21991h);
                            break;
                        }
                        break;
                    case 3:
                        if (z10 || (str != null && kotlin.jvm.internal.r.b(str, c1045q6.f22845d))) {
                            c1045q6.f22846e = true;
                            if (!c1045q6.f22844c.contains(1)) {
                                U3 u35 = c1045q6.f22843b;
                                EnumC0910h6 funnelState4 = EnumC0910h6.f22526h;
                                C1086t6 c1086t64 = c1045q6.f22842a;
                                u35.getClass();
                                kotlin.jvm.internal.r.g(funnelState4, "funnelState");
                                C0970l6.a(funnelState4, c1086t64, (Integer) 8006, (jk.p) u35.f21991h);
                            }
                            U3 u36 = c1045q6.f22843b;
                            EnumC0910h6 funnelState5 = EnumC0910h6.f22528j;
                            C1086t6 c1086t65 = c1045q6.f22842a;
                            Integer valueOf = Integer.valueOf(num != null ? num.intValue() : 8100);
                            u36.getClass();
                            kotlin.jvm.internal.r.g(funnelState5, "funnelState");
                            C0970l6.a(funnelState5, c1086t65, valueOf, (jk.p) u36.f21991h);
                            break;
                        }
                    case 4:
                        if (z10) {
                            c1045q6.f22845d = str;
                            break;
                        }
                        break;
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                        c1045q6.f22846e = true;
                        switch (i10) {
                            case 5:
                                r3 = 8200;
                                break;
                            case 6:
                                r3 = 8300;
                                break;
                            case 7:
                                r3 = 8400;
                                break;
                            case 8:
                                r3 = 8600;
                                break;
                            case 9:
                                r3 = 8500;
                                break;
                        }
                        int i11 = 4;
                        if (!c1045q6.f22844c.contains(4)) {
                            i11 = 0;
                        }
                        int i12 = r3 + i11;
                        U3 u37 = c1045q6.f22843b;
                        EnumC0910h6 funnelState6 = EnumC0910h6.f22528j;
                        C1086t6 c1086t66 = c1045q6.f22842a;
                        Integer valueOf2 = Integer.valueOf(i12);
                        u37.getClass();
                        kotlin.jvm.internal.r.g(funnelState6, "funnelState");
                        C0970l6.a(funnelState6, c1086t66, valueOf2, (jk.p) u37.f21991h);
                        break;
                }
                c1045q6.f22844c.add(Integer.valueOf(i10));
            } catch (Exception e10) {
                e10.toString();
            }
        }
    }
}
