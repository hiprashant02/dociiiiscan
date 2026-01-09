package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import java.util.EnumMap;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: UPCEANExtension2Support.java */
/* loaded from: classes2.dex */
public final class u {

    /* renamed from: a  reason: collision with root package name */
    private final int[] f20452a = new int[4];

    /* renamed from: b  reason: collision with root package name */
    private final StringBuilder f20453b = new StringBuilder();

    private int a(he.a aVar, int[] iArr, StringBuilder sb2) {
        int[] iArr2 = this.f20452a;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int l10 = aVar.l();
        int i10 = iArr[1];
        int i11 = 0;
        for (int i12 = 0; i12 < 2 && i10 < l10; i12++) {
            int i13 = x.i(aVar, iArr2, i10, x.f20464h);
            sb2.append((char) ((i13 % 10) + 48));
            for (int i14 : iArr2) {
                i10 += i14;
            }
            if (i13 >= 10) {
                i11 |= 1 << (1 - i12);
            }
            if (i12 != 1) {
                i10 = aVar.k(aVar.j(i10));
            }
        }
        if (sb2.length() == 2) {
            if (Integer.parseInt(sb2.toString()) % 4 == i11) {
                return i10;
            }
            throw NotFoundException.a();
        }
        throw NotFoundException.a();
    }

    private static Map<ResultMetadataType, Object> c(String str) {
        if (str.length() != 2) {
            return null;
        }
        EnumMap enumMap = new EnumMap(ResultMetadataType.class);
        enumMap.put((EnumMap) ResultMetadataType.ISSUE_NUMBER, (ResultMetadataType) Integer.valueOf(str));
        return enumMap;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.google.zxing.i b(int i10, he.a aVar, int[] iArr) {
        StringBuilder sb2 = this.f20453b;
        sb2.setLength(0);
        int a10 = a(aVar, iArr, sb2);
        String sb3 = sb2.toString();
        Map<ResultMetadataType, Object> c10 = c(sb3);
        float f10 = i10;
        com.google.zxing.i iVar = new com.google.zxing.i(sb3, null, new com.google.zxing.j[]{new com.google.zxing.j((iArr[0] + iArr[1]) / 2.0f, f10), new com.google.zxing.j(a10, f10)}, BarcodeFormat.UPC_EAN_EXTENSION);
        if (c10 != null) {
            iVar.g(c10);
        }
        return iVar;
    }
}
