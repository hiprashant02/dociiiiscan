package androidx.camera.camera2.internal;

import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.g0;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Camera2CaptureOptionUnpacker.java */
/* loaded from: classes.dex */
public class u0 implements g0.b {

    /* renamed from: a  reason: collision with root package name */
    static final u0 f2513a = new u0();

    @Override // androidx.camera.core.impl.g0.b
    public void a(androidx.camera.core.impl.p2<?> p2Var, g0.a aVar) {
        androidx.camera.core.impl.g0 s10 = p2Var.s(null);
        Config Z = androidx.camera.core.impl.m1.Z();
        int k10 = androidx.camera.core.impl.g0.b().k();
        if (s10 != null) {
            k10 = s10.k();
            aVar.a(s10.c());
            Z = s10.g();
        }
        aVar.r(Z);
        p.a aVar2 = new p.a(p2Var);
        aVar.u(aVar2.a0(k10));
        aVar.c(s2.f(aVar2.d0(t0.c())));
        aVar.e(aVar2.Z());
    }
}
