package com.bytedance.sdk.openadsdk.LbE.QlQ.tU;

import org.json.JSONObject;
/* loaded from: classes.dex */
public class AC implements zJ {
    private long LbE;
    private String Ry;
    private long tU;
    private long zJ;

    public void Ry(String str) {
        this.Ry = str;
    }

    public void tU(long j10) {
        this.zJ = j10;
    }

    public void zJ(long j10) {
        this.LbE = j10;
    }

    public void Ry(long j10) {
        this.tU = j10;
    }

    @Override // com.bytedance.sdk.openadsdk.LbE.QlQ.tU.zJ
    public void Ry(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("preload_url", this.Ry);
            jSONObject.put("preload_size", this.tU);
            jSONObject.put("load_time", this.zJ);
            jSONObject.put("local_cache", this.LbE);
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("LoadVideoSuccessModel", th2.getMessage());
        }
    }
}
