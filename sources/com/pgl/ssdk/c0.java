package com.pgl.ssdk;

import android.content.Context;
import android.graphics.Point;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
/* loaded from: classes3.dex */
public class c0 {

    /* renamed from: a  reason: collision with root package name */
    public static int f40461a;

    /* renamed from: b  reason: collision with root package name */
    public static int f40462b;

    /* renamed from: c  reason: collision with root package name */
    public static int f40463c;

    /* renamed from: d  reason: collision with root package name */
    private static int f40464d;

    /* renamed from: e  reason: collision with root package name */
    private static int f40465e;

    /* renamed from: f  reason: collision with root package name */
    private static int f40466f;

    private static void a(Context context) {
        if (context == null) {
            return;
        }
        try {
            new DisplayMetrics();
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            f40464d = (int) displayMetrics.density;
            f40463c = displayMetrics.densityDpi;
        } catch (Throwable unused) {
        }
    }

    private static void b(Context context) {
        try {
            new DisplayMetrics();
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            f40465e = (int) displayMetrics.xdpi;
            f40466f = (int) displayMetrics.ydpi;
        } catch (Throwable unused) {
        }
    }

    private static void c(Context context) {
        try {
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            f40461a = point.x;
            f40462b = point.y;
        } catch (Throwable unused) {
        }
    }

    public static String d(Context context) {
        int i10 = -1;
        if (context != null) {
            try {
                i10 = Settings.System.getInt(context.getContentResolver(), "screen_brightness", -1);
            } catch (Throwable unused) {
            }
        }
        return String.valueOf(i10);
    }

    public static String e(Context context) {
        try {
            c(context);
            a(context);
            b(context);
        } catch (Throwable unused) {
        }
        return f40463c + "[<!>]" + f40461a + SchemaConstants.SEPARATOR_COMMA + f40462b + "[<!>]";
    }
}
