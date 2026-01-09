package com.bytedance.sdk.openadsdk.BOt;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.openadsdk.ACI.Ry.Ry.ISU;
import com.bytedance.sdk.openadsdk.ACI.Ry.Ry.KN;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.utils.xD;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Ry implements zJ {
    private final vv Ry;
    private final tU tU;
    private final Map<String, KN> zJ = new HashMap();

    private Ry(tU tUVar, vv vvVar) {
        this.tU = tUVar;
        this.Ry = vvVar;
    }

    public static Ry Ry(tU tUVar, vv vvVar) {
        return new Ry(tUVar, vvVar);
    }

    @Override // com.bytedance.sdk.openadsdk.BOt.zJ
    public void Ry() {
        this.zJ.clear();
    }

    private vv Ry(JSONObject jSONObject, String str) {
        String Ry;
        if (jSONObject == null) {
            return null;
        }
        vv LbE = vv.LbE();
        LbE.LbE(jSONObject);
        if (!TextUtils.isEmpty(str)) {
            LbE.ri(str);
        }
        if (this.Ry == null) {
            return LbE;
        }
        String Ry2 = LbE.XXD() != null ? LbE.XXD().Ry() : null;
        if (TextUtils.isEmpty(Ry2)) {
            return this.Ry;
        }
        com.bytedance.sdk.openadsdk.core.model.zJ XXD = this.Ry.XXD();
        if (XXD != null && Ry2.equals(XXD.Ry())) {
            return this.Ry;
        }
        JSONObject jSONObject2 = new JSONObject();
        if (XXD != null) {
            try {
                Ry = XXD.Ry();
            } catch (JSONException unused) {
            }
        } else {
            Ry = "null";
        }
        jSONObject2.put("lu", Ry);
        jSONObject2.put("ju", Ry2);
        vv vvVar = this.Ry;
        com.bytedance.sdk.openadsdk.core.LbE.Ry(vvVar, xD.Ry(vvVar), -5, jSONObject2);
        if (XXD != null && Ry2.contains("play.google.com/store") && !Ry2.contains("referrer")) {
            LbE.XXD().Ry(XXD.Ry());
        }
        return LbE;
    }

    @Override // com.bytedance.sdk.openadsdk.BOt.zJ
    public void Ry(Context context, JSONObject jSONObject, String str, int i10, boolean z10) {
        JSONObject optJSONObject;
        if (context == null || jSONObject == null || (optJSONObject = jSONObject.optJSONObject("data")) == null) {
            return;
        }
        Ry(context, Ry(optJSONObject, str), optJSONObject, i10, z10);
    }

    private void Ry(Context context, vv vvVar, JSONObject jSONObject, int i10, boolean z10) {
        if (context == null || vvVar == null || vvVar.XXD() == null || jSONObject == null || this.tU == null || this.zJ.get(vvVar.XXD().Ry()) != null) {
            return;
        }
        String tU = xD.tU(i10);
        if (TextUtils.isEmpty(tU)) {
            return;
        }
        this.zJ.put(vvVar.XXD().Ry(), Ry(context, vvVar, jSONObject, tU, z10));
    }

    @Override // com.bytedance.sdk.openadsdk.BOt.zJ
    public void Ry(Context context, JSONObject jSONObject, String str) {
        vv vvVar;
        if (context == null || (vvVar = this.Ry) == null) {
            return;
        }
        ISU.Ry(context, vvVar, str).LbE();
    }

    @Override // com.bytedance.sdk.openadsdk.BOt.zJ
    public void Ry(JSONObject jSONObject) {
        JSONObject optJSONObject;
        if (jSONObject == null || (optJSONObject = jSONObject.optJSONObject("data")) == null) {
            return;
        }
        Ry(Ry(optJSONObject, (String) null), optJSONObject);
    }

    private void Ry(vv vvVar, JSONObject jSONObject) {
        if (this.tU == null || vvVar == null || vvVar.XXD() == null) {
            return;
        }
        String Ry = vvVar.XXD().Ry();
        if (this.zJ.containsKey(Ry)) {
            this.zJ.remove(Ry);
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("message", "success");
                jSONObject2.put("status", "unsubscribed");
                jSONObject2.put("appad", jSONObject);
                this.tU.Ry("app_ad_event", jSONObject2);
            } catch (JSONException e10) {
                AC.Ry("JsAppAdDownloadManager", e10.getMessage());
            }
        }
    }

    private KN Ry(Context context, vv vvVar, JSONObject jSONObject, String str, boolean z10) {
        KN Ry = ISU.Ry(context, vvVar, str);
        Ry.Ry(true);
        return Ry;
    }
}
