package com.bytedance.adsdk.tU.Ry.tU;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;
/* loaded from: classes.dex */
public class BOt extends ISU<PointF> {
    private QM ISU;
    private final PathMeasure KN;
    private final PointF LbE;
    private final float[] QlQ;

    public BOt(List<? extends com.bytedance.adsdk.tU.ISU.Ry<PointF>> list) {
        super(list);
        this.LbE = new PointF();
        this.QlQ = new float[2];
        this.KN = new PathMeasure();
    }

    @Override // com.bytedance.adsdk.tU.Ry.tU.Ry
    /* renamed from: tU */
    public PointF Ry(com.bytedance.adsdk.tU.ISU.Ry<PointF> ry, float f10) {
        QM qm2 = (QM) ry;
        Path tU = qm2.tU();
        if (tU == null) {
            return ry.Ry;
        }
        if (this.zJ == null) {
            if (this.ISU != qm2) {
                this.KN.setPath(tU, false);
                this.ISU = qm2;
            }
            PathMeasure pathMeasure = this.KN;
            pathMeasure.getPosTan(f10 * pathMeasure.getLength(), this.QlQ, null);
            PointF pointF = this.LbE;
            float[] fArr = this.QlQ;
            pointF.set(fArr[0], fArr[1]);
            return this.LbE;
        }
        qm2.ISU.floatValue();
        LbE();
        jC();
        throw null;
    }
}
