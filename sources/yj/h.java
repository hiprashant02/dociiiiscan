package yj;

import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
/* compiled from: ArrayDeque.kt */
/* loaded from: classes5.dex */
public final class h<E> extends e<E> {

    /* renamed from: d  reason: collision with root package name */
    public static final a f55371d = new a(null);

    /* renamed from: e  reason: collision with root package name */
    private static final Object[] f55372e = new Object[0];

    /* renamed from: a  reason: collision with root package name */
    private int f55373a;

    /* renamed from: b  reason: collision with root package name */
    private Object[] f55374b = f55372e;

    /* renamed from: c  reason: collision with root package name */
    private int f55375c;

    /* compiled from: ArrayDeque.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    private final void c(int i10, Collection<? extends E> collection) {
        Iterator<? extends E> it2 = collection.iterator();
        int length = this.f55374b.length;
        while (i10 < length && it2.hasNext()) {
            this.f55374b[i10] = it2.next();
            i10++;
        }
        int i11 = this.f55373a;
        for (int i12 = 0; i12 < i11 && it2.hasNext(); i12++) {
            this.f55374b[i12] = it2.next();
        }
        this.f55375c = size() + collection.size();
    }

    private final void d(int i10) {
        Object[] objArr = new Object[i10];
        Object[] objArr2 = this.f55374b;
        l.e(objArr2, objArr, 0, this.f55373a, objArr2.length);
        Object[] objArr3 = this.f55374b;
        int length = objArr3.length;
        int i11 = this.f55373a;
        l.e(objArr3, objArr, length - i11, 0, i11);
        this.f55373a = 0;
        this.f55374b = objArr;
    }

    private final int f(int i10) {
        int y10;
        if (i10 == 0) {
            y10 = n.y(this.f55374b);
            return y10;
        }
        return i10 - 1;
    }

    private final void g(int i10) {
        if (i10 >= 0) {
            Object[] objArr = this.f55374b;
            if (i10 <= objArr.length) {
                return;
            }
            if (objArr == f55372e) {
                this.f55374b = new Object[ok.e.b(i10, 10)];
                return;
            } else {
                d(c.f55355a.e(objArr.length, i10));
                return;
            }
        }
        throw new IllegalStateException("Deque is too big.");
    }

    private final int h(int i10) {
        int y10;
        y10 = n.y(this.f55374b);
        if (i10 == y10) {
            return 0;
        }
        return i10 + 1;
    }

    private final int i(int i10) {
        if (i10 < 0) {
            return i10 + this.f55374b.length;
        }
        return i10;
    }

    private final void j(int i10, int i11) {
        if (i10 < i11) {
            l.k(this.f55374b, null, i10, i11);
            return;
        }
        Object[] objArr = this.f55374b;
        l.k(objArr, null, i10, objArr.length);
        l.k(this.f55374b, null, 0, i11);
    }

    private final int k(int i10) {
        Object[] objArr = this.f55374b;
        if (i10 >= objArr.length) {
            return i10 - objArr.length;
        }
        return i10;
    }

    private final void l() {
        ((AbstractList) this).modCount++;
    }

    private final void o(int i10, int i11) {
        int k10 = k(this.f55373a + (i10 - 1));
        int k11 = k(this.f55373a + (i11 - 1));
        while (i10 > 0) {
            int i12 = k10 + 1;
            int min = Math.min(i10, Math.min(i12, k11 + 1));
            Object[] objArr = this.f55374b;
            int i13 = k11 - min;
            int i14 = k10 - min;
            l.e(objArr, objArr, i13 + 1, i14 + 1, i12);
            k10 = i(i14);
            k11 = i(i13);
            i10 -= min;
        }
    }

    private final void p(int i10, int i11) {
        int k10 = k(this.f55373a + i11);
        int k11 = k(this.f55373a + i10);
        int size = size();
        while (true) {
            size -= i11;
            if (size > 0) {
                Object[] objArr = this.f55374b;
                i11 = Math.min(size, Math.min(objArr.length - k10, objArr.length - k11));
                Object[] objArr2 = this.f55374b;
                int i12 = k10 + i11;
                l.e(objArr2, objArr2, k11, k10, i12);
                k10 = k(i12);
                k11 = k(k11 + i11);
            } else {
                return;
            }
        }
    }

    @Override // yj.e
    public int a() {
        return this.f55375c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e10) {
        addLast(e10);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends E> elements) {
        kotlin.jvm.internal.r.g(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        l();
        g(size() + elements.size());
        c(k(this.f55373a + size()), elements);
        return true;
    }

    public final void addFirst(E e10) {
        l();
        g(size() + 1);
        int f10 = f(this.f55373a);
        this.f55373a = f10;
        this.f55374b[f10] = e10;
        this.f55375c = size() + 1;
    }

    public final void addLast(E e10) {
        l();
        g(size() + 1);
        this.f55374b[k(this.f55373a + size())] = e10;
        this.f55375c = size() + 1;
    }

    @Override // yj.e
    public E b(int i10) {
        int l10;
        int l11;
        c.f55355a.b(i10, size());
        l10 = r.l(this);
        if (i10 == l10) {
            return removeLast();
        }
        if (i10 == 0) {
            return removeFirst();
        }
        l();
        int k10 = k(this.f55373a + i10);
        E e10 = (E) this.f55374b[k10];
        if (i10 < (size() >> 1)) {
            int i11 = this.f55373a;
            if (k10 >= i11) {
                Object[] objArr = this.f55374b;
                l.e(objArr, objArr, i11 + 1, i11, k10);
            } else {
                Object[] objArr2 = this.f55374b;
                l.e(objArr2, objArr2, 1, 0, k10);
                Object[] objArr3 = this.f55374b;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i12 = this.f55373a;
                l.e(objArr3, objArr3, i12 + 1, i12, objArr3.length - 1);
            }
            Object[] objArr4 = this.f55374b;
            int i13 = this.f55373a;
            objArr4[i13] = null;
            this.f55373a = h(i13);
        } else {
            int i14 = this.f55373a;
            l11 = r.l(this);
            int k11 = k(i14 + l11);
            if (k10 <= k11) {
                Object[] objArr5 = this.f55374b;
                l.e(objArr5, objArr5, k10, k10 + 1, k11 + 1);
            } else {
                Object[] objArr6 = this.f55374b;
                l.e(objArr6, objArr6, k10, k10 + 1, objArr6.length);
                Object[] objArr7 = this.f55374b;
                objArr7[objArr7.length - 1] = objArr7[0];
                l.e(objArr7, objArr7, 0, 1, k11 + 1);
            }
            this.f55374b[k11] = null;
        }
        this.f55375c = size() - 1;
        return e10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        if (!isEmpty()) {
            l();
            j(this.f55373a, k(this.f55373a + size()));
        }
        this.f55373a = 0;
        this.f55375c = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        if (indexOf(obj) != -1) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i10) {
        c.f55355a.b(i10, size());
        return (E) this.f55374b[k(this.f55373a + i10)];
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        int i10;
        int k10 = k(this.f55373a + size());
        int i11 = this.f55373a;
        if (i11 < k10) {
            while (i11 < k10) {
                if (kotlin.jvm.internal.r.b(obj, this.f55374b[i11])) {
                    i10 = this.f55373a;
                } else {
                    i11++;
                }
            }
            return -1;
        } else if (i11 >= k10) {
            int length = this.f55374b.length;
            while (true) {
                if (i11 < length) {
                    if (kotlin.jvm.internal.r.b(obj, this.f55374b[i11])) {
                        i10 = this.f55373a;
                        break;
                    }
                    i11++;
                } else {
                    for (int i12 = 0; i12 < k10; i12++) {
                        if (kotlin.jvm.internal.r.b(obj, this.f55374b[i12])) {
                            i11 = i12 + this.f55374b.length;
                            i10 = this.f55373a;
                        }
                    }
                    return -1;
                }
            }
        } else {
            return -1;
        }
        return i11 - i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        if (size() == 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        int y10;
        int i10;
        int k10 = k(this.f55373a + size());
        int i11 = this.f55373a;
        if (i11 < k10) {
            y10 = k10 - 1;
            if (i11 <= y10) {
                while (!kotlin.jvm.internal.r.b(obj, this.f55374b[y10])) {
                    if (y10 != i11) {
                        y10--;
                    }
                }
                i10 = this.f55373a;
                return y10 - i10;
            }
            return -1;
        }
        if (i11 > k10) {
            int i12 = k10 - 1;
            while (true) {
                if (-1 >= i12) {
                    y10 = n.y(this.f55374b);
                    int i13 = this.f55373a;
                    if (i13 <= y10) {
                        while (!kotlin.jvm.internal.r.b(obj, this.f55374b[y10])) {
                            if (y10 != i13) {
                                y10--;
                            }
                        }
                        i10 = this.f55373a;
                    }
                } else if (kotlin.jvm.internal.r.b(obj, this.f55374b[i12])) {
                    y10 = i12 + this.f55374b.length;
                    i10 = this.f55373a;
                    break;
                } else {
                    i12--;
                }
            }
        }
        return -1;
    }

    public final E m() {
        if (isEmpty()) {
            return null;
        }
        return removeFirst();
    }

    public final E n() {
        if (isEmpty()) {
            return null;
        }
        return removeLast();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return false;
        }
        remove(indexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection<? extends Object> elements) {
        Object[] objArr;
        int k10;
        kotlin.jvm.internal.r.g(elements, "elements");
        boolean z10 = false;
        z10 = false;
        z10 = false;
        if (!isEmpty()) {
            if (this.f55374b.length == 0) {
                objArr = 1;
            } else {
                objArr = null;
            }
            if (objArr == null) {
                int k11 = k(this.f55373a + size());
                int i10 = this.f55373a;
                if (i10 < k11) {
                    k10 = i10;
                    while (i10 < k11) {
                        Object obj = this.f55374b[i10];
                        if (!elements.contains(obj)) {
                            this.f55374b[k10] = obj;
                            k10++;
                        } else {
                            z10 = true;
                        }
                        i10++;
                    }
                    l.k(this.f55374b, null, k10, k11);
                } else {
                    int length = this.f55374b.length;
                    boolean z11 = false;
                    int i11 = i10;
                    while (i10 < length) {
                        Object[] objArr2 = this.f55374b;
                        Object obj2 = objArr2[i10];
                        objArr2[i10] = null;
                        if (!elements.contains(obj2)) {
                            this.f55374b[i11] = obj2;
                            i11++;
                        } else {
                            z11 = true;
                        }
                        i10++;
                    }
                    k10 = k(i11);
                    for (int i12 = 0; i12 < k11; i12++) {
                        Object[] objArr3 = this.f55374b;
                        Object obj3 = objArr3[i12];
                        objArr3[i12] = null;
                        if (!elements.contains(obj3)) {
                            this.f55374b[k10] = obj3;
                            k10 = h(k10);
                        } else {
                            z11 = true;
                        }
                    }
                    z10 = z11;
                }
                if (z10) {
                    l();
                    this.f55375c = i(k10 - this.f55373a);
                }
            }
        }
        return z10;
    }

    public final E removeFirst() {
        if (!isEmpty()) {
            l();
            Object[] objArr = this.f55374b;
            int i10 = this.f55373a;
            E e10 = (E) objArr[i10];
            objArr[i10] = null;
            this.f55373a = h(i10);
            this.f55375c = size() - 1;
            return e10;
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    public final E removeLast() {
        int l10;
        if (!isEmpty()) {
            l();
            int i10 = this.f55373a;
            l10 = r.l(this);
            int k10 = k(i10 + l10);
            Object[] objArr = this.f55374b;
            E e10 = (E) objArr[k10];
            objArr[k10] = null;
            this.f55375c = size() - 1;
            return e10;
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i10, int i11) {
        c.f55355a.d(i10, i11, size());
        int i12 = i11 - i10;
        if (i12 == 0) {
            return;
        }
        if (i12 == size()) {
            clear();
        } else if (i12 == 1) {
            remove(i10);
        } else {
            l();
            if (i10 < size() - i11) {
                o(i10, i11);
                int k10 = k(this.f55373a + i12);
                j(this.f55373a, k10);
                this.f55373a = k10;
            } else {
                p(i10, i11);
                int k11 = k(this.f55373a + size());
                j(i(k11 - i12), k11);
            }
            this.f55375c = size() - i12;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection<? extends Object> elements) {
        Object[] objArr;
        int k10;
        kotlin.jvm.internal.r.g(elements, "elements");
        boolean z10 = false;
        z10 = false;
        z10 = false;
        if (!isEmpty()) {
            if (this.f55374b.length == 0) {
                objArr = 1;
            } else {
                objArr = null;
            }
            if (objArr == null) {
                int k11 = k(this.f55373a + size());
                int i10 = this.f55373a;
                if (i10 < k11) {
                    k10 = i10;
                    while (i10 < k11) {
                        Object obj = this.f55374b[i10];
                        if (elements.contains(obj)) {
                            this.f55374b[k10] = obj;
                            k10++;
                        } else {
                            z10 = true;
                        }
                        i10++;
                    }
                    l.k(this.f55374b, null, k10, k11);
                } else {
                    int length = this.f55374b.length;
                    boolean z11 = false;
                    int i11 = i10;
                    while (i10 < length) {
                        Object[] objArr2 = this.f55374b;
                        Object obj2 = objArr2[i10];
                        objArr2[i10] = null;
                        if (elements.contains(obj2)) {
                            this.f55374b[i11] = obj2;
                            i11++;
                        } else {
                            z11 = true;
                        }
                        i10++;
                    }
                    k10 = k(i11);
                    for (int i12 = 0; i12 < k11; i12++) {
                        Object[] objArr3 = this.f55374b;
                        Object obj3 = objArr3[i12];
                        objArr3[i12] = null;
                        if (elements.contains(obj3)) {
                            this.f55374b[k10] = obj3;
                            k10 = h(k10);
                        } else {
                            z11 = true;
                        }
                    }
                    z10 = z11;
                }
                if (z10) {
                    l();
                    this.f55375c = i(k10 - this.f55373a);
                }
            }
        }
        return z10;
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int i10, E e10) {
        c.f55355a.b(i10, size());
        int k10 = k(this.f55373a + i10);
        Object[] objArr = this.f55374b;
        E e11 = (E) objArr[k10];
        objArr[k10] = e10;
        return e11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public <T> T[] toArray(T[] array) {
        Object[] e10;
        kotlin.jvm.internal.r.g(array, "array");
        if (array.length < size()) {
            array = (T[]) j.a(array, size());
        }
        int k10 = k(this.f55373a + size());
        int i10 = this.f55373a;
        if (i10 < k10) {
            l.g(this.f55374b, array, 0, i10, k10, 2, null);
        } else if (!isEmpty()) {
            Object[] objArr = this.f55374b;
            l.e(objArr, array, 0, this.f55373a, objArr.length);
            Object[] objArr2 = this.f55374b;
            l.e(objArr2, array, objArr2.length - this.f55373a, 0, k10);
        }
        e10 = q.e(size(), array);
        return (T[]) e10;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, E e10) {
        c.f55355a.c(i10, size());
        if (i10 == size()) {
            addLast(e10);
        } else if (i10 == 0) {
            addFirst(e10);
        } else {
            l();
            g(size() + 1);
            int k10 = k(this.f55373a + i10);
            if (i10 < ((size() + 1) >> 1)) {
                int f10 = f(k10);
                int f11 = f(this.f55373a);
                int i11 = this.f55373a;
                if (f10 >= i11) {
                    Object[] objArr = this.f55374b;
                    objArr[f11] = objArr[i11];
                    l.e(objArr, objArr, i11, i11 + 1, f10 + 1);
                } else {
                    Object[] objArr2 = this.f55374b;
                    l.e(objArr2, objArr2, i11 - 1, i11, objArr2.length);
                    Object[] objArr3 = this.f55374b;
                    objArr3[objArr3.length - 1] = objArr3[0];
                    l.e(objArr3, objArr3, 0, 1, f10 + 1);
                }
                this.f55374b[f10] = e10;
                this.f55373a = f11;
            } else {
                int k11 = k(this.f55373a + size());
                if (k10 < k11) {
                    Object[] objArr4 = this.f55374b;
                    l.e(objArr4, objArr4, k10 + 1, k10, k11);
                } else {
                    Object[] objArr5 = this.f55374b;
                    l.e(objArr5, objArr5, 1, 0, k11);
                    Object[] objArr6 = this.f55374b;
                    objArr6[0] = objArr6[objArr6.length - 1];
                    l.e(objArr6, objArr6, k10 + 1, k10, objArr6.length - 1);
                }
                this.f55374b[k10] = e10;
            }
            this.f55375c = size() + 1;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i10, Collection<? extends E> elements) {
        kotlin.jvm.internal.r.g(elements, "elements");
        c.f55355a.c(i10, size());
        if (elements.isEmpty()) {
            return false;
        }
        if (i10 == size()) {
            return addAll(elements);
        }
        l();
        g(size() + elements.size());
        int k10 = k(this.f55373a + size());
        int k11 = k(this.f55373a + i10);
        int size = elements.size();
        if (i10 < ((size() + 1) >> 1)) {
            int i11 = this.f55373a;
            int i12 = i11 - size;
            if (k11 < i11) {
                Object[] objArr = this.f55374b;
                l.e(objArr, objArr, i12, i11, objArr.length);
                if (size >= k11) {
                    Object[] objArr2 = this.f55374b;
                    l.e(objArr2, objArr2, objArr2.length - size, 0, k11);
                } else {
                    Object[] objArr3 = this.f55374b;
                    l.e(objArr3, objArr3, objArr3.length - size, 0, size);
                    Object[] objArr4 = this.f55374b;
                    l.e(objArr4, objArr4, 0, size, k11);
                }
            } else if (i12 >= 0) {
                Object[] objArr5 = this.f55374b;
                l.e(objArr5, objArr5, i12, i11, k11);
            } else {
                Object[] objArr6 = this.f55374b;
                i12 += objArr6.length;
                int i13 = k11 - i11;
                int length = objArr6.length - i12;
                if (length >= i13) {
                    l.e(objArr6, objArr6, i12, i11, k11);
                } else {
                    l.e(objArr6, objArr6, i12, i11, i11 + length);
                    Object[] objArr7 = this.f55374b;
                    l.e(objArr7, objArr7, 0, this.f55373a + length, k11);
                }
            }
            this.f55373a = i12;
            c(i(k11 - size), elements);
        } else {
            int i14 = k11 + size;
            if (k11 < k10) {
                int i15 = size + k10;
                Object[] objArr8 = this.f55374b;
                if (i15 <= objArr8.length) {
                    l.e(objArr8, objArr8, i14, k11, k10);
                } else if (i14 >= objArr8.length) {
                    l.e(objArr8, objArr8, i14 - objArr8.length, k11, k10);
                } else {
                    int length2 = k10 - (i15 - objArr8.length);
                    l.e(objArr8, objArr8, 0, length2, k10);
                    Object[] objArr9 = this.f55374b;
                    l.e(objArr9, objArr9, i14, k11, length2);
                }
            } else {
                Object[] objArr10 = this.f55374b;
                l.e(objArr10, objArr10, size, 0, k10);
                Object[] objArr11 = this.f55374b;
                if (i14 >= objArr11.length) {
                    l.e(objArr11, objArr11, i14 - objArr11.length, k11, objArr11.length);
                } else {
                    l.e(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.f55374b;
                    l.e(objArr12, objArr12, i14, k11, objArr12.length - size);
                }
            }
            c(k11, elements);
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
