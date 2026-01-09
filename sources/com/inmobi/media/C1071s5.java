package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.inmobi.commons.core.configs.AdConfig;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
/* renamed from: com.inmobi.media.s5  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1071s5 extends AbstractC0977ld {

    /* renamed from: e  reason: collision with root package name */
    public final A8 f22914e;

    /* renamed from: f  reason: collision with root package name */
    public final C1037pd f22915f;

    /* renamed from: g  reason: collision with root package name */
    public final InterfaceC0879f5 f22916g;

    /* renamed from: h  reason: collision with root package name */
    public final String f22917h;

    /* renamed from: i  reason: collision with root package name */
    public final WeakReference f22918i;

    /* renamed from: j  reason: collision with root package name */
    public final C1171z7 f22919j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1071s5(A8 mAdContainer, C1037pd mViewableAd, InterfaceC0879f5 interfaceC0879f5) {
        super(mAdContainer);
        kotlin.jvm.internal.r.g(mAdContainer, "mAdContainer");
        kotlin.jvm.internal.r.g(mViewableAd, "mViewableAd");
        this.f22914e = mAdContainer;
        this.f22915f = mViewableAd;
        this.f22916g = interfaceC0879f5;
        this.f22917h = C1071s5.class.getSimpleName();
        this.f22918i = new WeakReference(mAdContainer.j());
        this.f22919j = new C1171z7((byte) 0, interfaceC0879f5);
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final View a(View view, ViewGroup parent, boolean z10) {
        kotlin.jvm.internal.r.g(parent, "parent");
        InterfaceC0879f5 interfaceC0879f5 = this.f22916g;
        if (interfaceC0879f5 != null) {
            String TAG = this.f22917h;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).c(TAG, "inflate view");
        }
        View b10 = this.f22915f.b();
        Context context = (Context) this.f22918i.get();
        if (b10 != null && context != null) {
            this.f22919j.a(context, b10, this.f22914e);
        }
        return this.f22915f.a(view, parent, z10);
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final View b() {
        return this.f22915f.b();
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final X7 c() {
        return this.f22915f.f22740b;
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void e() {
        InterfaceC0879f5 interfaceC0879f5 = this.f22916g;
        if (interfaceC0879f5 != null) {
            String TAG = this.f22917h;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).a(TAG, "stop tracking for impression");
        }
        try {
            Context context = (Context) this.f22918i.get();
            if (context != null) {
                InterfaceC0879f5 interfaceC0879f52 = this.f22916g;
                if (interfaceC0879f52 != null) {
                    String TAG2 = this.f22917h;
                    kotlin.jvm.internal.r.f(TAG2, "TAG");
                    ((C0894g5) interfaceC0879f52).a(TAG2, "stop tracking");
                }
                this.f22919j.a(context, this.f22914e);
            }
        } catch (Exception e10) {
            InterfaceC0879f5 interfaceC0879f53 = this.f22916g;
            if (interfaceC0879f53 != null) {
                String TAG3 = this.f22917h;
                kotlin.jvm.internal.r.f(TAG3, "TAG");
                ((C0894g5) interfaceC0879f53).b(TAG3, "Exception in stopTrackingForImpression with message : " + e10.getMessage());
            }
            C1127w5 c1127w5 = C1127w5.f23075a;
            C0846d2 event = new C0846d2(e10);
            kotlin.jvm.internal.r.g(event, "event");
            C1127w5.f23078d.a(event);
        } finally {
            this.f22915f.getClass();
        }
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void a(View childView, FriendlyObstructionPurpose obstructionCode) {
        kotlin.jvm.internal.r.g(childView, "childView");
        kotlin.jvm.internal.r.g(obstructionCode, "obstructionCode");
        this.f22915f.getClass();
        kotlin.jvm.internal.r.g(childView, "childView");
        kotlin.jvm.internal.r.g(obstructionCode, "obstructionCode");
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void a(View childView) {
        kotlin.jvm.internal.r.g(childView, "childView");
        this.f22915f.getClass();
        kotlin.jvm.internal.r.g(childView, "childView");
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void a(HashMap hashMap) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22916g;
        if (interfaceC0879f5 != null) {
            String str = this.f22917h;
            StringBuilder a10 = AbstractC0940j6.a(str, "TAG", "start tracking impression with ");
            a10.append(hashMap != null ? Integer.valueOf(hashMap.size()) : null);
            a10.append(" friendlyViews");
            ((C0894g5) interfaceC0879f5).a(str, a10.toString());
        }
        try {
            try {
                View videoContainerView = this.f22739a.getVideoContainerView();
                M8 m82 = videoContainerView instanceof M8 ? (M8) videoContainerView : null;
                Context context = (Context) this.f22918i.get();
                AdConfig.ViewabilityConfig viewability = this.f22742d.getViewability();
                if (context != null && m82 != null && !this.f22914e.f22960t) {
                    L8 videoView = m82.getVideoView();
                    InterfaceC0879f5 interfaceC0879f52 = this.f22916g;
                    if (interfaceC0879f52 != null) {
                        String TAG = this.f22917h;
                        kotlin.jvm.internal.r.f(TAG, "TAG");
                        ((C0894g5) interfaceC0879f52).a(TAG, "start tracking");
                    }
                    this.f22919j.a(context, videoView, this.f22914e, viewability);
                    View b10 = this.f22915f.b();
                    Object tag = videoView.getTag();
                    C8 c82 = tag instanceof C8 ? (C8) tag : null;
                    if (c82 != null && b10 != null && a(c82)) {
                        InterfaceC0879f5 interfaceC0879f53 = this.f22916g;
                        if (interfaceC0879f53 != null) {
                            String TAG2 = this.f22917h;
                            kotlin.jvm.internal.r.f(TAG2, "TAG");
                            ((C0894g5) interfaceC0879f53).a(TAG2, "start tracking inline ad");
                        }
                        C1171z7 c1171z7 = this.f22919j;
                        A8 a82 = this.f22914e;
                        c1171z7.a(context, b10, a82, a82.f21307b0, viewability);
                    }
                }
            } catch (Exception e10) {
                InterfaceC0879f5 interfaceC0879f54 = this.f22916g;
                if (interfaceC0879f54 != null) {
                    String TAG3 = this.f22917h;
                    kotlin.jvm.internal.r.f(TAG3, "TAG");
                    ((C0894g5) interfaceC0879f54).b(TAG3, "Exception in startTrackingForImpression with message : " + e10.getMessage());
                }
                C1127w5 c1127w5 = C1127w5.f23075a;
                C0846d2 event = new C0846d2(e10);
                kotlin.jvm.internal.r.g(event, "event");
                C1127w5.f23078d.a(event);
            }
        } finally {
            this.f22915f.getClass();
        }
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void a(byte b10) {
        InterfaceC0879f5 interfaceC0879f5 = this.f22916g;
        if (interfaceC0879f5 != null) {
            String str = this.f22917h;
            ((C0894g5) interfaceC0879f5).a(str, AbstractC1144x8.a(str, "TAG", "Received event : ", b10));
        }
        this.f22915f.getClass();
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void a(Context context, byte b10) {
        C1037pd c1037pd;
        kotlin.jvm.internal.r.g(context, "context");
        InterfaceC0879f5 interfaceC0879f5 = this.f22916g;
        if (interfaceC0879f5 != null) {
            String str = this.f22917h;
            ((C0894g5) interfaceC0879f5).c(str, AbstractC1144x8.a(str, "TAG", "onActivityStateChanged state - ", b10));
        }
        try {
            try {
                if (b10 == 0) {
                    C1171z7 c1171z7 = this.f22919j;
                    c1171z7.getClass();
                    kotlin.jvm.internal.r.g(context, "context");
                    M4 m42 = (M4) c1171z7.f23165d.get(context);
                    if (m42 != null) {
                        kotlin.jvm.internal.r.f(m42.f21702d, "TAG");
                        for (Map.Entry entry : m42.f21699a.entrySet()) {
                            K4 k42 = (K4) entry.getValue();
                            m42.f21701c.a((View) entry.getKey(), k42.f21611a, k42.f21612b);
                        }
                        if (!m42.f21703e.hasMessages(0)) {
                            m42.f21703e.postDelayed(m42.f21704f, m42.f21705g);
                        }
                        m42.f21701c.f();
                    }
                } else if (b10 == 1) {
                    C1171z7 c1171z72 = this.f22919j;
                    c1171z72.getClass();
                    kotlin.jvm.internal.r.g(context, "context");
                    M4 m43 = (M4) c1171z72.f23165d.get(context);
                    if (m43 != null) {
                        kotlin.jvm.internal.r.f(m43.f21702d, "TAG");
                        m43.f21701c.a();
                        m43.f21703e.removeCallbacksAndMessages(null);
                        m43.f21700b.clear();
                    }
                } else if (b10 == 2) {
                    C1171z7 c1171z73 = this.f22919j;
                    c1171z73.getClass();
                    kotlin.jvm.internal.r.g(context, "context");
                    InterfaceC0879f5 interfaceC0879f52 = c1171z73.f23163b;
                    if (interfaceC0879f52 != null) {
                        String TAG = c1171z73.f23164c;
                        kotlin.jvm.internal.r.f(TAG, "TAG");
                        ((C0894g5) interfaceC0879f52).a(TAG, "Activity destroyed, removing impression tracker");
                    }
                    M4 m44 = (M4) c1171z73.f23165d.remove(context);
                    if (m44 != null) {
                        m44.f21699a.clear();
                        m44.f21700b.clear();
                        m44.f21701c.a();
                        m44.f21703e.removeMessages(0);
                        m44.f21701c.b();
                    }
                    if (context instanceof Activity) {
                        c1171z73.f23165d.isEmpty();
                    }
                } else {
                    InterfaceC0879f5 interfaceC0879f53 = this.f22916g;
                    if (interfaceC0879f53 != null) {
                        String TAG2 = this.f22917h;
                        kotlin.jvm.internal.r.f(TAG2, "TAG");
                        ((C0894g5) interfaceC0879f53).b(TAG2, "UnHandled sate ( " + ((int) b10) + " ) received in onActivityStateChanged()");
                    }
                }
                c1037pd = this.f22915f;
            } catch (Exception e10) {
                InterfaceC0879f5 interfaceC0879f54 = this.f22916g;
                if (interfaceC0879f54 != null) {
                    String TAG3 = this.f22917h;
                    kotlin.jvm.internal.r.f(TAG3, "TAG");
                    ((C0894g5) interfaceC0879f54).b(TAG3, "Exception in onActivityStateChanged with message : " + e10.getMessage());
                }
                C1127w5 c1127w5 = C1127w5.f23075a;
                C0846d2 event = new C0846d2(e10);
                kotlin.jvm.internal.r.g(event, "event");
                C1127w5.f23078d.a(event);
                c1037pd = this.f22915f;
            }
            c1037pd.getClass();
            kotlin.jvm.internal.r.g(context, "context");
        } catch (Throwable th2) {
            this.f22915f.getClass();
            kotlin.jvm.internal.r.g(context, "context");
            throw th2;
        }
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void a() {
        InterfaceC0879f5 interfaceC0879f5 = this.f22916g;
        if (interfaceC0879f5 != null) {
            String TAG = this.f22917h;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).a(TAG, "destroy");
        }
        Context context = (Context) this.f22918i.get();
        View b10 = this.f22915f.b();
        if (context != null && b10 != null) {
            this.f22919j.a(context, b10, this.f22914e);
        }
        super.a();
        this.f22918i.clear();
        this.f22915f.a();
    }

    public final boolean a(C8 c82) {
        Object obj = c82.f21404t.get("isFullScreen");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        return this.f22914e.f22941a == 0 && !(bool != null ? bool.booleanValue() : false);
    }
}
