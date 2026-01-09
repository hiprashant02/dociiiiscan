package gl;

import com.ironsource.b9;
import el.k;
import java.util.Map;
/* compiled from: Tuples.kt */
/* loaded from: classes5.dex */
public final class c1<K, V> extends t0<K, V, Map.Entry<? extends K, ? extends V>> {

    /* renamed from: c  reason: collision with root package name */
    private final el.f f43838c;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Tuples.kt */
    /* loaded from: classes5.dex */
    public static final class a<K, V> implements Map.Entry<K, V>, kk.a {

        /* renamed from: a  reason: collision with root package name */
        private final K f43839a;

        /* renamed from: b  reason: collision with root package name */
        private final V f43840b;

        public a(K k10, V v10) {
            this.f43839a = k10;
            this.f43840b = v10;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (kotlin.jvm.internal.r.b(getKey(), aVar.getKey()) && kotlin.jvm.internal.r.b(getValue(), aVar.getValue())) {
                return true;
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f43839a;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f43840b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            int hashCode;
            int i10 = 0;
            if (getKey() == null) {
                hashCode = 0;
            } else {
                hashCode = getKey().hashCode();
            }
            int i11 = hashCode * 31;
            if (getValue() != null) {
                i10 = getValue().hashCode();
            }
            return i11 + i10;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v10) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public String toString() {
            return "MapEntry(key=" + getKey() + ", value=" + getValue() + ')';
        }
    }

    /* compiled from: Tuples.kt */
    /* loaded from: classes5.dex */
    static final class b extends kotlin.jvm.internal.s implements jk.l<el.a, xj.e0> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ cl.c<K> f43841e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ cl.c<V> f43842f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(cl.c<K> cVar, cl.c<V> cVar2) {
            super(1);
            this.f43841e = cVar;
            this.f43842f = cVar2;
        }

        public final void a(el.a buildSerialDescriptor) {
            kotlin.jvm.internal.r.g(buildSerialDescriptor, "$this$buildSerialDescriptor");
            el.a.b(buildSerialDescriptor, b9.h.W, this.f43841e.getDescriptor(), null, false, 12, null);
            el.a.b(buildSerialDescriptor, "value", this.f43842f.getDescriptor(), null, false, 12, null);
        }

        @Override // jk.l
        public /* bridge */ /* synthetic */ xj.e0 invoke(el.a aVar) {
            a(aVar);
            return xj.e0.f54843a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(cl.c<K> keySerializer, cl.c<V> valueSerializer) {
        super(keySerializer, valueSerializer, null);
        kotlin.jvm.internal.r.g(keySerializer, "keySerializer");
        kotlin.jvm.internal.r.g(valueSerializer, "valueSerializer");
        this.f43838c = el.i.c("kotlin.collections.Map.Entry", k.c.f42180a, new el.f[0], new b(keySerializer, valueSerializer));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.t0
    /* renamed from: d */
    public K a(Map.Entry<? extends K, ? extends V> entry) {
        kotlin.jvm.internal.r.g(entry, "<this>");
        return entry.getKey();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.t0
    /* renamed from: e */
    public V b(Map.Entry<? extends K, ? extends V> entry) {
        kotlin.jvm.internal.r.g(entry, "<this>");
        return entry.getValue();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.t0
    /* renamed from: f */
    public Map.Entry<K, V> c(K k10, V v10) {
        return new a(k10, v10);
    }

    @Override // cl.c, cl.i, cl.b
    public el.f getDescriptor() {
        return this.f43838c;
    }
}
