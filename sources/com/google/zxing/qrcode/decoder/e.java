package com.google.zxing.qrcode.decoder;
/* compiled from: FormatInformation.java */
/* loaded from: classes2.dex */
final class e {

    /* renamed from: c  reason: collision with root package name */
    private static final int[][] f20513c = {new int[]{21522, 0}, new int[]{20773, 1}, new int[]{24188, 2}, new int[]{23371, 3}, new int[]{17913, 4}, new int[]{16590, 5}, new int[]{20375, 6}, new int[]{19104, 7}, new int[]{30660, 8}, new int[]{29427, 9}, new int[]{32170, 10}, new int[]{30877, 11}, new int[]{26159, 12}, new int[]{25368, 13}, new int[]{27713, 14}, new int[]{26998, 15}, new int[]{5769, 16}, new int[]{5054, 17}, new int[]{7399, 18}, new int[]{6608, 19}, new int[]{1890, 20}, new int[]{597, 21}, new int[]{3340, 22}, new int[]{2107, 23}, new int[]{13663, 24}, new int[]{12392, 25}, new int[]{16177, 26}, new int[]{14854, 27}, new int[]{9396, 28}, new int[]{8579, 29}, new int[]{11994, 30}, new int[]{11245, 31}};

    /* renamed from: a  reason: collision with root package name */
    private final ErrorCorrectionLevel f20514a;

    /* renamed from: b  reason: collision with root package name */
    private final byte f20515b;

    private e(int i10) {
        this.f20514a = ErrorCorrectionLevel.forBits((i10 >> 3) & 3);
        this.f20515b = (byte) (i10 & 7);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static e a(int i10, int i11) {
        e b10 = b(i10, i11);
        if (b10 != null) {
            return b10;
        }
        return b(i10 ^ 21522, i11 ^ 21522);
    }

    private static e b(int i10, int i11) {
        int[][] iArr;
        int e10;
        int i12 = Integer.MAX_VALUE;
        int i13 = 0;
        for (int[] iArr2 : f20513c) {
            int i14 = iArr2[0];
            if (i14 != i10 && i14 != i11) {
                int e11 = e(i10, i14);
                if (e11 < i12) {
                    i13 = iArr2[1];
                    i12 = e11;
                }
                if (i10 != i11 && (e10 = e(i11, i14)) < i12) {
                    i13 = iArr2[1];
                    i12 = e10;
                }
            } else {
                return new e(iArr2[1]);
            }
        }
        if (i12 <= 3) {
            return new e(i13);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int e(int i10, int i11) {
        return Integer.bitCount(i10 ^ i11);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte c() {
        return this.f20515b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ErrorCorrectionLevel d() {
        return this.f20514a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f20514a != eVar.f20514a || this.f20515b != eVar.f20515b) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.f20514a.ordinal() << 3) | this.f20515b;
    }
}
