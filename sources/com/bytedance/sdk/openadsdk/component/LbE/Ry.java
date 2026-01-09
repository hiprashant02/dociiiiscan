package com.bytedance.sdk.openadsdk.component.LbE;

import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.openadsdk.core.model.Gn;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.fzd.Ry.LbE;
import com.bytedance.sdk.openadsdk.fzd.tU;
import com.bytedance.sdk.openadsdk.fzd.zJ;
import com.bytedance.sdk.openadsdk.utils.MSB;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Ry {
    public static void Ry(final int i10, final int i11) {
        zJ.Ry("openad_load_ad_timeout", false, new tU() { // from class: com.bytedance.sdk.openadsdk.component.LbE.Ry.1
            @Override // com.bytedance.sdk.openadsdk.fzd.tU
            public com.bytedance.sdk.openadsdk.fzd.Ry.zJ getLogStats() {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("timeout_type", i10);
                jSONObject.put("user_timeout_time", i11);
                return LbE.tU().Ry("openad_load_ad_timeout").tU(jSONObject.toString());
            }
        });
    }

    public static void tU(vv vvVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("openad_creative_type", vv.QlQ(vvVar) ? "video_normal_ad" : "image_normal_ad");
        } catch (JSONException e10) {
            AC.Ry("TTAppOpenAdReport", "reportCacheLoss json error", e10);
        }
        com.bytedance.sdk.openadsdk.LbE.zJ.LbE(vvVar, "cache_loss", jSONObject);
    }

    public static void Ry(vv vvVar, int i10, int i11, float f10) {
        JSONObject jSONObject = new JSONObject();
        try {
            Ry(jSONObject, vvVar);
            jSONObject.put("openad_creative_type", vv.QlQ(vvVar) ? "video_normal_ad" : "image_normal_ad");
            jSONObject.put("skip_time", i10);
            jSONObject.put("skip_show_time", i11);
            jSONObject.put("total_time", f10);
        } catch (JSONException e10) {
            AC.Ry("TTAppOpenAdReport", "reportSkip json error", e10);
        }
        com.bytedance.sdk.openadsdk.LbE.zJ.Ry(vvVar, "skip", i10, jSONObject);
    }

    public static void tU(vv vvVar, long j10, boolean z10) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("size", vvVar.Jl().p());
            jSONObject.put("video_duration", vvVar.Jl().h());
            jSONObject.put("order", z10 ? 1 : 2);
        } catch (JSONException unused) {
        }
        com.bytedance.sdk.openadsdk.LbE.zJ.Ry(vvVar, "download_video_duration", j10, jSONObject);
    }

    public static void Ry(vv vvVar, long j10, float f10, boolean z10) {
        JSONObject jSONObject = new JSONObject();
        try {
            Ry(jSONObject, vvVar);
            jSONObject.put("openad_creative_type", vv.QlQ(vvVar) ? "video_normal_ad" : "image_normal_ad");
            if (z10) {
                double d10 = f10;
                jSONObject.put("video_duration", d10);
                jSONObject.put("video_percent", (int) (((j10 * 1.0d) / 10.0d) / d10));
            } else {
                jSONObject.put("image_duration", f10);
            }
        } catch (JSONException e10) {
            AC.Ry("TTAppOpenAdReport", "reportDestroy json error", e10);
        }
        com.bytedance.sdk.openadsdk.LbE.zJ.LbE(vvVar, "destroy", jSONObject);
    }

    public static void Ry(vv vvVar) {
        com.bytedance.sdk.openadsdk.LbE.zJ.LbE(vvVar, "cache_expire", (JSONObject) null);
    }

    public static void Ry(vv vvVar, long j10, boolean z10) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("order", z10 ? 1 : 2);
        } catch (JSONException unused) {
        }
        com.bytedance.sdk.openadsdk.LbE.zJ.Ry(vvVar, "download_image_duration", j10, jSONObject);
    }

    public static void Ry(vv vvVar, int i10, Gn gn2) {
        JSONObject jSONObject = new JSONObject();
        long j10 = 0;
        try {
            jSONObject.put("openad_creative_type", vv.QlQ(vvVar) ? "video_normal_ad" : "image_normal_ad");
            jSONObject.put("open_ad_cache_type", i10);
            if (gn2 != null) {
                gn2.tU(MSB.tU());
                Ry(jSONObject, vvVar);
                jSONObject.put("client_start_time", gn2.tU());
                jSONObject.put("sever_time", gn2.LbE());
                jSONObject.put("network_time", gn2.zJ());
                jSONObject.put("client_end_time", gn2.QlQ());
                jSONObject.put("download_resource_duration", gn2.ISU());
                jSONObject.put("resource_source", gn2.jC());
                jSONObject.put("is_bidding", gn2.Ry ? 1 : 0);
                if (gn2.Ry) {
                    jSONObject.put("load_wait_time", gn2.tU);
                }
                j10 = gn2.KN();
            }
        } catch (JSONException e10) {
            AC.Ry("TTAppOpenAdReport", "reportLoadNetDuration json error", e10);
        }
        com.bytedance.sdk.openadsdk.LbE.zJ.Ry(vvVar, "load_net_duration", j10, jSONObject);
    }

    public static void Ry(vv vvVar, long j10) {
        JSONObject jSONObject = new JSONObject();
        try {
            Ry(jSONObject, vvVar);
            jSONObject.put("openad_creative_type", vv.QlQ(vvVar) ? "video_normal_ad" : "image_normal_ad");
        } catch (JSONException unused) {
            AC.Ry("TTAppOpenAdReport", "reportLoadCacheDuration json error");
        }
        com.bytedance.sdk.openadsdk.LbE.zJ.Ry(vvVar, "load_cache_duration", j10, jSONObject);
    }

    private static void Ry(JSONObject jSONObject, vv vvVar) {
        int i10;
        if (vvVar != null) {
            try {
                if (vvVar.AK()) {
                    i10 = 1;
                    jSONObject.put("is_icon_only", i10);
                }
            } catch (JSONException e10) {
                AC.Ry("TTAppOpenAdReport", e10.getMessage());
                return;
            }
        }
        i10 = 0;
        jSONObject.put("is_icon_only", i10);
    }
}
