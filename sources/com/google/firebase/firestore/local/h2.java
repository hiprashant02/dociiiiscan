package com.google.firebase.firestore.local;
/* compiled from: TargetData.java */
/* loaded from: classes2.dex */
public final class h2 {

    /* renamed from: a  reason: collision with root package name */
    private final com.google.firebase.firestore.core.k0 f18932a;

    /* renamed from: b  reason: collision with root package name */
    private final int f18933b;

    /* renamed from: c  reason: collision with root package name */
    private final long f18934c;

    /* renamed from: d  reason: collision with root package name */
    private final QueryPurpose f18935d;

    /* renamed from: e  reason: collision with root package name */
    private final com.google.firebase.firestore.model.t f18936e;

    /* renamed from: f  reason: collision with root package name */
    private final com.google.firebase.firestore.model.t f18937f;

    /* renamed from: g  reason: collision with root package name */
    private final com.google.protobuf.k f18938g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h2(com.google.firebase.firestore.core.k0 k0Var, int i10, long j10, QueryPurpose queryPurpose, com.google.firebase.firestore.model.t tVar, com.google.firebase.firestore.model.t tVar2, com.google.protobuf.k kVar) {
        this.f18932a = (com.google.firebase.firestore.core.k0) xc.n.b(k0Var);
        this.f18933b = i10;
        this.f18934c = j10;
        this.f18937f = tVar2;
        this.f18935d = queryPurpose;
        this.f18936e = (com.google.firebase.firestore.model.t) xc.n.b(tVar);
        this.f18938g = (com.google.protobuf.k) xc.n.b(kVar);
    }

    public com.google.firebase.firestore.model.t a() {
        return this.f18937f;
    }

    public QueryPurpose b() {
        return this.f18935d;
    }

    public com.google.protobuf.k c() {
        return this.f18938g;
    }

    public long d() {
        return this.f18934c;
    }

    public com.google.firebase.firestore.model.t e() {
        return this.f18936e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h2.class != obj.getClass()) {
            return false;
        }
        h2 h2Var = (h2) obj;
        if (this.f18932a.equals(h2Var.f18932a) && this.f18933b == h2Var.f18933b && this.f18934c == h2Var.f18934c && this.f18935d.equals(h2Var.f18935d) && this.f18936e.equals(h2Var.f18936e) && this.f18937f.equals(h2Var.f18937f) && this.f18938g.equals(h2Var.f18938g)) {
            return true;
        }
        return false;
    }

    public com.google.firebase.firestore.core.k0 f() {
        return this.f18932a;
    }

    public int g() {
        return this.f18933b;
    }

    public h2 h(com.google.firebase.firestore.model.t tVar) {
        return new h2(this.f18932a, this.f18933b, this.f18934c, this.f18935d, this.f18936e, tVar, this.f18938g);
    }

    public int hashCode() {
        return (((((((((((this.f18932a.hashCode() * 31) + this.f18933b) * 31) + ((int) this.f18934c)) * 31) + this.f18935d.hashCode()) * 31) + this.f18936e.hashCode()) * 31) + this.f18937f.hashCode()) * 31) + this.f18938g.hashCode();
    }

    public h2 i(com.google.protobuf.k kVar, com.google.firebase.firestore.model.t tVar) {
        return new h2(this.f18932a, this.f18933b, this.f18934c, this.f18935d, tVar, this.f18937f, kVar);
    }

    public h2 j(long j10) {
        return new h2(this.f18932a, this.f18933b, j10, this.f18935d, this.f18936e, this.f18937f, this.f18938g);
    }

    public String toString() {
        return "TargetData{target=" + this.f18932a + ", targetId=" + this.f18933b + ", sequenceNumber=" + this.f18934c + ", purpose=" + this.f18935d + ", snapshotVersion=" + this.f18936e + ", lastLimboFreeSnapshotVersion=" + this.f18937f + ", resumeToken=" + this.f18938g + '}';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public h2(com.google.firebase.firestore.core.k0 r10, int r11, long r12, com.google.firebase.firestore.local.QueryPurpose r14) {
        /*
            r9 = this;
            com.google.firebase.firestore.model.t r7 = com.google.firebase.firestore.model.t.f19126b
            com.google.protobuf.k r8 = com.google.firebase.firestore.remote.y.f19291t
            r0 = r9
            r1 = r10
            r2 = r11
            r3 = r12
            r5 = r14
            r6 = r7
            r0.<init>(r1, r2, r3, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.firestore.local.h2.<init>(com.google.firebase.firestore.core.k0, int, long, com.google.firebase.firestore.local.QueryPurpose):void");
    }
}
