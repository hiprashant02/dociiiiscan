package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdInfo;
/* loaded from: classes4.dex */
public final class zd implements be {

    /* renamed from: a  reason: collision with root package name */
    private final vd f28640a;

    /* renamed from: b  reason: collision with root package name */
    private final pd f28641b;

    public zd(vd strategy, pd adUnit) {
        kotlin.jvm.internal.r.g(strategy, "strategy");
        kotlin.jvm.internal.r.g(adUnit, "adUnit");
        this.f28640a = strategy;
        this.f28641b = adUnit;
    }

    @Override // com.ironsource.be
    public void a() {
        vd vdVar = this.f28640a;
        vdVar.a(new wd(vdVar, null, true));
        this.f28640a.f().a();
    }

    @Override // com.ironsource.be
    public void b() {
        this.f28640a.f().b();
        pd a10 = this.f28640a.d().a(false, this.f28640a.e());
        vd vdVar = this.f28640a;
        vdVar.a(new yd(vdVar, this.f28641b, a10));
        a10.a(this.f28640a);
    }

    @Override // com.ironsource.be
    public void loadAd() {
        vd vdVar = this.f28640a;
        vdVar.a(new wd(vdVar, null, false, 4, null));
        this.f28640a.loadAd();
    }

    @Override // com.ironsource.be
    public void a(Activity activity) {
        kotlin.jvm.internal.r.g(activity, "activity");
        this.f28641b.a(activity, this.f28640a);
    }

    @Override // com.ironsource.be
    public void b(IronSourceError ironSourceError) {
        if (!cb.f23827a.a(ironSourceError)) {
            vd vdVar = this.f28640a;
            vdVar.a(new wd(vdVar, null, false, 4, null));
        }
        this.f28640a.f().b(ironSourceError);
    }

    @Override // com.ironsource.be
    public void a(IronSourceError ironSourceError) {
        this.f28640a.a("load failed after ad unit is already loaded");
    }

    @Override // com.ironsource.be
    public void b(LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(adInfo, "adInfo");
        this.f28640a.a("Ad unit is already loaded");
    }

    @Override // com.ironsource.be
    public void a(LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(adInfo, "adInfo");
        this.f28640a.f().onAdInfoChanged(adInfo);
    }
}
