package com.bytedance.sdk.openadsdk.component.reward.Ry;

import android.webkit.DownloadListener;
import com.bytedance.sdk.openadsdk.core.model.pIU;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class jC {
    public static int Ry = 0;
    public static int tU = 1;
    public static int zJ = 2;
    private QM KN;
    private final boolean LbE;
    private BOt QlQ;

    public jC(Ry ry, com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        BOt bOt;
        boolean KR = vvVar.KR();
        this.LbE = KR;
        if (KR) {
            if (pIU.KN(vvVar)) {
                bOt = new ISU(ry);
            } else {
                bOt = new BOt(ry);
            }
            this.QlQ = bOt;
            return;
        }
        this.KN = new QM(ry);
    }

    public void AC() {
        QM qm2 = this.KN;
        if (qm2 != null) {
            qm2.LbE();
        }
    }

    public void ACI() {
        BOt bOt = this.QlQ;
        if (bOt != null) {
            bOt.zJ();
        }
    }

    public void BOt() {
        QM qm2 = this.KN;
        if (qm2 != null) {
            qm2.QlQ();
        }
    }

    public void FtF() {
        BOt bOt = this.QlQ;
        if (bOt != null) {
            bOt.jOT();
        }
    }

    public boolean ISU() {
        QM qm2 = this.KN;
        if (qm2 != null) {
            return qm2.kj();
        }
        return false;
    }

    public void KN() {
        QM qm2 = this.KN;
        if (qm2 != null) {
            qm2.ISU();
        }
    }

    public com.bytedance.sdk.openadsdk.vv.jC LbE() {
        QM qm2 = this.KN;
        if (qm2 != null) {
            return qm2.ACI();
        }
        return null;
    }

    public long QM() {
        QM qm2 = this.KN;
        if (qm2 != null) {
            return qm2.QM();
        }
        return 0L;
    }

    public void QlQ() {
        QM qm2 = this.KN;
        if (qm2 != null) {
            qm2.KN();
        }
    }

    public boolean Ry() {
        QM qm2 = this.KN;
        return qm2 != null && qm2.FtF();
    }

    public void fzd() {
        if (this.LbE) {
            BOt bOt = this.QlQ;
            if (bOt != null) {
                bOt.jC();
                return;
            }
            return;
        }
        QM qm2 = this.KN;
        if (qm2 != null) {
            qm2.yN();
        }
    }

    public void jC() {
        QM qm2 = this.KN;
        if (qm2 != null) {
            qm2.tU();
        }
    }

    public com.bytedance.sdk.openadsdk.AC.LbE jOT() {
        QM qm2 = this.KN;
        if (qm2 != null) {
            return qm2.fzd();
        }
        return null;
    }

    public void kj() {
        if (this.LbE) {
            BOt bOt = this.QlQ;
            if (bOt != null) {
                bOt.Ry();
                return;
            }
            return;
        }
        QM qm2 = this.KN;
        if (qm2 != null) {
            qm2.Ry();
        }
    }

    public void pjf() {
        if (this.LbE) {
            BOt bOt = this.QlQ;
            if (bOt != null) {
                bOt.QlQ();
                return;
            }
            return;
        }
        QM qm2 = this.KN;
        if (qm2 != null) {
            qm2.AC();
        }
    }

    public float tU() {
        QM qm2 = this.KN;
        if (qm2 != null) {
            return qm2.BOt();
        }
        return 0.0f;
    }

    public void yN() {
        if (this.LbE) {
            BOt bOt = this.QlQ;
            if (bOt != null) {
                bOt.LbE();
                return;
            }
            return;
        }
        QM qm2 = this.KN;
        if (qm2 != null) {
            qm2.jOT();
        }
    }

    public boolean zJ() {
        QM qm2 = this.KN;
        if (qm2 != null) {
            return qm2.pjf();
        }
        return true;
    }

    public void Ry(int i10) {
        QM qm2 = this.KN;
        if (qm2 != null) {
            qm2.tU(i10);
        }
    }

    public void ISU(int i10) {
        BOt bOt;
        if (this.LbE && i10 != zJ && (bOt = this.QlQ) != null) {
            bOt.KN();
            return;
        }
        QM qm2 = this.KN;
        if (qm2 == null || i10 == tU) {
            return;
        }
        qm2.zJ();
    }

    public void KN(int i10) {
        if (this.LbE) {
            BOt bOt = this.QlQ;
            if (bOt != null) {
                bOt.tU(i10);
                return;
            }
            return;
        }
        QM qm2 = this.KN;
        if (qm2 != null) {
            qm2.KN(i10);
        }
    }

    public void LbE(boolean z10) {
        QM qm2 = this.KN;
        if (qm2 != null) {
            qm2.LbE(z10);
        }
    }

    public void QlQ(boolean z10) {
        QM qm2 = this.KN;
        if (qm2 != null) {
            qm2.QlQ(z10);
        }
    }

    public boolean jC(int i10) {
        if (this.LbE && i10 == tU) {
            BOt bOt = this.QlQ;
            if (bOt != null) {
                return bOt.BOt();
            }
            return false;
        }
        QM qm2 = this.KN;
        if (qm2 != null) {
            return qm2.jC();
        }
        return false;
    }

    public int tU(int i10) {
        QM qm2 = this.KN;
        if (qm2 != null) {
            return qm2.LbE(i10);
        }
        return 0;
    }

    public void zJ(int i10) {
        QM qm2 = this.KN;
        if (qm2 != null) {
            qm2.zJ(i10);
        }
    }

    public void Ry(boolean z10) {
        QM qm2 = this.KN;
        if (qm2 != null) {
            qm2.tU(z10);
        }
    }

    public boolean LbE(int i10) {
        if (this.LbE) {
            BOt bOt = this.QlQ;
            if (bOt != null) {
                return bOt.QM();
            }
        } else {
            QM qm2 = this.KN;
            if (qm2 != null && qm2.QM() - this.KN.BOt() >= i10) {
                return true;
            }
        }
        return false;
    }

    public void QlQ(int i10) {
        if (this.LbE) {
            BOt bOt = this.QlQ;
            if (bOt != null) {
                bOt.Ry(i10);
                return;
            }
            return;
        }
        QM qm2 = this.KN;
        if (qm2 != null) {
            qm2.Ry(i10);
        }
    }

    public void tU(boolean z10) {
        QM qm2 = this.KN;
        if (qm2 != null) {
            qm2.KN(z10);
        }
    }

    public void zJ(boolean z10) {
        QM qm2 = this.KN;
        if (qm2 != null) {
            qm2.Ry(z10);
        }
    }

    public void Ry(JSONObject jSONObject) {
        QM qm2 = this.KN;
        if (qm2 != null) {
            qm2.Ry(jSONObject);
        }
    }

    public void tU(String str) {
        QM qm2 = this.KN;
        if (qm2 != null) {
            qm2.tU(str);
        }
    }

    public void zJ(String str) {
        QM qm2 = this.KN;
        if (qm2 != null) {
            qm2.Ry(str);
        }
    }

    public void KN(boolean z10) {
        BOt bOt = this.QlQ;
        if (bOt != null) {
            bOt.zJ(z10);
        }
    }

    public void Ry(int i10, com.bytedance.sdk.openadsdk.core.model.vv vvVar, boolean z10) {
        QM qm2 = this.KN;
        if (qm2 != null) {
            qm2.Ry(i10, vvVar, z10);
        }
    }

    public void Ry(DownloadListener downloadListener) {
        QM qm2 = this.KN;
        if (qm2 != null) {
            qm2.Ry(downloadListener);
        }
    }

    public void Ry(String str) {
        QM qm2 = this.KN;
        if (qm2 != null) {
            qm2.zJ(str);
        }
    }

    public void Ry(int i10, String str, String str2) {
        QM qm2 = this.KN;
        if (qm2 != null) {
            qm2.Ry(i10, str, str2);
        }
    }

    public void Ry(boolean z10, String str, int i10) {
        QM qm2 = this.KN;
        if (qm2 != null) {
            qm2.Ry(z10, str, i10);
        }
    }

    public void Ry(com.bytedance.sdk.openadsdk.core.tU.QlQ qlQ) {
        if (this.LbE) {
            BOt bOt = this.QlQ;
            if (bOt != null) {
                bOt.Ry(qlQ);
                return;
            }
            return;
        }
        QM qm2 = this.KN;
        if (qm2 != null) {
            qm2.Ry(qlQ);
        }
    }

    public void Ry(com.bytedance.sdk.openadsdk.AC.QlQ qlQ, boolean z10) {
        if (this.LbE) {
            BOt bOt = this.QlQ;
            if (bOt != null) {
                bOt.tU(z10);
                return;
            }
            return;
        }
        QM qm2 = this.KN;
        if (qm2 != null) {
            qm2.Ry(qlQ, z10);
        }
    }
}
