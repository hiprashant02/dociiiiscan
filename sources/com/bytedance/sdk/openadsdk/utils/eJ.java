package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import android.util.Log;
import com.ironsource.b9;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
/* loaded from: classes.dex */
public class eJ {
    private static boolean Ry = false;

    public static void Ry() {
        Ry = true;
    }

    public static void tU() {
        Ry = false;
    }

    private static String zJ(String str, String str2) {
        if (TextUtils.isEmpty("PangleSDK-6509")) {
            return str;
        }
        return Ry(str2 + "]-[" + str);
    }

    public static void Ry(String str, String str2, Object... objArr) {
        Ry(zJ(str, str2), objArr);
    }

    public static void tU(String str, String str2, Object... objArr) {
        tU(zJ(str, str2), objArr);
    }

    public static void Ry(String str, String str2) {
        if (Ry && str2 != null) {
            Log.d(Ry(str), str2);
        }
    }

    public static void tU(String str, String str2) {
        if (Ry && str2 != null) {
            Log.e(Ry(str), str2);
        }
    }

    public static void Ry(String str, Object... objArr) {
        if (Ry && objArr != null) {
            Log.d(Ry(str), Ry(objArr));
        }
    }

    public static void tU(String str, Object... objArr) {
        if (Ry && objArr != null) {
            Log.e(Ry(str), Ry(objArr));
        }
    }

    private static String Ry(String str) {
        if (TextUtils.isEmpty("PangleSDK-6509")) {
            return str;
        }
        return Ry("[PangleSDK-6509]-[" + str + b9.i.f23668e);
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
