package com.bytedance.adsdk.tU.Ry.tU;

import java.util.List;
/* loaded from: classes.dex */
public class tU extends ISU<Integer> {
    public tU(List<com.bytedance.adsdk.tU.ISU.Ry<Integer>> list) {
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

    public int zJ(com.bytedance.adsdk.tU.ISU.Ry<Integer> ry, float f10) {
        if (ry.Ry != null && ry.tU != null) {
            if (this.zJ == null) {
                return com.bytedance.adsdk.tU.KN.tU.Ry(com.bytedance.adsdk.tU.KN.QlQ.tU(f10, 0.0f, 1.0f), ry.Ry.intValue(), ry.tU.intValue());
            }
            ry.ISU.floatValue();
            LbE();
            jC();
            throw null;
        }
        throw new IllegalStateException("Missing values for keyframe.");
    }
}
