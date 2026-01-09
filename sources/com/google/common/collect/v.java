package com.google.common.collect;

import com.google.common.collect.k;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
/* compiled from: RegularImmutableMap.java */
/* loaded from: classes3.dex */
final class v<K, V> extends k<K, V> {

    /* renamed from: h  reason: collision with root package name */
    static final k<Object, Object> f18358h = new v(null, new Object[0], 0);

    /* renamed from: e  reason: collision with root package name */
    private final transient Object f18359e;

    /* renamed from: f  reason: collision with root package name */
    final transient Object[] f18360f;

    /* renamed from: g  reason: collision with root package name */
    private final transient int f18361g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RegularImmutableMap.java */
    /* loaded from: classes3.dex */
    public static class a<K, V> extends l<Map.Entry<K, V>> {

        /* renamed from: c  reason: collision with root package name */
        private final transient k<K, V> f18362c;

        /* renamed from: d  reason: collision with root package name */
        private final transient Object[] f18363d;

        /* renamed from: e  reason: collision with root package name */
        private final transient int f18364e;

        /* renamed from: f  reason: collision with root package name */
        private final transient int f18365f;

        /* compiled from: RegularImmutableMap.java */
        /* renamed from: com.google.common.collect.v$a$a  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        class C0348a extends j<Map.Entry<K, V>> {
            C0348a() {
            }

            @Override // java.util.List
            /* renamed from: o */
            public Map.Entry<K, V> get(int i10) {
                com.google.common.base.o.l(i10, a.this.f18365f);
                int i11 = i10 * 2;
                Object obj = a.this.f18363d[a.this.f18364e + i11];
                Objects.requireNonNull(obj);
                Object obj2 = a.this.f18363d[i11 + (a.this.f18364e ^ 1)];
                Objects.requireNonNull(obj2);
                return new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return a.this.f18365f;
            }
        }

        a(k<K, V> kVar, Object[] objArr, int i10, int i11) {
            this.f18362c = kVar;
            this.f18363d = objArr;
            this.f18364e = i10;
            this.f18365f = i11;
        }

        @Override // com.google.common.collect.i
        int a(Object[] objArr, int i10) {
            return i().a(objArr, i10);
        }

        @Override // com.google.common.collect.i, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value == null || !value.equals(this.f18362c.get(key))) {
                return false;
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.i
        public boolean e() {
            return true;
        }

        @Override // com.google.common.collect.l, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* renamed from: f */
        public f0<Map.Entry<K, V>> iterator() {
            return i().iterator();
        }

        @Override // com.google.common.collect.l
        j<Map.Entry<K, V>> n() {
            return new C0348a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f18365f;
        }
    }

    /* compiled from: RegularImmutableMap.java */
    /* loaded from: classes3.dex */
    static final class b<K> extends l<K> {

        /* renamed from: c  reason: collision with root package name */
        private final transient k<K, ?> f18367c;

        /* renamed from: d  reason: collision with root package name */
        private final transient j<K> f18368d;

        b(k<K, ?> kVar, j<K> jVar) {
            this.f18367c = kVar;
            this.f18368d = jVar;
        }

        @Override // com.google.common.collect.i
        int a(Object[] objArr, int i10) {
            return i().a(objArr, i10);
        }

        @Override // com.google.common.collect.i, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (this.f18367c.get(obj) != null) {
                return true;
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.collect.i
        public boolean e() {
            return true;
        }

        @Override // com.google.common.collect.l, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* renamed from: f */
        public f0<K> iterator() {
            return i().iterator();
        }

        @Override // com.google.common.collect.l
        public j<K> i() {
            return this.f18368d;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f18367c.size();
        }
    }

    /* compiled from: RegularImmutableMap.java */
    /* loaded from: classes3.dex */
    static final class c extends j<Object> {

        /* renamed from: c  reason: collision with root package name */
        private final transient Object[] f18369c;

        /* renamed from: d  reason: collision with root package name */
        private final transient int f18370d;

        /* renamed from: e  reason: collision with root package name */
        private final transient int f18371e;

        c(Object[] objArr, int i10, int i11) {
            this.f18369c = objArr;
            this.f18370d = i10;
            this.f18371e = i11;
        }

        @Override // java.util.List
        public Object get(int i10) {
            com.google.common.base.o.l(i10, this.f18371e);
            Object obj = this.f18369c[(i10 * 2) + this.f18370d];
            Objects.requireNonNull(obj);
            return obj;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f18371e;
        }
    }

    private v(Object obj, Object[] objArr, int i10) {
        this.f18359e = obj;
        this.f18360f = objArr;
        this.f18361g = i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <K, V> v<K, V> l(int i10, Object[] objArr, k.a<K, V> aVar) {
        if (i10 == 0) {
            return (v) f18358h;
        }
        if (i10 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            Object obj2 = objArr[1];
            Objects.requireNonNull(obj2);
            d.a(obj, obj2);
            return new v<>(null, objArr, 1);
        }
        com.google.common.base.o.q(i10, objArr.length >> 1);
        Object m10 = m(objArr, i10, l.k(i10), 0);
        if (m10 instanceof Object[]) {
            Object[] objArr2 = (Object[]) m10;
            k.a.C0347a c0347a = (k.a.C0347a) objArr2[2];
            if (aVar != null) {
                aVar.f18347e = c0347a;
                Object obj3 = objArr2[0];
                int intValue = ((Integer) objArr2[1]).intValue();
                objArr = Arrays.copyOf(objArr, intValue * 2);
                m10 = obj3;
                i10 = intValue;
            } else {
                throw c0347a.a();
            }
        }
        return new v<>(m10, objArr, i10);
    }

    private static Object m(Object[] objArr, int i10, int i11, int i12) {
        k.a.C0347a c0347a = null;
        if (i10 == 1) {
            Object obj = objArr[i12];
            Objects.requireNonNull(obj);
            Object obj2 = objArr[i12 ^ 1];
            Objects.requireNonNull(obj2);
            d.a(obj, obj2);
            return null;
        }
        int i13 = i11 - 1;
        int i14 = -1;
        if (i11 <= 128) {
            byte[] bArr = new byte[i11];
            Arrays.fill(bArr, (byte) -1);
            int i15 = 0;
            for (int i16 = 0; i16 < i10; i16++) {
                int i17 = (i16 * 2) + i12;
                int i18 = (i15 * 2) + i12;
                Object obj3 = objArr[i17];
                Objects.requireNonNull(obj3);
                Object obj4 = objArr[i17 ^ 1];
                Objects.requireNonNull(obj4);
                d.a(obj3, obj4);
                int a10 = h.a(obj3.hashCode());
                while (true) {
                    int i19 = a10 & i13;
                    int i20 = bArr[i19] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                    if (i20 == 255) {
                        bArr[i19] = (byte) i18;
                        if (i15 < i16) {
                            objArr[i18] = obj3;
                            objArr[i18 ^ 1] = obj4;
                        }
                        i15++;
                    } else if (obj3.equals(objArr[i20])) {
                        int i21 = i20 ^ 1;
                        Object obj5 = objArr[i21];
                        Objects.requireNonNull(obj5);
                        c0347a = new k.a.C0347a(obj3, obj4, obj5);
                        objArr[i21] = obj4;
                        break;
                    } else {
                        a10 = i19 + 1;
                    }
                }
            }
            return i15 == i10 ? bArr : new Object[]{bArr, Integer.valueOf(i15), c0347a};
        } else if (i11 <= 32768) {
            short[] sArr = new short[i11];
            Arrays.fill(sArr, (short) -1);
            int i22 = 0;
            for (int i23 = 0; i23 < i10; i23++) {
                int i24 = (i23 * 2) + i12;
                int i25 = (i22 * 2) + i12;
                Object obj6 = objArr[i24];
                Objects.requireNonNull(obj6);
                Object obj7 = objArr[i24 ^ 1];
                Objects.requireNonNull(obj7);
                d.a(obj6, obj7);
                int a11 = h.a(obj6.hashCode());
                while (true) {
                    int i26 = a11 & i13;
                    int i27 = sArr[i26] & 65535;
                    if (i27 == 65535) {
                        sArr[i26] = (short) i25;
                        if (i22 < i23) {
                            objArr[i25] = obj6;
                            objArr[i25 ^ 1] = obj7;
                        }
                        i22++;
                    } else if (obj6.equals(objArr[i27])) {
                        int i28 = i27 ^ 1;
                        Object obj8 = objArr[i28];
                        Objects.requireNonNull(obj8);
                        c0347a = new k.a.C0347a(obj6, obj7, obj8);
                        objArr[i28] = obj7;
                        break;
                    } else {
                        a11 = i26 + 1;
                    }
                }
            }
            return i22 == i10 ? sArr : new Object[]{sArr, Integer.valueOf(i22), c0347a};
        } else {
            int[] iArr = new int[i11];
            Arrays.fill(iArr, -1);
            int i29 = 0;
            int i30 = 0;
            while (i29 < i10) {
                int i31 = (i29 * 2) + i12;
                int i32 = (i30 * 2) + i12;
                Object obj9 = objArr[i31];
                Objects.requireNonNull(obj9);
                Object obj10 = objArr[i31 ^ 1];
                Objects.requireNonNull(obj10);
                d.a(obj9, obj10);
                int a12 = h.a(obj9.hashCode());
                while (true) {
                    int i33 = a12 & i13;
                    int i34 = iArr[i33];
                    if (i34 == i14) {
                        iArr[i33] = i32;
                        if (i30 < i29) {
                            objArr[i32] = obj9;
                            objArr[i32 ^ 1] = obj10;
                        }
                        i30++;
                    } else if (obj9.equals(objArr[i34])) {
                        int i35 = i34 ^ 1;
                        Object obj11 = objArr[i35];
                        Objects.requireNonNull(obj11);
                        c0347a = new k.a.C0347a(obj9, obj10, obj11);
                        objArr[i35] = obj10;
                        break;
                    } else {
                        a12 = i33 + 1;
                        i14 = -1;
                    }
                }
                i29++;
                i14 = -1;
            }
            return i30 == i10 ? iArr : new Object[]{iArr, Integer.valueOf(i30), c0347a};
        }
    }

    static Object n(Object obj, Object[] objArr, int i10, int i11, Object obj2) {
        if (obj2 == null) {
            return null;
        }
        if (i10 == 1) {
            Object obj3 = objArr[i11];
            Objects.requireNonNull(obj3);
            if (!obj3.equals(obj2)) {
                return null;
            }
            Object obj4 = objArr[i11 ^ 1];
            Objects.requireNonNull(obj4);
            return obj4;
        } else if (obj == null) {
            return null;
        } else {
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                int length = bArr.length - 1;
                int a10 = h.a(obj2.hashCode());
                while (true) {
                    int i12 = a10 & length;
                    int i13 = bArr[i12] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                    if (i13 == 255) {
                        return null;
                    }
                    if (obj2.equals(objArr[i13])) {
                        return objArr[i13 ^ 1];
                    }
                    a10 = i12 + 1;
                }
            } else if (obj instanceof short[]) {
                short[] sArr = (short[]) obj;
                int length2 = sArr.length - 1;
                int a11 = h.a(obj2.hashCode());
                while (true) {
                    int i14 = a11 & length2;
                    int i15 = sArr[i14] & 65535;
                    if (i15 == 65535) {
                        return null;
                    }
                    if (obj2.equals(objArr[i15])) {
                        return objArr[i15 ^ 1];
                    }
                    a11 = i14 + 1;
                }
            } else {
                int[] iArr = (int[]) obj;
                int length3 = iArr.length - 1;
                int a12 = h.a(obj2.hashCode());
                while (true) {
                    int i16 = a12 & length3;
                    int i17 = iArr[i16];
                    if (i17 == -1) {
                        return null;
                    }
                    if (obj2.equals(objArr[i17])) {
                        return objArr[i17 ^ 1];
                    }
                    a12 = i16 + 1;
                }
            }
        }
    }

    @Override // com.google.common.collect.k
    l<Map.Entry<K, V>> c() {
        return new a(this, this.f18360f, 0, this.f18361g);
    }

    @Override // com.google.common.collect.k
    l<K> d() {
        return new b(this, new c(this.f18360f, 0, this.f18361g));
    }

    @Override // com.google.common.collect.k
    i<V> f() {
        return new c(this.f18360f, 1, this.f18361g);
    }

    @Override // com.google.common.collect.k, java.util.Map
    public V get(Object obj) {
        V v10 = (V) n(this.f18359e, this.f18360f, this.f18361g, 0, obj);
        if (v10 == null) {
            return null;
        }
        return v10;
    }

    @Override // com.google.common.collect.k
    boolean h() {
        return false;
    }

    @Override // java.util.Map
    public int size() {
        return this.f18361g;
    }
}
