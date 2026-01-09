package androidx.camera.camera2.internal;

import android.util.Size;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.SessionConfig;
/* compiled from: Camera2SessionOptionUnpacker.java */
/* loaded from: classes.dex */
final class i2 implements SessionConfig.e {

    /* renamed from: a  reason: collision with root package name */
    static final i2 f2318a = new i2();

    @Override // androidx.camera.core.impl.SessionConfig.e
    public void a(Size size, androidx.camera.core.impl.p2<?> p2Var, SessionConfig.b bVar) {
        SessionConfig o10 = p2Var.o(null);
        Config Z = androidx.camera.core.impl.m1.Z();
        int p10 = SessionConfig.b().p();
        if (o10 != null) {
            p10 = o10.p();
            bVar.b(o10.c());
            bVar.d(o10.l());
            bVar.c(o10.j());
            Z = o10.f();
        }
        bVar.t(Z);
        if (p2Var instanceof androidx.camera.core.impl.p1) {
            t.p.b(size, bVar);
        }
        p.a aVar = new p.a(p2Var);
        bVar.x(aVar.a0(p10));
        bVar.f(aVar.b0(m2.b()));
        bVar.k(aVar.e0(l2.b()));
        bVar.e(s2.f(aVar.d0(t0.c())));
        bVar.y(p2Var.x());
        bVar.w(p2Var.D());
        androidx.camera.core.impl.h1 c02 = androidx.camera.core.impl.h1.c0();
        c02.r(p.a.P, aVar.c0(null));
        c02.r(p.a.K, Long.valueOf(aVar.f0(-1L)));
        bVar.g(c02);
        bVar.g(aVar.Z());
    }
}
