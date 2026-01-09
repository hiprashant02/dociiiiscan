package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.HashMap;
/* renamed from: com.inmobi.media.q5  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1044q5 extends AbstractC0992md {

    /* renamed from: e  reason: collision with root package name */
    public final C1007nd f22838e;

    /* renamed from: f  reason: collision with root package name */
    public final C4 f22839f;

    /* renamed from: g  reason: collision with root package name */
    public final InterfaceC0879f5 f22840g;

    /* renamed from: h  reason: collision with root package name */
    public final String f22841h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1044q5(Ya container, C1007nd mViewableAd, C4 htmlAdTracker, InterfaceC0879f5 interfaceC0879f5) {
        super(container);
        kotlin.jvm.internal.r.g(container, "container");
        kotlin.jvm.internal.r.g(mViewableAd, "mViewableAd");
        kotlin.jvm.internal.r.g(htmlAdTracker, "htmlAdTracker");
        this.f22838e = mViewableAd;
        this.f22839f = htmlAdTracker;
        this.f22840g = interfaceC0879f5;
        this.f22841h = C1044q5.class.getSimpleName();
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void a(byte b10) {
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final View b() {
        return this.f22838e.b();
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final X7 c() {
        return this.f22838e.f22740b;
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final View d() {
        return this.f22838e.d();
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void e() {
        InterfaceC0879f5 interfaceC0879f5 = this.f22840g;
        if (interfaceC0879f5 != null) {
            String TAG = this.f22841h;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).a(TAG, "stopTrackingForImpression");
        }
        View b10 = this.f22838e.b();
        if (b10 != null) {
            this.f22839f.a(b10);
            this.f22838e.getClass();
        }
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final View a(View view, ViewGroup parent, boolean z10) {
        kotlin.jvm.internal.r.g(parent, "parent");
        View b10 = this.f22838e.b();
        if (b10 != null) {
            this.f22839f.a(b10);
            this.f22839f.b(b10);
        }
        C1007nd c1007nd = this.f22838e;
        c1007nd.getClass();
        kotlin.jvm.internal.r.g(parent, "parent");
        return c1007nd.d();
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void a(HashMap hashMap) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22840g;
        if (interfaceC0879f5 != null) {
            String str = this.f22841h;
            StringBuilder a10 = AbstractC0940j6.a(str, "TAG", "startTrackingForImpression with ");
            a10.append(hashMap != null ? Integer.valueOf(hashMap.size()) : null);
            a10.append(" friendly views");
            ((C0894g5) interfaceC0879f5).a(str, a10.toString());
        }
        View token = this.f22838e.b();
        if (token != null) {
            InterfaceC0879f5 interfaceC0879f52 = this.f22840g;
            if (interfaceC0879f52 != null) {
                String TAG = this.f22841h;
                kotlin.jvm.internal.r.f(TAG, "TAG");
                ((C0894g5) interfaceC0879f52).a(TAG, "start tracking");
            }
            AdConfig.ViewabilityConfig config = this.f22742d.getViewability();
            InterfaceC1135x interfaceC1135x = this.f22739a;
            kotlin.jvm.internal.r.e(interfaceC1135x, "null cannot be cast to non-null type com.inmobi.ads.containers.RenderView");
            Ya ya2 = (Ya) interfaceC1135x;
            ya2.setFriendlyViews(hashMap);
            C4 c42 = this.f22839f;
            c42.getClass();
            kotlin.jvm.internal.r.g(token, "view");
            kotlin.jvm.internal.r.g(token, "token");
            kotlin.jvm.internal.r.g(config, "viewabilityConfig");
            InterfaceC0879f5 interfaceC0879f53 = c42.f21352f;
            if (interfaceC0879f53 != null) {
                ((C0894g5) interfaceC0879f53).c("HtmlAdTracker", "startTrackingForImpression");
            }
            if (c42.f21347a == 0) {
                InterfaceC0879f5 interfaceC0879f54 = c42.f21352f;
                if (interfaceC0879f54 != null) {
                    ((C0894g5) interfaceC0879f54).b("HtmlAdTracker", "impression type is loaded. return");
                }
            } else if (!kotlin.jvm.internal.r.b(c42.f21348b, "video") && !kotlin.jvm.internal.r.b(c42.f21348b, "audio")) {
                byte b10 = c42.f21347a;
                M4 m42 = c42.f21353g;
                if (m42 == null) {
                    InterfaceC0879f5 interfaceC0879f55 = c42.f21352f;
                    if (interfaceC0879f55 != null) {
                        ((C0894g5) interfaceC0879f55).c("HtmlAdTracker", "creating Visibility Tracker for " + ((int) b10));
                    }
                    F4 f42 = new F4(config, b10, c42.f21352f);
                    InterfaceC0879f5 interfaceC0879f56 = c42.f21352f;
                    if (interfaceC0879f56 != null) {
                        ((C0894g5) interfaceC0879f56).c("HtmlAdTracker", "creating Impression Tracker for " + ((int) b10));
                    }
                    M4 m43 = new M4(config, f42, c42.f21356j);
                    c42.f21353g = m43;
                    m42 = m43;
                }
                InterfaceC0879f5 interfaceC0879f57 = c42.f21352f;
                if (interfaceC0879f57 != null) {
                    ((C0894g5) interfaceC0879f57).c("HtmlAdTracker", "impression tracker add view");
                }
                m42.a(token, token, c42.f21350d, c42.f21349c);
            } else {
                InterfaceC0879f5 interfaceC0879f58 = c42.f21352f;
                if (interfaceC0879f58 != null) {
                    ((C0894g5) interfaceC0879f58).b("HtmlAdTracker", "creative type is video and audio. return");
                }
            }
            C4 c43 = this.f22839f;
            rd listener = ya2.getVISIBILITY_CHANGE_LISTENER();
            c43.getClass();
            kotlin.jvm.internal.r.g(token, "view");
            kotlin.jvm.internal.r.g(token, "token");
            kotlin.jvm.internal.r.g(listener, "listener");
            kotlin.jvm.internal.r.g(config, "config");
            InterfaceC0879f5 interfaceC0879f59 = c43.f21352f;
            if (interfaceC0879f59 != null) {
                ((C0894g5) interfaceC0879f59).c("HtmlAdTracker", "startTrackingForVisibility");
            }
            F4 f43 = c43.f21354h;
            if (f43 == null) {
                f43 = new F4(config, (byte) 1, c43.f21352f);
                B4 b42 = new B4(c43);
                InterfaceC0879f5 interfaceC0879f510 = f43.f23142e;
                if (interfaceC0879f510 != null) {
                    ((C0894g5) interfaceC0879f510).c("VisibilityTracker", "setVisibilityTrackerListener logger");
                }
                f43.f23147j = b42;
                c43.f21354h = f43;
            }
            c43.f21355i.put(token, listener);
            f43.a(token, token, c43.f21351e);
            this.f22838e.getClass();
        }
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void a(View childView, FriendlyObstructionPurpose obstructionCode) {
        kotlin.jvm.internal.r.g(childView, "childView");
        kotlin.jvm.internal.r.g(obstructionCode, "obstructionCode");
        this.f22838e.getClass();
        kotlin.jvm.internal.r.g(childView, "childView");
        kotlin.jvm.internal.r.g(obstructionCode, "obstructionCode");
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void a(View childView) {
        kotlin.jvm.internal.r.g(childView, "childView");
        this.f22838e.getClass();
        kotlin.jvm.internal.r.g(childView, "childView");
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void a(Context context, byte b10) {
        C1007nd c1007nd;
        kotlin.jvm.internal.r.g(context, "context");
        InterfaceC0879f5 interfaceC0879f5 = this.f22840g;
        if (interfaceC0879f5 != null) {
            String str = this.f22841h;
            ((C0894g5) interfaceC0879f5).a(str, AbstractC1144x8.a(str, "TAG", "onActivityStateChanged - state - ", b10));
        }
        try {
            try {
                if (b10 == 0) {
                    this.f22839f.a();
                } else if (b10 == 1) {
                    this.f22839f.b();
                } else if (b10 == 2) {
                    C4 c42 = this.f22839f;
                    InterfaceC0879f5 interfaceC0879f52 = c42.f21352f;
                    if (interfaceC0879f52 != null) {
                        ((C0894g5) interfaceC0879f52).c("HtmlAdTracker", "onActivityDestroyed");
                    }
                    M4 m42 = c42.f21353g;
                    if (m42 != null) {
                        m42.f21699a.clear();
                        m42.f21700b.clear();
                        m42.f21701c.a();
                        m42.f21703e.removeMessages(0);
                        m42.f21701c.b();
                    }
                    c42.f21353g = null;
                    F4 f42 = c42.f21354h;
                    if (f42 != null) {
                        f42.b();
                    }
                    c42.f21354h = null;
                } else {
                    kotlin.jvm.internal.r.f(this.f22841h, "TAG");
                }
                c1007nd = this.f22838e;
            } catch (Exception e10) {
                InterfaceC0879f5 interfaceC0879f53 = this.f22840g;
                if (interfaceC0879f53 != null) {
                    String TAG = this.f22841h;
                    kotlin.jvm.internal.r.f(TAG, "TAG");
                    ((C0894g5) interfaceC0879f53).b(TAG, "Exception in onActivityStateChanged with message : " + e10.getMessage());
                }
                C1127w5 c1127w5 = C1127w5.f23075a;
                C0846d2 event = new C0846d2(e10);
                kotlin.jvm.internal.r.g(event, "event");
                C1127w5.f23078d.a(event);
                c1007nd = this.f22838e;
            }
            c1007nd.getClass();
            kotlin.jvm.internal.r.g(context, "context");
        } catch (Throwable th2) {
            this.f22838e.getClass();
            kotlin.jvm.internal.r.g(context, "context");
            throw th2;
        }
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void a() {
        InterfaceC0879f5 interfaceC0879f5 = this.f22840g;
        if (interfaceC0879f5 != null) {
            String TAG = this.f22841h;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).a(TAG, "destroy");
        }
        View b10 = this.f22838e.b();
        if (b10 != null) {
            this.f22839f.a(b10);
            this.f22839f.b(b10);
        }
        super.a();
        this.f22838e.a();
    }
}
