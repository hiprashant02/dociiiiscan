package com.google.ads.mediation;

import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialListener;
/* compiled from: com.google.android.gms:play-services-ads-api@@24.2.0 */
/* loaded from: classes2.dex */
final class d extends FullScreenContentCallback {

    /* renamed from: a  reason: collision with root package name */
    final AbstractAdViewAdapter f16346a;

    /* renamed from: b  reason: collision with root package name */
    final MediationInterstitialListener f16347b;

    public d(AbstractAdViewAdapter abstractAdViewAdapter, MediationInterstitialListener mediationInterstitialListener) {
        this.f16346a = abstractAdViewAdapter;
        this.f16347b = mediationInterstitialListener;
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdDismissedFullScreenContent() {
        this.f16347b.onAdClosed(this.f16346a);
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdShowedFullScreenContent() {
        this.f16347b.onAdOpened(this.f16346a);
    }
}
