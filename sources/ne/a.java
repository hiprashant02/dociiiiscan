package ne;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.h;
import com.google.zxing.i;
import com.google.zxing.j;
import he.b;
import he.d;
import java.util.Map;
import oe.c;
/* compiled from: MaxiCodeReader.java */
/* loaded from: classes2.dex */
public final class a implements h {

    /* renamed from: b  reason: collision with root package name */
    private static final j[] f49259b = new j[0];

    /* renamed from: a  reason: collision with root package name */
    private final c f49260a = new c();

    private static b b(b bVar) {
        int[] h10 = bVar.h();
        if (h10 != null) {
            int i10 = h10[0];
            int i11 = h10[1];
            int i12 = h10[2];
            int i13 = h10[3];
            b bVar2 = new b(30, 33);
            for (int i14 = 0; i14 < 33; i14++) {
                int i15 = (((i14 * i13) + (i13 / 2)) / 33) + i11;
                for (int i16 = 0; i16 < 30; i16++) {
                    if (bVar.e(((((i16 * i12) + (i12 / 2)) + (((i14 & 1) * i12) / 2)) / 30) + i10, i15)) {
                        bVar2.o(i16, i14);
                    }
                }
            }
            return bVar2;
        }
        throw NotFoundException.a();
    }

    @Override // com.google.zxing.h
    public i a(com.google.zxing.b bVar, Map<DecodeHintType, ?> map) {
        if (map != null && map.containsKey(DecodeHintType.PURE_BARCODE)) {
            d b10 = this.f49260a.b(b(bVar.a()), map);
            i iVar = new i(b10.h(), b10.e(), f49259b, BarcodeFormat.MAXICODE);
            String b11 = b10.b();
            if (b11 != null) {
                iVar.h(ResultMetadataType.ERROR_CORRECTION_LEVEL, b11);
            }
            return iVar;
        }
        throw NotFoundException.a();
    }

    @Override // com.google.zxing.h
    public void reset() {
    }
}
