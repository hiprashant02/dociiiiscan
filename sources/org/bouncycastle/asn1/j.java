package org.bouncycastle.asn1;
/* loaded from: classes5.dex */
public abstract class j extends t implements ol.f {

    /* renamed from: b  reason: collision with root package name */
    static final g0 f49769b = new a(j.class, 25);

    /* renamed from: a  reason: collision with root package name */
    final byte[] f49770a;

    /* loaded from: classes5.dex */
    static class a extends g0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // org.bouncycastle.asn1.g0
        public t d(k1 k1Var) {
            return j.r(k1Var.u());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(byte[] bArr, boolean z10) {
        if (bArr != null) {
            this.f49770a = z10 ? oo.a.e(bArr) : bArr;
            return;
        }
        throw new NullPointerException("'contents' cannot be null");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static j r(byte[] bArr) {
        return new g1(bArr, false);
    }

    @Override // ol.f
    public final String e() {
        return oo.j.b(this.f49770a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public final boolean h(t tVar) {
        if (!(tVar instanceof j)) {
            return false;
        }
        return oo.a.a(this.f49770a, ((j) tVar).f49770a);
    }

    @Override // org.bouncycastle.asn1.t, ol.d
    public final int hashCode() {
        return oo.a.p(this.f49770a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public final void i(s sVar, boolean z10) {
        sVar.o(z10, 25, this.f49770a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public final boolean j() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public final int m(boolean z10) {
        return s.g(z10, this.f49770a.length);
    }
}
