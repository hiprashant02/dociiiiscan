package xj;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
/* compiled from: UShortArray.kt */
/* loaded from: classes5.dex */
public final class d0 implements Collection<c0>, kk.a {

    /* renamed from: a  reason: collision with root package name */
    private final short[] f54840a;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: UShortArray.kt */
    /* loaded from: classes5.dex */
    public static final class a implements Iterator<c0>, kk.a {

        /* renamed from: a  reason: collision with root package name */
        private final short[] f54841a;

        /* renamed from: b  reason: collision with root package name */
        private int f54842b;

        public a(short[] array) {
            kotlin.jvm.internal.r.g(array, "array");
            this.f54841a = array;
        }

        public short a() {
            int i10 = this.f54842b;
            short[] sArr = this.f54841a;
            if (i10 < sArr.length) {
                this.f54842b = i10 + 1;
                return c0.b(sArr[i10]);
            }
            throw new NoSuchElementException(String.valueOf(this.f54842b));
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f54842b < this.f54841a.length) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ c0 next() {
            return c0.a(a());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    private /* synthetic */ d0(short[] sArr) {
        this.f54840a = sArr;
    }

    public static final /* synthetic */ d0 a(short[] sArr) {
        return new d0(sArr);
    }

    public static short[] b(int i10) {
        return c(new short[i10]);
    }

    public static short[] c(short[] storage) {
        kotlin.jvm.internal.r.g(storage, "storage");
        return storage;
    }

    public static boolean f(short[] sArr, short s10) {
        boolean u10;
        u10 = yj.n.u(sArr, s10);
        return u10;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0036 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean g(short[] r4, java.util.Collection<xj.c0> r5) {
        /*
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.r.g(r5, r0)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            r0 = r5
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r1 = 1
            if (r0 == 0) goto L12
            goto L37
        L12:
            java.util.Iterator r5 = r5.iterator()
        L16:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L37
            java.lang.Object r0 = r5.next()
            boolean r2 = r0 instanceof xj.c0
            r3 = 0
            if (r2 == 0) goto L33
            xj.c0 r0 = (xj.c0) r0
            short r0 = r0.f()
            boolean r0 = yj.i.u(r4, r0)
            if (r0 == 0) goto L33
            r0 = r1
            goto L34
        L33:
            r0 = r3
        L34:
            if (r0 != 0) goto L16
            r1 = r3
        L37:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: xj.d0.g(short[], java.util.Collection):boolean");
    }

    public static boolean h(short[] sArr, Object obj) {
        if (!(obj instanceof d0) || !kotlin.jvm.internal.r.b(sArr, ((d0) obj).q())) {
            return false;
        }
        return true;
    }

    public static final short i(short[] sArr, int i10) {
        return c0.b(sArr[i10]);
    }

    public static int k(short[] sArr) {
        return sArr.length;
    }

    public static int l(short[] sArr) {
        return Arrays.hashCode(sArr);
    }

    public static boolean m(short[] sArr) {
        if (sArr.length == 0) {
            return true;
        }
        return false;
    }

    public static Iterator<c0> n(short[] sArr) {
        return new a(sArr);
    }

    public static final void o(short[] sArr, int i10, short s10) {
        sArr[i10] = s10;
    }

    public static String p(short[] sArr) {
        return "UShortArray(storage=" + Arrays.toString(sArr) + ')';
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(c0 c0Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends c0> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof c0)) {
            return false;
        }
        return d(((c0) obj).f());
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<? extends Object> elements) {
        kotlin.jvm.internal.r.g(elements, "elements");
        return g(this.f54840a, elements);
    }

    public boolean d(short s10) {
        return f(this.f54840a, s10);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return h(this.f54840a, obj);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return l(this.f54840a);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return m(this.f54840a);
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator<c0> iterator() {
        return n(this.f54840a);
    }

    @Override // java.util.Collection
    /* renamed from: j */
    public int size() {
        return k(this.f54840a);
    }

    public final /* synthetic */ short[] q() {
        return this.f54840a;
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return kotlin.jvm.internal.i.a(this);
    }

    public String toString() {
        return p(this.f54840a);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] array) {
        kotlin.jvm.internal.r.g(array, "array");
        return (T[]) kotlin.jvm.internal.i.b(this, array);
    }
}
