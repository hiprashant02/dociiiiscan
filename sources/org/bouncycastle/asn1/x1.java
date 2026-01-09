package org.bouncycastle.asn1;
/* loaded from: classes5.dex */
public class x1 extends c {
    /* JADX INFO: Access modifiers changed from: package-private */
    public x1(byte[] bArr, boolean z10) {
        super(bArr, z10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void w(s sVar, boolean z10, byte b10, byte[] bArr, int i10, int i11) {
        sVar.n(z10, 3, b10, bArr, i10, i11);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void x(s sVar, boolean z10, byte[] bArr, int i10, int i11) {
        sVar.p(z10, 3, bArr, i10, i11);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int y(boolean z10, int i10) {
        return s.g(z10, i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public void i(s sVar, boolean z10) {
        sVar.o(z10, 3, this.f49724a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public boolean j() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public int m(boolean z10) {
        return s.g(z10, this.f49724a.length);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.c, org.bouncycastle.asn1.t
    public t q() {
        return this;
    }
}
