package v;

import androidx.camera.camera2.internal.g2;
import androidx.camera.camera2.internal.s0;
import androidx.camera.core.impl.w;
import androidx.camera.core.s;
/* compiled from: Camera2CameraInfo.java */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    private s0 f53846a;

    /* renamed from: b  reason: collision with root package name */
    private g2 f53847b;

    public h(s0 s0Var) {
        this.f53846a = s0Var;
    }

    public static h a(s sVar) {
        if (sVar instanceof g2) {
            return ((g2) sVar).l();
        }
        w i10 = ((w) sVar).i();
        androidx.core.util.i.b(i10 instanceof s0, "CameraInfo doesn't contain Camera2 implementation.");
        return ((s0) i10).l();
    }

    public String b() {
        g2 g2Var = this.f53847b;
        if (g2Var != null) {
            return g2Var.b();
        }
        return this.f53846a.b();
    }
}
