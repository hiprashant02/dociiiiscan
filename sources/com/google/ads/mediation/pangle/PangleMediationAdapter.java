package com.google.ads.mediation.pangle;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import ca.e;
import com.bytedance.sdk.openadsdk.api.PAGConstant;
import com.bytedance.sdk.openadsdk.api.init.BiddingTokenCallback;
import com.google.ads.mediation.pangle.b;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.VersionInfo;
import com.google.android.gms.ads.mediation.InitializationCompleteCallback;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAd;
import com.google.android.gms.ads.mediation.MediationAppOpenAdCallback;
import com.google.android.gms.ads.mediation.MediationAppOpenAdConfiguration;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import com.google.android.gms.ads.mediation.MediationConfiguration;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;
import com.google.android.gms.ads.mediation.rtb.RtbSignalData;
import com.google.android.gms.ads.mediation.rtb.SignalCallbacks;
import java.util.HashSet;
import java.util.List;
/* loaded from: classes2.dex */
public class PangleMediationAdapter extends RtbAdapter {
    public static final String TAG = "PangleMediationAdapter";

    /* renamed from: j  reason: collision with root package name */
    private static int f16423j = -1;

    /* renamed from: k  reason: collision with root package name */
    private static int f16424k = -1;

    /* renamed from: a  reason: collision with root package name */
    private final com.google.ads.mediation.pangle.b f16425a = com.google.ads.mediation.pangle.b.a();

    /* renamed from: b  reason: collision with root package name */
    private final d f16426b;

    /* renamed from: c  reason: collision with root package name */
    private final com.google.ads.mediation.pangle.a f16427c;

    /* renamed from: d  reason: collision with root package name */
    private final c f16428d;

    /* renamed from: e  reason: collision with root package name */
    private ca.a f16429e;

    /* renamed from: f  reason: collision with root package name */
    private ca.b f16430f;

    /* renamed from: g  reason: collision with root package name */
    private ca.c f16431g;

    /* renamed from: h  reason: collision with root package name */
    private ca.d f16432h;

    /* renamed from: i  reason: collision with root package name */
    private e f16433i;

    /* loaded from: classes2.dex */
    class a implements BiddingTokenCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SignalCallbacks f16434a;

        a(SignalCallbacks signalCallbacks) {
            this.f16434a = signalCallbacks;
        }

        @Override // com.bytedance.sdk.openadsdk.api.init.BiddingTokenCallback
        public void onBiddingTokenCollected(String str) {
            this.f16434a.onSuccess(str);
        }
    }

    /* loaded from: classes2.dex */
    class b implements b.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InitializationCompleteCallback f16436a;

        b(InitializationCompleteCallback initializationCompleteCallback) {
            this.f16436a = initializationCompleteCallback;
        }

        @Override // com.google.ads.mediation.pangle.b.a
        public void a(AdError adError) {
            Log.w(PangleMediationAdapter.TAG, adError.toString());
            this.f16436a.onInitializationFailed(adError.getMessage());
        }

        @Override // com.google.ads.mediation.pangle.b.a
        public void b() {
            this.f16436a.onInitializationSucceeded();
        }
    }

    public PangleMediationAdapter() {
        d dVar = new d();
        this.f16426b = dVar;
        this.f16427c = new com.google.ads.mediation.pangle.a();
        this.f16428d = new c(dVar);
    }

    static void a(@PAGConstant.PAGDoNotSellType int i10, d dVar) {
        if (i10 != 0 && i10 != 1 && i10 != -1) {
            Log.w(TAG, "Invalid CCPA value. Pangle SDK only accepts -1, 0 or 1.");
            return;
        }
        if (dVar.d()) {
            dVar.k(i10);
        }
        f16424k = i10;
    }

    static void b(@PAGConstant.PAGGDPRConsentType int i10, d dVar) {
        if (i10 != 1 && i10 != 0 && i10 != -1) {
            Log.w(TAG, "Invalid GDPR value. Pangle SDK only accepts -1, 0 or 1.");
            return;
        }
        if (dVar.d()) {
            dVar.l(i10);
        }
        f16423j = i10;
    }

    public static int getDoNotSell() {
        return f16424k;
    }

    public static int getGDPRConsent() {
        return f16423j;
    }

    public static void setDoNotSell(@PAGConstant.PAGDoNotSellType int i10) {
        a(i10, new d());
    }

    public static void setGDPRConsent(@PAGConstant.PAGGDPRConsentType int i10) {
        b(i10, new d());
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void collectSignals(RtbSignalData rtbSignalData, SignalCallbacks signalCallbacks) {
        Bundle networkExtras = rtbSignalData.getNetworkExtras();
        if (networkExtras != null && networkExtras.containsKey("user_data")) {
            this.f16426b.m(networkExtras.getString("user_data", ""));
        }
        this.f16426b.a(new a(signalCallbacks));
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public VersionInfo getSDKVersionInfo() {
        String b10 = this.f16426b.b();
        String[] split = b10.split("\\.");
        if (split.length >= 3) {
            int parseInt = Integer.parseInt(split[0]);
            int parseInt2 = Integer.parseInt(split[1]);
            int parseInt3 = Integer.parseInt(split[2]);
            if (split.length >= 4) {
                parseInt3 = (parseInt3 * 100) + Integer.parseInt(split[3]);
            }
            return new VersionInfo(parseInt, parseInt2, parseInt3);
        }
        Log.w(TAG, String.format("Unexpected SDK version format: %s. Returning 0.0.0 for SDK version.", b10));
        return new VersionInfo(0, 0, 0);
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public VersionInfo getVersionInfo() {
        return getVersionInfo("6.5.0.9.0");
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void initialize(Context context, InitializationCompleteCallback initializationCompleteCallback, List<MediationConfiguration> list) {
        HashSet hashSet = new HashSet();
        for (MediationConfiguration mediationConfiguration : list) {
            String string = mediationConfiguration.getServerParameters().getString("appid");
            if (!TextUtils.isEmpty(string)) {
                hashSet.add(string);
            }
        }
        int size = hashSet.size();
        if (size <= 0) {
            AdError a10 = ba.a.a(101, "Missing or invalid App ID.");
            Log.w(TAG, a10.toString());
            initializationCompleteCallback.onInitializationFailed(a10.toString());
            return;
        }
        String str = (String) hashSet.iterator().next();
        if (size > 1) {
            Log.w(TAG, String.format("Found multiple app IDs in %s. Using %s to initialize Pangle SDK.", hashSet, str));
        }
        this.f16428d.b(MobileAds.getRequestConfiguration().getTagForChildDirectedTreatment());
        this.f16425a.b(context, str, new b(initializationCompleteCallback));
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadAppOpenAd(MediationAppOpenAdConfiguration mediationAppOpenAdConfiguration, MediationAdLoadCallback<MediationAppOpenAd, MediationAppOpenAdCallback> mediationAdLoadCallback) {
        ca.a g10 = this.f16427c.g(mediationAppOpenAdConfiguration, mediationAdLoadCallback, this.f16425a, this.f16426b, this.f16428d);
        this.f16429e = g10;
        g10.h();
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadBannerAd(MediationBannerAdConfiguration mediationBannerAdConfiguration, MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback) {
        ca.b h10 = this.f16427c.h(mediationBannerAdConfiguration, mediationAdLoadCallback, this.f16425a, this.f16426b, this.f16428d);
        this.f16430f = h10;
        h10.g();
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadInterstitialAd(MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> mediationAdLoadCallback) {
        ca.c i10 = this.f16427c.i(mediationInterstitialAdConfiguration, mediationAdLoadCallback, this.f16425a, this.f16426b, this.f16428d);
        this.f16431g = i10;
        i10.h();
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadNativeAd(MediationNativeAdConfiguration mediationNativeAdConfiguration, MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> mediationAdLoadCallback) {
        ca.d j10 = this.f16427c.j(mediationNativeAdConfiguration, mediationAdLoadCallback, this.f16425a, this.f16426b, this.f16428d);
        this.f16432h = j10;
        j10.j();
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadRewardedAd(MediationRewardedAdConfiguration mediationRewardedAdConfiguration, MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback) {
        e k10 = this.f16427c.k(mediationRewardedAdConfiguration, mediationAdLoadCallback, this.f16425a, this.f16426b, this.f16428d);
        this.f16433i = k10;
        k10.h();
    }

    VersionInfo getVersionInfo(String str) {
        String[] split = str.split("\\.");
        if (split.length >= 4) {
            int parseInt = Integer.parseInt(split[0]);
            int parseInt2 = Integer.parseInt(split[1]);
            int parseInt3 = (Integer.parseInt(split[2]) * 100) + Integer.parseInt(split[3]);
            if (split.length >= 5) {
                parseInt3 = (parseInt3 * 100) + Integer.parseInt(split[4]);
            }
            return new VersionInfo(parseInt, parseInt2, parseInt3);
        }
        Log.w(TAG, String.format("Unexpected adapter version format: %s. Returning 0.0.0 for adapter version.", str));
        return new VersionInfo(0, 0, 0);
    }
}
