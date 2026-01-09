package wm;
/* loaded from: classes5.dex */
public class g implements org.bouncycastle.crypto.c {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f54440a;

    public g(byte[] bArr) {
        this(bArr, 0, bArr.length);
    }

    public byte[] a() {
        return this.f54440a;
    }

    public g(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11];
        this.f54440a = bArr2;
        System.arraycopy(bArr, i10, bArr2, 0, i11);
    }
}
