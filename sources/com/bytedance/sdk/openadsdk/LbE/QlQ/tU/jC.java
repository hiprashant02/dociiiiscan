package com.bytedance.sdk.openadsdk.LbE.QlQ.tU;

import org.json.JSONObject;
/* loaded from: classes.dex */
public class jC implements zJ {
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

    @Override // com.bytedance.sdk.openadsdk.LbE.QlQ.tU.zJ
    public void Ry(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("video_start_duration", this.Ry);
            jSONObject.put("video_cache_size", this.tU);
            jSONObject.put("is_auto_play", this.zJ);
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("FeedPlayModel", th2.getMessage());
        }
    }
}
