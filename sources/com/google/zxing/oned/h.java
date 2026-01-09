package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;
/* compiled from: EAN13Reader.java */
/* loaded from: classes2.dex */
public final class h extends x {

    /* renamed from: j  reason: collision with root package name */
    static final int[] f20412j = {0, 11, 13, 14, 19, 25, 28, 21, 22, 26};

    /* renamed from: i  reason: collision with root package name */
    private final int[] f20413i = new int[4];

    private static void r(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < 10; i11++) {
            if (i10 == f20412j[i11]) {
                sb2.insert(0, (char) (i11 + 48));
                return;
            }
        }
        throw NotFoundException.a();
    }

    @Override // com.google.zxing.oned.x
    protected int k(he.a aVar, int[] iArr, StringBuilder sb2) {
        int[] iArr2 = this.f20413i;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int l10 = aVar.l();
        int i10 = iArr[1];
        int i11 = 0;
        for (int i12 = 0; i12 < 6 && i10 < l10; i12++) {
            int i13 = x.i(aVar, iArr2, i10, x.f20464h);
            sb2.append((char) ((i13 % 10) + 48));
            for (int i14 : iArr2) {
                i10 += i14;
            }
            if (i13 >= 10) {
                i11 |= 1 << (5 - i12);
            }
        }
        r(sb2, i11);
        int i15 = x.m(aVar, i10, true, x.f20461e)[1];
        for (int i16 = 0; i16 < 6 && i15 < l10; i16++) {
            sb2.append((char) (x.i(aVar, iArr2, i15, x.f20463g) + 48));
            for (int i17 : iArr2) {
                i15 += i17;
            }
        }
        return i15;
    }

    @Override // com.google.zxing.oned.x
    BarcodeFormat p() {
        return BarcodeFormat.EAN_13;
    }
}
