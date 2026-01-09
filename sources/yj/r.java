package yj;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
/* compiled from: Collections.kt */
/* loaded from: classes5.dex */
public class r extends q {
    public static <T> ArrayList<T> f(T... elements) {
        kotlin.jvm.internal.r.g(elements, "elements");
        if (elements.length == 0) {
            return new ArrayList<>();
        }
        return new ArrayList<>(new g(elements, true));
    }

    public static final <T> Collection<T> g(T[] tArr) {
        kotlin.jvm.internal.r.g(tArr, "<this>");
        return new g(tArr, false);
    }

    public static final <T extends Comparable<? super T>> int h(List<? extends T> list, T t10, int i10, int i11) {
        int a10;
        kotlin.jvm.internal.r.g(list, "<this>");
        q(list.size(), i10, i11);
        int i12 = i11 - 1;
        while (i10 <= i12) {
            int i13 = (i10 + i12) >>> 1;
            a10 = ak.b.a(list.get(i13), t10);
            if (a10 < 0) {
                i10 = i13 + 1;
            } else if (a10 > 0) {
                i12 = i13 - 1;
            } else {
                return i13;
            }
        }
        return -(i10 + 1);
    }

    public static /* synthetic */ int i(List list, Comparable comparable, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = list.size();
        }
        return h(list, comparable, i10, i11);
    }

    public static <T> List<T> j() {
        return b0.f55354a;
    }

    public static ok.d k(Collection<?> collection) {
        kotlin.jvm.internal.r.g(collection, "<this>");
        return new ok.d(0, collection.size() - 1);
    }

    public static <T> int l(List<? extends T> list) {
        kotlin.jvm.internal.r.g(list, "<this>");
        return list.size() - 1;
    }

    public static <T> List<T> m(T... elements) {
        List<T> j10;
        List<T> c10;
        kotlin.jvm.internal.r.g(elements, "elements");
        if (elements.length > 0) {
            c10 = l.c(elements);
            return c10;
        }
        j10 = j();
        return j10;
    }

    public static <T> List<T> n(T... elements) {
        List<T> v10;
        kotlin.jvm.internal.r.g(elements, "elements");
        v10 = n.v(elements);
        return v10;
    }

    public static <T> List<T> o(T... elements) {
        kotlin.jvm.internal.r.g(elements, "elements");
        if (elements.length == 0) {
            return new ArrayList();
        }
        return new ArrayList(new g(elements, true));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> List<T> p(List<? extends T> list) {
        List<T> j10;
        List<T> d10;
        kotlin.jvm.internal.r.g(list, "<this>");
        int size = list.size();
        if (size == 0) {
            j10 = j();
            return j10;
        } else if (size == 1) {
            d10 = q.d(list.get(0));
            return d10;
        } else {
            return list;
        }
    }

    private static final void q(int i10, int i11, int i12) {
        if (i11 <= i12) {
            if (i11 >= 0) {
                if (i12 <= i10) {
                    return;
                }
                throw new IndexOutOfBoundsException("toIndex (" + i12 + ") is greater than size (" + i10 + ").");
            }
            throw new IndexOutOfBoundsException("fromIndex (" + i11 + ") is less than zero.");
        }
        throw new IllegalArgumentException("fromIndex (" + i11 + ") is greater than toIndex (" + i12 + ").");
    }

    public static void r() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    public static void s() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
