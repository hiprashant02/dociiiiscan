package com.bytedance.adsdk.tU.zJ.tU;

import android.graphics.PointF;
/* loaded from: classes.dex */
public class BOt implements zJ {
    private final boolean BOt;
    private final com.bytedance.adsdk.tU.zJ.Ry.tU ISU;
    private final com.bytedance.adsdk.tU.zJ.Ry.tU KN;
    private final com.bytedance.adsdk.tU.zJ.Ry.yN<PointF, PointF> LbE;
    private final com.bytedance.adsdk.tU.zJ.Ry.tU QM;
    private final com.bytedance.adsdk.tU.zJ.Ry.tU QlQ;
    private final String Ry;
    private final com.bytedance.adsdk.tU.zJ.Ry.tU jC;
    private final boolean jOT;
    private final Ry tU;
    private final com.bytedance.adsdk.tU.zJ.Ry.tU zJ;

    /* loaded from: classes.dex */
    public enum Ry {
        STAR(1),
        POLYGON(2);
        
        private final int zJ;

        Ry(int i10) {
            this.zJ = i10;
        }

        public static Ry Ry(int i10) {
            Ry[] values;
            for (Ry ry : values()) {
                if (ry.zJ == i10) {
                    return ry;
                }
            }
            return null;
        }
    }

    public BOt(String str, Ry ry, com.bytedance.adsdk.tU.zJ.Ry.tU tUVar, com.bytedance.adsdk.tU.zJ.Ry.yN<PointF, PointF> yNVar, com.bytedance.adsdk.tU.zJ.Ry.tU tUVar2, com.bytedance.adsdk.tU.zJ.Ry.tU tUVar3, com.bytedance.adsdk.tU.zJ.Ry.tU tUVar4, com.bytedance.adsdk.tU.zJ.Ry.tU tUVar5, com.bytedance.adsdk.tU.zJ.Ry.tU tUVar6, boolean z10, boolean z11) {
        this.Ry = str;
        this.tU = ry;
        this.zJ = tUVar;
        this.LbE = yNVar;
        this.QlQ = tUVar2;
        this.KN = tUVar3;
        this.ISU = tUVar4;
        this.jC = tUVar5;
        this.QM = tUVar6;
        this.BOt = z10;
        this.jOT = z11;
    }

    public boolean BOt() {
        return this.BOt;
    }

    public com.bytedance.adsdk.tU.zJ.Ry.tU ISU() {
        return this.ISU;
    }

    public com.bytedance.adsdk.tU.zJ.Ry.tU KN() {
        return this.KN;
    }

    public com.bytedance.adsdk.tU.zJ.Ry.yN<PointF, PointF> LbE() {
        return this.LbE;
    }

    public com.bytedance.adsdk.tU.zJ.Ry.tU QM() {
        return this.QM;
    }

    public com.bytedance.adsdk.tU.zJ.Ry.tU QlQ() {
        return this.QlQ;
    }

    public String Ry() {
        return this.Ry;
    }

    public com.bytedance.adsdk.tU.zJ.Ry.tU jC() {
        return this.jC;
    }

    public boolean jOT() {
        return this.jOT;
    }

    public Ry tU() {
        return this.tU;
    }

    public com.bytedance.adsdk.tU.zJ.Ry.tU zJ() {
        return this.zJ;
    }

    @Override // com.bytedance.adsdk.tU.zJ.tU.zJ
    public com.bytedance.adsdk.tU.Ry.Ry.zJ Ry(com.bytedance.adsdk.tU.QM qm2, com.bytedance.adsdk.tU.ISU isu, com.bytedance.adsdk.tU.zJ.zJ.Ry ry) {
        return new com.bytedance.adsdk.tU.Ry.Ry.fzd(qm2, ry, this);
    }
}
