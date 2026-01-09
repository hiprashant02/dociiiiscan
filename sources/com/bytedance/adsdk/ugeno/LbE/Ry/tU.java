package com.bytedance.adsdk.ugeno.LbE.Ry;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
/* loaded from: classes.dex */
public class tU implements zJ {
    private List<LbE> Ry = new CopyOnWriteArrayList();

    @Override // com.bytedance.adsdk.ugeno.LbE.Ry.zJ
    public void Ry(LbE lbE) {
        this.Ry.add(lbE);
    }

    @Override // com.bytedance.adsdk.ugeno.LbE.Ry.zJ
    public void Ry(String str) {
        if (this.Ry.isEmpty()) {
            return;
        }
        for (LbE lbE : this.Ry) {
            lbE.Ry(str);
        }
    }
}
