package com.bytedance.sdk.openadsdk.LbE.QlQ.tU;

import org.json.JSONObject;
/* loaded from: classes.dex */
public class tU implements zJ {
    private int LbE;
    private long Ry;
    private long tU;
    private int zJ;

    public void Ry(long j10) {
        this.Ry = j10;
    }

    public void tU(long j10) {
        this.tU = j10;
    }

    public void Ry(int i10) {
        this.zJ = i10;
    }

    public void tU(int i10) {
        this.LbE = i10;
    }

    @Override // com.bytedance.sdk.openadsdk.LbE.QlQ.tU.zJ
    public void Ry(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("buffers_time", this.Ry);
            jSONObject.put("total_duration", this.tU);
            jSONObject.put("vbtt_skip_type", this.zJ);
            jSONObject.put("skip_reason", this.LbE);
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("EndcardSkipModel", th2.getMessage());
        }
    }
}
