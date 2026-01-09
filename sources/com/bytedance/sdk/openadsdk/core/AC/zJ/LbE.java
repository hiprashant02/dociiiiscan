package com.bytedance.sdk.openadsdk.core.AC.zJ;

import java.util.Arrays;
import java.util.List;
/* loaded from: classes.dex */
public class LbE {
    public static final List<String> Ry = Arrays.asList("video/mp4", "video/3gpp");

    public static double Ry(int i10, double d10, int i11, int i12, int i13, String str) {
        double Ry2 = Ry(i10, d10, i11, i12);
        return Ry(str) * (1.0d / ((Ry2 + 1.0d) + Ry(i13)));
    }

    private static double Ry(int i10, double d10, int i11, int i12) {
        return (d10 > 0.0d ? Math.abs(d10 - (i12 > 0 ? i11 / i12 : 0.0d)) : 0.0d) + (i10 > 0 ? Math.abs((i10 - i11) / i10) : 0.0d);
    }

    private static double Ry(int i10) {
        int max = Math.max(i10, 0);
        if (700 > max || max > 1500) {
            return Math.min(Math.abs(700 - max) / 700.0f, Math.abs(1500 - max) / 1500.0f);
        }
        return 0.0d;
    }

    private static double Ry(String str) {
        char c10;
        if (str == null) {
            str = "";
        }
        int hashCode = str.hashCode();
        if (hashCode != -1664118616) {
            if (hashCode == 1331848029 && str.equals("video/mp4")) {
                c10 = 0;
            }
            c10 = 65535;
        } else {
            if (str.equals("video/3gpp")) {
                c10 = 1;
            }
            c10 = 65535;
        }
        return c10 != 0 ? 1.0d : 1.5d;
    }
}
