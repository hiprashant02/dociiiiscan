package com.bytedance.adsdk.ugeno.LbE.tU;

import com.bytedance.adsdk.ugeno.LbE.tU;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
/* loaded from: classes.dex */
public class tU extends Ry {
    private List<com.bytedance.adsdk.ugeno.LbE.Ry.LbE> jC;

    public tU(com.bytedance.adsdk.ugeno.tU.zJ zJVar, String str, tU.Ry ry) {
        super(zJVar, str, ry);
        this.jC = new CopyOnWriteArrayList();
    }

    @Override // com.bytedance.adsdk.ugeno.LbE.tU.Ry
    public void Ry() {
        com.bytedance.adsdk.ugeno.LbE.Ry.zJ Ry;
        Map<String, String> map = this.KN;
        if (map != null && map.size() > 0) {
            String str = this.KN.get("name");
            com.bytedance.adsdk.ugeno.LbE.Ry.Ry NpP = this.zJ.NpP();
            if (NpP != null && (Ry = NpP.Ry(str)) != null) {
                Ry.Ry(str);
            }
        }
    }
}
