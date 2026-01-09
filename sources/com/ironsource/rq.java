package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.ironsourceads.rewarded.RewardedAd;
import com.unity3d.ironsourceads.rewarded.RewardedAdLoaderListener;
/* loaded from: classes4.dex */
public final class rq implements t0<RewardedAd> {

    /* renamed from: a */
    private final vu f26948a;

    /* renamed from: b */
    private final RewardedAdLoaderListener f26949b;

    public rq(vu threadManager, RewardedAdLoaderListener publisherListener) {
        kotlin.jvm.internal.r.g(threadManager, "threadManager");
        kotlin.jvm.internal.r.g(publisherListener, "publisherListener");
        this.f26948a = threadManager;
        this.f26949b = publisherListener;
    }

    public static final void a(rq this$0, IronSourceError error) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(error, "$error");
        this$0.f26949b.onRewardedAdLoadFailed(error);
    }

    @Override // com.ironsource.t0
    public void onAdLoadFailed(IronSourceError error) {
        kotlin.jvm.internal.r.g(error, "error");
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("RewardedAdLoaderListener.onRewardedAdLoadFailed error: " + error);
        this.f26948a.a(new s00(this, error));
    }

    @Override // com.ironsource.t0
    public void a(RewardedAd adObject) {
        kotlin.jvm.internal.r.g(adObject, "adObject");
        this.f26948a.a(new r00(adObject, this));
    }

    public static final void a(RewardedAd adObject, rq this$0) {
        kotlin.jvm.internal.r.g(adObject, "$adObject");
        kotlin.jvm.internal.r.g(this$0, "this$0");
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("RewardedAdLoaderListener.onRewardedAdLoaded adInfo: " + adObject.getAdInfo());
        this$0.f26949b.onRewardedAdLoaded(adObject);
    }
}
