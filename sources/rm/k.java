package rm;
/* loaded from: classes5.dex */
public class k extends b implements org.bouncycastle.crypto.h {
    public k(int i10) {
        super(r(i10));
    }

    private static int r(int i10) {
        if (i10 != 128 && i10 != 256) {
            throw new IllegalArgumentException("'bitLength' " + i10 + " not supported for SHAKE");
        }
        return i10;
    }

    @Override // org.bouncycastle.crypto.f
    public String a() {
        return "SHAKE" + this.f52033e;
    }

    @Override // rm.b, org.bouncycastle.crypto.f
    public int b(byte[] bArr, int i10) {
        return f(bArr, i10, d());
    }

    @Override // rm.b, org.bouncycastle.crypto.f
    public int d() {
        return this.f52033e / 4;
    }

    @Override // org.bouncycastle.crypto.h
    public int f(byte[] bArr, int i10, int i11) {
        int s10 = s(bArr, i10, i11);
        p();
        return s10;
    }

    public int s(byte[] bArr, int i10, int i11) {
        if (!this.f52034f) {
            l(15, 4);
        }
        q(bArr, i10, i11 * 8);
        return i11;
    }
}
