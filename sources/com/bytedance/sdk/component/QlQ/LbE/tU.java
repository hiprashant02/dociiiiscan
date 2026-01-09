package com.bytedance.sdk.component.QlQ.LbE;
/* loaded from: classes.dex */
public class tU implements QM {
    private byte[] Ry;
    private com.bytedance.sdk.component.QlQ.KN tU;

    public tU(byte[] bArr, com.bytedance.sdk.component.QlQ.KN kn2) {
        this.Ry = bArr;
        this.tU = kn2;
    }

    @Override // com.bytedance.sdk.component.QlQ.LbE.QM
    public String Ry() {
        return "image_type";
    }

    @Override // com.bytedance.sdk.component.QlQ.LbE.QM
    public void Ry(com.bytedance.sdk.component.QlQ.zJ.zJ zJVar) {
        QM jCVar;
        int AC = zJVar.AC();
        zJVar.Ry(this.Ry.length);
        if (AC != 2) {
            if (AC != 3) {
                boolean tU = com.bytedance.sdk.component.QlQ.zJ.zJ.Ry.tU(this.Ry);
                if (tU) {
                    jCVar = new yN(this.Ry, this.tU, tU);
                } else if (com.bytedance.sdk.component.QlQ.zJ.zJ.Ry.Ry(this.Ry)) {
                    jCVar = new QlQ(this.Ry, this.tU);
                } else {
                    jCVar = new yN(this.Ry, this.tU, tU);
                }
            } else {
                byte[] bArr = this.Ry;
                jCVar = new yN(bArr, this.tU, com.bytedance.sdk.component.QlQ.zJ.zJ.Ry.tU(bArr));
            }
        } else if (com.bytedance.sdk.component.QlQ.zJ.zJ.Ry.Ry(this.Ry)) {
            jCVar = new QlQ(this.Ry, this.tU);
        } else if (this.tU == null) {
            jCVar = new jOT();
        } else {
            jCVar = new jC(1001, "not image format", null);
        }
        zJVar.Ry(jCVar);
    }
}
