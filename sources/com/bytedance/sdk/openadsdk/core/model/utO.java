package com.bytedance.sdk.openadsdk.core.model;

import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class utO {
    private String LbE;
    private JSONObject QlQ;
    private String Ry;
    private String tU;
    private String zJ;

    public JSONObject KN() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.Ry);
            jSONObject.put("md5", this.tU);
            jSONObject.put("url", this.zJ);
            jSONObject.put("data", this.LbE);
            jSONObject.put("custom_components", this.QlQ);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public String LbE() {
        return this.LbE;
    }

    public JSONObject QlQ() {
        return this.QlQ;
    }

    public String Ry() {
        return this.Ry;
    }

    public String tU() {
        return this.tU;
    }

    public String zJ() {
        return this.zJ;
    }

    public static utO Ry(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        utO uto = new utO();
        uto.Ry = jSONObject.optString("id");
        uto.LbE = jSONObject.optString("data");
        uto.zJ = jSONObject.optString("url");
        uto.tU = jSONObject.optString("md5");
        uto.QlQ = jSONObject.optJSONObject("custom_components");
        return uto;
    }
}
