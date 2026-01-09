package qn;
/* loaded from: classes5.dex */
public class g extends e {

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f51240c;

    public g(f fVar, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        super(true, fVar);
        byte[] bArr6 = new byte[bArr.length + bArr2.length + bArr3.length + bArr4.length + bArr5.length];
        this.f51240c = bArr6;
        System.arraycopy(bArr, 0, bArr6, 0, bArr.length);
        int length = bArr.length + 0;
        System.arraycopy(bArr2, 0, bArr6, length, bArr2.length);
        int length2 = length + bArr2.length;
        System.arraycopy(bArr3, 0, bArr6, length2, bArr3.length);
        int length3 = length2 + bArr3.length;
        System.arraycopy(bArr4, 0, bArr6, length3, bArr4.length);
        System.arraycopy(bArr5, 0, bArr6, length3 + bArr4.length, bArr5.length);
    }

    public byte[] b() {
        return oo.a.m(this.f51240c, (a().b() * 2) + 40, this.f51240c.length - 32);
    }

    public byte[] c() {
        return oo.a.m(this.f51240c, 32, 40);
    }

    public byte[] d() {
        return oo.a.m(this.f51240c, 0, 32);
    }

    public byte[] e() {
        return oo.a.m(this.f51240c, 40, (a().b() * 2) + 40);
    }

    public byte[] f() {
        byte[] bArr = this.f51240c;
        return oo.a.m(bArr, bArr.length - 32, bArr.length);
    }

    public byte[] g() {
        d a10 = a().a();
        byte[] bArr = new byte[a10.d()];
        a10.c(this.f51240c);
        return bArr;
    }

    public byte[] getEncoded() {
        return oo.a.e(this.f51240c);
    }
}
