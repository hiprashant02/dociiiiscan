package com.bytedance.sdk.component.QlQ.LbE;
/* loaded from: classes.dex */
public class AC extends Ry {
    @Override // com.bytedance.sdk.component.QlQ.LbE.QM
    public String Ry() {
        return "raw_cache";
    }

    @Override // com.bytedance.sdk.component.QlQ.LbE.QM
    public void Ry(com.bytedance.sdk.component.QlQ.zJ.zJ zJVar) {
        byte[] Ry = zJVar.vv().tU(zJVar.ri()).Ry(zJVar.BOt());
        if (Ry == null) {
            zJVar.Ry(new KN());
        } else {
            zJVar.Ry(new tU(Ry, null));
        }
    }
}
