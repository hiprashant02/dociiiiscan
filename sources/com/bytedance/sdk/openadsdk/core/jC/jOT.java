package com.bytedance.sdk.openadsdk.core.jC;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.vv;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class jOT {
    public static void Ry(String str, int i10, String str2, String str3, String str4, com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        if (TextUtils.isEmpty(str2)) {
            str2 = com.bytedance.sdk.openadsdk.core.jC.Ry(i10);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("render_source", str);
            vv.Ry cm2 = vvVar.cm();
            if (cm2 != null) {
                jSONObject.put("tpl_id", cm2.KN());
                if ("Web".equals(str)) {
                    if (cm2.fzd()) {
                        jSONObject.put("engine_version", "v3");
                    } else {
                        jSONObject.put("engine_version", "v1");
                    }
                }
            } else if (vvVar.cD() != null) {
                jSONObject.put("tpl_id", vvVar.cD().Ry());
                if ("Web".equals(str)) {
                    jSONObject.put("engine_version", "v3");
                }
            }
        } catch (Exception unused) {
        }
        com.bytedance.sdk.openadsdk.fzd.zJ.Ry().Ry(com.bytedance.sdk.openadsdk.fzd.Ry.LbE.tU().Ry(Ry(str3)).zJ(str4).QlQ(vvVar != null ? vvVar.Vr() : "").tU(i10).tU(jSONObject.toString()).KN(str2));
    }

    private static int Ry(String str) {
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1695837674:
                if (str.equals("banner_ad")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1364000502:
                if (str.equals("rewarded_video")) {
                    c10 = 1;
                    break;
                }
                break;
            case -1263194568:
                if (str.equals("open_ad")) {
                    c10 = 2;
                    break;
                }
                break;
            case -764631662:
                if (str.equals("fullscreen_interstitial_ad")) {
                    c10 = 3;
                    break;
                }
                break;
            case 1844104722:
                if (str.equals("interaction")) {
                    c10 = 4;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return 1;
            case 1:
                return 7;
            case 2:
                return 3;
            case 3:
                return 8;
            case 4:
                return 2;
            default:
                return 5;
        }
    }
}
