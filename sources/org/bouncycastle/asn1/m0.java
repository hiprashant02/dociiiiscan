package org.bouncycastle.asn1;
/* loaded from: classes5.dex */
public class m0 extends c {

    /* renamed from: d  reason: collision with root package name */
    private final int f49789d;

    /* renamed from: e  reason: collision with root package name */
    private final c[] f49790e;

    public m0(byte[] bArr, int i10) {
        this(bArr, i10, 1000);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] w(c[] cVarArr) {
        int length = cVarArr.length;
        if (length != 0) {
            if (length != 1) {
                int i10 = length - 1;
                int i11 = 0;
                for (int i12 = 0; i12 < i10; i12++) {
                    byte[] bArr = cVarArr[i12].f49724a;
                    if (bArr[0] == 0) {
                        i11 += bArr.length - 1;
                    } else {
                        throw new IllegalArgumentException("only the last nested bitstring can have padding");
                    }
                }
                byte[] bArr2 = cVarArr[i10].f49724a;
                byte b10 = bArr2[0];
                byte[] bArr3 = new byte[i11 + bArr2.length];
                bArr3[0] = b10;
                int i13 = 1;
                for (c cVar : cVarArr) {
                    byte[] bArr4 = cVar.f49724a;
                    int length2 = bArr4.length - 1;
                    System.arraycopy(bArr4, 1, bArr3, i13, length2);
                    i13 += length2;
                }
                return bArr3;
            }
            return cVarArr[0].f49724a;
        }
        return new byte[]{0};
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public void i(s sVar, boolean z10) {
        if (!j()) {
            byte[] bArr = this.f49724a;
            x1.x(sVar, z10, bArr, 0, bArr.length);
            return;
        }
        sVar.s(z10, 35);
        sVar.i(128);
        c[] cVarArr = this.f49790e;
        if (cVarArr != null) {
            sVar.w(cVarArr);
        } else {
            byte[] bArr2 = this.f49724a;
            if (bArr2.length >= 2) {
                byte b10 = bArr2[0];
                int length = bArr2.length;
                int i10 = length - 1;
                int i11 = this.f49789d - 1;
                while (i10 > i11) {
                    x1.w(sVar, true, (byte) 0, this.f49724a, length - i10, i11);
                    i10 -= i11;
                }
                x1.w(sVar, true, b10, this.f49724a, length - i10, i10);
            }
        }
        sVar.i(0);
        sVar.i(0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public boolean j() {
        if (this.f49790e == null && this.f49724a.length <= this.f49789d) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public int m(boolean z10) {
        int i10;
        if (!j()) {
            return x1.y(z10, this.f49724a.length);
        }
        if (z10) {
            i10 = 4;
        } else {
            i10 = 3;
        }
        if (this.f49790e != null) {
            int i11 = 0;
            while (true) {
                c[] cVarArr = this.f49790e;
                if (i11 < cVarArr.length) {
                    i10 += cVarArr[i11].m(true);
                    i11++;
                } else {
                    return i10;
                }
            }
        } else {
            byte[] bArr = this.f49724a;
            if (bArr.length >= 2) {
                int i12 = this.f49789d;
                int length = (bArr.length - 2) / (i12 - 1);
                return i10 + (x1.y(true, i12) * length) + x1.y(true, this.f49724a.length - (length * (this.f49789d - 1)));
            }
            return i10;
        }
    }

    public m0(byte[] bArr, int i10, int i11) {
        super(bArr, i10);
        this.f49790e = null;
        this.f49789d = i11;
    }

    public m0(c[] cVarArr) {
        this(cVarArr, 1000);
    }

    public m0(c[] cVarArr, int i10) {
        super(w(cVarArr), false);
        this.f49790e = cVarArr;
        this.f49789d = i10;
    }
}
