package co;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    private final org.bouncycastle.crypto.f f8216a;

    /* renamed from: b  reason: collision with root package name */
    private final int f8217b;

    /* JADX INFO: Access modifiers changed from: protected */
    public h(org.bouncycastle.asn1.q qVar, int i10) {
        if (qVar != null) {
            this.f8216a = f.a(qVar);
            this.f8217b = i10;
            return;
        }
        throw new NullPointerException("digest == null");
    }

    private byte[] d(int i10, byte[] bArr, byte[] bArr2) {
        byte[] q10 = a0.q(i10, this.f8217b);
        this.f8216a.e(q10, 0, q10.length);
        this.f8216a.e(bArr, 0, bArr.length);
        this.f8216a.e(bArr2, 0, bArr2.length);
        int i11 = this.f8217b;
        byte[] bArr3 = new byte[i11];
        org.bouncycastle.crypto.f fVar = this.f8216a;
        if (fVar instanceof org.bouncycastle.crypto.h) {
            ((org.bouncycastle.crypto.h) fVar).f(bArr3, 0, i11);
        } else {
            fVar.b(bArr3, 0);
        }
        return bArr3;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public byte[] a(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int i10 = this.f8217b;
        if (length == i10) {
            if (bArr2.length == i10) {
                return d(0, bArr, bArr2);
            }
            throw new IllegalArgumentException("wrong in length");
        }
        throw new IllegalArgumentException("wrong key length");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public byte[] b(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int i10 = this.f8217b;
        if (length == i10) {
            if (bArr2.length == i10 * 2) {
                return d(1, bArr, bArr2);
            }
            throw new IllegalArgumentException("wrong in length");
        }
        throw new IllegalArgumentException("wrong key length");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public byte[] c(byte[] bArr, byte[] bArr2) {
        if (bArr.length == this.f8217b) {
            if (bArr2.length == 32) {
                return d(3, bArr, bArr2);
            }
            throw new IllegalArgumentException("wrong address length");
        }
        throw new IllegalArgumentException("wrong key length");
    }
}
