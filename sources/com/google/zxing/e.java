package com.google.zxing;

import com.google.zxing.oned.o;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
/* compiled from: MultiFormatReader.java */
/* loaded from: classes2.dex */
public final class e implements h {

    /* renamed from: a  reason: collision with root package name */
    private Map<DecodeHintType, ?> f20374a;

    /* renamed from: b  reason: collision with root package name */
    private h[] f20375b;

    private i b(b bVar) {
        h[] hVarArr = this.f20375b;
        if (hVarArr != null) {
            for (h hVar : hVarArr) {
                try {
                    return hVar.a(bVar, this.f20374a);
                } catch (ReaderException unused) {
                }
            }
        }
        throw NotFoundException.a();
    }

    @Override // com.google.zxing.h
    public i a(b bVar, Map<DecodeHintType, ?> map) {
        d(map);
        return b(bVar);
    }

    public i c(b bVar) {
        if (this.f20375b == null) {
            d(null);
        }
        return b(bVar);
    }

    public void d(Map<DecodeHintType, ?> map) {
        boolean z10;
        Collection collection;
        this.f20374a = map;
        boolean z11 = true;
        if (map != null && map.containsKey(DecodeHintType.TRY_HARDER)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (map == null) {
            collection = null;
        } else {
            collection = (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
        }
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (!collection.contains(BarcodeFormat.UPC_A) && !collection.contains(BarcodeFormat.UPC_E) && !collection.contains(BarcodeFormat.EAN_13) && !collection.contains(BarcodeFormat.EAN_8) && !collection.contains(BarcodeFormat.CODABAR) && !collection.contains(BarcodeFormat.CODE_39) && !collection.contains(BarcodeFormat.CODE_93) && !collection.contains(BarcodeFormat.CODE_128) && !collection.contains(BarcodeFormat.ITF) && !collection.contains(BarcodeFormat.RSS_14) && !collection.contains(BarcodeFormat.RSS_EXPANDED)) {
                z11 = false;
            }
            if (z11 && !z10) {
                arrayList.add(new o(map));
            }
            if (collection.contains(BarcodeFormat.QR_CODE)) {
                arrayList.add(new ve.a());
            }
            if (collection.contains(BarcodeFormat.DATA_MATRIX)) {
                arrayList.add(new ke.a());
            }
            if (collection.contains(BarcodeFormat.AZTEC)) {
                arrayList.add(new ee.b());
            }
            if (collection.contains(BarcodeFormat.PDF_417)) {
                arrayList.add(new re.b());
            }
            if (collection.contains(BarcodeFormat.MAXICODE)) {
                arrayList.add(new ne.a());
            }
            if (z11 && z10) {
                arrayList.add(new o(map));
            }
        }
        if (arrayList.isEmpty()) {
            if (!z10) {
                arrayList.add(new o(map));
            }
            arrayList.add(new ve.a());
            arrayList.add(new ke.a());
            arrayList.add(new ee.b());
            arrayList.add(new re.b());
            arrayList.add(new ne.a());
            if (z10) {
                arrayList.add(new o(map));
            }
        }
        this.f20375b = (h[]) arrayList.toArray(new h[arrayList.size()]);
    }

    @Override // com.google.zxing.h
    public void reset() {
        h[] hVarArr = this.f20375b;
        if (hVarArr != null) {
            for (h hVar : hVarArr) {
                hVar.reset();
            }
        }
    }
}
