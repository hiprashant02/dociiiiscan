package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import com.box.androidsdk.content.models.BoxError;
import com.bytedance.sdk.openadsdk.core.model.vv;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Ry {
    private boolean BOt;
    private C0244Ry LbE;
    private long QM;
    private boolean QlQ;
    private String Ry;
    private String fzd;
    private String jC;
    private int tU;
    private int yN;
    private String zJ;
    private List<vv> KN = new ArrayList();
    private List<jC> ISU = new ArrayList();
    private JSONObject jOT = new JSONObject();
    private volatile boolean AC = false;

    /* renamed from: com.bytedance.sdk.openadsdk.core.model.Ry$Ry  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0244Ry extends vv.Ry {
        private int Ry;

        public void Ry(int i10) {
            this.Ry = i10;
        }

        public JSONObject tU() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", KN());
                jSONObject.put("md5", ISU());
                jSONObject.put("url", jC());
                jSONObject.put("data", QM());
                jSONObject.put("diff_data", BOt());
                jSONObject.put("version", QlQ());
                jSONObject.put("dynamic_creative", jOT());
                jSONObject.put("count_down_time", Ry());
                return jSONObject;
            } catch (Throwable unused) {
                return null;
            }
        }

        public int Ry() {
            return this.Ry;
        }

        public static C0244Ry Ry(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            C0244Ry c0244Ry = new C0244Ry();
            c0244Ry.zJ(jSONObject.optString("id"));
            c0244Ry.LbE(jSONObject.optString("md5"));
            c0244Ry.QlQ(jSONObject.optString("url"));
            c0244Ry.KN(jSONObject.optString("data"));
            c0244Ry.ISU(jSONObject.optString("diff_data"));
            c0244Ry.tU(jSONObject.optString("version"));
            c0244Ry.jC(jSONObject.optString("dynamic_creative"));
            c0244Ry.Ry(jSONObject.optInt("count_down_time"));
            if (Ry(c0244Ry)) {
                return c0244Ry;
            }
            return null;
        }

        private static boolean Ry(C0244Ry c0244Ry) {
            return (c0244Ry == null || TextUtils.isEmpty(c0244Ry.KN()) || TextUtils.isEmpty(c0244Ry.jC())) ? false : true;
        }
    }

    public boolean AC() {
        if (this.yN == 1) {
            return true;
        }
        return false;
    }

    public boolean BOt() {
        return this.AC;
    }

    public boolean ISU() {
        if (QM() != null && LbE() != null && LbE().size() > 1) {
            this.QlQ = true;
        } else {
            this.QlQ = false;
            Ry((C0244Ry) null);
        }
        return this.QlQ;
    }

    public vv KN() {
        if (this.KN.size() > 0) {
            return this.KN.get(0);
        }
        return null;
    }

    public List<vv> LbE() {
        return this.KN;
    }

    public C0244Ry QM() {
        return this.LbE;
    }

    public boolean QlQ() {
        List<vv> list = this.KN;
        if (list != null && list.size() > 0) {
            return true;
        }
        return false;
    }

    public JSONObject Ry() {
        return this.jOT;
    }

    public String fzd() {
        return this.fzd;
    }

    public boolean jC() {
        return this.BOt;
    }

    public void jOT() {
        this.AC = false;
    }

    public String tU() {
        vv KN = KN();
        return KN != null ? KN.Vr() : "";
    }

    public JSONObject yN() {
        try {
            JSONObject jSONObject = new JSONObject();
            C0244Ry QM = QM();
            if (QM != null) {
                JSONObject jSONObject2 = new JSONObject();
                JSONObject tU = QM.tU();
                if (tU != null) {
                    jSONObject2.put("tpl_info", tU);
                    jSONObject.put("choose_ui_data", jSONObject2);
                }
            }
            List<vv> list = this.KN;
            if (list != null && list.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                for (int i10 = 0; i10 < this.KN.size(); i10++) {
                    jSONArray.put(this.KN.get(i10).Qd());
                }
                jSONObject.put("creatives", jSONArray);
            }
            jSONObject.put("is_choose_ad_original", this.BOt);
            jSONObject.put("multi_ad_style", this.yN);
            jSONObject.put(BoxError.FIELD_REQUEST_ID, this.Ry);
            return jSONObject;
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("AdInfo", "toJsonObj: ", th2);
            return null;
        }
    }

    public int zJ() {
        return this.tU;
    }

    public void LbE(String str) {
        this.fzd = str;
    }

    public void Ry(JSONObject jSONObject) {
        this.jOT = jSONObject;
    }

    public void zJ(String str) {
        this.jC = str;
    }

    public static Ry zJ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            Ry ry = new Ry();
            JSONObject optJSONObject = jSONObject.optJSONObject("choose_ui_data");
            if (optJSONObject != null) {
                ry.tU(optJSONObject);
            }
            ry.tU(jSONObject.optInt("multi_ad_style", 0));
            JSONArray optJSONArray = jSONObject.optJSONArray("creatives");
            if (optJSONArray != null) {
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
                    vv Ry = com.bytedance.sdk.openadsdk.core.tU.Ry(optJSONArray.optJSONObject(i10));
                    if (Ry != null) {
                        Ry.QM(ry.AC());
                        arrayList.add(Ry);
                    }
                }
                ry.Ry(arrayList);
            }
            ry.Ry(jSONObject.optBoolean("is_choose_ad_original", false));
            ry.Ry(jSONObject.optString(BoxError.FIELD_REQUEST_ID, ""));
            return ry;
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("AdInfo", "fromJson: ", th2);
            return null;
        }
    }

    public void Ry(String str) {
        this.Ry = str;
    }

    public void tU(String str) {
        this.zJ = str;
    }

    public void Ry(int i10) {
        this.tU = i10;
    }

    public void tU(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        Ry(C0244Ry.Ry(jSONObject.optJSONObject("tpl_info")));
    }

    public void Ry(vv vvVar) {
        this.KN.add(vvVar);
    }

    public void tU(int i10) {
        this.yN = i10;
    }

    public void Ry(List<vv> list) {
        this.KN = list;
    }

    public void Ry(jC jCVar) {
        this.ISU.add(jCVar);
    }

    public void Ry(long j10) {
        this.QM = j10;
    }

    public static Map<String, vv> Ry(Ry ry) {
        if (ry == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (vv vvVar : ry.LbE()) {
            if (!TextUtils.isEmpty(vvVar.LM())) {
                hashMap.put(vvVar.LM(), vvVar);
            }
        }
        if (hashMap.size() != 0) {
            return hashMap;
        }
        return null;
    }

    public void Ry(boolean z10) {
        this.BOt = z10;
    }

    public void Ry(C0244Ry c0244Ry) {
        this.LbE = c0244Ry;
        if (c0244Ry == null) {
            return;
        }
        com.bytedance.sdk.component.adexpress.Ry.tU.tU.Ry(vv.Ry.Ry(c0244Ry, ""));
    }
}
