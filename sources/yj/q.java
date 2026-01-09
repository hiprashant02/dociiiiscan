package yj;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CollectionsJVM.kt */
/* loaded from: classes5.dex */
public class q {
    public static <E> List<E> a(List<E> builder) {
        kotlin.jvm.internal.r.g(builder, "builder");
        return ((zj.b) builder).o();
    }

    public static final <T> Object[] b(T[] tArr, boolean z10) {
        kotlin.jvm.internal.r.g(tArr, "<this>");
        if (!z10 || !kotlin.jvm.internal.r.b(tArr.getClass(), Object[].class)) {
            Object[] copyOf = Arrays.copyOf(tArr, tArr.length, Object[].class);
            kotlin.jvm.internal.r.f(copyOf, "copyOf(...)");
            return copyOf;
        }
        return tArr;
    }

    public static <E> List<E> c() {
        return new zj.b(0, 1, null);
    }

    public static <T> List<T> d(T t10) {
        List<T> singletonList = Collections.singletonList(t10);
        kotlin.jvm.internal.r.f(singletonList, "singletonList(...)");
        return singletonList;
    }

    public static <T> T[] e(int i10, T[] array) {
        kotlin.jvm.internal.r.g(array, "array");
        if (i10 < array.length) {
            array[i10] = null;
        }
        return array;
    }
}
