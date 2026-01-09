package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.FormatException;
import java.util.Map;
/* compiled from: EAN13Writer.java */
/* loaded from: classes2.dex */
public final class i extends y {
    @Override // com.google.zxing.oned.r, com.google.zxing.l
    public he.b a(String str, BarcodeFormat barcodeFormat, int i10, int i11, Map<EncodeHintType, ?> map) {
        if (barcodeFormat == BarcodeFormat.EAN_13) {
            return super.a(str, barcodeFormat, i10, i11, map);
        }
        throw new IllegalArgumentException("Can only encode EAN_13, but got ".concat(String.valueOf(barcodeFormat)));
    }

    @Override // com.google.zxing.oned.r
    public boolean[] c(String str) {
        int length = str.length();
        if (length != 12) {
            if (length == 13) {
                try {
                    if (!x.h(str)) {
                        throw new IllegalArgumentException("Contents do not pass checksum");
                    }
                } catch (FormatException unused) {
                    throw new IllegalArgumentException("Illegal contents");
                }
            } else {
                throw new IllegalArgumentException("Requested contents should be 12 or 13 digits long, but got ".concat(String.valueOf(length)));
            }
        } else {
            try {
                str = str + x.q(str);
            } catch (FormatException e10) {
                throw new IllegalArgumentException(e10);
            }
        }
        int i10 = h.f20412j[Character.digit(str.charAt(0), 10)];
        boolean[] zArr = new boolean[95];
        int b10 = r.b(zArr, 0, x.f20460d, true) + 0;
        for (int i11 = 1; i11 <= 6; i11++) {
            int digit = Character.digit(str.charAt(i11), 10);
            if (((i10 >> (6 - i11)) & 1) == 1) {
                digit += 10;
            }
            b10 += r.b(zArr, b10, x.f20464h[digit], false);
        }
        int b11 = b10 + r.b(zArr, b10, x.f20461e, false);
        for (int i12 = 7; i12 <= 12; i12++) {
            b11 += r.b(zArr, b11, x.f20463g[Character.digit(str.charAt(i12), 10)], true);
        }
        r.b(zArr, b11, x.f20460d, true);
        return zArr;
    }
}
