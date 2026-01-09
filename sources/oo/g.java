package oo;

import com.inmobi.commons.core.configs.AdConfig;
/* loaded from: classes5.dex */
public abstract class g {
    public static int a(byte[] bArr, int i10) {
        int i11 = i10 + 1;
        int i12 = i11 + 1;
        return (bArr[i12 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | (bArr[i10] << 24) | ((bArr[i11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((bArr[i12] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
    }

    public static long b(byte[] bArr, int i10) {
        int a10 = a(bArr, i10);
        return (a(bArr, i10 + 4) & 4294967295L) | ((a10 & 4294967295L) << 32);
    }

    public static void c(byte[] bArr, int i10, long[] jArr, int i11, int i12) {
        for (int i13 = 0; i13 < i12; i13++) {
            jArr[i11 + i13] = b(bArr, i10);
            i10 += 8;
        }
    }

    public static void d(int i10, byte[] bArr, int i11) {
        bArr[i11] = (byte) (i10 >>> 24);
        int i12 = i11 + 1;
        bArr[i12] = (byte) (i10 >>> 16);
        int i13 = i12 + 1;
        bArr[i13] = (byte) (i10 >>> 8);
        bArr[i13 + 1] = (byte) i10;
    }

    public static byte[] e(int i10) {
        byte[] bArr = new byte[4];
        d(i10, bArr, 0);
        return bArr;
    }

    public static void f(int i10, byte[] bArr, int i11) {
        bArr[i11] = (byte) i10;
        int i12 = i11 + 1;
        bArr[i12] = (byte) (i10 >>> 8);
        int i13 = i12 + 1;
        bArr[i13] = (byte) (i10 >>> 16);
        bArr[i13 + 1] = (byte) (i10 >>> 24);
    }

    public static int g(byte[] bArr, int i10) {
        int i11 = i10 + 1;
        int i12 = i11 + 1;
        return (bArr[i12 + 1] << 24) | (bArr[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr[i11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | ((bArr[i12] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
    }

    public static long h(byte[] bArr, int i10) {
        return ((g(bArr, i10 + 4) & 4294967295L) << 32) | (g(bArr, i10) & 4294967295L);
    }

    public static short i(byte[] bArr, int i10) {
        return (short) (((bArr[i10 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (bArr[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
    }

    public static void j(long j10, byte[] bArr, int i10) {
        d((int) (j10 >>> 32), bArr, i10);
        d((int) (j10 & 4294967295L), bArr, i10 + 4);
    }

    public static void k(long[] jArr, int i10, int i11, byte[] bArr, int i12) {
        for (int i13 = 0; i13 < i11; i13++) {
            j(jArr[i10 + i13], bArr, i12);
            i12 += 8;
        }
    }

    public static void l(long j10, byte[] bArr, int i10) {
        f((int) (4294967295L & j10), bArr, i10);
        f((int) (j10 >>> 32), bArr, i10 + 4);
    }

    public static void m(long[] jArr, int i10, int i11, byte[] bArr, int i12) {
        for (int i13 = 0; i13 < i11; i13++) {
            l(jArr[i10 + i13], bArr, i12);
            i12 += 8;
        }
    }

    public static void n(short s10, byte[] bArr, int i10) {
        bArr[i10] = (byte) (s10 >>> 8);
        bArr[i10 + 1] = (byte) s10;
    }

    public static void o(short s10, byte[] bArr, int i10) {
        bArr[i10] = (byte) s10;
        bArr[i10 + 1] = (byte) (s10 >>> 8);
    }
}
