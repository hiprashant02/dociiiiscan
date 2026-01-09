package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.camera.core.impl.q1;
/* loaded from: classes.dex */
public class PreviewDelayWhenVideoCaptureIsBoundQuirk implements CaptureIntentPreviewQuirk, q1 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean c() {
        return "Huawei".equalsIgnoreCase(Build.MANUFACTURER);
    }
}
