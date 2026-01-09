package androidx.collection;

import com.ironsource.cc;
import java.util.ConcurrentModificationException;
import java.util.Map;
/* compiled from: SimpleArrayMap.java */
/* loaded from: classes.dex */
public class h<K, V> {

    /* renamed from: d  reason: collision with root package name */
    static Object[] f3652d;

    /* renamed from: e  reason: collision with root package name */
    static int f3653e;

    /* renamed from: f  reason: collision with root package name */
    static Object[] f3654f;

    /* renamed from: g  reason: collision with root package name */
    static int f3655g;

    /* renamed from: a  reason: collision with root package name */
    int[] f3656a;

    /* renamed from: b  reason: collision with root package name */
    Object[] f3657b;

    /* renamed from: c  reason: collision with root package name */
    int f3658c;

    public h() {
        this.f3656a = d.f3629a;
        this.f3657b = d.f3631c;
        this.f3658c = 0;
    }

    private void a(int i10) {
        if (i10 == 8) {
            synchronized (h.class) {
                Object[] objArr = f3654f;
                if (objArr != null) {
                    this.f3657b = objArr;
                    f3654f = (Object[]) objArr[0];
                    this.f3656a = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    f3655g--;
                    return;
                }
            }
        } else if (i10 == 4) {
            synchronized (h.class) {
                Object[] objArr2 = f3652d;
                if (objArr2 != null) {
                    this.f3657b = objArr2;
                    f3652d = (Object[]) objArr2[0];
                    this.f3656a = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f3653e--;
                    return;
                }
            }
        }
        this.f3656a = new int[i10];
        this.f3657b = new Object[i10 << 1];
    }

    private static int b(int[] iArr, int i10, int i11) {
        try {
            return d.a(iArr, i10, i11);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    private static void d(int[] iArr, Object[] objArr, int i10) {
        if (iArr.length == 8) {
            synchronized (h.class) {
                if (f3655g < 10) {
                    objArr[0] = f3654f;
                    objArr[1] = iArr;
                    for (int i11 = (i10 << 1) - 1; i11 >= 2; i11--) {
                        objArr[i11] = null;
                    }
                    f3654f = objArr;
                    f3655g++;
                }
            }
        } else if (iArr.length == 4) {
            synchronized (h.class) {
                if (f3653e < 10) {
                    objArr[0] = f3652d;
                    objArr[1] = iArr;
                    for (int i12 = (i10 << 1) - 1; i12 >= 2; i12--) {
                        objArr[i12] = null;
                    }
                    f3652d = objArr;
                    f3653e++;
                }
            }
        }
    }

    public void c(int i10) {
        int i11 = this.f3658c;
        int[] iArr = this.f3656a;
        if (iArr.length < i10) {
            Object[] objArr = this.f3657b;
            a(i10);
            if (this.f3658c > 0) {
                System.arraycopy(iArr, 0, this.f3656a, 0, i11);
                System.arraycopy(objArr, 0, this.f3657b, 0, i11 << 1);
            }
            d(iArr, objArr, i11);
        }
        if (this.f3658c == i11) {
            return;
        }
        throw new ConcurrentModificationException();
    }

    public void clear() {
        int i10 = this.f3658c;
        if (i10 > 0) {
            int[] iArr = this.f3656a;
            Object[] objArr = this.f3657b;
            this.f3656a = d.f3629a;
            this.f3657b = d.f3631c;
            this.f3658c = 0;
            d(iArr, objArr, i10);
        }
        if (this.f3658c <= 0) {
            return;
        }
        throw new ConcurrentModificationException();
    }

    public boolean containsKey(Object obj) {
        if (g(obj) >= 0) {
            return true;
        }
        return false;
    }

    public boolean containsValue(Object obj) {
        if (i(obj) >= 0) {
            return true;
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (size() != hVar.size()) {
                return false;
            }
            for (int i10 = 0; i10 < this.f3658c; i10++) {
                try {
                    K j10 = j(i10);
                    V n10 = n(i10);
                    Object obj2 = hVar.get(j10);
                    if (n10 == null) {
                        if (obj2 != null || !hVar.containsKey(j10)) {
                            return false;
                        }
                    } else if (!n10.equals(obj2)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                    return false;
                }
            }
            return true;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (size() != map.size()) {
                return false;
            }
            for (int i11 = 0; i11 < this.f3658c; i11++) {
                try {
                    K j11 = j(i11);
                    V n11 = n(i11);
                    Object obj3 = map.get(j11);
                    if (n11 == null) {
                        if (obj3 != null || !map.containsKey(j11)) {
                            return false;
                        }
                    } else if (!n11.equals(obj3)) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused2) {
                }
            }
            return true;
        }
        return false;
    }

    int f(Object obj, int i10) {
        int i11 = this.f3658c;
        if (i11 == 0) {
            return -1;
        }
        int b10 = b(this.f3656a, i11, i10);
        if (b10 < 0) {
            return b10;
        }
        if (obj.equals(this.f3657b[b10 << 1])) {
            return b10;
        }
        int i12 = b10 + 1;
        while (i12 < i11 && this.f3656a[i12] == i10) {
            if (obj.equals(this.f3657b[i12 << 1])) {
                return i12;
            }
            i12++;
        }
        for (int i13 = b10 - 1; i13 >= 0 && this.f3656a[i13] == i10; i13--) {
            if (obj.equals(this.f3657b[i13 << 1])) {
                return i13;
            }
        }
        return ~i12;
    }

    public int g(Object obj) {
        if (obj == null) {
            return h();
        }
        return f(obj, obj.hashCode());
    }

    public V get(Object obj) {
        return getOrDefault(obj, null);
    }

    public V getOrDefault(Object obj, V v10) {
        int g10 = g(obj);
        if (g10 >= 0) {
            return (V) this.f3657b[(g10 << 1) + 1];
        }
        return v10;
    }

    int h() {
        int i10 = this.f3658c;
        if (i10 == 0) {
            return -1;
        }
        int b10 = b(this.f3656a, i10, 0);
        if (b10 < 0) {
            return b10;
        }
        if (this.f3657b[b10 << 1] == null) {
            return b10;
        }
        int i11 = b10 + 1;
        while (i11 < i10 && this.f3656a[i11] == 0) {
            if (this.f3657b[i11 << 1] == null) {
                return i11;
            }
            i11++;
        }
        for (int i12 = b10 - 1; i12 >= 0 && this.f3656a[i12] == 0; i12--) {
            if (this.f3657b[i12 << 1] == null) {
                return i12;
            }
        }
        return ~i11;
    }

    public int hashCode() {
        int hashCode;
        int[] iArr = this.f3656a;
        Object[] objArr = this.f3657b;
        int i10 = this.f3658c;
        int i11 = 1;
        int i12 = 0;
        int i13 = 0;
        while (i12 < i10) {
            Object obj = objArr[i11];
            int i14 = iArr[i12];
            if (obj == null) {
                hashCode = 0;
            } else {
                hashCode = obj.hashCode();
            }
            i13 += hashCode ^ i14;
            i12++;
            i11 += 2;
        }
        return i13;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int i(Object obj) {
        int i10 = this.f3658c * 2;
        Object[] objArr = this.f3657b;
        if (obj == null) {
            for (int i11 = 1; i11 < i10; i11 += 2) {
                if (objArr[i11] == null) {
                    return i11 >> 1;
                }
            }
            return -1;
        }
        for (int i12 = 1; i12 < i10; i12 += 2) {
            if (obj.equals(objArr[i12])) {
                return i12 >> 1;
            }
        }
        return -1;
    }

    public boolean isEmpty() {
        if (this.f3658c <= 0) {
            return true;
        }
        return false;
    }

    public K j(int i10) {
        return (K) this.f3657b[i10 << 1];
    }

    public void k(h<? extends K, ? extends V> hVar) {
        int i10 = hVar.f3658c;
        c(this.f3658c + i10);
        if (this.f3658c == 0) {
            if (i10 > 0) {
                System.arraycopy(hVar.f3656a, 0, this.f3656a, 0, i10);
                System.arraycopy(hVar.f3657b, 0, this.f3657b, 0, i10 << 1);
                this.f3658c = i10;
                return;
            }
            return;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            put(hVar.j(i11), hVar.n(i11));
        }
    }

    public V l(int i10) {
        Object[] objArr = this.f3657b;
        int i11 = i10 << 1;
        V v10 = (V) objArr[i11 + 1];
        int i12 = this.f3658c;
        int i13 = 0;
        if (i12 <= 1) {
            d(this.f3656a, objArr, i12);
            this.f3656a = d.f3629a;
            this.f3657b = d.f3631c;
        } else {
            int i14 = i12 - 1;
            int[] iArr = this.f3656a;
            int i15 = 8;
            if (iArr.length > 8 && i12 < iArr.length / 3) {
                if (i12 > 8) {
                    i15 = i12 + (i12 >> 1);
                }
                a(i15);
                if (i12 == this.f3658c) {
                    if (i10 > 0) {
                        System.arraycopy(iArr, 0, this.f3656a, 0, i10);
                        System.arraycopy(objArr, 0, this.f3657b, 0, i11);
                    }
                    if (i10 < i14) {
                        int i16 = i10 + 1;
                        int i17 = i14 - i10;
                        System.arraycopy(iArr, i16, this.f3656a, i10, i17);
                        System.arraycopy(objArr, i16 << 1, this.f3657b, i11, i17 << 1);
                    }
                } else {
                    throw new ConcurrentModificationException();
                }
            } else {
                if (i10 < i14) {
                    int i18 = i10 + 1;
                    int i19 = i14 - i10;
                    System.arraycopy(iArr, i18, iArr, i10, i19);
                    Object[] objArr2 = this.f3657b;
                    System.arraycopy(objArr2, i18 << 1, objArr2, i11, i19 << 1);
                }
                Object[] objArr3 = this.f3657b;
                int i20 = i14 << 1;
                objArr3[i20] = null;
                objArr3[i20 + 1] = null;
            }
            i13 = i14;
        }
        if (i12 == this.f3658c) {
            this.f3658c = i13;
            return v10;
        }
        throw new ConcurrentModificationException();
    }

    public V m(int i10, V v10) {
        int i11 = (i10 << 1) + 1;
        Object[] objArr = this.f3657b;
        V v11 = (V) objArr[i11];
        objArr[i11] = v10;
        return v11;
    }

    public V n(int i10) {
        return (V) this.f3657b[(i10 << 1) + 1];
    }

    public V put(K k10, V v10) {
        int i10;
        int f10;
        int i11 = this.f3658c;
        if (k10 == null) {
            f10 = h();
            i10 = 0;
        } else {
            int hashCode = k10.hashCode();
            i10 = hashCode;
            f10 = f(k10, hashCode);
        }
        if (f10 >= 0) {
            int i12 = (f10 << 1) + 1;
            Object[] objArr = this.f3657b;
            V v11 = (V) objArr[i12];
            objArr[i12] = v10;
            return v11;
        }
        int i13 = ~f10;
        int[] iArr = this.f3656a;
        if (i11 >= iArr.length) {
            int i14 = 8;
            if (i11 >= 8) {
                i14 = (i11 >> 1) + i11;
            } else if (i11 < 4) {
                i14 = 4;
            }
            Object[] objArr2 = this.f3657b;
            a(i14);
            if (i11 == this.f3658c) {
                int[] iArr2 = this.f3656a;
                if (iArr2.length > 0) {
                    System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                    System.arraycopy(objArr2, 0, this.f3657b, 0, objArr2.length);
                }
                d(iArr, objArr2, i11);
            } else {
                throw new ConcurrentModificationException();
            }
        }
        if (i13 < i11) {
            int[] iArr3 = this.f3656a;
            int i15 = i13 + 1;
            System.arraycopy(iArr3, i13, iArr3, i15, i11 - i13);
            Object[] objArr3 = this.f3657b;
            System.arraycopy(objArr3, i13 << 1, objArr3, i15 << 1, (this.f3658c - i13) << 1);
        }
        int i16 = this.f3658c;
        if (i11 == i16) {
            int[] iArr4 = this.f3656a;
            if (i13 < iArr4.length) {
                iArr4[i13] = i10;
                Object[] objArr4 = this.f3657b;
                int i17 = i13 << 1;
                objArr4[i17] = k10;
                objArr4[i17 + 1] = v10;
                this.f3658c = i16 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public V putIfAbsent(K k10, V v10) {
        V v11 = get(k10);
        if (v11 == null) {
            return put(k10, v10);
        }
        return v11;
    }

    public V remove(Object obj) {
        int g10 = g(obj);
        if (g10 >= 0) {
            return l(g10);
        }
        return null;
    }

    public V replace(K k10, V v10) {
        int g10 = g(k10);
        if (g10 >= 0) {
            return m(g10, v10);
        }
        return null;
    }

    public int size() {
        return this.f3658c;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f3658c * 28);
        sb2.append('{');
        for (int i10 = 0; i10 < this.f3658c; i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            K j10 = j(i10);
            if (j10 != this) {
                sb2.append(j10);
            } else {
                sb2.append("(this Map)");
            }
            sb2.append(cc.T);
            V n10 = n(i10);
            if (n10 != this) {
                sb2.append(n10);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    public boolean remove(Object obj, Object obj2) {
        int g10 = g(obj);
        if (g10 >= 0) {
            V n10 = n(g10);
            if (obj2 == n10 || (obj2 != null && obj2.equals(n10))) {
                l(g10);
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean replace(K k10, V v10, V v11) {
        int g10 = g(k10);
        if (g10 >= 0) {
            V n10 = n(g10);
            if (n10 == v10 || (v10 != null && v10.equals(n10))) {
                m(g10, v11);
                return true;
            }
            return false;
        }
        return false;
    }

    public h(int i10) {
        if (i10 == 0) {
            this.f3656a = d.f3629a;
            this.f3657b = d.f3631c;
        } else {
            a(i10);
        }
        this.f3658c = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h(h<K, V> hVar) {
        this();
        if (hVar != 0) {
            k(hVar);
        }
    }
}
