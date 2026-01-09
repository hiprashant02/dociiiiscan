package com.bytedance.sdk.component.utils;

import android.text.TextUtils;
import android.util.Log;
import com.ironsource.b9;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
/* loaded from: classes.dex */
public class AC {
    private static String LbE = "";
    private static boolean Ry = false;
    private static int tU = 4;
    private static com.bytedance.sdk.component.Ry zJ;

    public static boolean LbE() {
        return Ry;
    }

    public static void Ry(String str) {
        LbE = str;
    }

    public static void tU() {
        Ry = true;
        Ry(3);
    }

    public static void zJ() {
        Ry = false;
        Ry(7);
    }

    public static void Ry(int i10) {
        tU = i10;
    }

    public static boolean Ry() {
        return tU <= 3;
    }

    public static void tU(String str) {
        if (Ry) {
            Ry("Logger", str);
        }
    }

    public static String zJ(String str) {
        if (TextUtils.isEmpty(LbE)) {
            return str;
        }
        return Ry(b9.i.f23666d + LbE + "]-[" + str + b9.i.f23668e);
    }

    public static void Ry(String str, String str2) {
        if (zJ != null) {
            zJ(str);
        }
        if (Ry && str2 != null && tU <= 6) {
            Log.e(zJ(str), str2);
        }
    }

    public static String tU(String str, String str2) {
        if (TextUtils.isEmpty(LbE)) {
            return str;
        }
        return Ry(str2 + "]-[" + str);
    }

    public static void Ry(String str, String str2, String str3, Throwable th2) {
        if (Ry) {
            Ry(tU(str, str2), str3, th2);
        }
    }

    public static void Ry(String str, String str2, Throwable th2) {
        if (zJ != null) {
            zJ(str);
        }
        if (Ry) {
            if (!(str2 == null && th2 == null) && tU <= 6) {
                Log.e(zJ(str), str2, th2);
            }
        }
    }

    public static void Ry(String str, Object... objArr) {
        if (zJ != null) {
            zJ(str);
            Ry(objArr);
        }
        if (Ry && objArr != null && tU <= 6) {
            Log.e(zJ(str), Ry(objArr));
        }
    }

    private static String Ry(Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (Object obj : objArr) {
            if (obj != null) {
                sb2.append(obj.toString());
            } else {
                sb2.append(" null ");
            }
            sb2.append(TokenAuthenticationScheme.SCHEME_DELIMITER);
        }
        return sb2.toString();
    }
}
