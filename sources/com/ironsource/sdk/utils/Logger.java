package com.ironsource.sdk.utils;

import android.text.TextUtils;
import android.util.Log;
import com.ironsource.fh;
/* loaded from: classes4.dex */
public class Logger {

    /* renamed from: a  reason: collision with root package name */
    private static boolean f27562a;

    public static void d(String str, String str2) {
        if (f27562a) {
            Log.d(str, str2);
        }
    }

    public static void e(String str, String str2) {
        if (f27562a) {
            Log.e(str, str2);
        }
    }

    public static void enableLogging(int i10) {
        boolean z10;
        if (fh.d.MODE_0.a() != i10) {
            z10 = true;
        } else {
            z10 = false;
        }
        f27562a = z10;
    }

    public static void i(String str, String str2) {
        if (f27562a) {
            Log.i(str, str2);
        }
    }

    public static void v(String str, String str2) {
        if (f27562a) {
            Log.v(str, str2);
        }
    }

    public static void w(String str, String str2) {
        if (f27562a) {
            Log.w(str, str2);
        }
    }

    public static void d(String str, String str2, Throwable th2) {
        if (f27562a) {
            Log.d(str, str2, th2);
        }
    }

    public static void e(String str, String str2, Throwable th2) {
        if (f27562a) {
            Log.e(str, str2, th2);
        }
    }

    public static void i(String str, String str2, Throwable th2) {
        if (!f27562a || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.i(str, str2, th2);
    }

    public static void v(String str, String str2, Throwable th2) {
        if (f27562a) {
            Log.v(str, str2, th2);
        }
    }

    public static void w(String str, String str2, Throwable th2) {
        if (f27562a) {
            Log.w(str, str2, th2);
        }
    }
}
