package com.ironsource;

import com.unity3d.ironsourceads.rewarded.RewardedAd;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
/* loaded from: classes4.dex */
public final class kq implements c1<RewardedAd> {

    /* renamed from: a  reason: collision with root package name */
    private final q3 f25073a;

    /* renamed from: b  reason: collision with root package name */
    private final Executor f25074b;

    public kq(q3 analytics, Executor callbackExecutor) {
        kotlin.jvm.internal.r.g(analytics, "analytics");
        kotlin.jvm.internal.r.g(callbackExecutor, "callbackExecutor");
        this.f25073a = analytics;
        this.f25074b = callbackExecutor;
    }

    @Override // com.ironsource.c1
    /* renamed from: b */
    public RewardedAd a(sj adInstance, w4 auctionDataReporter) {
        ConcurrentHashMap concurrentHashMap;
        kotlin.jvm.internal.r.g(adInstance, "adInstance");
        kotlin.jvm.internal.r.g(auctionDataReporter, "auctionDataReporter");
        b1 b1Var = new b1(new Cdo());
        q3 q3Var = this.f25073a;
        concurrentHashMap = lq.f25214a;
        return new RewardedAd(new nq(adInstance, b1Var, auctionDataReporter, q3Var, null, null, null, null, concurrentHashMap, 240, null));
    }
}
