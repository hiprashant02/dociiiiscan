package gl;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
/* compiled from: CollectionSerializers.kt */
/* loaded from: classes5.dex */
public final class v0<K, V> extends e1<K, V, Map<K, ? extends V>, LinkedHashMap<K, V>> {

    /* renamed from: c  reason: collision with root package name */
    private final el.f f43972c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(cl.c<K> kSerializer, cl.c<V> vSerializer) {
        super(kSerializer, vSerializer, null);
        kotlin.jvm.internal.r.g(kSerializer, "kSerializer");
        kotlin.jvm.internal.r.g(vSerializer, "vSerializer");
        this.f43972c = new u0(kSerializer.getDescriptor(), vSerializer.getDescriptor());
    }

    @Override // gl.e1, cl.c, cl.i, cl.b
    public el.f getDescriptor() {
        return this.f43972c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: q */
    public LinkedHashMap<K, V> a() {
        return new LinkedHashMap<>();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: r */
    public int b(LinkedHashMap<K, V> linkedHashMap) {
        kotlin.jvm.internal.r.g(linkedHashMap, "<this>");
        return linkedHashMap.size() * 2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: s */
    public void c(LinkedHashMap<K, V> linkedHashMap, int i10) {
        kotlin.jvm.internal.r.g(linkedHashMap, "<this>");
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
    public LinkedHashMap<K, V> k(Map<K, ? extends V> map) {
        LinkedHashMap<K, V> linkedHashMap;
        kotlin.jvm.internal.r.g(map, "<this>");
        if (map instanceof LinkedHashMap) {
            linkedHashMap = (LinkedHashMap) map;
        } else {
            linkedHashMap = null;
        }
        if (linkedHashMap == null) {
            return new LinkedHashMap<>(map);
        }
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: w */
    public Map<K, V> l(LinkedHashMap<K, V> linkedHashMap) {
        kotlin.jvm.internal.r.g(linkedHashMap, "<this>");
        return linkedHashMap;
    }
}
