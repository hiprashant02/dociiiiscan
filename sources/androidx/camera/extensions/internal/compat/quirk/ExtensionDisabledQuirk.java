package androidx.camera.extensions.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.q1;
/* loaded from: classes.dex */
public class ExtensionDisabledQuirk implements q1 {
    private static boolean c() {
        return "motorola".equalsIgnoreCase(Build.BRAND);
    }

    private static boolean d() {
        if ("google".equalsIgnoreCase(Build.BRAND) && "redfin".equalsIgnoreCase(Build.DEVICE)) {
            return true;
        }
        return false;
    }

    private static boolean e() {
        return "realme".equalsIgnoreCase(Build.BRAND);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean f() {
        if (!d() && !c() && !e()) {
            return false;
        }
        return true;
    }
}
