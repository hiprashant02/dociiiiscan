package xj;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
/* compiled from: ULongArray.kt */
/* loaded from: classes5.dex */
public final class a0 implements Collection<z>, kk.a {

    /* renamed from: a  reason: collision with root package name */
    private final long[] f54829a;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ULongArray.kt */
    /* loaded from: classes5.dex */
    public static final class a implements Iterator<z>, kk.a {

        /* renamed from: a  reason: collision with root package name */
        private final long[] f54830a;

        /* renamed from: b  reason: collision with root package name */
        private int f54831b;

        public a(long[] array) {
            kotlin.jvm.internal.r.g(array, "array");
            this.f54830a = array;
        }

        public long a() {
            int i10 = this.f54831b;
            long[] jArr = this.f54830a;
            if (i10 < jArr.length) {
                this.f54831b = i10 + 1;
                return z.b(jArr[i10]);
            }
            throw new NoSuchElementException(String.valueOf(this.f54831b));
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f54831b < this.f54830a.length) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ z next() {
            return z.a(a());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    private /* synthetic */ a0(long[] jArr) {
        this.f54829a = jArr;
    }

    public static final /* synthetic */ a0 a(long[] jArr) {
        return new a0(jArr);
    }

    public static long[] b(int i10) {
        return c(new long[i10]);
    }

    public static long[] c(long[] storage) {
        kotlin.jvm.internal.r.g(storage, "storage");
        return storage;
    }

    public static boolean f(long[] jArr, long j10) {
        boolean s10;
        s10 = yj.n.s(jArr, j10);
        return s10;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0036 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean g(long[] r6, java.util.Collection<xj.z> r7) {
        /*
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.r.g(r7, r0)
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            r0 = r7
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r1 = 1
            if (r0 == 0) goto L12
            goto L37
        L12:
            java.util.Iterator r7 = r7.iterator()
        L16:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L37
            java.lang.Object r0 = r7.next()
            boolean r2 = r0 instanceof xj.z
            r3 = 0
            if (r2 == 0) goto L33
            xj.z r0 = (xj.z) r0
            long r4 = r0.f()
            boolean r0 = yj.i.s(r6, r4)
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
        throw new UnsupportedOperationException("Method not decompiled: xj.a0.g(long[], java.util.Collection):boolean");
    }

    public static boolean h(long[] jArr, Object obj) {
        if (!(obj instanceof a0) || !kotlin.jvm.internal.r.b(jArr, ((a0) obj).q())) {
            return false;
        }
        return true;
    }

    public static final long i(long[] jArr, int i10) {
        return z.b(jArr[i10]);
    }

    public static int k(long[] jArr) {
        return jArr.length;
    }

    public static int l(long[] jArr) {
        return Arrays.hashCode(jArr);
    }

    public static boolean m(long[] jArr) {
        if (jArr.length == 0) {
            return true;
        }
        return false;
    }

    public static Iterator<z> n(long[] jArr) {
        return new a(jArr);
    }

    public static final void o(long[] jArr, int i10, long j10) {
        jArr[i10] = j10;
    }

    public static String p(long[] jArr) {
        return "ULongArray(storage=" + Arrays.toString(jArr) + ')';
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(z zVar) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends z> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof z)) {
            return false;
        }
        return d(((z) obj).f());
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<? extends Object> elements) {
        kotlin.jvm.internal.r.g(elements, "elements");
        return g(this.f54829a, elements);
    }

    public boolean d(long j10) {
        return f(this.f54829a, j10);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return h(this.f54829a, obj);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return l(this.f54829a);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return m(this.f54829a);
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator<z> iterator() {
        return n(this.f54829a);
    }

    @Override // java.util.Collection
    /* renamed from: j */
    public int size() {
        return k(this.f54829a);
    }

    public final /* synthetic */ long[] q() {
        return this.f54829a;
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
        return p(this.f54829a);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] array) {
        kotlin.jvm.internal.r.g(array, "array");
        return (T[]) kotlin.jvm.internal.i.b(this, array);
    }
}
