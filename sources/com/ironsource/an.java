package com.ironsource;

import com.ironsource.mediationsdk.ads.nativead.AdapterNativeAdData;
import com.ironsource.mediationsdk.ads.nativead.internal.InternalNativeAdListener;
import com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.Placement;
/* loaded from: classes4.dex */
public final class an extends l2 {

    /* renamed from: a  reason: collision with root package name */
    private final InternalNativeAdListener f23325a;

    public an(InternalNativeAdListener mNativeAdListener) {
        kotlin.jvm.internal.r.g(mNativeAdListener, "mNativeAdListener");
        this.f23325a = mNativeAdListener;
    }

    @Override // com.ironsource.l2
    public void a(AdapterNativeAdData adapterNativeAdData, AdapterNativeAdViewBinder nativeAdViewBinder, AdInfo adInfo) {
        kotlin.jvm.internal.r.g(adapterNativeAdData, "adapterNativeAdData");
        kotlin.jvm.internal.r.g(nativeAdViewBinder, "nativeAdViewBinder");
        this.f23325a.onNativeAdLoaded(adInfo, adapterNativeAdData, nativeAdViewBinder);
    }

    @Override // com.ironsource.l2
    public void d(AdInfo adInfo) {
        this.f23325a.onNativeAdImpression(adInfo);
    }

    @Override // com.ironsource.l2
    public void a(IronSourceError ironSourceError) {
        this.f23325a.onNativeAdLoadFailed(ironSourceError);
    }

    @Override // com.ironsource.l2
    public void a(Placement placement, AdInfo adInfo) {
        kotlin.jvm.internal.r.g(placement, "placement");
        this.f23325a.onNativeAdClicked(adInfo);
    }
}
