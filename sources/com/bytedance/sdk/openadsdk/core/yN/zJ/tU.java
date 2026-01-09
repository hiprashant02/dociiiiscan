package com.bytedance.sdk.openadsdk.core.yN.zJ;

import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.openadsdk.core.model.pIU;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.microsoft.identity.common.java.AuthenticationConstants;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class tU {
    public static void Ry(vv vvVar) {
        if (pIU.tU(vvVar)) {
            com.bytedance.sdk.openadsdk.LbE.zJ.tU(vvVar, "playable_preload", "preload_start", (JSONObject) null);
        }
    }

    public static void Ry(vv vvVar, long j10, long j11) {
        if (vvVar != null) {
            if (pIU.zJ(vvVar) || pIU.tU(vvVar)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("loadzip_success_time", j10);
                    jSONObject.put("unzip_success_time", j11);
                } catch (JSONException e10) {
                    AC.Ry("PlayableEvent", "onSuccess json error", e10);
                }
                com.bytedance.sdk.openadsdk.LbE.zJ.tU(vvVar, "playable_preload", "preload_success", jSONObject);
            }
        }
    }

    public static void Ry(vv vvVar, int i10, String str) {
        if (vvVar != null) {
            if (pIU.zJ(vvVar) || pIU.tU(vvVar)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(AuthenticationConstants.OAuth2.ERROR_CODE, i10);
                    jSONObject.put("error_reason", str);
                } catch (JSONException e10) {
                    AC.Ry("PlayableEvent", "onFail json error", e10);
                }
                com.bytedance.sdk.openadsdk.LbE.zJ.tU(vvVar, "playable_preload", "preload_fail", jSONObject);
            }
        }
    }
}
