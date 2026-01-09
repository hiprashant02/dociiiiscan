package com.google.zxing.qrcode.decoder;

import com.google.zxing.qrcode.decoder.g;
/* compiled from: DataBlock.java */
/* loaded from: classes2.dex */
final class b {

    /* renamed from: a  reason: collision with root package name */
    private final int f20508a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f20509b;

    private b(int i10, byte[] bArr) {
        this.f20508a = i10;
        this.f20509b = bArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static b[] b(byte[] bArr, g gVar, ErrorCorrectionLevel errorCorrectionLevel) {
        int i10;
        if (bArr.length == gVar.h()) {
            g.b f10 = gVar.f(errorCorrectionLevel);
            g.a[] a10 = f10.a();
            int i11 = 0;
            for (g.a aVar : a10) {
                i11 += aVar.a();
            }
            b[] bVarArr = new b[i11];
            int i12 = 0;
            for (g.a aVar2 : a10) {
                int i13 = 0;
                while (i13 < aVar2.a()) {
                    int b10 = aVar2.b();
                    bVarArr[i12] = new b(b10, new byte[f10.b() + b10]);
                    i13++;
                    i12++;
                }
            }
            int length = bVarArr[0].f20509b.length;
            int i14 = i11 - 1;
            while (i14 >= 0 && bVarArr[i14].f20509b.length != length) {
                i14--;
            }
            int i15 = i14 + 1;
            int b11 = length - f10.b();
            int i16 = 0;
            for (int i17 = 0; i17 < b11; i17++) {
                int i18 = 0;
                while (i18 < i12) {
                    bVarArr[i18].f20509b[i17] = bArr[i16];
                    i18++;
                    i16++;
                }
            }
            int i19 = i15;
            while (i19 < i12) {
                bVarArr[i19].f20509b[b11] = bArr[i16];
                i19++;
                i16++;
            }
            int length2 = bVarArr[0].f20509b.length;
            while (b11 < length2) {
                int i20 = 0;
                while (i20 < i12) {
                    if (i20 < i15) {
                        i10 = b11;
                    } else {
                        i10 = b11 + 1;
                    }
                    bVarArr[i20].f20509b[i10] = bArr[i16];
                    i20++;
                    i16++;
                }
                b11++;
            }
            return bVarArr;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte[] a() {
        return this.f20509b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c() {
        return this.f20508a;
    }
}
