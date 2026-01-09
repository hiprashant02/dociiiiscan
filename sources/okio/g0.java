package okio;
/* compiled from: -JvmPlatform.kt */
/* loaded from: classes5.dex */
public final class g0 {
    public static final byte[] a(String str) {
        kotlin.jvm.internal.r.g(str, "<this>");
        byte[] bytes = str.getBytes(kotlin.text.e.f48076b);
        kotlin.jvm.internal.r.f(bytes, "this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    public static final String b(byte[] bArr) {
        kotlin.jvm.internal.r.g(bArr, "<this>");
        return new String(bArr, kotlin.text.e.f48076b);
    }
}
