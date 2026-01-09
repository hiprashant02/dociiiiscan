package com.inmobi.media;

import android.content.Context;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.WatermarkData;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.media.S5;
/* loaded from: classes4.dex */
public final class S5 extends Mc {

    /* renamed from: o */
    private Q5 f21961o;

    /* renamed from: p */
    private boolean f21962p;

    public static final void b(S5 this$0, AdMetaInfo info) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(info, "$info");
        InterfaceC0879f5 p10 = this$0.p();
        if (p10 != null) {
            ((C0894g5) p10).a("InterstitialUnifiedAdManager", "callback - onAdLoadSucceeded");
        }
        PublisherCallbacks l10 = this$0.l();
        if (l10 != null) {
            l10.onAdLoadSucceeded(info);
        }
    }

    public static final void c(S5 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        InterfaceC0879f5 p10 = this$0.p();
        if (p10 != null) {
            ((C0894g5) p10).a("InterstitialUnifiedAdManager", "callback - onAdDisplayFailed");
        }
        PublisherCallbacks l10 = this$0.l();
        if (l10 != null) {
            l10.onAdDisplayFailed();
        }
        InterfaceC0879f5 p11 = this$0.p();
        if (p11 != null) {
            ((C0894g5) p11).a();
        }
        this$0.y();
    }

    private final void e(final AdMetaInfo adMetaInfo) {
        InterfaceC0879f5 p10 = p();
        if (p10 != null) {
            ((C0894g5) p10).c("InterstitialUnifiedAdManager", "onLoadSuccess");
        }
        super.c(adMetaInfo);
        InterfaceC0879f5 p11 = p();
        if (p11 != null) {
            ((C0894g5) p11).d("InterstitialUnifiedAdManager", "AdManager state - LOADED");
        }
        a((byte) 2);
        s().post(new Runnable() { // from class: af.b3
            @Override // java.lang.Runnable
            public final void run() {
                S5.b(S5.this, adMetaInfo);
            }
        });
    }

    public boolean C() {
        if (this.f21961o != null) {
            return true;
        }
        return false;
    }

    public final void D() {
        C0903h c0903h;
        Q0 j10;
        InterfaceC0879f5 p10 = p();
        if (p10 != null) {
            ((C0894g5) p10).a("InterstitialUnifiedAdManager", "render");
        }
        Q5 q52 = this.f21961o;
        if (q52 != null) {
            if (q52.H0() && n() != null) {
                InterfaceC0879f5 p11 = p();
                if (p11 != null) {
                    ((C0894g5) p11).c("InterstitialUnifiedAdManager", "already in ready state");
                }
                AdMetaInfo n10 = n();
                kotlin.jvm.internal.r.d(n10);
                e(n10);
                return;
            } else if (this.f21962p) {
                InterfaceC0879f5 p12 = p();
                if (p12 != null) {
                    ((C0894g5) p12).b("InMobi", Mc.f21722k);
                }
                I6.a((byte) 1, "InMobi", Mc.f21722k);
                b(this.f21961o, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                Q5 q53 = this.f21961o;
                if (q53 != null) {
                    q53.b((short) 2128);
                    return;
                }
                return;
            } else {
                Q5 q54 = this.f21961o;
                Y y10 = null;
                if (q54 != null) {
                    c0903h = q54.m();
                } else {
                    c0903h = null;
                }
                Q5 q55 = this.f21961o;
                if (q55 != null) {
                    y10 = q55.I();
                }
                boolean a10 = a("InMobi", String.valueOf(y10));
                if (c0903h == null) {
                    InterfaceC0879f5 p13 = p();
                    if (p13 != null) {
                        ((C0894g5) p13).b("InterstitialUnifiedAdManager", "ad is null. failure");
                    }
                    b(this.f21961o, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                    Q5 q56 = this.f21961o;
                    if (q56 != null) {
                        q56.a((short) 2166);
                    }
                }
                if (n() == null) {
                    InterfaceC0879f5 p14 = p();
                    if (p14 != null) {
                        ((C0894g5) p14).b("InterstitialUnifiedAdManager", "ad meta info is null. failure");
                    }
                    b(this.f21961o, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                    Q5 q57 = this.f21961o;
                    if (q57 != null) {
                        q57.a((short) 2167);
                    }
                }
                if (c0903h != null && a10) {
                    if (v() && (j10 = j()) != null) {
                        j10.e((byte) 1);
                    }
                    InterfaceC0879f5 p15 = p();
                    if (p15 != null) {
                        ((C0894g5) p15).d("InterstitialUnifiedAdManager", "AdManager state - LOADING_INTO_VIEW");
                    }
                    a((byte) 8);
                    Q5 q58 = this.f21961o;
                    if (q58 != null) {
                        q58.j0();
                        return;
                    }
                    return;
                }
                return;
            }
        }
        throw new IllegalStateException(Mc.f21724m);
    }

    public final void E() {
        Q5 q52;
        C0901gc G0;
        Q5 q53 = this.f21961o;
        if ((q53 == null || (G0 = q53.G0()) == null || !G0.f22502b) && (q52 = this.f21961o) != null) {
            q52.K0();
        }
    }

    public final void F() {
        C0901gc c0901gc;
        InterfaceC0879f5 p10 = p();
        if (p10 != null) {
            ((C0894g5) p10).a("InterstitialUnifiedAdManager", com.ironsource.m5.f25288v);
        }
        Q5 q52 = this.f21961o;
        if (q52 != null) {
            c0901gc = q52.G0();
        } else {
            c0901gc = null;
        }
        if (c0901gc != null) {
            c0901gc.f22502b = true;
        }
        Q5 q53 = this.f21961o;
        if (q53 != null) {
            q53.w0();
        }
        if (x()) {
            if (!C1084t4.f22928a.a()) {
                if (this.f21961o != null) {
                    a(true, (short) 2141);
                    return;
                }
                return;
            }
            Q5 q54 = this.f21961o;
            if (q54 != null && q54.e((byte) 4)) {
                this.f21962p = true;
                Q5 q55 = this.f21961o;
                if (q55 != null) {
                    q55.j(this);
                }
            }
        }
    }

    public final void a(Q5 q52) {
        this.f21961o = q52;
    }

    @Override // com.inmobi.media.E0
    public void d() {
        s().post(new Runnable() { // from class: af.a3
            @Override // java.lang.Runnable
            public final void run() {
                S5.b(S5.this);
            }
        });
        InterfaceC0879f5 p10 = p();
        if (p10 != null) {
            ((C0894g5) p10).d("InterstitialUnifiedAdManager", "AdManager state - DISPLAY_FAILED");
        }
        a((byte) 6);
        Q5 q52 = this.f21961o;
        if (q52 != null) {
            q52.g();
        }
        InterfaceC0879f5 p11 = p();
        if (p11 != null) {
            ((C0894g5) p11).a();
        }
    }

    @Override // com.inmobi.media.E0
    public void g() {
        InterfaceC0879f5 p10 = p();
        if (p10 != null) {
            ((C0894g5) p10).a("InterstitialUnifiedAdManager", "showTimeOut");
        }
        Q0 j10 = j();
        if (j10 != null) {
            if (j10.Q() != 6 && j10.Q() != 7) {
                a(true, (short) 2159);
            } else {
                j10.a(this);
            }
        }
    }

    @Override // com.inmobi.media.Mc
    public Q0 j() {
        return this.f21961o;
    }

    public static /* synthetic */ void A() {
    }

    private final void a(boolean z10, short s10) {
        Q5 q52;
        InterfaceC0879f5 p10 = p();
        if (p10 != null) {
            ((C0894g5) p10).c("InterstitialUnifiedAdManager", "onShowFailure");
        }
        if (s10 != 0 && (q52 = this.f21961o) != null) {
            q52.c(s10);
        }
        s().post(new Runnable() { // from class: af.d3
            @Override // java.lang.Runnable
            public final void run() {
                S5.c(S5.this);
            }
        });
        if (z10) {
            InterfaceC0879f5 p11 = p();
            if (p11 != null) {
                ((C0894g5) p11).d("InterstitialUnifiedAdManager", "AdManager state - FAILED");
            }
            a((byte) 6);
            Q5 q53 = this.f21961o;
            if (q53 != null) {
                q53.g();
            }
        }
        InterfaceC0879f5 p12 = p();
        if (p12 != null) {
            ((C0894g5) p12).a();
        }
    }

    private final boolean x() {
        byte q10 = q();
        if (q10 == 1) {
            InterfaceC0879f5 p10 = p();
            if (p10 != null) {
                ((C0894g5) p10).b("InMobi", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
            }
            I6.a((byte) 1, "InMobi", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
            a(false, (short) 2147);
            return false;
        } else if (q10 == 7) {
            I6.a((byte) 1, "InMobi", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
            InterfaceC0879f5 p11 = p();
            if (p11 != null) {
                ((C0894g5) p11).b("InMobi", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
            }
            a(false, (short) 2168);
            return false;
        } else if (q10 == 5) {
            if (this.f21961o != null) {
                StringBuilder sb2 = new StringBuilder(Mc.f21721j);
                Q5 q52 = this.f21961o;
                sb2.append(q52 != null ? q52.I() : null);
                I6.a((byte) 1, "InMobi", sb2.toString());
                InterfaceC0879f5 p12 = p();
                if (p12 != null) {
                    StringBuilder sb3 = new StringBuilder(Mc.f21721j);
                    Q5 q53 = this.f21961o;
                    sb3.append(q53 != null ? q53.I() : null);
                    ((C0894g5) p12).b("InMobi", sb3.toString());
                }
                a(false, (short) 2148);
                return false;
            }
            return false;
        } else if (this.f21962p) {
            Q5 q54 = this.f21961o;
            if (q54 != null) {
                q54.c((short) 2149);
            }
            I6.a((byte) 1, "InMobi", Mc.f21722k);
            InterfaceC0879f5 p13 = p();
            if (p13 != null) {
                ((C0894g5) p13).b("InMobi", Mc.f21722k);
            }
            return false;
        } else {
            return true;
        }
    }

    private final void y() {
        Q5 q52 = this.f21961o;
        if (q52 != null) {
            q52.b((byte) 4);
        }
    }

    public final boolean B() {
        Q5 q52 = this.f21961o;
        if (q52 != null && 2 == q()) {
            return q52.H0();
        }
        return false;
    }

    public final Q5 z() {
        return this.f21961o;
    }

    @Override // com.inmobi.media.Mc, com.inmobi.media.E0
    public void b(final AdMetaInfo info) {
        kotlin.jvm.internal.r.g(info, "info");
        InterfaceC0879f5 p10 = p();
        if (p10 != null) {
            ((C0894g5) p10).c("InterstitialUnifiedAdManager", "onAdFetchSuccess");
        }
        d(info);
        if (this.f21961o == null) {
            InterfaceC0879f5 p11 = p();
            if (p11 != null) {
                ((C0894g5) p11).b("InterstitialUnifiedAdManager", "onAdFetchSuccess - adUnit is null - fail");
            }
            a((Q0) null, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            a((short) 2190);
            return;
        }
        super.b(info);
        s().post(new Runnable() { // from class: af.c3
            @Override // java.lang.Runnable
            public final void run() {
                S5.a(S5.this, info);
            }
        });
    }

    @Override // com.inmobi.media.Mc, com.inmobi.media.E0
    public void c(AdMetaInfo info) {
        kotlin.jvm.internal.r.g(info, "info");
        InterfaceC0879f5 p10 = p();
        if (p10 != null) {
            ((C0894g5) p10).c("InterstitialUnifiedAdManager", "onAdLoadSucceeded");
        }
        if (this.f21961o == null) {
            InterfaceC0879f5 p11 = p();
            if (p11 != null) {
                ((C0894g5) p11).b("InterstitialUnifiedAdManager", "adUnit is null");
            }
            c(null, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            return;
        }
        e(info);
    }

    public static /* synthetic */ void a(S5 s52, Y9 y92, Context context, boolean z10, String str, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        if ((i10 & 8) != 0) {
            str = "intHtml";
        }
        s52.a(y92, context, z10, str);
    }

    public final void a(Y9 pubSettings, Context context, boolean z10, String logType) {
        Q5 q52;
        Q5 q53;
        kotlin.jvm.internal.r.g(pubSettings, "pubSettings");
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(logType, "logType");
        if (this.f21961o == null) {
            this.f21961o = new Q5(context, new W("int").a(pubSettings.f22116a).c(pubSettings.f22117b).a(pubSettings.f22118c).e(pubSettings.f22120e).b(pubSettings.f22121f).a(), this);
        }
        if (z10) {
            w();
        }
        String str = pubSettings.f22120e;
        if (str != null) {
            InterfaceC0879f5 p10 = p();
            if (p10 != null) {
                ((C0894g5) p10).a();
            }
            a(Ea.a(logType, str, false));
            InterfaceC0879f5 p11 = p();
            if (p11 != null) {
                ((C0894g5) p11).a("InterstitialUnifiedAdManager", "Ad Unit initialised");
            }
            InterfaceC0879f5 p12 = p();
            if (p12 != null && (q53 = this.f21961o) != null) {
                q53.a(p12);
            }
            InterfaceC0879f5 p13 = p();
            if (p13 != null) {
                ((C0894g5) p13).a("InterstitialUnifiedAdManager", "adding interstitialAdUnit in referenceTracker");
            }
            Q5 q54 = this.f21961o;
            kotlin.jvm.internal.r.d(q54);
            Ea.a(q54, p());
        }
        Q5 q55 = this.f21961o;
        if (q55 != null) {
            q55.a(context);
        }
        Q5 q56 = this.f21961o;
        if (q56 != null) {
            q56.a(pubSettings.f22118c);
        }
        Q5 q57 = this.f21961o;
        if (q57 != null) {
            q57.c("activity");
        }
        if (pubSettings.f22119d && (q52 = this.f21961o) != null) {
            q52.F0();
        }
        WatermarkData t10 = t();
        if (t10 != null) {
            Q5 q58 = this.f21961o;
            if (q58 != null) {
                q58.a(t10);
            }
            InterfaceC0879f5 p14 = p();
            if (p14 != null) {
                ((C0894g5) p14).c("InterstitialUnifiedAdManager", "setting up watermark");
            }
        }
    }

    public final void c(PublisherCallbacks callbacks) {
        Q5 q52;
        kotlin.jvm.internal.r.g(callbacks, "callbacks");
        if (l() == null) {
            b(callbacks);
        }
        if (kotlin.jvm.internal.r.b(u(), Boolean.FALSE)) {
            Q5 q53 = this.f21961o;
            if (q53 != null) {
                q53.a((short) 2006);
            }
            callbacks.onAdLoadFailed(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD));
            InterfaceC0879f5 p10 = p();
            if (p10 != null) {
                ((C0894g5) p10).b("InMobi", "Cannot call load() API after calling load(byte[])");
            }
            I6.a((byte) 1, "InMobi", "Cannot call load() API after calling load(byte[])");
        } else if (this.f21962p) {
            Q5 q54 = this.f21961o;
            if (q54 != null) {
                q54.a((short) 2004);
            }
            callbacks.onAdLoadFailed(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            InterfaceC0879f5 p11 = p();
            if (p11 != null) {
                ((C0894g5) p11).b("InMobi", Mc.f21722k);
            }
            I6.a((byte) 1, "InMobi", Mc.f21722k);
        } else {
            a(Boolean.TRUE);
            Q5 q55 = this.f21961o;
            if (q55 == null || !a("InMobi", String.valueOf(q55.I()), callbacks) || (q52 = this.f21961o) == null || !q52.e(o())) {
                return;
            }
            a((byte) 1);
            InterfaceC0879f5 p12 = p();
            if (p12 != null) {
                StringBuilder sb2 = new StringBuilder("Fetching an Interstitial ad for placement id: ");
                Q5 q56 = this.f21961o;
                sb2.append(q56 != null ? q56.I() : null);
                ((C0894g5) p12).c("InterstitialUnifiedAdManager", sb2.toString());
            }
            StringBuilder sb3 = new StringBuilder("Fetching an Interstitial ad for placement id: ");
            Q5 q57 = this.f21961o;
            sb3.append(q57 != null ? q57.I() : null);
            I6.a((byte) 2, "InterstitialUnifiedAdManager", sb3.toString());
            Q5 q58 = this.f21961o;
            if (q58 != null) {
                q58.g(this);
            }
            Q5 q59 = this.f21961o;
            if (q59 != null) {
                q59.c0();
            }
        }
    }

    public static final void b(S5 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        InterfaceC0879f5 p10 = this$0.p();
        if (p10 != null) {
            ((C0894g5) p10).a("InterstitialUnifiedAdManager", "callback - onAdDisplayFailed");
        }
        PublisherCallbacks l10 = this$0.l();
        if (l10 != null) {
            l10.onAdDisplayFailed();
        }
        this$0.y();
    }

    @Override // com.inmobi.media.Mc, com.inmobi.media.E0
    public void b() {
        s().post(new Runnable() { // from class: af.z2
            @Override // java.lang.Runnable
            public final void run() {
                S5.a(S5.this);
            }
        });
        InterfaceC0879f5 p10 = p();
        if (p10 != null) {
            ((C0894g5) p10).d("InterstitialUnifiedAdManager", "AdManager state - CREATED");
        }
        a((byte) 0);
        a((Boolean) null);
        Q5 q52 = this.f21961o;
        if (q52 != null) {
            q52.g();
        }
        InterfaceC0879f5 p11 = p();
        if (p11 != null) {
            ((C0894g5) p11).a();
        }
    }

    private final void c(Q0 q02, InMobiAdRequestStatus inMobiAdRequestStatus) {
        byte q10 = q();
        if (q10 == 8 || q10 == 1) {
            b(q02, inMobiAdRequestStatus);
        } else if (q10 == 2) {
            I6.a((byte) 1, "InMobi", "Unable to Show Ad, canShowAd Failed");
            InterfaceC0879f5 p10 = p();
            if (p10 != null) {
                ((C0894g5) p10).b("InMobi", "Unable to Show Ad, canShowAd Failed");
            }
            a(true, (short) 0);
        } else if (q10 == 5) {
            I6.a((byte) 1, "InMobi", "Ad will be dismissed, Internal error");
            InterfaceC0879f5 p11 = p();
            if (p11 != null) {
                ((C0894g5) p11).b("InMobi", "Ad will be dismissed, Internal error");
            }
            y();
            b();
        } else {
            I6.a((byte) 1, "InMobi", "Invalid state passed in fireErrorScenarioCallback");
            InterfaceC0879f5 p12 = p();
            if (p12 != null) {
                ((C0894g5) p12).b("InMobi", "Invalid state passed in fireErrorScenarioCallback");
            }
        }
    }

    public static final void a(S5 this$0, AdMetaInfo info) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(info, "$info");
        InterfaceC0879f5 p10 = this$0.p();
        if (p10 != null) {
            ((C0894g5) p10).a("InterstitialUnifiedAdManager", "callback - onAdFetchSuccessful");
        }
        PublisherCallbacks l10 = this$0.l();
        if (l10 != null) {
            l10.onAdFetchSuccessful(info);
        }
    }

    public static final void a(S5 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        InterfaceC0879f5 p10 = this$0.p();
        if (p10 != null) {
            ((C0894g5) p10).a("InterstitialUnifiedAdManager", "callback - onAdDismissed");
        }
        PublisherCallbacks l10 = this$0.l();
        if (l10 != null) {
            l10.onAdDismissed();
        }
    }

    @Override // com.inmobi.media.Mc, com.inmobi.media.E0
    public void a(AdMetaInfo info) {
        kotlin.jvm.internal.r.g(info, "info");
        super.a(info);
        Q0 j10 = j();
        if (j10 != null) {
            j10.x0();
        }
        this.f21962p = false;
    }

    @Override // com.inmobi.media.Mc
    public void a(WatermarkData watermarkData) {
        kotlin.jvm.internal.r.g(watermarkData, "watermarkData");
        super.a(watermarkData);
        Q5 q52 = this.f21961o;
        if (q52 != null) {
            q52.a(watermarkData);
        }
    }
}
