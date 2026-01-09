package com.bytedance.sdk.openadsdk.LbE.QlQ.tU;

import org.json.JSONObject;
/* loaded from: classes.dex */
public class yN implements zJ {
    public long Ry;
    public int tU;
    public long zJ;

    public void Ry(long j10) {
        this.Ry = j10;
    }

    public void tU(long j10) {
        this.zJ = j10;
    }

    public void Ry(int i10) {
        this.tU = i10;
    }

    @Override // com.bytedance.sdk.openadsdk.LbE.QlQ.tU.zJ
    public void Ry(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("buffers_time", this.Ry);
            jSONObject.put("buffers_count", this.tU);
            jSONObject.put("total_duration", this.zJ);
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("PlayBufferModel", th2.getMessage());
        }
    }
}
