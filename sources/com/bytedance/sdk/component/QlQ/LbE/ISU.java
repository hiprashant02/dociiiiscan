package com.bytedance.sdk.component.QlQ.LbE;

import java.util.LinkedList;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class ISU extends Ry {
    @Override // com.bytedance.sdk.component.QlQ.LbE.QM
    public String Ry() {
        return "check_duplicate";
    }

    @Override // com.bytedance.sdk.component.QlQ.LbE.QM
    public void Ry(com.bytedance.sdk.component.QlQ.zJ.zJ zJVar) {
        List<com.bytedance.sdk.component.QlQ.zJ.zJ> list;
        String pIU = zJVar.pIU();
        Map<String, List<com.bytedance.sdk.component.QlQ.zJ.zJ>> ISU = zJVar.vv().ISU();
        synchronized (ISU) {
            list = ISU.get(pIU);
            if (list == null) {
                list = new LinkedList<>();
            }
        }
        synchronized (list) {
            list.add(zJVar);
            ISU.put(pIU, list);
            if (list.size() <= 1) {
                zJVar.Ry(new LbE());
            }
        }
    }
}
