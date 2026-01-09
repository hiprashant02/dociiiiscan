package org.bouncycastle.asn1;
/* loaded from: classes5.dex */
public abstract class z extends t implements ol.f {

    /* renamed from: b  reason: collision with root package name */
    static final g0 f49851b = new a(z.class, 20);

    /* renamed from: a  reason: collision with root package name */
    final byte[] f49852a;

    /* loaded from: classes5.dex */
    static class a extends g0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // org.bouncycastle.asn1.g0
        public t d(k1 k1Var) {
            return z.r(k1Var.u());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public z(byte[] bArr, boolean z10) {
        this.f49852a = z10 ? oo.a.e(bArr) : bArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static z r(byte[] bArr) {
        return new q1(bArr, false);
    }

    @Override // ol.f
    public final String e() {
        return oo.j.b(this.f49852a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public final boolean h(t tVar) {
        if (!(tVar instanceof z)) {
            return false;
        }
        return oo.a.a(this.f49852a, ((z) tVar).f49852a);
    }

    @Override // org.bouncycastle.asn1.t, ol.d
    public final int hashCode() {
        return oo.a.p(this.f49852a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public final void i(s sVar, boolean z10) {
        sVar.o(z10, 20, this.f49852a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public final boolean j() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public final int m(boolean z10) {
        return s.g(z10, this.f49852a.length);
    }

    public String toString() {
        return e();
    }
}
