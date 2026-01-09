package com.bytedance.sdk.openadsdk.core.settings;

import com.bytedance.sdk.openadsdk.core.settings.QlQ;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class BOt extends kj {
    public BOt() {
        super("tt_set_mediation.prop", null);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.QlQ
    public void Ry(JSONObject jSONObject) {
        if (jSONObject.has("mediation_init_conf")) {
            QlQ.Ry Ry = Ry();
            Ry.Ry("mediation_init_conf", jSONObject.optString("mediation_init_conf"));
            Ry.Ry();
            LbE();
        }
    }
}
