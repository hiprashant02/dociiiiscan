package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdInfo;
/* loaded from: classes4.dex */
public final class um extends n implements in, m2, y1 {

    /* renamed from: b  reason: collision with root package name */
    private final xm f27961b;

    /* renamed from: c  reason: collision with root package name */
    private final o1 f27962c;

    /* renamed from: d  reason: collision with root package name */
    private final en f27963d;

    /* renamed from: e  reason: collision with root package name */
    private gn f27964e;

    /* renamed from: f  reason: collision with root package name */
    private LevelPlayAdInfo f27965f;

    public um(xm listener, o1 adTools, en nativeAdProperties) {
        kotlin.jvm.internal.r.g(listener, "listener");
        kotlin.jvm.internal.r.g(adTools, "adTools");
        kotlin.jvm.internal.r.g(nativeAdProperties, "nativeAdProperties");
        this.f27961b = listener;
        this.f27962c = adTools;
        this.f27963d = nativeAdProperties;
        this.f27965f = i();
    }

    private final gn a(o1 o1Var, en enVar) {
        IronLog.INTERNAL.verbose();
        return new gn(o1Var, hn.f24699y.a(enVar, h().a()), this);
    }

    private final LevelPlayAdInfo i() {
        String uuid = this.f27963d.b().toString();
        kotlin.jvm.internal.r.f(uuid, "nativeAdProperties.adId.toString()");
        String c10 = this.f27963d.c();
        String ad_unit = this.f27963d.a().toString();
        kotlin.jvm.internal.r.f(ad_unit, "nativeAdProperties.adFormat.toString()");
        return new LevelPlayAdInfo(uuid, c10, ad_unit, null, null, null, null, 120, null);
    }

    @Override // com.ironsource.y1
    public void b() {
        throw new xj.n("An operation is not implemented: Not yet implemented");
    }

    @Override // com.ironsource.k2
    public void c() {
        this.f27961b.f(this.f27965f);
    }

    public final void j() {
        this.f27965f = i();
        gn gnVar = this.f27964e;
        if (gnVar == null) {
            kotlin.jvm.internal.r.x("nativeAdUnit");
            gnVar = null;
        }
        gnVar.a(true);
    }

    public final void k() {
        gn a10 = a(this.f27962c, this.f27963d);
        this.f27964e = a10;
        if (a10 == null) {
            kotlin.jvm.internal.r.x("nativeAdUnit");
            a10 = null;
        }
        a10.a((m2) this);
    }

    @Override // com.ironsource.m2
    public void a(IronSourceError ironSourceError) {
        this.f27961b.onNativeAdLoadFailed(ironSourceError);
    }

    @Override // com.ironsource.y1
    public void b(IronSourceError ironSourceError) {
        throw new xj.n("An operation is not implemented: Not yet implemented");
    }

    @Override // com.ironsource.m2
    public void c(t1 adUnitCallback) {
        kotlin.jvm.internal.r.g(adUnitCallback, "adUnitCallback");
        LevelPlayAdInfo c10 = adUnitCallback.c();
        if (c10 != null) {
            this.f27965f = c10;
            this.f27961b.b(c10);
        }
    }

    public final void a(rm nativeAdBinder) {
        kotlin.jvm.internal.r.g(nativeAdBinder, "nativeAdBinder");
        gn gnVar = this.f27964e;
        if (gnVar == null) {
            kotlin.jvm.internal.r.x("nativeAdUnit");
            gnVar = null;
        }
        gnVar.a(new zm(nativeAdBinder), this);
    }
}
