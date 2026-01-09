package com.bytedance.sdk.openadsdk.jOT.Ry;

import com.bytedance.sdk.component.Ry.FtF;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.openadsdk.core.iy;
import com.bytedance.sdk.openadsdk.core.model.vv;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class KN extends com.bytedance.sdk.component.Ry.QlQ<JSONObject, JSONObject> {
    private final WeakReference<iy> Ry;

    public KN(iy iyVar) {
        this.Ry = new WeakReference<>(iyVar);
    }

    public static void Ry(FtF ftF, iy iyVar) {
        ftF.Ry("interactiveFinish", new KN(iyVar));
    }

    @Override // com.bytedance.sdk.component.Ry.QlQ
    public JSONObject Ry(JSONObject jSONObject, com.bytedance.sdk.component.Ry.KN kn2) {
        JSONObject jSONObject2 = new JSONObject();
        WeakReference<iy> weakReference = this.Ry;
        if (weakReference != null && weakReference.get() != null) {
            iy iyVar = this.Ry.get();
            vv zJ = iyVar.zJ();
            try {
                boolean z10 = true;
                int i10 = 0;
                if (jSONObject.optInt("finish", 1) != 1) {
                    z10 = false;
                }
                int optInt = jSONObject.optInt("reduce_duration", -1);
                int xcC = zJ != null ? zJ.xcC() : 0;
                if (optInt >= 0 && xcC >= 0) {
                    optInt = Math.min(optInt, xcC);
                } else if (optInt < 0) {
                    optInt = xcC >= 0 ? xcC : 0;
                }
                if (z10) {
                    iyVar.zJ(optInt);
                } else {
                    i10 = -1;
                }
                jSONObject2.put("code", i10);
                jSONObject2.put("reduce_duration", optInt);
            } catch (JSONException e10) {
                AC.Ry("InteractiveFinishMethod", e10.getMessage());
            }
        }
        return jSONObject2;
    }
}
