package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import java.util.Map;
/* compiled from: UPCAReader.java */
/* loaded from: classes2.dex */
public final class s extends x {

    /* renamed from: i  reason: collision with root package name */
    private final x f20450i = new h();

    private static com.google.zxing.i r(com.google.zxing.i iVar) {
        String f10 = iVar.f();
        if (f10.charAt(0) == '0') {
            com.google.zxing.i iVar2 = new com.google.zxing.i(f10.substring(1), null, iVar.e(), BarcodeFormat.UPC_A);
            if (iVar.d() != null) {
                iVar2.g(iVar.d());
            }
            return iVar2;
        }
        throw FormatException.a();
    }

    @Override // com.google.zxing.oned.q, com.google.zxing.h
    public com.google.zxing.i a(com.google.zxing.b bVar, Map<DecodeHintType, ?> map) {
        return r(this.f20450i.a(bVar, map));
    }

    @Override // com.google.zxing.oned.x, com.google.zxing.oned.q
    public com.google.zxing.i b(int i10, he.a aVar, Map<DecodeHintType, ?> map) {
        return r(this.f20450i.b(i10, aVar, map));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.zxing.oned.x
    public int k(he.a aVar, int[] iArr, StringBuilder sb2) {
        return this.f20450i.k(aVar, iArr, sb2);
    }

    @Override // com.google.zxing.oned.x
    public com.google.zxing.i l(int i10, he.a aVar, int[] iArr, Map<DecodeHintType, ?> map) {
        return r(this.f20450i.l(i10, aVar, iArr, map));
    }

    @Override // com.google.zxing.oned.x
    BarcodeFormat p() {
        return BarcodeFormat.UPC_A;
    }
}
