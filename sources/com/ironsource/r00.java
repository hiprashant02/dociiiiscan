package com.ironsource;

import com.unity3d.ironsourceads.rewarded.RewardedAd;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class r00 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RewardedAd f26914a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ rq f26915b;

    public /* synthetic */ r00(RewardedAd rewardedAd, rq rqVar) {
        this.f26914a = rewardedAd;
        this.f26915b = rqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        rq.a(this.f26914a, this.f26915b);
    }
}
