package androidx.camera.core.impl;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.camera.core.u;
import java.util.LinkedHashSet;
/* loaded from: classes.dex */
public final class CameraValidator {

    /* renamed from: a  reason: collision with root package name */
    private static final androidx.camera.core.u f2824a = new u.a().b(2).a();

    /* loaded from: classes.dex */
    public static class CameraIdListIncorrectException extends Exception {

        /* renamed from: a  reason: collision with root package name */
        private int f2825a;

        public CameraIdListIncorrectException(String str, int i10, Throwable th2) {
            super(str, th2);
            this.f2825a = i10;
        }

        public int a() {
            return this.f2825a;
        }
    }

    /* loaded from: classes.dex */
    private static class a {
        static int a(Context context) {
            return context.getDeviceId();
        }
    }

    public static void a(Context context, a0 a0Var, androidx.camera.core.u uVar) {
        Integer d10;
        LinkedHashSet<CameraInternal> a10;
        int i10 = 0;
        IllegalArgumentException illegalArgumentException = null;
        if (Build.VERSION.SDK_INT >= 34 && a.a(context) != 0) {
            if (!a0Var.a().isEmpty()) {
                androidx.camera.core.n1.a("CameraValidator", "Virtual device with ID: " + a.a(context) + " has " + a10.size() + " cameras. Skipping validation.");
                return;
            }
            throw new CameraIdListIncorrectException("No cameras available", 0, null);
        }
        if (uVar != null) {
            try {
                d10 = uVar.d();
                if (d10 == null) {
                    androidx.camera.core.n1.l("CameraValidator", "No lens facing info in the availableCamerasSelector, don't verify the camera lens facing.");
                    return;
                }
            } catch (IllegalStateException e10) {
                androidx.camera.core.n1.d("CameraValidator", "Cannot get lens facing from the availableCamerasSelector don't verify the camera lens facing.", e10);
                return;
            }
        } else {
            d10 = null;
        }
        androidx.camera.core.n1.a("CameraValidator", "Verifying camera lens facing on " + Build.DEVICE + ", lensFacingInteger: " + d10);
        PackageManager packageManager = context.getPackageManager();
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera") && (uVar == null || d10.intValue() == 1)) {
                androidx.camera.core.u.f3370d.e(a0Var.a());
                i10 = 1;
            }
        } catch (IllegalArgumentException e11) {
            illegalArgumentException = e11;
            androidx.camera.core.n1.m("CameraValidator", "Camera LENS_FACING_BACK verification failed", illegalArgumentException);
        }
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera.front") && (uVar == null || d10.intValue() == 0)) {
                androidx.camera.core.u.f3369c.e(a0Var.a());
                i10++;
            }
        } catch (IllegalArgumentException e12) {
            illegalArgumentException = e12;
            androidx.camera.core.n1.m("CameraValidator", "Camera LENS_FACING_FRONT verification failed", illegalArgumentException);
        }
        try {
            f2824a.e(a0Var.a());
            androidx.camera.core.n1.a("CameraValidator", "Found a LENS_FACING_EXTERNAL camera");
            i10++;
        } catch (IllegalArgumentException unused) {
        }
        if (illegalArgumentException == null) {
            return;
        }
        androidx.camera.core.n1.c("CameraValidator", "Camera LensFacing verification failed, existing cameras: " + a0Var.a());
        throw new CameraIdListIncorrectException("Expected camera missing from device.", i10, illegalArgumentException);
    }
}
