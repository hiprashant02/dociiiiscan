package com.bytedance.sdk.component.adexpress.LbE;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.bytedance.sdk.component.utils.vv;
import java.lang.reflect.Method;
import java.util.Locale;
/* loaded from: classes.dex */
public class jC {
    private static boolean Ry;

    private static float LbE(Context context) {
        try {
            if (Ry) {
                Class<?> loadClass = context.getClassLoader().loadClass("android.util.DisplayMetrics");
                Method declaredMethod = loadClass.getDeclaredMethod("getDeviceDensity", new Class[0]);
                declaredMethod.setAccessible(true);
                return ((Integer) declaredMethod.invoke(loadClass, new Object[0])).intValue() / 160.0f;
            }
        } catch (Exception unused) {
        }
        return context.getResources().getDisplayMetrics().density;
    }

    public static int Ry(float f10, float f11, float f12, float f13) {
        return (((int) ((f10 * 255.0f) + 0.5f)) << 24) | (((int) ((f11 * 255.0f) + 0.5f)) << 16) | (((int) ((f12 * 255.0f) + 0.5f)) << 8) | ((int) ((f13 * 255.0f) + 0.5f));
    }

    public static int tU(Context context, float f10) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().zJ().tU();
        }
        float LbE = LbE(context);
        if (LbE <= 0.0f) {
            LbE = 1.0f;
        }
        return (int) ((f10 / LbE) + 0.5f);
    }

    public static float zJ(Context context, float f10) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().zJ().tU();
        }
        return f10 * LbE(context);
    }

    public static float Ry(Context context, float f10) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().zJ().tU();
        }
        return (f10 * LbE(context)) + 0.5f;
    }

    public static int tU(Context context) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().zJ().tU();
        }
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    public static String zJ(Context context) {
        String str;
        try {
            Locale locale = vv.tU(context).getConfiguration().getLocales().get(0);
            str = locale.getLanguage();
            try {
                if (locale.getCountry().equals("TW")) {
                    str = "zhHant";
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            str = "";
        }
        return Ry(str);
    }

    public static int Ry(Context context) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().zJ().tU();
        }
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    private static String Ry(String str) {
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case 3121:
                if (str.equals("ar")) {
                    c10 = 0;
                    break;
                }
                break;
            case 3383:
                if (str.equals("ja")) {
                    c10 = 1;
                    break;
                }
                break;
            case 3428:
                if (str.equals("ko")) {
                    c10 = 2;
                    break;
                }
                break;
            case 3494:
                if (str.equals("ms")) {
                    c10 = 3;
                    break;
                }
                break;
            case 3886:
                if (str.equals("zh")) {
                    c10 = 4;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return "aa";
            case 1:
                return "japan";
            case 2:
                return "korea";
            case 3:
                return "my";
            case 4:
                return "cn";
            default:
                return str;
        }
    }
}
