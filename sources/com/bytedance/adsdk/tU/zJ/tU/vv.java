package com.bytedance.adsdk.tU.zJ.tU;

import com.bytedance.adsdk.tU.Ry.Ry.eJ;
/* loaded from: classes.dex */
public class vv implements zJ {
    private final boolean KN;
    private final com.bytedance.adsdk.tU.zJ.Ry.tU LbE;
    private final com.bytedance.adsdk.tU.zJ.Ry.tU QlQ;
    private final String Ry;
    private final Ry tU;
    private final com.bytedance.adsdk.tU.zJ.Ry.tU zJ;

    /* loaded from: classes.dex */
    public enum Ry {
        SIMULTANEOUSLY,
        INDIVIDUALLY;

        public static Ry Ry(int i10) {
            if (i10 != 1) {
                if (i10 == 2) {
                    return INDIVIDUALLY;
                }
                throw new IllegalArgumentException("Unknown trim path type ".concat(String.valueOf(i10)));
            }
            return SIMULTANEOUSLY;
        }
    }

    public vv(String str, Ry ry, com.bytedance.adsdk.tU.zJ.Ry.tU tUVar, com.bytedance.adsdk.tU.zJ.Ry.tU tUVar2, com.bytedance.adsdk.tU.zJ.Ry.tU tUVar3, boolean z10) {
        this.Ry = str;
        this.tU = ry;
        this.zJ = tUVar;
        this.LbE = tUVar2;
        this.QlQ = tUVar3;
        this.KN = z10;
    }

    public boolean KN() {
        return this.KN;
    }

    public com.bytedance.adsdk.tU.zJ.Ry.tU LbE() {
        return this.zJ;
    }

    public com.bytedance.adsdk.tU.zJ.Ry.tU QlQ() {
        return this.QlQ;
    }

    public String Ry() {
        return this.Ry;
    }

    public Ry tU() {
        return this.tU;
    }

    public String toString() {
        return "Trim Path: {start: " + this.zJ + ", end: " + this.LbE + ", offset: " + this.QlQ + "}";
    }

    public com.bytedance.adsdk.tU.zJ.Ry.tU zJ() {
        return this.LbE;
    }

    @Override // com.bytedance.adsdk.tU.zJ.tU.zJ
    public com.bytedance.adsdk.tU.Ry.Ry.zJ Ry(com.bytedance.adsdk.tU.QM qm2, com.bytedance.adsdk.tU.ISU isu, com.bytedance.adsdk.tU.zJ.zJ.Ry ry) {
        return new eJ(ry, this);
    }
}
