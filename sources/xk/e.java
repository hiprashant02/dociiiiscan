package xk;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import xk.e;
/* compiled from: ConcurrentLinkedList.kt */
/* loaded from: classes5.dex */
public abstract class e<N extends e<N>> {

    /* renamed from: a  reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f54890a = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "_next$volatile");

    /* renamed from: b  reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f54891b = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "_prev$volatile");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    public e(N n10) {
        this._prev$volatile = n10;
    }

    private final N c() {
        N g10 = g();
        while (g10 != null && g10.j()) {
            g10 = (N) f54891b.get(g10);
        }
        return g10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [xk.e] */
    private final N d() {
        N e10 = e();
        kotlin.jvm.internal.r.d(e10);
        while (e10.j()) {
            ?? e11 = e10.e();
            if (e11 == 0) {
                return e10;
            }
            e10 = e11;
        }
        return e10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object f() {
        return f54890a.get(this);
    }

    public final void b() {
        f54891b.set(this, null);
    }

    public final N e() {
        Object f10 = f();
        if (f10 == d.a()) {
            return null;
        }
        return (N) f10;
    }

    public final N g() {
        return (N) f54891b.get(this);
    }

    public abstract boolean j();

    public final boolean k() {
        if (e() == null) {
            return true;
        }
        return false;
    }

    public final boolean l() {
        return androidx.concurrent.futures.b.a(f54890a, this, null, d.a());
    }

    public final void m() {
        Object obj;
        N n10;
        if (k()) {
            return;
        }
        while (true) {
            N c10 = c();
            N d10 = d();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f54891b;
            do {
                obj = atomicReferenceFieldUpdater.get(d10);
                if (((e) obj) == null) {
                    n10 = null;
                } else {
                    n10 = c10;
                }
            } while (!androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, d10, obj, n10));
            if (c10 != null) {
                f54890a.set(c10, d10);
            }
            if (!d10.j() || d10.k()) {
                if (c10 == null || !c10.j()) {
                    return;
                }
            }
        }
    }

    public final boolean n(N n10) {
        return androidx.concurrent.futures.b.a(f54890a, this, null, n10);
    }
}
