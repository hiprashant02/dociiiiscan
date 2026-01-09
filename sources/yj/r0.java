package yj;

import java.util.LinkedHashSet;
import java.util.Set;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Sets.kt */
/* loaded from: classes5.dex */
public class r0 extends q0 {
    public static <T> Set<T> d() {
        return d0.f55363a;
    }

    public static <T> Set<T> e(T... elements) {
        int d10;
        kotlin.jvm.internal.r.g(elements, "elements");
        d10 = l0.d(elements.length);
        return (Set) n.K(elements, new LinkedHashSet(d10));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> Set<T> f(Set<? extends T> set) {
        kotlin.jvm.internal.r.g(set, "<this>");
        int size = set.size();
        if (size != 0) {
            if (size == 1) {
                return p0.c(set.iterator().next());
            }
            return set;
        }
        return p0.d();
    }

    public static <T> Set<T> g(T... elements) {
        kotlin.jvm.internal.r.g(elements, "elements");
        return n.N(elements);
    }
}
