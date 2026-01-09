package com.bytedance.adsdk.ugeno.LbE;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class KN {
    private static Map<String, zJ> Ry = new HashMap();

    public static void Ry(List<zJ> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        for (zJ zJVar : list) {
            if (zJVar != null) {
                Ry.put(zJVar.Ry(), zJVar);
            }
        }
    }

    public static zJ Ry(String str) {
        return Ry.get(str);
    }
}
