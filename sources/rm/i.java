package rm;
/* loaded from: classes5.dex */
public class i extends b {
    public i(int i10) {
        super(r(i10));
    }

    private static int r(int i10) {
        if (i10 != 224 && i10 != 256 && i10 != 384 && i10 != 512) {
            throw new IllegalArgumentException("'bitLength' " + i10 + " not supported for SHA-3");
        }
        return i10;
    }

    @Override // org.bouncycastle.crypto.f
    public String a() {
        return "SHA3-" + this.f52033e;
    }

    @Override // rm.b, org.bouncycastle.crypto.f
    public int b(byte[] bArr, int i10) {
        l(2, 2);
        return super.b(bArr, i10);
    }
}
