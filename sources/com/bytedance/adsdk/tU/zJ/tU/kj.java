package com.bytedance.adsdk.tU.zJ.tU;

import android.graphics.Path;
/* loaded from: classes.dex */
public class kj implements zJ {
    private final boolean KN;
    private final com.bytedance.adsdk.tU.zJ.Ry.Ry LbE;
    private final com.bytedance.adsdk.tU.zJ.Ry.LbE QlQ;
    private final boolean Ry;
    private final Path.FillType tU;
    private final String zJ;

    public kj(String str, boolean z10, Path.FillType fillType, com.bytedance.adsdk.tU.zJ.Ry.Ry ry, com.bytedance.adsdk.tU.zJ.Ry.LbE lbE, boolean z11) {
        this.zJ = str;
        this.Ry = z10;
        this.tU = fillType;
        this.LbE = ry;
        this.QlQ = lbE;
        this.KN = z11;
    }

    public Path.FillType LbE() {
        return this.tU;
    }

    public boolean QlQ() {
        return this.KN;
    }

    public String Ry() {
        return this.zJ;
    }

    public com.bytedance.adsdk.tU.zJ.Ry.Ry tU() {
        return this.LbE;
    }

    public String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.Ry + '}';
    }

    public com.bytedance.adsdk.tU.zJ.Ry.LbE zJ() {
        return this.QlQ;
    }

    @Override // com.bytedance.adsdk.tU.zJ.tU.zJ
    public com.bytedance.adsdk.tU.Ry.Ry.zJ Ry(com.bytedance.adsdk.tU.QM qm2, com.bytedance.adsdk.tU.ISU isu, com.bytedance.adsdk.tU.zJ.zJ.Ry ry) {
        return new com.bytedance.adsdk.tU.Ry.Ry.ISU(qm2, ry, this);
    }
}
