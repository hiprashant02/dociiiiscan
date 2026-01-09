package com.inmobi.media;

import android.util.Base64;
import android.util.Log;
import com.microsoft.identity.common.java.crypto.key.AES256KeyLoader;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
/* renamed from: com.inmobi.media.a4  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0803a4 {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f22224a = 0;

    public static byte[] a(String str) {
        int i10;
        String str2;
        CharSequence X0;
        if (str != null) {
            int length = str.length() % 4;
            i10 = length + ((((length ^ 4) & ((-length) | length)) >> 31) & 4);
        } else {
            i10 = 0;
        }
        if (str != null) {
            X0 = kotlin.text.z.X0(str);
            str2 = X0.toString();
        } else {
            str2 = null;
        }
        String valueOf = String.valueOf(str2);
        for (int i11 = 0; i11 < i10; i11++) {
            valueOf = valueOf + com.ironsource.cc.T;
        }
        byte[] bytes = valueOf.getBytes(kotlin.text.e.f48076b);
        kotlin.jvm.internal.r.f(bytes, "this as java.lang.String).getBytes(charset)");
        return Base64.decode(bytes, 2);
    }

    public static String a(String data, byte[] bArr) {
        byte[] bArr2;
        kotlin.jvm.internal.r.g(data, "data");
        kotlin.jvm.internal.r.f("a4", "TAG");
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, AES256KeyLoader.AES_ALGORITHM);
        try {
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS7Padding");
            kotlin.jvm.internal.r.f(cipher, "getInstance(...)");
            cipher.init(1, secretKeySpec);
            byte[] bytes = data.getBytes(kotlin.text.e.f48076b);
            kotlin.jvm.internal.r.f(bytes, "this as java.lang.String).getBytes(charset)");
            bArr2 = cipher.doFinal(bytes);
        } catch (Throwable th2) {
            Log.d("a4", "SDK encountered unexpected error in getting encrypted AES bytes; " + th2.getMessage());
            bArr2 = null;
        }
        byte[] encode = Base64.encode(bArr2, 2);
        kotlin.jvm.internal.r.f(encode, "encode(...)");
        String str = new String(encode, kotlin.text.e.f48076b);
        kotlin.jvm.internal.r.f("a4", "TAG");
        return str;
    }
}
