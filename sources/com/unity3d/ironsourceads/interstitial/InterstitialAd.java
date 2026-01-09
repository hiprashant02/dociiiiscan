package com.unity3d.ironsourceads.interstitial;

import android.app.Activity;
import com.ironsource.cj;
import com.ironsource.dj;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import kotlin.jvm.internal.r;
/* loaded from: classes4.dex */
public final class InterstitialAd implements dj {

    /* renamed from: a  reason: collision with root package name */
    private final cj f40908a;

    /* renamed from: b  reason: collision with root package name */
    private InterstitialAdListener f40909b;

    public InterstitialAd(cj interstitialAdInternal) {
        r.g(interstitialAdInternal, "interstitialAdInternal");
        this.f40908a = interstitialAdInternal;
        interstitialAdInternal.a(this);
    }

    public final InterstitialAdInfo getAdInfo() {
        return this.f40908a.b();
    }

    public final InterstitialAdListener getListener() {
        return this.f40909b;
    }

    public final boolean isReadyToShow() {
        IronLog.API.info();
        return this.f40908a.d();
    }

    @Override // com.ironsource.dj
    public void onAdInstanceDidBecomeVisible() {
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("InterstitialAdListener onInterstitialAdShown adInfo: " + getAdInfo());
        InterstitialAdListener interstitialAdListener = this.f40909b;
        if (interstitialAdListener != null) {
            interstitialAdListener.onInterstitialAdShown(this);
        }
    }

    @Override // com.ironsource.dj
    public void onAdInstanceDidClick() {
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("InterstitialAdListener onInterstitialAdClicked adInfo: " + getAdInfo());
        InterstitialAdListener interstitialAdListener = this.f40909b;
        if (interstitialAdListener != null) {
            interstitialAdListener.onInterstitialAdClicked(this);
        }
    }

    @Override // com.ironsource.dj
    public void onAdInstanceDidDismiss() {
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("InterstitialAdListener onInterstitialAdDismissed adInfo: " + getAdInfo());
        InterstitialAdListener interstitialAdListener = this.f40909b;
        if (interstitialAdListener != null) {
            interstitialAdListener.onInterstitialAdDismissed(this);
        }
    }

    @Override // com.ironsource.dj
    public void onAdInstanceDidFailedToShow(IronSourceError error) {
        r.g(error, "error");
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("InterstitialAdListener onInterstitialAdFailedToShow error : " + error + " adInfo: " + getAdInfo());
        InterstitialAdListener interstitialAdListener = this.f40909b;
        if (interstitialAdListener != null) {
            interstitialAdListener.onInterstitialAdFailedToShow(this, error);
        }
    }

    @Override // com.ironsource.dj
    public void onAdInstanceDidShow() {
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("InterstitialAdListener onInterstitialAdShown adInfo: " + getAdInfo());
        InterstitialAdListener interstitialAdListener = this.f40909b;
        if (interstitialAdListener != null) {
            interstitialAdListener.onInterstitialAdShown(this);
        }
    }

    public final void setListener(InterstitialAdListener interstitialAdListener) {
        this.f40909b = interstitialAdListener;
    }

    public final void show(Activity activity) {
        r.g(activity, "activity");
        IronLog.API.info();
        this.f40908a.a(activity);
    }

    @Override // com.ironsource.dj
    public void onAdInstanceDidReward(String str, int i10) {
    }
}
