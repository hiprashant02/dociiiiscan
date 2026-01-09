package androidx.camera.core.impl;

import android.util.Size;
import java.util.List;
import java.util.concurrent.Executor;
/* compiled from: ForwardingCameraInfo.java */
/* loaded from: classes.dex */
public class s0 implements w {

    /* renamed from: a  reason: collision with root package name */
    private final w f3038a;

    public s0(w wVar) {
        this.f3038a = wVar;
    }

    @Override // androidx.camera.core.s
    public int a() {
        return this.f3038a.a();
    }

    @Override // androidx.camera.core.impl.w
    public String b() {
        return this.f3038a.b();
    }

    @Override // androidx.camera.core.impl.w
    public void c(Executor executor, m mVar) {
        this.f3038a.c(executor, mVar);
    }

    @Override // androidx.camera.core.s
    public int d() {
        return this.f3038a.d();
    }

    @Override // androidx.camera.core.impl.w
    public List<Size> e(int i10) {
        return this.f3038a.e(i10);
    }

    @Override // androidx.camera.core.impl.w
    public v1 f() {
        return this.f3038a.f();
    }

    @Override // androidx.camera.core.impl.w
    public List<Size> g(int i10) {
        return this.f3038a.g(i10);
    }

    @Override // androidx.camera.core.impl.w
    public void h(m mVar) {
        this.f3038a.h(mVar);
    }

    @Override // androidx.camera.core.impl.w
    public w i() {
        return this.f3038a.i();
    }

    @Override // androidx.camera.core.s
    public String j() {
        return this.f3038a.j();
    }

    @Override // androidx.camera.core.s
    public int k(int i10) {
        return this.f3038a.k(i10);
    }
}
