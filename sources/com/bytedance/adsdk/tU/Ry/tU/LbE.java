package com.bytedance.adsdk.tU.Ry.tU;

import java.util.List;
/* loaded from: classes.dex */
public class LbE extends ISU<Float> {
    public LbE(List<com.bytedance.adsdk.tU.ISU.Ry<Float>> list) {
        super(list);
    }

    public float QM() {
        return zJ(zJ(), QlQ());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.adsdk.tU.Ry.tU.Ry
    /* renamed from: tU */
    public Float Ry(com.bytedance.adsdk.tU.ISU.Ry<Float> ry, float f10) {
        return Float.valueOf(zJ(ry, f10));
    }

    float zJ(com.bytedance.adsdk.tU.ISU.Ry<Float> ry, float f10) {
        if (ry.Ry != null && ry.tU != null) {
            if (this.zJ == null) {
                return com.bytedance.adsdk.tU.KN.QlQ.Ry(ry.KN(), ry.ISU(), f10);
            }
            ry.ISU.floatValue();
            LbE();
            jC();
            throw null;
        }
        throw new IllegalStateException("Missing values for keyframe.");
    }
}
