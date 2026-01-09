package com.bytedance.sdk.component.jC.tU;

import org.json.JSONObject;
/* loaded from: classes.dex */
public class Ry {
    public int LbE;
    public int Ry;
    public int tU;
    public int zJ;

    public Ry(int i10, int i11, int i12, int i13) {
        this.Ry = i10;
        this.tU = i11;
        this.zJ = i12;
        this.LbE = i13;
    }

    public JSONObject Ry() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sdk_thread_num", this.Ry);
            jSONObject.put("sdk_max_thread_num", this.tU);
            jSONObject.put("app_thread_num", this.zJ);
            jSONObject.put("app_max_thread_num", this.LbE);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }
}
