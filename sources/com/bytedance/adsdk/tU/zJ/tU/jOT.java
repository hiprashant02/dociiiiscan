package com.bytedance.adsdk.tU.zJ.tU;

import android.graphics.PointF;
/* loaded from: classes.dex */
public class jOT implements zJ {
    private final com.bytedance.adsdk.tU.zJ.Ry.tU LbE;
    private final boolean QlQ;
    private final String Ry;
    private final com.bytedance.adsdk.tU.zJ.Ry.yN<PointF, PointF> tU;
    private final com.bytedance.adsdk.tU.zJ.Ry.yN<PointF, PointF> zJ;

    public jOT(String str, com.bytedance.adsdk.tU.zJ.Ry.yN<PointF, PointF> yNVar, com.bytedance.adsdk.tU.zJ.Ry.yN<PointF, PointF> yNVar2, com.bytedance.adsdk.tU.zJ.Ry.tU tUVar, boolean z10) {
        this.Ry = str;
        this.tU = yNVar;
        this.zJ = yNVar2;
        this.LbE = tUVar;
        this.QlQ = z10;
    }

    public com.bytedance.adsdk.tU.zJ.Ry.yN<PointF, PointF> LbE() {
        return this.tU;
    }

    public boolean QlQ() {
        return this.QlQ;
    }

    public String Ry() {
        return this.Ry;
    }

    public com.bytedance.adsdk.tU.zJ.Ry.tU tU() {
        return this.LbE;
    }

    public String toString() {
        return "RectangleShape{position=" + this.tU + ", size=" + this.zJ + '}';
    }

    public com.bytedance.adsdk.tU.zJ.Ry.yN<PointF, PointF> zJ() {
        return this.zJ;
    }

    @Override // com.bytedance.adsdk.tU.zJ.tU.zJ
    public com.bytedance.adsdk.tU.Ry.Ry.zJ Ry(com.bytedance.adsdk.tU.QM qm2, com.bytedance.adsdk.tU.ISU isu, com.bytedance.adsdk.tU.zJ.zJ.Ry ry) {
        return new com.bytedance.adsdk.tU.Ry.Ry.kj(qm2, ry, this);
    }
}
