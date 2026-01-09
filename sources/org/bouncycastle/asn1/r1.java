package org.bouncycastle.asn1;
/* loaded from: classes5.dex */
public class r1 extends b0 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public r1(int i10, int i11, int i12, ol.c cVar) {
        super(i10, i11, i12, cVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.b0
    public w H(t tVar) {
        return new o1(tVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public void i(s sVar, boolean z10) {
        t p10 = this.f49721d.d().p();
        boolean F = F();
        if (z10) {
            int i10 = this.f49719b;
            if (F || p10.j()) {
                i10 |= 32;
            }
            sVar.t(true, i10, this.f49720c);
        }
        if (F) {
            sVar.k(p10.m(true));
        }
        p10.i(sVar.d(), F);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public boolean j() {
        if (!F() && !this.f49721d.d().p().j()) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public int m(boolean z10) {
        int i10;
        t p10 = this.f49721d.d().p();
        boolean F = F();
        int m10 = p10.m(F);
        if (F) {
            m10 += s.f(m10);
        }
        if (z10) {
            i10 = s.h(this.f49720c);
        } else {
            i10 = 0;
        }
        return m10 + i10;
    }

    public r1(int i10, ol.c cVar) {
        super(true, i10, cVar);
    }

    public r1(boolean z10, int i10, ol.c cVar) {
        super(z10, i10, cVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.b0, org.bouncycastle.asn1.t
    public t p() {
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.b0, org.bouncycastle.asn1.t
    public t q() {
        return this;
    }
}
