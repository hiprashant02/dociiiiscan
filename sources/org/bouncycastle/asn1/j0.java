package org.bouncycastle.asn1;
/* loaded from: classes5.dex */
public abstract class j0 extends t implements ol.f {

    /* renamed from: b  reason: collision with root package name */
    static final g0 f49771b = new a(j0.class, 26);

    /* renamed from: a  reason: collision with root package name */
    final byte[] f49772a;

    /* loaded from: classes5.dex */
    static class a extends g0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // org.bouncycastle.asn1.g0
        public t d(k1 k1Var) {
            return j0.r(k1Var.u());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public j0(byte[] bArr, boolean z10) {
        this.f49772a = z10 ? oo.a.e(bArr) : bArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static j0 r(byte[] bArr) {
        return new v1(bArr, false);
    }

    @Override // ol.f
    public final String e() {
        return oo.j.b(this.f49772a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public final boolean h(t tVar) {
        if (!(tVar instanceof j0)) {
            return false;
        }
        return oo.a.a(this.f49772a, ((j0) tVar).f49772a);
    }

    @Override // org.bouncycastle.asn1.t, ol.d
    public final int hashCode() {
        return oo.a.p(this.f49772a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public final void i(s sVar, boolean z10) {
        sVar.o(z10, 26, this.f49772a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public final boolean j() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public final int m(boolean z10) {
        return s.g(z10, this.f49772a.length);
    }

    public String toString() {
        return e();
    }
}
