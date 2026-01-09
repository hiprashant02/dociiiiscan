package tm;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.c;
import wm.h;
/* loaded from: classes5.dex */
public class a implements org.bouncycastle.crypto.a {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f53112a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f53113b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f53114c;

    /* renamed from: d  reason: collision with root package name */
    private int f53115d;

    /* renamed from: e  reason: collision with root package name */
    private org.bouncycastle.crypto.a f53116e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f53117f;

    public a(org.bouncycastle.crypto.a aVar) {
        this.f53116e = aVar;
        int c10 = aVar.c();
        this.f53115d = c10;
        this.f53112a = new byte[c10];
        this.f53113b = new byte[c10];
        this.f53114c = new byte[c10];
    }

    private int e(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int i12 = this.f53115d;
        if (i10 + i12 <= bArr.length) {
            System.arraycopy(bArr, i10, this.f53114c, 0, i12);
            int d10 = this.f53116e.d(bArr, i10, bArr2, i11);
            for (int i13 = 0; i13 < this.f53115d; i13++) {
                int i14 = i11 + i13;
                bArr2[i14] = (byte) (bArr2[i14] ^ this.f53113b[i13]);
            }
            byte[] bArr3 = this.f53113b;
            this.f53113b = this.f53114c;
            this.f53114c = bArr3;
            return d10;
        }
        throw new DataLengthException("input buffer too short");
    }

    private int f(byte[] bArr, int i10, byte[] bArr2, int i11) {
        if (this.f53115d + i10 <= bArr.length) {
            for (int i12 = 0; i12 < this.f53115d; i12++) {
                byte[] bArr3 = this.f53113b;
                bArr3[i12] = (byte) (bArr3[i12] ^ bArr[i10 + i12]);
            }
            int d10 = this.f53116e.d(this.f53113b, 0, bArr2, i11);
            byte[] bArr4 = this.f53113b;
            System.arraycopy(bArr2, i11, bArr4, 0, bArr4.length);
            return d10;
        }
        throw new DataLengthException("input buffer too short");
    }

    @Override // org.bouncycastle.crypto.a
    public String a() {
        return this.f53116e.a() + "/CBC";
    }

    @Override // org.bouncycastle.crypto.a
    public void b(boolean z10, c cVar) {
        org.bouncycastle.crypto.a aVar;
        boolean z11 = this.f53117f;
        this.f53117f = z10;
        if (cVar instanceof h) {
            h hVar = (h) cVar;
            byte[] a10 = hVar.a();
            if (a10.length == this.f53115d) {
                System.arraycopy(a10, 0, this.f53112a, 0, a10.length);
                reset();
                if (hVar.b() != null) {
                    aVar = this.f53116e;
                    cVar = hVar.b();
                } else if (z11 != z10) {
                    throw new IllegalArgumentException("cannot change encrypting state without providing key.");
                } else {
                    return;
                }
            } else {
                throw new IllegalArgumentException("initialisation vector must be the same length as block size");
            }
        } else {
            reset();
            if (cVar != null) {
                aVar = this.f53116e;
            } else if (z11 == z10) {
                return;
            } else {
                throw new IllegalArgumentException("cannot change encrypting state without providing key.");
            }
        }
        aVar.b(z10, cVar);
    }

    @Override // org.bouncycastle.crypto.a
    public int c() {
        return this.f53116e.c();
    }

    @Override // org.bouncycastle.crypto.a
    public int d(byte[] bArr, int i10, byte[] bArr2, int i11) {
        if (this.f53117f) {
            return f(bArr, i10, bArr2, i11);
        }
        return e(bArr, i10, bArr2, i11);
    }

    @Override // org.bouncycastle.crypto.a
    public void reset() {
        byte[] bArr = this.f53112a;
        System.arraycopy(bArr, 0, this.f53113b, 0, bArr.length);
        oo.a.n(this.f53114c, (byte) 0);
        this.f53116e.reset();
    }
}
