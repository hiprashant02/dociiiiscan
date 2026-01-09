package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.sdk.LevelPlayBannerListener;
import com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoBaseListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoManualListener;
import java.util.List;
/* loaded from: classes4.dex */
public final class nu {

    /* renamed from: a  reason: collision with root package name */
    private final eu f26420a;

    /* loaded from: classes4.dex */
    public static final class a implements LevelPlayInterstitialListener {
        a() {
        }

        @Override // com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener
        public void onAdClicked(AdInfo adInfo) {
            nu.this.a(ou.f26553f, IronSource.AD_UNIT.INTERSTITIAL, ru.f26952a.a(adInfo));
        }

        @Override // com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener
        public void onAdClosed(AdInfo adInfo) {
            nu.this.a(ou.f26554g, IronSource.AD_UNIT.INTERSTITIAL, ru.f26952a.a(adInfo));
        }

        @Override // com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener
        public void onAdLoadFailed(IronSourceError ironSourceError) {
            String str;
            nu nuVar = nu.this;
            IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.INTERSTITIAL;
            ru ruVar = ru.f26952a;
            Object[] objArr = new Object[1];
            if (ironSourceError != null) {
                str = ironSourceError.getErrorMessage();
            } else {
                str = null;
            }
            objArr[0] = str;
            nuVar.a(ou.f26549b, ad_unit, ruVar.a(objArr));
        }

        @Override // com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener
        public void onAdOpened(AdInfo adInfo) {
            nu.this.a(ou.f26550c, IronSource.AD_UNIT.INTERSTITIAL, ru.f26952a.a(adInfo));
        }

        @Override // com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener
        public void onAdReady(AdInfo adInfo) {
            nu.this.a(ou.f26548a, IronSource.AD_UNIT.INTERSTITIAL, ru.f26952a.a(adInfo));
        }

        @Override // com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener
        public void onAdShowFailed(IronSourceError ironSourceError, AdInfo adInfo) {
            String str;
            nu nuVar = nu.this;
            IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.INTERSTITIAL;
            ru ruVar = ru.f26952a;
            Object[] objArr = new Object[2];
            if (ironSourceError != null) {
                str = ironSourceError.getErrorMessage();
            } else {
                str = null;
            }
            objArr[0] = str;
            objArr[1] = adInfo;
            nuVar.a(ou.f26552e, ad_unit, ruVar.a(objArr));
        }

        @Override // com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener
        public void onAdShowSucceeded(AdInfo adInfo) {
            nu.this.a(ou.f26551d, IronSource.AD_UNIT.INTERSTITIAL, ru.f26952a.a(adInfo));
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements LevelPlayRewardedVideoManualListener, LevelPlayRewardedVideoListener {
        b() {
        }

        @Override // com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoListener
        public void onAdAvailable(AdInfo adInfo) {
            nu.this.a(ou.f26555h, IronSource.AD_UNIT.REWARDED_VIDEO, ru.f26952a.a(adInfo));
        }

        @Override // com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoBaseListener
        public void onAdClicked(Placement placement, AdInfo adInfo) {
            nu.this.a(ou.f26553f, IronSource.AD_UNIT.REWARDED_VIDEO, ru.f26952a.a(mu.f26240a.a(placement), adInfo));
        }

        @Override // com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoBaseListener
        public void onAdClosed(AdInfo adInfo) {
            nu.this.a(ou.f26554g, IronSource.AD_UNIT.REWARDED_VIDEO, ru.f26952a.a(adInfo));
        }

        @Override // com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoManualListener
        public void onAdLoadFailed(IronSourceError ironSourceError) {
            String str;
            nu nuVar = nu.this;
            IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.REWARDED_VIDEO;
            ru ruVar = ru.f26952a;
            Object[] objArr = new Object[1];
            if (ironSourceError != null) {
                str = ironSourceError.getErrorMessage();
            } else {
                str = null;
            }
            objArr[0] = str;
            nuVar.a(ou.f26549b, ad_unit, ruVar.a(objArr));
        }

        @Override // com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoBaseListener
        public void onAdOpened(AdInfo adInfo) {
            nu.this.a(ou.f26550c, IronSource.AD_UNIT.REWARDED_VIDEO, ru.f26952a.a(adInfo));
        }

        @Override // com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoManualListener
        public void onAdReady(AdInfo adInfo) {
            nu.this.a(ou.f26548a, IronSource.AD_UNIT.REWARDED_VIDEO, ru.f26952a.a(adInfo));
        }

        @Override // com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoBaseListener
        public void onAdRewarded(Placement placement, AdInfo adInfo) {
            nu.this.a(ou.f26556i, IronSource.AD_UNIT.REWARDED_VIDEO, ru.f26952a.a(mu.f26240a.a(placement), adInfo));
        }

        @Override // com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoBaseListener
        public void onAdShowFailed(IronSourceError ironSourceError, AdInfo adInfo) {
            String str;
            nu nuVar = nu.this;
            IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.REWARDED_VIDEO;
            ru ruVar = ru.f26952a;
            Object[] objArr = new Object[2];
            if (ironSourceError != null) {
                str = ironSourceError.getErrorMessage();
            } else {
                str = null;
            }
            objArr[0] = str;
            objArr[1] = adInfo;
            nuVar.a(ou.f26552e, ad_unit, ruVar.a(objArr));
        }

        @Override // com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoListener
        public void onAdUnavailable() {
            nu.this.a(ou.f26561n, IronSource.AD_UNIT.REWARDED_VIDEO, ru.f26952a.a(new Object[0]));
        }
    }

    /* loaded from: classes4.dex */
    public static final class c implements LevelPlayBannerListener {
        c() {
        }

        @Override // com.ironsource.mediationsdk.sdk.LevelPlayBannerListener
        public void onAdClicked(AdInfo adInfo) {
            nu.this.a(ou.f26553f, IronSource.AD_UNIT.BANNER, ru.f26952a.a(adInfo));
        }

        @Override // com.ironsource.mediationsdk.sdk.LevelPlayBannerListener
        public void onAdLeftApplication(AdInfo adInfo) {
            nu.this.a(ou.f26558k, IronSource.AD_UNIT.BANNER, ru.f26952a.a(adInfo));
        }

        @Override // com.ironsource.mediationsdk.sdk.LevelPlayBannerListener
        public void onAdLoadFailed(IronSourceError ironSourceError) {
            String str;
            nu nuVar = nu.this;
            IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.BANNER;
            ru ruVar = ru.f26952a;
            Object[] objArr = new Object[1];
            if (ironSourceError != null) {
                str = ironSourceError.getErrorMessage();
            } else {
                str = null;
            }
            objArr[0] = str;
            nuVar.a(ou.f26549b, ad_unit, ruVar.a(objArr));
        }

        @Override // com.ironsource.mediationsdk.sdk.LevelPlayBannerListener
        public void onAdLoaded(AdInfo adInfo) {
            nu.this.a(ou.f26557j, IronSource.AD_UNIT.BANNER, ru.f26952a.a(adInfo));
        }

        @Override // com.ironsource.mediationsdk.sdk.LevelPlayBannerListener
        public void onAdScreenDismissed(AdInfo adInfo) {
            nu.this.a(ou.f26560m, IronSource.AD_UNIT.BANNER, ru.f26952a.a(adInfo));
        }

        @Override // com.ironsource.mediationsdk.sdk.LevelPlayBannerListener
        public void onAdScreenPresented(AdInfo adInfo) {
            nu.this.a(ou.f26559l, IronSource.AD_UNIT.BANNER, ru.f26952a.a(adInfo));
        }
    }

    public nu(eu javaScriptEvaluator) {
        kotlin.jvm.internal.r.g(javaScriptEvaluator, "javaScriptEvaluator");
        this.f26420a = javaScriptEvaluator;
    }

    private final void b() {
        mu muVar = mu.f26240a;
        muVar.a((LevelPlayInterstitialListener) null);
        muVar.a((LevelPlayRewardedVideoBaseListener) null);
        muVar.a((LevelPlayBannerListener) null);
    }

    private final void c() {
        mu.f26240a.i();
    }

    public final void a() {
        b();
        c();
    }

    public final void d() {
        mu muVar = mu.f26240a;
        muVar.a(new a());
        muVar.a(new b());
        muVar.a(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, IronSource.AD_UNIT ad_unit, List<? extends Object> list) {
        this.f26420a.a(str, ad_unit, list);
    }
}
