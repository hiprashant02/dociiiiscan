package t;

import androidx.camera.camera2.internal.compat.quirk.AutoFlashUnderExposedQuirk;
import androidx.camera.core.impl.v1;
/* compiled from: OverrideAeModeForStillCapture.java */
/* loaded from: classes.dex */
public class o {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f52756a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f52757b = false;

    public o(v1 v1Var) {
        this.f52756a = v1Var.b(AutoFlashUnderExposedQuirk.class) != null;
    }

    public void a() {
        this.f52757b = false;
    }

    public void b() {
        this.f52757b = true;
    }

    public boolean c(int i10) {
        if (this.f52757b && i10 == 0 && this.f52756a) {
            return true;
        }
        return false;
    }
}
