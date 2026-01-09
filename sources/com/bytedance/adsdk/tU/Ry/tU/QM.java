package com.bytedance.adsdk.tU.Ry.tU;

import android.graphics.Path;
import android.graphics.PointF;
/* loaded from: classes.dex */
public class QM extends com.bytedance.adsdk.tU.ISU.Ry<PointF> {
    private Path BOt;
    private final com.bytedance.adsdk.tU.ISU.Ry<PointF> jOT;

    public QM(com.bytedance.adsdk.tU.ISU isu, com.bytedance.adsdk.tU.ISU.Ry<PointF> ry) {
        super(isu, ry.Ry, ry.tU, ry.zJ, ry.LbE, ry.QlQ, ry.KN, ry.ISU);
        this.jOT = ry;
        Ry();
    }

    public void Ry() {
        boolean z10;
        T t10;
        T t11;
        T t12 = this.tU;
        if (t12 != 0 && (t11 = this.Ry) != 0 && ((PointF) t11).equals(((PointF) t12).x, ((PointF) t12).y)) {
            z10 = true;
        } else {
            z10 = false;
        }
        T t13 = this.Ry;
        if (t13 != 0 && (t10 = this.tU) != 0 && !z10) {
            com.bytedance.adsdk.tU.ISU.Ry<PointF> ry = this.jOT;
            this.BOt = com.bytedance.adsdk.tU.KN.KN.Ry((PointF) t13, (PointF) t10, ry.jC, ry.QM);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Path tU() {
        return this.BOt;
    }
}
