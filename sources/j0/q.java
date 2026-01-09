package j0;

import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.g0;
import androidx.camera.core.impl.r0;
import j0.h;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
/* compiled from: VirtualCameraControl.java */
/* loaded from: classes.dex */
public class q extends r0 {

    /* renamed from: c */
    private final h.a f46831c;

    public q(CameraControlInternal cameraControlInternal, h.a aVar) {
        super(cameraControlInternal);
        this.f46831c = aVar;
    }

    private int p(g0 g0Var) {
        Integer num = (Integer) g0Var.g().g(g0.f2937j, 100);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    private int q(g0 g0Var) {
        Integer num = (Integer) g0Var.g().g(g0.f2936i, 0);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    public static /* synthetic */ com.google.common.util.concurrent.f r(com.google.common.util.concurrent.f fVar, x.k kVar) {
        return ((x.k) fVar.get()).a();
    }

    public /* synthetic */ com.google.common.util.concurrent.f s(List list, Void r42) {
        return this.f46831c.a(p((g0) list.get(0)), q((g0) list.get(0)));
    }

    public static /* synthetic */ com.google.common.util.concurrent.f t(com.google.common.util.concurrent.f fVar, Void r12) {
        return ((x.k) fVar.get()).b();
    }

    @Override // androidx.camera.core.impl.r0, androidx.camera.core.impl.CameraControlInternal
    public com.google.common.util.concurrent.f<List<Void>> b(List<g0> list, int i10, int i11) {
        boolean z10 = true;
        if (list.size() != 1) {
            z10 = false;
        }
        androidx.core.util.i.b(z10, "Only support one capture config.");
        com.google.common.util.concurrent.f<x.k> j10 = j(i10, i11);
        return z.n.k(Collections.singletonList(z.d.a(j10).e(new n(j10), androidx.camera.core.impl.utils.executor.a.a()).e(new o(this, list), androidx.camera.core.impl.utils.executor.a.a()).e(new p(j10), androidx.camera.core.impl.utils.executor.a.a())));
    }
}
