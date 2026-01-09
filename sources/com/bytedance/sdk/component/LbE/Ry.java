package com.bytedance.sdk.component.LbE;

import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.sdk.component.utils.AC;
import com.ironsource.cc;
import com.microsoft.identity.common.java.crypto.key.AES256KeyLoader;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
/* loaded from: classes.dex */
public class Ry {
    private static String Ry;

    @Deprecated
    public static String Ry(String str, String str2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(), AES256KeyLoader.AES_ALGORITHM);
            if (TextUtils.isEmpty(Ry)) {
                Ry = Ry("AES/CBC/PKCS5Padding");
            }
            Cipher cipher = Cipher.getInstance(Ry);
            cipher.init(1, secretKeySpec);
            return Base64.encodeToString(cipher.doFinal(str.getBytes(cc.N)), 0);
        } catch (Throwable th2) {
            th2.getMessage();
            return null;
        }
    }

    public static String tU(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            byte[] decode = Base64.decode(str, 0);
            SecretKeySpec secretKeySpec = new SecretKeySpec(str3.getBytes(), AES256KeyLoader.AES_ALGORITHM);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, secretKeySpec, new IvParameterSpec(str2.getBytes()));
            return new String(cipher.doFinal(decode));
        } catch (Throwable th2) {
            AC.tU(th2.getMessage());
            return null;
        }
    }

    public static String Ry(String str, String str2, String str3) {
        SecretKeySpec secretKeySpec = new SecretKeySpec(str3.getBytes(), AES256KeyLoader.AES_ALGORITHM);
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(1, secretKeySpec, new IvParameterSpec(str2.getBytes()));
            return Base64.encodeToString(cipher.doFinal(str.getBytes(cc.N)), 0);
        } catch (Throwable th2) {
            AC.tU(th2.getMessage());
            return null;
        }
    }

    @Deprecated
    public static String tU(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            byte[] decode = Base64.decode(str, 0);
            SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(), AES256KeyLoader.AES_ALGORITHM);
            if (TextUtils.isEmpty(Ry)) {
                Ry = Ry("AES/CBC/PKCS5Padding");
            }
            Cipher cipher = Cipher.getInstance(Ry);
            cipher.init(2, secretKeySpec);
            return new String(cipher.doFinal(decode));
        } catch (Exception unused) {
            return null;
        }
    }

    public static String Ry(String str) {
        int[] iArr = new int[str.length()];
        iArr[4] = 6;
        iArr[5] = 1;
        iArr[6] = 1;
        return new String(Ry(str.getBytes(), iArr));
    }

    public static byte[] Ry(byte[] bArr, int[] iArr) {
        if (bArr == null || bArr.length == 0 || iArr == null || iArr.length == 0) {
            return bArr;
        }
        byte[] bArr2 = new byte[bArr.length];
        for (int i10 = 0; i10 < bArr.length; i10++) {
            bArr2[i10] = (byte) (bArr[i10] ^ iArr[i10 % iArr.length]);
        }
        return bArr2;
    }
}
