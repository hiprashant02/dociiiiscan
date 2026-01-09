package x;

import x.p0;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AutoValue_ProcessingNode_In.java */
/* loaded from: classes.dex */
public final class e extends p0.a {

    /* renamed from: a  reason: collision with root package name */
    private final f0.u<p0.b> f54477a;

    /* renamed from: b  reason: collision with root package name */
    private final f0.u<p0.b> f54478b;

    /* renamed from: c  reason: collision with root package name */
    private final int f54479c;

    /* renamed from: d  reason: collision with root package name */
    private final int f54480d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(f0.u<p0.b> uVar, f0.u<p0.b> uVar2, int i10, int i11) {
        if (uVar != null) {
            this.f54477a = uVar;
            if (uVar2 != null) {
                this.f54478b = uVar2;
                this.f54479c = i10;
                this.f54480d = i11;
                return;
            }
            throw new NullPointerException("Null postviewEdge");
        }
        throw new NullPointerException("Null edge");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // x.p0.a
    public f0.u<p0.b> a() {
        return this.f54477a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // x.p0.a
    public int b() {
        return this.f54479c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // x.p0.a
    public int c() {
        return this.f54480d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // x.p0.a
    public f0.u<p0.b> d() {
        return this.f54478b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p0.a)) {
            return false;
        }
        p0.a aVar = (p0.a) obj;
        if (this.f54477a.equals(aVar.a()) && this.f54478b.equals(aVar.d()) && this.f54479c == aVar.b() && this.f54480d == aVar.c()) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.f54477a.hashCode() ^ 1000003) * 1000003) ^ this.f54478b.hashCode()) * 1000003) ^ this.f54479c) * 1000003) ^ this.f54480d;
    }

    public String toString() {
        return "In{edge=" + this.f54477a + ", postviewEdge=" + this.f54478b + ", inputFormat=" + this.f54479c + ", outputFormat=" + this.f54480d + "}";
    }
}
