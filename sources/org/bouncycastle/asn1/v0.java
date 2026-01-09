package org.bouncycastle.asn1;
/* loaded from: classes5.dex */
public class v0 extends b0 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public v0(int i10, int i11, int i12, ol.c cVar) {
        super(i10, i11, i12, cVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.b0
    public w H(t tVar) {
        return new r0(tVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public void i(s sVar, boolean z10) {
        t d10 = this.f49721d.d();
        boolean F = F();
        if (z10) {
            int i10 = this.f49719b;
            if (F || d10.j()) {
                i10 |= 32;
            }
            sVar.t(true, i10, this.f49720c);
        }
        if (F) {
            sVar.i(128);
            d10.i(sVar, true);
            sVar.i(0);
            sVar.i(0);
            return;
        }
        d10.i(sVar, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public boolean j() {
        if (!F() && !this.f49721d.d().j()) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public int m(boolean z10) {
        int i10;
        t d10 = this.f49721d.d();
        boolean F = F();
        int m10 = d10.m(F);
        if (F) {
            m10 += 3;
        }
        if (z10) {
            i10 = s.h(this.f49720c);
        } else {
            i10 = 0;
        }
        return m10 + i10;
    }

    public v0(int i10, ol.c cVar) {
        super(true, i10, cVar);
    }

    public v0(boolean z10, int i10, ol.c cVar) {
        super(z10, i10, cVar);
    }
}
