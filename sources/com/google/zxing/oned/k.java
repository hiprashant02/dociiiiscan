package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.FormatException;
import java.util.Map;
/* compiled from: EAN8Writer.java */
/* loaded from: classes2.dex */
public final class k extends y {
    @Override // com.google.zxing.oned.r, com.google.zxing.l
    public he.b a(String str, BarcodeFormat barcodeFormat, int i10, int i11, Map<EncodeHintType, ?> map) {
        if (barcodeFormat == BarcodeFormat.EAN_8) {
            return super.a(str, barcodeFormat, i10, i11, map);
        }
        throw new IllegalArgumentException("Can only encode EAN_8, but got ".concat(String.valueOf(barcodeFormat)));
    }

    @Override // com.google.zxing.oned.r
    public boolean[] c(String str) {
        int length = str.length();
        if (length != 7) {
            if (length == 8) {
                try {
                    if (!x.h(str)) {
                        throw new IllegalArgumentException("Contents do not pass checksum");
                    }
                } catch (FormatException unused) {
                    throw new IllegalArgumentException("Illegal contents");
                }
            } else {
                throw new IllegalArgumentException("Requested contents should be 8 digits long, but got ".concat(String.valueOf(length)));
            }
        } else {
            try {
                str = str + x.q(str);
            } catch (FormatException e10) {
                throw new IllegalArgumentException(e10);
            }
        }
        boolean[] zArr = new boolean[67];
        int b10 = r.b(zArr, 0, x.f20460d, true) + 0;
        for (int i10 = 0; i10 <= 3; i10++) {
            b10 += r.b(zArr, b10, x.f20463g[Character.digit(str.charAt(i10), 10)], false);
        }
        int b11 = b10 + r.b(zArr, b10, x.f20461e, false);
        for (int i11 = 4; i11 <= 7; i11++) {
            b11 += r.b(zArr, b11, x.f20463g[Character.digit(str.charAt(i11), 10)], true);
        }
        r.b(zArr, b11, x.f20460d, true);
        return zArr;
    }
}
