package com.bytedance.adsdk.tU.zJ.tU;

import android.graphics.PointF;
/* loaded from: classes.dex */
public class tU implements zJ {
    private final boolean LbE;
    private final boolean QlQ;
    private final String Ry;
    private final com.bytedance.adsdk.tU.zJ.Ry.yN<PointF, PointF> tU;
    private final com.bytedance.adsdk.tU.zJ.Ry.KN zJ;

    public tU(String str, com.bytedance.adsdk.tU.zJ.Ry.yN<PointF, PointF> yNVar, com.bytedance.adsdk.tU.zJ.Ry.KN kn2, boolean z10, boolean z11) {
        this.Ry = str;
        this.tU = yNVar;
        this.zJ = kn2;
        this.LbE = z10;
        this.QlQ = z11;
    }

    public boolean LbE() {
        return this.LbE;
    }

    public boolean QlQ() {
        return this.QlQ;
    }

    @Override // com.bytedance.adsdk.tU.zJ.tU.zJ
    public com.bytedance.adsdk.tU.Ry.Ry.zJ Ry(com.bytedance.adsdk.tU.QM qm2, com.bytedance.adsdk.tU.ISU isu, com.bytedance.adsdk.tU.zJ.zJ.Ry ry) {
        return new com.bytedance.adsdk.tU.Ry.Ry.KN(qm2, ry, this);
    }

    public com.bytedance.adsdk.tU.zJ.Ry.yN<PointF, PointF> tU() {
        return this.tU;
    }

    public com.bytedance.adsdk.tU.zJ.Ry.KN zJ() {
        return this.zJ;
    }

    public String Ry() {
        return this.Ry;
    }
}
