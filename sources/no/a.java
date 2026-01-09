package no;

import com.inmobi.commons.core.configs.AdConfig;
import java.lang.reflect.Array;
import org.opencv.android.LoaderCallbackInterface;
/* loaded from: classes5.dex */
public class a extends g {

    /* renamed from: c  reason: collision with root package name */
    private int[][] f49298c;

    /* renamed from: d  reason: collision with root package name */
    private int f49299d;

    public a(int i10, int[][] iArr) {
        int[] iArr2 = iArr[0];
        if (iArr2.length != ((i10 + 31) >> 5)) {
            throw new ArithmeticException("Int array does not match given number of columns.");
        }
        this.f49310b = i10;
        this.f49309a = iArr.length;
        this.f49299d = iArr2.length;
        int i11 = i10 & 31;
        int i12 = i11 == 0 ? -1 : (1 << i11) - 1;
        for (int i13 = 0; i13 < this.f49309a; i13++) {
            int[] iArr3 = iArr[i13];
            int i14 = this.f49299d - 1;
            iArr3[i14] = iArr3[i14] & i12;
        }
        this.f49298c = iArr;
    }

    public byte[] c() {
        int i10 = this.f49309a;
        int i11 = 8;
        byte[] bArr = new byte[(((this.f49310b + 7) >>> 3) * i10) + 8];
        f.a(i10, bArr, 0);
        f.a(this.f49310b, bArr, 4);
        int i12 = this.f49310b;
        int i13 = i12 >>> 5;
        int i14 = i12 & 31;
        for (int i15 = 0; i15 < this.f49309a; i15++) {
            int i16 = 0;
            while (i16 < i13) {
                f.a(this.f49298c[i15][i16], bArr, i11);
                i16++;
                i11 += 4;
            }
            int i17 = 0;
            while (i17 < i14) {
                bArr[i11] = (byte) ((this.f49298c[i15][i13] >>> i17) & LoaderCallbackInterface.INIT_FAILED);
                i17 += 8;
                i11++;
            }
        }
        return bArr;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f49309a != aVar.f49309a || this.f49310b != aVar.f49310b || this.f49299d != aVar.f49299d) {
            return false;
        }
        for (int i10 = 0; i10 < this.f49309a; i10++) {
            if (!d.b(this.f49298c[i10], aVar.f49298c[i10])) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int i10 = (((this.f49309a * 31) + this.f49310b) * 31) + this.f49299d;
        for (int i11 = 0; i11 < this.f49309a; i11++) {
            i10 = (i10 * 31) + oo.a.s(this.f49298c[i11]);
        }
        return i10;
    }

    public String toString() {
        int i10 = this.f49310b & 31;
        int i11 = this.f49299d;
        if (i10 != 0) {
            i11--;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i12 = 0; i12 < this.f49309a; i12++) {
            stringBuffer.append(i12 + ": ");
            for (int i13 = 0; i13 < i11; i13++) {
                int i14 = this.f49298c[i12][i13];
                for (int i15 = 0; i15 < 32; i15++) {
                    if (((i14 >>> i15) & 1) == 0) {
                        stringBuffer.append('0');
                    } else {
                        stringBuffer.append('1');
                    }
                }
                stringBuffer.append(' ');
            }
            int i16 = this.f49298c[i12][this.f49299d - 1];
            for (int i17 = 0; i17 < i10; i17++) {
                if (((i16 >>> i17) & 1) == 0) {
                    stringBuffer.append('0');
                } else {
                    stringBuffer.append('1');
                }
            }
            stringBuffer.append('\n');
        }
        return stringBuffer.toString();
    }

    public a(a aVar) {
        this.f49310b = aVar.a();
        this.f49309a = aVar.b();
        this.f49299d = aVar.f49299d;
        this.f49298c = new int[aVar.f49298c.length];
        int i10 = 0;
        while (true) {
            int[][] iArr = this.f49298c;
            if (i10 >= iArr.length) {
                return;
            }
            iArr[i10] = d.a(aVar.f49298c[i10]);
            i10++;
        }
    }

    public a(byte[] bArr) {
        if (bArr.length < 9) {
            throw new ArithmeticException("given array is not an encoded matrix over GF(2)");
        }
        this.f49309a = f.e(bArr, 0);
        int e10 = f.e(bArr, 4);
        this.f49310b = e10;
        int i10 = this.f49309a;
        int i11 = ((e10 + 7) >>> 3) * i10;
        if (i10 > 0) {
            int i12 = 8;
            if (i11 == bArr.length - 8) {
                int i13 = (e10 + 31) >>> 5;
                this.f49299d = i13;
                this.f49298c = (int[][]) Array.newInstance(Integer.TYPE, i10, i13);
                int i14 = this.f49310b;
                int i15 = i14 >> 5;
                int i16 = i14 & 31;
                for (int i17 = 0; i17 < this.f49309a; i17++) {
                    int i18 = 0;
                    while (i18 < i15) {
                        this.f49298c[i17][i18] = f.e(bArr, i12);
                        i18++;
                        i12 += 4;
                    }
                    int i19 = 0;
                    while (i19 < i16) {
                        int[] iArr = this.f49298c[i17];
                        iArr[i15] = ((bArr[i12] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << i19) ^ iArr[i15];
                        i19 += 8;
                        i12++;
                    }
                }
                return;
            }
        }
        throw new ArithmeticException("given array is not an encoded matrix over GF(2)");
    }
}
