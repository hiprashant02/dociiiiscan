package yj;

import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Maps.kt */
/* loaded from: classes5.dex */
public class m0 extends l0 {
    public static <K, V> Map<K, V> g() {
        c0 c0Var = c0.f55362a;
        kotlin.jvm.internal.r.e(c0Var, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.emptyMap, V of kotlin.collections.MapsKt__MapsKt.emptyMap>");
        return c0Var;
    }

    public static <K, V> V h(Map<K, ? extends V> map, K k10) {
        kotlin.jvm.internal.r.g(map, "<this>");
        return (V) k0.a(map, k10);
    }

    public static <K, V> HashMap<K, V> i(xj.o<? extends K, ? extends V>... pairs) {
        kotlin.jvm.internal.r.g(pairs, "pairs");
        HashMap<K, V> hashMap = new HashMap<>(j0.d(pairs.length));
        q(hashMap, pairs);
        return hashMap;
    }

    public static <K, V> Map<K, V> j(xj.o<? extends K, ? extends V>... pairs) {
        kotlin.jvm.internal.r.g(pairs, "pairs");
        if (pairs.length > 0) {
            return w(pairs, new LinkedHashMap(j0.d(pairs.length)));
        }
        return j0.g();
    }

    public static <K, V> Map<K, V> k(xj.o<? extends K, ? extends V>... pairs) {
        kotlin.jvm.internal.r.g(pairs, "pairs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(j0.d(pairs.length));
        q(linkedHashMap, pairs);
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> Map<K, V> l(Map<K, ? extends V> map) {
        kotlin.jvm.internal.r.g(map, "<this>");
        int size = map.size();
        if (size != 0) {
            if (size == 1) {
                return l0.f(map);
            }
            return map;
        }
        return j0.g();
    }

    public static <K, V> Map<K, V> m(Map<? extends K, ? extends V> map, Map<? extends K, ? extends V> map2) {
        kotlin.jvm.internal.r.g(map, "<this>");
        kotlin.jvm.internal.r.g(map2, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    public static <K, V> Map<K, V> n(Map<? extends K, ? extends V> map, xj.o<? extends K, ? extends V> pair) {
        kotlin.jvm.internal.r.g(map, "<this>");
        kotlin.jvm.internal.r.g(pair, "pair");
        if (map.isEmpty()) {
            return j0.e(pair);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.put(pair.c(), pair.d());
        return linkedHashMap;
    }

    public static final <K, V> void o(Map<? super K, ? super V> map, Iterable<? extends xj.o<? extends K, ? extends V>> pairs) {
        kotlin.jvm.internal.r.g(map, "<this>");
        kotlin.jvm.internal.r.g(pairs, "pairs");
        for (xj.o<? extends K, ? extends V> oVar : pairs) {
            map.put((K) oVar.a(), (V) oVar.b());
        }
    }

    public static final <K, V> void p(Map<? super K, ? super V> map, qk.d<? extends xj.o<? extends K, ? extends V>> pairs) {
        kotlin.jvm.internal.r.g(map, "<this>");
        kotlin.jvm.internal.r.g(pairs, "pairs");
        for (xj.o<? extends K, ? extends V> oVar : pairs) {
            map.put((K) oVar.a(), (V) oVar.b());
        }
    }

    public static final <K, V> void q(Map<? super K, ? super V> map, xj.o<? extends K, ? extends V>[] pairs) {
        kotlin.jvm.internal.r.g(map, "<this>");
        kotlin.jvm.internal.r.g(pairs, "pairs");
        for (xj.o<? extends K, ? extends V> oVar : pairs) {
            map.put((K) oVar.a(), (V) oVar.b());
        }
    }

    public static <K, V> Map<K, V> r(Iterable<? extends xj.o<? extends K, ? extends V>> iterable) {
        Object next;
        kotlin.jvm.internal.r.g(iterable, "<this>");
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size != 0) {
                if (size != 1) {
                    return s(iterable, new LinkedHashMap(j0.d(collection.size())));
                }
                if (iterable instanceof List) {
                    next = ((List) iterable).get(0);
                } else {
                    next = collection.iterator().next();
                }
                return j0.e((xj.o) next);
            }
            return j0.g();
        }
        return l(s(iterable, new LinkedHashMap()));
    }

    public static final <K, V, M extends Map<? super K, ? super V>> M s(Iterable<? extends xj.o<? extends K, ? extends V>> iterable, M destination) {
        kotlin.jvm.internal.r.g(iterable, "<this>");
        kotlin.jvm.internal.r.g(destination, "destination");
        o(destination, iterable);
        return destination;
    }

    public static <K, V> Map<K, V> t(Map<? extends K, ? extends V> map) {
        kotlin.jvm.internal.r.g(map, "<this>");
        int size = map.size();
        if (size != 0) {
            if (size != 1) {
                return j0.x(map);
            }
            return l0.f(map);
        }
        return j0.g();
    }

    public static <K, V> Map<K, V> u(qk.d<? extends xj.o<? extends K, ? extends V>> dVar) {
        kotlin.jvm.internal.r.g(dVar, "<this>");
        return l(v(dVar, new LinkedHashMap()));
    }

    public static final <K, V, M extends Map<? super K, ? super V>> M v(qk.d<? extends xj.o<? extends K, ? extends V>> dVar, M destination) {
        kotlin.jvm.internal.r.g(dVar, "<this>");
        kotlin.jvm.internal.r.g(destination, "destination");
        p(destination, dVar);
        return destination;
    }

    public static final <K, V, M extends Map<? super K, ? super V>> M w(xj.o<? extends K, ? extends V>[] oVarArr, M destination) {
        kotlin.jvm.internal.r.g(oVarArr, "<this>");
        kotlin.jvm.internal.r.g(destination, "destination");
        q(destination, oVarArr);
        return destination;
    }

    public static <K, V> Map<K, V> x(Map<? extends K, ? extends V> map) {
        kotlin.jvm.internal.r.g(map, "<this>");
        return new LinkedHashMap(map);
    }
}
