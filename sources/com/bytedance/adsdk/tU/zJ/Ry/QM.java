package com.bytedance.adsdk.tU.zJ.Ry;

import android.graphics.PointF;
import java.util.List;
/* loaded from: classes.dex */
public class QM implements yN<PointF, PointF> {
    private final tU Ry;
    private final tU tU;

    public QM(tU tUVar, tU tUVar2) {
        this.Ry = tUVar;
        this.tU = tUVar2;
    }

    @Override // com.bytedance.adsdk.tU.zJ.Ry.yN
    public com.bytedance.adsdk.tU.Ry.tU.Ry<PointF, PointF> Ry() {
        return new com.bytedance.adsdk.tU.Ry.tU.fzd(this.Ry.Ry(), this.tU.Ry());
    }

    @Override // com.bytedance.adsdk.tU.zJ.Ry.yN
    public boolean tU() {
        if (this.Ry.tU() && this.tU.tU()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.adsdk.tU.zJ.Ry.yN
    public List<com.bytedance.adsdk.tU.ISU.Ry<PointF>> zJ() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }
}
