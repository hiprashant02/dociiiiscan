package com.bytedance.sdk.openadsdk.LbE.Ry;

import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.vungle.ads.internal.signals.b;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class KN {
    public static AtomicInteger Ry = new AtomicInteger(0);
    public static AtomicInteger tU = new AtomicInteger(0);
    public static AtomicInteger zJ = new AtomicInteger(0);
    public static AtomicInteger LbE = new AtomicInteger(0);
    public static AtomicInteger QlQ = new AtomicInteger(0);
    public static AtomicInteger KN = new AtomicInteger(0);
    public static AtomicInteger ISU = new AtomicInteger(0);
    public static AtomicInteger jC = new AtomicInteger(0);
    public static AtomicInteger QM = new AtomicInteger(0);

    public static JSONObject LbE() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("load_times", Ry.get());
            jSONObject.put("load_success", tU.get());
            jSONObject.put("load_fail", zJ.get());
            jSONObject.put("load_fail_in_background", QM.get());
            jSONObject.put("load_success_and_parse_success", LbE.get());
            jSONObject.put("load_success_and_parse_fail", QlQ.get());
            jSONObject.put("load_success_and_no_ad", KN.get());
            jSONObject.put("load_fail_by_no_net", ISU.get());
            jSONObject.put("load_fail_by_io", jC.get());
            jSONObject.put("load_get_ad_version", BuildConfig.VERSION_CODE);
            return jSONObject;
        } catch (Throwable unused) {
            return new JSONObject();
        }
    }

    public static void QlQ() {
        try {
            if (!DeviceUtils.tU()) {
                QM.incrementAndGet();
            }
        } catch (Throwable unused) {
        }
    }

    public static void Ry() {
        try {
            long Ry2 = com.bytedance.sdk.openadsdk.multipro.LbE.Ry.Ry("tt_sdk_event_get_ad", "get_ad_event_time_key", 0L);
            int i10 = (Ry2 > 0L ? 1 : (Ry2 == 0L ? 0 : -1));
            if (i10 > 0 && System.currentTimeMillis() - Ry2 >= b.TWENTY_FOUR_HOURS_MILLIS) {
                tU();
                com.bytedance.sdk.openadsdk.multipro.LbE.Ry.Ry("tt_sdk_event_get_ad", "get_ad_event_time_key", Long.valueOf(System.currentTimeMillis()));
                return;
            }
            if (i10 <= 0 || Ry2 > System.currentTimeMillis()) {
                com.bytedance.sdk.openadsdk.multipro.LbE.Ry.Ry("tt_sdk_event_get_ad", "get_ad_event_time_key", Long.valueOf(System.currentTimeMillis()));
            }
            JSONObject jSONObject = new JSONObject(com.bytedance.sdk.openadsdk.multipro.LbE.Ry.tU("tt_sdk_event_get_ad", "get_ad_event_key", ""));
            int optInt = jSONObject.optInt("load_get_ad_version", 0);
            if (optInt >= 5702 && (optInt < 5800 || optInt >= 5802)) {
                Ry.addAndGet(jSONObject.optInt("load_times"));
                tU.addAndGet(jSONObject.optInt("load_success"));
                zJ.addAndGet(jSONObject.optInt("load_fail"));
                LbE.addAndGet(jSONObject.optInt("load_success_and_parse_success"));
                QlQ.addAndGet(jSONObject.optInt("load_success_and_parse_fail"));
                KN.addAndGet(jSONObject.optInt("load_success_and_no_ad"));
                ISU.addAndGet(jSONObject.optInt("load_fail_by_no_net"));
                jC.addAndGet(jSONObject.optInt("load_fail_by_io"));
                QM.addAndGet(jSONObject.optInt("load_fail_in_background"));
                return;
            }
            com.bytedance.sdk.openadsdk.multipro.LbE.Ry.Ry("tt_sdk_event_get_ad");
        } catch (Throwable unused) {
        }
    }

    public static void tU() {
        try {
            com.bytedance.sdk.openadsdk.fzd.zJ.Ry().Ry("pangle_sdk_get_ad_track", com.bytedance.sdk.openadsdk.multipro.LbE.Ry.tU("tt_sdk_event_get_ad", "get_ad_event_key", ""));
            com.bytedance.sdk.openadsdk.multipro.LbE.Ry.Ry("tt_sdk_event_get_ad");
        } catch (Throwable unused) {
        }
    }

    public static void zJ() {
        try {
            com.bytedance.sdk.openadsdk.multipro.LbE.Ry.Ry("tt_sdk_event_get_ad", "get_ad_event_key", LbE().toString());
        } catch (Throwable unused) {
        }
    }

    public static void Ry(int i10, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i10);
            jSONObject.put("msg", str);
            com.bytedance.sdk.openadsdk.fzd.zJ.Ry().Ry("pangle_sdk_client_load_error", jSONObject);
        } catch (Throwable unused) {
        }
    }
}
