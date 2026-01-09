package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.q1;
/* loaded from: classes.dex */
public class Preview3AThreadCrashQuirk implements q1 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean c() {
        return "samsungexynos7870".equalsIgnoreCase(Build.HARDWARE);
    }
}
