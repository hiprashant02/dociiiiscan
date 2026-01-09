package com.bytedance.adsdk.tU.Ry.Ry;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.bytedance.adsdk.tU.Ry.tU.Ry;
import com.bytedance.adsdk.tU.zJ.tU.vv;
import java.util.List;
/* loaded from: classes.dex */
public class kj implements jOT, yN, Ry.InterfaceC0171Ry {
    private final com.bytedance.adsdk.tU.Ry.tU.Ry<?, PointF> ISU;
    private final com.bytedance.adsdk.tU.Ry.tU.Ry<?, PointF> KN;
    private final boolean LbE;
    private final com.bytedance.adsdk.tU.QM QlQ;
    private final com.bytedance.adsdk.tU.Ry.tU.Ry<?, Float> jC;
    private boolean jOT;
    private final String zJ;
    private final Path Ry = new Path();
    private final RectF tU = new RectF();
    private final tU QM = new tU();
    private com.bytedance.adsdk.tU.Ry.tU.Ry<Float, Float> BOt = null;

    public kj(com.bytedance.adsdk.tU.QM qm2, com.bytedance.adsdk.tU.zJ.zJ.Ry ry, com.bytedance.adsdk.tU.zJ.tU.jOT jot) {
        this.zJ = jot.Ry();
        this.LbE = jot.QlQ();
        this.QlQ = qm2;
        com.bytedance.adsdk.tU.Ry.tU.Ry<PointF, PointF> Ry = jot.LbE().Ry();
        this.KN = Ry;
        com.bytedance.adsdk.tU.Ry.tU.Ry<PointF, PointF> Ry2 = jot.zJ().Ry();
        this.ISU = Ry2;
        com.bytedance.adsdk.tU.Ry.tU.Ry<Float, Float> Ry3 = jot.tU().Ry();
        this.jC = Ry3;
        ry.Ry(Ry);
        ry.Ry(Ry2);
        ry.Ry(Ry3);
        Ry.Ry(this);
        Ry2.Ry(this);
        Ry3.Ry(this);
    }

    private void tU() {
        this.jOT = false;
        this.QlQ.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.tU.Ry.Ry.yN
    public Path LbE() {
        float QM;
        com.bytedance.adsdk.tU.Ry.tU.Ry<Float, Float> ry;
        if (this.jOT) {
            return this.Ry;
        }
        this.Ry.reset();
        if (this.LbE) {
            this.jOT = true;
            return this.Ry;
        }
        PointF ISU = this.ISU.ISU();
        float f10 = ISU.x / 2.0f;
        float f11 = ISU.y / 2.0f;
        com.bytedance.adsdk.tU.Ry.tU.Ry<?, Float> ry2 = this.jC;
        if (ry2 == null) {
            QM = 0.0f;
        } else {
            QM = ((com.bytedance.adsdk.tU.Ry.tU.LbE) ry2).QM();
        }
        if (QM == 0.0f && (ry = this.BOt) != null) {
            QM = Math.min(ry.ISU().floatValue(), Math.min(f10, f11));
        }
        float min = Math.min(f10, f11);
        if (QM > min) {
            QM = min;
        }
        PointF ISU2 = this.KN.ISU();
        this.Ry.moveTo(ISU2.x + f10, (ISU2.y - f11) + QM);
        this.Ry.lineTo(ISU2.x + f10, (ISU2.y + f11) - QM);
        int i10 = (QM > 0.0f ? 1 : (QM == 0.0f ? 0 : -1));
        if (i10 > 0) {
            RectF rectF = this.tU;
            float f12 = ISU2.x;
            float f13 = QM * 2.0f;
            float f14 = ISU2.y;
            rectF.set((f12 + f10) - f13, (f14 + f11) - f13, f12 + f10, f14 + f11);
            this.Ry.arcTo(this.tU, 0.0f, 90.0f, false);
        }
        this.Ry.lineTo((ISU2.x - f10) + QM, ISU2.y + f11);
        if (i10 > 0) {
            RectF rectF2 = this.tU;
            float f15 = ISU2.x;
            float f16 = ISU2.y;
            float f17 = QM * 2.0f;
            rectF2.set(f15 - f10, (f16 + f11) - f17, (f15 - f10) + f17, f16 + f11);
            this.Ry.arcTo(this.tU, 90.0f, 90.0f, false);
        }
        this.Ry.lineTo(ISU2.x - f10, (ISU2.y - f11) + QM);
        if (i10 > 0) {
            RectF rectF3 = this.tU;
            float f18 = ISU2.x;
            float f19 = ISU2.y;
            float f20 = QM * 2.0f;
            rectF3.set(f18 - f10, f19 - f11, (f18 - f10) + f20, (f19 - f11) + f20);
            this.Ry.arcTo(this.tU, 180.0f, 90.0f, false);
        }
        this.Ry.lineTo((ISU2.x + f10) - QM, ISU2.y - f11);
        if (i10 > 0) {
            RectF rectF4 = this.tU;
            float f21 = ISU2.x;
            float f22 = QM * 2.0f;
            float f23 = ISU2.y;
            rectF4.set((f21 + f10) - f22, f23 - f11, f21 + f10, (f23 - f11) + f22);
            this.Ry.arcTo(this.tU, 270.0f, 90.0f, false);
        }
        this.Ry.close();
        this.QM.Ry(this.Ry);
        this.jOT = true;
        return this.Ry;
    }

    @Override // com.bytedance.adsdk.tU.Ry.tU.Ry.InterfaceC0171Ry
    public void Ry() {
        tU();
    }

    @Override // com.bytedance.adsdk.tU.Ry.Ry.zJ
    public void Ry(List<zJ> list, List<zJ> list2) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            zJ zJVar = list.get(i10);
            if (zJVar instanceof eJ) {
                eJ eJVar = (eJ) zJVar;
                if (eJVar.tU() == vv.Ry.SIMULTANEOUSLY) {
                    this.QM.Ry(eJVar);
                    eJVar.Ry(this);
                }
            }
            if (zJVar instanceof FtF) {
                this.BOt = ((FtF) zJVar).tU();
            }
        }
    }
}
