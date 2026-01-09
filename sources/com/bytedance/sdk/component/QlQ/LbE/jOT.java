package com.bytedance.sdk.component.QlQ.LbE;
/* loaded from: classes.dex */
public class jOT extends Ry {
    @Override // com.bytedance.sdk.component.QlQ.LbE.QM
    public String Ry() {
        return "net_request";
    }

    @Override // com.bytedance.sdk.component.QlQ.LbE.QM
    public void Ry(final com.bytedance.sdk.component.QlQ.zJ.zJ zJVar) {
        final com.bytedance.sdk.component.QlQ.zJ.KN vv = zJVar.vv();
        com.bytedance.sdk.component.QlQ.LbE LbE = vv.LbE();
        zJVar.Ry(false);
        try {
            com.bytedance.sdk.component.QlQ.KN Ry = LbE.Ry(new com.bytedance.sdk.component.QlQ.tU.zJ(zJVar.Ry(), zJVar.yN(), zJVar.fzd(), zJVar.kp()));
            int tU = Ry.tU();
            zJVar.Ry(Ry.Ry());
            if (Ry.tU() == 200) {
                final byte[] bArr = (byte[]) Ry.zJ();
                zJVar.Ry(new tU(bArr, Ry));
                final String BOt = zJVar.BOt();
                final com.bytedance.sdk.component.QlQ.tU ri2 = zJVar.ri();
                if (ri2.zJ()) {
                    vv.tU(zJVar.ri()).Ry(BOt, bArr);
                }
                vv.KN().submit(new Runnable() { // from class: com.bytedance.sdk.component.QlQ.LbE.jOT.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (ri2.LbE()) {
                            vv.zJ(zJVar.ri()).Ry(BOt, bArr);
                        }
                    }
                });
                return;
            }
            vv.jC();
            String.valueOf(Ry);
            Object zJ = Ry.zJ();
            Ry(tU, Ry.LbE(), zJ instanceof Throwable ? (Throwable) zJ : null, zJVar);
        } catch (Throwable th2) {
            Ry(1004, "net request failed!", th2, zJVar);
        }
    }

    private void Ry(int i10, String str, Throwable th2, com.bytedance.sdk.component.QlQ.zJ.zJ zJVar) {
        zJVar.Ry(new jC(i10, str, th2));
    }
}
