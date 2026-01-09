package org.bouncycastle.asn1;
/* loaded from: classes5.dex */
public class k1 extends r {
    public k1(ol.c cVar) {
        super(cVar.d().g("DER"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void v(s sVar, boolean z10, byte[] bArr, int i10, int i11) {
        sVar.p(z10, 4, bArr, i10, i11);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int w(boolean z10, int i10) {
        return s.g(z10, i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public void i(s sVar, boolean z10) {
        sVar.o(z10, 4, this.f49816a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public boolean j() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public int m(boolean z10) {
        return s.g(z10, this.f49816a.length);
    }

    public k1(byte[] bArr) {
        super(bArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.t
    public t p() {
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.t
    public t q() {
        return this;
    }
}
