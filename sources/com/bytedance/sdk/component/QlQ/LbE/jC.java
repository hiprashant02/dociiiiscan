package com.bytedance.sdk.component.QlQ.LbE;

import com.bytedance.sdk.component.QlQ.pjf;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class jC extends Ry {
    private Throwable Ry;
    private int tU;
    private String zJ;

    public jC(int i10, String str, Throwable th2) {
        this.tU = i10;
        this.zJ = str;
        this.Ry = th2;
    }

    private void tU(com.bytedance.sdk.component.QlQ.zJ.zJ zJVar) {
        pjf QM = zJVar.QM();
        if (QM != null) {
            QM.Ry(this.tU, this.zJ, this.Ry);
        }
    }

    @Override // com.bytedance.sdk.component.QlQ.LbE.QM
    public String Ry() {
        return "failed";
    }

    @Override // com.bytedance.sdk.component.QlQ.LbE.QM
    public void Ry(com.bytedance.sdk.component.QlQ.zJ.zJ zJVar) {
        zJVar.Ry(new com.bytedance.sdk.component.QlQ.zJ.Ry(this.tU, this.zJ, this.Ry));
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
}
