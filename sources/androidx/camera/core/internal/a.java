package androidx.camera.core.internal;

import androidx.camera.core.impl.t0;
import androidx.camera.core.internal.CameraUseCaseAdapter;
/* compiled from: AutoValue_CameraUseCaseAdapter_CameraId.java */
/* loaded from: classes.dex */
final class a extends CameraUseCaseAdapter.a {

    /* renamed from: a  reason: collision with root package name */
    private final String f3173a;

    /* renamed from: b  reason: collision with root package name */
    private final t0 f3174b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(String str, t0 t0Var) {
        if (str != null) {
            this.f3173a = str;
            if (t0Var != null) {
                this.f3174b = t0Var;
                return;
            }
            throw new NullPointerException("Null cameraConfigId");
        }
        throw new NullPointerException("Null cameraIdString");
    }

    @Override // androidx.camera.core.internal.CameraUseCaseAdapter.a
    public t0 b() {
        return this.f3174b;
    }

    @Override // androidx.camera.core.internal.CameraUseCaseAdapter.a
    public String c() {
        return this.f3173a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CameraUseCaseAdapter.a)) {
            return false;
        }
        CameraUseCaseAdapter.a aVar = (CameraUseCaseAdapter.a) obj;
        if (this.f3173a.equals(aVar.c()) && this.f3174b.equals(aVar.b())) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ((this.f3173a.hashCode() ^ 1000003) * 1000003) ^ this.f3174b.hashCode();
    }

    public String toString() {
        return "CameraId{cameraIdString=" + this.f3173a + ", cameraConfigId=" + this.f3174b + "}";
    }
}
