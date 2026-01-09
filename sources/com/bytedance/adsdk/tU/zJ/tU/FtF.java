package com.bytedance.adsdk.tU.zJ.tU;
/* loaded from: classes.dex */
public class FtF implements zJ {
    private final boolean LbE;
    private final String Ry;
    private final int tU;
    private final com.bytedance.adsdk.tU.zJ.Ry.jC zJ;

    public FtF(String str, int i10, com.bytedance.adsdk.tU.zJ.Ry.jC jCVar, boolean z10) {
        this.Ry = str;
        this.tU = i10;
        this.zJ = jCVar;
        this.LbE = z10;
    }

    public String Ry() {
        return this.Ry;
    }

    public com.bytedance.adsdk.tU.zJ.Ry.jC tU() {
        return this.zJ;
    }

    public String toString() {
        return "ShapePath{name=" + this.Ry + ", index=" + this.tU + '}';
    }

    public boolean zJ() {
        return this.LbE;
    }

    @Override // com.bytedance.adsdk.tU.zJ.tU.zJ
    public com.bytedance.adsdk.tU.Ry.Ry.zJ Ry(com.bytedance.adsdk.tU.QM qm2, com.bytedance.adsdk.tU.ISU isu, com.bytedance.adsdk.tU.zJ.zJ.Ry ry) {
        return new com.bytedance.adsdk.tU.Ry.Ry.ACI(qm2, ry, this);
    }
}
