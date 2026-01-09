package com.ironsource.sdk.controller;

import com.ironsource.b9;
import com.ironsource.dh;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.nm;
import com.ironsource.o8;
import com.ironsource.o9;
import com.ironsource.p8;
import com.ironsource.sdk.utils.SDKUtils;
import com.ironsource.se;
import com.ironsource.ts;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class FeaturesManager {

    /* renamed from: d  reason: collision with root package name */
    private static volatile FeaturesManager f27100d = null;

    /* renamed from: e  reason: collision with root package name */
    private static final String f27101e = "debugMode";

    /* renamed from: a  reason: collision with root package name */
    private Map<String, ?> f27102a;

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<String> f27103b = new a();

    /* renamed from: c  reason: collision with root package name */
    private dh f27104c = nm.S().z();

    /* loaded from: classes4.dex */
    class a extends ArrayList<String> {
        a() {
            add(b9.d.f23557f);
            add(b9.d.f23556e);
            add(b9.d.f23558g);
            add(b9.d.f23559h);
            add(b9.d.f23560i);
            add(b9.d.f23561j);
            add(b9.d.f23562k);
            add(b9.d.f23563l);
            add(b9.d.f23564m);
        }
    }

    private FeaturesManager() {
        if (f27100d == null) {
            this.f27102a = new HashMap();
            return;
        }
        throw new RuntimeException("Use getInstance() method to get the single instance of this class.");
    }

    public static FeaturesManager getInstance() {
        if (f27100d == null) {
            synchronized (FeaturesManager.class) {
                if (f27100d == null) {
                    f27100d = new FeaturesManager();
                }
            }
        }
        return f27100d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ArrayList<String> a() {
        return new ArrayList<>(this.f27103b);
    }

    public JSONObject getDataManagerConfig() {
        JSONObject networkConfiguration = SDKUtils.getNetworkConfiguration();
        if (networkConfiguration.has(b9.a.f23503d)) {
            return networkConfiguration.optJSONObject(b9.a.f23503d);
        }
        return new JSONObject();
    }

    public int getDebugMode() {
        Integer num = 0;
        try {
            if (this.f27102a.containsKey("debugMode")) {
                num = (Integer) this.f27102a.get("debugMode");
            }
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public o8 getFeatureFlagCatchUrlError() {
        return new o8(SDKUtils.getNetworkConfiguration().optJSONObject(o8.a.f26491c));
    }

    public p8 getFeatureFlagClickCheck() {
        return new p8(SDKUtils.getNetworkConfiguration());
    }

    public se getFeatureFlagHealthCheck() {
        JSONObject a10 = this.f27104c.a(b9.a.f23517r);
        if (a10 instanceof JSONObject) {
            return new se(a10);
        }
        return new se(null);
    }

    public int getInitRecoverTrials() {
        JSONObject optJSONObject = SDKUtils.getNetworkConfiguration().optJSONObject(b9.a.f23505f);
        if (optJSONObject == null) {
            return 0;
        }
        return optJSONObject.optInt(b9.a.f23504e, 0);
    }

    public ts getSessionHistoryConfig() {
        JSONObject jSONObject;
        JSONObject networkConfiguration = SDKUtils.getNetworkConfiguration();
        if (networkConfiguration.has(b9.a.f23518s)) {
            jSONObject = networkConfiguration.optJSONObject(b9.a.f23518s);
        } else {
            jSONObject = new JSONObject();
        }
        return new ts(jSONObject);
    }

    public boolean getStopUseOnResumeAndPause() {
        return Boolean.TRUE.equals(this.f27104c.c(b9.a.f23520u));
    }

    public void updateDebugConfigurations(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        this.f27102a = map;
    }
}
