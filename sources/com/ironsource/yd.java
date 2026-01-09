package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
/* loaded from: classes4.dex */
public final class yd implements be {

    /* renamed from: a  reason: collision with root package name */
    private final vd f28518a;

    /* renamed from: b  reason: collision with root package name */
    private final pd f28519b;

    /* renamed from: c  reason: collision with root package name */
    private final pd f28520c;

    public yd(vd strategy, pd currentAdUnit, pd progressiveAdUnit) {
        kotlin.jvm.internal.r.g(strategy, "strategy");
        kotlin.jvm.internal.r.g(currentAdUnit, "currentAdUnit");
        kotlin.jvm.internal.r.g(progressiveAdUnit, "progressiveAdUnit");
        this.f28518a = strategy;
        this.f28519b = currentAdUnit;
        this.f28520c = progressiveAdUnit;
    }

    @Override // com.ironsource.be
    public void a() {
        this.f28518a.a("ad expired before progressive load success");
    }

    @Override // com.ironsource.be
    public void b() {
        this.f28518a.a("show success before progressive load success");
    }

    @Override // com.ironsource.be
    public void loadAd() {
        vd vdVar = this.f28518a;
        vdVar.a(new ae(vdVar, this.f28520c));
    }

    @Override // com.ironsource.be
    public void a(Activity activity) {
        kotlin.jvm.internal.r.g(activity, "activity");
        this.f28518a.f().b(new IronSourceError(LevelPlayAdError.ERROR_CODE_SHOW_WHILE_LOAD, "Show called while progressive loading another ad"));
    }

    @Override // com.ironsource.be
    public void b(IronSourceError ironSourceError) {
        this.f28518a.a("show failed before progressive load success");
    }

    @Override // com.ironsource.be
    public void a(IronSourceError ironSourceError) {
        vd vdVar = this.f28518a;
        vdVar.a(new wd(vdVar, this.f28519b, false, 4, null));
    }

    @Override // com.ironsource.be
    public void b(LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(adInfo, "adInfo");
        vd vdVar = this.f28518a;
        vdVar.a(new xd(vdVar, this.f28519b, this.f28520c, adInfo));
    }

    @Override // com.ironsource.be
    public void a(LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(adInfo, "adInfo");
        this.f28518a.a("load success with better ad before progressive load success");
    }
}
