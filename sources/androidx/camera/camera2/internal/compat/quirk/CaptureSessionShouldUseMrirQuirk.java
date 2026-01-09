package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.q1;
/* loaded from: classes.dex */
public class CaptureSessionShouldUseMrirQuirk implements q1 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean c() {
        if ("google".equalsIgnoreCase(Build.BRAND) && Build.VERSION.SDK_INT >= 35) {
            return true;
        }
        return false;
    }
}
