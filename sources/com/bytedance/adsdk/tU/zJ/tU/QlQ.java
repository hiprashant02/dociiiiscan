package com.bytedance.adsdk.tU.zJ.tU;

import android.graphics.Path;
/* loaded from: classes.dex */
public class QlQ implements zJ {
    private final boolean BOt;
    private final String ISU;
    private final com.bytedance.adsdk.tU.zJ.Ry.KN KN;
    private final com.bytedance.adsdk.tU.zJ.Ry.LbE LbE;
    private final com.bytedance.adsdk.tU.zJ.Ry.tU QM;
    private final com.bytedance.adsdk.tU.zJ.Ry.KN QlQ;
    private final ISU Ry;
    private final com.bytedance.adsdk.tU.zJ.Ry.tU jC;
    private final Path.FillType tU;
    private final com.bytedance.adsdk.tU.zJ.Ry.zJ zJ;

    public QlQ(String str, ISU isu, Path.FillType fillType, com.bytedance.adsdk.tU.zJ.Ry.zJ zJVar, com.bytedance.adsdk.tU.zJ.Ry.LbE lbE, com.bytedance.adsdk.tU.zJ.Ry.KN kn2, com.bytedance.adsdk.tU.zJ.Ry.KN kn3, com.bytedance.adsdk.tU.zJ.Ry.tU tUVar, com.bytedance.adsdk.tU.zJ.Ry.tU tUVar2, boolean z10) {
        this.Ry = isu;
        this.tU = fillType;
        this.zJ = zJVar;
        this.LbE = lbE;
        this.QlQ = kn2;
        this.KN = kn3;
        this.ISU = str;
        this.jC = tUVar;
        this.QM = tUVar2;
        this.BOt = z10;
    }

    public com.bytedance.adsdk.tU.zJ.Ry.KN ISU() {
        return this.KN;
    }

    public com.bytedance.adsdk.tU.zJ.Ry.KN KN() {
        return this.QlQ;
    }

    public com.bytedance.adsdk.tU.zJ.Ry.zJ LbE() {
        return this.zJ;
    }

    public com.bytedance.adsdk.tU.zJ.Ry.LbE QlQ() {
        return this.LbE;
    }

    public String Ry() {
        return this.ISU;
    }

    public boolean jC() {
        return this.BOt;
    }

    public ISU tU() {
        return this.Ry;
    }

    public Path.FillType zJ() {
        return this.tU;
    }

    @Override // com.bytedance.adsdk.tU.zJ.tU.zJ
    public com.bytedance.adsdk.tU.Ry.Ry.zJ Ry(com.bytedance.adsdk.tU.QM qm2, com.bytedance.adsdk.tU.ISU isu, com.bytedance.adsdk.tU.zJ.zJ.Ry ry) {
        return new com.bytedance.adsdk.tU.Ry.Ry.jC(qm2, isu, ry, this);
    }
}
