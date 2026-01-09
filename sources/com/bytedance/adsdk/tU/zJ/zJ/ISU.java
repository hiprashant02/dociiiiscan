package com.bytedance.adsdk.tU.zJ.zJ;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.bytedance.adsdk.tU.zJ.tU.pjf;
import java.util.Collections;
/* loaded from: classes.dex */
public class ISU extends Ry {
    private final com.bytedance.adsdk.tU.Ry.Ry.LbE ISU;
    private final tU jC;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ISU(com.bytedance.adsdk.tU.QM qm2, QlQ qlQ, tU tUVar, com.bytedance.adsdk.tU.ISU isu) {
        super(qm2, qlQ);
        this.jC = tUVar;
        com.bytedance.adsdk.tU.Ry.Ry.LbE lbE = new com.bytedance.adsdk.tU.Ry.Ry.LbE(qm2, this, new pjf("__container", qlQ.fzd(), false), isu);
        this.ISU = lbE;
        lbE.Ry(Collections.emptyList(), Collections.emptyList());
    }

    @Override // com.bytedance.adsdk.tU.zJ.zJ.Ry
    public com.bytedance.adsdk.tU.zJ.tU.Ry BOt() {
        com.bytedance.adsdk.tU.zJ.tU.Ry BOt = super.BOt();
        if (BOt != null) {
            return BOt;
        }
        return this.jC.BOt();
    }

    @Override // com.bytedance.adsdk.tU.zJ.zJ.Ry, com.bytedance.adsdk.tU.Ry.Ry.QlQ
    public void Ry(RectF rectF, Matrix matrix, boolean z10) {
        super.Ry(rectF, matrix, z10);
        this.ISU.Ry(rectF, this.Ry, z10);
    }

    @Override // com.bytedance.adsdk.tU.zJ.zJ.Ry
    public com.bytedance.adsdk.tU.QlQ.BOt jOT() {
        com.bytedance.adsdk.tU.QlQ.BOt jOT = super.jOT();
        if (jOT != null) {
            return jOT;
        }
        return this.jC.jOT();
    }

    @Override // com.bytedance.adsdk.tU.zJ.zJ.Ry
    public void tU(Canvas canvas, Matrix matrix, int i10) {
        super.tU(canvas, matrix, i10);
        this.ISU.Ry(canvas, matrix, i10);
    }
}
