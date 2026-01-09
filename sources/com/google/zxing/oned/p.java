package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
/* compiled from: MultiFormatUPCEANReader.java */
/* loaded from: classes2.dex */
public final class p extends q {

    /* renamed from: a  reason: collision with root package name */
    private final x[] f20426a;

    public p(Map<DecodeHintType, ?> map) {
        Collection collection;
        if (map == null) {
            collection = null;
        } else {
            collection = (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
        }
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(BarcodeFormat.EAN_13)) {
                arrayList.add(new h());
            } else if (collection.contains(BarcodeFormat.UPC_A)) {
                arrayList.add(new s());
            }
            if (collection.contains(BarcodeFormat.EAN_8)) {
                arrayList.add(new j());
            }
            if (collection.contains(BarcodeFormat.UPC_E)) {
                arrayList.add(new z());
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new h());
            arrayList.add(new j());
            arrayList.add(new z());
        }
        this.f20426a = (x[]) arrayList.toArray(new x[arrayList.size()]);
    }

    @Override // com.google.zxing.oned.q
    public com.google.zxing.i b(int i10, he.a aVar, Map<DecodeHintType, ?> map) {
        boolean z10;
        Collection collection;
        boolean z11;
        int[] o10 = x.o(aVar);
        for (x xVar : this.f20426a) {
            try {
                com.google.zxing.i l10 = xVar.l(i10, aVar, o10, map);
                if (l10.b() == BarcodeFormat.EAN_13 && l10.f().charAt(0) == '0') {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (map == null) {
                    collection = null;
                } else {
                    collection = (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
                }
                if (collection != null && !collection.contains(BarcodeFormat.UPC_A)) {
                    z11 = false;
                    if (!z10 && z11) {
                        com.google.zxing.i iVar = new com.google.zxing.i(l10.f().substring(1), l10.c(), l10.e(), BarcodeFormat.UPC_A);
                        iVar.g(l10.d());
                        return iVar;
                    }
                    return l10;
                }
                z11 = true;
                if (!z10) {
                }
                return l10;
            } catch (ReaderException unused) {
            }
        }
        throw NotFoundException.a();
    }

    @Override // com.google.zxing.oned.q, com.google.zxing.h
    public void reset() {
        for (x xVar : this.f20426a) {
            xVar.reset();
        }
    }
}
