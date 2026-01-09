package com.bytedance.sdk.openadsdk.core;
/* loaded from: classes.dex */
public class qv {
    private static qv Ry;
    private com.bytedance.sdk.openadsdk.Ry.LbE.tU KN;
    private com.bytedance.sdk.openadsdk.Ry.QlQ.Ry LbE;
    private com.bytedance.sdk.openadsdk.Ry.zJ.tU QlQ;
    private com.bytedance.sdk.openadsdk.core.model.Ry tU;
    private com.bytedance.sdk.openadsdk.core.model.vv zJ;

    private qv() {
    }

    public static qv Ry() {
        if (Ry == null) {
            Ry = new qv();
        }
        return Ry;
    }

    public com.bytedance.sdk.openadsdk.core.model.Ry ISU() {
        return this.tU;
    }

    public void KN() {
        this.zJ = null;
        this.tU = null;
        this.LbE = null;
        this.QlQ = null;
        this.KN = null;
    }

    public com.bytedance.sdk.openadsdk.Ry.zJ.tU LbE() {
        return this.QlQ;
    }

    public com.bytedance.sdk.openadsdk.Ry.LbE.tU QlQ() {
        return this.KN;
    }

    public com.bytedance.sdk.openadsdk.core.model.vv tU() {
        return this.zJ;
    }

    public com.bytedance.sdk.openadsdk.Ry.QlQ.Ry zJ() {
        return this.LbE;
    }

    public void Ry(com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        this.zJ = vvVar;
    }

    public void Ry(com.bytedance.sdk.openadsdk.Ry.zJ.tU tUVar) {
        this.QlQ = tUVar;
    }

    public void Ry(com.bytedance.sdk.openadsdk.Ry.QlQ.Ry ry) {
        this.LbE = ry;
    }

    public void Ry(com.bytedance.sdk.openadsdk.Ry.LbE.tU tUVar) {
        this.KN = tUVar;
    }

    public void Ry(com.bytedance.sdk.openadsdk.core.model.Ry ry) {
        this.tU = ry;
    }
}
