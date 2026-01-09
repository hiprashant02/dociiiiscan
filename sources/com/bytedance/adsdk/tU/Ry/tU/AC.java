package com.bytedance.adsdk.tU.Ry.tU;

import java.util.List;
/* loaded from: classes.dex */
public class AC extends ISU<com.bytedance.adsdk.tU.ISU.zJ> {
    private final com.bytedance.adsdk.tU.ISU.zJ LbE;

    public AC(List<com.bytedance.adsdk.tU.ISU.Ry<com.bytedance.adsdk.tU.ISU.zJ>> list) {
        super(list);
        this.LbE = new com.bytedance.adsdk.tU.ISU.zJ();
    }

    @Override // com.bytedance.adsdk.tU.Ry.tU.Ry
    /* renamed from: tU */
    public com.bytedance.adsdk.tU.ISU.zJ Ry(com.bytedance.adsdk.tU.ISU.Ry<com.bytedance.adsdk.tU.ISU.zJ> ry, float f10) {
        com.bytedance.adsdk.tU.ISU.zJ zJVar;
        com.bytedance.adsdk.tU.ISU.zJ zJVar2 = ry.Ry;
        if (zJVar2 != null && (zJVar = ry.tU) != null) {
            com.bytedance.adsdk.tU.ISU.zJ zJVar3 = zJVar2;
            com.bytedance.adsdk.tU.ISU.zJ zJVar4 = zJVar;
            if (this.zJ == null) {
                this.LbE.Ry(com.bytedance.adsdk.tU.KN.QlQ.Ry(zJVar3.Ry(), zJVar4.Ry(), f10), com.bytedance.adsdk.tU.KN.QlQ.Ry(zJVar3.tU(), zJVar4.tU(), f10));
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
