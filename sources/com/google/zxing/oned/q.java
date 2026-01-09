package com.google.zxing.oned;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import java.util.Arrays;
import java.util.Map;
/* compiled from: OneDReader.java */
/* loaded from: classes2.dex */
public abstract class q implements com.google.zxing.h {
    /* JADX WARN: Removed duplicated region for block: B:41:0x007c A[Catch: ReaderException -> 0x00cc, TRY_LEAVE, TryCatch #5 {ReaderException -> 0x00cc, blocks: (B:39:0x0076, B:41:0x007c), top: B:76:0x0076 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00cb A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.google.zxing.i c(com.google.zxing.b r22, java.util.Map<com.google.zxing.DecodeHintType, ?> r23) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.oned.q.c(com.google.zxing.b, java.util.Map):com.google.zxing.i");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static float d(int[] iArr, int[] iArr2, float f10) {
        float f11;
        int length = iArr.length;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            i10 += iArr[i12];
            i11 += iArr2[i12];
        }
        if (i10 < i11) {
            return Float.POSITIVE_INFINITY;
        }
        float f12 = i10;
        float f13 = f12 / i11;
        float f14 = f10 * f13;
        float f15 = 0.0f;
        for (int i13 = 0; i13 < length; i13++) {
            float f16 = iArr2[i13] * f13;
            float f17 = iArr[i13];
            if (f17 > f16) {
                f11 = f17 - f16;
            } else {
                f11 = f16 - f17;
            }
            if (f11 > f14) {
                return Float.POSITIVE_INFINITY;
            }
            f15 += f11;
        }
        return f15 / f12;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static void e(he.a aVar, int i10, int[] iArr) {
        int length = iArr.length;
        int i11 = 0;
        Arrays.fill(iArr, 0, length, 0);
        int l10 = aVar.l();
        if (i10 < l10) {
            boolean z10 = !aVar.h(i10);
            while (i10 < l10) {
                if (aVar.h(i10) != z10) {
                    iArr[i11] = iArr[i11] + 1;
                } else {
                    i11++;
                    if (i11 == length) {
                        break;
                    }
                    iArr[i11] = 1;
                    z10 = !z10;
                }
                i10++;
            }
            if (i11 != length) {
                if (i11 != length - 1 || i10 != l10) {
                    throw NotFoundException.a();
                }
                return;
            }
            return;
        }
        throw NotFoundException.a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static void f(he.a aVar, int i10, int[] iArr) {
        int length = iArr.length;
        boolean h10 = aVar.h(i10);
        while (i10 > 0 && length >= 0) {
            i10--;
            if (aVar.h(i10) != h10) {
                length--;
                h10 = !h10;
            }
        }
        if (length < 0) {
            e(aVar, i10 + 1, iArr);
            return;
        }
        throw NotFoundException.a();
    }

    @Override // com.google.zxing.h
    public com.google.zxing.i a(com.google.zxing.b bVar, Map<DecodeHintType, ?> map) {
        boolean z10;
        try {
            return c(bVar, map);
        } catch (NotFoundException e10) {
            if (map != null && map.containsKey(DecodeHintType.TRY_HARDER)) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10 && bVar.e()) {
                com.google.zxing.b f10 = bVar.f();
                com.google.zxing.i c10 = c(f10, map);
                Map<ResultMetadataType, Object> d10 = c10.d();
                int i10 = SubsamplingScaleImageView.ORIENTATION_270;
                if (d10 != null) {
                    ResultMetadataType resultMetadataType = ResultMetadataType.ORIENTATION;
                    if (d10.containsKey(resultMetadataType)) {
                        i10 = (((Integer) d10.get(resultMetadataType)).intValue() + SubsamplingScaleImageView.ORIENTATION_270) % 360;
                    }
                }
                c10.h(ResultMetadataType.ORIENTATION, Integer.valueOf(i10));
                com.google.zxing.j[] e11 = c10.e();
                if (e11 != null) {
                    int c11 = f10.c();
                    for (int i11 = 0; i11 < e11.length; i11++) {
                        e11[i11] = new com.google.zxing.j((c11 - e11[i11].d()) - 1.0f, e11[i11].c());
                    }
                }
                return c10;
            }
            throw e10;
        }
    }

    public abstract com.google.zxing.i b(int i10, he.a aVar, Map<DecodeHintType, ?> map);

    @Override // com.google.zxing.h
    public void reset() {
    }
}
