package com.bytedance.sdk.openadsdk.core.settings;

import com.bytedance.sdk.openadsdk.core.settings.QlQ;
import com.bytedance.sdk.openadsdk.core.settings.kj;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Ry extends kj {
    public Ry() {
        super("tt_set_apm.prop", new kj.Ry() { // from class: com.bytedance.sdk.openadsdk.core.settings.Ry.1
            @Override // com.bytedance.sdk.openadsdk.core.settings.kj.Ry
            public void Ry() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.settings.kj.Ry
            public void tU() {
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.QlQ
    public void Ry(JSONObject jSONObject) {
        QlQ.Ry Ry = Ry();
        if (jSONObject.has("apm_url")) {
            Ry.Ry("apm_url", jSONObject.optString("apm_url"));
        }
        if (jSONObject.has("perf_con")) {
            try {
                JSONObject optJSONObject = jSONObject.optJSONObject("perf_con");
                if (optJSONObject != null && optJSONObject.has("perf_con_apm")) {
                    Ry.Ry("perf_con_apm", optJSONObject.optInt("perf_con_apm"));
                }
            } catch (Exception unused) {
            }
        }
        Ry.Ry();
        LbE();
    }
}
