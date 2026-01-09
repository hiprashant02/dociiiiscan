package com.bytedance.adsdk.tU.Ry.tU;

import android.graphics.Matrix;
import android.graphics.PointF;
import com.bytedance.adsdk.tU.Ry.tU.Ry;
/* loaded from: classes.dex */
public class pjf {
    private LbE AC;
    private Ry<Integer, Integer> BOt;
    private Ry<?, PointF> ISU;
    private Ry<PointF, PointF> KN;
    private final Matrix LbE;
    private Ry<Float, Float> QM;
    private final float[] QlQ;
    private final Matrix Ry = new Matrix();
    private Ry<?, Float> fzd;
    private Ry<com.bytedance.adsdk.tU.ISU.zJ, com.bytedance.adsdk.tU.ISU.zJ> jC;
    private LbE jOT;
    private final Matrix tU;
    private Ry<?, Float> yN;
    private final Matrix zJ;

    public pjf(com.bytedance.adsdk.tU.zJ.Ry.AC ac2) {
        Ry<PointF, PointF> Ry;
        Ry<PointF, PointF> Ry2;
        Ry<com.bytedance.adsdk.tU.ISU.zJ, com.bytedance.adsdk.tU.ISU.zJ> Ry3;
        Ry<Float, Float> Ry4;
        LbE lbE;
        LbE lbE2;
        if (ac2.Ry() == null) {
            Ry = null;
        } else {
            Ry = ac2.Ry().Ry();
        }
        this.KN = Ry;
        if (ac2.tU() == null) {
            Ry2 = null;
        } else {
            Ry2 = ac2.tU().Ry();
        }
        this.ISU = Ry2;
        if (ac2.zJ() == null) {
            Ry3 = null;
        } else {
            Ry3 = ac2.zJ().Ry();
        }
        this.jC = Ry3;
        if (ac2.LbE() == null) {
            Ry4 = null;
        } else {
            Ry4 = ac2.LbE().Ry();
        }
        this.QM = Ry4;
        if (ac2.jC() == null) {
            lbE = null;
        } else {
            lbE = (LbE) ac2.jC().Ry();
        }
        this.jOT = lbE;
        if (lbE != null) {
            this.tU = new Matrix();
            this.zJ = new Matrix();
            this.LbE = new Matrix();
            this.QlQ = new float[9];
        } else {
            this.tU = null;
            this.zJ = null;
            this.LbE = null;
            this.QlQ = null;
        }
        if (ac2.QM() == null) {
            lbE2 = null;
        } else {
            lbE2 = (LbE) ac2.QM().Ry();
        }
        this.AC = lbE2;
        if (ac2.QlQ() != null) {
            this.BOt = ac2.QlQ().Ry();
        }
        if (ac2.KN() != null) {
            this.yN = ac2.KN().Ry();
        } else {
            this.yN = null;
        }
        if (ac2.ISU() != null) {
            this.fzd = ac2.ISU().Ry();
        } else {
            this.fzd = null;
        }
    }

    private void QlQ() {
        for (int i10 = 0; i10 < 9; i10++) {
            this.QlQ[i10] = 0.0f;
        }
    }

    public Matrix LbE() {
        LbE lbE;
        PointF ISU;
        LbE lbE2;
        float cos;
        LbE lbE3;
        float sin;
        float QM;
        PointF ISU2;
        this.Ry.reset();
        Ry<?, PointF> ry = this.ISU;
        if (ry != null && (ISU2 = ry.ISU()) != null) {
            float f10 = ISU2.x;
            if (f10 != 0.0f || ISU2.y != 0.0f) {
                this.Ry.preTranslate(f10, ISU2.y);
            }
        }
        Ry<Float, Float> ry2 = this.QM;
        if (ry2 != null) {
            if (ry2 instanceof FtF) {
                QM = ry2.ISU().floatValue();
            } else {
                QM = ((LbE) ry2).QM();
            }
            if (QM != 0.0f) {
                this.Ry.preRotate(QM);
            }
        }
        if (this.jOT != null) {
            if (this.AC == null) {
                cos = 0.0f;
            } else {
                cos = (float) Math.cos(Math.toRadians((-lbE2.QM()) + 90.0f));
            }
            if (this.AC == null) {
                sin = 1.0f;
            } else {
                sin = (float) Math.sin(Math.toRadians((-lbE3.QM()) + 90.0f));
            }
            float tan = (float) Math.tan(Math.toRadians(lbE.QM()));
            QlQ();
            float[] fArr = this.QlQ;
            fArr[0] = cos;
            fArr[1] = sin;
            float f11 = -sin;
            fArr[3] = f11;
            fArr[4] = cos;
            fArr[8] = 1.0f;
            this.tU.setValues(fArr);
            QlQ();
            float[] fArr2 = this.QlQ;
            fArr2[0] = 1.0f;
            fArr2[3] = tan;
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.zJ.setValues(fArr2);
            QlQ();
            float[] fArr3 = this.QlQ;
            fArr3[0] = cos;
            fArr3[1] = f11;
            fArr3[3] = sin;
            fArr3[4] = cos;
            fArr3[8] = 1.0f;
            this.LbE.setValues(fArr3);
            this.zJ.preConcat(this.tU);
            this.LbE.preConcat(this.zJ);
            this.Ry.preConcat(this.LbE);
        }
        Ry<com.bytedance.adsdk.tU.ISU.zJ, com.bytedance.adsdk.tU.ISU.zJ> ry3 = this.jC;
        if (ry3 != null) {
            com.bytedance.adsdk.tU.ISU.zJ ISU3 = ry3.ISU();
            if (ISU3.Ry() != 1.0f || ISU3.tU() != 1.0f) {
                this.Ry.preScale(ISU3.Ry(), ISU3.tU());
            }
        }
        Ry<PointF, PointF> ry4 = this.KN;
        if (ry4 != null && (((ISU = ry4.ISU()) != null && ISU.x != 0.0f) || ISU.y != 0.0f)) {
            this.Ry.preTranslate(-ISU.x, -ISU.y);
        }
        return this.Ry;
    }

    public void Ry(com.bytedance.adsdk.tU.zJ.zJ.Ry ry) {
        ry.Ry(this.BOt);
        ry.Ry(this.yN);
        ry.Ry(this.fzd);
        ry.Ry(this.KN);
        ry.Ry(this.ISU);
        ry.Ry(this.jC);
        ry.Ry(this.QM);
        ry.Ry(this.jOT);
        ry.Ry(this.AC);
    }

    public Ry<?, Float> tU() {
        return this.yN;
    }

    public Ry<?, Float> zJ() {
        return this.fzd;
    }

    public Matrix tU(float f10) {
        Ry<?, PointF> ry = this.ISU;
        PointF ISU = ry == null ? null : ry.ISU();
        Ry<com.bytedance.adsdk.tU.ISU.zJ, com.bytedance.adsdk.tU.ISU.zJ> ry2 = this.jC;
        com.bytedance.adsdk.tU.ISU.zJ ISU2 = ry2 == null ? null : ry2.ISU();
        this.Ry.reset();
        if (ISU != null) {
            this.Ry.preTranslate(ISU.x * f10, ISU.y * f10);
        }
        if (ISU2 != null) {
            double d10 = f10;
            this.Ry.preScale((float) Math.pow(ISU2.Ry(), d10), (float) Math.pow(ISU2.tU(), d10));
        }
        Ry<Float, Float> ry3 = this.QM;
        if (ry3 != null) {
            float floatValue = ry3.ISU().floatValue();
            Ry<PointF, PointF> ry4 = this.KN;
            PointF ISU3 = ry4 != null ? ry4.ISU() : null;
            this.Ry.preRotate(floatValue * f10, ISU3 == null ? 0.0f : ISU3.x, ISU3 != null ? ISU3.y : 0.0f);
        }
        return this.Ry;
    }

    public void Ry(Ry.InterfaceC0171Ry interfaceC0171Ry) {
        Ry<Integer, Integer> ry = this.BOt;
        if (ry != null) {
            ry.Ry(interfaceC0171Ry);
        }
        Ry<?, Float> ry2 = this.yN;
        if (ry2 != null) {
            ry2.Ry(interfaceC0171Ry);
        }
        Ry<?, Float> ry3 = this.fzd;
        if (ry3 != null) {
            ry3.Ry(interfaceC0171Ry);
        }
        Ry<PointF, PointF> ry4 = this.KN;
        if (ry4 != null) {
            ry4.Ry(interfaceC0171Ry);
        }
        Ry<?, PointF> ry5 = this.ISU;
        if (ry5 != null) {
            ry5.Ry(interfaceC0171Ry);
        }
        Ry<com.bytedance.adsdk.tU.ISU.zJ, com.bytedance.adsdk.tU.ISU.zJ> ry6 = this.jC;
        if (ry6 != null) {
            ry6.Ry(interfaceC0171Ry);
        }
        Ry<Float, Float> ry7 = this.QM;
        if (ry7 != null) {
            ry7.Ry(interfaceC0171Ry);
        }
        LbE lbE = this.jOT;
        if (lbE != null) {
            lbE.Ry(interfaceC0171Ry);
        }
        LbE lbE2 = this.AC;
        if (lbE2 != null) {
            lbE2.Ry(interfaceC0171Ry);
        }
    }

    public void Ry(float f10) {
        Ry<Integer, Integer> ry = this.BOt;
        if (ry != null) {
            ry.Ry(f10);
        }
        Ry<?, Float> ry2 = this.yN;
        if (ry2 != null) {
            ry2.Ry(f10);
        }
        Ry<?, Float> ry3 = this.fzd;
        if (ry3 != null) {
            ry3.Ry(f10);
        }
        Ry<PointF, PointF> ry4 = this.KN;
        if (ry4 != null) {
            ry4.Ry(f10);
        }
        Ry<?, PointF> ry5 = this.ISU;
        if (ry5 != null) {
            ry5.Ry(f10);
        }
        Ry<com.bytedance.adsdk.tU.ISU.zJ, com.bytedance.adsdk.tU.ISU.zJ> ry6 = this.jC;
        if (ry6 != null) {
            ry6.Ry(f10);
        }
        Ry<Float, Float> ry7 = this.QM;
        if (ry7 != null) {
            ry7.Ry(f10);
        }
        LbE lbE = this.jOT;
        if (lbE != null) {
            lbE.Ry(f10);
        }
        LbE lbE2 = this.AC;
        if (lbE2 != null) {
            lbE2.Ry(f10);
        }
    }

    public Ry<?, Integer> Ry() {
        return this.BOt;
    }
}
