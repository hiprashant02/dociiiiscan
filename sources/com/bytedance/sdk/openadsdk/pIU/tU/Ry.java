package com.bytedance.sdk.openadsdk.pIU.tU;

import org.json.JSONObject;
/* loaded from: classes.dex */
public class Ry {
    private final int Ry;
    private final int tU;
    private final float zJ;

    public Ry(int i10, int i11, float f10) {
        this.Ry = i10;
        this.tU = i11;
        this.zJ = f10;
    }

    public static JSONObject Ry(Ry ry) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("width", ry.Ry);
        jSONObject.put("height", ry.tU);
        jSONObject.put("alpha", ry.zJ);
        return jSONObject;
    }
}
