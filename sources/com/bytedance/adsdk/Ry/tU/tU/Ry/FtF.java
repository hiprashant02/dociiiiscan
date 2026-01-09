package com.bytedance.adsdk.Ry.tU.tU.Ry;
/* loaded from: classes.dex */
public abstract class FtF implements com.bytedance.adsdk.Ry.tU.tU.Ry {
    protected com.bytedance.adsdk.Ry.tU.tU.Ry Ry;
    protected com.bytedance.adsdk.Ry.tU.tU.Ry tU;
    protected com.bytedance.adsdk.Ry.tU.LbE.zJ zJ;

    /* JADX INFO: Access modifiers changed from: protected */
    public FtF(com.bytedance.adsdk.Ry.tU.LbE.zJ zJVar) {
        this.zJ = zJVar;
    }

    public void Ry(com.bytedance.adsdk.Ry.tU.tU.Ry ry) {
        this.Ry = ry;
    }

    public void tU(com.bytedance.adsdk.Ry.tU.tU.Ry ry) {
        this.tU = ry;
    }

    public String toString() {
        return tU();
    }

    @Override // com.bytedance.adsdk.Ry.tU.tU.Ry
    public com.bytedance.adsdk.Ry.tU.LbE.QlQ Ry() {
        return com.bytedance.adsdk.Ry.tU.LbE.KN.OPERATOR_RESULT;
    }

    @Override // com.bytedance.adsdk.Ry.tU.tU.Ry
    public String tU() {
        return this.Ry.tU() + this.zJ.Ry() + this.tU.tU();
    }
}
