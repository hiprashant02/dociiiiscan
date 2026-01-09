package androidx.camera.camera2.internal.compat.quirk;

import androidx.camera.core.impl.q1;
import androidx.camera.core.impl.v1;
/* loaded from: classes.dex */
public interface CaptureIntentPreviewQuirk extends q1 {
    static boolean b(v1 v1Var) {
        for (CaptureIntentPreviewQuirk captureIntentPreviewQuirk : v1Var.c(CaptureIntentPreviewQuirk.class)) {
            if (captureIntentPreviewQuirk.a()) {
                return true;
            }
        }
        return false;
    }

    default boolean a() {
        return true;
    }
}
