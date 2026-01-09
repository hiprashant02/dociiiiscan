package gl;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import xj.p;
/* compiled from: Caching.kt */
/* loaded from: classes5.dex */
final class t<T> implements m1<T> {

    /* renamed from: a  reason: collision with root package name */
    private final jk.p<pk.c<Object>, List<? extends pk.k>, cl.c<T>> f43963a;

    /* renamed from: b  reason: collision with root package name */
    private final a f43964b;

    /* compiled from: Caching.kt */
    /* loaded from: classes5.dex */
    public static final class a extends ClassValue<l1<T>> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public l1<T> computeValue(Class<?> type) {
            kotlin.jvm.internal.r.g(type, "type");
            return new l1<>();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public t(jk.p<? super pk.c<Object>, ? super List<? extends pk.k>, ? extends cl.c<T>> compute) {
        kotlin.jvm.internal.r.g(compute, "compute");
        this.f43963a = compute;
        this.f43964b = b();
    }

    private final a b() {
        return new a();
    }

    @Override // gl.m1
    public Object a(pk.c<Object> key, List<? extends pk.k> types) {
        ConcurrentHashMap concurrentHashMap;
        Object b10;
        kotlin.jvm.internal.r.g(key, "key");
        kotlin.jvm.internal.r.g(types, "types");
        concurrentHashMap = ((l1) this.f43964b.get(ik.a.a(key))).f43913a;
        Object obj = concurrentHashMap.get(types);
        if (obj == null) {
            try {
                p.a aVar = xj.p.f54856b;
                b10 = xj.p.b(this.f43963a.invoke(key, types));
            } catch (Throwable th2) {
                p.a aVar2 = xj.p.f54856b;
                b10 = xj.p.b(xj.q.a(th2));
            }
            xj.p a10 = xj.p.a(b10);
            Object putIfAbsent = concurrentHashMap.putIfAbsent(types, a10);
            if (putIfAbsent == null) {
                obj = a10;
            } else {
                obj = putIfAbsent;
            }
        }
        kotlin.jvm.internal.r.f(obj, "serializers.getOrPut(typ… { producer() }\n        }");
        return ((xj.p) obj).j();
    }
}
