package com.bytedance.sdk.openadsdk.LbE.QlQ.tU;

import org.json.JSONObject;
/* loaded from: classes.dex */
public class LbE implements zJ {
    public int LbE = 0;
    public long Ry;
    public long tU;
    public int zJ;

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
            jSONObject.put("total_duration", this.Ry);
            jSONObject.put("buffers_time", this.tU);
            jSONObject.put("break_reason", this.zJ);
            jSONObject.put("video_backup", this.LbE);
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("FeedBreakModel", th2.getMessage());
        }
    }
}
