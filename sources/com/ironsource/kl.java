package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import com.unity3d.mediation.interstitial.LevelPlayInterstitialAdListener;
/* loaded from: classes4.dex */
public final class kl {

    /* loaded from: classes4.dex */
    public static final class a implements il {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LevelPlayInterstitialAdListener f25051a;

        a(LevelPlayInterstitialAdListener levelPlayInterstitialAdListener) {
            this.f25051a = levelPlayInterstitialAdListener;
        }

        @Override // com.ironsource.il
        public void onAdClicked(LevelPlayAdInfo adInfo) {
            kotlin.jvm.internal.r.g(adInfo, "adInfo");
            IronLog ironLog = IronLog.CALLBACK;
            ironLog.info("LevelPlayInterstitialAdListener.onAdClicked() adInfo: " + adInfo);
            this.f25051a.onAdClicked(adInfo);
        }

        @Override // com.ironsource.il
        public void onAdClosed(LevelPlayAdInfo adInfo) {
            kotlin.jvm.internal.r.g(adInfo, "adInfo");
            IronLog ironLog = IronLog.CALLBACK;
            ironLog.info("LevelPlayInterstitialAdListener.onAdClosed() adInfo: " + adInfo);
            this.f25051a.onAdClosed(adInfo);
        }

        @Override // com.ironsource.il
        public void onAdDisplayFailed(LevelPlayAdError error, LevelPlayAdInfo adInfo) {
            kotlin.jvm.internal.r.g(error, "error");
            kotlin.jvm.internal.r.g(adInfo, "adInfo");
            IronLog ironLog = IronLog.CALLBACK;
            ironLog.info("LevelPlayInterstitialAdListener.onAdDisplayFailed() adInfo: " + adInfo + " error: " + error);
            this.f25051a.onAdDisplayFailed(error, adInfo);
        }

        @Override // com.ironsource.il
        public void onAdDisplayed(LevelPlayAdInfo adInfo) {
            kotlin.jvm.internal.r.g(adInfo, "adInfo");
            IronLog ironLog = IronLog.CALLBACK;
            ironLog.info("LevelPlayInterstitialAdListener.onAdDisplayed() adInfo: " + adInfo);
            this.f25051a.onAdDisplayed(adInfo);
        }

        @Override // com.ironsource.il
        public void onAdInfoChanged(LevelPlayAdInfo adInfo) {
            kotlin.jvm.internal.r.g(adInfo, "adInfo");
            IronLog ironLog = IronLog.CALLBACK;
            ironLog.info("LevelPlayInterstitialAdListener.onAdInfoChanged() adInfo: " + adInfo);
            this.f25051a.onAdInfoChanged(adInfo);
        }

        @Override // com.ironsource.il
        public void onAdLoadFailed(LevelPlayAdError error) {
            kotlin.jvm.internal.r.g(error, "error");
            IronLog ironLog = IronLog.CALLBACK;
            ironLog.info("LevelPlayInterstitialAdListener.onAdLoaded() error: " + error);
            this.f25051a.onAdLoadFailed(error);
        }

        @Override // com.ironsource.il
        public void onAdLoaded(LevelPlayAdInfo adInfo) {
            kotlin.jvm.internal.r.g(adInfo, "adInfo");
            IronLog ironLog = IronLog.CALLBACK;
            ironLog.info("LevelPlayInterstitialAdListener.onAdLoaded() adInfo: " + adInfo);
            this.f25051a.onAdLoaded(adInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final il b(LevelPlayInterstitialAdListener levelPlayInterstitialAdListener) {
        return new a(levelPlayInterstitialAdListener);
    }
}
