package ve;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.h;
import com.google.zxing.i;
import com.google.zxing.j;
import com.google.zxing.qrcode.decoder.d;
import he.f;
import java.util.List;
import java.util.Map;
import we.c;
/* compiled from: QRCodeReader.java */
/* loaded from: classes2.dex */
public class a implements h {

    /* renamed from: b  reason: collision with root package name */
    private static final j[] f53901b = new j[0];

    /* renamed from: a  reason: collision with root package name */
    private final d f53902a = new d();

    private static he.b b(he.b bVar) {
        int[] k10 = bVar.k();
        int[] g10 = bVar.g();
        if (k10 != null && g10 != null) {
            float c10 = c(k10, bVar);
            int i10 = k10[1];
            int i11 = g10[1];
            int i12 = k10[0];
            int i13 = g10[0];
            if (i12 < i13 && i10 < i11) {
                int i14 = i11 - i10;
                if (i14 != i13 - i12 && (i13 = i12 + i14) >= bVar.l()) {
                    throw NotFoundException.a();
                }
                int round = Math.round(((i13 - i12) + 1) / c10);
                int round2 = Math.round((i14 + 1) / c10);
                if (round > 0 && round2 > 0) {
                    if (round2 == round) {
                        int i15 = (int) (c10 / 2.0f);
                        int i16 = i10 + i15;
                        int i17 = i12 + i15;
                        int i18 = (((int) ((round - 1) * c10)) + i17) - i13;
                        if (i18 > 0) {
                            if (i18 <= i15) {
                                i17 -= i18;
                            } else {
                                throw NotFoundException.a();
                            }
                        }
                        int i19 = (((int) ((round2 - 1) * c10)) + i16) - i11;
                        if (i19 > 0) {
                            if (i19 <= i15) {
                                i16 -= i19;
                            } else {
                                throw NotFoundException.a();
                            }
                        }
                        he.b bVar2 = new he.b(round, round2);
                        for (int i20 = 0; i20 < round2; i20++) {
                            int i21 = ((int) (i20 * c10)) + i16;
                            for (int i22 = 0; i22 < round; i22++) {
                                if (bVar.e(((int) (i22 * c10)) + i17, i21)) {
                                    bVar2.o(i22, i20);
                                }
                            }
                        }
                        return bVar2;
                    }
                    throw NotFoundException.a();
                }
                throw NotFoundException.a();
            }
            throw NotFoundException.a();
        }
        throw NotFoundException.a();
    }

    private static float c(int[] iArr, he.b bVar) {
        int i10 = bVar.i();
        int l10 = bVar.l();
        int i11 = iArr[0];
        boolean z10 = true;
        int i12 = iArr[1];
        int i13 = 0;
        while (i11 < l10 && i12 < i10) {
            if (z10 != bVar.e(i11, i12)) {
                i13++;
                if (i13 == 5) {
                    break;
                }
                z10 = !z10;
            }
            i11++;
            i12++;
        }
        if (i11 != l10 && i12 != i10) {
            return (i11 - iArr[0]) / 7.0f;
        }
        throw NotFoundException.a();
    }

    @Override // com.google.zxing.h
    public final i a(com.google.zxing.b bVar, Map<DecodeHintType, ?> map) {
        j[] b10;
        he.d dVar;
        if (map != null && map.containsKey(DecodeHintType.PURE_BARCODE)) {
            dVar = this.f53902a.c(b(bVar.a()), map);
            b10 = f53901b;
        } else {
            f e10 = new c(bVar.a()).e(map);
            he.d c10 = this.f53902a.c(e10.a(), map);
            b10 = e10.b();
            dVar = c10;
        }
        if (dVar.d() instanceof com.google.zxing.qrcode.decoder.f) {
            ((com.google.zxing.qrcode.decoder.f) dVar.d()).a(b10);
        }
        i iVar = new i(dVar.h(), dVar.e(), b10, BarcodeFormat.QR_CODE);
        List<byte[]> a10 = dVar.a();
        if (a10 != null) {
            iVar.h(ResultMetadataType.BYTE_SEGMENTS, a10);
        }
        String b11 = dVar.b();
        if (b11 != null) {
            iVar.h(ResultMetadataType.ERROR_CORRECTION_LEVEL, b11);
        }
        if (dVar.i()) {
            iVar.h(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE, Integer.valueOf(dVar.g()));
            iVar.h(ResultMetadataType.STRUCTURED_APPEND_PARITY, Integer.valueOf(dVar.f()));
        }
        return iVar;
    }

    @Override // com.google.zxing.h
    public void reset() {
    }
}
