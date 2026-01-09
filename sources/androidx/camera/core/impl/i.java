package androidx.camera.core.impl;

import androidx.camera.core.impl.e2;
/* compiled from: AutoValue_StateObservable_ErrorWrapper.java */
/* loaded from: classes.dex */
final class i extends e2.a {

    /* renamed from: a  reason: collision with root package name */
    private final Throwable f2969a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(Throwable th2) {
        if (th2 != null) {
            this.f2969a = th2;
            return;
        }
        throw new NullPointerException("Null error");
    }

    @Override // androidx.camera.core.impl.e2.a
    public Throwable a() {
        return this.f2969a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e2.a) {
            return this.f2969a.equals(((e2.a) obj).a());
        }
        return false;
    }

    public int hashCode() {
        return this.f2969a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "ErrorWrapper{error=" + this.f2969a + "}";
    }
}
