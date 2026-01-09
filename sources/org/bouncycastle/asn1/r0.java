package org.bouncycastle.asn1;
/* loaded from: classes5.dex */
public class r0 extends w {
    public r0() {
    }

    public r0(ol.c cVar) {
        super(cVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.w
    public x A() {
        return new t0(false, B());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public void i(s sVar, boolean z10) {
        sVar.r(z10, 48, this.f49826a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public int m(boolean z10) {
        int i10;
        if (z10) {
            i10 = 4;
        } else {
            i10 = 3;
        }
        int length = this.f49826a.length;
        for (int i11 = 0; i11 < length; i11++) {
            i10 += this.f49826a[i11].d().m(true);
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.w
    public c x() {
        return new m0(r());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.w
    public g y() {
        return ((w) q()).y();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.w
    public r z() {
        return new p0(s());
    }

    public r0(e eVar) {
        super(eVar);
    }
}
