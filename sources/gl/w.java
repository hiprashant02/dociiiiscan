package gl;

import java.util.concurrent.ConcurrentHashMap;
/* compiled from: Caching.kt */
/* loaded from: classes5.dex */
final class w<T> implements b2<T> {

    /* renamed from: a  reason: collision with root package name */
    private final jk.l<pk.c<?>, cl.c<T>> f43976a;

    /* renamed from: b  reason: collision with root package name */
    private final ConcurrentHashMap<Class<?>, m<T>> f43977b;

    /* JADX WARN: Multi-variable type inference failed */
    public w(jk.l<? super pk.c<?>, ? extends cl.c<T>> compute) {
        kotlin.jvm.internal.r.g(compute, "compute");
        this.f43976a = compute;
        this.f43977b = new ConcurrentHashMap<>();
    }

    @Override // gl.b2
    public cl.c<T> a(pk.c<Object> key) {
        m<T> putIfAbsent;
        kotlin.jvm.internal.r.g(key, "key");
        ConcurrentHashMap<Class<?>, m<T>> concurrentHashMap = this.f43977b;
        Class<?> a10 = ik.a.a(key);
        m<T> mVar = concurrentHashMap.get(a10);
        if (mVar == null && (putIfAbsent = concurrentHashMap.putIfAbsent(a10, (mVar = new m<>(this.f43976a.invoke(key))))) != null) {
            mVar = putIfAbsent;
        }
        return mVar.f43915a;
    }
}
