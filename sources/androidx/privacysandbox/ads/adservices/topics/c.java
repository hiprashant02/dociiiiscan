package androidx.privacysandbox.ads.adservices.topics;
/* compiled from: Topic.kt */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final long f5987a;

    /* renamed from: b  reason: collision with root package name */
    private final long f5988b;

    /* renamed from: c  reason: collision with root package name */
    private final int f5989c;

    public c(long j10, long j11, int i10) {
        this.f5987a = j10;
        this.f5988b = j11;
        this.f5989c = i10;
    }

    public final long a() {
        return this.f5988b;
    }

    public final long b() {
        return this.f5987a;
    }

    public final int c() {
        return this.f5989c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f5987a == cVar.f5987a && this.f5988b == cVar.f5988b && this.f5989c == cVar.f5989c) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (((Long.hashCode(this.f5987a) * 31) + Long.hashCode(this.f5988b)) * 31) + Integer.hashCode(this.f5989c);
    }

    public String toString() {
        return "Topic { " + ("TaxonomyVersion=" + this.f5987a + ", ModelVersion=" + this.f5988b + ", TopicCode=" + this.f5989c + " }");
    }
}
