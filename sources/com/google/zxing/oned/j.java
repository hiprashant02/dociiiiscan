package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
/* compiled from: EAN8Reader.java */
/* loaded from: classes2.dex */
public final class j extends x {

    /* renamed from: i  reason: collision with root package name */
    private final int[] f20414i = new int[4];

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.zxing.oned.x
    public int k(he.a aVar, int[] iArr, StringBuilder sb2) {
        int[] iArr2 = this.f20414i;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int l10 = aVar.l();
        int i10 = iArr[1];
        for (int i11 = 0; i11 < 4 && i10 < l10; i11++) {
            sb2.append((char) (x.i(aVar, iArr2, i10, x.f20463g) + 48));
            for (int i12 : iArr2) {
                i10 += i12;
            }
        }
        int i13 = x.m(aVar, i10, true, x.f20461e)[1];
        for (int i14 = 0; i14 < 4 && i13 < l10; i14++) {
            sb2.append((char) (x.i(aVar, iArr2, i13, x.f20463g) + 48));
            for (int i15 : iArr2) {
                i13 += i15;
            }
        }
        return i13;
    }

    @Override // com.google.zxing.oned.x
    BarcodeFormat p() {
        return BarcodeFormat.EAN_8;
    }
}
