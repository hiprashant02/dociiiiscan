package com.bytedance.sdk.openadsdk.LbE.QlQ.tU;

import org.json.JSONObject;
/* loaded from: classes.dex */
public class QlQ implements zJ {
    private long Ry;
    private long tU;

    public void Ry(long j10) {
        this.Ry = j10;
    }

    public void tU(long j10) {
        this.tU = j10;
    }

    @Override // com.bytedance.sdk.openadsdk.LbE.QlQ.tU.zJ
    public void Ry(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("buffers_time", this.Ry);
            jSONObject.put("total_duration", this.tU);
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("FeedContinueModel", th2.getMessage());
        }
    }
}
