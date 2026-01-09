package com.bytedance.adsdk.tU.Ry.Ry;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
/* loaded from: classes.dex */
public class ri extends Ry {
    private final com.bytedance.adsdk.tU.Ry.tU.Ry<Integer, Integer> ISU;
    private final boolean KN;
    private final com.bytedance.adsdk.tU.zJ.zJ.Ry LbE;
    private final String QlQ;
    private com.bytedance.adsdk.tU.Ry.tU.Ry<ColorFilter, ColorFilter> jC;

    public ri(com.bytedance.adsdk.tU.QM qm2, com.bytedance.adsdk.tU.zJ.zJ.Ry ry, com.bytedance.adsdk.tU.zJ.tU.ACI aci) {
        super(qm2, ry, aci.ISU().Ry(), aci.jC().Ry(), aci.QM(), aci.zJ(), aci.LbE(), aci.QlQ(), aci.KN());
        this.LbE = ry;
        this.QlQ = aci.Ry();
        this.KN = aci.BOt();
        com.bytedance.adsdk.tU.Ry.tU.Ry<Integer, Integer> Ry = aci.tU().Ry();
        this.ISU = Ry;
        Ry.Ry(this);
        ry.Ry(Ry);
    }

    @Override // com.bytedance.adsdk.tU.Ry.Ry.Ry, com.bytedance.adsdk.tU.Ry.Ry.QlQ
    public void Ry(Canvas canvas, Matrix matrix, int i10) {
        if (this.KN) {
            return;
        }
        this.tU.setColor(((com.bytedance.adsdk.tU.Ry.tU.tU) this.ISU).QM());
        com.bytedance.adsdk.tU.Ry.tU.Ry<ColorFilter, ColorFilter> ry = this.jC;
        if (ry != null) {
            this.tU.setColorFilter(ry.ISU());
        }
        super.Ry(canvas, matrix, i10);
    }
}
