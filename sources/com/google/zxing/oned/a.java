package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import java.util.Arrays;
import java.util.Map;
/* compiled from: CodaBarReader.java */
/* loaded from: classes2.dex */
public final class a extends q {

    /* renamed from: d  reason: collision with root package name */
    static final char[] f20391d = "0123456789-$:/.+ABCD".toCharArray();

    /* renamed from: e  reason: collision with root package name */
    static final int[] f20392e = {3, 6, 9, 96, 18, 66, 33, 36, 48, 72, 12, 24, 69, 81, 84, 21, 26, 41, 11, 14};

    /* renamed from: f  reason: collision with root package name */
    private static final char[] f20393f = {'A', 'B', 'C', 'D'};

    /* renamed from: a  reason: collision with root package name */
    private final StringBuilder f20394a = new StringBuilder(20);

    /* renamed from: b  reason: collision with root package name */
    private int[] f20395b = new int[80];

    /* renamed from: c  reason: collision with root package name */
    private int f20396c = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean g(char[] cArr, char c10) {
        if (cArr != null) {
            for (char c11 : cArr) {
                if (c11 == c10) {
                    return true;
                }
            }
        }
        return false;
    }

    private void h(int i10) {
        int[] iArr = this.f20395b;
        int i11 = this.f20396c;
        iArr[i11] = i10;
        int i12 = i11 + 1;
        this.f20396c = i12;
        if (i12 >= iArr.length) {
            int[] iArr2 = new int[i12 << 1];
            System.arraycopy(iArr, 0, iArr2, 0, i12);
            this.f20395b = iArr2;
        }
    }

    private int i() {
        for (int i10 = 1; i10 < this.f20396c; i10 += 2) {
            int k10 = k(i10);
            if (k10 != -1 && g(f20393f, f20391d[k10])) {
                int i11 = 0;
                for (int i12 = i10; i12 < i10 + 7; i12++) {
                    i11 += this.f20395b[i12];
                }
                if (i10 == 1 || this.f20395b[i10 - 1] >= i11 / 2) {
                    return i10;
                }
            }
        }
        throw NotFoundException.a();
    }

    private void j(he.a aVar) {
        int i10 = 0;
        this.f20396c = 0;
        int k10 = aVar.k(0);
        int l10 = aVar.l();
        if (k10 < l10) {
            boolean z10 = true;
            while (k10 < l10) {
                if (aVar.h(k10) != z10) {
                    i10++;
                } else {
                    h(i10);
                    z10 = !z10;
                    i10 = 1;
                }
                k10++;
            }
            h(i10);
            return;
        }
        throw NotFoundException.a();
    }

    private int k(int i10) {
        int i11;
        int i12 = i10 + 7;
        if (i12 >= this.f20396c) {
            return -1;
        }
        int[] iArr = this.f20395b;
        int i13 = Integer.MAX_VALUE;
        int i14 = 0;
        int i15 = Integer.MAX_VALUE;
        int i16 = 0;
        for (int i17 = i10; i17 < i12; i17 += 2) {
            int i18 = iArr[i17];
            if (i18 < i15) {
                i15 = i18;
            }
            if (i18 > i16) {
                i16 = i18;
            }
        }
        int i19 = (i15 + i16) / 2;
        int i20 = 0;
        for (int i21 = i10 + 1; i21 < i12; i21 += 2) {
            int i22 = iArr[i21];
            if (i22 < i13) {
                i13 = i22;
            }
            if (i22 > i20) {
                i20 = i22;
            }
        }
        int i23 = (i13 + i20) / 2;
        int i24 = 128;
        int i25 = 0;
        for (int i26 = 0; i26 < 7; i26++) {
            if ((i26 & 1) == 0) {
                i11 = i19;
            } else {
                i11 = i23;
            }
            i24 >>= 1;
            if (iArr[i10 + i26] > i11) {
                i25 |= i24;
            }
        }
        while (true) {
            int[] iArr2 = f20392e;
            if (i14 >= iArr2.length) {
                return -1;
            }
            if (iArr2[i14] == i25) {
                return i14;
            }
            i14++;
        }
    }

    private void l(int i10) {
        int[] iArr = {0, 0, 0, 0};
        int[] iArr2 = {0, 0, 0, 0};
        int length = this.f20394a.length() - 1;
        int i11 = 0;
        int i12 = i10;
        int i13 = 0;
        while (true) {
            int i14 = f20392e[this.f20394a.charAt(i13)];
            for (int i15 = 6; i15 >= 0; i15--) {
                int i16 = (i15 & 1) + ((i14 & 1) << 1);
                iArr[i16] = iArr[i16] + this.f20395b[i12 + i15];
                iArr2[i16] = iArr2[i16] + 1;
                i14 >>= 1;
            }
            if (i13 >= length) {
                break;
            }
            i12 += 8;
            i13++;
        }
        float[] fArr = new float[4];
        float[] fArr2 = new float[4];
        for (int i17 = 0; i17 < 2; i17++) {
            fArr2[i17] = 0.0f;
            int i18 = i17 + 2;
            int i19 = iArr[i18];
            int i20 = iArr2[i18];
            float f10 = ((iArr[i17] / iArr2[i17]) + (i19 / i20)) / 2.0f;
            fArr2[i18] = f10;
            fArr[i17] = f10;
            fArr[i18] = ((i19 * 2.0f) + 1.5f) / i20;
        }
        loop3: while (true) {
            int i21 = f20392e[this.f20394a.charAt(i11)];
            for (int i22 = 6; i22 >= 0; i22--) {
                int i23 = (i22 & 1) + ((i21 & 1) << 1);
                float f11 = this.f20395b[i10 + i22];
                if (f11 < fArr2[i23] || f11 > fArr[i23]) {
                    break loop3;
                }
                i21 >>= 1;
            }
            if (i11 < length) {
                i10 += 8;
                i11++;
            } else {
                return;
            }
        }
        throw NotFoundException.a();
    }

    @Override // com.google.zxing.oned.q
    public com.google.zxing.i b(int i10, he.a aVar, Map<DecodeHintType, ?> map) {
        Arrays.fill(this.f20395b, 0);
        j(aVar);
        int i11 = i();
        this.f20394a.setLength(0);
        int i12 = i11;
        do {
            int k10 = k(i12);
            if (k10 != -1) {
                this.f20394a.append((char) k10);
                i12 += 8;
                if (this.f20394a.length() > 1 && g(f20393f, f20391d[k10])) {
                    break;
                }
            } else {
                throw NotFoundException.a();
            }
        } while (i12 < this.f20396c);
        int i13 = i12 - 1;
        int i14 = this.f20395b[i13];
        int i15 = 0;
        for (int i16 = -8; i16 < -1; i16++) {
            i15 += this.f20395b[i12 + i16];
        }
        if (i12 < this.f20396c && i14 < i15 / 2) {
            throw NotFoundException.a();
        }
        l(i11);
        for (int i17 = 0; i17 < this.f20394a.length(); i17++) {
            StringBuilder sb2 = this.f20394a;
            sb2.setCharAt(i17, f20391d[sb2.charAt(i17)]);
        }
        char charAt = this.f20394a.charAt(0);
        char[] cArr = f20393f;
        if (g(cArr, charAt)) {
            StringBuilder sb3 = this.f20394a;
            if (g(cArr, sb3.charAt(sb3.length() - 1))) {
                if (this.f20394a.length() > 3) {
                    if (map == null || !map.containsKey(DecodeHintType.RETURN_CODABAR_START_END)) {
                        StringBuilder sb4 = this.f20394a;
                        sb4.deleteCharAt(sb4.length() - 1);
                        this.f20394a.deleteCharAt(0);
                    }
                    int i18 = 0;
                    for (int i19 = 0; i19 < i11; i19++) {
                        i18 += this.f20395b[i19];
                    }
                    float f10 = i18;
                    while (i11 < i13) {
                        i18 += this.f20395b[i11];
                        i11++;
                    }
                    float f11 = i10;
                    return new com.google.zxing.i(this.f20394a.toString(), null, new com.google.zxing.j[]{new com.google.zxing.j(f10, f11), new com.google.zxing.j(i18, f11)}, BarcodeFormat.CODABAR);
                }
                throw NotFoundException.a();
            }
            throw NotFoundException.a();
        }
        throw NotFoundException.a();
    }
}
