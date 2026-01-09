package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;
/* compiled from: ZslUtil.java */
/* loaded from: classes.dex */
final class q5 {
    public static boolean a(q.c0 c0Var, int i10) {
        int[] iArr = (int[]) c0Var.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        if (iArr != null) {
            for (int i11 : iArr) {
                if (i11 == i10) {
                    return true;
                }
            }
        }
        return false;
    }
}
