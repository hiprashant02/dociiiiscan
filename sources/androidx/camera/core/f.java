package androidx.camera.core;

import androidx.camera.core.CameraState;
/* compiled from: AutoValue_CameraState.java */
/* loaded from: classes.dex */
final class f extends CameraState {

    /* renamed from: a  reason: collision with root package name */
    private final CameraState.Type f2786a;

    /* renamed from: b  reason: collision with root package name */
    private final CameraState.a f2787b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(CameraState.Type type, CameraState.a aVar) {
        if (type != null) {
            this.f2786a = type;
            this.f2787b = aVar;
            return;
        }
        throw new NullPointerException("Null type");
    }

    @Override // androidx.camera.core.CameraState
    public CameraState.a c() {
        return this.f2787b;
    }

    @Override // androidx.camera.core.CameraState
    public CameraState.Type d() {
        return this.f2786a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CameraState)) {
            return false;
        }
        CameraState cameraState = (CameraState) obj;
        if (this.f2786a.equals(cameraState.d())) {
            CameraState.a aVar = this.f2787b;
            if (aVar == null) {
                if (cameraState.c() == null) {
                    return true;
                }
            } else if (aVar.equals(cameraState.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = (this.f2786a.hashCode() ^ 1000003) * 1000003;
        CameraState.a aVar = this.f2787b;
        if (aVar == null) {
            hashCode = 0;
        } else {
            hashCode = aVar.hashCode();
        }
        return hashCode2 ^ hashCode;
    }

    public String toString() {
        return "CameraState{type=" + this.f2786a + ", error=" + this.f2787b + "}";
    }
}
