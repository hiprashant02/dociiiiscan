package ke;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.c;
import com.google.zxing.datamatrix.encoder.SymbolShapeHint;
import com.google.zxing.l;
import java.util.Map;
import me.e;
import me.i;
import me.j;
import me.k;
/* compiled from: DataMatrixWriter.java */
/* loaded from: classes2.dex */
public final class b implements l {
    private static he.b b(xe.b bVar, int i10, int i11) {
        he.b bVar2;
        int e10 = bVar.e();
        int d10 = bVar.d();
        int max = Math.max(i10, e10);
        int max2 = Math.max(i11, d10);
        int min = Math.min(max / e10, max2 / d10);
        int i12 = (max - (e10 * min)) / 2;
        int i13 = (max2 - (d10 * min)) / 2;
        if (i11 >= d10 && i10 >= e10) {
            bVar2 = new he.b(i10, i11);
        } else {
            bVar2 = new he.b(e10, d10);
            i12 = 0;
            i13 = 0;
        }
        bVar2.b();
        int i14 = 0;
        while (i14 < d10) {
            int i15 = i12;
            int i16 = 0;
            while (i16 < e10) {
                if (bVar.b(i16, i14) == 1) {
                    bVar2.p(i15, i13, min, min);
                }
                i16++;
                i15 += min;
            }
            i14++;
            i13 += min;
        }
        return bVar2;
    }

    private static he.b c(e eVar, k kVar, int i10, int i11) {
        boolean z10;
        boolean z11;
        int h10 = kVar.h();
        int g10 = kVar.g();
        xe.b bVar = new xe.b(kVar.j(), kVar.i());
        int i12 = 0;
        for (int i13 = 0; i13 < g10; i13++) {
            if (i13 % kVar.f48863e == 0) {
                int i14 = 0;
                for (int i15 = 0; i15 < kVar.j(); i15++) {
                    if (i15 % 2 == 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    bVar.g(i14, i12, z11);
                    i14++;
                }
                i12++;
            }
            int i16 = 0;
            for (int i17 = 0; i17 < h10; i17++) {
                if (i17 % kVar.f48862d == 0) {
                    bVar.g(i16, i12, true);
                    i16++;
                }
                bVar.g(i16, i12, eVar.e(i17, i13));
                i16++;
                int i18 = kVar.f48862d;
                if (i17 % i18 == i18 - 1) {
                    if (i13 % 2 == 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    bVar.g(i16, i12, z10);
                    i16++;
                }
            }
            i12++;
            int i19 = kVar.f48863e;
            if (i13 % i19 == i19 - 1) {
                int i20 = 0;
                for (int i21 = 0; i21 < kVar.j(); i21++) {
                    bVar.g(i20, i12, true);
                    i20++;
                }
                i12++;
            }
        }
        return b(bVar, i10, i11);
    }

    @Override // com.google.zxing.l
    public he.b a(String str, BarcodeFormat barcodeFormat, int i10, int i11, Map<EncodeHintType, ?> map) {
        c cVar;
        if (!str.isEmpty()) {
            if (barcodeFormat == BarcodeFormat.DATA_MATRIX) {
                if (i10 >= 0 && i11 >= 0) {
                    SymbolShapeHint symbolShapeHint = SymbolShapeHint.FORCE_NONE;
                    c cVar2 = null;
                    if (map != null) {
                        SymbolShapeHint symbolShapeHint2 = (SymbolShapeHint) map.get(EncodeHintType.DATA_MATRIX_SHAPE);
                        if (symbolShapeHint2 != null) {
                            symbolShapeHint = symbolShapeHint2;
                        }
                        c cVar3 = (c) map.get(EncodeHintType.MIN_SIZE);
                        if (cVar3 == null) {
                            cVar3 = null;
                        }
                        cVar = (c) map.get(EncodeHintType.MAX_SIZE);
                        if (cVar == null) {
                            cVar = null;
                        }
                        cVar2 = cVar3;
                    } else {
                        cVar = null;
                    }
                    String b10 = j.b(str, symbolShapeHint, cVar2, cVar);
                    k l10 = k.l(b10.length(), symbolShapeHint, cVar2, cVar, true);
                    e eVar = new e(i.c(b10, l10), l10.h(), l10.g());
                    eVar.h();
                    return c(eVar, l10, i10, i11);
                }
                throw new IllegalArgumentException("Requested dimensions can't be negative: " + i10 + 'x' + i11);
            }
            throw new IllegalArgumentException("Can only encode DATA_MATRIX, but got ".concat(String.valueOf(barcodeFormat)));
        }
        throw new IllegalArgumentException("Found empty contents");
    }
}
