package com.bytedance.adsdk.tU.Ry.tU;

import android.graphics.PointF;
import java.util.List;
/* loaded from: classes.dex */
public class jOT extends ISU<PointF> {
    private final PointF LbE;

    public jOT(List<com.bytedance.adsdk.tU.ISU.Ry<PointF>> list) {
        super(list);
        this.LbE = new PointF();
    }

    @Override // com.bytedance.adsdk.tU.Ry.tU.Ry
    /* renamed from: tU */
    public PointF Ry(com.bytedance.adsdk.tU.ISU.Ry<PointF> ry, float f10) {
        return Ry(ry, f10, f10, f10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.adsdk.tU.Ry.tU.Ry
    /* renamed from: tU */
    public PointF Ry(com.bytedance.adsdk.tU.ISU.Ry<PointF> ry, float f10, float f11, float f12) {
        PointF pointF;
        PointF pointF2 = ry.Ry;
        if (pointF2 != null && (pointF = ry.tU) != null) {
            PointF pointF3 = pointF2;
            PointF pointF4 = pointF;
            if (this.zJ == null) {
                PointF pointF5 = this.LbE;
                float f13 = pointF3.x;
                float f14 = pointF3.y;
                pointF5.set(f13 + (f11 * (pointF4.x - f13)), f14 + (f12 * (pointF4.y - f14)));
                return this.LbE;
            }
            ry.ISU.floatValue();
            LbE();
            jC();
            throw null;
        }
        throw new IllegalStateException("Missing values for keyframe.");
    }
}
