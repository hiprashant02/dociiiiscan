package com.ironsource;

import com.unity3d.ironsourceads.interstitial.InterstitialAd;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
/* loaded from: classes4.dex */
public final class aj implements c1<InterstitialAd> {

    /* renamed from: a  reason: collision with root package name */
    private final q3 f23322a;

    /* renamed from: b  reason: collision with root package name */
    private final Executor f23323b;

    public aj(q3 analytics, Executor callbackExecutor) {
        kotlin.jvm.internal.r.g(analytics, "analytics");
        kotlin.jvm.internal.r.g(callbackExecutor, "callbackExecutor");
        this.f23322a = analytics;
        this.f23323b = callbackExecutor;
    }

    @Override // com.ironsource.c1
    /* renamed from: b */
    public InterstitialAd a(sj adInstance, w4 auctionDataReporter) {
        ConcurrentHashMap concurrentHashMap;
        kotlin.jvm.internal.r.g(adInstance, "adInstance");
        kotlin.jvm.internal.r.g(auctionDataReporter, "auctionDataReporter");
        b1 b1Var = new b1(new Cdo());
        q3 q3Var = this.f23322a;
        concurrentHashMap = bj.f23730a;
        return new InterstitialAd(new cj(adInstance, b1Var, auctionDataReporter, q3Var, null, null, null, null, concurrentHashMap, 240, null));
    }
}
