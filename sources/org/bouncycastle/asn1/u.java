package org.bouncycastle.asn1;
/* loaded from: classes5.dex */
public abstract class u extends t implements ol.f {

    /* renamed from: b  reason: collision with root package name */
    static final g0 f49819b = new a(u.class, 19);

    /* renamed from: a  reason: collision with root package name */
    final byte[] f49820a;

    /* loaded from: classes5.dex */
    static class a extends g0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // org.bouncycastle.asn1.g0
        public t d(k1 k1Var) {
            return u.r(k1Var.u());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public u(byte[] bArr, boolean z10) {
        this.f49820a = z10 ? oo.a.e(bArr) : bArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static u r(byte[] bArr) {
        return new n1(bArr, false);
    }

    @Override // ol.f
    public final String e() {
        return oo.j.b(this.f49820a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public final boolean h(t tVar) {
        if (!(tVar instanceof u)) {
            return false;
        }
        return oo.a.a(this.f49820a, ((u) tVar).f49820a);
    }

    @Override // org.bouncycastle.asn1.t, ol.d
    public final int hashCode() {
        return oo.a.p(this.f49820a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public final void i(s sVar, boolean z10) {
        sVar.o(z10, 19, this.f49820a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public final boolean j() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public final int m(boolean z10) {
        return s.g(z10, this.f49820a.length);
    }

    public String toString() {
        return e();
    }
}
