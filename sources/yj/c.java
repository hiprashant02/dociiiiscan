package yj;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
/* compiled from: AbstractList.kt */
/* loaded from: classes5.dex */
public abstract class c<E> extends yj.b<E> implements List<E> {

    /* renamed from: a  reason: collision with root package name */
    public static final a f55355a = new a(null);

    /* compiled from: AbstractList.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final void a(int i10, int i11, int i12) {
            if (i10 >= 0 && i11 <= i12) {
                if (i10 <= i11) {
                    return;
                }
                throw new IllegalArgumentException("startIndex: " + i10 + " > endIndex: " + i11);
            }
            throw new IndexOutOfBoundsException("startIndex: " + i10 + ", endIndex: " + i11 + ", size: " + i12);
        }

        public final void b(int i10, int i11) {
            if (i10 >= 0 && i10 < i11) {
                return;
            }
            throw new IndexOutOfBoundsException("index: " + i10 + ", size: " + i11);
        }

        public final void c(int i10, int i11) {
            if (i10 >= 0 && i10 <= i11) {
                return;
            }
            throw new IndexOutOfBoundsException("index: " + i10 + ", size: " + i11);
        }

        public final void d(int i10, int i11, int i12) {
            if (i10 >= 0 && i11 <= i12) {
                if (i10 <= i11) {
                    return;
                }
                throw new IllegalArgumentException("fromIndex: " + i10 + " > toIndex: " + i11);
            }
            throw new IndexOutOfBoundsException("fromIndex: " + i10 + ", toIndex: " + i11 + ", size: " + i12);
        }

        public final int e(int i10, int i11) {
            int i12 = i10 + (i10 >> 1);
            if (i12 - i11 < 0) {
                i12 = i11;
            }
            if (i12 - 2147483639 > 0) {
                if (i11 <= 2147483639) {
                    return 2147483639;
                }
                return Integer.MAX_VALUE;
            }
            return i12;
        }

        public final boolean f(Collection<?> c10, Collection<?> other) {
            kotlin.jvm.internal.r.g(c10, "c");
            kotlin.jvm.internal.r.g(other, "other");
            if (c10.size() != other.size()) {
                return false;
            }
            Iterator<?> it2 = other.iterator();
            Iterator<?> it3 = c10.iterator();
            while (it3.hasNext()) {
                if (!kotlin.jvm.internal.r.b(it3.next(), it2.next())) {
                    return false;
                }
            }
            return true;
        }

        public final int g(Collection<?> c10) {
            int i10;
            kotlin.jvm.internal.r.g(c10, "c");
            int i11 = 1;
            for (Object obj : c10) {
                int i12 = i11 * 31;
                if (obj != null) {
                    i10 = obj.hashCode();
                } else {
                    i10 = 0;
                }
                i11 = i12 + i10;
            }
            return i11;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AbstractList.kt */
    /* loaded from: classes5.dex */
    public class b implements Iterator<E>, kk.a {

        /* renamed from: a  reason: collision with root package name */
        private int f55356a;

        public b() {
        }

        protected final int a() {
            return this.f55356a;
        }

        protected final void b(int i10) {
            this.f55356a = i10;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f55356a < c.this.size()) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public E next() {
            if (hasNext()) {
                c<E> cVar = c.this;
                int i10 = this.f55356a;
                this.f55356a = i10 + 1;
                return cVar.get(i10);
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* compiled from: AbstractList.kt */
    /* renamed from: yj.c$c  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    private class C0757c extends c<E>.b implements ListIterator<E> {
        public C0757c(int i10) {
            super();
            c.f55355a.c(i10, c.this.size());
            b(i10);
        }

        @Override // java.util.ListIterator
        public void add(E e10) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            if (a() > 0) {
                return true;
            }
            return false;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return a();
        }

        @Override // java.util.ListIterator
        public E previous() {
            if (hasPrevious()) {
                c<E> cVar = c.this;
                b(a() - 1);
                return cVar.get(a());
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return a() - 1;
        }

        @Override // java.util.ListIterator
        public void set(E e10) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* compiled from: AbstractList.kt */
    /* loaded from: classes5.dex */
    private static final class d<E> extends c<E> implements RandomAccess {

        /* renamed from: b  reason: collision with root package name */
        private final c<E> f55359b;

        /* renamed from: c  reason: collision with root package name */
        private final int f55360c;

        /* renamed from: d  reason: collision with root package name */
        private int f55361d;

        /* JADX WARN: Multi-variable type inference failed */
        public d(c<? extends E> list, int i10, int i11) {
            kotlin.jvm.internal.r.g(list, "list");
            this.f55359b = list;
            this.f55360c = i10;
            c.f55355a.d(i10, i11, list.size());
            this.f55361d = i11 - i10;
        }

        @Override // yj.b
        public int b() {
            return this.f55361d;
        }

        @Override // yj.c, java.util.List
        public E get(int i10) {
            c.f55355a.b(i10, this.f55361d);
            return this.f55359b.get(this.f55360c + i10);
        }
    }

    @Override // java.util.List
    public void add(int i10, E e10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public boolean addAll(int i10, Collection<? extends E> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        return f55355a.f(this, (Collection) obj);
    }

    public abstract E get(int i10);

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        return f55355a.g(this);
    }

    public int indexOf(E e10) {
        int i10 = 0;
        for (E e11 : this) {
            if (!kotlin.jvm.internal.r.b(e11, e10)) {
                i10++;
            } else {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<E> iterator() {
        return new b();
    }

    public int lastIndexOf(E e10) {
        ListIterator<E> listIterator = listIterator(size());
        while (listIterator.hasPrevious()) {
            if (kotlin.jvm.internal.r.b(listIterator.previous(), e10)) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    @Override // java.util.List
    public ListIterator<E> listIterator() {
        return new C0757c(0);
    }

    @Override // java.util.List
    public E remove(int i10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public E set(int i10, E e10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public List<E> subList(int i10, int i11) {
        return new d(this, i10, i11);
    }

    @Override // java.util.List
    public ListIterator<E> listIterator(int i10) {
        return new C0757c(i10);
    }
}
