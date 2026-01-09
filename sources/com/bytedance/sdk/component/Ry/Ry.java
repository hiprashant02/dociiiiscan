package com.bytedance.sdk.component.Ry;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.component.Ry.ISU;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public abstract class Ry {
    ISU ISU;
    protected String QlQ;
    protected Context Ry;
    protected yN tU;
    protected jC zJ;
    protected Handler LbE = new Handler(Looper.getMainLooper());
    protected volatile boolean KN = false;
    private final Map<String, ISU> jC = new HashMap();

    protected abstract Context Ry(BOt bOt);

    protected abstract String Ry();

    protected abstract void Ry(String str);

    /* JADX INFO: Access modifiers changed from: protected */
    public void invokeMethod(final String str) {
        if (this.KN) {
            return;
        }
        this.LbE.post(new Runnable() { // from class: com.bytedance.sdk.component.Ry.Ry.1
            @Override // java.lang.Runnable
            public void run() {
                pjf pjfVar;
                if (!Ry.this.KN) {
                    try {
                        pjfVar = Ry.this.Ry(new JSONObject(str));
                    } catch (Exception unused) {
                        pjfVar = null;
                    }
                    if (pjf.Ry(pjfVar)) {
                        Objects.toString(pjfVar);
                        if (pjfVar != null) {
                            Ry.this.tU(qv.Ry(new ACI(pjfVar.Ry, "Failed to parse invocation.")), pjfVar);
                            return;
                        }
                        return;
                    }
                    Ry.this.Ry(pjfVar);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void tU() {
        this.ISU.Ry();
        for (ISU isu : this.jC.values()) {
            isu.Ry();
        }
        this.LbE.removeCallbacksAndMessages(null);
        this.KN = true;
    }

    protected abstract void tU(BOt bOt);

    /* JADX INFO: Access modifiers changed from: protected */
    public void Ry(String str, pjf pjfVar) {
        Ry(str);
    }

    protected final void Ry(pjf pjfVar) {
        String Ry;
        if (this.KN || (Ry = Ry()) == null) {
            return;
        }
        ISU tU = tU(pjfVar.ISU);
        if (tU == null) {
            pjfVar.toString();
            if (this.tU != null) {
                Ry();
            }
            tU(qv.Ry(new ACI(-4, "Namespace " + pjfVar.ISU + " unknown.")), pjfVar);
            return;
        }
        KN kn2 = new KN();
        kn2.tU = Ry;
        kn2.Ry = this.Ry;
        kn2.zJ = tU;
        try {
            ISU.Ry Ry2 = tU.Ry(pjfVar, kn2);
            if (Ry2 == null) {
                pjfVar.toString();
                if (this.tU != null) {
                    Ry();
                }
                tU(qv.Ry(new ACI(-2, "Function " + pjfVar.LbE + " is not registered.")), pjfVar);
                return;
            }
            if (Ry2.Ry) {
                tU(Ry2.tU, pjfVar);
            }
            if (this.tU != null) {
                Ry();
            }
        } catch (Exception e10) {
            pjfVar.toString();
            tU(qv.Ry(e10), pjfVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void tU(String str, pjf pjfVar) {
        JSONObject jSONObject;
        if (this.KN || TextUtils.isEmpty(pjfVar.KN)) {
            return;
        }
        if (!str.startsWith("{") || !str.endsWith("}")) {
            QM.Ry(new IllegalArgumentException("Illegal callback data: ".concat(str)));
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (Exception unused) {
            jSONObject = new JSONObject();
        }
        Ry(kj.Ry().Ry("__msg_type", "callback").Ry("__callback_id", pjfVar.KN).Ry("__params", jSONObject).tU(), pjfVar);
    }

    private ISU tU(String str) {
        if (!TextUtils.equals(str, this.QlQ) && !TextUtils.isEmpty(str)) {
            return this.jC.get(str);
        }
        return this.ISU;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void Ry(BOt bOt, eJ eJVar) {
        this.Ry = Ry(bOt);
        this.zJ = bOt.LbE;
        this.tU = bOt.QM;
        this.ISU = new ISU(bOt, this, eJVar);
        this.QlQ = bOt.jOT;
        tU(bOt);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public pjf Ry(JSONObject jSONObject) {
        String str;
        if (this.KN) {
            return null;
        }
        String optString = jSONObject.optString("__callback_id");
        String optString2 = jSONObject.optString("func");
        if (Ry() == null) {
            return null;
        }
        try {
            String string = jSONObject.getString("__msg_type");
            String str2 = "";
            Object opt = jSONObject.opt("params");
            if (opt != null) {
                if (opt instanceof JSONObject) {
                    str = String.valueOf((JSONObject) opt);
                    String string2 = jSONObject.getString("JSSDK");
                    String optString3 = jSONObject.optString("namespace");
                    return pjf.Ry().Ry(string2).tU(string).zJ(optString2).LbE(str).QlQ(optString).KN(optString3).ISU(jSONObject.optString("__iframe_url")).Ry();
                } else if (opt instanceof String) {
                    str2 = (String) opt;
                } else {
                    str2 = String.valueOf(opt);
                }
            }
            str = str2;
            String string22 = jSONObject.getString("JSSDK");
            String optString32 = jSONObject.optString("namespace");
            return pjf.Ry().Ry(string22).tU(string).zJ(optString2).LbE(str).QlQ(optString).KN(optString32).ISU(jSONObject.optString("__iframe_url")).Ry();
        } catch (JSONException unused) {
            return pjf.Ry(optString, -1);
        }
    }
}
