package androidx.camera.lifecycle;

import androidx.camera.core.internal.CameraUseCaseAdapter;
import androidx.camera.lifecycle.LifecycleCameraRepository;
import androidx.lifecycle.l;
/* compiled from: AutoValue_LifecycleCameraRepository_Key.java */
/* loaded from: classes.dex */
final class a extends LifecycleCameraRepository.a {

    /* renamed from: a  reason: collision with root package name */
    private final l f3459a;

    /* renamed from: b  reason: collision with root package name */
    private final CameraUseCaseAdapter.a f3460b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(l lVar, CameraUseCaseAdapter.a aVar) {
        if (lVar != null) {
            this.f3459a = lVar;
            if (aVar != null) {
                this.f3460b = aVar;
                return;
            }
            throw new NullPointerException("Null cameraId");
        }
        throw new NullPointerException("Null lifecycleOwner");
    }

    @Override // androidx.camera.lifecycle.LifecycleCameraRepository.a
    public CameraUseCaseAdapter.a b() {
        return this.f3460b;
    }

    @Override // androidx.camera.lifecycle.LifecycleCameraRepository.a
    public l c() {
        return this.f3459a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LifecycleCameraRepository.a)) {
            return false;
        }
        LifecycleCameraRepository.a aVar = (LifecycleCameraRepository.a) obj;
        if (this.f3459a.equals(aVar.c()) && this.f3460b.equals(aVar.b())) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ((this.f3459a.hashCode() ^ 1000003) * 1000003) ^ this.f3460b.hashCode();
    }

    public String toString() {
        return "Key{lifecycleOwner=" + this.f3459a + ", cameraId=" + this.f3460b + "}";
    }
}
