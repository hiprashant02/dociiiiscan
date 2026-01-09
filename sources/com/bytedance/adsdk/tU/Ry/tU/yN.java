package com.bytedance.adsdk.tU.Ry.tU;

import android.graphics.Path;
import com.bytedance.adsdk.tU.Ry.Ry.vv;
import java.util.List;
/* loaded from: classes.dex */
public class yN extends Ry<com.bytedance.adsdk.tU.zJ.tU.fzd, Path> {
    private List<vv> KN;
    private final com.bytedance.adsdk.tU.zJ.tU.fzd LbE;
    private final Path QlQ;

    public yN(List<com.bytedance.adsdk.tU.ISU.Ry<com.bytedance.adsdk.tU.zJ.tU.fzd>> list) {
        super(list);
        this.LbE = new com.bytedance.adsdk.tU.zJ.tU.fzd();
        this.QlQ = new Path();
    }

    @Override // com.bytedance.adsdk.tU.Ry.tU.Ry
    /* renamed from: tU */
    public Path Ry(com.bytedance.adsdk.tU.ISU.Ry<com.bytedance.adsdk.tU.zJ.tU.fzd> ry, float f10) {
        this.LbE.Ry(ry.Ry, ry.tU, f10);
        com.bytedance.adsdk.tU.zJ.tU.fzd fzdVar = this.LbE;
        List<vv> list = this.KN;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                fzdVar = this.KN.get(size).Ry(fzdVar);
            }
        }
        com.bytedance.adsdk.tU.KN.QlQ.Ry(fzdVar, this.QlQ);
        return this.QlQ;
    }

    public void Ry(List<vv> list) {
        this.KN = list;
    }
}
