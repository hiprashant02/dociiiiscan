package com.bytedance.adsdk.tU.Ry.tU;

import java.util.List;
/* loaded from: classes.dex */
public class kj extends ISU<com.bytedance.adsdk.tU.zJ.tU> {
    public kj(List<com.bytedance.adsdk.tU.ISU.Ry<com.bytedance.adsdk.tU.zJ.tU>> list) {
        super(list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.adsdk.tU.Ry.tU.Ry
    /* renamed from: tU */
    public com.bytedance.adsdk.tU.zJ.tU Ry(com.bytedance.adsdk.tU.ISU.Ry<com.bytedance.adsdk.tU.zJ.tU> ry, float f10) {
        com.bytedance.adsdk.tU.zJ.tU tUVar;
        if (this.zJ != null) {
            Float f11 = ry.ISU;
            if (f11 != null) {
                f11.floatValue();
            }
            QlQ();
            jC();
            throw null;
        } else if (f10 == 1.0f && (tUVar = ry.tU) != null) {
            return tUVar;
        } else {
            return ry.Ry;
        }
    }
}
