package sn;
/* loaded from: classes5.dex */
class n {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f52732a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f52733b;

    /* renamed from: c  reason: collision with root package name */
    private final org.bouncycastle.crypto.f f52734c;

    /* renamed from: d  reason: collision with root package name */
    private int f52735d;

    /* renamed from: e  reason: collision with root package name */
    private int f52736e;

    public n(byte[] bArr, byte[] bArr2, org.bouncycastle.crypto.f fVar) {
        this.f52732a = bArr;
        this.f52733b = bArr2;
        this.f52734c = fVar;
    }

    public void a(byte[] bArr, boolean z10, int i10) {
        b(bArr, i10);
        if (z10) {
            this.f52736e++;
        }
    }

    public byte[] b(byte[] bArr, int i10) {
        if (bArr.length >= this.f52734c.d()) {
            org.bouncycastle.crypto.f fVar = this.f52734c;
            byte[] bArr2 = this.f52732a;
            fVar.e(bArr2, 0, bArr2.length);
            this.f52734c.c((byte) (this.f52735d >>> 24));
            this.f52734c.c((byte) (this.f52735d >>> 16));
            this.f52734c.c((byte) (this.f52735d >>> 8));
            this.f52734c.c((byte) this.f52735d);
            this.f52734c.c((byte) (this.f52736e >>> 8));
            this.f52734c.c((byte) this.f52736e);
            this.f52734c.c((byte) -1);
            org.bouncycastle.crypto.f fVar2 = this.f52734c;
            byte[] bArr3 = this.f52733b;
            fVar2.e(bArr3, 0, bArr3.length);
            this.f52734c.b(bArr, i10);
            return bArr;
        }
        throw new IllegalArgumentException("target length is less than digest size.");
    }

    public void c(int i10) {
        this.f52736e = i10;
    }

    public void d(int i10) {
        this.f52735d = i10;
    }
}
