package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
/* loaded from: classes4.dex */
public final class xd implements be {

    /* renamed from: a  reason: collision with root package name */
    private final vd f28375a;

    /* renamed from: b  reason: collision with root package name */
    private final pd f28376b;

    /* renamed from: c  reason: collision with root package name */
    private final pd f28377c;

    /* renamed from: d  reason: collision with root package name */
    private LevelPlayAdInfo f28378d;

    public xd(vd strategy, pd currentAdUnit, pd progressiveAdUnit, LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(strategy, "strategy");
        kotlin.jvm.internal.r.g(currentAdUnit, "currentAdUnit");
        kotlin.jvm.internal.r.g(progressiveAdUnit, "progressiveAdUnit");
        kotlin.jvm.internal.r.g(adInfo, "adInfo");
        this.f28375a = strategy;
        this.f28376b = currentAdUnit;
        this.f28377c = progressiveAdUnit;
        this.f28378d = adInfo;
    }

    @Override // com.ironsource.be
    public void a() {
        vd vdVar = this.f28375a;
        vdVar.a(new wd(vdVar, this.f28376b, true));
    }

    @Override // com.ironsource.be
    public void b() {
        this.f28375a.a("show success on progressive ad unit that already loaded");
    }

    @Override // com.ironsource.be
    public void loadAd() {
        this.f28375a.f().a(this.f28378d);
        vd vdVar = this.f28375a;
        vdVar.a(new zd(vdVar, this.f28377c));
    }

    @Override // com.ironsource.be
    public void a(Activity activity) {
        kotlin.jvm.internal.r.g(activity, "activity");
        this.f28375a.f().b(new IronSourceError(LevelPlayAdError.ERROR_CODE_SHOW_BEFORE_LOAD_SUCCESS_CALLBACK, "Show called before load success"));
    }

    @Override // com.ironsource.be
    public void b(IronSourceError ironSourceError) {
        this.f28375a.a("show failed on progressive ad unit that already loaded");
    }

    @Override // com.ironsource.be
    public void a(IronSourceError ironSourceError) {
        this.f28375a.a("load failed on progressive ad unit that already loaded");
    }

    @Override // com.ironsource.be
    public void b(LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(adInfo, "adInfo");
        this.f28375a.a("load success on progressive ad unit is already loaded");
    }

    @Override // com.ironsource.be
    public void a(LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(adInfo, "adInfo");
        this.f28378d = adInfo;
    }
}
