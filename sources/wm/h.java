package wm;
/* loaded from: classes5.dex */
public class h implements org.bouncycastle.crypto.c {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f54441a;

    /* renamed from: b  reason: collision with root package name */
    private org.bouncycastle.crypto.c f54442b;

    public h(org.bouncycastle.crypto.c cVar, byte[] bArr) {
        this(cVar, bArr, 0, bArr.length);
    }

    public byte[] a() {
        return this.f54441a;
    }

    public org.bouncycastle.crypto.c b() {
        return this.f54442b;
    }

    public h(org.bouncycastle.crypto.c cVar, byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11];
        this.f54441a = bArr2;
        this.f54442b = cVar;
        System.arraycopy(bArr, i10, bArr2, 0, i11);
    }
}
