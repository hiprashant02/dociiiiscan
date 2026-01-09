package com.bytedance.sdk.component.adexpress.dynamic.LbE;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class jC {
    private List<List<jC>> AC;
    private List<jC> BOt;
    private float ISU;
    private float KN;
    private float LbE;
    private QlQ QM;
    private float QlQ;
    private String Ry;
    private boolean fzd;
    private float jC;
    private jC jOT;

    /* renamed from: kj  reason: collision with root package name */
    private Map<String, String> f10710kj = new HashMap();
    private Map<Integer, String> pjf = new HashMap();
    private float tU;
    private String yN;
    private float zJ;

    public jC AC() {
        return this.jOT;
    }

    public boolean ACI() {
        List<jC> list = this.BOt;
        if (list != null && list.size() > 0) {
            return false;
        }
        return true;
    }

    public QlQ BOt() {
        return this.QM;
    }

    public List<List<jC>> FtF() {
        return this.AC;
    }

    public float ISU() {
        return this.zJ;
    }

    public float KN() {
        return this.tU;
    }

    public float LbE() {
        return this.LbE;
    }

    public float QM() {
        return this.ISU;
    }

    public float QlQ() {
        return this.QlQ;
    }

    public String Ry() {
        return this.yN;
    }

    public void eJ() {
        List<List<jC>> list = this.AC;
        if (list != null && list.size() > 0) {
            ArrayList arrayList = new ArrayList();
            for (List<jC> list2 : this.AC) {
                if (list2 != null && list2.size() > 0) {
                    arrayList.add(list2);
                }
            }
            this.AC = arrayList;
        }
    }

    public int fzd() {
        KN QlQ = this.QM.QlQ();
        return QlQ.Fyd() + QlQ.HVo();
    }

    public float jC() {
        return this.KN;
    }

    public List<jC> jOT() {
        return this.BOt;
    }

    public float kj() {
        KN QlQ = this.QM.QlQ();
        return yN() + QlQ.kj() + QlQ.pjf() + (QlQ.AC() * 2.0f);
    }

    public boolean kp() {
        return TextUtils.equals(this.QM.QlQ().bi(), "flex");
    }

    public String pIU() {
        return this.QM.QlQ().pIU();
    }

    public float pjf() {
        KN QlQ = this.QM.QlQ();
        return fzd() + QlQ.FtF() + QlQ.fzd() + (QlQ.AC() * 2.0f);
    }

    public boolean qv() {
        if (this.QM.QlQ().LM() >= 0 && this.QM.QlQ().Kuk() >= 0 && this.QM.QlQ().wJ() >= 0 && this.QM.QlQ().SaP() >= 0) {
            return false;
        }
        return true;
    }

    public Map<String, String> ri() {
        return this.f10710kj;
    }

    public Map<Integer, String> tU() {
        return this.pjf;
    }

    public String toString() {
        return "DynamicLayoutUnit{id='" + this.Ry + "', x=" + this.tU + ", y=" + this.zJ + ", width=" + this.KN + ", height=" + this.ISU + ", remainWidth=" + this.jC + ", rootBrick=" + this.QM + ", childrenBrickUnits=" + this.BOt + '}';
    }

    public boolean vv() {
        return this.fzd;
    }

    public int yN() {
        KN QlQ = this.QM.QlQ();
        return QlQ.nvZ() + QlQ.FQj();
    }

    public String zJ() {
        return this.Ry;
    }

    public void ISU(float f10) {
        this.jC = f10;
    }

    public void KN(float f10) {
        this.ISU = f10;
    }

    public void LbE(float f10) {
        this.zJ = f10;
    }

    public void QlQ(float f10) {
        this.KN = f10;
    }

    public void Ry(String str) {
        this.yN = str;
    }

    public void tU(String str) {
        this.Ry = str;
    }

    public void zJ(float f10) {
        this.tU = f10;
    }

    public void Ry(JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() == 0) {
                    return;
                }
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    JSONObject optJSONObject = jSONArray.optJSONObject(i10);
                    this.pjf.put(Integer.valueOf(optJSONObject.optInt("id")), optJSONObject.optString("value"));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void tU(float f10) {
        this.QlQ = f10;
    }

    public void zJ(String str) {
        this.QM.QlQ().KN(str);
    }

    public void tU(List<List<jC>> list) {
        this.AC = list;
    }

    public void Ry(float f10) {
        this.LbE = f10;
    }

    public void Ry(QlQ qlQ) {
        this.QM = qlQ;
    }

    public void Ry(List<jC> list) {
        this.BOt = list;
    }

    public void Ry(jC jCVar) {
        this.jOT = jCVar;
    }

    public void Ry(boolean z10) {
        this.fzd = z10;
    }

    public void Ry(String str, String str2) {
        this.f10710kj.put(str, str2);
    }

    public String Ry(int i10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.QM.tU());
        sb2.append(":");
        sb2.append(this.Ry);
        if (this.QM.QlQ() != null) {
            sb2.append(":");
            sb2.append(this.QM.QlQ().JjF());
        }
        sb2.append(":");
        sb2.append(i10);
        return sb2.toString();
    }
}
