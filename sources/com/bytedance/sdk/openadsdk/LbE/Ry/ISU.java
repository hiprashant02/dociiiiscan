package com.bytedance.sdk.openadsdk.LbE.Ry;
/* loaded from: classes.dex */
class ISU implements com.bytedance.sdk.component.KN.Ry.QlQ.zJ {
    private final com.bytedance.sdk.component.ISU.tU.tU Ry;

    public ISU() {
        com.bytedance.sdk.component.ISU.tU.tU zJ = com.bytedance.sdk.openadsdk.FtF.zJ.Ry().tU().zJ();
        this.Ry = zJ;
        zJ.Ry(7);
        zJ.Ry("track_url");
    }

    @Override // com.bytedance.sdk.component.KN.Ry.QlQ.zJ
    public void Ry(String str) {
        this.Ry.tU(str);
    }

    @Override // com.bytedance.sdk.component.KN.Ry.QlQ.zJ
    public void Ry(String str, String str2) {
        this.Ry.tU(str, str2);
    }

    @Override // com.bytedance.sdk.component.KN.Ry.QlQ.zJ
    public com.bytedance.sdk.component.KN.Ry.QlQ.LbE Ry() {
        return new QM(this.Ry.Ry());
    }
}
