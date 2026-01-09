package kotlin.jvm.internal;

import java.util.Iterator;
/* compiled from: ArrayIterator.kt */
/* loaded from: classes5.dex */
public final class b {
    public static final <T> Iterator<T> a(T[] array) {
        r.g(array, "array");
        return new a(array);
    }
}
