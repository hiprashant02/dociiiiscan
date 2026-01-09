package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.ironsourceads.interstitial.InterstitialAd;
import com.unity3d.ironsourceads.interstitial.InterstitialAdLoaderListener;
/* loaded from: classes4.dex */
public final class gj implements t0<InterstitialAd> {

    /* renamed from: a */
    private final vu f24586a;

    /* renamed from: b */
    private final InterstitialAdLoaderListener f24587b;

    public gj(vu threadManager, InterstitialAdLoaderListener publisherListener) {
        kotlin.jvm.internal.r.g(threadManager, "threadManager");
        kotlin.jvm.internal.r.g(publisherListener, "publisherListener");
        this.f24586a = threadManager;
        this.f24587b = publisherListener;
    }

    public static final void a(IronSourceError error, gj this$0) {
        kotlin.jvm.internal.r.g(error, "$error");
        kotlin.jvm.internal.r.g(this$0, "this$0");
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("InterstitialAdLoaderListener.onInterstitialAdLoadFailed error: " + error);
        this$0.f24587b.onInterstitialAdLoadFailed(error);
    }

    @Override // com.ironsource.t0
    public void onAdLoadFailed(IronSourceError error) {
        kotlin.jvm.internal.r.g(error, "error");
        this.f24586a.a(new hy(error, this));
    }

    @Override // com.ironsource.t0
    public void a(InterstitialAd adObject) {
        kotlin.jvm.internal.r.g(adObject, "adObject");
        this.f24586a.a(new gy(adObject, this));
    }

    public static final void a(InterstitialAd adObject, gj this$0) {
        kotlin.jvm.internal.r.g(adObject, "$adObject");
        kotlin.jvm.internal.r.g(this$0, "this$0");
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("InterstitialAdLoaderListener.onInterstitialAdLoaded adInfo: " + adObject.getAdInfo());
        this$0.f24587b.onInterstitialAdLoaded(adObject);
    }
}
