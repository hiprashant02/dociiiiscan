package com.bytedance.sdk.component.adexpress.dynamic.QlQ;

import com.bytedance.sdk.component.adexpress.dynamic.QlQ.tU;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class BOt {
    public static float Ry(float f10) {
        return (float) Math.ceil((f10 * 16.0f) / 16.0f);
    }

    public static List<tU.Ry> Ry(float f10, List<tU.Ry> list) {
        ArrayList<tU.Ry> arrayList = new ArrayList();
        for (tU.Ry ry : list) {
            arrayList.add((tU.Ry) ry.clone());
        }
        boolean z10 = true;
        int i10 = 0;
        int i11 = 0;
        for (tU.Ry ry2 : arrayList) {
            if (ry2.tU) {
                i10 = (int) (i10 + ry2.Ry);
            } else {
                i11 = (int) (i11 + ry2.Ry);
                z10 = false;
            }
        }
        if (!z10 || f10 <= i10) {
            float f11 = i10;
            int i12 = (f10 > f11 ? 1 : (f10 == f11 ? 0 : -1));
            float f12 = i12 < 0 ? f10 / f11 : 1.0f;
            int i13 = (f10 > f11 ? 1 : (f10 == f11 ? 0 : -1));
            float f13 = i13 > 0 ? (f10 - f11) / i11 : 0.0f;
            if (f13 > 1.0f) {
                ArrayList arrayList2 = new ArrayList();
                boolean z11 = false;
                for (tU.Ry ry3 : arrayList) {
                    if (!ry3.tU) {
                        float f14 = ry3.zJ;
                        if (f14 != 0.0f && ry3.Ry * f13 > f14) {
                            ry3.Ry = f14;
                            ry3.tU = true;
                            z11 = true;
                        }
                    }
                    arrayList2.add(ry3);
                }
                if (z11) {
                    return Ry(f10, arrayList2);
                }
            }
            int i14 = 0;
            for (tU.Ry ry4 : arrayList) {
                if (ry4.tU) {
                    ry4.Ry = Ry(ry4.Ry * f12);
                } else {
                    ry4.Ry = Ry(ry4.Ry * f13);
                }
                i14 = (int) (i14 + ry4.Ry);
            }
            float f15 = i14;
            if (f15 < f10) {
                float f16 = f10 - f15;
                for (int i15 = 0; i15 < arrayList.size() && f16 > 0.0f; i15 = (i15 + 1) % arrayList.size()) {
                    tU.Ry ry5 = (tU.Ry) arrayList.get(i15);
                    if ((i12 < 0 && ry5.tU) || (i13 > 0 && !ry5.tU)) {
                        ry5.Ry += 0.0625f;
                        f16 -= 0.0625f;
                    }
                }
            }
            return arrayList;
        }
        return arrayList;
    }
}
