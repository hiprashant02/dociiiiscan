package com.bytedance.sdk.openadsdk.multipro.LbE;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.sdk.component.tU;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.QM;
/* loaded from: classes.dex */
public class LbE {
    private static boolean Ry() {
        return FtF.Ry() == null;
    }

    private static String tU(String str) {
        return TextUtils.isEmpty(str) ? "tt_sp" : str;
    }

    public static void Ry(String str, String str2, Boolean bool) {
        if (Ry()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
            Ry.Ry(tU(str), str2, bool);
        } else {
            Ry(tU(str), str2, bool);
        }
    }

    public static String tU(String str, String str2, String str3) {
        if (Ry()) {
            return str3;
        }
        if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
            return Ry.tU(tU(str), str2, str3);
        }
        return Ry.Ry(FtF.Ry(), tU(str), str2, str3);
    }

    public static void Ry(String str, String str2, Long l10) {
        if (Ry()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
            Ry.Ry(tU(str), str2, l10);
        } else {
            Ry(tU(str), str2, l10);
        }
    }

    public static void Ry(String str, String str2, String str3) {
        if (Ry()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
            Ry.Ry(tU(str), str2, str3);
        } else {
            Ry(tU(str), str2, str3);
        }
    }

    public static void Ry(String str, String str2, Integer num) {
        if (Ry()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
            Ry.Ry(tU(str), str2, num);
        } else {
            Ry(tU(str), str2, num);
        }
    }

    public static int Ry(String str, String str2, int i10) {
        if (Ry()) {
            return i10;
        }
        if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
            return Ry.Ry(tU(str), str2, i10);
        }
        return Ry.Ry(FtF.Ry(), tU(str), str2, i10);
    }

    public static boolean Ry(String str, String str2, boolean z10) {
        if (Ry()) {
            return z10;
        }
        if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
            return Ry.Ry(tU(str), str2, z10);
        }
        return Ry.Ry(FtF.Ry(), tU(str), str2, z10);
    }

    public static long Ry(String str, String str2, long j10) {
        if (Ry()) {
            return j10;
        }
        if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
            return Ry.Ry(tU(str), str2, j10);
        }
        return Ry.Ry(FtF.Ry(), tU(str), str2, j10);
    }

    public static void Ry(String str, String str2) {
        if (Ry()) {
            return;
        }
        try {
            if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
                Ry.tU(tU(str), str2);
            } else {
                tU.tU(FtF.Ry(), tU(str), str2);
            }
        } catch (Throwable unused) {
        }
    }

    public static void Ry(String str) {
        if (Ry()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
            Ry.Ry(tU(str));
        } else {
            tU.tU(FtF.Ry(), tU(str));
        }
    }

    private static <T> void Ry(String str, String str2, T t10) {
        String Ry = Ry.Ry(str, str2);
        if (QM.ISU(Ry)) {
            tU.zJ tU = com.bytedance.sdk.component.tU.Ry(FtF.Ry(), tU(Ry)).tU();
            tU.Ry(tU, str2, (Object) t10);
            tU.apply();
            return;
        }
        SharedPreferences Ry2 = tU.Ry(FtF.Ry(), tU(Ry));
        if (Ry2 == null) {
            return;
        }
        SharedPreferences.Editor edit = Ry2.edit();
        tU.Ry(edit, str2, t10);
        edit.apply();
    }
}
