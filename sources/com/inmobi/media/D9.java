package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.iab.omid.library.inmobi.Omid;
import com.iab.omid.library.inmobi.adsession.AdSession;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import java.util.HashMap;
/* loaded from: classes4.dex */
public final class D9 extends AbstractC0977ld {

    /* renamed from: h  reason: collision with root package name */
    public static final /* synthetic */ int f21409h = 0;

    /* renamed from: e  reason: collision with root package name */
    public final AbstractC0992md f21410e;

    /* renamed from: f  reason: collision with root package name */
    public C1173z9 f21411f;

    /* renamed from: g  reason: collision with root package name */
    public final InterfaceC0879f5 f21412g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D9(InterfaceC1135x adContainer, AbstractC0992md mViewableAd, C1173z9 c1173z9, InterfaceC0879f5 interfaceC0879f5) {
        super(adContainer);
        kotlin.jvm.internal.r.g(adContainer, "adContainer");
        kotlin.jvm.internal.r.g(mViewableAd, "mViewableAd");
        this.f21410e = mViewableAd;
        this.f21411f = c1173z9;
        this.f21412g = interfaceC0879f5;
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final View a(View view, ViewGroup parent, boolean z10) {
        kotlin.jvm.internal.r.g(parent, "parent");
        return this.f21410e.a(view, parent, z10);
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final View b() {
        return this.f21410e.b();
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final View d() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21412g;
        if (interfaceC0879f5 != null) {
            kotlin.jvm.internal.r.f("D9", "TAG");
            ((C0894g5) interfaceC0879f5).c("D9", "inflateView called");
        }
        return this.f21410e.d();
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void e() {
        try {
            try {
                InterfaceC0879f5 interfaceC0879f5 = this.f21412g;
                if (interfaceC0879f5 != null) {
                    kotlin.jvm.internal.r.f("D9", "TAG");
                    ((C0894g5) interfaceC0879f5).a("D9", "stopTrackingForImpression");
                }
                C1173z9 c1173z9 = this.f21411f;
                if (c1173z9 != null) {
                    c1173z9.a();
                }
            } catch (Exception e10) {
                InterfaceC0879f5 interfaceC0879f52 = this.f21412g;
                if (interfaceC0879f52 != null) {
                    kotlin.jvm.internal.r.f("D9", "TAG");
                    ((C0894g5) interfaceC0879f52).b("D9", "Exception in stopTrackingForImpression with message : " + e10.getMessage());
                }
            }
        } finally {
            this.f21410e.e();
        }
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void a(View childView, FriendlyObstructionPurpose obstructionCode) {
        kotlin.jvm.internal.r.g(childView, "childView");
        kotlin.jvm.internal.r.g(obstructionCode, "obstructionCode");
        C1173z9 c1173z9 = this.f21411f;
        if (c1173z9 != null) {
            c1173z9.a(childView, obstructionCode);
        }
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void a(View childView) {
        kotlin.jvm.internal.r.g(childView, "childView");
        C1173z9 c1173z9 = this.f21411f;
        if (c1173z9 != null) {
            kotlin.jvm.internal.r.g(childView, "childView");
            byte b10 = c1173z9.f23176e;
            if (b10 > 0) {
                AdSession adSession = c1173z9.f23177f;
                if (adSession != null) {
                    adSession.removeFriendlyObstruction(childView);
                    return;
                }
                return;
            }
            C1127w5 c1127w5 = C1127w5.f23075a;
            C0846d2 event = new C0846d2(new Exception("Omid AdSession State Error currentState :: " + ((int) b10) + ", expectedState :: 1"));
            kotlin.jvm.internal.r.g(event, "event");
            C1127w5.f23078d.a(event);
        }
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void a(HashMap hashMap) {
        View view;
        InterfaceC0879f5 interfaceC0879f5 = this.f21412g;
        if (interfaceC0879f5 != null) {
            kotlin.jvm.internal.r.f("D9", "TAG");
            ((C0894g5) interfaceC0879f5).a("D9", "startTrackingForImpression");
        }
        try {
            try {
                if (this.f22742d.getViewability().getOmidConfig().isOmidEnabled()) {
                    G9.f21522a.getClass();
                    if (Omid.isActive()) {
                        InterfaceC1135x interfaceC1135x = this.f22739a;
                        if (interfaceC1135x instanceof C1087t7) {
                            C1087t7 c1087t7 = (C1087t7) interfaceC1135x;
                            view = c1087t7.H;
                            if (view == null) {
                                view = c1087t7.I;
                            }
                        } else {
                            View b10 = this.f21410e.b();
                            view = b10 instanceof WebView ? (WebView) b10 : null;
                        }
                        if (view != null) {
                            InterfaceC0879f5 interfaceC0879f52 = this.f21412g;
                            if (interfaceC0879f52 != null) {
                                kotlin.jvm.internal.r.f("D9", "TAG");
                                ((C0894g5) interfaceC0879f52).a("D9", "creating OMSDK session");
                            }
                            C1173z9 c1173z9 = this.f21411f;
                            if (c1173z9 != null) {
                                c1173z9.a(view, hashMap, (View) null);
                            }
                        }
                    }
                }
            } catch (Exception e10) {
                InterfaceC0879f5 interfaceC0879f53 = this.f21412g;
                if (interfaceC0879f53 != null) {
                    kotlin.jvm.internal.r.f("D9", "TAG");
                    ((C0894g5) interfaceC0879f53).b("D9", "Exception in startTrackingForImpression with message : " + e10.getMessage());
                }
            }
        } finally {
            this.f21410e.a(hashMap);
        }
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void a(byte b10) {
        this.f21410e.a(b10);
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void a(Context context, byte b10) {
        kotlin.jvm.internal.r.g(context, "context");
        this.f21410e.a(context, b10);
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void a() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21412g;
        if (interfaceC0879f5 != null) {
            kotlin.jvm.internal.r.f("D9", "TAG");
            ((C0894g5) interfaceC0879f5).c("D9", "destroy");
        }
        super.a();
        try {
            this.f21411f = null;
        } catch (Exception e10) {
            InterfaceC0879f5 interfaceC0879f52 = this.f21412g;
            if (interfaceC0879f52 != null) {
                kotlin.jvm.internal.r.f("D9", "TAG");
                ((C0894g5) interfaceC0879f52).a("D9", "Exception in destroy with message", e10);
            }
        } finally {
            this.f21410e.a();
        }
    }
}
