package com.bytedance.sdk.openadsdk.jOT.Ry;

import com.bytedance.sdk.component.Ry.FtF;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class QlQ extends com.bytedance.sdk.component.Ry.QlQ<JSONObject, JSONObject> {
    private JSONObject Ry;

    public QlQ(JSONObject jSONObject) {
        this.Ry = jSONObject;
    }

    public static void Ry(FtF ftF, JSONObject jSONObject) {
        ftF.Ry("getData", new QlQ(jSONObject));
    }

    @Override // com.bytedance.sdk.component.Ry.QlQ
    public JSONObject Ry(JSONObject jSONObject, com.bytedance.sdk.component.Ry.KN kn2) {
        return com.bytedance.sdk.openadsdk.core.jC.Ry.tU.Ry(this.Ry, jSONObject);
    }
}
