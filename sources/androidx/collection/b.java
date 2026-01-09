package androidx.collection;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
/* compiled from: ArraySet.java */
/* loaded from: classes.dex */
public final class b<E> implements Collection<E>, Set<E> {

    /* renamed from: e  reason: collision with root package name */
    private static final int[] f3614e = new int[0];

    /* renamed from: f  reason: collision with root package name */
    private static final Object[] f3615f = new Object[0];

    /* renamed from: g  reason: collision with root package name */
    private static Object[] f3616g;

    /* renamed from: h  reason: collision with root package name */
    private static int f3617h;

    /* renamed from: i  reason: collision with root package name */
    private static Object[] f3618i;

    /* renamed from: j  reason: collision with root package name */
    private static int f3619j;

    /* renamed from: a  reason: collision with root package name */
    private int[] f3620a;

    /* renamed from: b  reason: collision with root package name */
    Object[] f3621b;

    /* renamed from: c  reason: collision with root package name */
    int f3622c;

    /* renamed from: d  reason: collision with root package name */
    private g<E, E> f3623d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ArraySet.java */
    /* loaded from: classes.dex */
    public class a extends g<E, E> {
        a() {
        }

        @Override // androidx.collection.g
        protected void a() {
            b.this.clear();
        }

        @Override // androidx.collection.g
        protected Object b(int i10, int i11) {
            return b.this.f3621b[i10];
        }

        @Override // androidx.collection.g
        protected Map<E, E> c() {
            throw new UnsupportedOperationException("not a map");
        }

        @Override // androidx.collection.g
        protected int d() {
            return b.this.f3622c;
        }

        @Override // androidx.collection.g
        protected int e(Object obj) {
            return b.this.indexOf(obj);
        }

        @Override // androidx.collection.g
        protected int f(Object obj) {
            return b.this.indexOf(obj);
        }

        @Override // androidx.collection.g
        protected void g(E e10, E e11) {
            b.this.add(e10);
        }

        @Override // androidx.collection.g
        protected void h(int i10) {
            b.this.g(i10);
        }

        @Override // androidx.collection.g
        protected E i(int i10, E e10) {
            throw new UnsupportedOperationException("not a map");
        }
    }

    public b() {
        this(0);
    }

    private void a(int i10) {
        if (i10 == 8) {
            synchronized (b.class) {
                Object[] objArr = f3618i;
                if (objArr != null) {
                    this.f3621b = objArr;
                    f3618i = (Object[]) objArr[0];
                    this.f3620a = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f3619j--;
                    return;
                }
            }
        } else if (i10 == 4) {
            synchronized (b.class) {
                Object[] objArr2 = f3616g;
                if (objArr2 != null) {
                    this.f3621b = objArr2;
                    f3616g = (Object[]) objArr2[0];
                    this.f3620a = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f3617h--;
                    return;
                }
            }
        }
        this.f3620a = new int[i10];
        this.f3621b = new Object[i10];
    }

    private static void c(int[] iArr, Object[] objArr, int i10) {
        if (iArr.length == 8) {
            synchronized (b.class) {
                if (f3619j < 10) {
                    objArr[0] = f3618i;
                    objArr[1] = iArr;
                    for (int i11 = i10 - 1; i11 >= 2; i11--) {
                        objArr[i11] = null;
                    }
                    f3618i = objArr;
                    f3619j++;
                }
            }
        } else if (iArr.length == 4) {
            synchronized (b.class) {
                if (f3617h < 10) {
                    objArr[0] = f3616g;
                    objArr[1] = iArr;
                    for (int i12 = i10 - 1; i12 >= 2; i12--) {
                        objArr[i12] = null;
                    }
                    f3616g = objArr;
                    f3617h++;
                }
            }
        }
    }

    private g<E, E> d() {
        if (this.f3623d == null) {
            this.f3623d = new a();
        }
        return this.f3623d;
    }

    private int e(Object obj, int i10) {
        int i11 = this.f3622c;
        if (i11 == 0) {
            return -1;
        }
        int a10 = d.a(this.f3620a, i11, i10);
        if (a10 < 0) {
            return a10;
        }
        if (obj.equals(this.f3621b[a10])) {
            return a10;
        }
        int i12 = a10 + 1;
        while (i12 < i11 && this.f3620a[i12] == i10) {
            if (obj.equals(this.f3621b[i12])) {
                return i12;
            }
            i12++;
        }
        for (int i13 = a10 - 1; i13 >= 0 && this.f3620a[i13] == i10; i13--) {
            if (obj.equals(this.f3621b[i13])) {
                return i13;
            }
        }
        return ~i12;
    }

    private int f() {
        int i10 = this.f3622c;
        if (i10 == 0) {
            return -1;
        }
        int a10 = d.a(this.f3620a, i10, 0);
        if (a10 < 0) {
            return a10;
        }
        if (this.f3621b[a10] == null) {
            return a10;
        }
        int i11 = a10 + 1;
        while (i11 < i10 && this.f3620a[i11] == 0) {
            if (this.f3621b[i11] == null) {
                return i11;
            }
            i11++;
        }
        for (int i12 = a10 - 1; i12 >= 0 && this.f3620a[i12] == 0; i12--) {
            if (this.f3621b[i12] == null) {
                return i12;
            }
        }
        return ~i11;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(E e10) {
        int i10;
        int e11;
        if (e10 == null) {
            e11 = f();
            i10 = 0;
        } else {
            int hashCode = e10.hashCode();
            i10 = hashCode;
            e11 = e(e10, hashCode);
        }
        if (e11 >= 0) {
            return false;
        }
        int i11 = ~e11;
        int i12 = this.f3622c;
        int[] iArr = this.f3620a;
        if (i12 >= iArr.length) {
            int i13 = 8;
            if (i12 >= 8) {
                i13 = (i12 >> 1) + i12;
            } else if (i12 < 4) {
                i13 = 4;
            }
            Object[] objArr = this.f3621b;
            a(i13);
            int[] iArr2 = this.f3620a;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f3621b, 0, objArr.length);
            }
            c(iArr, objArr, this.f3622c);
        }
        int i14 = this.f3622c;
        if (i11 < i14) {
            int[] iArr3 = this.f3620a;
            int i15 = i11 + 1;
            System.arraycopy(iArr3, i11, iArr3, i15, i14 - i11);
            Object[] objArr2 = this.f3621b;
            System.arraycopy(objArr2, i11, objArr2, i15, this.f3622c - i11);
        }
        this.f3620a[i11] = i10;
        this.f3621b[i11] = e10;
        this.f3622c++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends E> collection) {
        b(this.f3622c + collection.size());
        boolean z10 = false;
        for (E e10 : collection) {
            z10 |= add(e10);
        }
        return z10;
    }

    public void b(int i10) {
        int[] iArr = this.f3620a;
        if (iArr.length < i10) {
            Object[] objArr = this.f3621b;
            a(i10);
            int i11 = this.f3622c;
            if (i11 > 0) {
                System.arraycopy(iArr, 0, this.f3620a, 0, i11);
                System.arraycopy(objArr, 0, this.f3621b, 0, this.f3622c);
            }
            c(iArr, objArr, this.f3622c);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        int i10 = this.f3622c;
        if (i10 != 0) {
            c(this.f3620a, this.f3621b, i10);
            this.f3620a = f3614e;
            this.f3621b = f3615f;
            this.f3622c = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (indexOf(obj) >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        Iterator<?> it2 = collection.iterator();
        while (it2.hasNext()) {
            if (!contains(it2.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (size() != set.size()) {
                return false;
            }
            for (int i10 = 0; i10 < this.f3622c; i10++) {
                try {
                    if (!set.contains(h(i10))) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    public E g(int i10) {
        Object[] objArr = this.f3621b;
        E e10 = (E) objArr[i10];
        int i11 = this.f3622c;
        if (i11 <= 1) {
            c(this.f3620a, objArr, i11);
            this.f3620a = f3614e;
            this.f3621b = f3615f;
            this.f3622c = 0;
        } else {
            int[] iArr = this.f3620a;
            int i12 = 8;
            if (iArr.length > 8 && i11 < iArr.length / 3) {
                if (i11 > 8) {
                    i12 = i11 + (i11 >> 1);
                }
                a(i12);
                this.f3622c--;
                if (i10 > 0) {
                    System.arraycopy(iArr, 0, this.f3620a, 0, i10);
                    System.arraycopy(objArr, 0, this.f3621b, 0, i10);
                }
                int i13 = this.f3622c;
                if (i10 < i13) {
                    int i14 = i10 + 1;
                    System.arraycopy(iArr, i14, this.f3620a, i10, i13 - i10);
                    System.arraycopy(objArr, i14, this.f3621b, i10, this.f3622c - i10);
                }
            } else {
                int i15 = i11 - 1;
                this.f3622c = i15;
                if (i10 < i15) {
                    int i16 = i10 + 1;
                    System.arraycopy(iArr, i16, iArr, i10, i15 - i10);
                    Object[] objArr2 = this.f3621b;
                    System.arraycopy(objArr2, i16, objArr2, i10, this.f3622c - i10);
                }
                this.f3621b[this.f3622c] = null;
            }
        }
        return e10;
    }

    public E h(int i10) {
        return (E) this.f3621b[i10];
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArr = this.f3620a;
        int i10 = this.f3622c;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 += iArr[i12];
        }
        return i11;
    }

    public int indexOf(Object obj) {
        if (obj == null) {
            return f();
        }
        return e(obj, obj.hashCode());
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        if (this.f3622c <= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return d().m().iterator();
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf >= 0) {
            g(indexOf);
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection<?> collection) {
        Iterator<?> it2 = collection.iterator();
        boolean z10 = false;
        while (it2.hasNext()) {
            z10 |= remove(it2.next());
        }
        return z10;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection<?> collection) {
        boolean z10 = false;
        for (int i10 = this.f3622c - 1; i10 >= 0; i10--) {
            if (!collection.contains(this.f3621b[i10])) {
                g(i10);
                z10 = true;
            }
        }
        return z10;
    }

    @Override // java.util.Collection, java.util.Set
    public int size() {
        return this.f3622c;
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray() {
        int i10 = this.f3622c;
        Object[] objArr = new Object[i10];
        System.arraycopy(this.f3621b, 0, objArr, 0, i10);
        return objArr;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f3622c * 14);
        sb2.append('{');
        for (int i10 = 0; i10 < this.f3622c; i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            E h10 = h(i10);
            if (h10 != this) {
                sb2.append(h10);
            } else {
                sb2.append("(this Set)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    public b(int i10) {
        if (i10 == 0) {
            this.f3620a = f3614e;
            this.f3621b = f3615f;
        } else {
            a(i10);
        }
        this.f3622c = 0;
    }

    @Override // java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        if (tArr.length < this.f3622c) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.f3622c));
        }
        System.arraycopy(this.f3621b, 0, tArr, 0, this.f3622c);
        int length = tArr.length;
        int i10 = this.f3622c;
        if (length > i10) {
            tArr[i10] = null;
        }
        return tArr;
    }
}
