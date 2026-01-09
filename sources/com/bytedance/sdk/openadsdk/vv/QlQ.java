package com.bytedance.sdk.openadsdk.vv;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Base64;
/* loaded from: classes.dex */
public class QlQ {
    public static int AC = 32;
    public static int BOt = 8;
    public static int ISU = 1;
    public static int KN = 0;
    protected static int LbE = 30;
    public static int QM = 4;
    protected static long QlQ = 15360;
    protected static String Ry = "images";
    public static int jC = 2;
    public static int jOT = 16;
    protected static String tU = null;
    protected static int zJ = 1;

    /* JADX INFO: Access modifiers changed from: protected */
    public static boolean Ry(Context context, String str) {
        return false;
    }

    public static boolean tU(Context context, String str) {
        return context.checkSelfPermission(str) == 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static Bitmap Ry(String str) {
        byte[] decode = Base64.decode(str, 2);
        return BitmapFactory.decodeByteArray(decode, 0, decode.length);
    }

    public static float tU(Context context) {
        if (context == null) {
            return 0.0f;
        }
        return context.getResources().getDisplayMetrics().density;
    }

    public static boolean Ry(Context context, int i10) {
        boolean Ry2;
        boolean Ry3;
        if (KN == 0) {
            if (Build.VERSION.SDK_INT >= 33) {
                Ry2 = Ry(context, "android.permission.READ_MEDIA_IMAGES");
                Ry3 = true;
            } else {
                Ry2 = Ry(context, "android.permission.READ_EXTERNAL_STORAGE");
                Ry3 = Ry(context, "android.permission.WRITE_EXTERNAL_STORAGE");
            }
            boolean Ry4 = Ry(context, "android.permission.CAMERA");
            boolean Ry5 = Ry(context, "android.permission.RECORD_AUDIO");
            PackageManager packageManager = context.getPackageManager();
            if (Ry2 && Ry3) {
                KN |= ISU;
            }
            if (Ry4 && packageManager.hasSystemFeature("android.hardware.camera")) {
                KN |= jC;
            }
            if (packageManager.hasSystemFeature("android.hardware.sensor.gyroscope")) {
                KN |= QM;
            }
            if (packageManager.hasSystemFeature("android.hardware.sensor.accelerometer")) {
                KN |= BOt;
            }
            if (packageManager.hasSystemFeature("android.hardware.sensor.compass")) {
                KN |= jOT;
            }
            if (Ry5 && packageManager.hasSystemFeature("android.hardware.microphone")) {
                KN |= AC;
            }
        }
        return (KN & i10) != 0;
    }

    public static boolean Ry(Context context) {
        boolean z10;
        boolean z11;
        if (Build.VERSION.SDK_INT >= 33) {
            z10 = context.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0;
        } else {
            z10 = context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0;
            if (context.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                z11 = false;
                return !z11 && z10;
            }
        }
        z11 = true;
        if (z11) {
        }
    }
}
