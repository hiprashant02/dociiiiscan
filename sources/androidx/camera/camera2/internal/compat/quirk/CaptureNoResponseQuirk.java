package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.core.impl.q1;
import q.c0;
/* loaded from: classes.dex */
public class CaptureNoResponseQuirk implements q1 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean c(c0 c0Var) {
        String str = Build.HARDWARE;
        if (("samsungexynos7420".equalsIgnoreCase(str) || "universal7420".equalsIgnoreCase(str)) && ((Integer) c0Var.a(CameraCharacteristics.LENS_FACING)).intValue() == 1) {
            return true;
        }
        return false;
    }
}
