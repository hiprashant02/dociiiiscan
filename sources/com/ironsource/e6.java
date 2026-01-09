package com.ironsource;

import com.unity3d.ironsourceads.banner.BannerAdView;
import java.util.concurrent.Executor;
/* loaded from: classes4.dex */
public final class e6 implements d6 {

    /* renamed from: a  reason: collision with root package name */
    private final q3 f24092a;

    /* renamed from: b  reason: collision with root package name */
    private final Executor f24093b;

    public e6(q3 analytics, Executor callbackExecutor) {
        kotlin.jvm.internal.r.g(analytics, "analytics");
        kotlin.jvm.internal.r.g(callbackExecutor, "callbackExecutor");
        this.f24092a = analytics;
        this.f24093b = callbackExecutor;
    }

    @Override // com.ironsource.d6
    public BannerAdView a(sj adInstance, wg adContainer, w4 auctionDataReporter) {
        kotlin.jvm.internal.r.g(adInstance, "adInstance");
        kotlin.jvm.internal.r.g(adContainer, "adContainer");
        kotlin.jvm.internal.r.g(auctionDataReporter, "auctionDataReporter");
        return new BannerAdView(new p6(adInstance, adContainer, auctionDataReporter, this.f24092a, null, null, null, null, 240, null));
    }
}
