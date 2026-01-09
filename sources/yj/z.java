package yj;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
/* compiled from: _Collections.kt */
/* loaded from: classes5.dex */
public class z extends y {

    /* compiled from: Sequences.kt */
    /* loaded from: classes5.dex */
    public static final class a<T> implements qk.d<T> {

        /* renamed from: a */
        final /* synthetic */ Iterable f55377a;

        public a(Iterable iterable) {
            this.f55377a = iterable;
        }

        @Override // qk.d
        public Iterator<T> iterator() {
            return this.f55377a.iterator();
        }
    }

    public static <T> qk.d<T> D(Iterable<? extends T> iterable) {
        kotlin.jvm.internal.r.g(iterable, "<this>");
        return new a(iterable);
    }

    public static <T> boolean E(Iterable<? extends T> iterable, T t10) {
        kotlin.jvm.internal.r.g(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(t10);
        }
        if (N(iterable, t10) >= 0) {
            return true;
        }
        return false;
    }

    public static <T> List<T> F(Iterable<? extends T> iterable) {
        List<T> i02;
        kotlin.jvm.internal.r.g(iterable, "<this>");
        i02 = i0(l0(iterable));
        return i02;
    }

    public static <T> List<T> G(List<? extends T> list, int i10) {
        boolean z10;
        int b10;
        List<T> d02;
        kotlin.jvm.internal.r.g(list, "<this>");
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            List<? extends T> list2 = list;
            b10 = ok.g.b(list.size() - i10, 0);
            d02 = d0(list2, b10);
            return d02;
        }
        throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
    }

    public static <T> List<T> H(Iterable<? extends T> iterable) {
        kotlin.jvm.internal.r.g(iterable, "<this>");
        return (List) I(iterable, new ArrayList());
    }

    public static final <C extends Collection<? super T>, T> C I(Iterable<? extends T> iterable, C destination) {
        kotlin.jvm.internal.r.g(iterable, "<this>");
        kotlin.jvm.internal.r.g(destination, "destination");
        for (T t10 : iterable) {
            if (t10 != null) {
                destination.add(t10);
            }
        }
        return destination;
    }

    public static final <T> T J(Iterable<? extends T> iterable) {
        Object K;
        kotlin.jvm.internal.r.g(iterable, "<this>");
        if (iterable instanceof List) {
            K = K((List) iterable);
            return (T) K;
        }
        Iterator<? extends T> it2 = iterable.iterator();
        if (it2.hasNext()) {
            return it2.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static <T> T K(List<? extends T> list) {
        kotlin.jvm.internal.r.g(list, "<this>");
        if (!list.isEmpty()) {
            return list.get(0);
        }
        throw new NoSuchElementException("List is empty.");
    }

    public static <T> T L(List<? extends T> list) {
        kotlin.jvm.internal.r.g(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static <T> T M(List<? extends T> list, int i10) {
        kotlin.jvm.internal.r.g(list, "<this>");
        boolean z10 = false;
        if (i10 >= 0 && i10 < list.size()) {
            z10 = true;
        }
        if (z10) {
            return list.get(i10);
        }
        return null;
    }

    public static final <T> int N(Iterable<? extends T> iterable, T t10) {
        kotlin.jvm.internal.r.g(iterable, "<this>");
        if (iterable instanceof List) {
            return ((List) iterable).indexOf(t10);
        }
        int i10 = 0;
        for (T t11 : iterable) {
            if (i10 < 0) {
                r.s();
            }
            if (kotlin.jvm.internal.r.b(t10, t11)) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public static <T> int O(List<? extends T> list, T t10) {
        kotlin.jvm.internal.r.g(list, "<this>");
        return list.indexOf(t10);
    }

    public static final <T, A extends Appendable> A P(Iterable<? extends T> iterable, A buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, int i10, CharSequence truncated, jk.l<? super T, ? extends CharSequence> lVar) {
        kotlin.jvm.internal.r.g(iterable, "<this>");
        kotlin.jvm.internal.r.g(buffer, "buffer");
        kotlin.jvm.internal.r.g(separator, "separator");
        kotlin.jvm.internal.r.g(prefix, "prefix");
        kotlin.jvm.internal.r.g(postfix, "postfix");
        kotlin.jvm.internal.r.g(truncated, "truncated");
        buffer.append(prefix);
        int i11 = 0;
        for (T t10 : iterable) {
            i11++;
            if (i11 > 1) {
                buffer.append(separator);
            }
            if (i10 >= 0 && i11 > i10) {
                break;
            }
            kotlin.text.k.a(buffer, t10, lVar);
        }
        if (i10 >= 0 && i11 > i10) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    public static /* synthetic */ Appendable Q(Iterable iterable, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, jk.l lVar, int i11, Object obj) {
        CharSequence charSequence5;
        CharSequence charSequence6;
        int i12;
        CharSequence charSequence7;
        jk.l lVar2;
        if ((i11 & 2) != 0) {
            charSequence5 = ", ";
        } else {
            charSequence5 = charSequence;
        }
        CharSequence charSequence8 = "";
        if ((i11 & 4) != 0) {
            charSequence6 = "";
        } else {
            charSequence6 = charSequence2;
        }
        if ((i11 & 8) == 0) {
            charSequence8 = charSequence3;
        }
        if ((i11 & 16) != 0) {
            i12 = -1;
        } else {
            i12 = i10;
        }
        if ((i11 & 32) != 0) {
            charSequence7 = "...";
        } else {
            charSequence7 = charSequence4;
        }
        if ((i11 & 64) != 0) {
            lVar2 = null;
        } else {
            lVar2 = lVar;
        }
        return P(iterable, appendable, charSequence5, charSequence6, charSequence8, i12, charSequence7, lVar2);
    }

    public static final <T> String R(Iterable<? extends T> iterable, CharSequence separator, CharSequence prefix, CharSequence postfix, int i10, CharSequence truncated, jk.l<? super T, ? extends CharSequence> lVar) {
        kotlin.jvm.internal.r.g(iterable, "<this>");
        kotlin.jvm.internal.r.g(separator, "separator");
        kotlin.jvm.internal.r.g(prefix, "prefix");
        kotlin.jvm.internal.r.g(postfix, "postfix");
        kotlin.jvm.internal.r.g(truncated, "truncated");
        return ((StringBuilder) P(iterable, new StringBuilder(), separator, prefix, postfix, i10, truncated, lVar)).toString();
    }

    public static /* synthetic */ String S(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, jk.l lVar, int i11, Object obj) {
        CharSequence charSequence5;
        if ((i11 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence6 = "";
        if ((i11 & 2) != 0) {
            charSequence5 = "";
        } else {
            charSequence5 = charSequence2;
        }
        if ((i11 & 4) == 0) {
            charSequence6 = charSequence3;
        }
        if ((i11 & 8) != 0) {
            i10 = -1;
        }
        int i12 = i10;
        if ((i11 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i11 & 32) != 0) {
            lVar = null;
        }
        return R(iterable, charSequence, charSequence5, charSequence6, i12, charSequence7, lVar);
    }

    public static <T> T T(List<? extends T> list) {
        int l10;
        kotlin.jvm.internal.r.g(list, "<this>");
        if (!list.isEmpty()) {
            l10 = r.l(list);
            return list.get(l10);
        }
        throw new NoSuchElementException("List is empty.");
    }

    public static <T> T U(List<? extends T> list) {
        kotlin.jvm.internal.r.g(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    public static <T extends Comparable<? super T>> T V(Iterable<? extends T> iterable) {
        kotlin.jvm.internal.r.g(iterable, "<this>");
        Iterator<? extends T> it2 = iterable.iterator();
        if (!it2.hasNext()) {
            return null;
        }
        T next = it2.next();
        while (it2.hasNext()) {
            T next2 = it2.next();
            if (next.compareTo(next2) > 0) {
                next = next2;
            }
        }
        return next;
    }

    public static <T> List<T> W(Collection<? extends T> collection, Iterable<? extends T> elements) {
        kotlin.jvm.internal.r.g(collection, "<this>");
        kotlin.jvm.internal.r.g(elements, "elements");
        if (elements instanceof Collection) {
            Collection collection2 = (Collection) elements;
            ArrayList arrayList = new ArrayList(collection.size() + collection2.size());
            arrayList.addAll(collection);
            arrayList.addAll(collection2);
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(collection);
        w.y(arrayList2, elements);
        return arrayList2;
    }

    public static <T> List<T> X(Collection<? extends T> collection, T t10) {
        kotlin.jvm.internal.r.g(collection, "<this>");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(t10);
        return arrayList;
    }

    public static <T> T Y(Iterable<? extends T> iterable) {
        kotlin.jvm.internal.r.g(iterable, "<this>");
        if (iterable instanceof List) {
            return (T) Z((List) iterable);
        }
        Iterator<? extends T> it2 = iterable.iterator();
        if (it2.hasNext()) {
            T next = it2.next();
            if (!it2.hasNext()) {
                return next;
            }
            throw new IllegalArgumentException("Collection has more than one element.");
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static final <T> T Z(List<? extends T> list) {
        kotlin.jvm.internal.r.g(list, "<this>");
        int size = list.size();
        if (size != 0) {
            if (size == 1) {
                return list.get(0);
            }
            throw new IllegalArgumentException("List has more than one element.");
        }
        throw new NoSuchElementException("List is empty.");
    }

    public static <T> T a0(List<? extends T> list) {
        kotlin.jvm.internal.r.g(list, "<this>");
        if (list.size() == 1) {
            return list.get(0);
        }
        return null;
    }

    public static <T extends Comparable<? super T>> List<T> b0(Iterable<? extends T> iterable) {
        List<T> c10;
        List<T> i02;
        kotlin.jvm.internal.r.g(iterable, "<this>");
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            if (collection.size() <= 1) {
                i02 = i0(iterable);
                return i02;
            }
            Object[] array = collection.toArray(new Comparable[0]);
            l.n((Comparable[]) array);
            c10 = l.c(array);
            return c10;
        }
        List<T> j02 = j0(iterable);
        v.w(j02);
        return j02;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> List<T> c0(Iterable<? extends T> iterable, Comparator<? super T> comparator) {
        List<T> c10;
        List<T> i02;
        kotlin.jvm.internal.r.g(iterable, "<this>");
        kotlin.jvm.internal.r.g(comparator, "comparator");
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            if (collection.size() <= 1) {
                i02 = i0(iterable);
                return i02;
            }
            Object[] array = collection.toArray(new Object[0]);
            l.o(array, comparator);
            c10 = l.c(array);
            return c10;
        }
        List<T> j02 = j0(iterable);
        v.x(j02, comparator);
        return j02;
    }

    public static <T> List<T> d0(Iterable<? extends T> iterable, int i10) {
        boolean z10;
        List<T> d10;
        List<T> i02;
        List<T> j10;
        kotlin.jvm.internal.r.g(iterable, "<this>");
        int i11 = 0;
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (i10 == 0) {
                j10 = r.j();
                return j10;
            }
            if (iterable instanceof Collection) {
                if (i10 >= ((Collection) iterable).size()) {
                    i02 = i0(iterable);
                    return i02;
                } else if (i10 == 1) {
                    d10 = q.d(J(iterable));
                    return d10;
                }
            }
            ArrayList arrayList = new ArrayList(i10);
            for (T t10 : iterable) {
                arrayList.add(t10);
                i11++;
                if (i11 == i10) {
                    break;
                }
            }
            return r.p(arrayList);
        }
        throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
    }

    public static boolean[] e0(Collection<Boolean> collection) {
        kotlin.jvm.internal.r.g(collection, "<this>");
        boolean[] zArr = new boolean[collection.size()];
        int i10 = 0;
        for (Boolean bool : collection) {
            zArr[i10] = bool.booleanValue();
            i10++;
        }
        return zArr;
    }

    public static <T, C extends Collection<? super T>> C f0(Iterable<? extends T> iterable, C destination) {
        kotlin.jvm.internal.r.g(iterable, "<this>");
        kotlin.jvm.internal.r.g(destination, "destination");
        for (T t10 : iterable) {
            destination.add(t10);
        }
        return destination;
    }

    public static <T> HashSet<T> g0(Iterable<? extends T> iterable) {
        int t10;
        int d10;
        Collection f02;
        kotlin.jvm.internal.r.g(iterable, "<this>");
        t10 = s.t(iterable, 12);
        d10 = l0.d(t10);
        f02 = f0(iterable, new HashSet(d10));
        return (HashSet) f02;
    }

    public static int[] h0(Collection<Integer> collection) {
        kotlin.jvm.internal.r.g(collection, "<this>");
        int[] iArr = new int[collection.size()];
        int i10 = 0;
        for (Integer num : collection) {
            iArr[i10] = num.intValue();
            i10++;
        }
        return iArr;
    }

    public static <T> List<T> i0(Iterable<? extends T> iterable) {
        List<T> j10;
        Object next;
        List<T> d10;
        List<T> k02;
        kotlin.jvm.internal.r.g(iterable, "<this>");
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size == 0) {
                j10 = r.j();
                return j10;
            } else if (size != 1) {
                k02 = k0(collection);
                return k02;
            } else {
                if (iterable instanceof List) {
                    next = ((List) iterable).get(0);
                } else {
                    next = collection.iterator().next();
                }
                d10 = q.d(next);
                return d10;
            }
        }
        return r.p(j0(iterable));
    }

    public static final <T> List<T> j0(Iterable<? extends T> iterable) {
        Collection f02;
        List<T> k02;
        kotlin.jvm.internal.r.g(iterable, "<this>");
        if (iterable instanceof Collection) {
            k02 = k0((Collection) iterable);
            return k02;
        }
        f02 = f0(iterable, new ArrayList());
        return (List) f02;
    }

    public static <T> List<T> k0(Collection<? extends T> collection) {
        kotlin.jvm.internal.r.g(collection, "<this>");
        return new ArrayList(collection);
    }

    public static final <T> Set<T> l0(Iterable<? extends T> iterable) {
        Collection f02;
        kotlin.jvm.internal.r.g(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            f02 = f0(iterable, new LinkedHashSet());
            return (Set) f02;
        }
        return new LinkedHashSet((Collection) iterable);
    }

    public static <T> Set<T> m0(Iterable<? extends T> iterable) {
        Collection f02;
        Set<T> d10;
        Object next;
        Set<T> c10;
        int d11;
        Collection f03;
        kotlin.jvm.internal.r.g(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            f02 = f0(iterable, new LinkedHashSet());
            return r0.f((Set) f02);
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            d10 = r0.d();
            return d10;
        } else if (size != 1) {
            d11 = l0.d(collection.size());
            f03 = f0(iterable, new LinkedHashSet(d11));
            return (Set) f03;
        } else {
            if (iterable instanceof List) {
                next = ((List) iterable).get(0);
            } else {
                next = collection.iterator().next();
            }
            c10 = q0.c(next);
            return c10;
        }
    }

    public static <T, R> List<xj.o<T, R>> n0(Iterable<? extends T> iterable, Iterable<? extends R> other) {
        int t10;
        int t11;
        kotlin.jvm.internal.r.g(iterable, "<this>");
        kotlin.jvm.internal.r.g(other, "other");
        Iterator<? extends T> it2 = iterable.iterator();
        Iterator<? extends R> it3 = other.iterator();
        t10 = s.t(iterable, 10);
        t11 = s.t(other, 10);
        ArrayList arrayList = new ArrayList(Math.min(t10, t11));
        while (it2.hasNext() && it3.hasNext()) {
            arrayList.add(xj.u.a(it2.next(), it3.next()));
        }
        return arrayList;
    }
}
