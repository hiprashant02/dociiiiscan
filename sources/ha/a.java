package ha;
/* compiled from: AutoValue_LogResponse.java */
/* loaded from: classes2.dex */
final class a extends b {

    /* renamed from: a  reason: collision with root package name */
    private final long f44369a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(long j10) {
        this.f44369a = j10;
    }

    @Override // ha.b
    public long c() {
        return this.f44369a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof b) && this.f44369a == ((b) obj).c()) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.f44369a;
        return ((int) (j10 ^ (j10 >>> 32))) ^ 1000003;
    }

    public String toString() {
        return "LogResponse{nextRequestWaitMillis=" + this.f44369a + "}";
    }
}
