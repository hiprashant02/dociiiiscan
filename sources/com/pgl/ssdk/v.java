package com.pgl.ssdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.hardware.camera2.CameraManager;
import android.telephony.TelephonyManager;
import com.box.androidsdk.content.models.BoxUser;
/* loaded from: classes3.dex */
public class v {

    /* renamed from: a  reason: collision with root package name */
    public static int f40581a = -1;

    /* renamed from: b  reason: collision with root package name */
    public static int f40582b = -1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            v.f40582b = v.b(x.b());
            SharedPreferences a10 = u0.a(x.b());
            if (a10 != null) {
                a10.edit().putInt("camera_count", v.f40582b).apply();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int b(Context context) {
        int i10 = f40582b;
        if (i10 != -1) {
            return i10;
        }
        CameraManager cameraManager = (CameraManager) context.getSystemService("camera");
        if (cameraManager != null) {
            try {
                f40582b = cameraManager.getCameraIdList().length;
            } catch (Throwable unused) {
                f40582b = -1;
            }
        } else {
            f40582b = -2;
        }
        return f40582b;
    }

    public static int c(Context context) {
        TelephonyManager telephonyManager;
        if (f40581a == -1 && (telephonyManager = (TelephonyManager) context.getSystemService(BoxUser.FIELD_PHONE)) != null) {
            f40581a = telephonyManager.getSimState();
        }
        return f40581a;
    }

    public static int a() {
        int i10;
        int i11 = f40582b;
        if (i11 != -1) {
            return i11;
        }
        SharedPreferences a10 = u0.a(x.b());
        if (a10 != null && (i10 = a10.getInt("camera_count", -1)) != -1) {
            f40582b = i10;
            return i10;
        }
        o0.b(new a());
        return -1;
    }
}
