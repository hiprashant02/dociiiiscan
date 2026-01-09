package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import java.lang.ref.WeakReference;
/* loaded from: classes4.dex */
public final class v5 extends n implements o6, j7 {

    /* renamed from: b */
    private final o1 f28033b;

    /* renamed from: c */
    private final j6 f28034c;

    /* renamed from: d */
    private final WeakReference<w5> f28035d;

    /* renamed from: e */
    private LevelPlayAdInfo f28036e;

    /* renamed from: f */
    private LevelPlayAdInfo f28037f;

    /* renamed from: g */
    private final i7 f28038g;

    public v5(w5 listener, o1 adTools, j6 bannerAdProperties, w6 bannerViewContainer) {
        kotlin.jvm.internal.r.g(listener, "listener");
        kotlin.jvm.internal.r.g(adTools, "adTools");
        kotlin.jvm.internal.r.g(bannerAdProperties, "bannerAdProperties");
        kotlin.jvm.internal.r.g(bannerViewContainer, "bannerViewContainer");
        this.f28033b = adTools;
        this.f28034c = bannerAdProperties;
        this.f28035d = new WeakReference<>(listener);
        this.f28036e = j();
        this.f28037f = j();
        this.f28038g = i7.f24774c.a(adTools, bannerViewContainer, adTools.b(bannerAdProperties.c()), bannerAdProperties, this, i());
    }

    private final l6 a(o1 o1Var, j6 j6Var, boolean z10) {
        IronLog.INTERNAL.verbose();
        return new l6(o1Var, m6.f25307z.a(j6Var, h().a(), z10), this);
    }

    private final n6 i() {
        return new b10(this);
    }

    private final LevelPlayAdInfo j() {
        String uuid = this.f28034c.b().toString();
        kotlin.jvm.internal.r.f(uuid, "bannerAdProperties.adId.toString()");
        String c10 = this.f28034c.c();
        String ad_unit = this.f28034c.a().toString();
        kotlin.jvm.internal.r.f(ad_unit, "bannerAdProperties.adFormat.toString()");
        return new LevelPlayAdInfo(uuid, c10, ad_unit, null, null, null, null, 120, null);
    }

    @Override // com.ironsource.k2
    public void c() {
        w5 w5Var = this.f28035d.get();
        if (w5Var != null) {
            w5Var.e(this.f28036e);
        }
    }

    @Override // com.ironsource.o6
    public /* bridge */ /* synthetic */ xj.e0 d() {
        m();
        return xj.e0.f54843a;
    }

    @Override // com.ironsource.o6
    public /* bridge */ /* synthetic */ xj.e0 e() {
        o();
        return xj.e0.f54843a;
    }

    @Override // com.ironsource.j7
    public void f() {
        this.f28036e = this.f28037f;
        this.f28037f = j();
        w5 w5Var = this.f28035d.get();
        if (w5Var != null) {
            w5Var.c(this.f28036e);
        }
    }

    @Override // com.ironsource.o6
    public /* bridge */ /* synthetic */ xj.e0 g() {
        n();
        return xj.e0.f54843a;
    }

    public final void k() {
        this.f28038g.c();
    }

    public final void l() {
        this.f28038g.f();
    }

    public void m() {
        w5 w5Var = this.f28035d.get();
        if (w5Var != null) {
            w5Var.g(this.f28036e);
        }
    }

    public void n() {
        w5 w5Var = this.f28035d.get();
        if (w5Var != null) {
            w5Var.d(this.f28036e);
        }
    }

    public void o() {
        w5 w5Var = this.f28035d.get();
        if (w5Var != null) {
            w5Var.a(this.f28036e);
        }
    }

    public final void p() {
        this.f28038g.g();
    }

    public final void q() {
        this.f28038g.h();
    }

    public static final l6 a(v5 this$0, boolean z10) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        return this$0.a(this$0.f28033b, this$0.f28034c, z10);
    }

    @Override // com.ironsource.j7
    public void c(IronSourceError ironSourceError) {
        w5 w5Var = this.f28035d.get();
        if (w5Var != null) {
            String uuid = this.f28034c.b().toString();
            kotlin.jvm.internal.r.f(uuid, "bannerAdProperties.adId.toString()");
            w5Var.a(new LevelPlayAdError(ironSourceError, uuid, this.f28034c.c()));
        }
    }

    @Override // com.ironsource.j7
    public void d(IronSourceError ironSourceError) {
        w5 w5Var = this.f28035d.get();
        if (w5Var != null) {
            LevelPlayAdInfo levelPlayAdInfo = this.f28036e;
            String uuid = this.f28034c.b().toString();
            kotlin.jvm.internal.r.f(uuid, "bannerAdProperties.adId.toString()");
            w5Var.a(levelPlayAdInfo, new LevelPlayAdError(ironSourceError, uuid, this.f28034c.c()));
        }
    }

    @Override // com.ironsource.j7
    public void a(t1 adUnitCallback) {
        kotlin.jvm.internal.r.g(adUnitCallback, "adUnitCallback");
        LevelPlayAdInfo c10 = adUnitCallback.c();
        if (c10 != null) {
            this.f28037f = c10;
            w5 w5Var = this.f28035d.get();
            if (w5Var != null) {
                w5Var.a(c10, false);
            }
        }
    }
}
