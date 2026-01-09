package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import androidx.camera.core.impl.q1;
import q.c0;
/* loaded from: classes.dex */
public class AspectRatioLegacyApi21Quirk implements q1 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean d(c0 c0Var) {
        Integer num = (Integer) c0Var.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        if (num != null) {
            num.intValue();
            return false;
        }
        return false;
    }

    public int c() {
        return 2;
    }
}
