package com.bytedance.sdk.openadsdk.core.model;

import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class QlQ {
    private int ISU;
    private int KN;
    private int LbE;
    private List<String> QlQ;
    private int Ry;
    private int tU;
    private List<Integer> zJ;

    public int ISU() {
        return this.LbE;
    }

    public List<Integer> KN() {
        return this.zJ;
    }

    public int LbE() {
        return this.Ry;
    }

    public int QlQ() {
        return this.tU;
    }

    public boolean Ry() {
        return this.KN == 1;
    }

    public JSONObject jC() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("interceptor_x", this.Ry);
            jSONObject.put("interceptor_y", this.tU);
            if (this.zJ != null) {
                JSONArray jSONArray = new JSONArray();
                for (Integer num : this.zJ) {
                    jSONArray.put(num.intValue());
                }
                jSONObject.put("interceptor_page", jSONArray);
            }
            jSONObject.put("interceptor_interval_time", this.LbE);
            if (this.QlQ != null) {
                JSONArray jSONArray2 = new JSONArray();
                for (String str : this.QlQ) {
                    jSONArray2.put(str);
                }
                jSONObject.put("url_regular", jSONArray2);
            }
            jSONObject.put("is_act", this.KN);
            jSONObject.put("boc_index", this.ISU);
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.tU(th2.getMessage());
        }
        return jSONObject;
    }

    public int tU() {
        int i10 = this.ISU;
        if (i10 >= 2) {
            return i10;
        }
        return 0;
    }

    public List<String> zJ() {
        return this.QlQ;
    }

    public void LbE(int i10) {
        this.tU = i10;
    }

    public void QlQ(int i10) {
        this.LbE = i10;
    }

    public void Ry(int i10) {
        this.KN = i10;
    }

    public void tU(int i10) {
        this.ISU = i10;
    }

    public void zJ(int i10) {
        this.Ry = i10;
    }

    public void Ry(List<String> list) {
        this.QlQ = list;
    }

    public void tU(List<Integer> list) {
        this.zJ = list;
    }
}
