package com.vungle.mediation;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.Keep;
import com.google.ads.mediation.vungle.VungleMediationAdapter;
import com.google.ads.mediation.vungle.c;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.mediation.MediationAdRequest;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationBannerListener;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialListener;
import com.vungle.ads.VungleError;
import com.vungle.ads.c0;
import com.vungle.ads.e0;
import com.vungle.ads.g;
import com.vungle.ads.h;
import com.vungle.ads.p;
import com.vungle.ads.q;
@Keep
/* loaded from: classes5.dex */
public class VungleInterstitialAdapter extends VungleMediationAdapter implements MediationInterstitialAdapter, MediationBannerAdapter {
    private e0 bannerAdView;
    private RelativeLayout bannerLayout;
    private p interstitialAd;
    private MediationBannerListener mediationBannerListener;
    private MediationInterstitialListener mediationInterstitialListener;

    /* loaded from: classes5.dex */
    class a implements c.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f41097a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f41098b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ com.vungle.ads.b f41099c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ MediationInterstitialListener f41100d;

        a(Context context, String str, com.vungle.ads.b bVar, MediationInterstitialListener mediationInterstitialListener) {
            this.f41097a = context;
            this.f41098b = str;
            this.f41099c = bVar;
            this.f41100d = mediationInterstitialListener;
        }

        @Override // com.google.ads.mediation.vungle.c.a
        public void a(AdError adError) {
            this.f41100d.onAdFailedToLoad(VungleInterstitialAdapter.this, adError);
            Log.w(VungleMediationAdapter.TAG, adError.toString());
        }

        @Override // com.google.ads.mediation.vungle.c.a
        public void b() {
            VungleInterstitialAdapter.this.interstitialAd = new p(this.f41097a, this.f41098b, this.f41099c);
            VungleInterstitialAdapter.this.interstitialAd.setAdListener(new d());
            VungleInterstitialAdapter.this.interstitialAd.load(null);
        }
    }

    /* loaded from: classes5.dex */
    class b implements c.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f41102a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ AdSize f41103b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ c0 f41104c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ String f41105d;

        b(Context context, AdSize adSize, c0 c0Var, String str) {
            this.f41102a = context;
            this.f41103b = adSize;
            this.f41104c = c0Var;
            this.f41105d = str;
        }

        @Override // com.google.ads.mediation.vungle.c.a
        public void a(AdError adError) {
            Log.w(VungleMediationAdapter.TAG, adError.toString());
            if (VungleInterstitialAdapter.this.mediationBannerListener != null) {
                VungleInterstitialAdapter.this.mediationBannerListener.onAdFailedToLoad(VungleInterstitialAdapter.this, adError);
            }
        }

        @Override // com.google.ads.mediation.vungle.c.a
        public void b() {
            VungleInterstitialAdapter.this.bannerLayout = new RelativeLayout(this.f41102a);
            int heightInPixels = this.f41103b.getHeightInPixels(this.f41102a);
            if (heightInPixels <= 0) {
                heightInPixels = Math.round(this.f41104c.getHeight() * this.f41102a.getResources().getDisplayMetrics().density);
            }
            VungleInterstitialAdapter.this.bannerLayout.setLayoutParams(new RelativeLayout.LayoutParams(this.f41103b.getWidthInPixels(this.f41102a), heightInPixels));
            VungleInterstitialAdapter.this.bannerAdView = new e0(this.f41102a, this.f41105d, this.f41104c);
            VungleInterstitialAdapter.this.bannerAdView.setAdListener(new c());
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(14, -1);
            layoutParams.addRule(15, -1);
            VungleInterstitialAdapter.this.bannerLayout.addView(VungleInterstitialAdapter.this.bannerAdView, layoutParams);
            VungleInterstitialAdapter.this.bannerAdView.load(null);
        }
    }

    /* loaded from: classes5.dex */
    private class c implements g {
        @Override // com.vungle.ads.g, com.vungle.ads.i
        public void onAdClicked(h hVar) {
            if (VungleInterstitialAdapter.this.mediationBannerListener != null) {
                VungleInterstitialAdapter.this.mediationBannerListener.onAdClicked(VungleInterstitialAdapter.this);
                VungleInterstitialAdapter.this.mediationBannerListener.onAdOpened(VungleInterstitialAdapter.this);
            }
        }

        @Override // com.vungle.ads.g, com.vungle.ads.i
        public void onAdFailedToLoad(h hVar, VungleError vungleError) {
            AdError adError = VungleMediationAdapter.getAdError(vungleError);
            Log.w(VungleMediationAdapter.TAG, adError.toString());
            if (VungleInterstitialAdapter.this.mediationBannerListener != null) {
                VungleInterstitialAdapter.this.mediationBannerListener.onAdFailedToLoad(VungleInterstitialAdapter.this, adError);
            }
        }

        @Override // com.vungle.ads.g, com.vungle.ads.i
        public void onAdFailedToPlay(h hVar, VungleError vungleError) {
            Log.w(VungleMediationAdapter.TAG, VungleMediationAdapter.getAdError(vungleError).toString());
        }

        @Override // com.vungle.ads.g, com.vungle.ads.i
        public void onAdLeftApplication(h hVar) {
            if (VungleInterstitialAdapter.this.mediationBannerListener != null) {
                VungleInterstitialAdapter.this.mediationBannerListener.onAdLeftApplication(VungleInterstitialAdapter.this);
            }
        }

        @Override // com.vungle.ads.g, com.vungle.ads.i
        public void onAdLoaded(h hVar) {
            if (VungleInterstitialAdapter.this.mediationBannerListener != null) {
                VungleInterstitialAdapter.this.mediationBannerListener.onAdLoaded(VungleInterstitialAdapter.this);
            }
        }

        private c() {
        }

        @Override // com.vungle.ads.g, com.vungle.ads.i
        public void onAdEnd(h hVar) {
        }

        @Override // com.vungle.ads.g, com.vungle.ads.i
        public void onAdImpression(h hVar) {
        }

        @Override // com.vungle.ads.g, com.vungle.ads.i
        public void onAdStart(h hVar) {
        }
    }

    /* loaded from: classes5.dex */
    private class d implements q {
        @Override // com.vungle.ads.q, com.vungle.ads.n, com.vungle.ads.i
        public void onAdClicked(h hVar) {
            if (VungleInterstitialAdapter.this.mediationInterstitialListener != null) {
                VungleInterstitialAdapter.this.mediationInterstitialListener.onAdClicked(VungleInterstitialAdapter.this);
            }
        }

        @Override // com.vungle.ads.q, com.vungle.ads.n, com.vungle.ads.i
        public void onAdEnd(h hVar) {
            if (VungleInterstitialAdapter.this.mediationInterstitialListener != null) {
                VungleInterstitialAdapter.this.mediationInterstitialListener.onAdClosed(VungleInterstitialAdapter.this);
            }
        }

        @Override // com.vungle.ads.q, com.vungle.ads.n, com.vungle.ads.i
        public void onAdFailedToLoad(h hVar, VungleError vungleError) {
            AdError adError = VungleMediationAdapter.getAdError(vungleError);
            Log.w(VungleMediationAdapter.TAG, adError.toString());
            if (VungleInterstitialAdapter.this.mediationInterstitialListener != null) {
                VungleInterstitialAdapter.this.mediationInterstitialListener.onAdFailedToLoad(VungleInterstitialAdapter.this, adError);
            }
        }

        @Override // com.vungle.ads.q, com.vungle.ads.n, com.vungle.ads.i
        public void onAdFailedToPlay(h hVar, VungleError vungleError) {
            Log.w(VungleMediationAdapter.TAG, VungleMediationAdapter.getAdError(vungleError).toString());
        }

        @Override // com.vungle.ads.q, com.vungle.ads.n, com.vungle.ads.i
        public void onAdLeftApplication(h hVar) {
            if (VungleInterstitialAdapter.this.mediationInterstitialListener != null) {
                VungleInterstitialAdapter.this.mediationInterstitialListener.onAdLeftApplication(VungleInterstitialAdapter.this);
            }
        }

        @Override // com.vungle.ads.q, com.vungle.ads.n, com.vungle.ads.i
        public void onAdLoaded(h hVar) {
            if (VungleInterstitialAdapter.this.mediationInterstitialListener != null) {
                VungleInterstitialAdapter.this.mediationInterstitialListener.onAdLoaded(VungleInterstitialAdapter.this);
            }
        }

        @Override // com.vungle.ads.q, com.vungle.ads.n, com.vungle.ads.i
        public void onAdStart(h hVar) {
            if (VungleInterstitialAdapter.this.mediationInterstitialListener != null) {
                VungleInterstitialAdapter.this.mediationInterstitialListener.onAdOpened(VungleInterstitialAdapter.this);
            }
        }

        private d() {
        }

        @Override // com.vungle.ads.q, com.vungle.ads.n, com.vungle.ads.i
        public void onAdImpression(h hVar) {
        }
    }

    public static c0 getVungleBannerAdSizeFromGoogleAdSize(AdSize adSize, String str) {
        c0 validAdSizeFromSize = c0.getValidAdSizeFromSize(adSize.getWidth(), adSize.getHeight(), str);
        String str2 = VungleMediationAdapter.TAG;
        Log.d(str2, "The requested ad size: " + adSize + "; placementId=" + str + "; vngAdSize=" + validAdSizeFromSize);
        return validAdSizeFromSize;
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    public View getBannerView() {
        String str = VungleMediationAdapter.TAG;
        Log.d(str, "getBannerView # instance: " + hashCode());
        return this.bannerLayout;
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdapter
    public void onDestroy() {
        String str = VungleMediationAdapter.TAG;
        Log.d(str, "onDestroy: " + hashCode());
        if (this.bannerAdView != null) {
            this.bannerLayout.removeAllViews();
            this.bannerAdView.finishAd();
            this.bannerAdView = null;
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    public void requestBannerAd(Context context, MediationBannerListener mediationBannerListener, Bundle bundle, AdSize adSize, MediationAdRequest mediationAdRequest, Bundle bundle2) {
        this.mediationBannerListener = mediationBannerListener;
        String string = bundle.getString("appid");
        if (TextUtils.isEmpty(string)) {
            AdError adError = new AdError(101, "Failed to load waterfall banner ad from Liftoff Monetize. Missing or invalid App ID configured for this ad source instance in the AdMob or Ad Manager UI.", VungleMediationAdapter.ERROR_DOMAIN);
            Log.w(VungleMediationAdapter.TAG, adError.toString());
            mediationBannerListener.onAdFailedToLoad(this, adError);
            return;
        }
        com.google.ads.mediation.vungle.c.a().c(mediationAdRequest.taggedForChildDirectedTreatment());
        String string2 = bundle.getString("placementID");
        if (TextUtils.isEmpty(string2)) {
            AdError adError2 = new AdError(101, "Failed to load waterfall banner ad from Liftoff Monetize. Missing or invalid Placement ID configured for this ad source instance in the AdMob or Ad Manager UI.", VungleMediationAdapter.ERROR_DOMAIN);
            Log.w(VungleMediationAdapter.TAG, adError2.toString());
            mediationBannerListener.onAdFailedToLoad(this, adError2);
            return;
        }
        c0 vungleBannerAdSizeFromGoogleAdSize = getVungleBannerAdSizeFromGoogleAdSize(adSize, string2);
        String str = VungleMediationAdapter.TAG;
        Log.d(str, "requestBannerAd for Placement: " + string2 + " ### Adapter instance: " + hashCode());
        com.google.ads.mediation.vungle.c.a().b(string, context, new b(context, adSize, vungleBannerAdSizeFromGoogleAdSize, string2));
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void requestInterstitialAd(Context context, MediationInterstitialListener mediationInterstitialListener, Bundle bundle, MediationAdRequest mediationAdRequest, Bundle bundle2) {
        this.mediationInterstitialListener = mediationInterstitialListener;
        String string = bundle.getString("appid");
        if (TextUtils.isEmpty(string)) {
            AdError adError = new AdError(101, "Failed to load waterfall interstitial ad from Liftoff Monetize. Missing or invalid App ID configured for this ad source instance in the AdMob or Ad Manager UI.", VungleMediationAdapter.ERROR_DOMAIN);
            Log.w(VungleMediationAdapter.TAG, adError.toString());
            mediationInterstitialListener.onAdFailedToLoad(this, adError);
            return;
        }
        String string2 = bundle.getString("placementID");
        if (TextUtils.isEmpty(string2)) {
            AdError adError2 = new AdError(101, "Failed to load waterfall interstitial ad from Liftoff Monetize. Missing or invalid Placement ID configured for this ad source instance in the AdMob or Ad Manager UI.", VungleMediationAdapter.ERROR_DOMAIN);
            Log.w(VungleMediationAdapter.TAG, adError2.toString());
            mediationInterstitialListener.onAdFailedToLoad(this, adError2);
            return;
        }
        com.google.ads.mediation.vungle.c.a().c(mediationAdRequest.taggedForChildDirectedTreatment());
        com.vungle.ads.b bVar = new com.vungle.ads.b();
        if (bundle2 != null && bundle2.containsKey("adOrientation")) {
            bVar.setAdOrientation(bundle2.getInt("adOrientation", 2));
        }
        com.google.ads.mediation.vungle.c.a().b(string, context, new a(context, string2, bVar, mediationInterstitialListener));
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void showInterstitial() {
        p pVar = this.interstitialAd;
        if (pVar != null) {
            pVar.play(null);
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdapter
    public void onPause() {
    }

    @Override // com.google.android.gms.ads.mediation.MediationAdapter
    public void onResume() {
    }
}
