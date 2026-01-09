package com.bytedance.sdk.component.QlQ.zJ.zJ;

import com.inmobi.commons.core.configs.AdConfig;
import java.security.MessageDigest;
/* loaded from: classes.dex */
public class zJ {
    private static final char[] Ry = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static String Ry(String str) {
        if (str != null) {
            try {
                if (str.length() != 0) {
                    MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                    messageDigest.update(str.getBytes("UTF-8"));
                    return Ry(messageDigest.digest());
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static String Ry(byte[] bArr) {
        if (bArr != null) {
            return Ry(bArr, 0, bArr.length);
        }
        throw new NullPointerException("bytes is null");
    }

    public static String Ry(byte[] bArr, int i10, int i11) {
        if (bArr != null) {
            if (i10 >= 0 && i10 + i11 <= bArr.length) {
                int i12 = i11 * 2;
                char[] cArr = new char[i12];
                int i13 = 0;
                for (int i14 = 0; i14 < i11; i14++) {
                    int i15 = bArr[i14 + i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                    int i16 = i13 + 1;
                    char[] cArr2 = Ry;
                    cArr[i13] = cArr2[i15 >> 4];
                    i13 = i16 + 1;
                    cArr[i16] = cArr2[i15 & 15];
                }
                return new String(cArr, 0, i12);
            }
            throw new IndexOutOfBoundsException();
        }
        throw new NullPointerException("bytes is null");
    }
}
