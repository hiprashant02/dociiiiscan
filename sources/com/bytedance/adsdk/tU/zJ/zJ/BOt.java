package com.bytedance.adsdk.tU.zJ.zJ;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
/* loaded from: classes.dex */
public class BOt extends LbE {
    private int BOt;
    private int QM;
    private Path jC;

    public BOt(com.bytedance.adsdk.tU.QM qm2, QlQ qlQ, Context context) {
        super(qm2, qlQ);
        this.jC = null;
        this.QM = -1;
        this.BOt = -1;
        if (((LbE) this).ISU != null) {
            float Ry = com.bytedance.adsdk.tU.KN.KN.Ry();
            this.QM = (int) (((LbE) this).ISU.Ry() * Ry);
            this.BOt = (int) (((LbE) this).ISU.tU() * Ry);
            RectF rectF = new RectF();
            rectF.set(0.0f, 0.0f, this.QM, this.BOt);
            Path path = new Path();
            this.jC = path;
            float f10 = Ry * 40.0f;
            path.addRoundRect(rectF, f10, f10, Path.Direction.CW);
        }
    }

    private static void Ry(View view, int i10, int i11) {
        view.layout(0, 0, i10, i11);
        view.measure(View.MeasureSpec.makeMeasureSpec(i10, 1073741824), View.MeasureSpec.makeMeasureSpec(i11, 1073741824));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    @Override // com.bytedance.adsdk.tU.zJ.zJ.LbE, com.bytedance.adsdk.tU.zJ.zJ.Ry
    public void tU(Canvas canvas, Matrix matrix, int i10) {
        View Ry = this.tU.Ry();
        if (this.QM > 0 && Ry != null) {
            canvas.save();
            canvas.concat(matrix);
            Ry(i10);
            float KN = KN();
            Ry(Ry, this.QM, this.BOt);
            Ry.setAlpha(KN);
            canvas.clipPath(this.jC);
            Ry.draw(canvas);
            canvas.restore();
        }
    }
}
