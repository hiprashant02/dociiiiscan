package xk;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
/* compiled from: Atomic.kt */
/* loaded from: classes5.dex */
public abstract class b<T> extends z {

    /* renamed from: a  reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f54884a = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "_consensus$volatile");
    private volatile /* synthetic */ Object _consensus$volatile = a.f54882a;

    private final Object c(Object obj) {
        Object obj2 = f54884a.get(this);
        Object obj3 = a.f54882a;
        if (obj2 != obj3) {
            return obj2;
        }
        if (androidx.concurrent.futures.b.a(f54884a, this, obj3, obj)) {
            return obj;
        }
        return f54884a.get(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xk.z
    public final Object a(Object obj) {
        Object obj2 = f54884a.get(this);
        if (obj2 == a.f54882a) {
            obj2 = c(e(obj));
        }
        b(obj, obj2);
        return obj2;
    }

    public abstract void b(T t10, Object obj);

    public abstract Object e(T t10);
}
