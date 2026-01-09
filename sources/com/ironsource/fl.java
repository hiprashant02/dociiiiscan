package com.ironsource;

import com.ironsource.aq;
import com.ironsource.mediationsdk.model.InterstitialPlacement;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.t;
import com.ironsource.td;
import com.unity3d.mediation.LevelPlay;
import com.unity3d.mediation.LevelPlayAdSize;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
/* loaded from: classes4.dex */
public final class fl extends lr {

    /* loaded from: classes4.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f24371a;

        static {
            int[] iArr = new int[LevelPlay.AdFormat.values().length];
            try {
                iArr[LevelPlay.AdFormat.REWARDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LevelPlay.AdFormat.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LevelPlay.AdFormat.BANNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LevelPlay.AdFormat.NATIVE_AD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f24371a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fl(lr sdkConfig) {
        super(sdkConfig);
        kotlin.jvm.internal.r.g(sdkConfig, "sdkConfig");
    }

    private final boolean d(LevelPlay.AdFormat adFormat, String str) {
        boolean z10;
        xp xpVar;
        Boolean a10;
        t.d b10;
        Map<String, t.d> a11;
        t.d dVar;
        if (adFormat == LevelPlay.AdFormat.REWARDED) {
            z10 = true;
        } else {
            z10 = false;
        }
        t tVar = g().a().a().get(adFormat);
        xp xpVar2 = null;
        if (tVar != null && (a11 = tVar.a()) != null && (dVar = a11.get(str)) != null) {
            xpVar = dVar.g();
        } else {
            xpVar = null;
        }
        if (xpVar != null) {
            a10 = xpVar.a();
            if (a10 == null) {
                return z10;
            }
        } else {
            if (tVar != null && (b10 = tVar.b()) != null) {
                xpVar2 = b10.g();
            }
            if (xpVar2 == null || (a10 = xpVar2.a()) == null) {
                return z10;
            }
        }
        return a10.booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ironsource.i7.b a(java.lang.String r8) {
        /*
            r7 = this;
            java.lang.String r0 = "adUnitId"
            kotlin.jvm.internal.r.g(r8, r0)
            com.ironsource.tr r0 = r7.g()
            com.ironsource.t8 r0 = r0.a()
            com.ironsource.t6 r0 = r0.c()
            java.util.Map r1 = r0.a()
            java.lang.Object r1 = r1.get(r8)
            com.ironsource.t6$b r1 = (com.ironsource.t6.b) r1
            if (r1 == 0) goto L1e
            goto L22
        L1e:
            com.ironsource.t6$b r1 = r0.b()
        L22:
            int r1 = r1.b()
            java.util.Map r2 = r0.a()
            java.lang.Object r2 = r2.get(r8)
            com.ironsource.t6$b r2 = (com.ironsource.t6.b) r2
            if (r2 == 0) goto L33
            goto L37
        L33:
            com.ironsource.t6$b r2 = r0.b()
        L37:
            boolean r2 = r2.d()
            java.util.Map r3 = r0.a()
            java.lang.Object r8 = r3.get(r8)
            com.ironsource.t6$b r8 = (com.ironsource.t6.b) r8
            if (r8 == 0) goto L4e
            java.lang.Boolean r8 = r8.e()
            if (r8 == 0) goto L4e
            goto L58
        L4e:
            com.ironsource.t6$b r8 = r0.b()
            java.lang.Boolean r8 = r8.e()
            if (r8 == 0) goto L5d
        L58:
            boolean r8 = r8.booleanValue()
            goto L85
        L5d:
            com.ironsource.tr r8 = r7.g()
            com.ironsource.t8 r8 = r8.a()
            com.ironsource.z3 r8 = r8.b()
            com.ironsource.x3 r8 = r8.a()
            java.util.Map r8 = r8.a()
            com.unity3d.mediation.LevelPlay$AdFormat r0 = com.unity3d.mediation.LevelPlay.AdFormat.BANNER
            java.lang.Object r8 = r8.get(r0)
            com.ironsource.q r8 = (com.ironsource.q) r8
            if (r8 == 0) goto L80
            java.lang.Boolean r8 = r8.a()
            goto L81
        L80:
            r8 = 0
        L81:
            if (r8 == 0) goto L84
            goto L58
        L84:
            r8 = 0
        L85:
            if (r8 == 0) goto L8a
            com.ironsource.i7$c r8 = com.ironsource.i7.c.TIMED_SHOW
            goto L8c
        L8a:
            com.ironsource.i7$c r8 = com.ironsource.i7.c.TIMED_LOAD
        L8c:
            com.ironsource.i7$b r0 = new com.ironsource.i7$b
            long r3 = (long) r1
            r5 = 1000(0x3e8, double:4.94E-321)
            long r3 = r3 * r5
            r0.<init>(r8, r3, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.fl.a(java.lang.String):com.ironsource.i7$b");
    }

    public final long b(LevelPlay.AdFormat adFormat) {
        t.d b10;
        Long d10;
        kotlin.jvm.internal.r.g(adFormat, "adFormat");
        t tVar = g().a().a().get(adFormat);
        long longValue = (tVar == null || (b10 = tVar.b()) == null || (d10 = b10.d()) == null) ? 60L : d10.longValue();
        return longValue > 0 ? TimeUnit.MINUTES.toMillis(longValue) : longValue;
    }

    public final jq c(wl tools) {
        kotlin.jvm.internal.r.g(tools, "tools");
        t tVar = g().a().a().get(LevelPlay.AdFormat.REWARDED);
        return new jq(tools, tVar != null ? tVar.a() : null, tVar != null ? tVar.c() : null);
    }

    public final List<LevelPlayAdSize> h() {
        int t10;
        List<String> a10 = g().a().c().b().a();
        t10 = yj.s.t(a10, 10);
        ArrayList arrayList = new ArrayList(t10);
        for (String str : a10) {
            arrayList.add(LevelPlayAdSize.Companion.createAdSize$mediationsdk_release(str));
        }
        return arrayList;
    }

    public final float i() {
        return g().a().c().b().c();
    }

    public final boolean j() {
        g1 a10 = d().c().a();
        if (a10 != null && a10.a()) {
            return true;
        }
        return false;
    }

    public final boolean k() {
        return g().a().b().d();
    }

    public final td.a a(LevelPlay.AdFormat adFormat, String adUnitId) {
        kotlin.jvm.internal.r.g(adFormat, "adFormat");
        kotlin.jvm.internal.r.g(adUnitId, "adUnitId");
        return new td.a(d(adFormat, adUnitId) ? td.c.PROGRESSIVE_ON_SHOW : td.c.MANUAL);
    }

    public final Placement b(LevelPlay.AdFormat adFormat, String str) {
        Placement a10;
        InterstitialPlacement a11;
        String str2;
        kotlin.jvm.internal.r.g(adFormat, "adFormat");
        int i10 = a.f24371a[adFormat.ordinal()];
        if (i10 == 1) {
            zq f10 = d().c().f();
            if (f10 == null || (a10 = f10.a(str)) == null) {
                return null;
            }
            kotlin.jvm.internal.r.f(a10, "getRewardedVideoPlacement(placementName)");
            return new Placement(a10.getPlacementId(), a10.getPlacementName(), a10.isDefault(), a10.getRewardName(), a10.getRewardAmount(), a10.getPlacementAvailabilitySettings());
        } else if (i10 == 2) {
            nj d10 = d().c().d();
            if (d10 == null || (a11 = d10.a(str)) == null) {
                return null;
            }
            kotlin.jvm.internal.r.f(a11, "getInterstitialPlacement(placementName)");
            return new Placement(a11);
        } else if (i10 == 3) {
            u6 c10 = d().c().c();
            if (c10 == null) {
                throw new IllegalStateException("Error getting " + adFormat + " configurations");
            }
            h7 a12 = c10.a(str);
            if (a12 == null) {
                a12 = c10.i();
                str2 = "config.defaultBannerPlacement";
            } else {
                str2 = "config.getBannerPlacemen…ig.defaultBannerPlacement";
            }
            kotlin.jvm.internal.r.f(a12, str2);
            return new Placement(a12);
        } else if (i10 == 4) {
            sm e10 = d().c().e();
            if (e10 != null && str != null) {
                dn a13 = e10.a(str);
                if (a13 == null) {
                    a13 = e10.e();
                }
                if (a13 != null) {
                    return new Placement(a13);
                }
            }
            throw new IllegalStateException("Error getting " + adFormat + " configurations");
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004e, code lost:
        r4 = yj.z.F(r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ironsource.ao> c(com.unity3d.mediation.LevelPlay.AdFormat r4) {
        /*
            r3 = this;
            java.lang.String r0 = "adFormat"
            kotlin.jvm.internal.r.g(r4, r0)
            com.ironsource.tr r0 = r3.g()
            com.ironsource.aq r0 = r0.d()
            java.util.Map r0 = r0.a()
            java.lang.Object r0 = r0.get(r4)
            com.ironsource.aq$a r0 = (com.ironsource.aq.a) r0
            if (r0 == 0) goto L55
            java.util.Map r0 = r0.a()
            if (r0 == 0) goto L55
            java.util.Set r0 = r0.keySet()
            if (r0 == 0) goto L55
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = yj.p.t(r0, r2)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L34:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L48
            java.lang.Object r2 = r0.next()
            java.lang.String r2 = (java.lang.String) r2
            java.util.List r2 = r3.c(r4, r2)
            r1.add(r2)
            goto L34
        L48:
            java.util.List r4 = yj.p.v(r1)
            if (r4 == 0) goto L55
            java.util.List r4 = yj.p.F(r4)
            if (r4 == 0) goto L55
            goto L59
        L55:
            java.util.List r4 = yj.p.j()
        L59:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.fl.c(com.unity3d.mediation.LevelPlay$AdFormat):java.util.List");
    }

    public final u1 a(wl tools) {
        kotlin.jvm.internal.r.g(tools, "tools");
        return new u1(tools, g().a().a());
    }

    public final op b(wl tools) {
        kotlin.jvm.internal.r.g(tools, "tools");
        return new op(tools, g().a().a());
    }

    public final List<ao> c(LevelPlay.AdFormat adFormat, String adUnitId) {
        List<ao> j10;
        Map<String, aq.b> a10;
        aq.b bVar;
        List<String> a11;
        kotlin.jvm.internal.r.g(adFormat, "adFormat");
        kotlin.jvm.internal.r.g(adUnitId, "adUnitId");
        aq.a aVar = g().d().a().get(adFormat);
        if (aVar == null || (a10 = aVar.a()) == null || (bVar = a10.get(adUnitId)) == null || (a11 = bVar.a()) == null) {
            j10 = yj.r.j();
            return j10;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : a11) {
            ao aoVar = g().e().a().get(str);
            if (aoVar != null) {
                arrayList.add(aoVar);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0025, code lost:
        r2 = yj.z.i0(r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<java.lang.String> a(com.unity3d.mediation.LevelPlay.AdFormat r2) {
        /*
            r1 = this;
            java.lang.String r0 = "adFormat"
            kotlin.jvm.internal.r.g(r2, r0)
            com.ironsource.tr r0 = r1.g()
            com.ironsource.aq r0 = r0.d()
            java.util.Map r0 = r0.a()
            java.lang.Object r2 = r0.get(r2)
            com.ironsource.aq$a r2 = (com.ironsource.aq.a) r2
            if (r2 == 0) goto L2b
            java.util.Map r2 = r2.a()
            if (r2 == 0) goto L2b
            java.util.Set r2 = r2.keySet()
            if (r2 == 0) goto L2b
            java.util.List r2 = yj.p.i0(r2)
            if (r2 != 0) goto L2f
        L2b:
            java.util.List r2 = yj.p.j()
        L2f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.fl.a(com.unity3d.mediation.LevelPlay$AdFormat):java.util.List");
    }

    public final boolean a(String adUnitId, LevelPlay.AdFormat adFormat) {
        Map<String, aq.b> a10;
        kotlin.jvm.internal.r.g(adUnitId, "adUnitId");
        kotlin.jvm.internal.r.g(adFormat, "adFormat");
        aq.a aVar = g().d().a().get(adFormat);
        return (aVar == null || (a10 = aVar.a()) == null || !a10.containsKey(adUnitId)) ? false : true;
    }
}
