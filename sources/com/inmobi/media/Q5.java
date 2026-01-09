package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import com.box.androidsdk.content.models.BoxEvent;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.TelemetryConfig;
import com.inmobi.media.Q5;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ScheduledExecutorService;
/* loaded from: classes4.dex */
public final class Q5 extends Q0 {
    public int M;
    public boolean N;
    public C0901gc O;
    public jk.a P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q5(Context context, Y adPlacement, E0 e02) {
        super(context, adPlacement, e02);
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(adPlacement, "adPlacement");
        this.O = new C0901gc();
        kotlin.jvm.internal.r.f("Q5", "TAG");
        adPlacement.l();
        a(context, adPlacement, e02);
        c("activity");
    }

    public static final void c(Q5 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.a(this$0.r());
    }

    public static final void d(Q5 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.b(this$0.r());
    }

    public static final /* synthetic */ String e() {
        return "Q5";
    }

    public final boolean D0() {
        if (f0()) {
            InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
            if (interfaceC0879f5 != null) {
                kotlin.jvm.internal.r.f("Q5", "TAG");
                ((C0894g5) interfaceC0879f5).a("Q5", "Some of the dependency libraries for Interstitial not found");
            }
            a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES), true, (short) 2007);
            return false;
        }
        E0 r10 = r();
        if (r10 == null) {
            return false;
        }
        byte Q = Q();
        if (Q == 1) {
            InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
            if (interfaceC0879f52 != null) {
                ((C0894g5) interfaceC0879f52).b("InMobiInterstitial", Mc.f21725n + I());
            }
            a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD), false, (short) 2008);
        } else if (Q == 7 || Q == 6) {
            InterfaceC0879f5 interfaceC0879f53 = this.f21876j;
            if (interfaceC0879f53 != null) {
                ((C0894g5) interfaceC0879f53).b("InMobiInterstitial", Mc.f21721j + I());
            }
            a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE), false, (short) 2010);
        } else if (Q == 2) {
            if (!kotlin.jvm.internal.r.b("html", E()) && !kotlin.jvm.internal.r.b("htmlUrl", E())) {
                e(r10);
            } else {
                InterfaceC0879f5 interfaceC0879f54 = this.f21876j;
                if (interfaceC0879f54 != null) {
                    ((C0894g5) interfaceC0879f54).b("InMobiInterstitial", Mc.f21725n + I());
                }
                a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD), false, (short) 2011);
            }
        } else {
            if (4 == Q()) {
                if (W()) {
                    g();
                } else {
                    InterfaceC0879f5 interfaceC0879f55 = this.f21876j;
                    if (interfaceC0879f55 != null) {
                        kotlin.jvm.internal.r.f("Q5", "TAG");
                        ((C0894g5) interfaceC0879f55).a("Q5", "An ad is ready with the ad unit. Signaling ad load success ...");
                    }
                    E0 r11 = r();
                    if (r11 == null) {
                        InterfaceC0879f5 interfaceC0879f56 = this.f21876j;
                        if (interfaceC0879f56 != null) {
                            ((C0894g5) interfaceC0879f56).b("InMobiInterstitial", "Listener was garbage collected. Unable to give callback");
                        }
                    } else {
                        e(r11);
                        f(r11);
                    }
                    return false;
                }
            }
            e0();
            return true;
        }
        return false;
    }

    public final boolean E0() {
        InterfaceC0879f5 interfaceC0879f5;
        C0903h m10 = m();
        if (m10 == null) {
            return false;
        }
        AdConfig j10 = j();
        kotlin.jvm.internal.r.d(j10);
        boolean a10 = m10.a(j10.getCacheConfig(q()).getTimeToLive());
        if (a10 && (interfaceC0879f5 = this.f21876j) != null) {
            kotlin.jvm.internal.r.f("Q5", "TAG");
            ((C0894g5) interfaceC0879f5).b("Q5", "Top ad has expired, failing show of ad.");
        }
        return !a10;
    }

    @Override // com.inmobi.media.Q0
    public Integer F() {
        AdConfig j10 = j();
        if (j10 != null) {
            return Integer.valueOf(j10.getMinimumRefreshInterval());
        }
        return null;
    }

    public final void F0() {
        InterfaceC1135x k10 = k();
        if (k10 == null) {
            return;
        }
        this.N = true;
        k10.e();
    }

    public final C0901gc G0() {
        return this.O;
    }

    public final boolean H0() {
        if (Q() == 4) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0057, code lost:
        r0 = D();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005b, code lost:
        if (r0 == null) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005d, code lost:
        r0.post(new af.u2(r6));
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:?, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:?, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void I0() {
        /*
            r6 = this;
            java.lang.String r0 = "Cannot handle markupType: "
            com.inmobi.media.f5 r1 = r6.f21876j
            java.lang.String r2 = "TAG"
            java.lang.String r3 = "Q5"
            if (r1 == 0) goto L14
            kotlin.jvm.internal.r.f(r3, r2)
            com.inmobi.media.g5 r1 = (com.inmobi.media.C0894g5) r1
            java.lang.String r4 = "renderAdPostInternetCheck"
            r1.a(r3, r4)
        L14:
            r6.k0()
            boolean r1 = r6.o0()     // Catch: java.lang.IllegalStateException -> L9a
            if (r1 == 0) goto L1e
            return
        L1e:
            com.inmobi.media.S0 r1 = r6.s()     // Catch: java.lang.IllegalStateException -> L9a
            r1.getClass()     // Catch: java.lang.IllegalStateException -> L9a
            long r4 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.IllegalStateException -> L9a
            r1.f21949g = r4     // Catch: java.lang.IllegalStateException -> L9a
            r6.d0()     // Catch: java.lang.IllegalStateException -> L9a
            java.lang.String r1 = r6.E()     // Catch: java.lang.IllegalStateException -> L9a
            int r4 = r1.hashCode()     // Catch: java.lang.IllegalStateException -> L9a
            r5 = -1084172778(0xffffffffbf60d616, float:-0.8782667)
            if (r4 == r5) goto L66
            r5 = 3213227(0x3107ab, float:4.50269E-39)
            if (r4 == r5) goto L4f
            r5 = 1236050372(0x49aca1c4, float:1414200.5)
            if (r4 == r5) goto L46
            goto L6e
        L46:
            java.lang.String r4 = "htmlUrl"
            boolean r1 = r1.equals(r4)     // Catch: java.lang.IllegalStateException -> L9a
            if (r1 != 0) goto L57
            goto L6e
        L4f:
            java.lang.String r4 = "html"
            boolean r1 = r1.equals(r4)     // Catch: java.lang.IllegalStateException -> L9a
            if (r1 == 0) goto L6e
        L57:
            android.os.Handler r0 = r6.D()     // Catch: java.lang.IllegalStateException -> L9a
            if (r0 == 0) goto Lb6
            af.u2 r1 = new af.u2     // Catch: java.lang.IllegalStateException -> L9a
            r1.<init>()     // Catch: java.lang.IllegalStateException -> L9a
            r0.post(r1)     // Catch: java.lang.IllegalStateException -> L9a
            goto Lb6
        L66:
            java.lang.String r4 = "inmobiJson"
            boolean r1 = r1.equals(r4)     // Catch: java.lang.IllegalStateException -> L9a
            if (r1 != 0) goto L8b
        L6e:
            com.inmobi.media.f5 r1 = r6.f21876j     // Catch: java.lang.IllegalStateException -> L9a
            if (r1 == 0) goto Lb6
            kotlin.jvm.internal.r.f(r3, r2)     // Catch: java.lang.IllegalStateException -> L9a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.IllegalStateException -> L9a
            r4.<init>(r0)     // Catch: java.lang.IllegalStateException -> L9a
            java.lang.String r0 = r6.E()     // Catch: java.lang.IllegalStateException -> L9a
            r4.append(r0)     // Catch: java.lang.IllegalStateException -> L9a
            java.lang.String r0 = r4.toString()     // Catch: java.lang.IllegalStateException -> L9a
            com.inmobi.media.g5 r1 = (com.inmobi.media.C0894g5) r1     // Catch: java.lang.IllegalStateException -> L9a
            r1.a(r3, r0)     // Catch: java.lang.IllegalStateException -> L9a
            goto Lb6
        L8b:
            com.inmobi.media.f5 r0 = r6.f21876j     // Catch: java.lang.IllegalStateException -> L9a
            if (r0 == 0) goto Lb6
            kotlin.jvm.internal.r.f(r3, r2)     // Catch: java.lang.IllegalStateException -> L9a
            java.lang.String r1 = "Waiting for Vast Processing"
            com.inmobi.media.g5 r0 = (com.inmobi.media.C0894g5) r0     // Catch: java.lang.IllegalStateException -> L9a
            r0.a(r3, r1)     // Catch: java.lang.IllegalStateException -> L9a
            goto Lb6
        L9a:
            r0 = move-exception
            com.inmobi.media.f5 r1 = r6.f21876j
            if (r1 == 0) goto La9
            kotlin.jvm.internal.r.f(r3, r2)
            com.inmobi.media.g5 r1 = (com.inmobi.media.C0894g5) r1
            java.lang.String r2 = "Exception while loading ad."
            r1.a(r3, r2, r0)
        La9:
            com.inmobi.ads.InMobiAdRequestStatus r0 = new com.inmobi.ads.InMobiAdRequestStatus
            com.inmobi.ads.InMobiAdRequestStatus$StatusCode r1 = com.inmobi.ads.InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR
            r0.<init>(r1)
            r1 = 1
            r2 = 2134(0x856, float:2.99E-42)
            r6.b(r0, r1, r2)
        Lb6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Q5.I0():void");
    }

    @Override // com.inmobi.media.Q0
    public final byte J() {
        return (byte) 1;
    }

    public boolean J0() {
        if (2 == Q()) {
            return true;
        }
        return false;
    }

    public final void K0() {
        C0903h m10;
        String str;
        short s10;
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            String e10 = Q0.e();
            kotlin.jvm.internal.r.f(e10, "<get-TAG>(...)");
            ((C0894g5) interfaceC0879f5).c(e10, "submitAdNotReady " + this);
        }
        C0901gc c0901gc = this.O;
        S0 s11 = s();
        if (this.A) {
            m10 = a(this.f21890x);
        } else {
            m10 = m();
        }
        Boolean bool = null;
        if (m10 != null) {
            str = m10.p();
        } else {
            str = null;
        }
        C1136x0 y10 = y();
        if (y10 != null) {
            bool = y10.o();
        }
        Boolean bool2 = bool;
        String E = E();
        byte Q = Q();
        V adNotReadyMetadata = new V(s11, str, bool2, E, Q);
        c0901gc.getClass();
        kotlin.jvm.internal.r.g(adNotReadyMetadata, "adNotReadyMetadata");
        HashMap hashMap = new HashMap();
        long j10 = s11.f21945c;
        ScheduledExecutorService scheduledExecutorService = Xc.f22080a;
        hashMap.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j10));
        if (Q == 0) {
            s10 = 2204;
        } else if (Q == 1) {
            s10 = 2205;
        } else if (Q == 2) {
            s10 = 2206;
        } else if (Q == 3) {
            s10 = 2207;
        } else if (Q == 6) {
            s10 = 2208;
        } else if (Q == 7) {
            s10 = 2209;
        } else if (Q == 8) {
            s10 = 2242;
        } else {
            s10 = 2210;
        }
        hashMap.put("errorCode", Short.valueOf(s10));
        if (E != null) {
            hashMap.put("markupType", E);
        }
        if (str != null) {
            hashMap.put("creativeType", "\"" + str + '\"');
        }
        if (bool2 != null) {
            hashMap.put("isRewarded", bool2);
        }
        String a10 = s11.a();
        if (a10.length() > 0) {
            hashMap.put("metadataBlob", a10);
        }
        hashMap.put("adType", s11.f21943a.q());
        hashMap.put("networkType", E3.q());
        hashMap.put("plId", Long.valueOf(s11.f21943a.I().l()));
        hashMap.put("isAdLoaded", Boolean.valueOf(c0901gc.f22501a));
        String m11 = s11.f21943a.I().m();
        if (m11 != null) {
            hashMap.put("plType", m11);
        }
        C0931ic c0931ic = C0931ic.f22580a;
        C0931ic.b("AdNotReady", hashMap, EnumC0991mc.f22736a);
    }

    public final void L0() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).a("InMobiInterstitial", "Successfully loaded Interstitial ad markup in the WebView for placement id: " + I());
        }
        i();
        r0();
    }

    @Override // com.inmobi.media.Q0, com.inmobi.media.Z
    public void a(int i10, Ya renderView) {
        kotlin.jvm.internal.r.g(renderView, "renderView");
    }

    public final short b(Context context) {
        int i10;
        try {
            InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
            if (interfaceC0879f5 != null) {
                kotlin.jvm.internal.r.f("Q5", "TAG");
                ((C0894g5) interfaceC0879f5).a("Q5", ">>> Starting InMobiAdActivity to display interstitial ad ...");
            }
            InterfaceC1135x container = k();
            if (container == null) {
                return (short) 2155;
            }
            if (kotlin.jvm.internal.r.b("unknown", container.getMarkupType())) {
                return (short) 2156;
            }
            SparseArray sparseArray = InMobiAdActivity.f21270k;
            kotlin.jvm.internal.r.g(container, "container");
            int hashCode = container.hashCode();
            InMobiAdActivity.f21270k.put(hashCode, container);
            Intent intent = new Intent(context, InMobiAdActivity.class);
            InterfaceC0879f5 obj = this.f21876j;
            if (obj != null) {
                String uuid = UUID.randomUUID().toString();
                kotlin.jvm.internal.r.f(uuid, "toString(...)");
                HashMap hashMap = S4.f21960a;
                String key = uuid.toString();
                kotlin.jvm.internal.r.g(key, "key");
                kotlin.jvm.internal.r.g(obj, "obj");
                S4.f21960a.put(key, new WeakReference(obj));
                intent.putExtra("loggerCacheKey", uuid);
            }
            intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_INDEX", hashCode);
            intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_TYPE", 102);
            String E = E();
            if (kotlin.jvm.internal.r.b(E, "html")) {
                i10 = 200;
            } else {
                i10 = kotlin.jvm.internal.r.b(E, "htmlUrl") ? 202 : 201;
            }
            intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_TYPE", i10);
            intent.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_IS_FULL_SCREEN", true);
            if (context == null) {
                return (short) 2157;
            }
            if (b0()) {
                if (C() == -1) {
                    a(System.currentTimeMillis());
                }
                if (z() > 0) {
                    intent.setFlags(603979776);
                }
            }
            Kb.f21625a.a(context, intent);
            return (short) 0;
        } catch (Exception e10) {
            InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
            if (interfaceC0879f52 != null) {
                ((C0894g5) interfaceC0879f52).b("InMobiInterstitial", "Cannot show ad; SDK encountered an unexpected error");
            }
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
            return (short) 2154;
        }
    }

    @Override // com.inmobi.media.Q0
    public void c0() {
        if (D0()) {
            super.c0();
        }
    }

    @Override // com.inmobi.media.Q0
    public void g() {
        super.g();
        this.P = null;
    }

    public final void h(E0 e02) {
        short b10 = b(t());
        if (e02 == null) {
            InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).b("InMobiInterstitial", "Listener was garbage collected.Unable to give callback");
            }
        } else if (b10 != 0) {
            a(true, b10);
        } else {
            e02.e();
        }
    }

    public final void i(E0 e02) {
        if (e02 == null) {
            InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
            if (interfaceC0879f5 != null) {
                ((C0894g5) interfaceC0879f5).b("InMobiInterstitial", "Listener was garbage collected. Unable to give callback");
            }
            a(true, (short) 2151);
            return;
        }
        jk.a aVar = this.P;
        if (aVar != null) {
            aVar.invoke();
        } else if (Q() == 8) {
            InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
            if (interfaceC0879f52 != null) {
                kotlin.jvm.internal.r.f("Q5", "TAG");
                ((C0894g5) interfaceC0879f52).b("Q5", "unload has been called on this ad. Dont show. ");
            }
            kotlin.jvm.internal.r.f("Q5", "TAG");
            I6.a((byte) 2, "Q5", "Failed to show Ad as creative has called unload() on the Ad");
            a(true, (short) 2239);
        } else if (!H0()) {
            I6.a((byte) 2, "InMobiInterstitial", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
            InterfaceC0879f5 interfaceC0879f53 = this.f21876j;
            if (interfaceC0879f53 != null) {
                kotlin.jvm.internal.r.f("Q5", "TAG");
                ((C0894g5) interfaceC0879f53).b("Q5", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
            }
            kotlin.jvm.internal.r.f("Q5", "TAG");
            I6.a((byte) 1, "Q5", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
            a(true, (short) 2152);
        } else {
            g(e02);
            d((byte) 6);
            if (!kotlin.jvm.internal.r.b("html", E()) && !kotlin.jvm.internal.r.b("htmlUrl", E())) {
                A v10 = v();
                int hashCode = hashCode();
                J5 j52 = new J5(this, e02);
                v10.getClass();
                A.a(hashCode, j52);
            } else if (W()) {
                b(e02, (short) 2153);
                InterfaceC1135x k10 = k();
                if (k10 != null) {
                    k10.b();
                }
            } else {
                h(e02);
            }
        }
    }

    public final void j(final E0 e02) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            i(e02);
        } else {
            ((P6) AbstractC0983m4.f22708d.getValue()).f21825a.post(new Runnable() { // from class: af.v2
                @Override // java.lang.Runnable
                public final void run() {
                    Q5.a(Q5.this, e02);
                }
            });
        }
    }

    @Override // com.inmobi.media.Q0
    public void j0() {
        if (p0()) {
            InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
            if (interfaceC0879f5 != null) {
                kotlin.jvm.internal.r.f("Q5", "TAG");
                ((C0894g5) interfaceC0879f5).a("Q5", "renderAd without internet check");
            }
            I0();
            return;
        }
        InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
        if (interfaceC0879f52 != null) {
            kotlin.jvm.internal.r.f("Q5", "TAG");
            ((C0894g5) interfaceC0879f52).a("Q5", "renderAd");
        }
        a(new O5(this), new P5(this));
    }

    @Override // com.inmobi.media.Q0
    public void k0() {
        super.k0();
        this.M = 0;
    }

    @Override // com.inmobi.media.Q0
    public void m(Ya ya2) {
        super.m(ya2);
        if (b0()) {
            int indexOf = this.f21873g.indexOf(ya2);
            if (indexOf < A()) {
                InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
                if (interfaceC0879f5 != null) {
                    kotlin.jvm.internal.r.f("Q5", "TAG");
                    ((C0894g5) interfaceC0879f5).a("Q5", "Ignoring loaded ad with index " + indexOf + " as current rendering index is " + A());
                    return;
                }
                return;
            }
            B().add(Integer.valueOf(indexOf));
            for (int i10 = 0; i10 < indexOf; i10++) {
                if (this.f21873g.get(i10) != null) {
                    return;
                }
            }
            if (Q() == 2) {
                InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
                if (interfaceC0879f52 != null) {
                    ((C0894g5) interfaceC0879f52).a("Q5", AbstractC1144x8.a("Q5", "TAG", "Providing success based on index ", indexOf));
                }
                b((byte) 1);
                h(indexOf);
                L0();
            }
        } else if (Q() == 2) {
            b((byte) 1);
            L0();
        }
    }

    @Override // com.inmobi.media.Q0
    public void o(Ya renderView) {
        kotlin.jvm.internal.r.g(renderView, "renderView");
        if (b0()) {
            if (!a(renderView)) {
                C0();
            }
        } else {
            C0();
        }
        super.o(renderView);
    }

    @Override // com.inmobi.media.Q0
    public String q() {
        return "int";
    }

    @Override // com.inmobi.media.Q0
    public void q0() {
        E0 r10 = r();
        if (r10 != null) {
            InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
            if (interfaceC0879f5 != null) {
                kotlin.jvm.internal.r.f("Q5", "TAG");
                ((C0894g5) interfaceC0879f5).a("Q5", "callback - onFetchSuccess");
            }
            e(r10);
            return;
        }
        b((short) 2188);
        InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
        if (interfaceC0879f52 != null) {
            kotlin.jvm.internal.r.f("Q5", "TAG");
            ((C0894g5) interfaceC0879f52).b("Q5", "listener is null");
        }
    }

    @Override // com.inmobi.media.Q0
    public void r0() {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            kotlin.jvm.internal.r.f("Q5", "TAG");
            ((C0894g5) interfaceC0879f5).d("Q5", "AdUnit " + this + " state - READY");
        }
        d((byte) 4);
        S0 s10 = s();
        s10.getClass();
        s10.f21951i = SystemClock.elapsedRealtime();
        u0();
        z0();
        this.O.f22501a = true;
        E0 r10 = r();
        if (r10 != null && r10.a()) {
            InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
            if (interfaceC0879f52 != null) {
                kotlin.jvm.internal.r.f("Q5", "TAG");
                ((C0894g5) interfaceC0879f52).a("Q5", "signaling Success");
            }
            f(r10);
        }
    }

    @Override // com.inmobi.media.Q0
    public Ya w() {
        Ya w10 = super.w();
        if (this.N && w10 != null) {
            w10.e();
        }
        return w10;
    }

    public static final void e(Q5 this$0) {
        LinkedList<C0903h> f10;
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.s0();
        if (this$0.b0()) {
            C1136x0 y10 = this$0.y();
            int size = (y10 == null || (f10 = y10.f()) == null) ? 0 : f10.size();
            for (int i10 = 1; i10 < size; i10++) {
                this$0.g(this$0.z() + 1);
                this$0.s0();
            }
        }
    }

    @Override // com.inmobi.media.Q0
    public void c(String monetizationContext) {
        kotlin.jvm.internal.r.g(monetizationContext, "monetizationContext");
        super.c("activity");
    }

    @Override // com.inmobi.media.AbstractC0810ab
    public synchronized void d(Ya renderView) {
        kotlin.jvm.internal.r.g(renderView, "renderView");
        super.d(renderView);
        Handler D = D();
        if (D != null) {
            D.post(new Runnable() { // from class: af.t2
                @Override // java.lang.Runnable
                public final void run() {
                    Q5.c(Q5.this);
                }
            });
        }
    }

    public final void a(C0901gc c0901gc) {
        kotlin.jvm.internal.r.g(c0901gc, "<set-?>");
        this.O = c0901gc;
    }

    @Override // com.inmobi.media.Q0
    public void a(byte[] bArr) {
        if (D0()) {
            super.a(bArr);
        }
    }

    public static final void a(Q5 this$0, E0 e02) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.i(e02);
    }

    @Override // com.inmobi.media.AbstractC0810ab
    public synchronized void e(Ya renderView) {
        kotlin.jvm.internal.r.g(renderView, "renderView");
        super.e(renderView);
        Handler D = D();
        if (D != null) {
            D.post(new Runnable() { // from class: af.s2
                @Override // java.lang.Runnable
                public final void run() {
                    Q5.d(Q5.this);
                }
            });
        }
    }

    public static final void a(final Q5 this$0, Ya renderView, Context context) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(renderView, "$renderView");
        final int indexOf = this$0.f21873g.indexOf(renderView);
        ArrayList list = this$0.f21873g;
        kotlin.jvm.internal.r.g(list, "list");
        if (indexOf < 0 || indexOf >= list.size()) {
            return;
        }
        short b10 = this$0.b(context);
        if (b10 != 0) {
            this$0.f(indexOf);
        }
        this$0.b(indexOf, b10 == 0);
        Handler D = this$0.D();
        if (D != null) {
            D.post(new Runnable() { // from class: af.q2
                @Override // java.lang.Runnable
                public final void run() {
                    Q5.a(Q5.this, indexOf);
                }
            });
        }
    }

    @Override // com.inmobi.media.Q0, com.inmobi.media.Z
    public void a(Ya renderView, Context context) {
        kotlin.jvm.internal.r.g(renderView, "renderView");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            String e10 = Q0.e();
            kotlin.jvm.internal.r.f(e10, "<get-TAG>(...)");
            ((C0894g5) interfaceC0879f5).c(e10, "closeCurrentPodAd " + this);
        }
        if (b0()) {
            Integer higher = B().higher(Integer.valueOf(this.f21873g.indexOf(renderView)));
            if (higher != null) {
                a(higher.intValue(), renderView, context);
            } else {
                b();
            }
        }
    }

    @Override // com.inmobi.media.Q0
    public void a(E0 e02) {
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            StringBuilder a10 = AbstractC0940j6.a("Q5", "TAG", "handleAdScreenDismissed ");
            a10.append((int) Q());
            ((C0894g5) interfaceC0879f5).c("Q5", a10.toString());
        }
        if (Q() == 7) {
            int i10 = this.M - 1;
            this.M = i10;
            if (i10 == 1) {
                d((byte) 6);
                InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
                if (interfaceC0879f52 != null) {
                    kotlin.jvm.internal.r.f("Q5", "TAG");
                    ((C0894g5) interfaceC0879f52).d("Q5", "AdUnit " + this + " state - RENDERED");
                }
            }
        } else if (Q() == 6 || Q() == 8) {
            this.M--;
            InterfaceC0879f5 interfaceC0879f53 = this.f21876j;
            if (interfaceC0879f53 != null) {
                ((C0894g5) interfaceC0879f53).a("InMobiInterstitial", "Interstitial ad dismissed for placement id: " + I());
            }
            if (e02 != null) {
                e02.b();
                return;
            }
            InterfaceC0879f5 interfaceC0879f54 = this.f21876j;
            if (interfaceC0879f54 != null) {
                ((C0894g5) interfaceC0879f54).c("InMobiInterstitial", "Listener was garbage collected. Unable to give callback");
            }
        }
    }

    @Override // com.inmobi.media.Q0
    public void b(E0 e02) {
        if (Q() == 6) {
            int i10 = this.M + 1;
            this.M = i10;
            if (i10 == 1) {
                InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
                if (interfaceC0879f5 != null) {
                    ((C0894g5) interfaceC0879f5).a("InMobiInterstitial", "Successfully displayed Interstitial for placement id: " + I());
                }
                if (e02 != null) {
                    b((byte) 4);
                    d(e02);
                    return;
                }
                return;
            }
            d((byte) 7);
        } else if (Q() == 7) {
            this.M++;
        }
    }

    @Override // com.inmobi.media.Q0
    public void a(boolean z10, InMobiAdRequestStatus status) {
        String placementType;
        kotlin.jvm.internal.r.g(status, "status");
        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
        if (interfaceC0879f5 != null) {
            kotlin.jvm.internal.r.f("Q5", "TAG");
            ((C0894g5) interfaceC0879f5).c("Q5", "onDidParseAfterFetch - parsingResult - " + z10);
        }
        super.a(z10, status);
        if (Q() == 2) {
            InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
            if (interfaceC0879f52 != null) {
                ((C0894g5) interfaceC0879f52).a("InMobiInterstitial", "Interstitial ad successfully fetched for placement id: " + I());
            }
            if (kotlin.jvm.internal.r.b(E(), "inmobiJson") && (placementType = I().m()) != null) {
                B6 b62 = Ea.f21467a;
                InterfaceC0879f5 interfaceC0879f53 = this.f21876j;
                kotlin.jvm.internal.r.g("intNative", "logType");
                kotlin.jvm.internal.r.g(placementType, "placementType");
                TelemetryConfig.LoggingConfig loggingConfig = Ea.f21470d.getLoggingConfig();
                if (interfaceC0879f53 != null) {
                    B6 logLevel = Ea.a("intNative", placementType, loggingConfig);
                    double b10 = Ea.b("intNative", placementType, loggingConfig);
                    C0864e5 config = new C0864e5(logLevel, b10);
                    kotlin.jvm.internal.r.g(config, "config");
                    Objects.toString(config);
                    Ca ca2 = ((C0894g5) interfaceC0879f53).f22484a;
                    if (ca2 != null) {
                        kotlin.jvm.internal.r.g(config, "config");
                        Objects.toString(config);
                        Objects.toString(ca2.f21368i);
                        if (!ca2.f21368i.get()) {
                            D6 d62 = ca2.f21364e;
                            d62.getClass();
                            kotlin.jvm.internal.r.g(logLevel, "logLevel");
                            d62.f21384a = logLevel;
                            ca2.f21365f.f21503a = b10;
                        }
                    }
                }
            }
            q0();
        }
    }

    public final void b(E0 e02, short s10) {
        a(true, s10);
        d((byte) 0);
    }

    @Override // com.inmobi.media.Q0, com.inmobi.media.Z
    public void b() {
        if (b0()) {
            InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
            if (interfaceC0879f5 != null) {
                kotlin.jvm.internal.r.f("Q5", "TAG");
                ((C0894g5) interfaceC0879f5).a("Q5", "Closing the ad as closeAll is called");
            }
            Handler D = D();
            if (D != null) {
                D.post(new Runnable() { // from class: af.w2
                    @Override // java.lang.Runnable
                    public final void run() {
                        Q5.b(Q5.this);
                    }
                });
            }
        }
    }

    public static final void b(Q5 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        InterfaceC0879f5 interfaceC0879f5 = this$0.f21876j;
        if (interfaceC0879f5 != null) {
            kotlin.jvm.internal.r.f("Q0", "TAG");
            ((C0894g5) interfaceC0879f5).a("Q0", "clearAdPods " + this$0);
        }
        if (this$0.A) {
            this$0.h();
            this$0.f21873g.clear();
            this$0.f21889w = 0;
            this$0.f21890x = 0;
            this$0.f21892z.clear();
        }
        InterfaceC0879f5 interfaceC0879f52 = this$0.f21876j;
        if (interfaceC0879f52 != null) {
            ((C0894g5) interfaceC0879f52).c("InMobiInterstitial", "Interstitial ad dismissed for placement id: " + this$0.I());
        }
        if (this$0.r() != null) {
            E0 r10 = this$0.r();
            if (r10 != null) {
                r10.b();
                return;
            }
            return;
        }
        InterfaceC0879f5 interfaceC0879f53 = this$0.f21876j;
        if (interfaceC0879f53 != null) {
            ((C0894g5) interfaceC0879f53).c("InMobiInterstitial", "Listener was garbage collected. Unable to give callback");
        }
    }

    @Override // com.inmobi.media.Q0, com.inmobi.media.InterfaceC0932id
    public void a(C0903h ad2, boolean z10, short s10) {
        kotlin.jvm.internal.r.g(ad2, "ad");
        if (!z10) {
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, s10);
            return;
        }
        try {
            super.a(ad2, z10, s10);
        } catch (IllegalStateException e10) {
            InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
            if (interfaceC0879f5 != null) {
                StringBuilder a10 = AbstractC0940j6.a("Q5", "TAG", "Exception while onVastProcessCompleted : ");
                a10.append(e10.getMessage());
                ((C0894g5) interfaceC0879f5).b("Q5", a10.toString());
            }
        }
        C0903h m10 = m();
        if (m10 == null) {
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 55);
        } else if (m10.G()) {
            b(true);
            V();
        } else {
            a(m10);
        }
    }

    @Override // com.inmobi.media.Q0
    public void a(Y placement, boolean z10) {
        kotlin.jvm.internal.r.g(placement, "placement");
        super.a(placement, z10);
        if (!z10) {
            if (kotlin.jvm.internal.r.b(I(), placement)) {
                if (2 == Q() || 4 == Q()) {
                    d((byte) 0);
                    InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
                    if (interfaceC0879f5 != null) {
                        kotlin.jvm.internal.r.f("Q5", "TAG");
                        ((C0894g5) interfaceC0879f5).d("Q5", "AdUnit " + this + " state - CREATED");
                    }
                    b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_NO_LONGER_AVAILABLE), false, (short) 0);
                }
            }
        } else if (kotlin.jvm.internal.r.b(I(), placement) && 2 == Q()) {
            InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
            if (interfaceC0879f52 != null) {
                kotlin.jvm.internal.r.f("Q5", "TAG");
                ((C0894g5) interfaceC0879f52).a("Q5", "Asset are ready now");
            }
            if (a0()) {
                c(true);
                f();
                return;
            }
            r0();
        }
    }

    @Override // com.inmobi.media.Q0
    public void a(Ya ya2, short s10) {
        super.a(ya2, s10);
        if (b0()) {
            int indexOf = this.f21873g.indexOf(ya2);
            boolean z10 = false;
            Q0.a(this, indexOf, false, 2, null);
            int size = this.f21873g.size();
            boolean z11 = true;
            boolean z12 = true;
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    z10 = z11;
                    i10 = -1;
                    break;
                }
                if (i10 != indexOf && this.f21873g.get(i10) != null) {
                    if (B().contains(Integer.valueOf(i10))) {
                        break;
                    }
                    z11 = false;
                    z12 = false;
                }
                i10++;
            }
            if (i10 != -1) {
                if (z12 && Q() == 2) {
                    b((byte) 1);
                    h(i10);
                    InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
                    if (interfaceC0879f5 != null) {
                        StringBuilder a10 = AbstractC0940j6.a("Q5", "TAG", "Providing success based on currIndex ");
                        a10.append(A());
                        a10.append(" as ");
                        a10.append(indexOf);
                        a10.append(" failed");
                        ((C0894g5) interfaceC0879f5).a("Q5", a10.toString());
                    }
                    L0();
                }
            } else if (z10 && Q() == 2) {
                InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
                if (interfaceC0879f52 != null) {
                    ((C0894g5) interfaceC0879f52).a("InMobiInterstitial", "Failed to load the Interstitial markup in the WebView for placement id: " + I());
                }
                b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, s10);
            }
        } else if (Q() == 2) {
            InterfaceC0879f5 interfaceC0879f53 = this.f21876j;
            if (interfaceC0879f53 != null) {
                ((C0894g5) interfaceC0879f53).a("InMobiInterstitial", "Failed to load the Interstitial markup in the WebView for placement id: " + I());
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, s10);
        }
    }

    @Override // com.inmobi.media.Q0, com.inmobi.media.Z
    public void a(int i10, final Ya renderView, final Context context) {
        Ya ya2;
        kotlin.jvm.internal.r.g(renderView, "renderView");
        if (!b0()) {
            InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
            if (interfaceC0879f5 != null) {
                kotlin.jvm.internal.r.f("Q5", "TAG");
                ((C0894g5) interfaceC0879f5).a("Q5", "Cannot show an pod ad as isPod is not set.");
            }
        } else if (B().contains(Integer.valueOf(i10)) && i10 > this.f21873g.indexOf(renderView) && i10 < this.f21873g.size() && this.f21873g.get(i10) != null && ((ya2 = (Ya) this.f21873g.get(i10)) == null || ya2.f22146m0)) {
            if (context == null) {
                context = t();
            }
            super.a(i10, renderView, context);
            Handler D = D();
            if (D != null) {
                D.post(new Runnable() { // from class: af.r2
                    @Override // java.lang.Runnable
                    public final void run() {
                        Q5.a(Q5.this, renderView, context);
                    }
                });
            }
        } else {
            InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
            if (interfaceC0879f52 != null) {
                kotlin.jvm.internal.r.f("Q5", "TAG");
                ((C0894g5) interfaceC0879f52).a("Q5", "Cannot show an pod ad with invalid index passed");
            }
            b(this.f21873g.indexOf(renderView), false);
        }
    }

    public static final void a(Q5 this$0, int i10) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.a(i10, false);
    }

    @Override // com.inmobi.media.Q0, com.inmobi.media.Z
    public boolean a(Ya renderView) {
        kotlin.jvm.internal.r.g(renderView, "renderView");
        if (b0()) {
            return B().higher(Integer.valueOf(this.f21873g.indexOf(renderView))) != null;
        }
        return false;
    }

    @Override // com.inmobi.media.Q0, com.inmobi.media.InterfaceC1134wc
    public void a(byte b10) {
        if (b10 == 1) {
            if (b0()) {
                if (Q() == 2) {
                    if (B().isEmpty()) {
                        InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
                        if (interfaceC0879f5 != null) {
                            kotlin.jvm.internal.r.f("Q5", "TAG");
                            ((C0894g5) interfaceC0879f5).b("Q5", "RenderView time out, none of the ad provided success");
                        }
                        h();
                        b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 2139);
                        return;
                    }
                    b((byte) 1);
                    InterfaceC0879f5 interfaceC0879f52 = this.f21876j;
                    if (interfaceC0879f52 != null) {
                        StringBuilder a10 = AbstractC0940j6.a("Q5", "TAG", "RenderView time out, providing success based on ");
                        a10.append(B().first());
                        ((C0894g5) interfaceC0879f52).a("Q5", a10.toString());
                    }
                    Integer first = B().first();
                    kotlin.jvm.internal.r.f(first, "first(...)");
                    h(first.intValue());
                    L0();
                    int size = this.f21873g.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        if (!B().contains(Integer.valueOf(i10))) {
                            Q0.a(this, i10, false, 2, null);
                        }
                    }
                    return;
                }
                h();
                return;
            }
            super.a(b10);
            return;
        }
        super.a(b10);
    }

    @Override // com.inmobi.media.Q0, com.inmobi.media.AbstractC0810ab
    public void a(Ya renderView, boolean z10) {
        kotlin.jvm.internal.r.g(renderView, "renderView");
        super.a(renderView, z10);
        byte Q = Q();
        if (Q == 4) {
            this.P = new N5(this, z10 ? (short) 2220 : (short) 2219);
        } else if (Q != 6) {
            if (Q == 7) {
                short s10 = z10 ? (short) 2224 : (short) 2223;
                I6.a((byte) 2, "InMobiInterstitial", "RenderProcess of the WebView has crashed. Please create another adUnit");
                InterfaceC0879f5 interfaceC0879f5 = this.f21876j;
                if (interfaceC0879f5 != null) {
                    kotlin.jvm.internal.r.f("Q5", "TAG");
                    ((C0894g5) interfaceC0879f5).b("Q5", "RenderProcess of the WebView has crashed. Please create another adUnit");
                }
                renderView.a(z10, s10);
                Activity fullScreenActivity = renderView.getFullScreenActivity();
                if (fullScreenActivity != null) {
                    InterfaceC0879f5 interfaceC0879f52 = renderView.f22137i;
                    if (interfaceC0879f52 != null) {
                        String TAG = Ya.P0;
                        kotlin.jvm.internal.r.f(TAG, "TAG");
                        ((C0894g5) interfaceC0879f52).c(TAG, "fullScreenActivity is not null and finishing");
                    }
                    fullScreenActivity.finish();
                }
                a(r());
            }
        } else {
            short s11 = z10 ? (short) 2222 : (short) 2221;
            I6.a((byte) 2, "InMobiInterstitial", "RenderProcess of the WebView has crashed. Please create another adUnit");
            InterfaceC0879f5 interfaceC0879f53 = this.f21876j;
            if (interfaceC0879f53 != null) {
                kotlin.jvm.internal.r.f("Q5", "TAG");
                ((C0894g5) interfaceC0879f53).b("Q5", "RenderProcess of the WebView has crashed. Please create another adUnit");
            }
            Activity fullScreenActivity2 = renderView.getFullScreenActivity();
            if (fullScreenActivity2 != null) {
                InterfaceC0879f5 interfaceC0879f54 = renderView.f22137i;
                if (interfaceC0879f54 != null) {
                    String TAG2 = Ya.P0;
                    kotlin.jvm.internal.r.f(TAG2, "TAG");
                    ((C0894g5) interfaceC0879f54).c(TAG2, "fullScreenActivity is not null and finishing");
                }
                fullScreenActivity2.finish();
            }
            if (this.M == 0) {
                a(true, s11);
                return;
            }
            renderView.a(z10, s11);
            a(r());
        }
    }
}
