package com.bytedance.adsdk.tU.zJ.zJ;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
/* loaded from: classes.dex */
public class jC extends Ry {
    private com.bytedance.adsdk.tU.Ry.tU.Ry<ColorFilter, ColorFilter> AC;
    private final Path BOt;
    private final RectF ISU;
    private final float[] QM;
    private final Paint jC;
    private final QlQ jOT;

    /* JADX INFO: Access modifiers changed from: package-private */
    public jC(com.bytedance.adsdk.tU.QM qm2, QlQ qlQ) {
        super(qm2, qlQ);
        this.ISU = new RectF();
        com.bytedance.adsdk.tU.Ry.Ry ry = new com.bytedance.adsdk.tU.Ry.Ry();
        this.jC = ry;
        this.QM = new float[8];
        this.BOt = new Path();
        this.jOT = qlQ;
        ry.setAlpha(0);
        ry.setStyle(Paint.Style.FILL);
        ry.setColor(qlQ.pjf());
    }

    @Override // com.bytedance.adsdk.tU.zJ.zJ.Ry, com.bytedance.adsdk.tU.Ry.Ry.QlQ
    public void Ry(RectF rectF, Matrix matrix, boolean z10) {
        super.Ry(rectF, matrix, z10);
        this.ISU.set(0.0f, 0.0f, this.jOT.ACI(), this.jOT.FtF());
        this.Ry.mapRect(this.ISU);
        rectF.set(this.ISU);
    }

    @Override // com.bytedance.adsdk.tU.zJ.zJ.Ry
    public void tU(Canvas canvas, Matrix matrix, int i10) {
        int intValue;
        super.tU(canvas, matrix, i10);
        int alpha = Color.alpha(this.jOT.pjf());
        if (alpha == 0) {
            return;
        }
        if (this.LbE.Ry() == null) {
            intValue = 100;
        } else {
            intValue = this.LbE.Ry().ISU().intValue();
        }
        int i11 = (int) ((i10 / 255.0f) * (((alpha / 255.0f) * intValue) / 100.0f) * 255.0f);
        this.jC.setAlpha(i11);
        com.bytedance.adsdk.tU.Ry.tU.Ry<ColorFilter, ColorFilter> ry = this.AC;
        if (ry != null) {
            this.jC.setColorFilter(ry.ISU());
        }
        if (i11 > 0) {
            float[] fArr = this.QM;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = this.jOT.ACI();
            float[] fArr2 = this.QM;
            fArr2[3] = 0.0f;
            fArr2[4] = this.jOT.ACI();
            this.QM[5] = this.jOT.FtF();
            float[] fArr3 = this.QM;
            fArr3[6] = 0.0f;
            fArr3[7] = this.jOT.FtF();
            matrix.mapPoints(this.QM);
            this.BOt.reset();
            Path path = this.BOt;
            float[] fArr4 = this.QM;
            path.moveTo(fArr4[0], fArr4[1]);
            Path path2 = this.BOt;
            float[] fArr5 = this.QM;
            path2.lineTo(fArr5[2], fArr5[3]);
            Path path3 = this.BOt;
            float[] fArr6 = this.QM;
            path3.lineTo(fArr6[4], fArr6[5]);
            Path path4 = this.BOt;
            float[] fArr7 = this.QM;
            path4.lineTo(fArr7[6], fArr7[7]);
            Path path5 = this.BOt;
            float[] fArr8 = this.QM;
            path5.lineTo(fArr8[0], fArr8[1]);
            this.BOt.close();
            canvas.drawPath(this.BOt, this.jC);
        }
    }
}
