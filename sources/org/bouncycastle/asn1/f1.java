package org.bouncycastle.asn1;
/* loaded from: classes5.dex */
public class f1 extends i {
    public f1(byte[] bArr) {
        super(bArr);
    }

    private byte[] C() {
        byte[] bArr = this.f49761a;
        if (bArr[bArr.length - 1] == 90) {
            if (!y()) {
                byte[] bArr2 = this.f49761a;
                byte[] bArr3 = new byte[bArr2.length + 4];
                System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length - 1);
                System.arraycopy(oo.j.e("0000Z"), 0, bArr3, this.f49761a.length - 1, 5);
                return bArr3;
            } else if (!z()) {
                byte[] bArr4 = this.f49761a;
                byte[] bArr5 = new byte[bArr4.length + 2];
                System.arraycopy(bArr4, 0, bArr5, 0, bArr4.length - 1);
                System.arraycopy(oo.j.e("00Z"), 0, bArr5, this.f49761a.length - 1, 3);
                return bArr5;
            } else if (x()) {
                int length = this.f49761a.length - 2;
                while (length > 0 && this.f49761a[length] == 48) {
                    length--;
                }
                byte[] bArr6 = this.f49761a;
                if (bArr6[length] == 46) {
                    byte[] bArr7 = new byte[length + 1];
                    System.arraycopy(bArr6, 0, bArr7, 0, length);
                    bArr7[length] = 90;
                    return bArr7;
                }
                byte[] bArr8 = new byte[length + 2];
                int i10 = length + 1;
                System.arraycopy(bArr6, 0, bArr8, 0, i10);
                bArr8[i10] = 90;
                return bArr8;
            } else {
                return this.f49761a;
            }
        }
        return bArr;
    }

    @Override // org.bouncycastle.asn1.i, org.bouncycastle.asn1.t
    void i(s sVar, boolean z10) {
        sVar.o(z10, 24, C());
    }

    @Override // org.bouncycastle.asn1.i, org.bouncycastle.asn1.t
    int m(boolean z10) {
        return s.g(z10, C().length);
    }

    @Override // org.bouncycastle.asn1.i, org.bouncycastle.asn1.t
    t p() {
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public t q() {
        return this;
    }
}
