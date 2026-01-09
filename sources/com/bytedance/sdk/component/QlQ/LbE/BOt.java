package com.bytedance.sdk.component.QlQ.LbE;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.QlQ.ACI;
import java.util.Collection;
import java.util.Iterator;
/* loaded from: classes.dex */
public class BOt extends Ry {
    private Bitmap tU(com.bytedance.sdk.component.QlQ.zJ.zJ zJVar) {
        Collection<ACI> Ry = zJVar.vv().Ry();
        Bitmap bitmap = null;
        if (Ry == null) {
            return null;
        }
        Iterator<ACI> it2 = Ry.iterator();
        while (it2.hasNext() && (bitmap = it2.next().Ry(zJVar.QlQ())) == null) {
        }
        return bitmap;
    }

    private Bitmap zJ(com.bytedance.sdk.component.QlQ.zJ.zJ zJVar) {
        return zJVar.vv().Ry(zJVar.ri()).Ry(zJVar.QlQ());
    }

    @Override // com.bytedance.sdk.component.QlQ.LbE.QM
    public String Ry() {
        return "memory_cache";
    }

    @Override // com.bytedance.sdk.component.QlQ.LbE.QM
    public void Ry(com.bytedance.sdk.component.QlQ.zJ.zJ zJVar) {
        Bitmap tU;
        int AC = zJVar.AC();
        if (AC != 2 && AC != 1) {
            tU = null;
        } else if (!zJVar.eJ() && !zJVar.ri().KN()) {
            tU = zJ(zJVar);
        } else {
            tU = tU(zJVar);
        }
        if (tU == null) {
            zJVar.Ry(new AC());
        } else {
            zJVar.Ry(new yN(tU, null, false));
        }
    }
}
