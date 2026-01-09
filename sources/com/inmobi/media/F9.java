package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.Omid;
import com.iab.omid.library.inmobi.adsession.AdSession;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.inmobi.adsession.media.VastProperties;
import java.lang.ref.WeakReference;
import java.util.HashMap;
/* loaded from: classes4.dex */
public final class F9 extends AbstractC0977ld {

    /* renamed from: e  reason: collision with root package name */
    public final AbstractC0977ld f21495e;

    /* renamed from: f  reason: collision with root package name */
    public C1173z9 f21496f;

    /* renamed from: g  reason: collision with root package name */
    public final VastProperties f21497g;

    /* renamed from: h  reason: collision with root package name */
    public final InterfaceC0879f5 f21498h;

    /* renamed from: i  reason: collision with root package name */
    public final String f21499i;

    /* renamed from: j  reason: collision with root package name */
    public final float f21500j;

    /* renamed from: k  reason: collision with root package name */
    public final WeakReference f21501k;

    /* renamed from: l  reason: collision with root package name */
    public WeakReference f21502l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F9(Context context, AbstractC0977ld mViewableAd, A8 adContainer, C1173z9 c1173z9, VastProperties mVastProperties, InterfaceC0879f5 interfaceC0879f5) {
        super(adContainer);
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(mViewableAd, "mViewableAd");
        kotlin.jvm.internal.r.g(adContainer, "adContainer");
        kotlin.jvm.internal.r.g(mVastProperties, "mVastProperties");
        this.f21495e = mViewableAd;
        this.f21496f = c1173z9;
        this.f21497g = mVastProperties;
        this.f21498h = interfaceC0879f5;
        this.f21499i = F9.class.getSimpleName();
        this.f21500j = 1.0f;
        this.f21501k = new WeakReference(context);
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final View a(View view, ViewGroup parent, boolean z10) {
        kotlin.jvm.internal.r.g(parent, "parent");
        return this.f21495e.a(view, parent, z10);
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final View b() {
        return this.f21495e.b();
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final X7 c() {
        return this.f21495e.c();
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final View d() {
        return this.f21495e.d();
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void e() {
        int i10;
        try {
            InterfaceC1135x interfaceC1135x = this.f22739a;
            if ((interfaceC1135x instanceof A8) && !((A8) interfaceC1135x).k()) {
                C1173z9 c1173z9 = this.f21496f;
                if (c1173z9 != null) {
                    c1173z9.a();
                }
                InterfaceC0879f5 interfaceC0879f5 = this.f21498h;
                if (interfaceC0879f5 != null) {
                    String TAG = this.f21499i;
                    kotlin.jvm.internal.r.f(TAG, "TAG");
                    StringBuilder sb2 = new StringBuilder("Unregistered VideoView to OMID AdSession : ");
                    C1173z9 c1173z92 = this.f21496f;
                    if (c1173z92 != null) {
                        i10 = c1173z92.hashCode();
                    } else {
                        i10 = 0;
                    }
                    sb2.append(i10);
                    ((C0894g5) interfaceC0879f5).a(TAG, sb2.toString());
                }
            }
        } catch (Exception e10) {
            InterfaceC0879f5 interfaceC0879f52 = this.f21498h;
            if (interfaceC0879f52 != null) {
                String TAG2 = this.f21499i;
                kotlin.jvm.internal.r.f(TAG2, "TAG");
                ((C0894g5) interfaceC0879f52).b(TAG2, "Exception in stopTrackingForImpression with message : " + e10.getMessage());
            }
            C1127w5 c1127w5 = C1127w5.f23075a;
            C0846d2 event = new C0846d2(e10);
            kotlin.jvm.internal.r.g(event, "event");
            C1127w5.f23078d.a(event);
        } finally {
            this.f21495e.e();
        }
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void a(View childView, FriendlyObstructionPurpose obstructionCode) {
        kotlin.jvm.internal.r.g(childView, "childView");
        kotlin.jvm.internal.r.g(obstructionCode, "obstructionCode");
        C1173z9 c1173z9 = this.f21496f;
        if (c1173z9 != null) {
            c1173z9.a(childView, obstructionCode);
        }
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void a(View childView) {
        kotlin.jvm.internal.r.g(childView, "childView");
        C1173z9 c1173z9 = this.f21496f;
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
        try {
            InterfaceC0879f5 interfaceC0879f5 = this.f21498h;
            if (interfaceC0879f5 != null) {
                String TAG = this.f21499i;
                kotlin.jvm.internal.r.f(TAG, "TAG");
                ((C0894g5) interfaceC0879f5).c(TAG, "startTrackingForImpression");
            }
            if (this.f22742d.getViewability().getOmidConfig().isOmidEnabled()) {
                G9.f21522a.getClass();
                if (Omid.isActive()) {
                    InterfaceC0879f5 interfaceC0879f52 = this.f21498h;
                    if (interfaceC0879f52 != null) {
                        String TAG2 = this.f21499i;
                        kotlin.jvm.internal.r.f(TAG2, "TAG");
                        ((C0894g5) interfaceC0879f52).a(TAG2, "OMID enabled and OM SDK initialised");
                    }
                    InterfaceC1135x interfaceC1135x = this.f22739a;
                    if (interfaceC1135x instanceof A8) {
                        View videoContainerView = ((A8) interfaceC1135x).getVideoContainerView();
                        M8 m82 = videoContainerView instanceof M8 ? (M8) videoContainerView : null;
                        if (m82 instanceof View) {
                            E8 mediaController = m82.getVideoView().getMediaController();
                            this.f21502l = new WeakReference(m82);
                            InterfaceC0879f5 interfaceC0879f53 = this.f21498h;
                            if (interfaceC0879f53 != null) {
                                String TAG3 = this.f21499i;
                                kotlin.jvm.internal.r.f(TAG3, "TAG");
                                ((C0894g5) interfaceC0879f53).a(TAG3, "creating new OM SDK ad session");
                            }
                            C1173z9 c1173z9 = this.f21496f;
                            if (c1173z9 != null) {
                                c1173z9.a(m82, mediaController != null ? mediaController.getFriendlyViews() : null, this.f21495e.b());
                            }
                            InterfaceC0879f5 interfaceC0879f54 = this.f21498h;
                            if (interfaceC0879f54 != null) {
                                String TAG4 = this.f21499i;
                                kotlin.jvm.internal.r.f(TAG4, "TAG");
                                StringBuilder sb2 = new StringBuilder("Registered ad view with OMID Video AdSession ");
                                C1173z9 c1173z92 = this.f21496f;
                                sb2.append(c1173z92 != null ? c1173z92.hashCode() : 0);
                                ((C0894g5) interfaceC0879f54).a(TAG4, sb2.toString());
                            }
                        }
                    }
                }
            }
        } catch (Exception e10) {
            InterfaceC0879f5 interfaceC0879f55 = this.f21498h;
            if (interfaceC0879f55 != null) {
                String TAG5 = this.f21499i;
                kotlin.jvm.internal.r.f(TAG5, "TAG");
                ((C0894g5) interfaceC0879f55).b(TAG5, "Exception in startTrackingForImpression with message : " + e10.getMessage());
            }
            C1127w5 c1127w5 = C1127w5.f23075a;
            C0846d2 event = new C0846d2(e10);
            kotlin.jvm.internal.r.g(event, "event");
            C1127w5.f23078d.a(event);
        } finally {
            this.f21495e.a(hashMap);
        }
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void a(byte b10) {
        try {
            InterfaceC0879f5 interfaceC0879f5 = this.f21498h;
            if (interfaceC0879f5 != null) {
                String TAG = this.f21499i;
                kotlin.jvm.internal.r.f(TAG, "TAG");
                ((C0894g5) interfaceC0879f5).a(TAG, "onAdView - event - " + ((int) b10));
            }
            float f10 = this.f21500j;
            int i10 = 0;
            if (b10 == 13) {
                f10 = 0.0f;
            } else if (b10 != 14) {
                if (b10 == 6) {
                    InterfaceC1135x interfaceC1135x = this.f22739a;
                    if (interfaceC1135x instanceof A8) {
                        View videoContainerView = ((A8) interfaceC1135x).getVideoContainerView();
                        M8 m82 = videoContainerView instanceof M8 ? (M8) videoContainerView : null;
                        if (m82 != null) {
                            i10 = m82.getVideoView().getDuration();
                            Object tag = m82.getVideoView().getTag();
                            f10 = a(tag instanceof C8 ? (C8) tag : null);
                        }
                    }
                } else if (b10 == 5) {
                    InterfaceC1135x interfaceC1135x2 = this.f22739a;
                    if ((interfaceC1135x2 instanceof A8) && ((A8) interfaceC1135x2).k()) {
                        return;
                    }
                }
            }
            C1173z9 c1173z9 = this.f21496f;
            if (c1173z9 != null) {
                c1173z9.a(b10, i10, f10, this.f21497g);
            }
        } catch (Exception e10) {
            InterfaceC0879f5 interfaceC0879f52 = this.f21498h;
            if (interfaceC0879f52 != null) {
                String TAG2 = this.f21499i;
                kotlin.jvm.internal.r.f(TAG2, "TAG");
                ((C0894g5) interfaceC0879f52).b(TAG2, "Exception in onAdEvent with message : " + e10.getMessage());
            }
            C1127w5 c1127w5 = C1127w5.f23075a;
            C0846d2 event = new C0846d2(e10);
            kotlin.jvm.internal.r.g(event, "event");
            C1127w5.f23078d.a(event);
        } finally {
            this.f21495e.a(b10);
        }
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void a(Context context, byte b10) {
        kotlin.jvm.internal.r.g(context, "context");
        InterfaceC0879f5 interfaceC0879f5 = this.f21498h;
        if (interfaceC0879f5 != null) {
            String str = this.f21499i;
            ((C0894g5) interfaceC0879f5).c(str, AbstractC1144x8.a(str, "TAG", "onActivityStateChanged - state - ", b10));
        }
        this.f21495e.a(context, b10);
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void a() {
        super.a();
        InterfaceC0879f5 interfaceC0879f5 = this.f21498h;
        if (interfaceC0879f5 != null) {
            String TAG = this.f21499i;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).a(TAG, "destroy");
        }
        try {
            try {
                this.f21501k.clear();
                WeakReference weakReference = this.f21502l;
                if (weakReference != null) {
                    weakReference.clear();
                }
                this.f21496f = null;
            } catch (Exception e10) {
                InterfaceC0879f5 interfaceC0879f52 = this.f21498h;
                if (interfaceC0879f52 != null) {
                    String TAG2 = this.f21499i;
                    kotlin.jvm.internal.r.f(TAG2, "TAG");
                    ((C0894g5) interfaceC0879f52).b(TAG2, "Exception in destroy with message : " + e10.getMessage());
                }
                C1127w5 c1127w5 = C1127w5.f23075a;
                C0846d2 event = new C0846d2(e10);
                kotlin.jvm.internal.r.g(event, "event");
                C1127w5.f23078d.a(event);
            }
        } finally {
            this.f21495e.a();
        }
    }

    public final float a(C8 c82) {
        if (c82 == null) {
            return 0.0f;
        }
        Object obj = c82.f21404t.get("currentMediaVolume");
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        Object obj2 = c82.f21404t.get("lastMediaVolume");
        Integer num2 = obj2 instanceof Integer ? (Integer) obj2 : null;
        if (num == null || num2 == null || num.intValue() <= 0 || num2.intValue() != 0) {
            return 0.0f;
        }
        return this.f21500j;
    }
}
