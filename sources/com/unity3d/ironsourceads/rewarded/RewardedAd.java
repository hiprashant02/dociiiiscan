package com.unity3d.ironsourceads.rewarded;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.nq;
import com.ironsource.oq;
import kotlin.jvm.internal.r;
/* loaded from: classes4.dex */
public final class RewardedAd implements oq {

    /* renamed from: a  reason: collision with root package name */
    private final nq f40921a;

    /* renamed from: b  reason: collision with root package name */
    private RewardedAdListener f40922b;

    public RewardedAd(nq rewardedAdInternal) {
        r.g(rewardedAdInternal, "rewardedAdInternal");
        this.f40921a = rewardedAdInternal;
        rewardedAdInternal.a(this);
    }

    public final RewardedAdInfo getAdInfo() {
        return this.f40921a.b();
    }

    public final RewardedAdListener getListener() {
        return this.f40922b;
    }

    public final boolean isReadyToShow() {
        IronLog.API.info();
        return this.f40921a.d();
    }

    @Override // com.ironsource.oq
    public void onAdInstanceDidBecomeVisible() {
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("RewardedAdListener onRewardedAdShown adInfo: " + getAdInfo());
        RewardedAdListener rewardedAdListener = this.f40922b;
        if (rewardedAdListener != null) {
            rewardedAdListener.onRewardedAdShown(this);
        }
    }

    @Override // com.ironsource.oq
    public void onRewardedAdClicked() {
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("RewardedAdListener onRewardedAdClicked adInfo: " + getAdInfo());
        RewardedAdListener rewardedAdListener = this.f40922b;
        if (rewardedAdListener != null) {
            rewardedAdListener.onRewardedAdClicked(this);
        }
    }

    @Override // com.ironsource.oq
    public void onRewardedAdDismissed() {
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("RewardedAdListener onRewardedAdDismissed adInfo: " + getAdInfo());
        RewardedAdListener rewardedAdListener = this.f40922b;
        if (rewardedAdListener != null) {
            rewardedAdListener.onRewardedAdDismissed(this);
        }
    }

    @Override // com.ironsource.oq
    public void onRewardedAdFailedToShow(IronSourceError error) {
        r.g(error, "error");
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("RewardedAdListener onRewardedAdFailedToShow error: " + error + " adInfo: " + getAdInfo());
        RewardedAdListener rewardedAdListener = this.f40922b;
        if (rewardedAdListener != null) {
            rewardedAdListener.onRewardedAdFailedToShow(this, error);
        }
    }

    @Override // com.ironsource.oq
    public void onRewardedAdShown() {
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("RewardedAdListener onRewardedAdShown adInfo: " + getAdInfo());
        RewardedAdListener rewardedAdListener = this.f40922b;
        if (rewardedAdListener != null) {
            rewardedAdListener.onRewardedAdShown(this);
        }
    }

    @Override // com.ironsource.oq
    public void onUserEarnedReward() {
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("RewardedAdListener onUserEarnedReward adInfo: " + getAdInfo());
        RewardedAdListener rewardedAdListener = this.f40922b;
        if (rewardedAdListener != null) {
            rewardedAdListener.onUserEarnedReward(this);
        }
    }

    public final void setListener(RewardedAdListener rewardedAdListener) {
        this.f40922b = rewardedAdListener;
    }

    public final void show(Activity activity) {
        r.g(activity, "activity");
        IronLog.API.info();
        this.f40921a.a(activity);
    }
}
