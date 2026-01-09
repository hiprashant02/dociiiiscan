package t;

import androidx.camera.camera2.internal.compat.quirk.ConfigureSurfaceToSecondarySessionFailQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewOrientationIncorrectQuirk;
import androidx.camera.camera2.internal.compat.quirk.TextureViewIsClosedQuirk;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.v1;
import androidx.camera.core.n1;
import java.util.List;
/* compiled from: ForceCloseDeferrableSurface.java */
/* loaded from: classes.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f52748a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f52749b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f52750c;

    public i(v1 v1Var, v1 v1Var2) {
        this.f52748a = v1Var2.a(TextureViewIsClosedQuirk.class);
        this.f52749b = v1Var.a(PreviewOrientationIncorrectQuirk.class);
        this.f52750c = v1Var.a(ConfigureSurfaceToSecondarySessionFailQuirk.class);
    }

    public void a(List<DeferrableSurface> list) {
        if (b() && list != null) {
            for (DeferrableSurface deferrableSurface : list) {
                deferrableSurface.d();
            }
            n1.a("ForceCloseDeferrableSurface", "deferrableSurface closed");
        }
    }

    public boolean b() {
        if (!this.f52748a && !this.f52749b && !this.f52750c) {
            return false;
        }
        return true;
    }
}
