package com.bytedance.adsdk.ugeno.LbE.tU;

import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.LbE.tU;
import java.util.Map;
/* loaded from: classes.dex */
public class LbE extends Ry {
    public LbE(com.bytedance.adsdk.ugeno.tU.zJ zJVar, String str, tU.Ry ry) {
        super(zJVar, str, ry);
    }

    @Override // com.bytedance.adsdk.ugeno.LbE.tU.Ry
    public void Ry() {
        Map<String, String> map = this.KN;
        if (map == null || map.size() <= 0) {
            return;
        }
        String str = this.KN.get("id");
        if (TextUtils.isEmpty(str)) {
            Ry(this.zJ);
            return;
        }
        com.bytedance.adsdk.ugeno.tU.zJ zJVar = this.zJ;
        com.bytedance.adsdk.ugeno.tU.zJ tU = zJVar.tU(zJVar);
        if (tU == null) {
            return;
        }
        Ry(tU.zJ(str));
    }

    private void Ry(com.bytedance.adsdk.ugeno.tU.zJ zJVar) {
        if (zJVar == null) {
            return;
        }
        for (String str : this.KN.keySet()) {
            if (!TextUtils.isEmpty(str) && !TextUtils.equals(str, "id")) {
                zJVar.Ry(str, this.KN.get(str));
            }
        }
        zJVar.utO();
        zJVar.tU();
    }
}
