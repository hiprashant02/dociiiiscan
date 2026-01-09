package gl;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
/* compiled from: CollectionSerializers.kt */
/* loaded from: classes5.dex */
public final class k0<K, V> extends e1<K, V, Map<K, ? extends V>, HashMap<K, V>> {

    /* renamed from: c  reason: collision with root package name */
    private final el.f f43905c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(cl.c<K> kSerializer, cl.c<V> vSerializer) {
        super(kSerializer, vSerializer, null);
        kotlin.jvm.internal.r.g(kSerializer, "kSerializer");
        kotlin.jvm.internal.r.g(vSerializer, "vSerializer");
        this.f43905c = new j0(kSerializer.getDescriptor(), vSerializer.getDescriptor());
    }

    @Override // gl.e1, cl.c, cl.i, cl.b
    public el.f getDescriptor() {
        return this.f43905c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: q */
    public HashMap<K, V> a() {
        return new HashMap<>();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: r */
    public int b(HashMap<K, V> hashMap) {
        kotlin.jvm.internal.r.g(hashMap, "<this>");
        return hashMap.size() * 2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: s */
    public void c(HashMap<K, V> hashMap, int i10) {
        kotlin.jvm.internal.r.g(hashMap, "<this>");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: t */
    public Iterator<Map.Entry<K, V>> d(Map<K, ? extends V> map) {
        kotlin.jvm.internal.r.g(map, "<this>");
        return (Iterator<Map.Entry<K, ? extends V>>) map.entrySet().iterator();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: u */
    public int e(Map<K, ? extends V> map) {
        kotlin.jvm.internal.r.g(map, "<this>");
        return map.size();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: v */
    public HashMap<K, V> k(Map<K, ? extends V> map) {
        HashMap<K, V> hashMap;
        kotlin.jvm.internal.r.g(map, "<this>");
        if (map instanceof HashMap) {
            hashMap = (HashMap) map;
        } else {
            hashMap = null;
        }
        if (hashMap == null) {
            return new HashMap<>(map);
        }
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: w */
    public Map<K, V> l(HashMap<K, V> hashMap) {
        kotlin.jvm.internal.r.g(hashMap, "<this>");
        return hashMap;
    }
}
