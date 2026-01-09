package com.bytedance.adsdk.tU.zJ.zJ;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
/* loaded from: classes.dex */
public class LbE extends Ry {
    private com.bytedance.adsdk.tU.Ry.tU.Ry<Bitmap, Bitmap> AC;
    private final Rect BOt;
    protected final com.bytedance.adsdk.tU.BOt ISU;
    private final Rect QM;
    private final Paint jC;
    private com.bytedance.adsdk.tU.Ry.tU.Ry<ColorFilter, ColorFilter> jOT;

    /* JADX INFO: Access modifiers changed from: package-private */
    public LbE(com.bytedance.adsdk.tU.QM qm2, QlQ qlQ) {
        super(qm2, qlQ);
        this.jC = new com.bytedance.adsdk.tU.Ry.Ry(3);
        this.QM = new Rect();
        this.BOt = new Rect();
        this.ISU = qm2.KN(qlQ.ISU());
    }

    private Bitmap AC() {
        Bitmap ISU;
        com.bytedance.adsdk.tU.Ry.tU.Ry<Bitmap, Bitmap> ry = this.AC;
        if (ry != null && (ISU = ry.ISU()) != null) {
            return ISU;
        }
        Bitmap QlQ = this.tU.QlQ(this.zJ.ISU());
        if (QlQ != null) {
            return QlQ;
        }
        com.bytedance.adsdk.tU.BOt bOt = this.ISU;
        if (bOt != null) {
            return bOt.jOT();
        }
        return null;
    }

    @Override // com.bytedance.adsdk.tU.zJ.zJ.Ry, com.bytedance.adsdk.tU.Ry.Ry.QlQ
    public void Ry(RectF rectF, Matrix matrix, boolean z10) {
        super.Ry(rectF, matrix, z10);
        if (this.ISU != null) {
            float Ry = com.bytedance.adsdk.tU.KN.KN.Ry();
            rectF.set(0.0f, 0.0f, this.ISU.Ry() * Ry, this.ISU.tU() * Ry);
            this.Ry.mapRect(rectF);
        }
    }

    @Override // com.bytedance.adsdk.tU.zJ.zJ.Ry
    public void tU(Canvas canvas, Matrix matrix, int i10) {
        super.tU(canvas, matrix, i10);
        Bitmap AC = AC();
        if (AC != null && !AC.isRecycled() && this.ISU != null) {
            float Ry = com.bytedance.adsdk.tU.KN.KN.Ry();
            this.jC.setAlpha(i10);
            com.bytedance.adsdk.tU.Ry.tU.Ry<ColorFilter, ColorFilter> ry = this.jOT;
            if (ry != null) {
                this.jC.setColorFilter(ry.ISU());
            }
            canvas.save();
            canvas.concat(matrix);
            this.QM.set(0, 0, AC.getWidth(), AC.getHeight());
            if (this.tU.QlQ()) {
                this.BOt.set(0, 0, (int) (this.ISU.Ry() * Ry), (int) (this.ISU.tU() * Ry));
            } else {
                this.BOt.set(0, 0, (int) (AC.getWidth() * Ry), (int) (AC.getHeight() * Ry));
            }
            canvas.drawBitmap(AC, this.QM, this.BOt, this.jC);
            canvas.restore();
        }
    }
}
