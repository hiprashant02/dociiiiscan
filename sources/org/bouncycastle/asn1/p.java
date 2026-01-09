package org.bouncycastle.asn1;
/* loaded from: classes5.dex */
public final class p extends t {

    /* renamed from: b  reason: collision with root package name */
    static final g0 f49802b = new a(p.class, 7);

    /* renamed from: a  reason: collision with root package name */
    private final j f49803a;

    /* loaded from: classes5.dex */
    static class a extends g0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // org.bouncycastle.asn1.g0
        public t c(w wVar) {
            return new p((j) j.f49769b.c(wVar));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // org.bouncycastle.asn1.g0
        public t d(k1 k1Var) {
            return new p((j) j.f49769b.d(k1Var));
        }
    }

    public p(j jVar) {
        if (jVar != null) {
            this.f49803a = jVar;
            return;
        }
        throw new NullPointerException("'baseGraphicString' cannot be null");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static p r(byte[] bArr) {
        return new p(j.r(bArr));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public boolean h(t tVar) {
        if (!(tVar instanceof p)) {
            return false;
        }
        return this.f49803a.h(((p) tVar).f49803a);
    }

    @Override // org.bouncycastle.asn1.t, ol.d
    public int hashCode() {
        return ~this.f49803a.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public void i(s sVar, boolean z10) {
        sVar.s(z10, 7);
        this.f49803a.i(sVar, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public boolean j() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public int m(boolean z10) {
        return this.f49803a.m(z10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public t p() {
        j jVar = (j) this.f49803a.p();
        if (jVar == this.f49803a) {
            return this;
        }
        return new p(jVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public t q() {
        j jVar = (j) this.f49803a.q();
        if (jVar == this.f49803a) {
            return this;
        }
        return new p(jVar);
    }
}
