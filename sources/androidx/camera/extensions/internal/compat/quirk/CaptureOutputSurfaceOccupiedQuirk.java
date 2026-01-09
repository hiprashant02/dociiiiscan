package androidx.camera.extensions.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.q1;
/* loaded from: classes.dex */
public class CaptureOutputSurfaceOccupiedQuirk implements q1 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean c() {
        return Build.BRAND.equalsIgnoreCase("Xiaomi");
    }
}
