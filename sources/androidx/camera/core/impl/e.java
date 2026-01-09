package androidx.camera.core.impl;
/* compiled from: AutoValue_Identifier.java */
/* loaded from: classes.dex */
final class e extends t0 {

    /* renamed from: a  reason: collision with root package name */
    private final Object f2905a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(Object obj) {
        if (obj != null) {
            this.f2905a = obj;
            return;
        }
        throw new NullPointerException("Null value");
    }

    @Override // androidx.camera.core.impl.t0
    public Object b() {
        return this.f2905a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof t0) {
            return this.f2905a.equals(((t0) obj).b());
        }
        return false;
    }

    public int hashCode() {
        return this.f2905a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Identifier{value=" + this.f2905a + "}";
    }
}
