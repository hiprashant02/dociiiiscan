package com.bytedance.sdk.openadsdk.pIU.tU;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.pIU;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.utils.xD;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
/* loaded from: classes.dex */
public class QlQ {
    private static final Map<Integer, tU> Ry = new ConcurrentHashMap();

    /* loaded from: classes.dex */
    public static class Ry {
        public int Ry;
        public int tU = -1;

        public Ry(int i10) {
            this.Ry = i10;
        }
    }

    public static void Ry(View view, vv vvVar, Ry ry) {
        if (view == null || vvVar == null || vvVar.wz()) {
            return;
        }
        boolean zJ = zJ(vvVar);
        if (pIU.tU(vvVar) && ry != null) {
            ry.Ry = -1;
        }
        Ry(Ry(view, vvVar, zJ, ry));
    }

    public static void tU(Integer num) {
        Ry.remove(num);
    }

    private static boolean zJ(vv vvVar) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        if (vvVar == null) {
            return false;
        }
        String Ry2 = xD.Ry(vvVar);
        if (!"open_ad".equals(Ry2) && !"fullscreen_interstitial_ad".equals(Ry2) && !"rewarded_video".equals(Ry2)) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10 && !pIU.tU(vvVar)) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11 && vvVar.ACI() != 5) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (z12 && vvVar.ACI() != 33) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (!z13 || !vv.QlQ(vvVar) || vvVar.Jl() == null) {
            return false;
        }
        return true;
    }

    public static Integer tU(vv vvVar) {
        return Integer.valueOf((vvVar.Vr() + vvVar.FKK()).hashCode());
    }

    private static tU Ry(View view, vv vvVar, boolean z10, Ry ry) {
        if (view == null || vvVar == null || vvVar.FKK() == null) {
            return null;
        }
        Integer tU = tU(vvVar);
        Map<Integer, tU> map = Ry;
        if (map.containsKey(tU)) {
            tU tUVar = map.get(tU);
            if (tUVar != null) {
                tUVar.Ry(view);
            }
            return tUVar;
        }
        tU Ry2 = tU.Ry(z10, tU, view, vvVar, ry);
        map.put(tU, Ry2);
        return Ry2;
    }

    private static void Ry(tU tUVar) {
        if (tUVar == null) {
            return;
        }
        tUVar.Ry();
    }

    public static void Ry(vv vvVar, int i10) {
        if (vvVar == null || vvVar.FKK() == null) {
            return;
        }
        Ry(Ry.get(tU(vvVar)), i10);
    }

    public static void Ry(tU tUVar, int i10) {
        if (tUVar == null) {
            return;
        }
        tUVar.Ry(i10);
    }

    public static void Ry(vv vvVar) {
        if (vvVar == null || vvVar.FKK() == null) {
            return;
        }
        Integer tU = tU(vvVar);
        Map<Integer, tU> map = Ry;
        tU tUVar = map.get(tU);
        if (tUVar != null) {
            tUVar.BOt();
        }
        tU(tU);
        if (map.size() <= 0) {
            ISU.Ry();
        }
    }

    public static tU Ry(Integer num) {
        return Ry.get(num);
    }
}
