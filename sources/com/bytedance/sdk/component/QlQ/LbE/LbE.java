package com.bytedance.sdk.component.QlQ.LbE;
/* loaded from: classes.dex */
public class LbE extends Ry {
    @Override // com.bytedance.sdk.component.QlQ.LbE.QM
    public String Ry() {
        return "cache_policy";
    }

    @Override // com.bytedance.sdk.component.QlQ.LbE.QM
    public void Ry(com.bytedance.sdk.component.QlQ.zJ.zJ zJVar) {
        com.bytedance.sdk.component.QlQ.tU ri2 = zJVar.ri();
        if (ri2 != null) {
            if (ri2.zJ()) {
                zJVar.Ry(new BOt());
                return;
            } else if (ri2.LbE()) {
                zJVar.Ry(new KN());
                return;
            }
        }
        zJVar.Ry(new jOT());
    }
}
