package com.cv.lufick.common.helper;

import android.text.TextUtils;
import com.microsoft.identity.common.java.crypto.IDevicePopManager;
import java.security.MessageDigest;
/* compiled from: EncHelper.java */
/* loaded from: classes2.dex */
public class o1 {
    private static String a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i10 = 0; i10 < bArr.length; i10++) {
            int i11 = (bArr[i10] >>> 4) & 15;
            int i12 = 0;
            while (true) {
                if (i11 >= 0 && i11 <= 9) {
                    stringBuffer.append((char) (i11 + 48));
                } else {
                    stringBuffer.append((char) ((i11 - 10) + 97));
                }
                i11 = bArr[i10] & 15;
                int i13 = i12 + 1;
                if (i12 >= 1) {
                    break;
                }
                i12 = i13;
            }
        }
        return stringBuffer.toString();
    }

    public static String b(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(IDevicePopManager.SHA_1);
            messageDigest.reset();
            str2 = a(messageDigest.digest(str.getBytes("UTF-8")));
        } catch (Throwable th2) {
            o6.a.h(th2);
            str2 = null;
        }
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        return str2;
    }
}
