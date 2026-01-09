package com.bytedance.sdk.openadsdk.LbE.tU;

import org.json.JSONObject;
/* loaded from: classes.dex */
public class zJ implements tU {
    tU Ry;

    @Override // com.bytedance.sdk.openadsdk.LbE.tU.tU
    public void Ry(JSONObject jSONObject, long j10) {
        tU tUVar = this.Ry;
        if (tUVar != null) {
            tUVar.Ry(jSONObject, j10);
        }
        if (j10 <= 0) {
            j10 = System.currentTimeMillis();
        }
        jSONObject.put("event_ts", j10);
    }
}
