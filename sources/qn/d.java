package qn;

import com.inmobi.commons.core.configs.AdConfig;
/* loaded from: classes5.dex */
class d {

    /* renamed from: a  reason: collision with root package name */
    private int f51199a;

    /* renamed from: b  reason: collision with root package name */
    private int f51200b;

    /* renamed from: c  reason: collision with root package name */
    private int f51201c;

    /* renamed from: d  reason: collision with root package name */
    private int f51202d;

    /* renamed from: e  reason: collision with root package name */
    private int f51203e;

    /* renamed from: f  reason: collision with root package name */
    private int f51204f;

    /* renamed from: g  reason: collision with root package name */
    private int f51205g;

    /* renamed from: h  reason: collision with root package name */
    private int f51206h;

    /* renamed from: i  reason: collision with root package name */
    private int f51207i;

    /* renamed from: j  reason: collision with root package name */
    private int f51208j;

    /* renamed from: k  reason: collision with root package name */
    private int[] f51209k;

    /* renamed from: l  reason: collision with root package name */
    private final int f51210l;

    /* renamed from: m  reason: collision with root package name */
    private k f51211m;

    /* renamed from: n  reason: collision with root package name */
    private c f51212n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f51213o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f51214p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f51215q;

    public d(int i10, int i11, int i12, int[] iArr, boolean z10, int i13) {
        c bVar;
        boolean z11;
        this.f51215q = z10;
        this.f51199a = i11;
        this.f51200b = i12;
        this.f51201c = i10;
        this.f51209k = iArr;
        this.f51210l = i13;
        this.f51202d = i12 * 2;
        this.f51203e = (1 << (i10 - 4)) * ((i10 * 2) - 1);
        int i14 = i12 * i10;
        this.f51204f = i14;
        int i15 = i11 - i14;
        this.f51205g = i15;
        this.f51206h = (i15 + 7) / 8;
        this.f51207i = (i14 + 7) / 8;
        this.f51208j = (1 << i10) - 1;
        if (i10 == 12) {
            this.f51211m = new i(i10);
            bVar = new a(this.f51199a, this.f51200b, this.f51201c);
        } else {
            this.f51211m = new j(i10);
            bVar = new b(this.f51199a, this.f51200b, this.f51201c);
        }
        this.f51212n = bVar;
        if (this.f51200b % 8 != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.f51213o = z11;
        this.f51214p = (1 << this.f51201c) > this.f51199a;
    }

    private static int a(long j10) {
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < 64; i12++) {
            int i13 = (int) ((j10 >> i12) & 1);
            i11 |= i13;
            i10 += (i13 ^ 1) & (i11 ^ 1);
        }
        return i10;
    }

    private short b(short[] sArr, short s10) {
        int i10 = this.f51200b;
        short s11 = sArr[i10];
        for (int i11 = i10 - 1; i11 >= 0; i11--) {
            s11 = this.f51211m.a(this.f51211m.c(s11, s10), sArr[i11]);
        }
        return s11;
    }

    private int e(byte[][] bArr, short[] sArr, long[] jArr) {
        byte[] bArr2;
        long c10;
        int i10;
        int i11;
        long[] jArr2 = new long[64];
        int i12 = 32;
        long[] jArr3 = new long[32];
        byte[] bArr3 = new byte[9];
        int i13 = this.f51204f - 32;
        int i14 = i13 / 8;
        int i15 = i13 % 8;
        char c11 = 0;
        if (this.f51213o) {
            for (int i16 = 0; i16 < 32; i16++) {
                for (int i17 = 0; i17 < 9; i17++) {
                    bArr3[i17] = bArr[i13 + i16][i14 + i17];
                }
                int i18 = 0;
                while (i18 < 8) {
                    int i19 = i18 + 1;
                    bArr3[i18] = (byte) (((bArr3[i18] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> i15) | (bArr3[i19] << (8 - i15)));
                    i18 = i19;
                }
                jArr2[i16] = l.c(bArr3, 0);
            }
        } else {
            for (int i20 = 0; i20 < 32; i20++) {
                jArr2[i20] = l.c(bArr[i13 + i20], i14);
            }
        }
        long j10 = 0;
        jArr[0] = 0;
        int i21 = 0;
        while (i21 < 32) {
            long j11 = jArr2[i21];
            int i22 = i21 + 1;
            for (int i23 = i22; i23 < 32; i23++) {
                j11 |= jArr2[i23];
            }
            if (j11 == j10) {
                return -1;
            }
            int a10 = a(j11);
            long j12 = a10;
            jArr3[i21] = j12;
            jArr[c11] = jArr[c11] | (1 << ((int) j12));
            for (int i24 = i22; i24 < 32; i24++) {
                long j13 = jArr2[i21];
                jArr2[i21] = j13 ^ (jArr2[i24] & (((j13 >> a10) & 1) - 1));
            }
            int i25 = i22;
            while (i25 < 32) {
                long j14 = jArr2[i25];
                jArr2[i25] = j14 ^ (jArr2[i21] & (-((j14 >> a10) & 1)));
                i25++;
                a10 = a10;
                c11 = 0;
            }
            i21 = i22;
            j10 = 0;
        }
        int i26 = 0;
        while (i26 < 32) {
            int i27 = i26 + 1;
            int i28 = i27;
            while (i28 < 64) {
                long h10 = h((short) i28, (short) jArr3[i26]) & (sArr[i10] ^ sArr[i11]);
                sArr[i13 + i26] = (short) (sArr[i10] ^ h10);
                sArr[i13 + i28] = (short) (h10 ^ sArr[i11]);
                i28++;
                bArr3 = bArr3;
            }
            i26 = i27;
        }
        byte[] bArr4 = bArr3;
        int i29 = 0;
        while (i29 < this.f51204f) {
            if (this.f51213o) {
                for (int i30 = 0; i30 < 9; i30++) {
                    bArr4[i30] = bArr[i29][i14 + i30];
                }
                int i31 = 0;
                while (i31 < 8) {
                    int i32 = i31 + 1;
                    bArr4[i31] = (byte) (((bArr4[i31] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> i15) | (bArr4[i32] << (8 - i15)));
                    i31 = i32;
                }
                bArr2 = bArr4;
                c10 = l.c(bArr2, 0);
            } else {
                bArr2 = bArr4;
                c10 = l.c(bArr[i29], i14);
            }
            int i33 = 0;
            while (i33 < i12) {
                long j15 = jArr3[i33];
                long j16 = ((c10 >> i33) ^ (c10 >> ((int) j15))) & 1;
                c10 = (j16 << i33) ^ ((j16 << ((int) j15)) ^ c10);
                i33++;
                i12 = 32;
            }
            if (this.f51213o) {
                l.e(bArr2, 0, c10);
                byte[] bArr5 = bArr[i29];
                int i34 = i14 + 8;
                int i35 = 8 - i15;
                bArr5[i34] = (byte) ((((bArr5[i34] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >>> i15) << i15) | ((bArr2[7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >>> i35));
                bArr5[i14 + 0] = (byte) (((bArr2[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << i15) | (((bArr5[i14] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << i35) >>> i35));
                for (int i36 = 7; i36 >= 1; i36--) {
                    bArr[i29][i14 + i36] = (byte) (((bArr2[i36] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << i15) | ((bArr2[i36 - 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >>> i35));
                }
            } else {
                l.e(bArr[i29], i14, c10);
            }
            i29++;
            bArr4 = bArr2;
            i12 = 32;
        }
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:128:0x01e2, code lost:
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int f(byte[] r18, byte[] r19, int[] r20, short[] r21, long[] r22) {
        /*
            Method dump skipped, instructions count: 589
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qn.d.f(byte[], byte[], int[], short[], long[]):int");
    }

    private void g(short[] sArr, short[] sArr2, short[] sArr3) {
        for (int i10 = 0; i10 < this.f51199a; i10++) {
            sArr[i10] = b(sArr2, sArr3[i10]);
        }
    }

    private static long h(short s10, short s11) {
        return -(((s10 ^ s11) - 1) >>> 63);
    }

    private static void i(long[] jArr, int i10, int i11) {
        int i12 = i11 - i10;
        if (i12 < 2) {
            return;
        }
        int i13 = 1;
        while (i13 < i12 - i13) {
            i13 += i13;
        }
        for (int i14 = i13; i14 > 0; i14 >>>= 1) {
            int i15 = 0;
            for (int i16 = 0; i16 < i12 - i14; i16++) {
                if ((i16 & i14) == 0) {
                    int i17 = i10 + i16;
                    int i18 = i17 + i14;
                    long j10 = jArr[i18];
                    long j11 = jArr[i17];
                    long j12 = (j10 ^ j11) & (-((j10 - j11) >>> 63));
                    jArr[i17] = j11 ^ j12;
                    jArr[i18] = jArr[i18] ^ j12;
                }
            }
            for (int i19 = i13; i19 > i14; i19 >>>= 1) {
                while (i15 < i12 - i19) {
                    if ((i15 & i14) == 0) {
                        int i20 = i10 + i15;
                        int i21 = i20 + i14;
                        long j13 = jArr[i21];
                        for (int i22 = i19; i22 > i14; i22 >>>= 1) {
                            int i23 = i20 + i22;
                            long j14 = jArr[i23];
                            long j15 = (-((j14 - j13) >>> 63)) & (j13 ^ j14);
                            j13 ^= j15;
                            jArr[i23] = j14 ^ j15;
                        }
                        jArr[i21] = j13;
                    }
                    i15++;
                }
            }
        }
    }

    public byte[] c(byte[] bArr) {
        byte[] bArr2 = new byte[d()];
        int i10 = this.f51201c;
        short[] sArr = new short[1 << i10];
        long[] jArr = {0};
        int[] iArr = new int[1 << i10];
        int i11 = (this.f51199a / 8) + ((1 << i10) * 4);
        byte[] bArr3 = new byte[i11];
        int i12 = ((i11 - 32) - this.f51202d) - ((1 << i10) * 4);
        rm.k kVar = new rm.k(256);
        kVar.c((byte) 64);
        kVar.e(bArr, 0, 32);
        kVar.f(bArr3, 0, i11);
        for (int i13 = 0; i13 < (1 << this.f51201c); i13++) {
            iArr[i13] = l.b(bArr3, (i13 * 4) + i12);
        }
        f(bArr2, bArr, iArr, sArr, jArr);
        return bArr2;
    }

    public int d() {
        if (this.f51213o) {
            int i10 = this.f51204f;
            return i10 * ((this.f51199a / 8) - ((i10 - 1) / 8));
        }
        return (this.f51204f * this.f51205g) / 8;
    }
}
