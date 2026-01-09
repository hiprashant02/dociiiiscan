package com.vungle.ads.internal.util;

import android.util.Base64;
import java.io.ByteArrayOutputStream;
import java.util.zip.GZIPOutputStream;
/* compiled from: InputOutputUtils.kt */
/* loaded from: classes5.dex */
public final class l {
    public static final l INSTANCE = new l();

    private l() {
    }

    public final String convertForSending(String stringToConvert) {
        kotlin.jvm.internal.r.g(stringToConvert, "stringToConvert");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(stringToConvert.length());
        try {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            byte[] bytes = stringToConvert.getBytes(kotlin.text.e.f48076b);
            kotlin.jvm.internal.r.f(bytes, "this as java.lang.String).getBytes(charset)");
            gZIPOutputStream.write(bytes);
            gZIPOutputStream.close();
            String encodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
            kotlin.jvm.internal.r.f(encodeToString, "encodeToString(compressed, Base64.NO_WRAP)");
            hk.b.a(gZIPOutputStream, null);
            hk.b.a(byteArrayOutputStream, null);
            return encodeToString;
        } finally {
        }
    }
}
