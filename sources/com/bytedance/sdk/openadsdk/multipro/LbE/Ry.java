package com.bytedance.sdk.openadsdk.multipro.LbE;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.KN.Ry.KN;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.QM;
import java.util.HashSet;
/* loaded from: classes.dex */
public class Ry {
    public static HashSet<String> Ry = new HashSet<String>() { // from class: com.bytedance.sdk.openadsdk.multipro.LbE.Ry.1
        {
            add("app_id");
            add("global_coppa");
            add("tt_gdpr");
            add("global_ccpa");
            add("keywords");
            add("extra_data");
            add("sdk_app_sha1");
            add("uuid");
            add("android_system_ua");
            add("sdk_local_web_ua");
            add("sdk_local_rom_info");
        }
    };

    private static String LbE() {
        return com.bytedance.sdk.openadsdk.multipro.LbE.tU + "/t_sp/";
    }

    public static boolean Ry() {
        if (FtF.Ry() == null) {
            AC.tU("The context of SPHelper is null, please initialize sdk in main process");
            return false;
        }
        return true;
    }

    private static KN tU() {
        try {
            if (Ry()) {
                return com.bytedance.sdk.openadsdk.multipro.Ry.Ry.Ry(FtF.Ry());
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Context zJ() {
        return FtF.Ry();
    }

    public static synchronized void Ry(String str, String str2, Boolean bool) {
        synchronized (Ry.class) {
            if (Ry()) {
                try {
                    if (!com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
                        tU.Ry(zJ(), str, str2, bool);
                        return;
                    }
                    KN tU = tU();
                    if (tU != null) {
                        Uri parse = Uri.parse(LbE() + "boolean/" + str2 + tU(str));
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("value", bool);
                        tU.Ry(parse, contentValues, null, null);
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    private static String tU(String str) {
        return TextUtils.isEmpty(str) ? "" : "?sp_file_name=".concat(String.valueOf(str));
    }

    public static String tU(String str, String str2, String str3) {
        if (Ry()) {
            if (!com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
                return Ry(zJ(), str, str2, str3);
            }
            KN tU = tU();
            if (tU != null) {
                String Ry2 = tU.Ry(Uri.parse(LbE() + "string/" + str2 + tU(str)));
                if (Ry2 != null && !Ry2.equals("null")) {
                    return Ry2;
                }
            }
            return str3;
        }
        return str3;
    }

    public static void tU(String str, String str2) {
        if (Ry()) {
            try {
                if (!com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
                    tU.tU(zJ(), str, str2);
                    return;
                }
                KN tU = tU();
                if (tU != null) {
                    tU.Ry(Uri.parse(LbE() + "long/" + str2 + tU(str)), null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized void Ry(String str, String str2, String str3) {
        synchronized (Ry.class) {
            if (Ry()) {
                try {
                    if (!com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
                        tU.Ry(zJ(), str, str2, str3);
                        return;
                    }
                    KN tU = tU();
                    if (tU != null) {
                        Uri parse = Uri.parse(LbE() + "string/" + str2 + tU(str));
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("value", str3);
                        tU.Ry(parse, contentValues, null, null);
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static synchronized void Ry(String str, String str2, Integer num) {
        synchronized (Ry.class) {
            if (Ry()) {
                try {
                    if (!com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
                        tU.Ry(zJ(), str, str2, num);
                        return;
                    }
                    KN tU = tU();
                    if (tU != null) {
                        Uri parse = Uri.parse(LbE() + "int/" + str2 + tU(str));
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("value", num);
                        tU.Ry(parse, contentValues, null, null);
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static synchronized void Ry(String str, String str2, Long l10) {
        synchronized (Ry.class) {
            if (Ry()) {
                try {
                    if (!com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
                        tU.Ry(zJ(), str, str2, l10);
                        return;
                    }
                    KN tU = tU();
                    if (tU != null) {
                        Uri parse = Uri.parse(LbE() + "long/" + str2 + tU(str));
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("value", l10);
                        tU.Ry(parse, contentValues, null, null);
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static synchronized void Ry(String str, String str2, Float f10) {
        synchronized (Ry.class) {
            if (Ry()) {
                try {
                    if (!com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
                        tU.Ry(zJ(), str, str2, f10);
                        return;
                    }
                    KN tU = tU();
                    if (tU != null) {
                        Uri parse = Uri.parse(LbE() + "float/" + str2 + tU(str));
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("value", f10);
                        tU.Ry(parse, contentValues, null, null);
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static String Ry(Context context, String str, String str2, String str3) {
        String Ry2 = Ry(str, str2);
        if (QM.ISU(Ry2)) {
            return com.bytedance.sdk.component.tU.Ry(context, Ry2).Ry(str2, str3);
        }
        SharedPreferences Ry3 = tU.Ry(context, Ry2);
        return Ry3 == null ? str3 : Ry3.getString(str2, str3);
    }

    public static String Ry(String str, String str2) {
        return Ry.contains(str2) ? "pag_sp_bad_par" : str;
    }

    public static int Ry(String str, String str2, int i10) {
        if (Ry()) {
            if (!com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
                return Ry(zJ(), str, str2, i10);
            }
            KN tU = tU();
            if (tU != null) {
                String Ry2 = tU.Ry(Uri.parse(LbE() + "int/" + str2 + tU(str)));
                if (Ry2 != null && !Ry2.equals("null")) {
                    return Integer.parseInt(Ry2);
                }
            }
            return i10;
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static int Ry(Context context, String str, String str2, int i10) {
        String Ry2 = Ry(str, str2);
        if (QM.ISU(Ry2)) {
            return com.bytedance.sdk.component.tU.Ry(context, Ry2).Ry(str2, i10);
        }
        SharedPreferences Ry3 = tU.Ry(context, Ry2);
        return Ry3 == null ? i10 : Ry3.getInt(str2, i10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static float Ry(Context context, String str, String str2, float f10) {
        String Ry2 = Ry(str, str2);
        if (QM.ISU(Ry2)) {
            return com.bytedance.sdk.component.tU.Ry(context, Ry2).Ry(str2, f10);
        }
        SharedPreferences Ry3 = tU.Ry(context, Ry2);
        return Ry3 == null ? f10 : Ry3.getFloat(str2, f10);
    }

    public static boolean Ry(String str, String str2, boolean z10) {
        if (Ry()) {
            if (!com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
                return Ry(zJ(), str, str2, z10);
            }
            KN tU = tU();
            if (tU != null) {
                String Ry2 = tU.Ry(Uri.parse(LbE() + "boolean/" + str2 + tU(str)));
                if (Ry2 != null && !Ry2.equals("null")) {
                    return Boolean.parseBoolean(Ry2);
                }
            }
            return z10;
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static boolean Ry(Context context, String str, String str2, boolean z10) {
        String Ry2 = Ry(str, str2);
        if (QM.ISU(Ry2)) {
            return com.bytedance.sdk.component.tU.Ry(context, Ry2).Ry(str2, z10);
        }
        SharedPreferences Ry3 = tU.Ry(context, Ry2);
        return Ry3 == null ? z10 : Ry3.getBoolean(str2, z10);
    }

    public static long Ry(String str, String str2, long j10) {
        if (Ry()) {
            if (!com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
                return Ry(zJ(), str, str2, j10);
            }
            KN tU = tU();
            if (tU != null) {
                String Ry2 = tU.Ry(Uri.parse(LbE() + "long/" + str2 + tU(str)));
                if (Ry2 != null && !Ry2.equals("null")) {
                    return Long.parseLong(Ry2);
                }
            }
            return j10;
        }
        return j10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static long Ry(Context context, String str, String str2, long j10) {
        String Ry2 = Ry(str, str2);
        if (QM.ISU(Ry2)) {
            return com.bytedance.sdk.component.tU.Ry(context, Ry2).Ry(str2, j10);
        }
        SharedPreferences Ry3 = tU.Ry(context, Ry2);
        return Ry3 == null ? j10 : Ry3.getLong(str2, j10);
    }

    public static void Ry(String str) {
        if (Ry()) {
            try {
                if (!com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
                    tU.tU(zJ(), str);
                    return;
                }
                KN tU = tU();
                if (tU != null) {
                    tU.Ry(Uri.parse(LbE() + "clean" + tU(str)), null, null);
                }
            } catch (Throwable unused) {
            }
        }
    }
}
