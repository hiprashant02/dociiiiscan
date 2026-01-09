package com.bytedance.sdk.openadsdk.QlQ;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.jC.jC;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.component.utils.pIU;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.Ry.QlQ.tU;
import com.bytedance.sdk.openadsdk.Ry.tU.QlQ;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.api.factory.IADLoader;
import com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeRequest;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenRequest;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedRequest;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.jC.ISU;
import com.bytedance.sdk.openadsdk.utils.xD;
import java.lang.reflect.Method;
/* loaded from: classes.dex */
public class Ry implements IADTypeLoaderFactory {
    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGBannerRequest, PAGBannerAdLoadListener> createBannerAdLoader() {
        return new IADLoader<PAGBannerRequest, PAGBannerAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.QlQ.Ry.2
            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* renamed from: Ry */
            public void loadAd(String str, PAGBannerRequest pAGBannerRequest, PAGBannerAdLoadListener pAGBannerAdLoadListener) {
                if (com.bytedance.sdk.openadsdk.Ry.Ry.Ry(str, pAGBannerRequest, pAGBannerAdLoadListener)) {
                    return;
                }
                AdSlot.Builder codeId = new AdSlot.Builder().setCodeId(str);
                com.bytedance.sdk.openadsdk.Ry.Ry.Ry(codeId, pAGBannerRequest);
                if (!TextUtils.isEmpty(pAGBannerRequest.getAdString())) {
                    codeId.withBid(pAGBannerRequest.getAdString());
                }
                PAGBannerSize adSize = pAGBannerRequest.getAdSize();
                if (adSize != null) {
                    codeId.setExpressViewAcceptedSize(adSize.getWidth(), adSize.getHeight());
                }
                final AdSlot build = codeId.setRequestExtraMap(pAGBannerRequest.getExtraInfo()).build();
                final com.bytedance.sdk.openadsdk.Ry.Ry.Ry ry = new com.bytedance.sdk.openadsdk.Ry.Ry.Ry(pAGBannerAdLoadListener);
                com.bytedance.sdk.openadsdk.Ry.Ry.Ry(new jC("loadBannerExpressAd") { // from class: com.bytedance.sdk.openadsdk.QlQ.Ry.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!FtF.LbE().pjf() && xD.vv()) {
                            ry.onError(-18, "Blind mode does not allow requesting ads");
                        } else if (com.bytedance.sdk.openadsdk.Ry.Ry.Ry(ry)) {
                        } else {
                            AdSlot adSlot = build;
                            if (adSlot == null) {
                                ry.onError(-4, "adslot is null");
                                return;
                            }
                            adSlot.setNativeAdType(1);
                            build.setDurationSlotType(1);
                            ISU.Ry(FtF.Ry()).Ry(build, 1, ry, 5000);
                        }
                    }
                }, ry, build);
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGInterstitialRequest, PAGInterstitialAdLoadListener> createInterstitialAdLoader() {
        return new IADLoader<PAGInterstitialRequest, PAGInterstitialAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.QlQ.Ry.5
            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* renamed from: Ry */
            public void loadAd(String str, PAGInterstitialRequest pAGInterstitialRequest, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
                if (com.bytedance.sdk.openadsdk.Ry.Ry.Ry(str, pAGInterstitialRequest, pAGInterstitialAdLoadListener)) {
                    return;
                }
                AdSlot.Builder codeId = new AdSlot.Builder().setRequestExtraMap(pAGInterstitialRequest.getExtraInfo()).setCodeId(str);
                com.bytedance.sdk.openadsdk.Ry.Ry.Ry(codeId, pAGInterstitialRequest);
                if (!TextUtils.isEmpty(pAGInterstitialRequest.getAdString())) {
                    codeId.withBid(pAGInterstitialRequest.getAdString());
                }
                final AdSlot build = codeId.build();
                final com.bytedance.sdk.openadsdk.Ry.zJ.Ry ry = new com.bytedance.sdk.openadsdk.Ry.zJ.Ry(pAGInterstitialAdLoadListener);
                com.bytedance.sdk.openadsdk.Ry.Ry.Ry(new jC("loadInterstitialAd") { // from class: com.bytedance.sdk.openadsdk.QlQ.Ry.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!FtF.LbE().pjf() && xD.vv()) {
                            ry.onError(-18, "Blind mode does not allow requesting ads");
                        } else if (com.bytedance.sdk.openadsdk.Ry.Ry.Ry(ry)) {
                        } else {
                            if (build == null) {
                                ry.onError(-4, "adslot is null");
                                return;
                            }
                            try {
                                Method Ry = pIU.Ry("com.bytedance.sdk.openadsdk.TTC3Proxy", "loadFull", Context.class, AdSlot.class, PAGInterstitialAdLoadListener.class);
                                if (Ry != null) {
                                    Ry.invoke(null, FtF.Ry(), build, ry);
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    }
                }, ry, build);
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGNativeRequest, PAGNativeAdLoadListener> createNativeAdLoader() {
        return new IADLoader<PAGNativeRequest, PAGNativeAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.QlQ.Ry.3
            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* renamed from: Ry */
            public void loadAd(String str, PAGNativeRequest pAGNativeRequest, PAGNativeAdLoadListener pAGNativeAdLoadListener) {
                String str2;
                if (com.bytedance.sdk.openadsdk.Ry.Ry.Ry(str, pAGNativeRequest, pAGNativeAdLoadListener)) {
                    return;
                }
                final QlQ qlQ = new QlQ(pAGNativeAdLoadListener);
                AdSlot.Builder codeId = new AdSlot.Builder().setCodeId(str);
                if (pAGNativeRequest != null) {
                    str2 = pAGNativeRequest.getAdString();
                } else {
                    str2 = null;
                }
                AdSlot.Builder withBid = codeId.withBid(str2);
                com.bytedance.sdk.openadsdk.Ry.Ry.Ry(withBid, pAGNativeRequest);
                final AdSlot build = withBid.setRequestExtraMap(pAGNativeRequest.getExtraInfo()).build();
                com.bytedance.sdk.openadsdk.Ry.Ry.Ry(new jC("loadFeedAd") { // from class: com.bytedance.sdk.openadsdk.QlQ.Ry.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!FtF.LbE().pjf() && xD.vv()) {
                            qlQ.onError(-18, "Blind mode does not allow requesting ads");
                        } else if (com.bytedance.sdk.openadsdk.Ry.Ry.Ry(qlQ)) {
                        } else {
                            if (build == null) {
                                qlQ.onError(-4, "adslot is null");
                                return;
                            }
                            try {
                                Method Ry = pIU.Ry("com.bytedance.sdk.openadsdk.TTC5Proxy", "loadFeed", Context.class, AdSlot.class, PAGNativeAdLoadListener.class);
                                if (Ry != null) {
                                    Ry.invoke(null, FtF.Ry(), build, qlQ);
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    }
                }, qlQ, build);
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGAppOpenRequest, PAGAppOpenAdLoadListener> createOpenAdLoader() {
        return new IADLoader<PAGAppOpenRequest, PAGAppOpenAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.QlQ.Ry.1
            private int tU;

            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* renamed from: Ry */
            public void loadAd(String str, PAGAppOpenRequest pAGAppOpenRequest, PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener) {
                if (com.bytedance.sdk.openadsdk.Ry.Ry.Ry(str, pAGAppOpenRequest, pAGAppOpenAdLoadListener)) {
                    return;
                }
                AdSlot.Builder builder = new AdSlot.Builder();
                com.bytedance.sdk.openadsdk.Ry.Ry.Ry(builder, pAGAppOpenRequest);
                if (!TextUtils.isEmpty(pAGAppOpenRequest.getAdString())) {
                    builder.withBid(pAGAppOpenRequest.getAdString());
                }
                final AdSlot build = builder.setCodeId(str).setRequestExtraMap(pAGAppOpenRequest.getExtraInfo()).build();
                this.tU = pAGAppOpenRequest.getTimeout();
                final com.bytedance.sdk.openadsdk.Ry.LbE.Ry ry = new com.bytedance.sdk.openadsdk.Ry.LbE.Ry(pAGAppOpenAdLoadListener);
                com.bytedance.sdk.openadsdk.Ry.Ry.Ry(new jC("loadSplashAd") { // from class: com.bytedance.sdk.openadsdk.QlQ.Ry.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            if (!FtF.LbE().pjf() && xD.vv()) {
                                ry.onError(-18, "Blind mode does not allow requesting ads");
                            } else if (com.bytedance.sdk.openadsdk.Ry.Ry.Ry(ry)) {
                            } else {
                                if (build == null) {
                                    ry.onError(-4, "adslot is null");
                                    return;
                                }
                                Method Ry = pIU.Ry("com.bytedance.sdk.openadsdk.TTC2Proxy", "load", Context.class, AdSlot.class, PAGAppOpenAdLoadListener.class, Integer.TYPE);
                                if (Ry != null) {
                                    Ry.invoke(null, FtF.Ry(), build, ry, Integer.valueOf(AnonymousClass1.this.tU));
                                }
                            }
                        } catch (Throwable th2) {
                            AC.Ry("ADNFactory", "open component maybe not exist, please check", th2);
                        }
                    }
                }, ry, build);
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGRewardedRequest, PAGRewardedAdLoadListener> createRewardAdLoader() {
        return new IADLoader<PAGRewardedRequest, PAGRewardedAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.QlQ.Ry.4
            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* renamed from: Ry */
            public void loadAd(String str, PAGRewardedRequest pAGRewardedRequest, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
                if (com.bytedance.sdk.openadsdk.Ry.Ry.Ry(str, pAGRewardedRequest, pAGRewardedAdLoadListener)) {
                    return;
                }
                AdSlot.Builder codeId = new AdSlot.Builder().setCodeId(str);
                if (!TextUtils.isEmpty(pAGRewardedRequest.getAdString())) {
                    codeId.withBid(pAGRewardedRequest.getAdString());
                }
                com.bytedance.sdk.openadsdk.Ry.Ry.Ry(codeId, pAGRewardedRequest);
                final AdSlot build = codeId.setRequestExtraMap(pAGRewardedRequest.getExtraInfo()).build();
                final tU tUVar = new tU(pAGRewardedAdLoadListener);
                com.bytedance.sdk.openadsdk.Ry.Ry.Ry(new jC("loadRewardVideoAd") { // from class: com.bytedance.sdk.openadsdk.QlQ.Ry.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!FtF.LbE().pjf() && xD.vv()) {
                            tUVar.onError(-18, "Blind mode does not allow requesting ads");
                        } else if (com.bytedance.sdk.openadsdk.Ry.Ry.Ry(tUVar)) {
                        } else {
                            if (build == null) {
                                tUVar.onError(-4, "adslot is null");
                                return;
                            }
                            try {
                                Method Ry = pIU.Ry("com.bytedance.sdk.openadsdk.TTC3Proxy", "loadReward", Context.class, AdSlot.class, PAGRewardedAdLoadListener.class);
                                if (Ry != null) {
                                    Ry.invoke(null, FtF.Ry(), build, tUVar);
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    }
                }, tUVar, build);
            }
        };
    }
}
