package com.bytedance.adsdk.tU;

import android.util.Pair;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public class ACI {
    private boolean Ry = false;
    private final Set<Object> tU = new Ry();
    private final Map<String, com.bytedance.adsdk.tU.KN.LbE> zJ = new HashMap();
    private final Comparator<Pair<String, Float>> LbE = new Comparator<Pair<String, Float>>() { // from class: com.bytedance.adsdk.tU.ACI.1
        @Override // java.util.Comparator
        /* renamed from: Ry */
        public int compare(Pair<String, Float> pair, Pair<String, Float> pair2) {
            float floatValue = ((Float) pair.second).floatValue();
            float floatValue2 = ((Float) pair2.second).floatValue();
            if (floatValue2 > floatValue) {
                return 1;
            }
            if (floatValue > floatValue2) {
                return -1;
            }
            return 0;
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Ry(boolean z10) {
        this.Ry = z10;
    }

    public void Ry(String str, float f10) {
        if (this.Ry) {
            com.bytedance.adsdk.tU.KN.LbE lbE = this.zJ.get(str);
            if (lbE == null) {
                lbE = new com.bytedance.adsdk.tU.KN.LbE();
                this.zJ.put(str, lbE);
            }
            lbE.Ry(f10);
            if (str.equals("__container")) {
                Iterator<Object> it2 = this.tU.iterator();
                while (it2.hasNext()) {
                    it2.next();
                }
            }
        }
    }
}
