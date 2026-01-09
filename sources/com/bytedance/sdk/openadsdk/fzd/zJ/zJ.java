package com.bytedance.sdk.openadsdk.fzd.zJ;

import com.ironsource.ge;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class zJ {

    /* loaded from: classes.dex */
    public static class Ry {
        public final String Ry;
        public final JSONObject tU;

        public Ry(String str, JSONObject jSONObject) {
            this.Ry = str;
            this.tU = jSONObject;
            JSONObject optJSONObject = jSONObject.optJSONObject("device_info");
            if (optJSONObject != null) {
                try {
                    optJSONObject.put(ge.S0, com.bytedance.sdk.openadsdk.ACI.Ry.tU.Ry.Ry().tU());
                    jSONObject.put("device_info", optJSONObject);
                } catch (JSONException unused) {
                }
            }
        }
    }

    public static tU Ry() {
        return LbE.Ry();
    }
}
