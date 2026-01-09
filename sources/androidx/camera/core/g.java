package androidx.camera.core;

import androidx.camera.core.CameraState;
/* compiled from: AutoValue_CameraState_StateError.java */
/* loaded from: classes.dex */
final class g extends CameraState.a {

    /* renamed from: a  reason: collision with root package name */
    private final int f2800a;

    /* renamed from: b  reason: collision with root package name */
    private final Throwable f2801b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(int i10, Throwable th2) {
        this.f2800a = i10;
        this.f2801b = th2;
    }

    @Override // androidx.camera.core.CameraState.a
    public Throwable c() {
        return this.f2801b;
    }

    @Override // androidx.camera.core.CameraState.a
    public int d() {
        return this.f2800a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CameraState.a)) {
            return false;
        }
        CameraState.a aVar = (CameraState.a) obj;
        if (this.f2800a == aVar.d()) {
            Throwable th2 = this.f2801b;
            if (th2 == null) {
                if (aVar.c() == null) {
                    return true;
                }
            } else if (th2.equals(aVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        int i10 = (this.f2800a ^ 1000003) * 1000003;
        Throwable th2 = this.f2801b;
        if (th2 == null) {
            hashCode = 0;
        } else {
            hashCode = th2.hashCode();
        }
        return i10 ^ hashCode;
    }

    public String toString() {
        return "StateError{code=" + this.f2800a + ", cause=" + this.f2801b + "}";
    }
}
