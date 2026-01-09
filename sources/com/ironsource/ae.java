package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
/* loaded from: classes4.dex */
public final class ae implements be {

    /* renamed from: a  reason: collision with root package name */
    private final vd f23318a;

    /* renamed from: b  reason: collision with root package name */
    private final pd f23319b;

    public ae(vd strategy, pd adUnit) {
        kotlin.jvm.internal.r.g(strategy, "strategy");
        kotlin.jvm.internal.r.g(adUnit, "adUnit");
        this.f23318a = strategy;
        this.f23319b = adUnit;
    }

    @Override // com.ironsource.be
    public void a() {
        this.f23318a.a("ad expired while loading");
    }

    @Override // com.ironsource.be
    public void b() {
        this.f23318a.a("show success while loading");
    }

    @Override // com.ironsource.be
    public void loadAd() {
        this.f23318a.f().a(new IronSourceError(LevelPlayAdError.ERROR_CODE_LOAD_FAILED_ALREADY_CALLED, "Load called before load success"));
    }

    @Override // com.ironsource.be
    public void a(Activity activity) {
        kotlin.jvm.internal.r.g(activity, "activity");
        this.f23318a.f().b(new IronSourceError(LevelPlayAdError.ERROR_CODE_SHOW_BEFORE_LOAD_SUCCESS_CALLBACK, "Show called before load success"));
    }

    @Override // com.ironsource.be
    public void b(IronSourceError ironSourceError) {
        this.f23318a.a("show failed while loading");
    }

    @Override // com.ironsource.be
    public void a(IronSourceError ironSourceError) {
        vd vdVar = this.f23318a;
        vdVar.a(new wd(vdVar, this.f23319b, false, 4, null));
        this.f23318a.f().a(ironSourceError);
    }

    @Override // com.ironsource.be
    public void b(LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(adInfo, "adInfo");
        vd vdVar = this.f23318a;
        vdVar.a(new zd(vdVar, this.f23319b));
        this.f23318a.f().a(adInfo);
    }

    @Override // com.ironsource.be
    public void a(LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(adInfo, "adInfo");
        this.f23318a.a("load success with better ad while loading");
    }
}
