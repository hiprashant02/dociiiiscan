package com.bytedance.adsdk.tU.zJ.Ry;

import android.graphics.PointF;
import java.util.List;
/* loaded from: classes.dex */
public class QlQ implements yN<PointF, PointF> {
    private final List<com.bytedance.adsdk.tU.ISU.Ry<PointF>> Ry;

    public QlQ(List<com.bytedance.adsdk.tU.ISU.Ry<PointF>> list) {
        this.Ry = list;
    }

    @Override // com.bytedance.adsdk.tU.zJ.Ry.yN
    public com.bytedance.adsdk.tU.Ry.tU.Ry<PointF, PointF> Ry() {
        if (this.Ry.get(0).QlQ()) {
            return new com.bytedance.adsdk.tU.Ry.tU.jOT(this.Ry);
        }
        return new com.bytedance.adsdk.tU.Ry.tU.BOt(this.Ry);
    }

    @Override // com.bytedance.adsdk.tU.zJ.Ry.yN
    public boolean tU() {
        if (this.Ry.size() != 1 || !this.Ry.get(0).QlQ()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.adsdk.tU.zJ.Ry.yN
    public List<com.bytedance.adsdk.tU.ISU.Ry<PointF>> zJ() {
        return this.Ry;
    }
}
