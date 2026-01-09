package com.bytedance.sdk.component.QlQ.LbE;

import com.bytedance.sdk.component.QlQ.pjf;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class yN<T> extends Ry {
    private T Ry;
    private com.bytedance.sdk.component.QlQ.KN tU;
    private boolean zJ;

    public yN(T t10, com.bytedance.sdk.component.QlQ.KN kn2, boolean z10) {
        this.Ry = t10;
        this.tU = kn2;
        this.zJ = z10;
    }

    private Map<String, String> tU() {
        com.bytedance.sdk.component.QlQ.KN kn2 = this.tU;
        if (kn2 != null) {
            return kn2.QlQ();
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.QlQ.LbE.QM
    public String Ry() {
        return "success";
    }

    @Override // com.bytedance.sdk.component.QlQ.LbE.QM
    public void Ry(com.bytedance.sdk.component.QlQ.zJ.zJ zJVar) {
        String pIU = zJVar.pIU();
        Map<String, List<com.bytedance.sdk.component.QlQ.zJ.zJ>> ISU = zJVar.vv().ISU();
        List<com.bytedance.sdk.component.QlQ.zJ.zJ> list = ISU.get(pIU);
        if (list == null) {
            tU(zJVar);
            return;
        }
        synchronized (list) {
            for (com.bytedance.sdk.component.QlQ.zJ.zJ zJVar2 : list) {
                tU(zJVar2);
            }
            list.clear();
            ISU.remove(pIU);
        }
    }

    private void tU(com.bytedance.sdk.component.QlQ.zJ.zJ zJVar) {
        pjf QM = zJVar.QM();
        if (QM != null) {
            QM.Ry(new com.bytedance.sdk.component.QlQ.zJ.LbE().Ry(zJVar, this.Ry, tU(), this.zJ));
        }
    }
}
