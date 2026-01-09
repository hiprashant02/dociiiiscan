package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.ResultMetadataType;
import java.util.Arrays;
import java.util.Map;
/* compiled from: UPCEANReader.java */
/* loaded from: classes2.dex */
public abstract class x extends q {

    /* renamed from: d  reason: collision with root package name */
    static final int[] f20460d = {1, 1, 1};

    /* renamed from: e  reason: collision with root package name */
    static final int[] f20461e = {1, 1, 1, 1, 1};

    /* renamed from: f  reason: collision with root package name */
    static final int[] f20462f = {1, 1, 1, 1, 1, 1};

    /* renamed from: g  reason: collision with root package name */
    static final int[][] f20463g;

    /* renamed from: h  reason: collision with root package name */
    static final int[][] f20464h;

    /* renamed from: a  reason: collision with root package name */
    private final StringBuilder f20465a = new StringBuilder(20);

    /* renamed from: b  reason: collision with root package name */
    private final w f20466b = new w();

    /* renamed from: c  reason: collision with root package name */
    private final l f20467c = new l();

    static {
        int[][] iArr = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
        f20463g = iArr;
        int[][] iArr2 = new int[20];
        f20464h = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, 10);
        for (int i10 = 10; i10 < 20; i10++) {
            int[] iArr3 = f20463g[i10 - 10];
            int[] iArr4 = new int[iArr3.length];
            for (int i11 = 0; i11 < iArr3.length; i11++) {
                iArr4[i11] = iArr3[(iArr3.length - i11) - 1];
            }
            f20464h[i10] = iArr4;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean h(CharSequence charSequence) {
        int length = charSequence.length();
        if (length == 0) {
            return false;
        }
        int i10 = length - 1;
        if (q(charSequence.subSequence(0, i10)) != Character.digit(charSequence.charAt(i10), 10)) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int i(he.a aVar, int[] iArr, int i10, int[][] iArr2) {
        q.e(aVar, i10, iArr);
        int length = iArr2.length;
        float f10 = 0.48f;
        int i11 = -1;
        for (int i12 = 0; i12 < length; i12++) {
            float d10 = q.d(iArr, iArr2[i12], 0.7f);
            if (d10 < f10) {
                i11 = i12;
                f10 = d10;
            }
        }
        if (i11 >= 0) {
            return i11;
        }
        throw NotFoundException.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int[] m(he.a aVar, int i10, boolean z10, int[] iArr) {
        return n(aVar, i10, z10, iArr, new int[iArr.length]);
    }

    private static int[] n(he.a aVar, int i10, boolean z10, int[] iArr, int[] iArr2) {
        int j10;
        int l10 = aVar.l();
        if (z10) {
            j10 = aVar.k(i10);
        } else {
            j10 = aVar.j(i10);
        }
        int length = iArr.length;
        boolean z11 = z10;
        int i11 = 0;
        int i12 = j10;
        while (j10 < l10) {
            if (aVar.h(j10) != z11) {
                iArr2[i11] = iArr2[i11] + 1;
            } else {
                if (i11 == length - 1) {
                    if (q.d(iArr2, iArr, 0.7f) < 0.48f) {
                        return new int[]{i12, j10};
                    }
                    i12 += iArr2[0] + iArr2[1];
                    int i13 = i11 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i13);
                    iArr2[i13] = 0;
                    iArr2[i11] = 0;
                    i11--;
                } else {
                    i11++;
                }
                iArr2[i11] = 1;
                z11 = !z11;
            }
            j10++;
        }
        throw NotFoundException.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int[] o(he.a aVar) {
        int[] iArr = new int[f20460d.length];
        int[] iArr2 = null;
        boolean z10 = false;
        int i10 = 0;
        while (!z10) {
            int[] iArr3 = f20460d;
            Arrays.fill(iArr, 0, iArr3.length, 0);
            iArr2 = n(aVar, i10, false, iArr3, iArr);
            int i11 = iArr2[0];
            int i12 = iArr2[1];
            int i13 = i11 - (i12 - i11);
            if (i13 >= 0) {
                z10 = aVar.o(i13, i11, false);
            }
            i10 = i12;
        }
        return iArr2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int q(CharSequence charSequence) {
        int length = charSequence.length();
        int i10 = 0;
        for (int i11 = length - 1; i11 >= 0; i11 -= 2) {
            int charAt = charSequence.charAt(i11) - '0';
            if (charAt >= 0 && charAt <= 9) {
                i10 += charAt;
            } else {
                throw FormatException.a();
            }
        }
        int i12 = i10 * 3;
        for (int i13 = length - 2; i13 >= 0; i13 -= 2) {
            int charAt2 = charSequence.charAt(i13) - '0';
            if (charAt2 >= 0 && charAt2 <= 9) {
                i12 += charAt2;
            } else {
                throw FormatException.a();
            }
        }
        return (1000 - i12) % 10;
    }

    @Override // com.google.zxing.oned.q
    public com.google.zxing.i b(int i10, he.a aVar, Map<DecodeHintType, ?> map) {
        return l(i10, aVar, o(aVar), map);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean g(String str) {
        return h(str);
    }

    int[] j(he.a aVar, int i10) {
        return m(aVar, i10, false, f20460d);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract int k(he.a aVar, int[] iArr, StringBuilder sb2);

    public com.google.zxing.i l(int i10, he.a aVar, int[] iArr, Map<DecodeHintType, ?> map) {
        com.google.zxing.k kVar;
        int i11;
        String c10;
        int[] iArr2 = null;
        if (map == null) {
            kVar = null;
        } else {
            kVar = (com.google.zxing.k) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
        }
        boolean z10 = true;
        if (kVar != null) {
            kVar.a(new com.google.zxing.j((iArr[0] + iArr[1]) / 2.0f, i10));
        }
        StringBuilder sb2 = this.f20465a;
        sb2.setLength(0);
        int k10 = k(aVar, iArr, sb2);
        if (kVar != null) {
            kVar.a(new com.google.zxing.j(k10, i10));
        }
        int[] j10 = j(aVar, k10);
        if (kVar != null) {
            kVar.a(new com.google.zxing.j((j10[0] + j10[1]) / 2.0f, i10));
        }
        int i12 = j10[1];
        int i13 = (i12 - j10[0]) + i12;
        if (i13 < aVar.l() && aVar.o(i12, i13, false)) {
            String sb3 = sb2.toString();
            if (sb3.length() >= 8) {
                if (g(sb3)) {
                    BarcodeFormat p10 = p();
                    float f10 = i10;
                    com.google.zxing.i iVar = new com.google.zxing.i(sb3, null, new com.google.zxing.j[]{new com.google.zxing.j((iArr[1] + iArr[0]) / 2.0f, f10), new com.google.zxing.j((j10[1] + j10[0]) / 2.0f, f10)}, p10);
                    try {
                        com.google.zxing.i a10 = this.f20466b.a(i10, aVar, j10[1]);
                        iVar.h(ResultMetadataType.UPC_EAN_EXTENSION, a10.f());
                        iVar.g(a10.d());
                        iVar.a(a10.e());
                        i11 = a10.f().length();
                    } catch (ReaderException unused) {
                        i11 = 0;
                    }
                    if (map != null) {
                        iArr2 = (int[]) map.get(DecodeHintType.ALLOWED_EAN_EXTENSIONS);
                    }
                    if (iArr2 != null) {
                        int length = iArr2.length;
                        int i14 = 0;
                        while (true) {
                            if (i14 < length) {
                                if (i11 == iArr2[i14]) {
                                    break;
                                }
                                i14++;
                            } else {
                                z10 = false;
                                break;
                            }
                        }
                        if (!z10) {
                            throw NotFoundException.a();
                        }
                    }
                    if ((p10 == BarcodeFormat.EAN_13 || p10 == BarcodeFormat.UPC_A) && (c10 = this.f20467c.c(sb3)) != null) {
                        iVar.h(ResultMetadataType.POSSIBLE_COUNTRY, c10);
                    }
                    return iVar;
                }
                throw ChecksumException.a();
            }
            throw FormatException.a();
        }
        throw NotFoundException.a();
    }

    abstract BarcodeFormat p();
}
