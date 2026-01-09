package androidx.camera.camera2.internal;

import androidx.camera.core.impl.g0;
import p.a;
/* compiled from: ImageCaptureOptionUnpacker.java */
/* loaded from: classes.dex */
final class c4 extends u0 {

    /* renamed from: c  reason: collision with root package name */
    static final c4 f2179c = new c4(new t.k());

    /* renamed from: b  reason: collision with root package name */
    private final t.k f2180b;

    private c4(t.k kVar) {
        this.f2180b = kVar;
    }

    @Override // androidx.camera.camera2.internal.u0, androidx.camera.core.impl.g0.b
    public void a(androidx.camera.core.impl.p2<?> p2Var, g0.a aVar) {
        super.a(p2Var, aVar);
        if (p2Var instanceof androidx.camera.core.impl.v0) {
            androidx.camera.core.impl.v0 v0Var = (androidx.camera.core.impl.v0) p2Var;
            a.C0657a c0657a = new a.C0657a();
            if (v0Var.g0()) {
                this.f2180b.a(v0Var.Z(), c0657a);
            }
            aVar.e(c0657a.b());
            return;
        }
        throw new IllegalArgumentException("config is not ImageCaptureConfig");
    }
}
