package com.bytedance.sdk.openadsdk.pIU.tU;

import com.bytedance.sdk.openadsdk.core.AC.tU.zJ;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.pIU.tU.QlQ;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.bytedance.sdk.openadsdk.utils.xD;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class LbE {
    public static void Ry(final vv vvVar, final Ry ry, final QlQ.Ry ry2) {
        vvVar.XqX();
        qi.zJ(new com.bytedance.sdk.component.jC.jC("mrc_report") { // from class: com.bytedance.sdk.openadsdk.pIU.tU.LbE.1
            @Override // java.lang.Runnable
            public void run() {
                if (vvVar.TD()) {
                    if (vvVar.eB()) {
                        com.bytedance.sdk.openadsdk.core.AC.tU.zJ.Ry(vvVar.WI(), new zJ.tU("show_urls", vvVar));
                    } else {
                        com.bytedance.sdk.openadsdk.LbE.zJ.Ry(vvVar);
                    }
                }
                String Ry = xD.Ry(vvVar);
                JSONObject jSONObject = new JSONObject();
                Ry ry3 = ry;
                if (ry3 != null) {
                    try {
                        jSONObject.put("root_view", Ry.Ry(ry3));
                        QlQ.Ry ry4 = ry2;
                        if (ry4 != null) {
                            int i10 = ry4.Ry;
                            if (i10 != -1) {
                                jSONObject.put("dynamic_show_type", i10);
                            }
                            int i11 = ry2.tU;
                            if (i11 != -1) {
                                jSONObject.put("ad_show_order", i11 + 1);
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
                com.bytedance.sdk.openadsdk.LbE.zJ.tU(vvVar, Ry, "mrc_show", jSONObject);
            }
        });
    }
}
