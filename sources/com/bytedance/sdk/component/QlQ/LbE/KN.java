package com.bytedance.sdk.component.QlQ.LbE;

import java.util.Collection;
/* loaded from: classes.dex */
public class KN extends Ry {
    private byte[] tU(com.bytedance.sdk.component.QlQ.zJ.zJ zJVar, String str) {
        com.bytedance.sdk.component.QlQ.zJ zJ = zJVar.vv().zJ(zJVar.ri());
        if (zJ == null) {
            return null;
        }
        return zJ.Ry((com.bytedance.sdk.component.QlQ.zJ) str);
    }

    @Override // com.bytedance.sdk.component.QlQ.LbE.QM
    public String Ry() {
        return "disk_cache";
    }

    @Override // com.bytedance.sdk.component.QlQ.LbE.QM
    public void Ry(com.bytedance.sdk.component.QlQ.zJ.zJ zJVar) {
        byte[] Ry;
        String BOt = zJVar.BOt();
        if (!zJVar.eJ() && !zJVar.ri().KN()) {
            Ry = tU(zJVar, BOt);
        } else {
            Ry = Ry(zJVar, BOt);
        }
        if (Ry == null) {
            zJVar.Ry(new jOT());
            return;
        }
        zJVar.Ry(new tU(Ry, null));
        zJVar.vv().tU(zJVar.ri()).Ry(BOt, Ry);
    }

    private byte[] Ry(com.bytedance.sdk.component.QlQ.zJ.zJ zJVar, String str) {
        zJVar.vv().zJ(zJVar.ri());
        Collection<com.bytedance.sdk.component.QlQ.zJ> zJ = zJVar.vv().zJ();
        if (zJ == null) {
            return null;
        }
        for (com.bytedance.sdk.component.QlQ.zJ zJVar2 : zJ) {
            byte[] Ry = zJVar2.Ry((com.bytedance.sdk.component.QlQ.zJ) str);
            if (Ry != null) {
                return Ry;
            }
        }
        return null;
    }
}
