package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import c4.b;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class pIU {
    private boolean BOt;
    private int ISU;
    private String KN;
    private int LbE;
    private int QM;
    private String QlQ;
    private int Ry;
    private int jC;
    private int tU;
    private boolean zJ;

    public pIU(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.zJ = jSONObject.optBoolean("is_playable");
        this.LbE = jSONObject.optInt("playable_type", 0);
        this.QlQ = jSONObject.optString("playable_style");
        JSONObject optJSONObject = jSONObject.optJSONObject("playable");
        if (optJSONObject != null) {
            this.KN = optJSONObject.optString("playable_url", "");
            this.ISU = optJSONObject.optInt("playable_orientation", 0);
            this.tU = optJSONObject.optInt("new_style", 0);
            this.Ry = optJSONObject.optInt("close_2_app", 0);
            int tU = tU(this.LbE);
            this.jC = optJSONObject.optInt("playable_webview_timeout", tU);
            this.QM = optJSONObject.optInt("playable_js_timeout", tU);
            this.BOt = optJSONObject.optInt("playable_backup_enable", 0) == 1;
        }
    }

    public static String AC(vv vvVar) {
        pIU qv = qv(vvVar);
        if (qv == null) {
            return null;
        }
        return qv.KN;
    }

    public static boolean ACI(vv vvVar) {
        if (ISU(vvVar) && Gn(vvVar) == 1) {
            return true;
        }
        return false;
    }

    public static boolean BOt(vv vvVar) {
        pIU FtF = vvVar.FtF();
        if (FtF == null || !vvVar.KR() || !FtF.zJ || FtF.tU != 1) {
            return false;
        }
        return true;
    }

    public static int FtF(vv vvVar) {
        pIU qv = qv(vvVar);
        if (qv == null) {
            return 0;
        }
        return qv.ISU;
    }

    private static int Gn(vv vvVar) {
        pIU qv = qv(vvVar);
        if (qv == null) {
            return 0;
        }
        return qv.LbE;
    }

    public static boolean ISU(vv vvVar) {
        pIU qv = qv(vvVar);
        if (qv == null || vvVar.KR() || !qv.zJ || TextUtils.isEmpty(yN(vvVar))) {
            return false;
        }
        return true;
    }

    public static boolean KN(vv vvVar) {
        if (QlQ(vvVar) && Gn(vvVar) == 1) {
            return true;
        }
        return false;
    }

    public static boolean LbE(vv vvVar) {
        if (zJ(vvVar) && !QM(vvVar)) {
            return true;
        }
        return false;
    }

    public static boolean QM(vv vvVar) {
        pIU FtF = vvVar.FtF();
        if (FtF == null || !FtF.zJ || FtF.tU != 1) {
            return false;
        }
        return true;
    }

    public static boolean QlQ(vv vvVar) {
        pIU qv = qv(vvVar);
        if (qv == null || !vvVar.KR() || !qv.zJ || TextUtils.isEmpty(yN(vvVar))) {
            return false;
        }
        return true;
    }

    public static int Ry(int i10) {
        return i10 + 10;
    }

    public static long eJ(vv vvVar) {
        pIU qv = qv(vvVar);
        if (qv == null) {
            return 5L;
        }
        return qv.Ry();
    }

    public static boolean fzd(vv vvVar) {
        return true;
    }

    public static boolean jC(vv vvVar) {
        pIU FtF = vvVar.FtF();
        if (FtF == null || vvVar.KR() || !FtF.zJ || FtF.tU != 1) {
            return false;
        }
        return true;
    }

    public static String jOT(vv vvVar) {
        pIU qv = qv(vvVar);
        if (qv == null) {
            return null;
        }
        return qv.QlQ;
    }

    public static boolean kj(vv vvVar) {
        int i10;
        if (vvVar != null && vvVar.Jl() != null) {
            i10 = vvVar.Jl().F();
        } else {
            i10 = 0;
        }
        if (i10 == 1) {
            return false;
        }
        return true;
    }

    public static long kp(vv vvVar) {
        pIU qv = qv(vvVar);
        if (qv == null) {
            return 5L;
        }
        return qv.tU();
    }

    public static boolean pIU(vv vvVar) {
        pIU qv = qv(vvVar);
        if (qv != null && qv.zJ()) {
            return true;
        }
        return false;
    }

    public static boolean pjf(vv vvVar) {
        b Jl = vvVar.Jl();
        if (Jl == null || Jl.F() != 1) {
            return false;
        }
        return true;
    }

    private static pIU qv(vv vvVar) {
        if (vvVar == null) {
            return null;
        }
        return vvVar.FtF();
    }

    public static long ri(vv vvVar) {
        return Math.max(eJ(vvVar), kp(vvVar));
    }

    private static int tU(int i10) {
        return i10 == 1 ? 10 : 5;
    }

    public static boolean vv(vv vvVar) {
        if (ISU(vvVar) && Gn(vvVar) == 0) {
            return true;
        }
        return false;
    }

    public static String yN(vv vvVar) {
        if (vvVar == null) {
            return null;
        }
        pIU FtF = vvVar.FtF();
        if (FtF != null && FtF.zJ) {
            String str = FtF.KN;
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        if (vvVar.ACI() == 20) {
            return vvVar.rn();
        }
        if (vvVar.Jl() == null) {
            return null;
        }
        return vvVar.Jl().a();
    }

    public static boolean zJ(vv vvVar) {
        return tU(vvVar) && Gn(vvVar) == 1;
    }

    public static int Ry(vv vvVar) {
        int i10;
        pIU FtF = vvVar.FtF();
        if (FtF != null && (i10 = FtF.Ry) >= 0 && i10 <= 100) {
            return i10;
        }
        return 0;
    }

    public static boolean tU(vv vvVar) {
        pIU qv = qv(vvVar);
        return (qv == null || !qv.zJ || TextUtils.isEmpty(yN(vvVar))) ? false : true;
    }

    public boolean zJ() {
        return this.BOt;
    }

    public void Ry(JSONObject jSONObject) {
        try {
            jSONObject.put("is_playable", this.zJ);
        } catch (JSONException e10) {
            com.bytedance.sdk.component.utils.AC.Ry("PlayableModel", e10.getMessage());
        }
        if (!TextUtils.isEmpty(this.KN)) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("playable_url", this.KN);
                jSONObject2.put("playable_orientation", this.ISU);
                jSONObject2.put("new_style", this.tU);
                jSONObject2.put("close_2_app", this.Ry);
                jSONObject2.put("playable_webview_timeout", this.jC);
                jSONObject2.put("playable_js_timeout", this.QM);
                jSONObject2.put("playable_backup_enable", this.BOt ? 1 : 0);
                jSONObject.put("playable", jSONObject2);
            } catch (Exception e11) {
                com.bytedance.sdk.component.utils.AC.Ry("PlayableModel", e11.getMessage());
            }
        }
        try {
            jSONObject.put("playable_type", this.LbE);
        } catch (JSONException e12) {
            com.bytedance.sdk.component.utils.AC.Ry("PlayableModel", e12.getMessage());
        }
        try {
            jSONObject.put("playable_style", this.QlQ);
        } catch (JSONException e13) {
            com.bytedance.sdk.component.utils.AC.Ry("PlayableModel", e13.getMessage());
        }
    }

    public int tU() {
        return this.QM;
    }

    public int Ry() {
        return this.jC;
    }
}
