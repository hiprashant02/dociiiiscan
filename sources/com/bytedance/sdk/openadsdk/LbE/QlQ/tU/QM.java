package com.bytedance.sdk.openadsdk.LbE.QlQ.tU;

import org.json.JSONObject;
/* loaded from: classes.dex */
public class QM implements zJ {
    private final String Ry;
    private final long tU;

    public QM(String str, long j10) {
        this.Ry = str;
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
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("LoadVideoCancelModel", th2.getMessage());
        }
    }
}
