package com.bytedance.sdk.component.adexpress.dynamic.QlQ;

import com.bytedance.sdk.component.adexpress.tU.yN;
import com.ironsource.b9;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class ISU implements jC {
    private com.bytedance.sdk.component.adexpress.dynamic.KN.tU Ry;

    /* JADX INFO: Access modifiers changed from: private */
    public void tU(yN yNVar) {
        try {
            JSONObject zJ = yNVar.zJ();
            JSONObject jSONObject = new JSONObject(zJ.optString("template_Plugin"));
            JSONObject optJSONObject = zJ.optJSONObject("creative");
            com.bytedance.sdk.component.adexpress.dynamic.LbE.jC Ry = new KN(jSONObject, optJSONObject, zJ.optJSONObject("AdSize"), new JSONObject(zJ.optString("diff_template_Plugin"))).Ry(yNVar.tU(), yNVar.BOt(), optJSONObject.optDouble("score_exact_i18n"), optJSONObject.optString("comment_num_i18n"), yNVar);
            try {
                JSONObject jSONObject2 = new JSONObject(optJSONObject.optString("dynamic_creative"));
                Ry.Ry(jSONObject2.optString(b9.h.S));
                Ry.Ry(jSONObject2.optJSONArray("material_center"));
            } catch (Throwable unused) {
            }
            this.Ry.Ry(Ry);
        } catch (Exception unused2) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.QlQ.jC
    public void Ry(com.bytedance.sdk.component.adexpress.dynamic.KN.tU tUVar) {
        this.Ry = tUVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.QlQ.jC
    public void Ry(final yN yNVar) {
        if (yNVar.AC() == 1) {
            tU(yNVar);
        } else {
            com.bytedance.sdk.component.adexpress.LbE.LbE.Ry(new com.bytedance.sdk.component.jC.jC("dynamicparse") { // from class: com.bytedance.sdk.component.adexpress.dynamic.QlQ.ISU.1
                @Override // java.lang.Runnable
                public void run() {
                    ISU.this.tU(yNVar);
                }
            }, 5);
        }
    }
}
