package io.grpc.okhttp.internal;

import java.io.UnsupportedEncodingException;
/* compiled from: Credentials.java */
/* loaded from: classes5.dex */
public final class b {
    public static String a(String str, String str2) {
        try {
            String a10 = okio.h.n((str + ":" + str2).getBytes("ISO-8859-1")).a();
            return "Basic " + a10;
        } catch (UnsupportedEncodingException unused) {
            throw new AssertionError();
        }
    }
}
