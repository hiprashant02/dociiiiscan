package xj;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
/* compiled from: UByteArray.kt */
/* loaded from: classes5.dex */
public final class w implements Collection<v>, kk.a {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f54872a;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: UByteArray.kt */
    /* loaded from: classes5.dex */
    public static final class a implements Iterator<v>, kk.a {

        /* renamed from: a  reason: collision with root package name */
        private final byte[] f54873a;

        /* renamed from: b  reason: collision with root package name */
        private int f54874b;

        public a(byte[] array) {
            kotlin.jvm.internal.r.g(array, "array");
            this.f54873a = array;
        }

        public byte a() {
            int i10 = this.f54874b;
            byte[] bArr = this.f54873a;
            if (i10 < bArr.length) {
                this.f54874b = i10 + 1;
                return v.b(bArr[i10]);
            }
            throw new NoSuchElementException(String.valueOf(this.f54874b));
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f54874b < this.f54873a.length) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ v next() {
            return v.a(a());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    private /* synthetic */ w(byte[] bArr) {
        this.f54872a = bArr;
    }

    public static final /* synthetic */ w a(byte[] bArr) {
        return new w(bArr);
    }

    public static byte[] b(int i10) {
        return c(new byte[i10]);
    }

    public static byte[] c(byte[] storage) {
        kotlin.jvm.internal.r.g(storage, "storage");
        return storage;
    }

    public static boolean f(byte[] bArr, byte b10) {
        boolean q10;
        q10 = yj.n.q(bArr, b10);
        return q10;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0036 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean g(byte[] r4, java.util.Collection<xj.v> r5) {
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
            boolean r2 = r0 instanceof xj.v
            r3 = 0
            if (r2 == 0) goto L33
            xj.v r0 = (xj.v) r0
            byte r0 = r0.f()
            boolean r0 = yj.i.q(r4, r0)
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
        throw new UnsupportedOperationException("Method not decompiled: xj.w.g(byte[], java.util.Collection):boolean");
    }

    public static boolean h(byte[] bArr, Object obj) {
        if (!(obj instanceof w) || !kotlin.jvm.internal.r.b(bArr, ((w) obj).q())) {
            return false;
        }
        return true;
    }

    public static final byte i(byte[] bArr, int i10) {
        return v.b(bArr[i10]);
    }

    public static int k(byte[] bArr) {
        return bArr.length;
    }

    public static int l(byte[] bArr) {
        return Arrays.hashCode(bArr);
    }

    public static boolean m(byte[] bArr) {
        if (bArr.length == 0) {
            return true;
        }
        return false;
    }

    public static Iterator<v> n(byte[] bArr) {
        return new a(bArr);
    }

    public static final void o(byte[] bArr, int i10, byte b10) {
        bArr[i10] = b10;
    }

    public static String p(byte[] bArr) {
        return "UByteArray(storage=" + Arrays.toString(bArr) + ')';
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(v vVar) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends v> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof v)) {
            return false;
        }
        return d(((v) obj).f());
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<? extends Object> elements) {
        kotlin.jvm.internal.r.g(elements, "elements");
        return g(this.f54872a, elements);
    }

    public boolean d(byte b10) {
        return f(this.f54872a, b10);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return h(this.f54872a, obj);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return l(this.f54872a);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return m(this.f54872a);
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator<v> iterator() {
        return n(this.f54872a);
    }

    @Override // java.util.Collection
    /* renamed from: j */
    public int size() {
        return k(this.f54872a);
    }

    public final /* synthetic */ byte[] q() {
        return this.f54872a;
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
        return p(this.f54872a);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] array) {
        kotlin.jvm.internal.r.g(array, "array");
        return (T[]) kotlin.jvm.internal.i.b(this, array);
    }
}
