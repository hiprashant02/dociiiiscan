package ke;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.datamatrix.decoder.c;
import com.google.zxing.h;
import com.google.zxing.i;
import com.google.zxing.j;
import he.d;
import he.f;
import java.util.List;
import java.util.Map;
/* compiled from: DataMatrixReader.java */
/* loaded from: classes2.dex */
public final class a implements h {

    /* renamed from: b  reason: collision with root package name */
    private static final j[] f47723b = new j[0];

    /* renamed from: a  reason: collision with root package name */
    private final c f47724a = new c();

    private static he.b b(he.b bVar) {
        int[] k10 = bVar.k();
        int[] g10 = bVar.g();
        if (k10 != null && g10 != null) {
            int c10 = c(k10, bVar);
            int i10 = k10[1];
            int i11 = g10[1];
            int i12 = k10[0];
            int i13 = ((g10[0] - i12) + 1) / c10;
            int i14 = ((i11 - i10) + 1) / c10;
            if (i13 > 0 && i14 > 0) {
                int i15 = c10 / 2;
                int i16 = i10 + i15;
                int i17 = i12 + i15;
                he.b bVar2 = new he.b(i13, i14);
                for (int i18 = 0; i18 < i14; i18++) {
                    int i19 = (i18 * c10) + i16;
                    for (int i20 = 0; i20 < i13; i20++) {
                        if (bVar.e((i20 * c10) + i17, i19)) {
                            bVar2.o(i20, i18);
                        }
                    }
                }
                return bVar2;
            }
            throw NotFoundException.a();
        }
        throw NotFoundException.a();
    }

    private static int c(int[] iArr, he.b bVar) {
        int l10 = bVar.l();
        int i10 = iArr[0];
        int i11 = iArr[1];
        while (i10 < l10 && bVar.e(i10, i11)) {
            i10++;
        }
        if (i10 != l10) {
            int i12 = i10 - iArr[0];
            if (i12 != 0) {
                return i12;
            }
            throw NotFoundException.a();
        }
        throw NotFoundException.a();
    }

    @Override // com.google.zxing.h
    public i a(com.google.zxing.b bVar, Map<DecodeHintType, ?> map) {
        j[] b10;
        d dVar;
        if (map != null && map.containsKey(DecodeHintType.PURE_BARCODE)) {
            dVar = this.f47724a.b(b(bVar.a()));
            b10 = f47723b;
        } else {
            f c10 = new le.a(bVar.a()).c();
            d b11 = this.f47724a.b(c10.a());
            b10 = c10.b();
            dVar = b11;
        }
        i iVar = new i(dVar.h(), dVar.e(), b10, BarcodeFormat.DATA_MATRIX);
        List<byte[]> a10 = dVar.a();
        if (a10 != null) {
            iVar.h(ResultMetadataType.BYTE_SEGMENTS, a10);
        }
        String b12 = dVar.b();
        if (b12 != null) {
            iVar.h(ResultMetadataType.ERROR_CORRECTION_LEVEL, b12);
        }
        return iVar;
    }

    @Override // com.google.zxing.h
    public void reset() {
    }
}
