package j0;

import androidx.camera.core.UseCase;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.k1;
import androidx.camera.core.impl.w;
import j0.h;
import java.util.Collection;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: VirtualCamera.java */
/* loaded from: classes.dex */
public class k implements CameraInternal {

    /* renamed from: a  reason: collision with root package name */
    private final CameraInternal f46807a;

    /* renamed from: b  reason: collision with root package name */
    private final q f46808b;

    /* renamed from: c  reason: collision with root package name */
    private final r f46809c;

    /* renamed from: d  reason: collision with root package name */
    private final UseCase.a f46810d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(CameraInternal cameraInternal, UseCase.a aVar, h.a aVar2) {
        this.f46807a = cameraInternal;
        this.f46810d = aVar;
        this.f46808b = new q(cameraInternal.e(), aVar2);
        this.f46809c = new r(cameraInternal.j());
    }

    @Override // androidx.camera.core.UseCase.a
    public void a(UseCase useCase) {
        y.l.a();
        this.f46810d.a(useCase);
    }

    @Override // androidx.camera.core.UseCase.a
    public void d(UseCase useCase) {
        y.l.a();
        this.f46810d.d(useCase);
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public CameraControlInternal e() {
        return this.f46808b;
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public void h(Collection<UseCase> collection) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public void i(Collection<UseCase> collection) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public w j() {
        return this.f46809c;
    }

    @Override // androidx.camera.core.UseCase.a
    public void l(UseCase useCase) {
        y.l.a();
        this.f46810d.l(useCase);
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public k1<CameraInternal.State> n() {
        return this.f46807a.n();
    }

    @Override // androidx.camera.core.impl.CameraInternal
    public boolean o() {
        return false;
    }

    @Override // androidx.camera.core.UseCase.a
    public void q(UseCase useCase) {
        y.l.a();
        this.f46810d.q(useCase);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r(int i10) {
        this.f46809c.l(i10);
    }
}
