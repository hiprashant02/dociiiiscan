package com.microsoft.graph.serializer;

import com.google.common.io.BaseEncoding;
import java.util.Objects;
/* compiled from: ByteArraySerializer.java */
/* loaded from: classes4.dex */
public final class b {
    public static byte[] a(String str) {
        Objects.requireNonNull(str, "parameter strVal cannot be null");
        return BaseEncoding.a().b(str);
    }

    public static String b(byte[] bArr) {
        Objects.requireNonNull(bArr, "parameter src cannot be null");
        return BaseEncoding.a().e(bArr);
    }
}
