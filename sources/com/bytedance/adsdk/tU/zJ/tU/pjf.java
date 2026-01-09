package com.bytedance.adsdk.tU.zJ.tU;

import java.util.Arrays;
import java.util.List;
/* loaded from: classes.dex */
public class pjf implements zJ {
    private final String Ry;
    private final List<zJ> tU;
    private final boolean zJ;

    public pjf(String str, List<zJ> list, boolean z10) {
        this.Ry = str;
        this.tU = list;
        this.zJ = z10;
    }

    public String Ry() {
        return this.Ry;
    }

    public List<zJ> tU() {
        return this.tU;
    }

    public String toString() {
        return "ShapeGroup{name='" + this.Ry + "' Shapes: " + Arrays.toString(this.tU.toArray()) + '}';
    }

    public boolean zJ() {
        return this.zJ;
    }

    @Override // com.bytedance.adsdk.tU.zJ.tU.zJ
    public com.bytedance.adsdk.tU.Ry.Ry.zJ Ry(com.bytedance.adsdk.tU.QM qm2, com.bytedance.adsdk.tU.ISU isu, com.bytedance.adsdk.tU.zJ.zJ.Ry ry) {
        return new com.bytedance.adsdk.tU.Ry.Ry.LbE(qm2, ry, this, isu);
    }
}
