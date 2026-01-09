package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.media.C1116v8;
import com.ironsource.b9;
import com.ironsource.ou;
import org.json.JSONObject;
/* renamed from: com.inmobi.media.v8  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1116v8 extends Mc {

    /* renamed from: o  reason: collision with root package name */
    private final String f23051o;

    /* renamed from: p  reason: collision with root package name */
    private final String f23052p;

    /* renamed from: q  reason: collision with root package name */
    private C7 f23053q;

    public C1116v8(PublisherCallbacks callbacks) {
        kotlin.jvm.internal.r.g(callbacks, "callbacks");
        this.f23051o = "InMobi";
        this.f23052p = C1116v8.class.getSimpleName();
        b(callbacks);
    }

    public static /* synthetic */ void a(C1116v8 c1116v8, Y9 y92, Context context, boolean z10, String str, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        if ((i10 & 8) != 0) {
            str = "native";
        }
        c1116v8.a(y92, context, z10, str);
    }

    public final String D() {
        InterfaceC1135x k10;
        P7 p72;
        O7 o72;
        N7 n72;
        C7 c72 = this.f23053q;
        if (c72 == null || (k10 = c72.k()) == null) {
            return null;
        }
        Object dataModel = k10.getDataModel();
        if (dataModel instanceof P7) {
            p72 = (P7) dataModel;
        } else {
            p72 = null;
        }
        if (p72 == null || (o72 = p72.f21842p) == null || (n72 = o72.f21788b) == null) {
            return null;
        }
        return n72.f21756a;
    }

    public final JSONObject E() {
        InterfaceC1135x k10;
        P7 p72;
        O7 o72;
        C7 c72 = this.f23053q;
        if (c72 == null || (k10 = c72.k()) == null) {
            return null;
        }
        Object dataModel = k10.getDataModel();
        if (dataModel instanceof P7) {
            p72 = (P7) dataModel;
        } else {
            p72 = null;
        }
        if (p72 == null || (o72 = p72.f21842p) == null) {
            return null;
        }
        return o72.f21787a;
    }

    public final boolean F() {
        C7 c72 = this.f23053q;
        if (c72 != null && c72.Q() == 4) {
            return true;
        }
        return false;
    }

    public final boolean G() {
        InterfaceC1135x k10;
        P7 p72;
        O7 o72;
        N7 n72;
        C7 c72 = this.f23053q;
        if (c72 != null && (k10 = c72.k()) != null) {
            Object dataModel = k10.getDataModel();
            if (dataModel instanceof P7) {
                p72 = (P7) dataModel;
            } else {
                p72 = null;
            }
            if (p72 != null && (o72 = p72.f21842p) != null && (n72 = o72.f21788b) != null) {
                return n72.f21762g;
            }
        }
        return false;
    }

    public boolean H() {
        if (this.f23053q != null) {
            return true;
        }
        return false;
    }

    public final Boolean I() {
        C7 c72 = this.f23053q;
        if (c72 != null) {
            return Boolean.valueOf(c72.k() instanceof A8);
        }
        return null;
    }

    public final void J() {
        C7 c72;
        if (kotlin.jvm.internal.r.b(u(), Boolean.FALSE)) {
            InterfaceC0879f5 p10 = p();
            if (p10 != null) {
                ((C0894g5) p10).b(this.f23051o, "Cannot call load() API after calling load(byte[])");
                return;
            }
            return;
        }
        a(Boolean.TRUE);
        C7 c73 = this.f23053q;
        if (c73 != null && a(this.f23051o, String.valueOf(c73.I()), l()) && (c72 = this.f23053q) != null && c72.e((byte) 1)) {
            InterfaceC0879f5 p11 = p();
            if (p11 != null) {
                String TAG = this.f23052p;
                kotlin.jvm.internal.r.f(TAG, "TAG");
                ((C0894g5) p11).a(TAG, "internal load timer started");
            }
            a((byte) 1);
            C7 c74 = this.f23053q;
            if (c74 != null) {
                c74.c0();
            }
        }
    }

    public final void K() {
        C1087t7 c1087t7;
        InterfaceC0879f5 p10 = p();
        if (p10 != null) {
            String TAG = this.f23052p;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) p10).a(TAG, "pause called");
        }
        C7 c72 = this.f23053q;
        if (c72 != null) {
            InterfaceC0879f5 interfaceC0879f5 = c72.f21876j;
            if (interfaceC0879f5 != null) {
                kotlin.jvm.internal.r.f("C7", "TAG");
                ((C0894g5) interfaceC0879f5).c("C7", b9.h.f23647t0);
            }
            if (c72.Q() == 4 && !(c72.t() instanceof Activity)) {
                InterfaceC1135x k10 = c72.k();
                if (k10 instanceof C1087t7) {
                    c1087t7 = (C1087t7) k10;
                } else {
                    c1087t7 = null;
                }
                if (c1087t7 != null) {
                    c1087t7.l();
                }
            }
        }
    }

    public final void L() {
        C1087t7 c1087t7;
        P7 p72;
        D7 d72;
        InterfaceC0879f5 p10 = p();
        if (p10 != null) {
            String TAG = this.f23052p;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) p10).c(TAG, "reportAdClickAndOpenLandingPage");
        }
        C7 c72 = this.f23053q;
        if (c72 != null) {
            InterfaceC0879f5 interfaceC0879f5 = c72.f21876j;
            if (interfaceC0879f5 != null) {
                kotlin.jvm.internal.r.f("C7", "TAG");
                ((C0894g5) interfaceC0879f5).c("C7", "reportAdClickAndOpenLandingPage");
            }
            InterfaceC1135x k10 = c72.k();
            if (k10 != null) {
                if (k10 instanceof C1087t7) {
                    c1087t7 = (C1087t7) k10;
                } else {
                    c1087t7 = null;
                }
                if (c1087t7 != null) {
                    p72 = c1087t7.f22942b;
                } else {
                    p72 = null;
                }
                if (p72 instanceof P7) {
                    O7 o72 = p72.f21842p;
                    if (o72 != null) {
                        d72 = o72.f21789c;
                    } else {
                        d72 = null;
                    }
                    if (d72 != null) {
                        InterfaceC0879f5 interfaceC0879f52 = c72.f21876j;
                        if (interfaceC0879f52 != null) {
                            kotlin.jvm.internal.r.f("C7", "TAG");
                            ((C0894g5) interfaceC0879f52).a("C7", "reporting ad click and opening landing page");
                        }
                        c1087t7.a((View) null, d72);
                        c1087t7.a(d72, true);
                        return;
                    }
                    return;
                }
                return;
            }
            InterfaceC0879f5 interfaceC0879f53 = c72.f21876j;
            if (interfaceC0879f53 != null) {
                kotlin.jvm.internal.r.f("C7", "TAG");
                ((C0894g5) interfaceC0879f53).b("C7", "container is null. ignoring");
            }
        }
    }

    public final void M() {
        C1087t7 c1087t7;
        AbstractC0977ld abstractC0977ld;
        InterfaceC0879f5 p10 = p();
        if (p10 != null) {
            String TAG = this.f23052p;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) p10).a(TAG, "resume called");
        }
        C7 c72 = this.f23053q;
        if (c72 != null) {
            InterfaceC0879f5 interfaceC0879f5 = c72.f21876j;
            if (interfaceC0879f5 != null) {
                kotlin.jvm.internal.r.f("C7", "TAG");
                ((C0894g5) interfaceC0879f5).c("C7", b9.h.f23649u0);
            }
            if (c72.Q() == 4 && !(c72.t() instanceof Activity)) {
                InterfaceC1135x k10 = c72.k();
                if (k10 instanceof C1087t7) {
                    c1087t7 = (C1087t7) k10;
                } else {
                    c1087t7 = null;
                }
                if (c1087t7 != null) {
                    InterfaceC0879f5 interfaceC0879f52 = c1087t7.f22950j;
                    if (interfaceC0879f52 != null) {
                        String TAG2 = c1087t7.f22953m;
                        kotlin.jvm.internal.r.f(TAG2, "TAG");
                        ((C0894g5) interfaceC0879f52).c(TAG2, b9.h.f23649u0);
                    }
                    c1087t7.f22961u = false;
                    C1088t8 a10 = C1087t7.a(c1087t7.g());
                    if (a10 != null) {
                        a10.c();
                    }
                    c1087t7.p();
                    Context d10 = c1087t7.d();
                    if (d10 != null && (abstractC0977ld = c1087t7.f22956p) != null) {
                        abstractC0977ld.a(d10, (byte) 0);
                    }
                }
            }
        }
    }

    public final void N() {
        InterfaceC0879f5 p10 = p();
        if (p10 != null) {
            String TAG = this.f23052p;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) p10).c(TAG, "takeAction");
        }
        C7 c72 = this.f23053q;
        if (c72 != null) {
            C1087t7 G = c72.G();
            if (G != null) {
                InterfaceC0879f5 interfaceC0879f5 = G.f22950j;
                if (interfaceC0879f5 != null) {
                    String TAG2 = G.f22953m;
                    kotlin.jvm.internal.r.f(TAG2, "TAG");
                    ((C0894g5) interfaceC0879f5).c(TAG2, "takeAction");
                }
                D7 d72 = G.E;
                String str = G.F;
                Intent intent = G.G;
                Context context = (Context) G.f22964x.get();
                if (d72 != null && str != null) {
                    G.a(d72, d72.f21391g, str, null);
                    return;
                } else if (intent != null && context != null) {
                    Kb.f21625a.a(context, intent);
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        InterfaceC0879f5 p11 = p();
        if (p11 != null) {
            String TAG3 = this.f23052p;
            kotlin.jvm.internal.r.f(TAG3, "TAG");
            ((C0894g5) p11).b(TAG3, "InMobiNative is not initialized. Ignoring takeAction");
        }
    }

    @Override // com.inmobi.media.Mc, com.inmobi.media.E0
    public void b(final AdMetaInfo info) {
        kotlin.jvm.internal.r.g(info, "info");
        InterfaceC0879f5 p10 = p();
        if (p10 != null) {
            String TAG = this.f23052p;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) p10).c(TAG, "onAdFetchSuccess");
        }
        d(info);
        InMobiAdRequestStatus inMobiAdRequestStatus = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR);
        C7 c72 = this.f23053q;
        if (c72 == null) {
            InterfaceC0879f5 p11 = p();
            if (p11 != null) {
                String TAG2 = this.f23052p;
                kotlin.jvm.internal.r.f(TAG2, "TAG");
                ((C0894g5) p11).b(TAG2, "adunit is null. load failed.");
            }
            a((Q0) null, inMobiAdRequestStatus);
        } else if (c72.m() == null) {
            InterfaceC0879f5 p12 = p();
            if (p12 != null) {
                String TAG3 = this.f23052p;
                kotlin.jvm.internal.r.f(TAG3, "TAG");
                ((C0894g5) p12).b(TAG3, "adObject is null. load failed");
            }
            a((Q0) null, inMobiAdRequestStatus);
        } else {
            super.b(info);
            s().post(new Runnable() { // from class: af.g7
                @Override // java.lang.Runnable
                public final void run() {
                    C1116v8.a(C1116v8.this, info);
                }
            });
            if (F()) {
                return;
            }
            InterfaceC0879f5 p13 = p();
            if (p13 != null) {
                String TAG4 = this.f23052p;
                kotlin.jvm.internal.r.f(TAG4, "TAG");
                ((C0894g5) p13).a(TAG4, "ad is ready. start ad render");
            }
            C7 c73 = this.f23053q;
            if (c73 != null) {
                c73.j0();
            }
        }
    }

    @Override // com.inmobi.media.Mc, com.inmobi.media.E0
    public void c(final AdMetaInfo info) {
        kotlin.jvm.internal.r.g(info, "info");
        InterfaceC0879f5 p10 = p();
        if (p10 != null) {
            String TAG = this.f23052p;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) p10).b(TAG, "onAdLoadSucceeded");
        }
        super.c(info);
        a((byte) 2);
        InterfaceC0879f5 p11 = p();
        if (p11 != null) {
            String TAG2 = this.f23052p;
            kotlin.jvm.internal.r.f(TAG2, "TAG");
            ((C0894g5) p11).d(TAG2, "AdManager state - LOADED");
        }
        s().post(new Runnable() { // from class: af.l7
            @Override // java.lang.Runnable
            public final void run() {
                C1116v8.b(C1116v8.this, info);
            }
        });
    }

    @Override // com.inmobi.media.E0
    public void d() {
        InterfaceC0879f5 p10 = p();
        if (p10 != null) {
            String TAG = this.f23052p;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) p10).b(TAG, ou.f26552e);
        }
        InterfaceC0879f5 p11 = p();
        if (p11 != null) {
            ((C0894g5) p11).a();
        }
    }

    @Override // com.inmobi.media.E0
    public void f() {
        s().post(new Runnable() { // from class: af.k7
            @Override // java.lang.Runnable
            public final void run() {
                C1116v8.b(C1116v8.this);
            }
        });
    }

    @Override // com.inmobi.media.E0
    public void i() {
        s().post(new Runnable() { // from class: af.i7
            @Override // java.lang.Runnable
            public final void run() {
                C1116v8.c(C1116v8.this);
            }
        });
    }

    @Override // com.inmobi.media.Mc
    public Q0 j() {
        return this.f23053q;
    }

    public final String A() {
        InterfaceC1135x k10;
        O7 o72;
        N7 n72;
        C7 c72 = this.f23053q;
        if (c72 == null || (k10 = c72.k()) == null) {
            return null;
        }
        Object dataModel = k10.getDataModel();
        P7 p72 = dataModel instanceof P7 ? (P7) dataModel : null;
        if (p72 == null || (o72 = p72.f21842p) == null || (n72 = o72.f21788b) == null) {
            return null;
        }
        return n72.f21758c;
    }

    public final String B() {
        InterfaceC1135x k10;
        O7 o72;
        N7 n72;
        C7 c72 = this.f23053q;
        if (c72 == null || (k10 = c72.k()) == null) {
            return null;
        }
        Object dataModel = k10.getDataModel();
        P7 p72 = dataModel instanceof P7 ? (P7) dataModel : null;
        if (p72 == null || (o72 = p72.f21842p) == null || (n72 = o72.f21788b) == null) {
            return null;
        }
        return n72.f21761f;
    }

    public final float C() {
        InterfaceC1135x k10;
        O7 o72;
        N7 n72;
        C7 c72 = this.f23053q;
        if (c72 != null && (k10 = c72.k()) != null) {
            Object dataModel = k10.getDataModel();
            P7 p72 = dataModel instanceof P7 ? (P7) dataModel : null;
            if (p72 != null && (o72 = p72.f21842p) != null && (n72 = o72.f21788b) != null) {
                return n72.f21760e;
            }
        }
        return 0.0f;
    }

    public final void a(Y9 pubSettings, Context context, boolean z10, String logType) {
        C7 c72;
        kotlin.jvm.internal.r.g(pubSettings, "pubSettings");
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(logType, "logType");
        C7 c73 = this.f23053q;
        if (c73 == null) {
            W a10 = new W("native").a(pubSettings.f22116a);
            kotlin.jvm.internal.r.g(context, "context");
            this.f23053q = new C7(context, a10.d(context instanceof Activity ? "activity" : "others").c(pubSettings.f22117b).a(pubSettings.f22118c).a(pubSettings.f22119d).e(pubSettings.f22120e).b(pubSettings.f22121f).a(), this);
        } else {
            c73.a(context);
            C7 c74 = this.f23053q;
            if (c74 != null) {
                kotlin.jvm.internal.r.g(context, "context");
                c74.c(context instanceof Activity ? "activity" : "others");
            }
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
            if (p11 != null && (c72 = this.f23053q) != null) {
                c72.a(p11);
            }
            InterfaceC0879f5 p12 = p();
            if (p12 != null) {
                String TAG = this.f23052p;
                kotlin.jvm.internal.r.f(TAG, "TAG");
                ((C0894g5) p12).a(TAG, "adding mNativeAdUnit to referenceTracker");
            }
            C7 c75 = this.f23053q;
            kotlin.jvm.internal.r.d(c75);
            Ea.a(c75, p());
        }
        InterfaceC0879f5 p13 = p();
        if (p13 != null) {
            String TAG2 = this.f23052p;
            kotlin.jvm.internal.r.f(TAG2, "TAG");
            ((C0894g5) p13).a(TAG2, "load called");
        }
        C7 c76 = this.f23053q;
        if (c76 != null) {
            c76.a(pubSettings.f22118c);
        }
    }

    public final void x() {
        InterfaceC0879f5 p10 = p();
        if (p10 != null) {
            String TAG = this.f23052p;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) p10).a(TAG, "destroy called");
        }
        C7 c72 = this.f23053q;
        if (c72 != null) {
            c72.D0();
        }
        this.f23053q = null;
        InterfaceC0879f5 p11 = p();
        if (p11 != null) {
            ((C0894g5) p11).a();
        }
    }

    public final String y() {
        InterfaceC1135x k10;
        O7 o72;
        N7 n72;
        C7 c72 = this.f23053q;
        if (c72 == null || (k10 = c72.k()) == null) {
            return null;
        }
        Object dataModel = k10.getDataModel();
        P7 p72 = dataModel instanceof P7 ? (P7) dataModel : null;
        if (p72 == null || (o72 = p72.f21842p) == null || (n72 = o72.f21788b) == null) {
            return null;
        }
        return n72.f21759d;
    }

    public final String z() {
        InterfaceC1135x k10;
        O7 o72;
        N7 n72;
        C7 c72 = this.f23053q;
        if (c72 == null || (k10 = c72.k()) == null) {
            return null;
        }
        Object dataModel = k10.getDataModel();
        P7 p72 = dataModel instanceof P7 ? (P7) dataModel : null;
        if (p72 == null || (o72 = p72.f21842p) == null || (n72 = o72.f21788b) == null) {
            return null;
        }
        return n72.f21757b;
    }

    @Override // com.inmobi.media.E0
    public void c() {
        s().post(new Runnable() { // from class: af.j7
            @Override // java.lang.Runnable
            public final void run() {
                C1116v8.a(C1116v8.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(C1116v8 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        InterfaceC0879f5 p10 = this$0.p();
        if (p10 != null) {
            String TAG = this$0.f23052p;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) p10).a(TAG, "callback - onVideoSkipped");
        }
        PublisherCallbacks l10 = this$0.l();
        if (l10 != null) {
            l10.onVideoSkipped();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(C1116v8 this$0, AdMetaInfo info) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(info, "$info");
        InterfaceC0879f5 p10 = this$0.p();
        if (p10 != null) {
            String TAG = this$0.f23052p;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) p10).a(TAG, "callback - onAdLoadSucceeded");
        }
        PublisherCallbacks l10 = this$0.l();
        if (l10 != null) {
            l10.onAdLoadSucceeded(info);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(C1116v8 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        InterfaceC0879f5 p10 = this$0.p();
        if (p10 != null) {
            String TAG = this$0.f23052p;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) p10).a(TAG, "callback - onVideoCompleted");
        }
        PublisherCallbacks l10 = this$0.l();
        if (l10 != null) {
            l10.onVideoCompleted();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(C1116v8 this$0, AdMetaInfo info) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(info, "$info");
        InterfaceC0879f5 p10 = this$0.p();
        if (p10 != null) {
            String TAG = this$0.f23052p;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) p10).a(TAG, "callback - onAdFetchSuccessful");
        }
        PublisherCallbacks l10 = this$0.l();
        if (l10 != null) {
            l10.onAdFetchSuccessful(info);
        }
    }

    public final void a(Y9 pubSettings, Context context) {
        kotlin.jvm.internal.r.g(pubSettings, "pubSettings");
        kotlin.jvm.internal.r.g(context, "context");
        if (this.f23053q == null) {
            a(this, pubSettings, context, false, null, 8, null);
        }
        InterfaceC0879f5 p10 = p();
        if (p10 != null) {
            String TAG = this.f23052p;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) p10).c(TAG, "showOnLockScreen");
        }
        C7 c72 = this.f23053q;
        if (c72 != null) {
            c72.N = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(C1116v8 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        InterfaceC0879f5 p10 = this$0.p();
        if (p10 != null) {
            String TAG = this$0.f23052p;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) p10).a(TAG, "callback - onAdImpressed");
        }
        PublisherCallbacks l10 = this$0.l();
        if (l10 != null) {
            l10.onAdImpressed();
        }
    }

    @Override // com.inmobi.media.E0
    public void a(final boolean z10) {
        s().post(new Runnable() { // from class: af.h7
            @Override // java.lang.Runnable
            public final void run() {
                C1116v8.a(C1116v8.this, z10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(C1116v8 this$0, boolean z10) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        InterfaceC0879f5 p10 = this$0.p();
        if (p10 != null) {
            String TAG = this$0.f23052p;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) p10).a(TAG, "callback -onAudioStateChanged - " + z10);
        }
        PublisherCallbacks l10 = this$0.l();
        if (l10 != null) {
            l10.onAudioStateChanged(z10);
        }
    }
}
