package com.inmobi.media;

import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.CrashConfig;
import com.inmobi.commons.core.configs.RootConfig;
import com.inmobi.commons.core.configs.SignalsConfig;
import com.inmobi.commons.core.configs.TelemetryConfig;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class C2 {
    public static Config a(String configType, String str) {
        kotlin.jvm.internal.r.g(configType, "configType");
        switch (configType.hashCode()) {
            case -60641721:
                if (configType.equals("crashReporting")) {
                    return new CrashConfig(str);
                }
                break;
            case 96432:
                if (configType.equals("ads")) {
                    return new AdConfig(str);
                }
                break;
            case 3506402:
                if (configType.equals("root")) {
                    return new RootConfig(str);
                }
                break;
            case 780346297:
                if (configType.equals("telemetry")) {
                    return new TelemetryConfig(str);
                }
                break;
            case 2088265419:
                if (configType.equals("signals")) {
                    return new SignalsConfig(str);
                }
                break;
        }
        return new AdConfig(str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static Config a(String configType, JSONObject jsonObject, String str, long j10) {
        Config config;
        kotlin.jvm.internal.r.g(configType, "configType");
        kotlin.jvm.internal.r.g(jsonObject, "jsonObject");
        switch (configType.hashCode()) {
            case -60641721:
                if (configType.equals("crashReporting")) {
                    CrashConfig.Companion.getClass();
                    config = (Config) new U5().a(jsonObject, CrashConfig.class);
                    break;
                }
                AdConfig.Companion.getClass();
                config = (Config) com.inmobi.commons.core.configs.b.a().a(jsonObject, AdConfig.class);
                break;
            case 96432:
                if (configType.equals("ads")) {
                    AdConfig.Companion.getClass();
                    config = (Config) com.inmobi.commons.core.configs.b.a().a(jsonObject, AdConfig.class);
                    break;
                }
                AdConfig.Companion.getClass();
                config = (Config) com.inmobi.commons.core.configs.b.a().a(jsonObject, AdConfig.class);
                break;
            case 3506402:
                if (configType.equals("root")) {
                    RootConfig.Companion.getClass();
                    config = (Config) new U5().a(new C1105ub("components", RootConfig.class), (AbstractC1091tb) new C1114v6(new com.inmobi.commons.core.configs.d(), RootConfig.ComponentConfig.class)).a(new C1105ub(RootConfig.IP_ADDRESS_TP_SUPPORT_KEY, RootConfig.class), (AbstractC1091tb) new C1114v6(new C1077sb(), String.class)).a(jsonObject, RootConfig.class);
                    break;
                }
                AdConfig.Companion.getClass();
                config = (Config) com.inmobi.commons.core.configs.b.a().a(jsonObject, AdConfig.class);
                break;
            case 780346297:
                if (configType.equals("telemetry")) {
                    TelemetryConfig.Companion.getClass();
                    config = (Config) new U5().a(new C1105ub("priorityEvents", TelemetryConfig.class), (AbstractC1091tb) new C1114v6(new C0946jc(), String.class)).a(jsonObject, TelemetryConfig.class);
                    break;
                }
                AdConfig.Companion.getClass();
                config = (Config) com.inmobi.commons.core.configs.b.a().a(jsonObject, AdConfig.class);
                break;
            case 2088265419:
                if (configType.equals("signals")) {
                    SignalsConfig.Companion.getClass();
                    config = (Config) com.inmobi.commons.core.configs.f.a().a(jsonObject, SignalsConfig.class);
                    break;
                }
                AdConfig.Companion.getClass();
                config = (Config) com.inmobi.commons.core.configs.b.a().a(jsonObject, AdConfig.class);
                break;
            default:
                AdConfig.Companion.getClass();
                config = (Config) com.inmobi.commons.core.configs.b.a().a(jsonObject, AdConfig.class);
                break;
        }
        if (config != null) {
            config.setAccountId$media_release(str);
            config.setLastUpdateTimeStamp(j10);
        }
        return config;
    }
}
