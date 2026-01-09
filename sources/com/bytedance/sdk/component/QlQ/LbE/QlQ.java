package com.bytedance.sdk.component.QlQ.LbE;

import android.graphics.Bitmap;
/* loaded from: classes.dex */
public class QlQ extends Ry {
    private byte[] Ry;
    private com.bytedance.sdk.component.QlQ.KN tU;

    public QlQ(byte[] bArr, com.bytedance.sdk.component.QlQ.KN kn2) {
        this.Ry = bArr;
        this.tU = kn2;
    }

    @Override // com.bytedance.sdk.component.QlQ.LbE.QM
    public String Ry() {
        return "decode";
    }

    @Override // com.bytedance.sdk.component.QlQ.LbE.QM
    public void Ry(com.bytedance.sdk.component.QlQ.zJ.zJ zJVar) {
        com.bytedance.sdk.component.QlQ.zJ.KN vv = zJVar.vv();
        com.bytedance.sdk.component.QlQ.zJ.tU.Ry Ry = vv.Ry(zJVar);
        try {
            zJVar.kp();
            Bitmap Ry2 = Ry.Ry(this.Ry);
            if (Ry2 != null) {
                zJVar.Ry(new yN(Ry2, this.tU, false));
                vv.Ry(zJVar.ri()).Ry(zJVar.QlQ(), Ry2);
                return;
            }
            Ry(1002, "decode failed bitmap null", null, zJVar);
        } catch (Throwable th2) {
            Ry(1002, "decode failed:" + th2.getMessage(), th2, zJVar);
        }
    }

    private void Ry(int i10, String str, Throwable th2, com.bytedance.sdk.component.QlQ.zJ.zJ zJVar) {
        if (this.tU == null) {
            zJVar.Ry(new jOT());
        } else {
            zJVar.Ry(new jC(i10, str, th2));
        }
    }
}
