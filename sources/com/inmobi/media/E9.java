package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.Omid;
import com.iab.omid.library.inmobi.adsession.AdEvents;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import java.util.HashMap;
/* loaded from: classes4.dex */
public final class E9 extends AbstractC0977ld {

    /* renamed from: e  reason: collision with root package name */
    public final AbstractC0977ld f21463e;

    /* renamed from: f  reason: collision with root package name */
    public C1173z9 f21464f;

    /* renamed from: g  reason: collision with root package name */
    public final InterfaceC0879f5 f21465g;

    /* renamed from: h  reason: collision with root package name */
    public final String f21466h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E9(C1087t7 adContainer, AbstractC0977ld mViewableAd, C1173z9 c1173z9, InterfaceC0879f5 interfaceC0879f5) {
        super(adContainer);
        kotlin.jvm.internal.r.g(adContainer, "adContainer");
        kotlin.jvm.internal.r.g(mViewableAd, "mViewableAd");
        this.f21463e = mViewableAd;
        this.f21464f = c1173z9;
        this.f21465g = interfaceC0879f5;
        this.f21466h = E9.class.getSimpleName();
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final View a(View view, ViewGroup parent, boolean z10) {
        kotlin.jvm.internal.r.g(parent, "parent");
        return this.f21463e.a(view, parent, z10);
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final View b() {
        return this.f21463e.b();
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final View d() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21465g;
        if (interfaceC0879f5 != null) {
            String TAG = this.f21466h;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).c(TAG, "inflateView");
        }
        return this.f21463e.d();
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void e() {
        try {
            try {
                InterfaceC0879f5 interfaceC0879f5 = this.f21465g;
                if (interfaceC0879f5 != null) {
                    String TAG = this.f21466h;
                    kotlin.jvm.internal.r.f(TAG, "TAG");
                    ((C0894g5) interfaceC0879f5).c(TAG, "stopTrackingForImpression");
                }
                C1173z9 c1173z9 = this.f21464f;
                if (c1173z9 != null) {
                    c1173z9.a();
                }
            } catch (Exception e10) {
                InterfaceC0879f5 interfaceC0879f52 = this.f21465g;
                if (interfaceC0879f52 != null) {
                    String TAG2 = this.f21466h;
                    kotlin.jvm.internal.r.f(TAG2, "TAG");
                    ((C0894g5) interfaceC0879f52).b(TAG2, "Exception in stopTrackingForImpression with message : " + e10.getMessage());
                }
            }
        } finally {
            this.f21463e.e();
        }
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void a(View childView, FriendlyObstructionPurpose obstructionCode) {
        kotlin.jvm.internal.r.g(childView, "childView");
        kotlin.jvm.internal.r.g(obstructionCode, "obstructionCode");
        this.f21463e.a(childView, obstructionCode);
    }

    public final void b(HashMap hashMap) {
        View g10;
        InterfaceC0879f5 interfaceC0879f5 = this.f21465g;
        if (interfaceC0879f5 != null) {
            String TAG = this.f21466h;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).c(TAG, "registerView");
        }
        InterfaceC1135x interfaceC1135x = this.f22739a;
        if (!(interfaceC1135x instanceof C1087t7) || (g10 = ((C1087t7) interfaceC1135x).g()) == null) {
            return;
        }
        InterfaceC0879f5 interfaceC0879f52 = this.f21465g;
        if (interfaceC0879f52 != null) {
            String TAG2 = this.f21466h;
            kotlin.jvm.internal.r.f(TAG2, "TAG");
            ((C0894g5) interfaceC0879f52).a(TAG2, "creating AD session");
        }
        C1173z9 c1173z9 = this.f21464f;
        if (c1173z9 != null) {
            c1173z9.a(g10, hashMap, this.f21463e.b());
        }
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void a(View childView) {
        kotlin.jvm.internal.r.g(childView, "childView");
        this.f21463e.a(childView);
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void a(HashMap hashMap) {
        InterfaceC0879f5 interfaceC0879f5 = this.f21465g;
        if (interfaceC0879f5 != null) {
            String TAG = this.f21466h;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).a(TAG, "startTrackingForImpression");
        }
        try {
            try {
                if (this.f22742d.getViewability().getOmidConfig().isOmidEnabled()) {
                    G9.f21522a.getClass();
                    if (Omid.isActive()) {
                        InterfaceC0879f5 interfaceC0879f52 = this.f21465g;
                        if (interfaceC0879f52 != null) {
                            String TAG2 = this.f21466h;
                            kotlin.jvm.internal.r.f(TAG2, "TAG");
                            ((C0894g5) interfaceC0879f52).a(TAG2, "OMID enabled and initialised");
                        }
                        b(hashMap);
                        a((byte) 19);
                    }
                }
            } catch (Exception e10) {
                InterfaceC0879f5 interfaceC0879f53 = this.f21465g;
                if (interfaceC0879f53 != null) {
                    String TAG3 = this.f21466h;
                    kotlin.jvm.internal.r.f(TAG3, "TAG");
                    ((C0894g5) interfaceC0879f53).b(TAG3, "Exception in startTrackingForImpression with message : " + e10.getMessage());
                }
            }
        } finally {
            this.f21463e.a(hashMap);
        }
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void a(byte b10) {
        C1149y c1149y;
        AdEvents adEvents;
        AdEvents adEvents2;
        try {
            try {
                InterfaceC0879f5 interfaceC0879f5 = this.f21465g;
                if (interfaceC0879f5 != null) {
                    String TAG = this.f21466h;
                    kotlin.jvm.internal.r.f(TAG, "TAG");
                    ((C0894g5) interfaceC0879f5).c(TAG, "onAdEvent - event - " + ((int) b10));
                }
                C1173z9 c1173z9 = this.f21464f;
                if (c1173z9 != null && C1173z9.a(c1173z9.f23176e, (byte) 2)) {
                    byte b11 = b10;
                    if (b11 == 0) {
                        C1149y c1149y2 = c1173z9.f23178g;
                        if (c1149y2 != null && (adEvents2 = c1149y2.f23115a) != null) {
                            adEvents2.impressionOccurred();
                        }
                    } else if (b11 == 19 && (c1149y = c1173z9.f23178g) != null && (adEvents = c1149y.f23115a) != null) {
                        adEvents.loaded();
                    }
                }
            } catch (Exception e10) {
                InterfaceC0879f5 interfaceC0879f52 = this.f21465g;
                if (interfaceC0879f52 != null) {
                    String TAG2 = this.f21466h;
                    kotlin.jvm.internal.r.f(TAG2, "TAG");
                    ((C0894g5) interfaceC0879f52).b(TAG2, "Exception in onAdEvent with message : " + e10.getMessage());
                }
            }
        } finally {
            this.f21463e.a(b10);
        }
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void a(Context context, byte b10) {
        kotlin.jvm.internal.r.g(context, "context");
        this.f21463e.a(context, b10);
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void a() {
        super.a();
        InterfaceC0879f5 interfaceC0879f5 = this.f21465g;
        if (interfaceC0879f5 != null) {
            String TAG = this.f21466h;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).c(TAG, "destroy");
        }
        try {
            this.f21464f = null;
        } catch (Exception e10) {
            InterfaceC0879f5 interfaceC0879f52 = this.f21465g;
            if (interfaceC0879f52 != null) {
                String TAG2 = this.f21466h;
                kotlin.jvm.internal.r.f(TAG2, "TAG");
                ((C0894g5) interfaceC0879f52).b(TAG2, "Exception in destroy with message : " + e10.getMessage());
            }
        } finally {
            this.f21463e.a();
        }
    }
}
