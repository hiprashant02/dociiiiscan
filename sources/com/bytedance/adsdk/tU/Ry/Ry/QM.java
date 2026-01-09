package com.bytedance.adsdk.tU.Ry.Ry;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.LongSparseArray;
import com.ironsource.mediationsdk.logger.IronSourceError;
/* loaded from: classes.dex */
public class QM extends Ry {
    private final com.bytedance.adsdk.tU.Ry.tU.Ry<PointF, PointF> AC;
    private final int BOt;
    private final LongSparseArray<RadialGradient> ISU;
    private final LongSparseArray<LinearGradient> KN;
    private final String LbE;
    private final com.bytedance.adsdk.tU.zJ.tU.ISU QM;
    private final boolean QlQ;
    private com.bytedance.adsdk.tU.Ry.tU.FtF fzd;
    private final RectF jC;
    private final com.bytedance.adsdk.tU.Ry.tU.Ry<com.bytedance.adsdk.tU.zJ.tU.LbE, com.bytedance.adsdk.tU.zJ.tU.LbE> jOT;
    private final com.bytedance.adsdk.tU.Ry.tU.Ry<PointF, PointF> yN;

    public QM(com.bytedance.adsdk.tU.QM qm2, com.bytedance.adsdk.tU.zJ.zJ.Ry ry, com.bytedance.adsdk.tU.zJ.tU.KN kn2) {
        super(qm2, ry, kn2.jC().Ry(), kn2.QM().Ry(), kn2.AC(), kn2.LbE(), kn2.ISU(), kn2.BOt(), kn2.jOT());
        this.KN = new LongSparseArray<>();
        this.ISU = new LongSparseArray<>();
        this.jC = new RectF();
        this.LbE = kn2.Ry();
        this.QM = kn2.tU();
        this.QlQ = kn2.yN();
        this.BOt = (int) (qm2.utO().QlQ() / 32.0f);
        com.bytedance.adsdk.tU.Ry.tU.Ry<com.bytedance.adsdk.tU.zJ.tU.LbE, com.bytedance.adsdk.tU.zJ.tU.LbE> Ry = kn2.zJ().Ry();
        this.jOT = Ry;
        Ry.Ry(this);
        ry.Ry(Ry);
        com.bytedance.adsdk.tU.Ry.tU.Ry<PointF, PointF> Ry2 = kn2.QlQ().Ry();
        this.AC = Ry2;
        Ry2.Ry(this);
        ry.Ry(Ry2);
        com.bytedance.adsdk.tU.Ry.tU.Ry<PointF, PointF> Ry3 = kn2.KN().Ry();
        this.yN = Ry3;
        Ry3.Ry(this);
        ry.Ry(Ry3);
    }

    private int LbE() {
        int i10;
        int round = Math.round(this.AC.jC() * this.BOt);
        int round2 = Math.round(this.yN.jC() * this.BOt);
        int round3 = Math.round(this.jOT.jC() * this.BOt);
        if (round != 0) {
            i10 = round * IronSourceError.ERROR_NON_EXISTENT_INSTANCE;
        } else {
            i10 = 17;
        }
        if (round2 != 0) {
            i10 = i10 * 31 * round2;
        }
        if (round3 != 0) {
            return i10 * 31 * round3;
        }
        return i10;
    }

    private LinearGradient tU() {
        long LbE = LbE();
        LinearGradient linearGradient = this.KN.get(LbE);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF ISU = this.AC.ISU();
        PointF ISU2 = this.yN.ISU();
        com.bytedance.adsdk.tU.zJ.tU.LbE ISU3 = this.jOT.ISU();
        LinearGradient linearGradient2 = new LinearGradient(ISU.x, ISU.y, ISU2.x, ISU2.y, Ry(ISU3.tU()), ISU3.Ry(), Shader.TileMode.CLAMP);
        this.KN.put(LbE, linearGradient2);
        return linearGradient2;
    }

    private RadialGradient zJ() {
        float f10;
        float f11;
        long LbE = LbE();
        RadialGradient radialGradient = this.ISU.get(LbE);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF ISU = this.AC.ISU();
        PointF ISU2 = this.yN.ISU();
        com.bytedance.adsdk.tU.zJ.tU.LbE ISU3 = this.jOT.ISU();
        int[] Ry = Ry(ISU3.tU());
        float[] Ry2 = ISU3.Ry();
        RadialGradient radialGradient2 = new RadialGradient(ISU.x, ISU.y, (float) Math.hypot(ISU2.x - f10, ISU2.y - f11), Ry, Ry2, Shader.TileMode.CLAMP);
        this.ISU.put(LbE, radialGradient2);
        return radialGradient2;
    }

    @Override // com.bytedance.adsdk.tU.Ry.Ry.Ry, com.bytedance.adsdk.tU.Ry.Ry.QlQ
    public void Ry(Canvas canvas, Matrix matrix, int i10) {
        Shader zJ;
        if (this.QlQ) {
            return;
        }
        Ry(this.jC, matrix, false);
        if (this.QM == com.bytedance.adsdk.tU.zJ.tU.ISU.LINEAR) {
            zJ = tU();
        } else {
            zJ = zJ();
        }
        zJ.setLocalMatrix(matrix);
        this.tU.setShader(zJ);
        super.Ry(canvas, matrix, i10);
    }

    private int[] Ry(int[] iArr) {
        if (this.fzd == null) {
            return iArr;
        }
        throw null;
    }
}
