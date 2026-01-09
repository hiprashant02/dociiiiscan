package com.bytedance.adsdk.tU.Ry.tU;

import java.util.List;
/* loaded from: classes.dex */
public class KN extends ISU<Integer> {
    public KN(List<com.bytedance.adsdk.tU.ISU.Ry<Integer>> list) {
        super(list);
    }

    public int QM() {
        return zJ(zJ(), QlQ());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.adsdk.tU.Ry.tU.Ry
    /* renamed from: tU */
    public Integer Ry(com.bytedance.adsdk.tU.ISU.Ry<Integer> ry, float f10) {
        return Integer.valueOf(zJ(ry, f10));
    }

    int zJ(com.bytedance.adsdk.tU.ISU.Ry<Integer> ry, float f10) {
        if (ry.Ry != null && ry.tU != null) {
            if (this.zJ == null) {
                return com.bytedance.adsdk.tU.KN.QlQ.Ry(ry.jC(), ry.QM(), f10);
            }
            ry.ISU.floatValue();
            LbE();
            jC();
            throw null;
        }
        throw new IllegalStateException("Missing values for keyframe.");
    }
}
