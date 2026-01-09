package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronLog;
import com.unity3d.mediation.LevelPlay;
import com.unity3d.mediation.rewarded.LevelPlayRewardedAdListener;
/* loaded from: classes4.dex */
public final class tl {

    /* renamed from: a  reason: collision with root package name */
    private final hl f27822a;

    /* loaded from: classes4.dex */
    public static final class a implements x1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ yf f27823a;

        a(yf yfVar) {
            this.f27823a = yfVar;
        }

        @Override // com.ironsource.x1
        public w1 a(boolean z10, f1 adProperties) {
            kotlin.jvm.internal.r.g(adProperties, "adProperties");
            return tq.f27832z.a(adProperties, this.f27823a.t().a(), z10);
        }
    }

    public tl(String adUnitId, o1 adTools, ed adControllerFactory, yf provider, q9 currentTimeProvider, mf idFactory) {
        kotlin.jvm.internal.r.g(adUnitId, "adUnitId");
        kotlin.jvm.internal.r.g(adTools, "adTools");
        kotlin.jvm.internal.r.g(adControllerFactory, "adControllerFactory");
        kotlin.jvm.internal.r.g(provider, "provider");
        kotlin.jvm.internal.r.g(currentTimeProvider, "currentTimeProvider");
        kotlin.jvm.internal.r.g(idFactory, "idFactory");
        this.f27822a = new hl(LevelPlay.AdFormat.REWARDED, adUnitId, adTools, adControllerFactory, new a(provider), provider, currentTimeProvider, idFactory);
    }

    public final String a() {
        String uuid = this.f27822a.f().toString();
        kotlin.jvm.internal.r.f(uuid, "fullScreenAdInternal.adId.toString()");
        return uuid;
    }

    public final boolean b() {
        IronLog.API.info("LevelPlayRewardedAd.isAdReady()");
        return this.f27822a.n();
    }

    public final void c() {
        IronLog.API.info("LevelPlayRewardedAd.loadAd()");
        this.f27822a.o();
    }

    public final void a(Activity activity, String str) {
        kotlin.jvm.internal.r.g(activity, "activity");
        IronLog ironLog = IronLog.API;
        ironLog.info("LevelPlayRewardedAd.showAd() placementName: " + str);
        this.f27822a.a(activity, str);
    }

    public final void a(LevelPlayRewardedAdListener levelPlayRewardedAdListener) {
        IronLog.API.info("LevelPlayRewardedAd.setListener()");
        this.f27822a.a(levelPlayRewardedAdListener != null ? ul.b(levelPlayRewardedAdListener) : null);
    }
}
