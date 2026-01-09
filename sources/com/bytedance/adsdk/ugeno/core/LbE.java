package com.bytedance.adsdk.ugeno.core;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class LbE {
    private static Map<String, tU> Ry = new HashMap();

    public static void Ry(List<tU> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        for (tU tUVar : list) {
            if (tUVar != null) {
                Ry.put(tUVar.Ry(), tUVar);
            }
        }
    }

    public static tU Ry(String str) {
        return Ry.get(str);
    }
}
