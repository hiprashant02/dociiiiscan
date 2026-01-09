package org.bouncycastle.asn1;
/* loaded from: classes5.dex */
public class g2 extends b0 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public g2(int i10, int i11, int i12, ol.c cVar) {
        super(i10, i11, i12, cVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.b0
    public w H(t tVar) {
        return new c2(tVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public void i(s sVar, boolean z10) {
        t q10 = this.f49721d.d().q();
        boolean F = F();
        if (z10) {
            int i10 = this.f49719b;
            if (F || q10.j()) {
                i10 |= 32;
            }
            sVar.t(true, i10, this.f49720c);
        }
        if (F) {
            sVar.k(q10.m(true));
        }
        q10.i(sVar.e(), F);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public boolean j() {
        if (!F() && !this.f49721d.d().q().j()) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public int m(boolean z10) {
        int i10;
        t q10 = this.f49721d.d().q();
        boolean F = F();
        int m10 = q10.m(F);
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

    public g2(int i10, ol.c cVar) {
        super(true, i10, cVar);
    }

    public g2(boolean z10, int i10, ol.c cVar) {
        super(z10, i10, cVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.b0, org.bouncycastle.asn1.t
    public t q() {
        return this;
    }
}
