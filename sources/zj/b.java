package zj;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import yj.l;
import yj.q;
/* compiled from: ListBuilder.kt */
/* loaded from: classes5.dex */
public final class b<E> extends yj.e<E> implements RandomAccess, Serializable {

    /* renamed from: d  reason: collision with root package name */
    private static final C0795b f56760d = new C0795b(null);

    /* renamed from: e  reason: collision with root package name */
    private static final b f56761e;

    /* renamed from: a  reason: collision with root package name */
    private E[] f56762a;

    /* renamed from: b  reason: collision with root package name */
    private int f56763b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f56764c;

    /* compiled from: ListBuilder.kt */
    /* loaded from: classes5.dex */
    public static final class a<E> extends yj.e<E> implements RandomAccess, Serializable {

        /* renamed from: a  reason: collision with root package name */
        private E[] f56765a;

        /* renamed from: b  reason: collision with root package name */
        private final int f56766b;

        /* renamed from: c  reason: collision with root package name */
        private int f56767c;

        /* renamed from: d  reason: collision with root package name */
        private final a<E> f56768d;

        /* renamed from: e  reason: collision with root package name */
        private final b<E> f56769e;

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: ListBuilder.kt */
        /* renamed from: zj.b$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C0794a<E> implements ListIterator<E>, kk.a {

            /* renamed from: a  reason: collision with root package name */
            private final a<E> f56770a;

            /* renamed from: b  reason: collision with root package name */
            private int f56771b;

            /* renamed from: c  reason: collision with root package name */
            private int f56772c;

            /* renamed from: d  reason: collision with root package name */
            private int f56773d;

            public C0794a(a<E> list, int i10) {
                r.g(list, "list");
                this.f56770a = list;
                this.f56771b = i10;
                this.f56772c = -1;
                this.f56773d = ((AbstractList) list).modCount;
            }

            private final void a() {
                if (((AbstractList) ((a) this.f56770a).f56769e).modCount == this.f56773d) {
                    return;
                }
                throw new ConcurrentModificationException();
            }

            @Override // java.util.ListIterator
            public void add(E e10) {
                a();
                a<E> aVar = this.f56770a;
                int i10 = this.f56771b;
                this.f56771b = i10 + 1;
                aVar.add(i10, e10);
                this.f56772c = -1;
                this.f56773d = ((AbstractList) this.f56770a).modCount;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public boolean hasNext() {
                if (this.f56771b < ((a) this.f56770a).f56767c) {
                    return true;
                }
                return false;
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                if (this.f56771b > 0) {
                    return true;
                }
                return false;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public E next() {
                a();
                if (this.f56771b < ((a) this.f56770a).f56767c) {
                    int i10 = this.f56771b;
                    this.f56771b = i10 + 1;
                    this.f56772c = i10;
                    return (E) ((a) this.f56770a).f56765a[((a) this.f56770a).f56766b + this.f56772c];
                }
                throw new NoSuchElementException();
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return this.f56771b;
            }

            @Override // java.util.ListIterator
            public E previous() {
                a();
                int i10 = this.f56771b;
                if (i10 > 0) {
                    int i11 = i10 - 1;
                    this.f56771b = i11;
                    this.f56772c = i11;
                    return (E) ((a) this.f56770a).f56765a[((a) this.f56770a).f56766b + this.f56772c];
                }
                throw new NoSuchElementException();
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return this.f56771b - 1;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public void remove() {
                boolean z10;
                a();
                int i10 = this.f56772c;
                if (i10 != -1) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    this.f56770a.remove(i10);
                    this.f56771b = this.f56772c;
                    this.f56772c = -1;
                    this.f56773d = ((AbstractList) this.f56770a).modCount;
                    return;
                }
                throw new IllegalStateException("Call next() or previous() before removing element from the iterator.".toString());
            }

            @Override // java.util.ListIterator
            public void set(E e10) {
                boolean z10;
                a();
                int i10 = this.f56772c;
                if (i10 != -1) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    this.f56770a.set(i10, e10);
                    return;
                }
                throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.".toString());
            }
        }

        public a(E[] backing, int i10, int i11, a<E> aVar, b<E> root) {
            r.g(backing, "backing");
            r.g(root, "root");
            this.f56765a = backing;
            this.f56766b = i10;
            this.f56767c = i11;
            this.f56768d = aVar;
            this.f56769e = root;
            ((AbstractList) this).modCount = ((AbstractList) root).modCount;
        }

        private final void i(int i10, Collection<? extends E> collection, int i11) {
            o();
            a<E> aVar = this.f56768d;
            if (aVar == null) {
                this.f56769e.m(i10, collection, i11);
            } else {
                aVar.i(i10, collection, i11);
            }
            this.f56765a = (E[]) ((b) this.f56769e).f56762a;
            this.f56767c += i11;
        }

        private final void j(int i10, E e10) {
            o();
            a<E> aVar = this.f56768d;
            if (aVar == null) {
                this.f56769e.n(i10, e10);
            } else {
                aVar.j(i10, e10);
            }
            this.f56765a = (E[]) ((b) this.f56769e).f56762a;
            this.f56767c++;
        }

        private final void k() {
            if (((AbstractList) this.f56769e).modCount == ((AbstractList) this).modCount) {
                return;
            }
            throw new ConcurrentModificationException();
        }

        private final void l() {
            if (!n()) {
                return;
            }
            throw new UnsupportedOperationException();
        }

        private final boolean m(List<?> list) {
            boolean h10;
            h10 = zj.c.h(this.f56765a, this.f56766b, this.f56767c, list);
            return h10;
        }

        private final boolean n() {
            return ((b) this.f56769e).f56764c;
        }

        private final void o() {
            ((AbstractList) this).modCount++;
        }

        private final E p(int i10) {
            E e10;
            o();
            a<E> aVar = this.f56768d;
            if (aVar == null) {
                e10 = (E) this.f56769e.v(i10);
            } else {
                e10 = aVar.p(i10);
            }
            this.f56767c--;
            return e10;
        }

        private final void q(int i10, int i11) {
            if (i11 > 0) {
                o();
            }
            a<E> aVar = this.f56768d;
            if (aVar == null) {
                this.f56769e.w(i10, i11);
            } else {
                aVar.q(i10, i11);
            }
            this.f56767c -= i11;
        }

        private final int r(int i10, int i11, Collection<? extends E> collection, boolean z10) {
            int x10;
            a<E> aVar = this.f56768d;
            if (aVar == null) {
                x10 = this.f56769e.x(i10, i11, collection, z10);
            } else {
                x10 = aVar.r(i10, i11, collection, z10);
            }
            if (x10 > 0) {
                o();
            }
            this.f56767c -= x10;
            return x10;
        }

        @Override // yj.e
        public int a() {
            k();
            return this.f56767c;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean add(E e10) {
            l();
            k();
            j(this.f56766b + this.f56767c, e10);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean addAll(Collection<? extends E> elements) {
            r.g(elements, "elements");
            l();
            k();
            int size = elements.size();
            i(this.f56766b + this.f56767c, elements, size);
            return size > 0;
        }

        @Override // yj.e
        public E b(int i10) {
            l();
            k();
            yj.c.f55355a.b(i10, this.f56767c);
            return p(this.f56766b + i10);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            l();
            k();
            q(this.f56766b, this.f56767c);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            k();
            if (obj != this && (!(obj instanceof List) || !m((List) obj))) {
                return false;
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.List
        public E get(int i10) {
            k();
            yj.c.f55355a.b(i10, this.f56767c);
            return this.f56765a[this.f56766b + i10];
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            int i10;
            k();
            i10 = zj.c.i(this.f56765a, this.f56766b, this.f56767c);
            return i10;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            k();
            for (int i10 = 0; i10 < this.f56767c; i10++) {
                if (r.b(this.f56765a[this.f56766b + i10], obj)) {
                    return i10;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            k();
            if (this.f56767c == 0) {
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator<E> iterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            k();
            for (int i10 = this.f56767c - 1; i10 >= 0; i10--) {
                if (r.b(this.f56765a[this.f56766b + i10], obj)) {
                    return i10;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator<E> listIterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean remove(Object obj) {
            l();
            k();
            int indexOf = indexOf(obj);
            if (indexOf >= 0) {
                remove(indexOf);
            }
            if (indexOf >= 0) {
                return true;
            }
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean removeAll(Collection<? extends Object> elements) {
            r.g(elements, "elements");
            l();
            k();
            if (r(this.f56766b, this.f56767c, elements, false) <= 0) {
                return false;
            }
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean retainAll(Collection<? extends Object> elements) {
            r.g(elements, "elements");
            l();
            k();
            if (r(this.f56766b, this.f56767c, elements, true) > 0) {
                return true;
            }
            return false;
        }

        @Override // java.util.AbstractList, java.util.List
        public E set(int i10, E e10) {
            l();
            k();
            yj.c.f55355a.b(i10, this.f56767c);
            E[] eArr = this.f56765a;
            int i11 = this.f56766b;
            E e11 = eArr[i11 + i10];
            eArr[i11 + i10] = e10;
            return e11;
        }

        @Override // java.util.AbstractList, java.util.List
        public List<E> subList(int i10, int i11) {
            yj.c.f55355a.d(i10, i11, this.f56767c);
            return new a(this.f56765a, this.f56766b + i10, i11 - i10, this, this.f56769e);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public <T> T[] toArray(T[] array) {
            Object[] e10;
            r.g(array, "array");
            k();
            int length = array.length;
            int i10 = this.f56767c;
            if (length < i10) {
                E[] eArr = this.f56765a;
                int i11 = this.f56766b;
                T[] tArr = (T[]) Arrays.copyOfRange(eArr, i11, i10 + i11, array.getClass());
                r.f(tArr, "copyOfRange(...)");
                return tArr;
            }
            E[] eArr2 = this.f56765a;
            int i12 = this.f56766b;
            l.e(eArr2, array, 0, i12, i10 + i12);
            e10 = q.e(this.f56767c, array);
            return (T[]) e10;
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            String j10;
            k();
            j10 = zj.c.j(this.f56765a, this.f56766b, this.f56767c, this);
            return j10;
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator<E> listIterator(int i10) {
            k();
            yj.c.f55355a.c(i10, this.f56767c);
            return new C0794a(this, i10);
        }

        @Override // java.util.AbstractList, java.util.List
        public void add(int i10, E e10) {
            l();
            k();
            yj.c.f55355a.c(i10, this.f56767c);
            j(this.f56766b + i10, e10);
        }

        @Override // java.util.AbstractList, java.util.List
        public boolean addAll(int i10, Collection<? extends E> elements) {
            r.g(elements, "elements");
            l();
            k();
            yj.c.f55355a.c(i10, this.f56767c);
            int size = elements.size();
            i(this.f56766b + i10, elements, size);
            return size > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public Object[] toArray() {
            Object[] i10;
            k();
            E[] eArr = this.f56765a;
            int i11 = this.f56766b;
            i10 = l.i(eArr, i11, this.f56767c + i11);
            return i10;
        }
    }

    /* compiled from: ListBuilder.kt */
    /* renamed from: zj.b$b  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    private static final class C0795b {
        private C0795b() {
        }

        public /* synthetic */ C0795b(j jVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ListBuilder.kt */
    /* loaded from: classes5.dex */
    public static final class c<E> implements ListIterator<E>, kk.a {

        /* renamed from: a  reason: collision with root package name */
        private final b<E> f56774a;

        /* renamed from: b  reason: collision with root package name */
        private int f56775b;

        /* renamed from: c  reason: collision with root package name */
        private int f56776c;

        /* renamed from: d  reason: collision with root package name */
        private int f56777d;

        public c(b<E> list, int i10) {
            r.g(list, "list");
            this.f56774a = list;
            this.f56775b = i10;
            this.f56776c = -1;
            this.f56777d = ((AbstractList) list).modCount;
        }

        private final void a() {
            if (((AbstractList) this.f56774a).modCount == this.f56777d) {
                return;
            }
            throw new ConcurrentModificationException();
        }

        @Override // java.util.ListIterator
        public void add(E e10) {
            a();
            b<E> bVar = this.f56774a;
            int i10 = this.f56775b;
            this.f56775b = i10 + 1;
            bVar.add(i10, e10);
            this.f56776c = -1;
            this.f56777d = ((AbstractList) this.f56774a).modCount;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            if (this.f56775b < ((b) this.f56774a).f56763b) {
                return true;
            }
            return false;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            if (this.f56775b > 0) {
                return true;
            }
            return false;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public E next() {
            a();
            if (this.f56775b < ((b) this.f56774a).f56763b) {
                int i10 = this.f56775b;
                this.f56775b = i10 + 1;
                this.f56776c = i10;
                return (E) ((b) this.f56774a).f56762a[this.f56776c];
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f56775b;
        }

        @Override // java.util.ListIterator
        public E previous() {
            a();
            int i10 = this.f56775b;
            if (i10 > 0) {
                int i11 = i10 - 1;
                this.f56775b = i11;
                this.f56776c = i11;
                return (E) ((b) this.f56774a).f56762a[this.f56776c];
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f56775b - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            boolean z10;
            a();
            int i10 = this.f56776c;
            if (i10 != -1) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                this.f56774a.remove(i10);
                this.f56775b = this.f56776c;
                this.f56776c = -1;
                this.f56777d = ((AbstractList) this.f56774a).modCount;
                return;
            }
            throw new IllegalStateException("Call next() or previous() before removing element from the iterator.".toString());
        }

        @Override // java.util.ListIterator
        public void set(E e10) {
            boolean z10;
            a();
            int i10 = this.f56776c;
            if (i10 != -1) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                this.f56774a.set(i10, e10);
                return;
            }
            throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.".toString());
        }
    }

    static {
        b bVar = new b(0);
        bVar.f56764c = true;
        f56761e = bVar;
    }

    public b() {
        this(0, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m(int i10, Collection<? extends E> collection, int i11) {
        u();
        t(i10, i11);
        Iterator<? extends E> it2 = collection.iterator();
        for (int i12 = 0; i12 < i11; i12++) {
            this.f56762a[i10 + i12] = it2.next();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n(int i10, E e10) {
        u();
        t(i10, 1);
        this.f56762a[i10] = e10;
    }

    private final void p() {
        if (!this.f56764c) {
            return;
        }
        throw new UnsupportedOperationException();
    }

    private final boolean q(List<?> list) {
        boolean h10;
        h10 = zj.c.h(this.f56762a, 0, this.f56763b, list);
        return h10;
    }

    private final void r(int i10) {
        if (i10 >= 0) {
            E[] eArr = this.f56762a;
            if (i10 > eArr.length) {
                this.f56762a = (E[]) zj.c.e(this.f56762a, yj.c.f55355a.e(eArr.length, i10));
                return;
            }
            return;
        }
        throw new OutOfMemoryError();
    }

    private final void s(int i10) {
        r(this.f56763b + i10);
    }

    private final void t(int i10, int i11) {
        s(i11);
        E[] eArr = this.f56762a;
        l.e(eArr, eArr, i10 + i11, i10, this.f56763b);
        this.f56763b += i11;
    }

    private final void u() {
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final E v(int i10) {
        u();
        E[] eArr = this.f56762a;
        E e10 = eArr[i10];
        l.e(eArr, eArr, i10, i10 + 1, this.f56763b);
        zj.c.f(this.f56762a, this.f56763b - 1);
        this.f56763b--;
        return e10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w(int i10, int i11) {
        if (i11 > 0) {
            u();
        }
        E[] eArr = this.f56762a;
        l.e(eArr, eArr, i10, i10 + i11, this.f56763b);
        E[] eArr2 = this.f56762a;
        int i12 = this.f56763b;
        zj.c.g(eArr2, i12 - i11, i12);
        this.f56763b -= i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int x(int i10, int i11, Collection<? extends E> collection, boolean z10) {
        int i12 = 0;
        int i13 = 0;
        while (i12 < i11) {
            int i14 = i10 + i12;
            if (collection.contains(this.f56762a[i14]) == z10) {
                E[] eArr = this.f56762a;
                i12++;
                eArr[i13 + i10] = eArr[i14];
                i13++;
            } else {
                i12++;
            }
        }
        int i15 = i11 - i13;
        E[] eArr2 = this.f56762a;
        l.e(eArr2, eArr2, i10 + i13, i11 + i10, this.f56763b);
        E[] eArr3 = this.f56762a;
        int i16 = this.f56763b;
        zj.c.g(eArr3, i16 - i15, i16);
        if (i15 > 0) {
            u();
        }
        this.f56763b -= i15;
        return i15;
    }

    @Override // yj.e
    public int a() {
        return this.f56763b;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e10) {
        p();
        n(this.f56763b, e10);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends E> elements) {
        r.g(elements, "elements");
        p();
        int size = elements.size();
        m(this.f56763b, elements, size);
        return size > 0;
    }

    @Override // yj.e
    public E b(int i10) {
        p();
        yj.c.f55355a.b(i10, this.f56763b);
        return v(i10);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        p();
        w(0, this.f56763b);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (obj != this && (!(obj instanceof List) || !q((List) obj))) {
            return false;
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i10) {
        yj.c.f55355a.b(i10, this.f56763b);
        return this.f56762a[i10];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i10;
        i10 = zj.c.i(this.f56762a, 0, this.f56763b);
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        for (int i10 = 0; i10 < this.f56763b; i10++) {
            if (r.b(this.f56762a[i10], obj)) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        if (this.f56763b == 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<E> iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        for (int i10 = this.f56763b - 1; i10 >= 0; i10--) {
            if (r.b(this.f56762a[i10], obj)) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<E> listIterator() {
        return listIterator(0);
    }

    public final List<E> o() {
        p();
        this.f56764c = true;
        if (this.f56763b > 0) {
            return this;
        }
        return f56761e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        p();
        int indexOf = indexOf(obj);
        if (indexOf >= 0) {
            remove(indexOf);
        }
        if (indexOf >= 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection<? extends Object> elements) {
        r.g(elements, "elements");
        p();
        if (x(0, this.f56763b, elements, false) <= 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection<? extends Object> elements) {
        r.g(elements, "elements");
        p();
        if (x(0, this.f56763b, elements, true) <= 0) {
            return false;
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int i10, E e10) {
        p();
        yj.c.f55355a.b(i10, this.f56763b);
        E[] eArr = this.f56762a;
        E e11 = eArr[i10];
        eArr[i10] = e10;
        return e11;
    }

    @Override // java.util.AbstractList, java.util.List
    public List<E> subList(int i10, int i11) {
        yj.c.f55355a.d(i10, i11, this.f56763b);
        return new a(this.f56762a, i10, i11 - i10, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public <T> T[] toArray(T[] array) {
        Object[] e10;
        r.g(array, "array");
        int length = array.length;
        int i10 = this.f56763b;
        if (length >= i10) {
            l.e(this.f56762a, array, 0, 0, i10);
            e10 = q.e(this.f56763b, array);
            return (T[]) e10;
        }
        T[] tArr = (T[]) Arrays.copyOfRange(this.f56762a, 0, i10, array.getClass());
        r.f(tArr, "copyOfRange(...)");
        return tArr;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        String j10;
        j10 = zj.c.j(this.f56762a, 0, this.f56763b, this);
        return j10;
    }

    public b(int i10) {
        this.f56762a = (E[]) zj.c.d(i10);
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<E> listIterator(int i10) {
        yj.c.f55355a.c(i10, this.f56763b);
        return new c(this, i10);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, E e10) {
        p();
        yj.c.f55355a.c(i10, this.f56763b);
        n(i10, e10);
    }

    public /* synthetic */ b(int i10, int i11, j jVar) {
        this((i11 & 1) != 0 ? 10 : i10);
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i10, Collection<? extends E> elements) {
        r.g(elements, "elements");
        p();
        yj.c.f55355a.c(i10, this.f56763b);
        int size = elements.size();
        m(i10, elements, size);
        return size > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        Object[] i10;
        i10 = l.i(this.f56762a, 0, this.f56763b);
        return i10;
    }
}
