package com.ironsource.adapters.ironsource.nativeAd;

import com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdSmashListener;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.sh;
import com.ironsource.uh;
import kotlin.jvm.internal.r;
/* loaded from: classes4.dex */
public final class IronSourceNativeAdListener implements uh.a {
    private final IronSourceNativeAdViewBinder binder;
    private final NativeAdSmashListener smashListener;

    public IronSourceNativeAdListener(IronSourceNativeAdViewBinder binder, NativeAdSmashListener smashListener) {
        r.g(binder, "binder");
        r.g(smashListener, "smashListener");
        this.binder = binder;
        this.smashListener = smashListener;
    }

    @Override // com.ironsource.uh.a
    public void onNativeAdClicked() {
        this.smashListener.onNativeAdClicked();
    }

    @Override // com.ironsource.uh.a
    public void onNativeAdLoadFailed(String reason) {
        r.g(reason, "reason");
        this.smashListener.onNativeAdLoadFailed(new IronSourceError(510, "Load failed - " + reason));
    }

    @Override // com.ironsource.uh.a
    public void onNativeAdLoadSuccess(sh adData) {
        r.g(adData, "adData");
        this.smashListener.onNativeAdLoaded(new IronSourceNativeAdData(adData), this.binder);
    }

    @Override // com.ironsource.uh.a
    public void onNativeAdShown() {
        this.smashListener.onNativeAdShown();
    }
}
