package io.opentelemetry.api.internal;
/* loaded from: classes5.dex */
public final class TemporaryBuffers {
    private static final ThreadLocal<char[]> CHAR_ARRAY = new ThreadLocal<>();

    private TemporaryBuffers() {
    }

    public static char[] chars(int i10) {
        ThreadLocal<char[]> threadLocal = CHAR_ARRAY;
        char[] cArr = threadLocal.get();
        if (cArr == null || cArr.length < i10) {
            char[] cArr2 = new char[i10];
            threadLocal.set(cArr2);
            return cArr2;
        }
        return cArr;
    }

    static void clearChars() {
        CHAR_ARRAY.set(null);
    }
}
