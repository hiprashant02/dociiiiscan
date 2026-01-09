package com.bytedance.sdk.openadsdk.pIU.Ry;

import com.bytedance.sdk.openadsdk.core.model.vv;
/* loaded from: classes.dex */
public class zJ {
    public static boolean Ry = false;
    public static int tU = 6;
    public static String zJ = "engaged_view";

    public static void Ry(vv vvVar) {
        tU zJ2 = zJ(vvVar);
        if (zJ2 == null) {
            return;
        }
        zJ2.Ry();
    }

    public static void tU(vv vvVar) {
        tU zJ2 = zJ(vvVar);
        if (zJ2 == null) {
            return;
        }
        zJ2.tU();
    }

    private static tU zJ(vv vvVar) {
        if (vvVar != null && vvVar.rbi()) {
            return vvVar.AA();
        }
        return null;
    }

    public static void Ry(vv vvVar, int i10) {
        tU zJ2 = zJ(vvVar);
        if (zJ2 == null || zJ2.zJ()) {
            return;
        }
        zJ2.Ry(i10);
    }

    public static void Ry(vv vvVar, boolean z10) {
        tU zJ2 = zJ(vvVar);
        if (zJ2 == null || zJ2.zJ()) {
            return;
        }
        zJ2.Ry(z10);
        zJ2.Ry(z10 ? 4 : 8);
    }
}
