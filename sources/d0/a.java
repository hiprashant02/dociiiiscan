package d0;

import androidx.camera.core.internal.compat.quirk.CaptureFailedRetryQuirk;
/* compiled from: CaptureFailedRetryEnabler.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final CaptureFailedRetryQuirk f41263a = (CaptureFailedRetryQuirk) androidx.camera.core.internal.compat.quirk.a.b(CaptureFailedRetryQuirk.class);

    public int a() {
        CaptureFailedRetryQuirk captureFailedRetryQuirk = this.f41263a;
        if (captureFailedRetryQuirk == null) {
            return 0;
        }
        return captureFailedRetryQuirk.c();
    }
}
