package com.bytedance.sdk.component.KN.Ry;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class tU {
    private static volatile List<Object> Ry = new ArrayList();

    public static void LbE() {
        LbE.Ry.tU();
    }

    public static void QlQ() {
        LbE lbE = LbE.Ry;
    }

    public static void Ry(Ry ry, Context context) {
        LbE.Ry.Ry(ry, context);
    }

    public static boolean tU() {
        if (jC.ISU().pjf() != null && jC.ISU().KN() != null) {
            return false;
        }
        return true;
    }

    public static void zJ() {
        Ry(false);
        LbE.Ry.Ry();
    }

    public static void Ry(boolean z10) {
        LbE.Ry.Ry(z10);
    }

    public static List<Object> Ry() {
        return Ry;
    }

    public static void Ry(String str, boolean z10) {
        LbE.Ry.Ry(str, z10);
    }

    public static void Ry(String str, List<String> list, boolean z10, int i10, String str2) {
        Ry(str, list, z10, null, i10, str2);
    }

    public static void Ry(String str, List<String> list, boolean z10, Map<String, String> map, int i10, String str2) {
        LbE.Ry.Ry(str, list, z10, map, i10, str2);
    }

    public static void Ry(com.bytedance.sdk.component.KN.Ry.LbE.Ry ry) {
        LbE.Ry.Ry(ry);
    }
}
