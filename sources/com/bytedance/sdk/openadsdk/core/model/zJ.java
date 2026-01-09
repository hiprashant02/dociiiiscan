package com.bytedance.sdk.openadsdk.core.model;

import com.box.androidsdk.content.models.BoxSharedLink;
import com.ironsource.b9;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class zJ {
    private int ISU;
    private String Ry = "";
    private String tU = "";
    private String zJ = "";
    private String LbE = "";
    private double QlQ = -1.0d;
    private int KN = -1;

    public String ISU() {
        return this.LbE;
    }

    public int KN() {
        return this.ISU;
    }

    public double LbE() {
        return this.QlQ;
    }

    public int QlQ() {
        return this.KN;
    }

    public String Ry() {
        return this.Ry;
    }

    public JSONObject jC() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("app_name", tU());
            jSONObject.put("app_size", KN());
            jSONObject.put("comment_num", QlQ());
            jSONObject.put(BoxSharedLink.FIELD_DOWNLOAD_URL, Ry());
            jSONObject.put(b9.h.V, zJ());
            jSONObject.put("score", LbE());
            jSONObject.put("app_category", ISU());
        } catch (Exception e10) {
            com.bytedance.sdk.component.utils.AC.tU(e10.toString());
        }
        return jSONObject;
    }

    public String tU() {
        return this.tU;
    }

    public String zJ() {
        return this.zJ;
    }

    public void LbE(String str) {
        this.LbE = str;
    }

    public void Ry(String str) {
        this.Ry = str;
    }

    public void tU(String str) {
        this.tU = str;
    }

    public void zJ(String str) {
        this.zJ = str;
    }

    public void Ry(double d10) {
        if (d10 >= 1.0d && d10 <= 5.0d) {
            this.QlQ = d10;
        } else {
            this.QlQ = -1.0d;
        }
    }

    public void tU(int i10) {
        this.ISU = i10;
    }

    public void Ry(int i10) {
        if (i10 <= 0) {
            this.KN = -1;
        } else {
            this.KN = i10;
        }
    }
}
