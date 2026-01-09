package uc;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AutoValue_Overlay.java */
/* loaded from: classes2.dex */
public final class b extends k {

    /* renamed from: a  reason: collision with root package name */
    private final int f53613a;

    /* renamed from: b  reason: collision with root package name */
    private final f f53614b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(int i10, f fVar) {
        this.f53613a = i10;
        if (fVar != null) {
            this.f53614b = fVar;
            return;
        }
        throw new NullPointerException("Null mutation");
    }

    @Override // uc.k
    public int c() {
        return this.f53613a;
    }

    @Override // uc.k
    public f d() {
        return this.f53614b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (this.f53613a == kVar.c() && this.f53614b.equals(kVar.d())) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ((this.f53613a ^ 1000003) * 1000003) ^ this.f53614b.hashCode();
    }

    public String toString() {
        return "Overlay{largestBatchId=" + this.f53613a + ", mutation=" + this.f53614b + "}";
    }
}
