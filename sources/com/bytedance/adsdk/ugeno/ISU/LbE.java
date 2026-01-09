package com.bytedance.adsdk.ugeno.ISU;

import android.content.Context;
import android.content.res.Resources;
/* loaded from: classes.dex */
public final class LbE {
    private static String Ry;
    private static Resources tU;
    private static Context zJ;

    public static void Ry(String str) {
        Ry = str;
    }

    private static String Ry(Context context) {
        if (Ry == null) {
            Ry = context.getPackageName();
        }
        return Ry;
    }

    private static int Ry(Context context, String str, String str2) {
        if (tU == null) {
            tU = context.getResources();
        }
        return tU.getIdentifier(str, str2, Ry(context));
    }

    public static int Ry(Context context, String str) {
        return Ry(context, str, "drawable");
    }
}
