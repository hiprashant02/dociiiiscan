package qn;
/* loaded from: classes5.dex */
class l {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static short a(short s10, int i10) {
        int i11;
        short s11 = (short) (((s10 & 65280) >> 8) | ((s10 & 255) << 8));
        short s12 = (short) (((s11 & 61680) >> 4) | ((s11 & 3855) << 4));
        short s13 = (short) (((s12 & 52428) >> 2) | ((s12 & 13107) << 2));
        short s14 = (short) (((s13 & 43690) >> 1) | ((s13 & 21845) << 1));
        if (i10 == 12) {
            i11 = s14 >> 4;
        } else {
            i11 = s14 >> 3;
        }
        return (short) i11;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int b(byte[] bArr, int i10) {
        return oo.g.g(bArr, i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long c(byte[] bArr, int i10) {
        return oo.g.h(bArr, i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static short d(byte[] bArr, int i10, int i11) {
        return (short) (oo.g.i(bArr, i10) & i11);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void e(byte[] bArr, int i10, long j10) {
        bArr[i10 + 0] = (byte) ((j10 >> 0) & 255);
        bArr[i10 + 1] = (byte) ((j10 >> 8) & 255);
        bArr[i10 + 2] = (byte) ((j10 >> 16) & 255);
        bArr[i10 + 3] = (byte) ((j10 >> 24) & 255);
        bArr[i10 + 4] = (byte) ((j10 >> 32) & 255);
        bArr[i10 + 5] = (byte) ((j10 >> 40) & 255);
        bArr[i10 + 6] = (byte) ((j10 >> 48) & 255);
        bArr[i10 + 7] = (byte) ((j10 >> 56) & 255);
    }
}
