package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import com.unity3d.mediation.rewarded.LevelPlayReward;
import com.unity3d.mediation.rewarded.LevelPlayRewardedAdListener;
/* loaded from: classes4.dex */
public final class ul {

    /* loaded from: classes4.dex */
    public static final class a implements il {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LevelPlayRewardedAdListener f27960a;

        a(LevelPlayRewardedAdListener levelPlayRewardedAdListener) {
            this.f27960a = levelPlayRewardedAdListener;
        }

        @Override // com.ironsource.il
        public void onAdClicked(LevelPlayAdInfo adInfo) {
            kotlin.jvm.internal.r.g(adInfo, "adInfo");
            IronLog ironLog = IronLog.CALLBACK;
            ironLog.info("LevelPlayRewardedAdListener.onAdClicked() adInfo: " + adInfo);
            this.f27960a.onAdClicked(adInfo);
        }

        @Override // com.ironsource.il
        public void onAdClosed(LevelPlayAdInfo adInfo) {
            kotlin.jvm.internal.r.g(adInfo, "adInfo");
            IronLog ironLog = IronLog.CALLBACK;
            ironLog.info("LevelPlayRewardedAdListener.onAdClosed() adInfo: " + adInfo);
            this.f27960a.onAdClosed(adInfo);
        }

        @Override // com.ironsource.il
        public void onAdDisplayFailed(LevelPlayAdError error, LevelPlayAdInfo adInfo) {
            kotlin.jvm.internal.r.g(error, "error");
            kotlin.jvm.internal.r.g(adInfo, "adInfo");
            IronLog ironLog = IronLog.CALLBACK;
            ironLog.info("LevelPlayRewardedAdListener.onAdDisplayFailed() adInfo: " + adInfo + " error: " + error);
            this.f27960a.onAdDisplayFailed(error, adInfo);
        }

        @Override // com.ironsource.il
        public void onAdDisplayed(LevelPlayAdInfo adInfo) {
            kotlin.jvm.internal.r.g(adInfo, "adInfo");
            IronLog ironLog = IronLog.CALLBACK;
            ironLog.info("LevelPlayRewardedAdListener.onAdDisplayed() adInfo: " + adInfo);
            this.f27960a.onAdDisplayed(adInfo);
        }

        @Override // com.ironsource.il
        public void onAdInfoChanged(LevelPlayAdInfo adInfo) {
            kotlin.jvm.internal.r.g(adInfo, "adInfo");
            IronLog ironLog = IronLog.CALLBACK;
            ironLog.info("LevelPlayRewardedAdListener.onAdInfoChanged() adInfo: " + adInfo);
            this.f27960a.onAdInfoChanged(adInfo);
        }

        @Override // com.ironsource.il
        public void onAdLoadFailed(LevelPlayAdError error) {
            kotlin.jvm.internal.r.g(error, "error");
            IronLog ironLog = IronLog.CALLBACK;
            ironLog.info("LevelPlayRewardedAdListener.onAdLoadFailed() error: " + error);
            this.f27960a.onAdLoadFailed(error);
        }

        @Override // com.ironsource.il
        public void onAdLoaded(LevelPlayAdInfo adInfo) {
            kotlin.jvm.internal.r.g(adInfo, "adInfo");
            IronLog ironLog = IronLog.CALLBACK;
            ironLog.info("LevelPlayRewardedAdListener.onAdLoaded() adInfo: " + adInfo);
            this.f27960a.onAdLoaded(adInfo);
        }

        @Override // com.ironsource.il
        public void onAdRewarded(LevelPlayReward reward, LevelPlayAdInfo adInfo) {
            kotlin.jvm.internal.r.g(reward, "reward");
            kotlin.jvm.internal.r.g(adInfo, "adInfo");
            IronLog ironLog = IronLog.CALLBACK;
            ironLog.info("LevelPlayRewardedAdListener.onAdRewarded() reward: " + reward + " adInfo: " + adInfo);
            this.f27960a.onAdRewarded(reward, adInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final il b(LevelPlayRewardedAdListener levelPlayRewardedAdListener) {
        return new a(levelPlayRewardedAdListener);
    }
}
