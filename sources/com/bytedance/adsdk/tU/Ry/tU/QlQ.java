package com.bytedance.adsdk.tU.Ry.tU;

import java.util.List;
/* loaded from: classes.dex */
public class QlQ extends ISU<com.bytedance.adsdk.tU.zJ.tU.LbE> {
    private final com.bytedance.adsdk.tU.zJ.tU.LbE LbE;

    public QlQ(List<com.bytedance.adsdk.tU.ISU.Ry<com.bytedance.adsdk.tU.zJ.tU.LbE>> list) {
        super(list);
        com.bytedance.adsdk.tU.zJ.tU.LbE lbE = list.get(0).Ry;
        int zJ = lbE != null ? lbE.zJ() : 0;
        this.LbE = new com.bytedance.adsdk.tU.zJ.tU.LbE(new float[zJ], new int[zJ]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.bytedance.adsdk.tU.Ry.tU.Ry
    /* renamed from: tU */
    public com.bytedance.adsdk.tU.zJ.tU.LbE Ry(com.bytedance.adsdk.tU.ISU.Ry<com.bytedance.adsdk.tU.zJ.tU.LbE> ry, float f10) {
        this.LbE.Ry(ry.Ry, ry.tU, f10);
        return this.LbE;
    }
}
