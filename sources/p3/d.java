package p3;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import t3.j;
/* compiled from: ModelToResourceClassCache.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private final AtomicReference<j> f50010a = new AtomicReference<>();

    /* renamed from: b  reason: collision with root package name */
    private final androidx.collection.a<j, List<Class<?>>> f50011b = new androidx.collection.a<>();

    public List<Class<?>> a(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        List<Class<?>> list;
        j andSet = this.f50010a.getAndSet(null);
        if (andSet == null) {
            andSet = new j(cls, cls2, cls3);
        } else {
            andSet.a(cls, cls2, cls3);
        }
        synchronized (this.f50011b) {
            list = this.f50011b.get(andSet);
        }
        this.f50010a.set(andSet);
        return list;
    }

    public void b(Class<?> cls, Class<?> cls2, Class<?> cls3, List<Class<?>> list) {
        synchronized (this.f50011b) {
            this.f50011b.put(new j(cls, cls2, cls3), list);
        }
    }
}
