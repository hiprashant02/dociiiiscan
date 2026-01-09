package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.ironsourceads.banner.BannerAdLoaderListener;
import com.unity3d.ironsourceads.banner.BannerAdView;
/* loaded from: classes4.dex */
public final class e7 implements t0<BannerAdView> {

    /* renamed from: a */
    private final vu f24094a;

    /* renamed from: b */
    private final BannerAdLoaderListener f24095b;

    public e7(vu threadManager, BannerAdLoaderListener publisherListener) {
        kotlin.jvm.internal.r.g(threadManager, "threadManager");
        kotlin.jvm.internal.r.g(publisherListener, "publisherListener");
        this.f24094a = threadManager;
        this.f24095b = publisherListener;
    }

    public static final void a(IronSourceError error, e7 this$0) {
        kotlin.jvm.internal.r.g(error, "$error");
        kotlin.jvm.internal.r.g(this$0, "this$0");
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("BannerAdLoaderListener.onBannerAdLoadFailed error: " + error);
        this$0.f24095b.onBannerAdLoadFailed(error);
    }

    @Override // com.ironsource.t0
    public void onAdLoadFailed(IronSourceError error) {
        kotlin.jvm.internal.r.g(error, "error");
        this.f24094a.a(new fx(error, this));
    }

    @Override // com.ironsource.t0
    public void a(BannerAdView adObject) {
        kotlin.jvm.internal.r.g(adObject, "adObject");
        this.f24094a.a(new gx(adObject, this));
    }

    public static final void a(BannerAdView adObject, e7 this$0) {
        kotlin.jvm.internal.r.g(adObject, "$adObject");
        kotlin.jvm.internal.r.g(this$0, "this$0");
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("BannerAdLoaderListener.onBannerAdLoaded adInfo: " + adObject.getAdInfo());
        this$0.f24095b.onBannerAdLoaded(adObject);
    }
}
