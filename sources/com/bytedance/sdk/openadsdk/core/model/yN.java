package com.bytedance.sdk.openadsdk.core.model;

import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class yN {
    private final int LbE;
    private final int Ry;
    private final int tU;
    private final int zJ;

    public yN(JSONObject jSONObject) {
        this.Ry = jSONObject.optInt("auto_click", 0);
        this.tU = jSONObject.optInt("close_jump_probability", 0);
        this.zJ = jSONObject.optInt("skip_jump_probability", 0);
        this.LbE = jSONObject.optInt("hidden_bar", 0);
    }

    public boolean LbE() {
        if (this.LbE == 1) {
            return true;
        }
        return false;
    }

    public JSONObject QlQ() {
        try {
            JSONObject jSONObject = new JSONObject();
            int i10 = this.Ry;
            if (i10 == 1) {
                jSONObject.put("auto_click", i10);
            }
            int i11 = this.tU;
            if (i11 > 0 && i11 <= 100) {
                jSONObject.put("close_jump_probability", i11);
            }
            int i12 = this.zJ;
            if (i12 > 0 && i12 <= 100) {
                jSONObject.put("skip_jump_probability", i12);
            }
            if (this.LbE == 1) {
                jSONObject.put("hidden_bar", 1);
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    public int Ry() {
        return this.Ry;
    }

    public int tU() {
        int i10 = this.tU;
        if (i10 >= 0 && i10 <= 100) {
            return i10;
        }
        return 0;
    }

    public int zJ() {
        int i10 = this.zJ;
        if (i10 >= 0 && i10 <= 100) {
            return i10;
        }
        return 0;
    }

    public static boolean Ry(vv vvVar) {
        if (vvVar == null || !vvVar.OT() || vvVar.Dct() == null) {
            return false;
        }
        return vvVar.Dct().LbE();
    }
}
