package androidx.camera.core.impl;

import android.graphics.Rect;
import androidx.camera.core.d1;
import androidx.camera.core.impl.SessionConfig;
import java.util.List;
/* compiled from: ForwardingCameraControl.java */
/* loaded from: classes.dex */
public class r0 implements CameraControlInternal {

    /* renamed from: b  reason: collision with root package name */
    private final CameraControlInternal f3030b;

    public r0(CameraControlInternal cameraControlInternal) {
        this.f3030b = cameraControlInternal;
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void a(SessionConfig.b bVar) {
        this.f3030b.a(bVar);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public com.google.common.util.concurrent.f<List<Void>> b(List<g0> list, int i10, int i11) {
        return this.f3030b.b(list, i10, i11);
    }

    @Override // androidx.camera.core.CameraControl
    public com.google.common.util.concurrent.f<Void> c() {
        return this.f3030b.c();
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public Rect d() {
        return this.f3030b.d();
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void e(int i10) {
        this.f3030b.e(i10);
    }

    @Override // androidx.camera.core.CameraControl
    public com.google.common.util.concurrent.f<Void> f(boolean z10) {
        return this.f3030b.f(z10);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public Config g() {
        return this.f3030b.g();
    }

    @Override // androidx.camera.core.CameraControl
    public com.google.common.util.concurrent.f<androidx.camera.core.e0> h(androidx.camera.core.d0 d0Var) {
        return this.f3030b.h(d0Var);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void i(Config config) {
        this.f3030b.i(config);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public com.google.common.util.concurrent.f<x.k> j(int i10, int i11) {
        return this.f3030b.j(i10, i11);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void k(d1.i iVar) {
        this.f3030b.k(iVar);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void l() {
        this.f3030b.l();
    }
}
