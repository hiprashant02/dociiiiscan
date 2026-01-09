package com.bytedance.adsdk.ugeno;

import android.content.Context;
import com.bytedance.adsdk.ugeno.LbE.KN;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class LbE {
    private static volatile LbE Ry;
    private com.bytedance.adsdk.ugeno.core.tU.zJ KN;
    private Ry LbE;
    private com.bytedance.adsdk.ugeno.zJ.Ry QlQ;
    private List<com.bytedance.adsdk.ugeno.core.tU> tU;
    private com.bytedance.adsdk.ugeno.core.zJ zJ;

    private LbE() {
    }

    private void QlQ() {
        ArrayList arrayList = new ArrayList();
        this.tU = arrayList;
        com.bytedance.adsdk.ugeno.core.zJ zJVar = this.zJ;
        if (zJVar != null) {
            arrayList.addAll(zJVar.Ry());
        }
        com.bytedance.adsdk.ugeno.core.LbE.Ry(this.tU);
    }

    public static LbE Ry() {
        if (Ry == null) {
            synchronized (LbE.class) {
                if (Ry == null) {
                    Ry = new LbE();
                }
            }
        }
        return Ry;
    }

    public com.bytedance.adsdk.ugeno.core.tU.zJ LbE() {
        return this.KN;
    }

    public Ry tU() {
        return this.LbE;
    }

    public com.bytedance.adsdk.ugeno.zJ.Ry zJ() {
        return this.QlQ;
    }

    public void Ry(Context context, com.bytedance.adsdk.ugeno.core.zJ zJVar, Ry ry) {
        this.zJ = zJVar;
        this.LbE = ry;
        QlQ();
    }

    public void Ry(com.bytedance.adsdk.ugeno.zJ.Ry ry) {
        this.QlQ = ry;
    }

    public void Ry(com.bytedance.adsdk.ugeno.LbE.LbE lbE) {
        ArrayList arrayList = new ArrayList(new com.bytedance.adsdk.ugeno.LbE.Ry().Ry());
        if (lbE != null) {
            arrayList.addAll(lbE.Ry());
        }
        KN.Ry(arrayList);
    }
}
