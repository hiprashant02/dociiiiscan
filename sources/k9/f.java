package k9;

import com.ironsource.io;
/* compiled from: NumberOutput.java */
/* loaded from: classes2.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    private static int f47536a = 1000000;

    /* renamed from: b  reason: collision with root package name */
    private static int f47537b = 1000000000;

    /* renamed from: c  reason: collision with root package name */
    private static long f47538c = 10000000000L;

    /* renamed from: d  reason: collision with root package name */
    private static long f47539d = 1000;

    /* renamed from: e  reason: collision with root package name */
    private static long f47540e = -2147483648L;

    /* renamed from: f  reason: collision with root package name */
    private static long f47541f = 2147483647L;

    /* renamed from: g  reason: collision with root package name */
    static final String f47542g = String.valueOf(Long.MIN_VALUE);

    /* renamed from: h  reason: collision with root package name */
    private static final char[] f47543h = new char[4000];

    /* renamed from: i  reason: collision with root package name */
    private static final char[] f47544i = new char[4000];

    /* renamed from: j  reason: collision with root package name */
    private static final byte[] f47545j;

    /* renamed from: k  reason: collision with root package name */
    private static final String[] f47546k;

    /* renamed from: l  reason: collision with root package name */
    private static final String[] f47547l;

    static {
        char c10;
        char c11;
        int i10 = 0;
        for (int i11 = 0; i11 < 10; i11++) {
            char c12 = (char) (i11 + 48);
            if (i11 == 0) {
                c10 = 0;
            } else {
                c10 = c12;
            }
            for (int i12 = 0; i12 < 10; i12++) {
                char c13 = (char) (i12 + 48);
                if (i11 == 0 && i12 == 0) {
                    c11 = 0;
                } else {
                    c11 = c13;
                }
                for (int i13 = 0; i13 < 10; i13++) {
                    char c14 = (char) (i13 + 48);
                    char[] cArr = f47543h;
                    cArr[i10] = c10;
                    int i14 = i10 + 1;
                    cArr[i14] = c11;
                    int i15 = i10 + 2;
                    cArr[i15] = c14;
                    char[] cArr2 = f47544i;
                    cArr2[i10] = c12;
                    cArr2[i14] = c13;
                    cArr2[i15] = c14;
                    i10 += 4;
                }
            }
        }
        f47545j = new byte[4000];
        for (int i16 = 0; i16 < 4000; i16++) {
            f47545j[i16] = (byte) f47544i[i16];
        }
        f47546k = new String[]{"0", "1", "2", com.vungle.ads.internal.e.AD_VISIBILITY_VISIBLE_LATER, "4", "5", "6", io.f24811e, "8", "9", "10"};
        f47547l = new String[]{"-1", "-2", "-3", "-4", "-5", "-6", "-7", "-8", "-9", "-10"};
    }

    private static int a(long j10) {
        int i10 = 10;
        for (long j11 = f47538c; j10 >= j11 && i10 != 19; j11 = (j11 << 1) + (j11 << 3)) {
            i10++;
        }
        return i10;
    }

    private static int b(int i10, byte[] bArr, int i11) {
        int i12 = i10 << 2;
        int i13 = i11 + 1;
        byte[] bArr2 = f47545j;
        int i14 = i12 + 1;
        bArr[i11] = bArr2[i12];
        int i15 = i13 + 1;
        bArr[i13] = bArr2[i14];
        int i16 = i15 + 1;
        bArr[i15] = bArr2[i14 + 1];
        return i16;
    }

    private static int c(int i10, char[] cArr, int i11) {
        int i12 = i10 << 2;
        int i13 = i11 + 1;
        char[] cArr2 = f47544i;
        int i14 = i12 + 1;
        cArr[i11] = cArr2[i12];
        int i15 = i13 + 1;
        cArr[i13] = cArr2[i14];
        int i16 = i15 + 1;
        cArr[i15] = cArr2[i14 + 1];
        return i16;
    }

    private static int d(int i10, byte[] bArr, int i11) {
        int i12 = i10 << 2;
        char[] cArr = f47543h;
        int i13 = i12 + 1;
        char c10 = cArr[i12];
        if (c10 != 0) {
            bArr[i11] = (byte) c10;
            i11++;
        }
        int i14 = i13 + 1;
        char c11 = cArr[i13];
        if (c11 != 0) {
            bArr[i11] = (byte) c11;
            i11++;
        }
        int i15 = i11 + 1;
        bArr[i11] = (byte) cArr[i14];
        return i15;
    }

    private static int e(int i10, char[] cArr, int i11) {
        int i12 = i10 << 2;
        char[] cArr2 = f47543h;
        int i13 = i12 + 1;
        char c10 = cArr2[i12];
        if (c10 != 0) {
            cArr[i11] = c10;
            i11++;
        }
        int i14 = i13 + 1;
        char c11 = cArr2[i13];
        if (c11 != 0) {
            cArr[i11] = c11;
            i11++;
        }
        int i15 = i11 + 1;
        cArr[i11] = cArr2[i14];
        return i15;
    }

    public static int f(int i10, byte[] bArr, int i11) {
        boolean z10;
        int d10;
        int i12;
        if (i10 < 0) {
            if (i10 == Integer.MIN_VALUE) {
                return h(i10, bArr, i11);
            }
            bArr[i11] = 45;
            i10 = -i10;
            i11++;
        }
        if (i10 < f47536a) {
            if (i10 < 1000) {
                if (i10 < 10) {
                    int i13 = i11 + 1;
                    bArr[i11] = (byte) (i10 + 48);
                    return i13;
                }
                return d(i10, bArr, i11);
            }
            int i14 = i10 / 1000;
            return b(i10 - (i14 * 1000), bArr, d(i14, bArr, i11));
        }
        int i15 = f47537b;
        if (i10 >= i15) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i10 -= i15;
            if (i10 >= i15) {
                i10 -= i15;
                i12 = i11 + 1;
                bArr[i11] = 50;
            } else {
                i12 = i11 + 1;
                bArr[i11] = 49;
            }
            i11 = i12;
        }
        int i16 = i10 / 1000;
        int i17 = i10 - (i16 * 1000);
        int i18 = i16 / 1000;
        int i19 = i16 - (i18 * 1000);
        if (z10) {
            d10 = b(i18, bArr, i11);
        } else {
            d10 = d(i18, bArr, i11);
        }
        return b(i17, bArr, b(i19, bArr, d10));
    }

    public static int g(int i10, char[] cArr, int i11) {
        boolean z10;
        int e10;
        int i12;
        if (i10 < 0) {
            if (i10 == Integer.MIN_VALUE) {
                return i(i10, cArr, i11);
            }
            cArr[i11] = '-';
            i10 = -i10;
            i11++;
        }
        if (i10 < f47536a) {
            if (i10 < 1000) {
                if (i10 < 10) {
                    int i13 = i11 + 1;
                    cArr[i11] = (char) (i10 + 48);
                    return i13;
                }
                return e(i10, cArr, i11);
            }
            int i14 = i10 / 1000;
            return c(i10 - (i14 * 1000), cArr, e(i14, cArr, i11));
        }
        int i15 = f47537b;
        if (i10 >= i15) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i10 -= i15;
            if (i10 >= i15) {
                i10 -= i15;
                i12 = i11 + 1;
                cArr[i11] = '2';
            } else {
                i12 = i11 + 1;
                cArr[i11] = '1';
            }
            i11 = i12;
        }
        int i16 = i10 / 1000;
        int i17 = i10 - (i16 * 1000);
        int i18 = i16 / 1000;
        int i19 = i16 - (i18 * 1000);
        if (z10) {
            e10 = c(i18, cArr, i11);
        } else {
            e10 = e(i18, cArr, i11);
        }
        return c(i17, cArr, c(i19, cArr, e10));
    }

    public static int h(long j10, byte[] bArr, int i10) {
        if (j10 < 0) {
            if (j10 > f47540e) {
                return f((int) j10, bArr, i10);
            }
            if (j10 == Long.MIN_VALUE) {
                int length = f47542g.length();
                int i11 = 0;
                while (i11 < length) {
                    bArr[i10] = (byte) f47542g.charAt(i11);
                    i11++;
                    i10++;
                }
                return i10;
            }
            bArr[i10] = 45;
            j10 = -j10;
            i10++;
        } else if (j10 <= f47541f) {
            return f((int) j10, bArr, i10);
        }
        int a10 = a(j10) + i10;
        int i12 = a10;
        while (j10 > f47541f) {
            i12 -= 3;
            long j11 = f47539d;
            long j12 = j10 / j11;
            b((int) (j10 - (j11 * j12)), bArr, i12);
            j10 = j12;
        }
        int i13 = (int) j10;
        while (i13 >= 1000) {
            i12 -= 3;
            int i14 = i13 / 1000;
            b(i13 - (i14 * 1000), bArr, i12);
            i13 = i14;
        }
        d(i13, bArr, i10);
        return a10;
    }

    public static int i(long j10, char[] cArr, int i10) {
        if (j10 < 0) {
            if (j10 > f47540e) {
                return g((int) j10, cArr, i10);
            }
            if (j10 == Long.MIN_VALUE) {
                String str = f47542g;
                int length = str.length();
                str.getChars(0, length, cArr, i10);
                return i10 + length;
            }
            cArr[i10] = '-';
            j10 = -j10;
            i10++;
        } else if (j10 <= f47541f) {
            return g((int) j10, cArr, i10);
        }
        int a10 = a(j10) + i10;
        int i11 = a10;
        while (j10 > f47541f) {
            i11 -= 3;
            long j11 = f47539d;
            long j12 = j10 / j11;
            c((int) (j10 - (j11 * j12)), cArr, i11);
            j10 = j12;
        }
        int i12 = (int) j10;
        while (i12 >= 1000) {
            i11 -= 3;
            int i13 = i12 / 1000;
            c(i12 - (i13 * 1000), cArr, i11);
            i12 = i13;
        }
        e(i12, cArr, i10);
        return a10;
    }
}
