package hc;

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: EventBus.java */
/* loaded from: classes2.dex */
public class s implements pc.d, pc.c {

    /* renamed from: a */
    private final Map<Class<?>, ConcurrentHashMap<pc.b<Object>, Executor>> f44458a = new HashMap();

    /* renamed from: b */
    private Queue<pc.a<?>> f44459b = new ArrayDeque();

    /* renamed from: c */
    private final Executor f44460c;

    public s(Executor executor) {
        this.f44460c = executor;
    }

    private synchronized Set<Map.Entry<pc.b<Object>, Executor>> e(pc.a<?> aVar) {
        Set<Map.Entry<pc.b<Object>, Executor>> entrySet;
        ConcurrentHashMap<pc.b<Object>, Executor> concurrentHashMap = this.f44458a.get(aVar.b());
        if (concurrentHashMap == null) {
            entrySet = Collections.emptySet();
        } else {
            entrySet = concurrentHashMap.entrySet();
        }
        return entrySet;
    }

    public static /* synthetic */ void f(Map.Entry entry, pc.a aVar) {
        ((pc.b) entry.getKey()).a(aVar);
    }

    @Override // pc.d
    public synchronized <T> void a(Class<T> cls, Executor executor, pc.b<? super T> bVar) {
        z.b(cls);
        z.b(bVar);
        z.b(executor);
        if (!this.f44458a.containsKey(cls)) {
            this.f44458a.put(cls, new ConcurrentHashMap<>());
        }
        this.f44458a.get(cls).put(bVar, executor);
    }

    @Override // pc.d
    public <T> void b(Class<T> cls, pc.b<? super T> bVar) {
        a(cls, this.f44460c, bVar);
    }

    public void d() {
        Queue<pc.a<?>> queue;
        synchronized (this) {
            queue = this.f44459b;
            if (queue != null) {
                this.f44459b = null;
            } else {
                queue = null;
            }
        }
        if (queue != null) {
            for (pc.a<?> aVar : queue) {
                g(aVar);
            }
        }
    }

    public void g(pc.a<?> aVar) {
        z.b(aVar);
        synchronized (this) {
            Queue<pc.a<?>> queue = this.f44459b;
            if (queue != null) {
                queue.add(aVar);
                return;
            }
            for (Map.Entry<pc.b<Object>, Executor> entry : e(aVar)) {
                entry.getValue().execute(new r(entry, aVar));
            }
        }
    }
}
