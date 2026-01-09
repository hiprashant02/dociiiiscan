package org.bouncycastle.crypto;

import oo.j;
/* loaded from: classes5.dex */
public abstract class g {
    public static byte[] a(char[] cArr) {
        if (cArr != null && cArr.length > 0) {
            byte[] bArr = new byte[(cArr.length + 1) * 2];
            for (int i10 = 0; i10 != cArr.length; i10++) {
                int i11 = i10 * 2;
                char c10 = cArr[i10];
                bArr[i11] = (byte) (c10 >>> '\b');
                bArr[i11 + 1] = (byte) c10;
            }
            return bArr;
        }
        return new byte[0];
    }

    public static byte[] b(char[] cArr) {
        if (cArr != null) {
            int length = cArr.length;
            byte[] bArr = new byte[length];
            for (int i10 = 0; i10 != length; i10++) {
                bArr[i10] = (byte) cArr[i10];
            }
            return bArr;
        }
        return new byte[0];
    }

    public static byte[] c(char[] cArr) {
        if (cArr != null) {
            return j.h(cArr);
        }
        return new byte[0];
    }
}
