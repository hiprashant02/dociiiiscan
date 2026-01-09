package no;

import com.ironsource.b9;
/* loaded from: classes5.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    private int[] f49311a;

    public h(byte[] bArr) {
        if (bArr.length > 4) {
            int e10 = f.e(bArr, 0);
            int a10 = e.a(e10 - 1);
            if (bArr.length == (e10 * a10) + 4) {
                this.f49311a = new int[e10];
                for (int i10 = 0; i10 < e10; i10++) {
                    this.f49311a[i10] = f.f(bArr, (i10 * a10) + 4, a10);
                }
                if (b(this.f49311a)) {
                    return;
                }
                throw new IllegalArgumentException("invalid encoding");
            }
            throw new IllegalArgumentException("invalid encoding");
        }
        throw new IllegalArgumentException("invalid encoding");
    }

    private boolean b(int[] iArr) {
        int length = iArr.length;
        boolean[] zArr = new boolean[length];
        for (int i10 : iArr) {
            if (i10 < 0 || i10 >= length || zArr[i10]) {
                return false;
            }
            zArr[i10] = true;
        }
        return true;
    }

    public byte[] a() {
        int length = this.f49311a.length;
        int a10 = e.a(length - 1);
        byte[] bArr = new byte[(length * a10) + 4];
        f.a(length, bArr, 0);
        for (int i10 = 0; i10 < length; i10++) {
            f.b(this.f49311a[i10], bArr, (i10 * a10) + 4, a10);
        }
        return bArr;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        return d.b(this.f49311a, ((h) obj).f49311a);
    }

    public int hashCode() {
        return oo.a.s(this.f49311a);
    }

    public String toString() {
        String str = b9.i.f23666d + this.f49311a[0];
        for (int i10 = 1; i10 < this.f49311a.length; i10++) {
            str = str + ", " + this.f49311a[i10];
        }
        return str + b9.i.f23668e;
    }
}
