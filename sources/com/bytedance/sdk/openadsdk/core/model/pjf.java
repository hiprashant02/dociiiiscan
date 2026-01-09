package com.bytedance.sdk.openadsdk.core.model;

import org.json.JSONObject;
/* loaded from: classes.dex */
public class pjf {
    public static int Ry = 1;
    public static int tU = 2;
    private int zJ = 5;
    private int LbE = 30;
    private int QlQ = 70;
    private int KN = 1;
    private int ISU = Ry;

    public int LbE() {
        return this.KN;
    }

    public int QlQ() {
        return this.ISU;
    }

    public int Ry() {
        return this.zJ;
    }

    public int tU() {
        return this.LbE;
    }

    public int zJ() {
        return this.QlQ;
    }

    public void LbE(int i10) {
        this.KN = i10;
    }

    public void QlQ(int i10) {
        this.ISU = i10;
    }

    public void Ry(int i10) {
        this.zJ = i10;
    }

    public void tU(int i10) {
        this.LbE = i10;
    }

    public void zJ(int i10) {
        this.QlQ = i10;
    }

    public JSONObject Ry(JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("ceiling_time", this.zJ);
            jSONObject.put("ceiling_ratio", this.LbE);
            jSONObject.put("expand_ratio", this.QlQ);
            jSONObject.put("back_type", this.KN);
            jSONObject.put("boc_return_type", this.ISU);
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("InteractionParams", th2.getMessage());
        }
        return jSONObject;
    }
}
