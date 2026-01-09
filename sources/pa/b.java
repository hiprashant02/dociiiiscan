package pa;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AutoValue_PersistedEvent.java */
/* loaded from: classes2.dex */
public final class b extends k {

    /* renamed from: a  reason: collision with root package name */
    private final long f50109a;

    /* renamed from: b  reason: collision with root package name */
    private final ia.o f50110b;

    /* renamed from: c  reason: collision with root package name */
    private final ia.i f50111c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(long j10, ia.o oVar, ia.i iVar) {
        this.f50109a = j10;
        if (oVar != null) {
            this.f50110b = oVar;
            if (iVar != null) {
                this.f50111c = iVar;
                return;
            }
            throw new NullPointerException("Null event");
        }
        throw new NullPointerException("Null transportContext");
    }

    @Override // pa.k
    public ia.i b() {
        return this.f50111c;
    }

    @Override // pa.k
    public long c() {
        return this.f50109a;
    }

    @Override // pa.k
    public ia.o d() {
        return this.f50110b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (this.f50109a == kVar.c() && this.f50110b.equals(kVar.d()) && this.f50111c.equals(kVar.b())) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.f50109a;
        return ((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f50110b.hashCode()) * 1000003) ^ this.f50111c.hashCode();
    }

    public String toString() {
        return "PersistedEvent{id=" + this.f50109a + ", transportContext=" + this.f50110b + ", event=" + this.f50111c + "}";
    }
}
