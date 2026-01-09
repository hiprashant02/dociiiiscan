package com.bytedance.sdk.openadsdk.core.model;

import org.json.JSONObject;
/* loaded from: classes.dex */
public class jOT {
    private String Ry;
    private String tU;
    private int zJ;

    public JSONObject LbE() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("u", this.Ry);
            jSONObject.put("ft", this.zJ);
            jSONObject.put("fu", this.tU);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public String Ry() {
        return this.Ry;
    }

    public String tU() {
        return this.tU;
    }

    public int zJ() {
        return this.zJ;
    }

    public void Ry(String str) {
        this.Ry = str;
    }

    public void tU(String str) {
        this.tU = str;
    }

    public void Ry(int i10) {
        this.zJ = i10;
    }
}
