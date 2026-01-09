package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.core.impl.q1;
import q.c0;
/* loaded from: classes.dex */
public class LegacyCameraSurfaceCleanupQuirk implements q1 {
    static boolean c(c0 c0Var) {
        Integer num = (Integer) c0Var.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        if (num != null && num.intValue() == 2) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean d(c0 c0Var) {
        if (Build.VERSION.SDK_INT < 29 && c(c0Var)) {
            return true;
        }
        return false;
    }
}
