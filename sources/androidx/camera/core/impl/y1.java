package androidx.camera.core.impl;
/* compiled from: RestrictedCameraControl.java */
/* loaded from: classes.dex */
public class y1 extends r0 {

    /* renamed from: c  reason: collision with root package name */
    private final CameraControlInternal f3138c;

    /* renamed from: d  reason: collision with root package name */
    private final c2 f3139d;

    public y1(CameraControlInternal cameraControlInternal, c2 c2Var) {
        super(cameraControlInternal);
        this.f3138c = cameraControlInternal;
        this.f3139d = c2Var;
    }

    @Override // androidx.camera.core.impl.r0, androidx.camera.core.CameraControl
    public com.google.common.util.concurrent.f<Void> c() {
        return this.f3138c.c();
    }

    @Override // androidx.camera.core.impl.r0, androidx.camera.core.CameraControl
    public com.google.common.util.concurrent.f<Void> f(boolean z10) {
        if (!y.k.b(this.f3139d, 6)) {
            return z.n.n(new IllegalStateException("Torch is not supported"));
        }
        return this.f3138c.f(z10);
    }

    @Override // androidx.camera.core.impl.r0, androidx.camera.core.CameraControl
    public com.google.common.util.concurrent.f<androidx.camera.core.e0> h(androidx.camera.core.d0 d0Var) {
        androidx.camera.core.d0 a10 = y.k.a(this.f3139d, d0Var);
        if (a10 == null) {
            return z.n.n(new IllegalStateException("FocusMetering is not supported"));
        }
        return this.f3138c.h(a10);
    }
}
