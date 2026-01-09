package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.core.impl.q1;
import q.c0;
/* loaded from: classes.dex */
public class AfRegionFlipHorizontallyQuirk implements q1 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean c(c0 c0Var) {
        if (Build.BRAND.equalsIgnoreCase("SAMSUNG") && Build.VERSION.SDK_INT < 33 && ((Integer) c0Var.a(CameraCharacteristics.LENS_FACING)).intValue() == 0) {
            return true;
        }
        return false;
    }
}
