package com.bytedance.sdk.component.adexpress.dynamic.QlQ;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.dynamic.QlQ.tU;
import com.bytedance.sdk.component.adexpress.tU.yN;
import com.vungle.ads.internal.e;
import java.util.List;
/* loaded from: classes.dex */
public class QlQ {
    private Ry LbE;
    public com.bytedance.sdk.component.adexpress.dynamic.LbE.tU Ry;
    protected tU tU;
    private com.bytedance.sdk.component.adexpress.dynamic.LbE.jC zJ;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class Ry {
        float Ry;
        float tU;
        float zJ;
    }

    public QlQ(double d10, int i10, double d11, String str, yN yNVar) {
        this.tU = new tU(d10, i10, d11, str, yNVar);
    }

    public void Ry(Ry ry) {
        this.LbE = ry;
    }

    public void Ry() {
        this.tU.Ry();
    }

    public void Ry(com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar, float f10, float f11) {
        if (jCVar != null) {
            this.zJ = jCVar;
        }
        com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar2 = this.zJ;
        float jC = jCVar2.jC();
        float QM = jCVar2.QM();
        float f12 = TextUtils.equals(jCVar2.BOt().QlQ().VgX(), "fixed") ? QM : 65536.0f;
        this.tU.Ry();
        this.tU.zJ(jCVar2, jC, f12);
        tU.zJ Ry2 = this.tU.Ry(jCVar2);
        com.bytedance.sdk.component.adexpress.dynamic.LbE.tU tUVar = new com.bytedance.sdk.component.adexpress.dynamic.LbE.tU();
        tUVar.Ry = f10;
        tUVar.tU = f11;
        if (Ry2 != null) {
            jC = Ry2.Ry;
        }
        tUVar.zJ = jC;
        if (Ry2 != null) {
            QM = Ry2.tU;
        }
        tUVar.LbE = QM;
        tUVar.QlQ = "root";
        tUVar.QM = 1280.0f;
        tUVar.KN = jCVar2;
        jCVar2.zJ(f10);
        tUVar.KN.LbE(tUVar.tU);
        tUVar.KN.QlQ(tUVar.zJ);
        tUVar.KN.KN(tUVar.LbE);
        com.bytedance.sdk.component.adexpress.dynamic.LbE.tU Ry3 = Ry(tUVar, 0.0f);
        this.Ry = Ry3;
        Ry(Ry3);
    }

    public void Ry(com.bytedance.sdk.component.adexpress.dynamic.LbE.tU tUVar) {
        if (tUVar == null) {
            return;
        }
        tUVar.KN.BOt().tU();
        List<List<com.bytedance.sdk.component.adexpress.dynamic.LbE.tU>> list = tUVar.ISU;
        if (list == null || list.size() <= 0) {
            return;
        }
        for (List<com.bytedance.sdk.component.adexpress.dynamic.LbE.tU> list2 : list) {
            if (list2 != null && list2.size() > 0) {
                for (com.bytedance.sdk.component.adexpress.dynamic.LbE.tU tUVar2 : list2) {
                    Ry(tUVar2);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.sdk.component.adexpress.dynamic.LbE.tU Ry(com.bytedance.sdk.component.adexpress.dynamic.LbE.tU r37, float r38) {
        /*
            Method dump skipped, instructions count: 998
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.dynamic.QlQ.QlQ.Ry(com.bytedance.sdk.component.adexpress.dynamic.LbE.tU, float):com.bytedance.sdk.component.adexpress.dynamic.LbE.tU");
    }

    private com.bytedance.sdk.component.adexpress.dynamic.LbE.QM Ry(com.bytedance.sdk.component.adexpress.dynamic.LbE.KN kn2, tU.zJ zJVar, tU.zJ zJVar2) {
        float wJ = kn2.wJ();
        float LM = kn2.LM();
        float SaP = kn2.SaP();
        float Kuk = kn2.Kuk();
        boolean Un = kn2.Un();
        boolean ZRY = kn2.ZRY();
        boolean ka2 = kn2.ka();
        boolean OgT = kn2.OgT();
        if (!Un) {
            if (ZRY) {
                float f10 = this.LbE.Ry;
                wJ = ((f10 != 0.0f ? Math.min(f10, zJVar.Ry) : zJVar.Ry) - SaP) - zJVar2.Ry;
            } else {
                wJ = 0.0f;
            }
        }
        if (!ka2) {
            if (OgT) {
                float f11 = this.LbE.tU;
                if (f11 == 0.0f) {
                    f11 = zJVar.tU;
                }
                LM = (f11 - Kuk) - zJVar2.tU;
            } else {
                LM = 0.0f;
            }
        }
        return new com.bytedance.sdk.component.adexpress.dynamic.LbE.QM(wJ, LM);
    }

    private com.bytedance.sdk.component.adexpress.dynamic.LbE.QM Ry(com.bytedance.sdk.component.adexpress.dynamic.LbE.tU tUVar, com.bytedance.sdk.component.adexpress.dynamic.LbE.KN kn2, float f10, float f11) {
        float f12;
        float f13;
        float f14 = tUVar.Ry;
        float f15 = tUVar.tU;
        float wJ = kn2.wJ();
        float LM = kn2.LM();
        float SaP = kn2.SaP();
        float Kuk = kn2.Kuk();
        boolean Un = kn2.Un();
        boolean ZRY = kn2.ZRY();
        boolean ka2 = kn2.ka();
        boolean OgT = kn2.OgT();
        String WI = kn2.WI();
        float f16 = tUVar.zJ;
        float f17 = tUVar.LbE;
        if (TextUtils.equals(WI, "0")) {
            if (Un) {
                f14 = tUVar.Ry + wJ;
            } else if (ZRY) {
                f14 = ((tUVar.Ry + f16) - SaP) - f10;
            }
            if (ka2) {
                f13 = tUVar.tU;
                f15 = f13 + LM;
            } else if (OgT) {
                f12 = tUVar.tU;
                f15 = ((f12 + f17) - Kuk) - f11;
            }
        } else if (TextUtils.equals(WI, "1")) {
            f14 = tUVar.Ry + ((f16 - f10) / 2.0f);
            if (ka2) {
                f13 = tUVar.tU;
                f15 = f13 + LM;
            } else if (OgT) {
                f12 = tUVar.tU;
                f15 = ((f12 + f17) - Kuk) - f11;
            }
        } else if (TextUtils.equals(WI, "2")) {
            f15 = tUVar.tU + ((f17 - f11) / 2.0f);
            if (Un) {
                f14 = tUVar.Ry + wJ;
            } else if (ZRY) {
                f14 = ((tUVar.Ry + f16) - SaP) - f10;
            }
        } else if (TextUtils.equals(WI, e.AD_VISIBILITY_VISIBLE_LATER)) {
            f14 = tUVar.Ry + ((f16 - f10) / 2.0f);
            f15 = tUVar.tU + ((f17 - f11) / 2.0f);
        }
        return new com.bytedance.sdk.component.adexpress.dynamic.LbE.QM(f14, f15);
    }
}
