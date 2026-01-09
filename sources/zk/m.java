package zk;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.f0;
/* compiled from: WorkQueue.kt */
/* loaded from: classes5.dex */
public final class m {

    /* renamed from: b  reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f56828b = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "lastScheduledTask$volatile");

    /* renamed from: c  reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f56829c = AtomicIntegerFieldUpdater.newUpdater(m.class, "producerIndex$volatile");

    /* renamed from: d  reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f56830d = AtomicIntegerFieldUpdater.newUpdater(m.class, "consumerIndex$volatile");

    /* renamed from: e  reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f56831e = AtomicIntegerFieldUpdater.newUpdater(m.class, "blockingTasksInBuffer$volatile");

    /* renamed from: a  reason: collision with root package name */
    private final AtomicReferenceArray<g> f56832a = new AtomicReferenceArray<>(128);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    private final g b(g gVar) {
        if (e() == 127) {
            return gVar;
        }
        boolean z10 = true;
        if (gVar.f56816b.b() != 1) {
            z10 = false;
        }
        if (z10) {
            f56831e.incrementAndGet(this);
        }
        int i10 = f56829c.get(this) & 127;
        while (this.f56832a.get(i10) != null) {
            Thread.yield();
        }
        this.f56832a.lazySet(i10, gVar);
        f56829c.incrementAndGet(this);
        return null;
    }

    private final void c(g gVar) {
        if (gVar != null) {
            boolean z10 = true;
            if (gVar.f56816b.b() != 1) {
                z10 = false;
            }
            if (z10) {
                f56831e.decrementAndGet(this);
            }
        }
    }

    private final int e() {
        return f56829c.get(this) - f56830d.get(this);
    }

    private final g m() {
        g andSet;
        while (true) {
            int i10 = f56830d.get(this);
            if (i10 - f56829c.get(this) == 0) {
                return null;
            }
            int i11 = i10 & 127;
            if (f56830d.compareAndSet(this, i10, i10 + 1) && (andSet = this.f56832a.getAndSet(i11, null)) != null) {
                c(andSet);
                return andSet;
            }
        }
    }

    private final boolean n(c cVar) {
        g m10 = m();
        if (m10 == null) {
            return false;
        }
        cVar.a(m10);
        return true;
    }

    private final g o(boolean z10) {
        g gVar;
        do {
            gVar = (g) f56828b.get(this);
            if (gVar != null) {
                boolean z11 = true;
                if (gVar.f56816b.b() != 1) {
                    z11 = false;
                }
                if (z11 == z10) {
                }
            }
            int i10 = f56830d.get(this);
            int i11 = f56829c.get(this);
            while (i10 != i11) {
                if (z10 && f56831e.get(this) == 0) {
                    return null;
                }
                i11--;
                g q10 = q(i11, z10);
                if (q10 != null) {
                    return q10;
                }
            }
            return null;
        } while (!androidx.concurrent.futures.b.a(f56828b, this, gVar, null));
        return gVar;
    }

    private final g p(int i10) {
        int i11 = f56830d.get(this);
        int i12 = f56829c.get(this);
        boolean z10 = true;
        if (i10 != 1) {
            z10 = false;
        }
        while (i11 != i12) {
            if (z10 && f56831e.get(this) == 0) {
                return null;
            }
            int i13 = i11 + 1;
            g q10 = q(i11, z10);
            if (q10 == null) {
                i11 = i13;
            } else {
                return q10;
            }
        }
        return null;
    }

    private final g q(int i10, boolean z10) {
        int i11 = i10 & 127;
        g gVar = this.f56832a.get(i11);
        if (gVar != null) {
            boolean z11 = true;
            if (gVar.f56816b.b() != 1) {
                z11 = false;
            }
            if (z11 == z10 && uk.h.a(this.f56832a, i11, gVar, null)) {
                if (z10) {
                    f56831e.decrementAndGet(this);
                }
                return gVar;
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [zk.g, T, java.lang.Object] */
    private final long s(int i10, f0<g> f0Var) {
        ?? r02;
        boolean z10;
        do {
            r02 = (g) f56828b.get(this);
            if (r02 == 0) {
                return -2L;
            }
            int i11 = 1;
            if (r02.f56816b.b() == 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                i11 = 2;
            }
            if ((i11 & i10) == 0) {
                return -2L;
            }
            long a10 = k.f56824f.a() - r02.f56815a;
            long j10 = k.f56820b;
            if (a10 < j10) {
                return j10 - a10;
            }
        } while (!androidx.concurrent.futures.b.a(f56828b, this, r02, null));
        f0Var.f48048a = r02;
        return -1L;
    }

    public final g a(g gVar, boolean z10) {
        if (z10) {
            return b(gVar);
        }
        g gVar2 = (g) f56828b.getAndSet(this, gVar);
        if (gVar2 == null) {
            return null;
        }
        return b(gVar2);
    }

    public final int i() {
        if (f56828b.get(this) != null) {
            return e() + 1;
        }
        return e();
    }

    public final void j(c cVar) {
        g gVar = (g) f56828b.getAndSet(this, null);
        if (gVar != null) {
            cVar.a(gVar);
        }
        do {
        } while (n(cVar));
    }

    public final g k() {
        g gVar = (g) f56828b.getAndSet(this, null);
        if (gVar == null) {
            return m();
        }
        return gVar;
    }

    public final g l() {
        return o(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long r(int i10, f0<g> f0Var) {
        T t10;
        if (i10 == 3) {
            t10 = m();
        } else {
            t10 = p(i10);
        }
        if (t10 != 0) {
            f0Var.f48048a = t10;
            return -1L;
        }
        return s(i10, f0Var);
    }
}
