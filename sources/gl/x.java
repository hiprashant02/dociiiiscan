package gl;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import xj.p;
/* compiled from: Caching.kt */
/* loaded from: classes5.dex */
final class x<T> implements m1<T> {

    /* renamed from: a  reason: collision with root package name */
    private final jk.p<pk.c<Object>, List<? extends pk.k>, cl.c<T>> f43982a;

    /* renamed from: b  reason: collision with root package name */
    private final ConcurrentHashMap<Class<?>, l1<T>> f43983b;

    /* JADX WARN: Multi-variable type inference failed */
    public x(jk.p<? super pk.c<Object>, ? super List<? extends pk.k>, ? extends cl.c<T>> compute) {
        kotlin.jvm.internal.r.g(compute, "compute");
        this.f43982a = compute;
        this.f43983b = new ConcurrentHashMap<>();
    }

    @Override // gl.m1
    public Object a(pk.c<Object> key, List<? extends pk.k> types) {
        ConcurrentHashMap concurrentHashMap;
        Object b10;
        l1<T> putIfAbsent;
        kotlin.jvm.internal.r.g(key, "key");
        kotlin.jvm.internal.r.g(types, "types");
        ConcurrentHashMap<Class<?>, l1<T>> concurrentHashMap2 = this.f43983b;
        Class<?> a10 = ik.a.a(key);
        l1<T> l1Var = concurrentHashMap2.get(a10);
        if (l1Var == null && (putIfAbsent = concurrentHashMap2.putIfAbsent(a10, (l1Var = new l1<>()))) != null) {
            l1Var = putIfAbsent;
        }
        concurrentHashMap = ((l1) l1Var).f43913a;
        Object obj = concurrentHashMap.get(types);
        if (obj == null) {
            try {
                p.a aVar = xj.p.f54856b;
                b10 = xj.p.b(this.f43982a.invoke(key, types));
            } catch (Throwable th2) {
                p.a aVar2 = xj.p.f54856b;
                b10 = xj.p.b(xj.q.a(th2));
            }
            xj.p a11 = xj.p.a(b10);
            Object putIfAbsent2 = concurrentHashMap.putIfAbsent(types, a11);
            if (putIfAbsent2 == null) {
                obj = a11;
            } else {
                obj = putIfAbsent2;
            }
        }
        kotlin.jvm.internal.r.f(obj, "serializers.getOrPut(typ… { producer() }\n        }");
        return ((xj.p) obj).j();
    }
}
