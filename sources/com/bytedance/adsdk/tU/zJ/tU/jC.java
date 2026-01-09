package com.bytedance.adsdk.tU.zJ.tU;
/* loaded from: classes.dex */
public class jC {
    private final boolean LbE;
    private final Ry Ry;
    private final com.bytedance.adsdk.tU.zJ.Ry.jC tU;
    private final com.bytedance.adsdk.tU.zJ.Ry.LbE zJ;

    /* loaded from: classes.dex */
    public enum Ry {
        MASK_MODE_ADD,
        MASK_MODE_SUBTRACT,
        MASK_MODE_INTERSECT,
        MASK_MODE_NONE
    }

    public jC(Ry ry, com.bytedance.adsdk.tU.zJ.Ry.jC jCVar, com.bytedance.adsdk.tU.zJ.Ry.LbE lbE, boolean z10) {
        this.Ry = ry;
        this.tU = jCVar;
        this.zJ = lbE;
        this.LbE = z10;
    }

    public boolean LbE() {
        return this.LbE;
    }

    public Ry Ry() {
        return this.Ry;
    }

    public com.bytedance.adsdk.tU.zJ.Ry.jC tU() {
        return this.tU;
    }

    public com.bytedance.adsdk.tU.zJ.Ry.LbE zJ() {
        return this.zJ;
    }
}
