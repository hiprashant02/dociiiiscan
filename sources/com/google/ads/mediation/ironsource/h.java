package com.google.ads.mediation.ironsource;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.ironsourceads.interstitial.InterstitialAd;
import com.unity3d.ironsourceads.interstitial.InterstitialAdListener;
import com.unity3d.ironsourceads.interstitial.InterstitialAdLoader;
import com.unity3d.ironsourceads.interstitial.InterstitialAdLoaderListener;
import com.unity3d.ironsourceads.interstitial.InterstitialAdRequest;
/* compiled from: IronSourceRtbInterstitialAd.java */
/* loaded from: classes2.dex */
public class h implements MediationInterstitialAd, InterstitialAdLoaderListener, InterstitialAdListener {

    /* renamed from: a  reason: collision with root package name */
    private MediationInterstitialAdCallback f16410a;

    /* renamed from: b  reason: collision with root package name */
    private final MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> f16411b;

    /* renamed from: c  reason: collision with root package name */
    private final String f16412c;

    /* renamed from: d  reason: collision with root package name */
    private final String f16413d;

    /* renamed from: e  reason: collision with root package name */
    private InterstitialAd f16414e = null;

    /* renamed from: f  reason: collision with root package name */
    private final String f16415f;

    public h(MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> mediationAdLoadCallback) {
        this.f16412c = mediationInterstitialAdConfiguration.getServerParameters().getString("instanceId", "");
        this.f16413d = mediationInterstitialAdConfiguration.getBidResponse();
        this.f16415f = mediationInterstitialAdConfiguration.getWatermark();
        this.f16411b = mediationAdLoadCallback;
    }

    private void b(AdError adError) {
        Log.e(c.f16397a, adError.toString());
        MediationInterstitialAdCallback mediationInterstitialAdCallback = this.f16410a;
        if (mediationInterstitialAdCallback != null) {
            mediationInterstitialAdCallback.onAdFailedToShow(adError);
        }
    }

    public void a() {
        if (TextUtils.isEmpty(this.f16412c)) {
            this.f16411b.onFailure(aa.a.a(101, "Missing or invalid instance ID."));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("google_watermark", this.f16415f);
        InterstitialAdLoader.loadAd(new InterstitialAdRequest.Builder(this.f16412c, this.f16413d).withExtraParams(bundle).build(), this);
    }

    @Override // com.unity3d.ironsourceads.interstitial.InterstitialAdListener
    public void onInterstitialAdClicked(InterstitialAd interstitialAd) {
        MediationInterstitialAdCallback mediationInterstitialAdCallback = this.f16410a;
        if (mediationInterstitialAdCallback == null) {
            return;
        }
        mediationInterstitialAdCallback.reportAdClicked();
    }

    @Override // com.unity3d.ironsourceads.interstitial.InterstitialAdListener
    public void onInterstitialAdDismissed(InterstitialAd interstitialAd) {
        MediationInterstitialAdCallback mediationInterstitialAdCallback = this.f16410a;
        if (mediationInterstitialAdCallback == null) {
            return;
        }
        mediationInterstitialAdCallback.onAdClosed();
    }

    @Override // com.unity3d.ironsourceads.interstitial.InterstitialAdListener
    public void onInterstitialAdFailedToShow(InterstitialAd interstitialAd, IronSourceError ironSourceError) {
        b(aa.a.b(ironSourceError.getErrorCode(), ironSourceError.getErrorMessage()));
    }

    @Override // com.unity3d.ironsourceads.interstitial.InterstitialAdLoaderListener
    public void onInterstitialAdLoadFailed(IronSourceError ironSourceError) {
        Log.e(c.f16397a, ironSourceError.toString());
        this.f16411b.onFailure(aa.a.b(ironSourceError.getErrorCode(), ironSourceError.getErrorMessage()));
    }

    @Override // com.unity3d.ironsourceads.interstitial.InterstitialAdLoaderListener
    public void onInterstitialAdLoaded(InterstitialAd interstitialAd) {
        this.f16414e = interstitialAd;
        this.f16410a = this.f16411b.onSuccess(this);
    }

    @Override // com.unity3d.ironsourceads.interstitial.InterstitialAdListener
    public void onInterstitialAdShown(InterstitialAd interstitialAd) {
        MediationInterstitialAdCallback mediationInterstitialAdCallback = this.f16410a;
        if (mediationInterstitialAdCallback == null) {
            return;
        }
        mediationInterstitialAdCallback.onAdOpened();
        this.f16410a.reportAdImpression();
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAd
    public void showAd(Context context) {
        InterstitialAd interstitialAd = this.f16414e;
        if (interstitialAd == null) {
            b(aa.a.a(107, "ad is null"));
            return;
        }
        try {
            interstitialAd.setListener(this);
            this.f16414e.show((Activity) context);
        } catch (ClassCastException unused) {
            b(aa.a.a(102, "IronSource requires an Activity context to load ads."));
        }
    }
}
