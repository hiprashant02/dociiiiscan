package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class kp {
    private int LbE;
    private String Ry;
    private String tU;
    private int zJ;

    public void Ry(String str) {
        this.Ry = str;
    }

    public void tU(String str) {
        this.tU = str;
    }

    public JSONObject zJ() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(this.Ry)) {
                jSONObject.put("market_dpl", this.Ry);
            }
            if (!TextUtils.isEmpty(this.tU)) {
                jSONObject.put("market_dpl_auto", this.tU);
            }
            jSONObject.put("exec_type", this.zJ);
            jSONObject.put("oem_vendor_type", this.LbE);
            return jSONObject;
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("OemModel", th2.getMessage());
            return null;
        }
    }

    public void Ry(int i10) {
        this.zJ = i10;
    }

    public void tU(int i10) {
        this.LbE = i10;
    }

    public boolean Ry() {
        return this.LbE == 1;
    }

    public String tU() {
        if (this.zJ == 2) {
            return this.tU;
        }
        return this.Ry;
    }

    public static kp Ry(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        kp kpVar = new kp();
        try {
            kpVar.Ry(jSONObject.optString("market_dpl", ""));
            kpVar.tU(jSONObject.optString("market_dpl_auto", ""));
            kpVar.Ry(jSONObject.optInt("exec_type", 0));
            kpVar.tU(jSONObject.optInt("oem_vendor_type", 0));
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("OemModel", th2.getMessage());
        }
        return kpVar;
    }
}
