package com.google.common.collect;

import java.lang.reflect.Array;
/* compiled from: ObjectArrays.java */
/* loaded from: classes3.dex */
public final class r {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object a(Object obj, int i10) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("at index " + i10);
    }

    public static <T> T[] b(T[] tArr, T[] tArr2, Class<T> cls) {
        T[] tArr3 = (T[]) c(cls, tArr.length + tArr2.length);
        System.arraycopy(tArr, 0, tArr3, 0, tArr.length);
        System.arraycopy(tArr2, 0, tArr3, tArr.length, tArr2.length);
        return tArr3;
    }

    public static <T> T[] c(Class<T> cls, int i10) {
        return (T[]) ((Object[]) Array.newInstance((Class<?>) cls, i10));
    }

    public static <T> T[] d(T[] tArr, int i10) {
        return (T[]) t.b(tArr, i10);
    }
}
