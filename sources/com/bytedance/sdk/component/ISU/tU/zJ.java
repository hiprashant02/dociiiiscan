package com.bytedance.sdk.component.ISU.tU;

import android.text.TextUtils;
import com.bytedance.sdk.component.tU.Ry.jOT;
import com.bytedance.sdk.component.tU.Ry.yN;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
/* loaded from: classes.dex */
public abstract class zJ {
    int KN;
    String QlQ;
    protected jOT zJ;
    protected String LbE = null;
    protected final Map<String, String> ISU = new HashMap();
    protected String jC = null;
    protected boolean QM = false;

    public zJ(jOT jot) {
        this.zJ = jot;
        try {
            zJ(UUID.randomUUID().toString());
        } catch (Throwable th2) {
            th2.getMessage();
        }
    }

    public void LbE(Map<String, String> map) {
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                this.ISU.put(entry.getKey(), entry.getValue());
            }
        }
    }

    public void Ry(String str) {
        this.QlQ = str;
    }

    public void tU(String str) {
        this.jC = str;
    }

    public void zJ(String str) {
        this.LbE = str;
    }

    public void Ry(int i10) {
        this.KN = i10;
    }

    public void tU(String str, String str2) {
        this.ISU.put(str, str2);
    }

    public String zJ() {
        return this.LbE;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void Ry(yN.Ry ry) {
        if (ry != null && this.ISU.size() > 0) {
            for (Map.Entry<String, String> entry : this.ISU.entrySet()) {
                String key = entry.getKey();
                if (!TextUtils.isEmpty(key)) {
                    String value = entry.getValue();
                    if (value == null) {
                        value = "";
                    }
                    ry.tU(key, value);
                }
            }
        }
    }

    public void tU() {
        jOT jot;
        if (this.LbE == null || (jot = this.zJ) == null) {
            return;
        }
        com.bytedance.sdk.component.tU.Ry.LbE Ry = jot.Ry();
        synchronized (Ry) {
            for (com.bytedance.sdk.component.tU.Ry.tU tUVar : Ry.zJ()) {
                if (this.LbE.equals(tUVar.Ry().Ry())) {
                    tUVar.zJ();
                }
            }
            for (com.bytedance.sdk.component.tU.Ry.tU tUVar2 : Ry.LbE()) {
                if (this.LbE.equals(tUVar2.Ry().Ry())) {
                    tUVar2.zJ();
                }
            }
        }
    }
}
