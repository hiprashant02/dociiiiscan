package vm;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import wm.i;
/* loaded from: classes5.dex */
public class c extends org.bouncycastle.crypto.b {

    /* renamed from: g  reason: collision with root package name */
    a f53999g;

    public c(org.bouncycastle.crypto.a aVar) {
        this(aVar, new b());
    }

    public int c(byte[] bArr, int i10) {
        int a10;
        int i11;
        int c10 = this.f49872d.c();
        if (this.f49871c) {
            if (this.f49870b == c10) {
                if ((c10 * 2) + i10 <= bArr.length) {
                    i11 = this.f49872d.d(this.f49869a, 0, bArr, i10);
                    this.f49870b = 0;
                } else {
                    b();
                    throw new OutputLengthException("output buffer too short");
                }
            } else {
                i11 = 0;
            }
            this.f53999g.c(this.f49869a, this.f49870b);
            a10 = i11 + this.f49872d.d(this.f49869a, 0, bArr, i10 + i11);
        } else if (this.f49870b == c10) {
            org.bouncycastle.crypto.a aVar = this.f49872d;
            byte[] bArr2 = this.f49869a;
            int d10 = aVar.d(bArr2, 0, bArr2, 0);
            this.f49870b = 0;
            try {
                a10 = d10 - this.f53999g.a(this.f49869a);
                System.arraycopy(this.f49869a, 0, bArr, i10, a10);
            } finally {
                b();
            }
        } else {
            b();
            throw new DataLengthException("last block incomplete in decryption");
        }
        return a10;
    }

    public int d(int i10) {
        int i11 = i10 + this.f49870b;
        byte[] bArr = this.f49869a;
        int length = i11 % bArr.length;
        if (length == 0) {
            if (!this.f49871c) {
                return i11;
            }
        } else {
            i11 -= length;
        }
        return i11 + bArr.length;
    }

    public int e(int i10) {
        int i11 = i10 + this.f49870b;
        byte[] bArr = this.f49869a;
        int length = i11 % bArr.length;
        if (length == 0) {
            return Math.max(0, i11 - bArr.length);
        }
        return i11 - length;
    }

    public void f(boolean z10, org.bouncycastle.crypto.c cVar) {
        org.bouncycastle.crypto.a aVar;
        this.f49871c = z10;
        b();
        if (cVar instanceof i) {
            i iVar = (i) cVar;
            this.f53999g.b(iVar.b());
            aVar = this.f49872d;
            cVar = iVar.a();
        } else {
            this.f53999g.b(null);
            aVar = this.f49872d;
        }
        aVar.b(z10, cVar);
    }

    public int g(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        if (i11 >= 0) {
            int a10 = a();
            int e10 = e(i11);
            if (e10 > 0 && e10 + i12 > bArr2.length) {
                throw new OutputLengthException("output buffer too short");
            }
            byte[] bArr3 = this.f49869a;
            int length = bArr3.length;
            int i13 = this.f49870b;
            int i14 = length - i13;
            int i15 = 0;
            if (i11 > i14) {
                System.arraycopy(bArr, i10, bArr3, i13, i14);
                this.f49870b = 0;
                i11 -= i14;
                i10 += i14;
                i15 = this.f49872d.d(this.f49869a, 0, bArr2, i12) + 0;
                while (i11 > this.f49869a.length) {
                    i15 += this.f49872d.d(bArr, i10, bArr2, i12 + i15);
                    i11 -= a10;
                    i10 += a10;
                }
            }
            System.arraycopy(bArr, i10, this.f49869a, this.f49870b, i11);
            this.f49870b += i11;
            return i15;
        }
        throw new IllegalArgumentException("Can't have a negative input length!");
    }

    public c(org.bouncycastle.crypto.a aVar, a aVar2) {
        this.f49872d = aVar;
        this.f53999g = aVar2;
        this.f49869a = new byte[aVar.c()];
        this.f49870b = 0;
    }
}
