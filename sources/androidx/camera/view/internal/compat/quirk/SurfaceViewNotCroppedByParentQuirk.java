package androidx.camera.view.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.q1;
/* loaded from: classes.dex */
public class SurfaceViewNotCroppedByParentQuirk implements q1 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean c() {
        if ("XIAOMI".equalsIgnoreCase(Build.MANUFACTURER) && "M2101K7AG".equalsIgnoreCase(Build.MODEL)) {
            return true;
        }
        return false;
    }
}
