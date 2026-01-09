package com.ironsource;

import android.app.Activity;
import android.content.Context;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceBannerLayout;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseWrapper;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.sdk.LevelPlayBannerListener;
import com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoBaseListener;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import com.unity3d.mediation.LevelPlayAdSize;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class mu {

    /* renamed from: a  reason: collision with root package name */
    public static final mu f26240a = new mu();

    private mu() {
    }

    public final int a() {
        return nm.f26352r.d().f().k();
    }

    public final LevelPlayAdSize b(String str, int i10, int i11) {
        return ((str == null || str.length() == 0) || kotlin.jvm.internal.r.b(str, com.ironsource.mediationsdk.l.f25743f)) ? LevelPlayAdSize.Companion.createCustomSize(i10, i11) : kotlin.jvm.internal.r.b(str, com.ironsource.mediationsdk.l.f25740c) ? LevelPlayAdSize.MEDIUM_RECTANGLE : LevelPlayAdSize.Companion.createAdSize$mediationsdk_release(str);
    }

    public final String c(Context context) {
        kotlin.jvm.internal.r.g(context, "context");
        return c4.g(context);
    }

    public final ConcurrentHashMap<String, List<String>> d() {
        ConcurrentHashMap<String, List<String>> concurrentHashMap = new ConcurrentHashMap<>();
        concurrentHashMap.putAll(com.ironsource.mediationsdk.c.b().c());
        concurrentHashMap.putAll(rk.b().c());
        return concurrentHashMap;
    }

    public final boolean e() {
        return IronSource.isInterstitialReady();
    }

    public final boolean f() {
        return IronSource.isRewardedVideoAvailable();
    }

    public final void g() {
        IronSource.loadInterstitial();
    }

    public final void h() {
        IronSource.loadRewardedVideo();
    }

    public final void i() {
        com.ironsource.mediationsdk.p.m().R();
    }

    public final ISBannerSize a(String str, int i10, int i11) {
        return new ISBannerSize(str, i10, i11);
    }

    public final String b(Context context) {
        kotlin.jvm.internal.r.g(context, "context");
        return c4.b(context, c(context));
    }

    public final JSONObject c() {
        JSONObject jSONObject = new JSONObject();
        try {
            ConcurrentHashMap<String, AdapterBaseWrapper> networkAdaptersMap = com.ironsource.mediationsdk.c.b().d();
            kotlin.jvm.internal.r.f(networkAdaptersMap, "networkAdaptersMap");
            for (Map.Entry<String, AdapterBaseWrapper> entry : networkAdaptersMap.entrySet()) {
                if (entry.getValue().getAdapterBaseInterface() != null) {
                    mu muVar = f26240a;
                    String key = entry.getKey();
                    kotlin.jvm.internal.r.f(key, "entry.key");
                    String a10 = muVar.a(key);
                    AdapterBaseInterface adapterBaseInterface = entry.getValue().getAdapterBaseInterface();
                    kotlin.jvm.internal.r.f(adapterBaseInterface, "entry.value.adapterBaseInterface");
                    String adapterVersion = adapterBaseInterface.getAdapterVersion();
                    kotlin.jvm.internal.r.f(adapterVersion, "adapterBaseInterface.adapterVersion");
                    jSONObject.putOpt(a10, muVar.a(adapterVersion, adapterBaseInterface.getNetworkSDKVersion()));
                }
            }
        } catch (Exception e10) {
            o9.d().a(e10);
        }
        return jSONObject;
    }

    public final IronSourceBannerLayout a(Activity activity, ISBannerSize size) {
        kotlin.jvm.internal.r.g(activity, "activity");
        kotlin.jvm.internal.r.g(size, "size");
        IronSourceBannerLayout b10 = com.ironsource.mediationsdk.p.m().b(activity, size);
        kotlin.jvm.internal.r.f(b10, "getInstance().createBanner(activity, size)");
        return b10;
    }

    public final JSONObject b() {
        JSONObject b10 = de.a().b();
        kotlin.jvm.internal.r.f(b10, "getProperties().toJSON()");
        return b10;
    }

    public final String a(Context context) {
        kotlin.jvm.internal.r.g(context, "context");
        return c4.a(context, c(context));
    }

    public final void b(Activity activity) {
        if (activity != null) {
            IronSource.showRewardedVideo(activity);
        } else {
            IronSource.showRewardedVideo();
        }
    }

    public final String a(NetworkSettings networkSettings) {
        kotlin.jvm.internal.r.g(networkSettings, "networkSettings");
        String providerDefaultInstance = networkSettings.getProviderDefaultInstance();
        return providerDefaultInstance == null ? new String() : providerDefaultInstance;
    }

    public final void b(IronSourceBannerLayout ironSourceBannerLayout) {
        IronSource.loadBanner(ironSourceBannerLayout);
    }

    public final String a(Placement placement) {
        String placementName;
        return (placement == null || (placementName = placement.getPlacementName()) == null) ? new String() : placementName;
    }

    public final void b(String message) {
        kotlin.jvm.internal.r.g(message, "message");
        IronLog.INTERNAL.error(message);
    }

    public final String a(String key) {
        boolean Q;
        List C0;
        Object T;
        boolean Q2;
        List C02;
        Object K;
        boolean Q3;
        kotlin.jvm.internal.r.g(key, "key");
        try {
            Q = kotlin.text.x.Q(key, CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR, false, 2, null);
            if (!Q) {
                Q3 = kotlin.text.x.Q(key, "_", false, 2, null);
                if (!Q3) {
                    return key;
                }
                C02 = kotlin.text.x.C0(key, new String[]{"_"}, false, 0, 6, null);
            } else {
                C0 = kotlin.text.x.C0(key, new String[]{CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR}, false, 0, 6, null);
                T = yj.z.T(C0);
                String str = (String) T;
                Q2 = kotlin.text.x.Q(str, "_", false, 2, null);
                if (!Q2) {
                    return str;
                }
                C02 = kotlin.text.x.C0(str, new String[]{"_"}, false, 0, 6, null);
            }
            K = yj.z.K(C02);
            return (String) K;
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.getMessage());
            return key;
        }
    }

    private final JSONObject a(String str, String str2) {
        return new JSONObject(yj.j0.j(xj.u.a(cu.f23891b, str), xj.u.a("sdkVersion", str2)));
    }

    public final JSONObject a(boolean z10) {
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(z10);
        kotlin.jvm.internal.r.f(mediationAdditionalData, "getMediationAdditionalData(isDemandOnlyMode)");
        return mediationAdditionalData;
    }

    public final void a(int i10, JSONObject data) {
        kotlin.jvm.internal.r.g(data, "data");
        br.i().a(new zb(i10, data));
    }

    public final void a(Activity activity) {
        if (activity != null) {
            IronSource.showInterstitial(activity);
        } else {
            IronSource.showInterstitial();
        }
    }

    public final void a(IronSource.AD_UNIT adUnit, fu loadAdConfig) {
        kotlin.jvm.internal.r.g(adUnit, "adUnit");
        kotlin.jvm.internal.r.g(loadAdConfig, "loadAdConfig");
        com.ironsource.mediationsdk.p.m().a(adUnit, loadAdConfig);
    }

    public final void a(IronSourceBannerLayout ironSourceBannerLayout) {
        IronSource.destroyBanner(ironSourceBannerLayout);
    }

    public final void a(LevelPlayBannerListener levelPlayBannerListener) {
        t5.a().b(levelPlayBannerListener);
    }

    public final void a(LevelPlayInterstitialListener levelPlayInterstitialListener) {
        tg.a().b(levelPlayInterstitialListener);
    }

    public final void a(LevelPlayRewardedVideoBaseListener levelPlayRewardedVideoBaseListener) {
        eq.a().b(levelPlayRewardedVideoBaseListener);
    }

    public final boolean a(NetworkSettings networkSettings, IronSource.AD_UNIT adUnit) {
        kotlin.jvm.internal.r.g(networkSettings, "networkSettings");
        kotlin.jvm.internal.r.g(adUnit, "adUnit");
        return networkSettings.isBidder(adUnit);
    }
}
