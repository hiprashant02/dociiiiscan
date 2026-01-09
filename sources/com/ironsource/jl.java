package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronLog;
import com.unity3d.mediation.LevelPlay;
import com.unity3d.mediation.interstitial.LevelPlayInterstitialAdListener;
/* loaded from: classes4.dex */
public final class jl {

    /* renamed from: a  reason: collision with root package name */
    private final yf f24956a;

    /* renamed from: b  reason: collision with root package name */
    private final hl f24957b;

    /* loaded from: classes4.dex */
    public static final class a implements x1 {
        a() {
        }

        @Override // com.ironsource.x1
        public w1 a(boolean z10, f1 adProperties) {
            kotlin.jvm.internal.r.g(adProperties, "adProperties");
            return lj.f25189z.a(adProperties, jl.this.f24956a.t().a(), z10);
        }
    }

    public jl(String adUnitId, o1 adTools, ed adControllerFactory, yf provider, q9 currentTimeProvider, mf idFactory) {
        kotlin.jvm.internal.r.g(adUnitId, "adUnitId");
        kotlin.jvm.internal.r.g(adTools, "adTools");
        kotlin.jvm.internal.r.g(adControllerFactory, "adControllerFactory");
        kotlin.jvm.internal.r.g(provider, "provider");
        kotlin.jvm.internal.r.g(currentTimeProvider, "currentTimeProvider");
        kotlin.jvm.internal.r.g(idFactory, "idFactory");
        this.f24956a = provider;
        this.f24957b = new hl(LevelPlay.AdFormat.INTERSTITIAL, adUnitId, adTools, adControllerFactory, a(), provider, currentTimeProvider, idFactory);
    }

    private final x1 a() {
        return new a();
    }

    public final String b() {
        String uuid = this.f24957b.f().toString();
        kotlin.jvm.internal.r.f(uuid, "fullScreenAdInternal.adId.toString()");
        return uuid;
    }

    public final boolean c() {
        IronLog.API.info("LevelPlayInterstitialAd.isAdReady()");
        return this.f24957b.n();
    }

    public final void d() {
        IronLog.API.info("LevelPlayInterstitialAd.loadAd()");
        this.f24957b.o();
    }

    public final void a(Activity activity, String str) {
        kotlin.jvm.internal.r.g(activity, "activity");
        IronLog ironLog = IronLog.API;
        ironLog.info("LevelPlayInterstitialAd.showAd() placementName: " + str);
        this.f24957b.a(activity, str);
    }

    public final void a(LevelPlayInterstitialAdListener levelPlayInterstitialAdListener) {
        IronLog.API.info("LevelPlayInterstitialAd.setListener()");
        this.f24957b.a(levelPlayInterstitialAdListener != null ? kl.b(levelPlayInterstitialAdListener) : null);
    }
}
