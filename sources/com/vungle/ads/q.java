package com.vungle.ads;
/* compiled from: InterstitialAdListener.kt */
/* loaded from: classes2.dex */
public interface q extends n {
    @Override // com.vungle.ads.n, com.vungle.ads.i
    /* synthetic */ void onAdClicked(h hVar);

    @Override // com.vungle.ads.n, com.vungle.ads.i
    /* synthetic */ void onAdEnd(h hVar);

    @Override // com.vungle.ads.n, com.vungle.ads.i
    /* synthetic */ void onAdFailedToLoad(h hVar, VungleError vungleError);

    @Override // com.vungle.ads.n, com.vungle.ads.i
    /* synthetic */ void onAdFailedToPlay(h hVar, VungleError vungleError);

    @Override // com.vungle.ads.n, com.vungle.ads.i
    /* synthetic */ void onAdImpression(h hVar);

    @Override // com.vungle.ads.n, com.vungle.ads.i
    /* synthetic */ void onAdLeftApplication(h hVar);

    @Override // com.vungle.ads.n, com.vungle.ads.i
    /* synthetic */ void onAdLoaded(h hVar);

    @Override // com.vungle.ads.n, com.vungle.ads.i
    /* synthetic */ void onAdStart(h hVar);
}
