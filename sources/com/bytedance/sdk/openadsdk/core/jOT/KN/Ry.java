package com.bytedance.sdk.openadsdk.core.jOT.KN;

import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Ry {
    private String LbE;
    private String QlQ;
    private String Ry;
    private String tU;
    private String zJ;

    public String LbE() {
        return this.LbE;
    }

    public String QlQ() {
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

    public Ry LbE(String str) {
        this.LbE = str;
        return this;
    }

    public Ry QlQ(String str) {
        this.QlQ = str;
        return this;
    }

    public Ry Ry(String str) {
        this.Ry = str;
        return this;
    }

    public Ry tU(String str) {
        this.tU = str;
        return this;
    }

    public Ry zJ(String str) {
        this.zJ = str;
        return this;
    }

    public JSONObject Ry(Ry ry) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.Ry);
            jSONObject.put("md5", this.tU);
            jSONObject.put("url", this.zJ);
            if (ry != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("id", ry.Ry());
                jSONObject2.put("md5", ry.tU());
                jSONObject2.put("url", ry.zJ());
                jSONObject.put("overlay", jSONObject2);
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }
}
