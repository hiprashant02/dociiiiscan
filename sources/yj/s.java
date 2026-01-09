package yj;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Iterables.kt */
/* loaded from: classes5.dex */
public class s extends r {
    public static <T> int t(Iterable<? extends T> iterable, int i10) {
        kotlin.jvm.internal.r.g(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).size();
        }
        return i10;
    }

    public static final <T> Integer u(Iterable<? extends T> iterable) {
        kotlin.jvm.internal.r.g(iterable, "<this>");
        if (iterable instanceof Collection) {
            return Integer.valueOf(((Collection) iterable).size());
        }
        return null;
    }

    public static <T> List<T> v(Iterable<? extends Iterable<? extends T>> iterable) {
        kotlin.jvm.internal.r.g(iterable, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Iterable<? extends T> iterable2 : iterable) {
            p.y(arrayList, iterable2);
        }
        return arrayList;
    }
}
