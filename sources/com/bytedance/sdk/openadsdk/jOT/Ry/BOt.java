package com.bytedance.sdk.openadsdk.jOT.Ry;

import com.bytedance.sdk.component.Ry.FtF;
import java.lang.ref.WeakReference;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class BOt extends com.bytedance.sdk.component.Ry.QlQ<JSONObject, JSONObject> {
    private WeakReference<com.bytedance.sdk.component.QM.LbE> Ry;

    public BOt(com.bytedance.sdk.component.QM.LbE lbE) {
        this.Ry = new WeakReference<>(lbE);
    }

    public static void Ry(FtF ftF, com.bytedance.sdk.component.QM.LbE lbE) {
        ftF.Ry("preventTouchEvent", new BOt(lbE));
    }

    @Override // com.bytedance.sdk.component.Ry.QlQ
    public JSONObject Ry(JSONObject jSONObject, com.bytedance.sdk.component.Ry.KN kn2) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            boolean optBoolean = jSONObject.optBoolean("isPrevent", false);
            com.bytedance.sdk.component.QM.LbE lbE = this.Ry.get();
            if (lbE != null) {
                lbE.setIsPreventTouchEvent(optBoolean);
                jSONObject2.put("success", true);
            } else {
                jSONObject2.put("success", false);
            }
        } catch (Throwable unused) {
            jSONObject2.put("success", false);
        }
        return jSONObject2;
    }
}
