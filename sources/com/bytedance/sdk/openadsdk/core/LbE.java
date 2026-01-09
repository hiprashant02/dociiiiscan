package com.bytedance.sdk.openadsdk.core;

import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class LbE {
    public static void Ry(com.bytedance.sdk.openadsdk.core.model.vv vvVar, String str, int i10, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("type", i10);
        } catch (JSONException unused) {
        }
        com.bytedance.sdk.openadsdk.LbE.zJ.tU(vvVar, str, "convert_track", jSONObject);
    }
}
