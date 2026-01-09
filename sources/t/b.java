package t;

import androidx.camera.camera2.internal.compat.quirk.CrashWhenTakingPhotoWithAutoFlashAEModeQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailWithAutoFlashQuirk;
import androidx.camera.core.impl.v1;
/* compiled from: AutoFlashAEModeDisabler.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f52740a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f52741b;

    public b(v1 v1Var) {
        boolean z10;
        this.f52740a = v1Var.a(ImageCaptureFailWithAutoFlashQuirk.class);
        if (androidx.camera.camera2.internal.compat.quirk.b.b(CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.class) != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f52741b = z10;
    }

    public int a(int i10) {
        if ((this.f52740a || this.f52741b) && i10 == 2) {
            return 1;
        }
        return i10;
    }
}
