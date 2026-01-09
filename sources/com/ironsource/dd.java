package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.td;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import com.unity3d.mediation.rewarded.LevelPlayReward;
/* loaded from: classes4.dex */
public final class dd extends n implements sd, ud {

    /* renamed from: b  reason: collision with root package name */
    private final fd f23994b;

    /* renamed from: c  reason: collision with root package name */
    private final f1 f23995c;

    /* renamed from: d  reason: collision with root package name */
    private final td f23996d;

    public dd(fd listener, o1 adTools, f1 adProperties, td.b adUnitStrategyFactory, qd fullscreenAdUnitFactory) {
        kotlin.jvm.internal.r.g(listener, "listener");
        kotlin.jvm.internal.r.g(adTools, "adTools");
        kotlin.jvm.internal.r.g(adProperties, "adProperties");
        kotlin.jvm.internal.r.g(adUnitStrategyFactory, "adUnitStrategyFactory");
        kotlin.jvm.internal.r.g(fullscreenAdUnitFactory, "fullscreenAdUnitFactory");
        this.f23994b = listener;
        this.f23995c = adProperties;
        this.f23996d = adUnitStrategyFactory.a(adTools, adTools.b(adProperties.d(), adProperties.c()), fullscreenAdUnitFactory, this, this);
    }

    @Override // com.ironsource.ud
    public void a() {
        this.f23994b.a();
    }

    @Override // com.ironsource.ud
    public void b() {
        this.f23994b.b();
    }

    @Override // com.ironsource.k2
    public void c() {
        this.f23994b.onAdClicked();
    }

    public final void i() {
        this.f23996d.loadAd();
    }

    @Override // com.ironsource.ud
    public void onAdInfoChanged(LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(adInfo, "adInfo");
        this.f23994b.onAdInfoChanged(adInfo);
    }

    @Override // com.ironsource.sd
    public void onClosed() {
        this.f23994b.onAdClosed();
    }

    public /* synthetic */ dd(fd fdVar, o1 o1Var, f1 f1Var, td.b bVar, qd qdVar, int i10, kotlin.jvm.internal.j jVar) {
        this(fdVar, o1Var, f1Var, (i10 & 8) != 0 ? new td.b() : bVar, qdVar);
    }

    public final void a(Activity activity, Placement placement) {
        kotlin.jvm.internal.r.g(activity, "activity");
        this.f23995c.a(placement);
        this.f23996d.a(activity);
    }

    @Override // com.ironsource.ud
    public void b(IronSourceError ironSourceError) {
        fd fdVar = this.f23994b;
        String uuid = this.f23995c.b().toString();
        kotlin.jvm.internal.r.f(uuid, "adProperties.adId.toString()");
        fdVar.a(new LevelPlayAdError(ironSourceError, uuid, this.f23995c.c()));
    }

    @Override // com.ironsource.ud
    public void a(IronSourceError ironSourceError) {
        fd fdVar = this.f23994b;
        String uuid = this.f23995c.b().toString();
        kotlin.jvm.internal.r.f(uuid, "adProperties.adId.toString()");
        fdVar.onAdLoadFailed(new LevelPlayAdError(ironSourceError, uuid, this.f23995c.c()));
    }

    @Override // com.ironsource.ud
    public void a(LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(adInfo, "adInfo");
        this.f23994b.onAdLoaded(adInfo);
    }

    @Override // com.ironsource.sd
    public void a(LevelPlayReward reward) {
        kotlin.jvm.internal.r.g(reward, "reward");
        this.f23994b.a(reward);
    }
}
