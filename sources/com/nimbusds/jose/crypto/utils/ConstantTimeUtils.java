package com.nimbusds.jose.crypto.utils;
/* loaded from: classes2.dex */
public class ConstantTimeUtils {
    private ConstantTimeUtils() {
    }

    public static boolean areEqual(byte[] bArr, byte[] bArr2) {
        if (bArr.length != bArr2.length) {
            return false;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < bArr.length; i11++) {
            i10 |= bArr[i11] ^ bArr2[i11];
        }
        if (i10 != 0) {
            return false;
        }
        return true;
    }
}
