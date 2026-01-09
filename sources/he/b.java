package he;

import java.util.Arrays;
/* compiled from: BitMatrix.java */
/* loaded from: classes2.dex */
public final class b implements Cloneable {

    /* renamed from: a  reason: collision with root package name */
    private final int f44476a;

    /* renamed from: b  reason: collision with root package name */
    private final int f44477b;

    /* renamed from: c  reason: collision with root package name */
    private final int f44478c;

    /* renamed from: d  reason: collision with root package name */
    private final int[] f44479d;

    public b(int i10) {
        this(i10, i10);
    }

    private String a(String str, String str2, String str3) {
        String str4;
        StringBuilder sb2 = new StringBuilder(this.f44477b * (this.f44476a + 1));
        for (int i10 = 0; i10 < this.f44477b; i10++) {
            for (int i11 = 0; i11 < this.f44476a; i11++) {
                if (e(i11, i10)) {
                    str4 = str;
                } else {
                    str4 = str2;
                }
                sb2.append(str4);
            }
            sb2.append(str3);
        }
        return sb2.toString();
    }

    public void b() {
        int length = this.f44479d.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f44479d[i10] = 0;
        }
    }

    /* renamed from: c */
    public b clone() {
        return new b(this.f44476a, this.f44477b, this.f44478c, (int[]) this.f44479d.clone());
    }

    public void d(int i10, int i11) {
        int i12 = (i11 * this.f44478c) + (i10 / 32);
        int[] iArr = this.f44479d;
        iArr[i12] = (1 << (i10 & 31)) ^ iArr[i12];
    }

    public boolean e(int i10, int i11) {
        if (((this.f44479d[(i11 * this.f44478c) + (i10 / 32)] >>> (i10 & 31)) & 1) != 0) {
            return true;
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f44476a != bVar.f44476a || this.f44477b != bVar.f44477b || this.f44478c != bVar.f44478c || !Arrays.equals(this.f44479d, bVar.f44479d)) {
            return false;
        }
        return true;
    }

    public int[] g() {
        int length = this.f44479d.length - 1;
        while (length >= 0 && this.f44479d[length] == 0) {
            length--;
        }
        if (length < 0) {
            return null;
        }
        int i10 = this.f44478c;
        int i11 = length / i10;
        int i12 = (length % i10) << 5;
        int i13 = 31;
        while ((this.f44479d[length] >>> i13) == 0) {
            i13--;
        }
        return new int[]{i12 + i13, i11};
    }

    public int[] h() {
        int i10 = this.f44476a;
        int i11 = this.f44477b;
        int i12 = -1;
        int i13 = -1;
        for (int i14 = 0; i14 < this.f44477b; i14++) {
            int i15 = 0;
            while (true) {
                int i16 = this.f44478c;
                if (i15 < i16) {
                    int i17 = this.f44479d[(i16 * i14) + i15];
                    if (i17 != 0) {
                        if (i14 < i11) {
                            i11 = i14;
                        }
                        if (i14 > i13) {
                            i13 = i14;
                        }
                        int i18 = i15 << 5;
                        if (i18 < i10) {
                            int i19 = 0;
                            while ((i17 << (31 - i19)) == 0) {
                                i19++;
                            }
                            int i20 = i19 + i18;
                            if (i20 < i10) {
                                i10 = i20;
                            }
                        }
                        if (i18 + 31 > i12) {
                            int i21 = 31;
                            while ((i17 >>> i21) == 0) {
                                i21--;
                            }
                            int i22 = i18 + i21;
                            if (i22 > i12) {
                                i12 = i22;
                            }
                        }
                    }
                    i15++;
                }
            }
        }
        if (i12 < i10 || i13 < i11) {
            return null;
        }
        return new int[]{i10, i11, (i12 - i10) + 1, (i13 - i11) + 1};
    }

    public int hashCode() {
        int i10 = this.f44476a;
        return (((((((i10 * 31) + i10) * 31) + this.f44477b) * 31) + this.f44478c) * 31) + Arrays.hashCode(this.f44479d);
    }

    public int i() {
        return this.f44477b;
    }

    public a j(int i10, a aVar) {
        if (aVar != null && aVar.l() >= this.f44476a) {
            aVar.d();
        } else {
            aVar = new a(this.f44476a);
        }
        int i11 = i10 * this.f44478c;
        for (int i12 = 0; i12 < this.f44478c; i12++) {
            aVar.s(i12 << 5, this.f44479d[i11 + i12]);
        }
        return aVar;
    }

    public int[] k() {
        int[] iArr;
        int i10 = 0;
        while (true) {
            iArr = this.f44479d;
            if (i10 >= iArr.length || iArr[i10] != 0) {
                break;
            }
            i10++;
        }
        if (i10 == iArr.length) {
            return null;
        }
        int i11 = this.f44478c;
        int i12 = i10 / i11;
        int i13 = (i10 % i11) << 5;
        int i14 = iArr[i10];
        int i15 = 0;
        while ((i14 << (31 - i15)) == 0) {
            i15++;
        }
        return new int[]{i13 + i15, i12};
    }

    public int l() {
        return this.f44476a;
    }

    public void m() {
        int l10 = l();
        int i10 = i();
        a aVar = new a(l10);
        a aVar2 = new a(l10);
        for (int i11 = 0; i11 < (i10 + 1) / 2; i11++) {
            aVar = j(i11, aVar);
            int i12 = (i10 - 1) - i11;
            aVar2 = j(i12, aVar2);
            aVar.q();
            aVar2.q();
            q(i11, aVar2);
            q(i12, aVar);
        }
    }

    public void o(int i10, int i11) {
        int i12 = (i11 * this.f44478c) + (i10 / 32);
        int[] iArr = this.f44479d;
        iArr[i12] = (1 << (i10 & 31)) | iArr[i12];
    }

    public void p(int i10, int i11, int i12, int i13) {
        if (i11 >= 0 && i10 >= 0) {
            if (i13 > 0 && i12 > 0) {
                int i14 = i12 + i10;
                int i15 = i13 + i11;
                if (i15 <= this.f44477b && i14 <= this.f44476a) {
                    while (i11 < i15) {
                        int i16 = this.f44478c * i11;
                        for (int i17 = i10; i17 < i14; i17++) {
                            int[] iArr = this.f44479d;
                            int i18 = (i17 / 32) + i16;
                            iArr[i18] = iArr[i18] | (1 << (i17 & 31));
                        }
                        i11++;
                    }
                    return;
                }
                throw new IllegalArgumentException("The region must fit inside the matrix");
            }
            throw new IllegalArgumentException("Height and width must be at least 1");
        }
        throw new IllegalArgumentException("Left and top must be nonnegative");
    }

    public void q(int i10, a aVar) {
        int[] i11 = aVar.i();
        int[] iArr = this.f44479d;
        int i12 = this.f44478c;
        System.arraycopy(i11, 0, iArr, i10 * i12, i12);
    }

    public String r(String str, String str2) {
        return a(str, str2, "\n");
    }

    public String toString() {
        return r("X ", "  ");
    }

    public b(int i10, int i11) {
        if (i10 > 0 && i11 > 0) {
            this.f44476a = i10;
            this.f44477b = i11;
            int i12 = (i10 + 31) / 32;
            this.f44478c = i12;
            this.f44479d = new int[i12 * i11];
            return;
        }
        throw new IllegalArgumentException("Both dimensions must be greater than 0");
    }

    private b(int i10, int i11, int i12, int[] iArr) {
        this.f44476a = i10;
        this.f44477b = i11;
        this.f44478c = i12;
        this.f44479d = iArr;
    }
}
