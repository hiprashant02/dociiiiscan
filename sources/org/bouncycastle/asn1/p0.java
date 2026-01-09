package org.bouncycastle.asn1;
/* loaded from: classes5.dex */
public class p0 extends r {

    /* renamed from: d  reason: collision with root package name */
    private final int f49804d;

    /* renamed from: e  reason: collision with root package name */
    private final r[] f49805e;

    public p0(byte[] bArr) {
        this(bArr, 1000);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] v(r[] rVarArr) {
        int length = rVarArr.length;
        if (length != 0) {
            if (length != 1) {
                int i10 = 0;
                for (r rVar : rVarArr) {
                    i10 += rVar.f49816a.length;
                }
                byte[] bArr = new byte[i10];
                int i11 = 0;
                for (r rVar2 : rVarArr) {
                    byte[] bArr2 = rVar2.f49816a;
                    System.arraycopy(bArr2, 0, bArr, i11, bArr2.length);
                    i11 += bArr2.length;
                }
                return bArr;
            }
            return rVarArr[0].f49816a;
        }
        return r.f49815c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public void i(s sVar, boolean z10) {
        if (!j()) {
            byte[] bArr = this.f49816a;
            k1.v(sVar, z10, bArr, 0, bArr.length);
            return;
        }
        sVar.s(z10, 36);
        sVar.i(128);
        r[] rVarArr = this.f49805e;
        if (rVarArr != null) {
            sVar.w(rVarArr);
        } else {
            int i10 = 0;
            while (true) {
                byte[] bArr2 = this.f49816a;
                if (i10 >= bArr2.length) {
                    break;
                }
                int min = Math.min(bArr2.length - i10, this.f49804d);
                k1.v(sVar, true, this.f49816a, i10, min);
                i10 += min;
            }
        }
        sVar.i(0);
        sVar.i(0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public boolean j() {
        if (this.f49805e == null && this.f49816a.length <= this.f49804d) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public int m(boolean z10) {
        int i10;
        if (!j()) {
            return k1.w(z10, this.f49816a.length);
        }
        if (z10) {
            i10 = 4;
        } else {
            i10 = 3;
        }
        if (this.f49805e != null) {
            int i11 = 0;
            while (true) {
                r[] rVarArr = this.f49805e;
                if (i11 < rVarArr.length) {
                    i10 += rVarArr[i11].m(true);
                    i11++;
                } else {
                    return i10;
                }
            }
        } else {
            int length = this.f49816a.length;
            int i12 = this.f49804d;
            int i13 = length / i12;
            int w10 = i10 + (k1.w(true, i12) * i13);
            int length2 = this.f49816a.length - (i13 * this.f49804d);
            if (length2 > 0) {
                return w10 + k1.w(true, length2);
            }
            return w10;
        }
    }

    public p0(byte[] bArr, int i10) {
        this(bArr, null, i10);
    }

    private p0(byte[] bArr, r[] rVarArr, int i10) {
        super(bArr);
        this.f49805e = rVarArr;
        this.f49804d = i10;
    }

    public p0(r[] rVarArr) {
        this(rVarArr, 1000);
    }

    public p0(r[] rVarArr, int i10) {
        this(v(rVarArr), rVarArr, i10);
    }
}
