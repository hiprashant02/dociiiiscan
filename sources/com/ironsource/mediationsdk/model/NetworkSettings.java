package com.ironsource.mediationsdk.model;

import android.text.TextUtils;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.o9;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class NetworkSettings {

    /* renamed from: r  reason: collision with root package name */
    private static final String f25804r = "customNetwork";

    /* renamed from: s  reason: collision with root package name */
    private static final String f25805s = "customNetworkPackage";

    /* renamed from: t  reason: collision with root package name */
    private static final String f25806t = "customNetworkAdapterName";

    /* renamed from: a  reason: collision with root package name */
    private String f25807a;

    /* renamed from: b  reason: collision with root package name */
    private String f25808b;

    /* renamed from: c  reason: collision with root package name */
    private JSONObject f25809c;

    /* renamed from: d  reason: collision with root package name */
    private JSONObject f25810d;

    /* renamed from: e  reason: collision with root package name */
    private JSONObject f25811e;

    /* renamed from: f  reason: collision with root package name */
    private JSONObject f25812f;

    /* renamed from: g  reason: collision with root package name */
    private JSONObject f25813g;

    /* renamed from: h  reason: collision with root package name */
    private String f25814h;

    /* renamed from: i  reason: collision with root package name */
    private String f25815i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f25816j;

    /* renamed from: k  reason: collision with root package name */
    private String f25817k;

    /* renamed from: l  reason: collision with root package name */
    private int f25818l;

    /* renamed from: m  reason: collision with root package name */
    private int f25819m;

    /* renamed from: n  reason: collision with root package name */
    private int f25820n;

    /* renamed from: o  reason: collision with root package name */
    private int f25821o;

    /* renamed from: p  reason: collision with root package name */
    private String f25822p;

    /* renamed from: q  reason: collision with root package name */
    private String f25823q;

    public NetworkSettings(NetworkSettings networkSettings) {
        this.f25807a = networkSettings.getProviderName();
        this.f25817k = networkSettings.getProviderName();
        this.f25808b = networkSettings.getProviderTypeForReflection();
        this.f25810d = networkSettings.getRewardedVideoSettings();
        this.f25811e = networkSettings.getInterstitialSettings();
        this.f25812f = networkSettings.getBannerSettings();
        this.f25813g = networkSettings.getNativeAdSettings();
        this.f25809c = networkSettings.getApplicationSettings();
        this.f25818l = networkSettings.getRewardedVideoPriority();
        this.f25819m = networkSettings.getInterstitialPriority();
        this.f25820n = networkSettings.getBannerPriority();
        this.f25821o = networkSettings.getNativeAdPriority();
        this.f25822p = networkSettings.getProviderDefaultInstance();
        this.f25823q = networkSettings.getProviderNetworkKey();
    }

    public String getAdSourceNameForEvents() {
        return this.f25815i;
    }

    public JSONObject getApplicationSettings() {
        return this.f25809c;
    }

    public int getBannerPriority() {
        return this.f25820n;
    }

    public JSONObject getBannerSettings() {
        return this.f25812f;
    }

    public String getCustomNetwork() {
        JSONObject jSONObject = this.f25809c;
        if (jSONObject != null) {
            return jSONObject.optString("customNetwork");
        }
        return null;
    }

    public String getCustomNetworkAdapterName(IronSource.AD_UNIT ad_unit) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if ((ad_unit == null && (jSONObject2 = this.f25809c) != null) || ((ad_unit.equals(IronSource.AD_UNIT.REWARDED_VIDEO) && (jSONObject2 = this.f25810d) != null) || ((ad_unit.equals(IronSource.AD_UNIT.INTERSTITIAL) && (jSONObject2 = this.f25811e) != null) || (ad_unit.equals(IronSource.AD_UNIT.BANNER) && (jSONObject2 = this.f25812f) != null)))) {
            return jSONObject2.optString(f25806t);
        }
        if (ad_unit.equals(IronSource.AD_UNIT.NATIVE_AD) && (jSONObject = this.f25813g) != null) {
            return jSONObject.optString(f25806t);
        }
        return null;
    }

    public String getCustomNetworkPackage() {
        JSONObject jSONObject = this.f25809c;
        if (jSONObject == null) {
            return "";
        }
        return jSONObject.optString(f25805s, "");
    }

    public int getInstanceType(IronSource.AD_UNIT ad_unit) {
        JSONObject nativeAdSettings;
        if (ad_unit == IronSource.AD_UNIT.REWARDED_VIDEO) {
            nativeAdSettings = getRewardedVideoSettings();
        } else if (ad_unit == IronSource.AD_UNIT.INTERSTITIAL) {
            nativeAdSettings = getInterstitialSettings();
        } else if (ad_unit == IronSource.AD_UNIT.BANNER) {
            nativeAdSettings = getBannerSettings();
        } else if (ad_unit == IronSource.AD_UNIT.NATIVE_AD) {
            nativeAdSettings = getNativeAdSettings();
        } else {
            return 1;
        }
        return nativeAdSettings.optInt("instanceType");
    }

    public int getInterstitialPriority() {
        return this.f25819m;
    }

    public JSONObject getInterstitialSettings() {
        return this.f25811e;
    }

    public int getMaxAdsPerSession(IronSource.AD_UNIT ad_unit) {
        JSONObject nativeAdSettings;
        if (ad_unit == IronSource.AD_UNIT.REWARDED_VIDEO) {
            nativeAdSettings = getRewardedVideoSettings();
        } else if (ad_unit == IronSource.AD_UNIT.INTERSTITIAL) {
            nativeAdSettings = getInterstitialSettings();
        } else if (ad_unit == IronSource.AD_UNIT.BANNER) {
            nativeAdSettings = getBannerSettings();
        } else if (ad_unit != IronSource.AD_UNIT.NATIVE_AD) {
            return 99;
        } else {
            nativeAdSettings = getNativeAdSettings();
        }
        return nativeAdSettings.optInt("maxAdsPerSession", 99);
    }

    public int getNativeAdPriority() {
        return this.f25821o;
    }

    public JSONObject getNativeAdSettings() {
        return this.f25813g;
    }

    public String getProviderDefaultInstance() {
        return this.f25822p;
    }

    public String getProviderInstanceName() {
        return this.f25817k;
    }

    public String getProviderName() {
        return this.f25807a;
    }

    public String getProviderNetworkKey() {
        return this.f25823q;
    }

    public String getProviderTypeForReflection() {
        return this.f25808b;
    }

    public int getRewardedVideoPriority() {
        return this.f25818l;
    }

    public JSONObject getRewardedVideoSettings() {
        return this.f25810d;
    }

    public String getSubProviderId() {
        return this.f25814h;
    }

    public boolean isBidder(IronSource.AD_UNIT ad_unit) {
        if (isCustomNetwork() || getInstanceType(ad_unit) != 2) {
            return false;
        }
        return true;
    }

    public boolean isCustomNetwork() {
        return !TextUtils.isEmpty(getCustomNetwork());
    }

    public boolean isIronSource() {
        return getProviderTypeForReflection().equalsIgnoreCase("IronSource");
    }

    public boolean isMultipleInstances() {
        return this.f25816j;
    }

    public void setAdSourceNameForEvents(String str) {
        this.f25815i = str;
    }

    public void setApplicationSettings(JSONObject jSONObject) {
        this.f25809c = jSONObject;
    }

    public void setBannerPriority(int i10) {
        this.f25820n = i10;
    }

    public void setBannerSettings(String str, Object obj) {
        try {
            this.f25812f.put(str, obj);
        } catch (JSONException e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    public void setInterstitialPriority(int i10) {
        this.f25819m = i10;
    }

    public void setInterstitialSettings(String str, Object obj) {
        try {
            this.f25811e.put(str, obj);
        } catch (JSONException e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    public void setIsMultipleInstances(boolean z10) {
        this.f25816j = z10;
    }

    public void setNativeAdPriority(int i10) {
        this.f25821o = i10;
    }

    public void setNativeAdSettings(String str, Object obj) {
        try {
            this.f25813g.put(str, obj);
        } catch (JSONException e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    public void setProviderNetworkKey(String str) {
        this.f25823q = str;
    }

    public void setRewardedVideoPriority(int i10) {
        this.f25818l = i10;
    }

    public void setRewardedVideoSettings(String str, Object obj) {
        try {
            this.f25810d.put(str, obj);
        } catch (JSONException e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
    }

    public void setSubProviderId(String str) {
        this.f25814h = str;
    }

    public boolean shouldEarlyInit() {
        JSONObject jSONObject = this.f25809c;
        if (jSONObject != null) {
            return jSONObject.optBoolean(IronSourceConstants.EARLY_INIT_FIELD);
        }
        return false;
    }

    public NetworkSettings(String str) {
        this.f25807a = str;
        this.f25817k = str;
        this.f25808b = str;
        this.f25822p = str;
        this.f25823q = str;
        this.f25810d = new JSONObject();
        this.f25811e = new JSONObject();
        this.f25812f = new JSONObject();
        this.f25813g = new JSONObject();
        this.f25809c = new JSONObject();
        this.f25818l = -1;
        this.f25819m = -1;
        this.f25820n = -1;
        this.f25821o = -1;
    }

    public void setBannerSettings(JSONObject jSONObject) {
        this.f25812f = jSONObject;
    }

    public void setInterstitialSettings(JSONObject jSONObject) {
        this.f25811e = jSONObject;
    }

    public void setNativeAdSettings(JSONObject jSONObject) {
        this.f25813g = jSONObject;
    }

    public void setRewardedVideoSettings(JSONObject jSONObject) {
        this.f25810d = jSONObject;
    }

    public NetworkSettings(String str, String str2, String str3, String str4, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, JSONObject jSONObject5) {
        this.f25807a = str;
        this.f25817k = str;
        this.f25808b = str2;
        this.f25822p = str3;
        this.f25823q = str4;
        this.f25810d = jSONObject2;
        this.f25811e = jSONObject3;
        this.f25812f = jSONObject4;
        this.f25813g = jSONObject5;
        this.f25809c = jSONObject;
        this.f25818l = -1;
        this.f25819m = -1;
        this.f25820n = -1;
        this.f25821o = -1;
    }
}
