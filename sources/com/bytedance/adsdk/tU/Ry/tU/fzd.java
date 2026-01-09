package com.bytedance.adsdk.tU.Ry.tU;

import android.graphics.PointF;
import java.util.Collections;
/* loaded from: classes.dex */
public class fzd extends Ry<PointF, PointF> {
    private final PointF ISU;
    private final PointF KN;
    protected com.bytedance.adsdk.tU.ISU.tU<Float> LbE;
    private final Ry<Float, Float> QM;
    protected com.bytedance.adsdk.tU.ISU.tU<Float> QlQ;
    private final Ry<Float, Float> jC;

    public fzd(Ry<Float, Float> ry, Ry<Float, Float> ry2) {
        super(Collections.emptyList());
        this.KN = new PointF();
        this.ISU = new PointF();
        this.jC = ry;
        this.QM = ry2;
        Ry(jC());
    }

    @Override // com.bytedance.adsdk.tU.Ry.tU.Ry
    /* renamed from: QM */
    public PointF ISU() {
        return Ry(null, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.adsdk.tU.Ry.tU.Ry
    /* renamed from: tU */
    public PointF Ry(com.bytedance.adsdk.tU.ISU.Ry<PointF> ry, float f10) {
        com.bytedance.adsdk.tU.ISU.Ry<Float> zJ;
        com.bytedance.adsdk.tU.ISU.Ry<Float> zJ2;
        if (this.LbE != null && (zJ2 = this.jC.zJ()) != null) {
            this.jC.QlQ();
            Float f11 = zJ2.ISU;
            if (f11 != null) {
                f11.floatValue();
            }
            throw null;
        } else if (this.QlQ != null && (zJ = this.QM.zJ()) != null) {
            this.QM.QlQ();
            Float f12 = zJ.ISU;
            if (f12 != null) {
                f12.floatValue();
            }
            throw null;
        } else {
            this.ISU.set(this.KN.x, 0.0f);
            PointF pointF = this.ISU;
            pointF.set(pointF.x, this.KN.y);
            return this.ISU;
        }
    }

    @Override // com.bytedance.adsdk.tU.Ry.tU.Ry
    public void Ry(float f10) {
        this.jC.Ry(f10);
        this.QM.Ry(f10);
        this.KN.set(this.jC.ISU().floatValue(), this.QM.ISU().floatValue());
        for (int i10 = 0; i10 < this.Ry.size(); i10++) {
            this.Ry.get(i10).Ry();
        }
    }
}
