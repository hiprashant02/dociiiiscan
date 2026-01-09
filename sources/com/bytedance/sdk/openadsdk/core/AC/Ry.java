package com.bytedance.sdk.openadsdk.core.AC;

import android.text.TextUtils;
import com.box.androidsdk.content.models.BoxItem;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.ironsource.b9;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Ry {
    private int BOt;
    private String ISU;
    private String KN;
    private String LbE;
    private int QM;
    private String QlQ;
    private double jC;
    private String jOT;

    /* renamed from: kj  reason: collision with root package name */
    private String f10847kj;
    tU tU;
    zJ zJ;
    LbE Ry = new LbE(this);
    private final Set<BOt> AC = new HashSet();
    private String yN = "VAST_ACTION_BUTTON";
    private boolean fzd = false;

    private JSONArray pjf() {
        JSONArray jSONArray = new JSONArray();
        for (BOt bOt : this.AC) {
            if (bOt != null) {
                jSONArray.put(bOt.LbE());
            }
        }
        return jSONArray;
    }

    public int AC() {
        return this.QM;
    }

    public JSONObject BOt() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("videoTrackers", this.Ry.Ry());
        tU tUVar = this.tU;
        if (tUVar != null) {
            jSONObject.put("vastIcon", tUVar.Ry());
        }
        zJ zJVar = this.zJ;
        if (zJVar != null) {
            jSONObject.put("endCard", zJVar.Ry());
        }
        jSONObject.put(b9.h.D0, this.LbE);
        jSONObject.put(BoxItem.FIELD_DESCRIPTION, this.QlQ);
        jSONObject.put("clickThroughUrl", this.KN);
        jSONObject.put("videoUrl", this.ISU);
        jSONObject.put("videDuration", this.jC);
        jSONObject.put("tag", this.jOT);
        jSONObject.put("videoWidth", this.QM);
        jSONObject.put("videoHeight", this.BOt);
        jSONObject.put("viewabilityVendor", pjf());
        return jSONObject;
    }

    public String ISU() {
        return this.ISU;
    }

    public String KN() {
        return this.KN;
    }

    public String LbE() {
        return this.LbE;
    }

    public String QM() {
        zJ zJVar;
        String str = this.KN;
        if (!TextUtils.isEmpty(this.f10847kj)) {
            String str2 = this.f10847kj;
            this.f10847kj = null;
            return str2;
        }
        String str3 = this.yN;
        str3.hashCode();
        if (!str3.equals("VAST_ICON")) {
            if (str3.equals("VAST_END_CARD") && (zJVar = this.zJ) != null && !TextUtils.isEmpty(zJVar.jC)) {
                str = this.zJ.jC;
            }
        } else {
            tU tUVar = this.tU;
            if (tUVar != null && !TextUtils.isEmpty(tUVar.jC)) {
                str = this.tU.jC;
            }
        }
        this.yN = "VAST_ACTION_BUTTON";
        return str;
    }

    public String QlQ() {
        return this.QlQ;
    }

    public LbE Ry() {
        return this.Ry;
    }

    public Set<BOt> fzd() {
        return this.AC;
    }

    public double jC() {
        return this.jC;
    }

    public String jOT() {
        return this.jOT;
    }

    public void kj() {
        this.fzd = true;
    }

    public tU tU() {
        return this.tU;
    }

    public int yN() {
        return this.BOt;
    }

    public zJ zJ() {
        return this.zJ;
    }

    public void ISU(String str) {
        this.f10847kj = str;
    }

    public void KN(String str) {
        this.jOT = str;
        this.Ry.Ry(str);
    }

    public void LbE(String str) {
        this.ISU = str;
    }

    public void QlQ(String str) {
        this.yN = str;
    }

    public void Ry(tU tUVar) {
        if (tUVar != null) {
            tUVar.Ry(this.ISU);
        }
        this.tU = tUVar;
    }

    public void tU(String str) {
        this.QlQ = str;
    }

    public void zJ(String str) {
        this.KN = str;
    }

    public void tU(int i10) {
        this.BOt = i10;
    }

    public void Ry(zJ zJVar) {
        if (zJVar != null) {
            zJVar.Ry(this.ISU);
        }
        this.zJ = zJVar;
    }

    public void Ry(String str) {
        this.LbE = str;
    }

    public void Ry(double d10) {
        this.jC = d10;
    }

    public static Ry Ry(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        Ry ry = new Ry();
        ry.Ry.Ry(jSONObject.optJSONObject("videoTrackers"));
        ry.tU = tU.Ry(jSONObject.optJSONObject("vastIcon"));
        ry.zJ = zJ.tU(jSONObject.optJSONObject("endCard"));
        ry.LbE = jSONObject.optString(b9.h.D0);
        ry.QlQ = jSONObject.optString(BoxItem.FIELD_DESCRIPTION);
        ry.KN = jSONObject.optString("clickThroughUrl");
        ry.ISU = jSONObject.optString("videoUrl");
        ry.jC = jSONObject.optDouble("videDuration");
        ry.jOT = jSONObject.optString("tag");
        ry.QM = jSONObject.optInt("videoWidth");
        ry.QM = jSONObject.optInt("videoHeight");
        ry.AC.addAll(BOt.Ry(jSONObject.optJSONArray("viewabilityVendor")));
        return ry;
    }

    public void Ry(vv vvVar) {
        this.Ry.Ry(vvVar);
        tU tUVar = this.tU;
        if (tUVar != null) {
            tUVar.Ry(vvVar);
        }
        zJ zJVar = this.zJ;
        if (zJVar != null) {
            zJVar.Ry(vvVar);
        }
    }

    public void Ry(int i10) {
        this.QM = i10;
    }

    public void Ry(Set<BOt> set) {
        if (set == null || set.size() <= 0) {
            return;
        }
        this.AC.addAll(set);
    }
}
