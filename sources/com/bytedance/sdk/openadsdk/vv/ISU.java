package com.bytedance.sdk.openadsdk.vv;
/* loaded from: classes.dex */
public class ISU {
    private static Ry Ry;

    /* loaded from: classes.dex */
    public interface Ry {
        void Ry(String str, String str2, Throwable th2);
    }

    public static void Ry(Ry ry) {
        Ry = ry;
    }

    public static boolean Ry() {
        return Ry != null;
    }

    public static void Ry(String str, String str2, Throwable th2) {
        if (Ry == null) {
            return;
        }
        if (th2 == null) {
            th2 = new Throwable();
        }
        Ry.Ry(str, str2, th2);
    }
}
