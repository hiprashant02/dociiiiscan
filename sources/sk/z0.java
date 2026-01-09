package sk;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
/* compiled from: EventLoop.common.kt */
/* loaded from: classes5.dex */
public abstract class z0 extends a1 implements o0 {

    /* renamed from: f  reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f52613f = AtomicReferenceFieldUpdater.newUpdater(z0.class, Object.class, "_queue$volatile");

    /* renamed from: g  reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f52614g = AtomicReferenceFieldUpdater.newUpdater(z0.class, Object.class, "_delayed$volatile");

    /* renamed from: h  reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f52615h = AtomicIntegerFieldUpdater.newUpdater(z0.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    /* compiled from: EventLoop.common.kt */
    /* loaded from: classes5.dex */
    private final class a extends b {

        /* renamed from: c  reason: collision with root package name */
        private final m<xj.e0> f52616c;

        /* JADX WARN: Multi-variable type inference failed */
        public a(long j10, m<? super xj.e0> mVar) {
            super(j10);
            this.f52616c = mVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f52616c.m(z0.this, xj.e0.f54843a);
        }

        @Override // sk.z0.b
        public String toString() {
            return super.toString() + this.f52616c;
        }
    }

    /* compiled from: EventLoop.common.kt */
    /* loaded from: classes5.dex */
    public static abstract class b implements Runnable, Comparable<b>, v0, xk.n0 {
        private volatile Object _heap;

        /* renamed from: a  reason: collision with root package name */
        public long f52618a;

        /* renamed from: b  reason: collision with root package name */
        private int f52619b = -1;

        public b(long j10) {
            this.f52618a = j10;
        }

        @Override // xk.n0
        public xk.m0<?> b() {
            Object obj = this._heap;
            if (obj instanceof xk.m0) {
                return (xk.m0) obj;
            }
            return null;
        }

        @Override // xk.n0
        public void c(xk.m0<?> m0Var) {
            xk.g0 g0Var;
            boolean z10;
            Object obj = this._heap;
            g0Var = c1.f52526a;
            if (obj != g0Var) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                this._heap = m0Var;
                return;
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }

        @Override // xk.n0
        public void d(int i10) {
            this.f52619b = i10;
        }

        @Override // xk.n0
        public int e() {
            return this.f52619b;
        }

        @Override // java.lang.Comparable
        /* renamed from: f */
        public int compareTo(b bVar) {
            int i10 = ((this.f52618a - bVar.f52618a) > 0L ? 1 : ((this.f52618a - bVar.f52618a) == 0L ? 0 : -1));
            if (i10 > 0) {
                return 1;
            }
            if (i10 < 0) {
                return -1;
            }
            return 0;
        }

        @Override // sk.v0
        public final void g() {
            xk.g0 g0Var;
            c cVar;
            xk.g0 g0Var2;
            synchronized (this) {
                Object obj = this._heap;
                g0Var = c1.f52526a;
                if (obj == g0Var) {
                    return;
                }
                if (obj instanceof c) {
                    cVar = (c) obj;
                } else {
                    cVar = null;
                }
                if (cVar != null) {
                    cVar.h(this);
                }
                g0Var2 = c1.f52526a;
                this._heap = g0Var2;
                xj.e0 e0Var = xj.e0.f54843a;
            }
        }

        public final int h(long j10, c cVar, z0 z0Var) {
            xk.g0 g0Var;
            synchronized (this) {
                Object obj = this._heap;
                g0Var = c1.f52526a;
                if (obj == g0Var) {
                    return 2;
                }
                synchronized (cVar) {
                    b b10 = cVar.b();
                    if (z0Var.D1()) {
                        return 1;
                    }
                    if (b10 == null) {
                        cVar.f52620c = j10;
                    } else {
                        long j11 = b10.f52618a;
                        if (j11 - j10 < 0) {
                            j10 = j11;
                        }
                        if (j10 - cVar.f52620c > 0) {
                            cVar.f52620c = j10;
                        }
                    }
                    long j12 = this.f52618a;
                    long j13 = cVar.f52620c;
                    if (j12 - j13 < 0) {
                        this.f52618a = j13;
                    }
                    cVar.a(this);
                    return 0;
                }
            }
        }

        public final boolean i(long j10) {
            if (j10 - this.f52618a >= 0) {
                return true;
            }
            return false;
        }

        public String toString() {
            return "Delayed[nanos=" + this.f52618a + ']';
        }
    }

    /* compiled from: EventLoop.common.kt */
    /* loaded from: classes5.dex */
    public static final class c extends xk.m0<b> {

        /* renamed from: c  reason: collision with root package name */
        public long f52620c;

        public c(long j10) {
            this.f52620c = j10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean D1() {
        if (f52615h.get(this) != 0) {
            return true;
        }
        return false;
    }

    private final void F1() {
        b j10;
        sk.c.a();
        long nanoTime = System.nanoTime();
        while (true) {
            c cVar = (c) f52614g.get(this);
            if (cVar != null && (j10 = cVar.j()) != null) {
                t1(nanoTime, j10);
            } else {
                return;
            }
        }
    }

    private final int I1(long j10, b bVar) {
        if (D1()) {
            return 1;
        }
        c cVar = (c) f52614g.get(this);
        if (cVar == null) {
            androidx.concurrent.futures.b.a(f52614g, this, null, new c(j10));
            Object obj = f52614g.get(this);
            kotlin.jvm.internal.r.d(obj);
            cVar = (c) obj;
        }
        return bVar.h(j10, cVar, this);
    }

    private final void J1(boolean z10) {
        f52615h.set(this, z10 ? 1 : 0);
    }

    private final boolean K1(b bVar) {
        b bVar2;
        c cVar = (c) f52614g.get(this);
        if (cVar != null) {
            bVar2 = cVar.f();
        } else {
            bVar2 = null;
        }
        if (bVar2 == bVar) {
            return true;
        }
        return false;
    }

    private final void w1() {
        xk.g0 g0Var;
        xk.g0 g0Var2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f52613f;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f52613f;
                g0Var = c1.f52527b;
                if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater2, this, null, g0Var)) {
                    return;
                }
            } else if (!(obj instanceof xk.t)) {
                g0Var2 = c1.f52527b;
                if (obj == g0Var2) {
                    return;
                }
                xk.t tVar = new xk.t(8, true);
                kotlin.jvm.internal.r.e(obj, "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
                tVar.a((Runnable) obj);
                if (androidx.concurrent.futures.b.a(f52613f, this, obj, tVar)) {
                    return;
                }
            } else {
                ((xk.t) obj).d();
                return;
            }
        }
    }

    private final Runnable x1() {
        xk.g0 g0Var;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f52613f;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                return null;
            }
            if (!(obj instanceof xk.t)) {
                g0Var = c1.f52527b;
                if (obj == g0Var) {
                    return null;
                }
                if (androidx.concurrent.futures.b.a(f52613f, this, obj, null)) {
                    kotlin.jvm.internal.r.e(obj, "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
                    return (Runnable) obj;
                }
            } else {
                kotlin.jvm.internal.r.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }>{ kotlinx.coroutines.EventLoop_commonKt.Queue<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }> }");
                xk.t tVar = (xk.t) obj;
                Object m10 = tVar.m();
                if (m10 != xk.t.f54939h) {
                    return (Runnable) m10;
                }
                androidx.concurrent.futures.b.a(f52613f, this, obj, tVar.l());
            }
        }
    }

    private final boolean z1(Runnable runnable) {
        xk.g0 g0Var;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f52613f;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (D1()) {
                return false;
            }
            if (obj == null) {
                if (androidx.concurrent.futures.b.a(f52613f, this, null, runnable)) {
                    return true;
                }
            } else if (!(obj instanceof xk.t)) {
                g0Var = c1.f52527b;
                if (obj == g0Var) {
                    return false;
                }
                xk.t tVar = new xk.t(8, true);
                kotlin.jvm.internal.r.e(obj, "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
                tVar.a((Runnable) obj);
                tVar.a(runnable);
                if (androidx.concurrent.futures.b.a(f52613f, this, obj, tVar)) {
                    return true;
                }
            } else {
                kotlin.jvm.internal.r.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }>{ kotlinx.coroutines.EventLoop_commonKt.Queue<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }> }");
                xk.t tVar2 = (xk.t) obj;
                int a10 = tVar2.a(runnable);
                if (a10 == 0) {
                    return true;
                }
                if (a10 != 1) {
                    if (a10 == 2) {
                        return false;
                    }
                } else {
                    androidx.concurrent.futures.b.a(f52613f, this, obj, tVar2.l());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean E1() {
        xk.g0 g0Var;
        if (!e1()) {
            return false;
        }
        c cVar = (c) f52614g.get(this);
        if (cVar != null && !cVar.e()) {
            return false;
        }
        Object obj = f52613f.get(this);
        if (obj != null) {
            if (!(obj instanceof xk.t)) {
                g0Var = c1.f52527b;
                if (obj != g0Var) {
                    return false;
                }
            } else {
                return ((xk.t) obj).j();
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void G1() {
        f52613f.set(this, null);
        f52614g.set(this, null);
    }

    public final void H1(long j10, b bVar) {
        int I1 = I1(j10, bVar);
        if (I1 != 0) {
            if (I1 != 1) {
                if (I1 != 2) {
                    throw new IllegalStateException("unexpected result".toString());
                }
                return;
            }
            t1(j10, bVar);
        } else if (K1(bVar)) {
            u1();
        }
    }

    @Override // sk.y0
    protected long X0() {
        b f10;
        xk.g0 g0Var;
        if (super.X0() == 0) {
            return 0L;
        }
        Object obj = f52613f.get(this);
        if (obj != null) {
            if (!(obj instanceof xk.t)) {
                g0Var = c1.f52527b;
                if (obj != g0Var) {
                    return 0L;
                }
                return Long.MAX_VALUE;
            } else if (!((xk.t) obj).j()) {
                return 0L;
            }
        }
        c cVar = (c) f52614g.get(this);
        if (cVar == null || (f10 = cVar.f()) == null) {
            return Long.MAX_VALUE;
        }
        long j10 = f10.f52618a;
        sk.c.a();
        return ok.e.c(j10 - System.nanoTime(), 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0055  */
    @Override // sk.y0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long f1() {
        /*
            r9 = this;
            boolean r0 = r9.k1()
            r1 = 0
            if (r0 == 0) goto L9
            return r1
        L9:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = A1()
            java.lang.Object r0 = r0.get(r9)
            sk.z0$c r0 = (sk.z0.c) r0
            if (r0 == 0) goto L4b
            boolean r3 = r0.e()
            if (r3 != 0) goto L4b
            sk.c.a()
            long r3 = java.lang.System.nanoTime()
        L22:
            monitor-enter(r0)
            xk.n0 r5 = r0.b()     // Catch: java.lang.Throwable -> L48
            r6 = 0
            if (r5 != 0) goto L2c
            monitor-exit(r0)
            goto L43
        L2c:
            sk.z0$b r5 = (sk.z0.b) r5     // Catch: java.lang.Throwable -> L48
            boolean r7 = r5.i(r3)     // Catch: java.lang.Throwable -> L48
            r8 = 0
            if (r7 == 0) goto L3a
            boolean r5 = r9.z1(r5)     // Catch: java.lang.Throwable -> L48
            goto L3b
        L3a:
            r5 = r8
        L3b:
            if (r5 == 0) goto L42
            xk.n0 r5 = r0.i(r8)     // Catch: java.lang.Throwable -> L48
            r6 = r5
        L42:
            monitor-exit(r0)
        L43:
            sk.z0$b r6 = (sk.z0.b) r6
            if (r6 != 0) goto L22
            goto L4b
        L48:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        L4b:
            java.lang.Runnable r0 = r9.x1()
            if (r0 == 0) goto L55
            r0.run()
            return r1
        L55:
            long r0 = r9.X0()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: sk.z0.f1():long");
    }

    @Override // sk.o0
    public void q(long j10, m<? super xj.e0> mVar) {
        long c10 = c1.c(j10);
        if (c10 < 4611686018427387903L) {
            sk.c.a();
            long nanoTime = System.nanoTime();
            a aVar = new a(c10 + nanoTime, mVar);
            H1(nanoTime, aVar);
            p.a(mVar, aVar);
        }
    }

    @Override // sk.d0
    public final void s0(bk.i iVar, Runnable runnable) {
        y1(runnable);
    }

    @Override // sk.y0
    public void shutdown() {
        j2.f52543a.c();
        J1(true);
        w1();
        do {
        } while (f1() <= 0);
        F1();
    }

    public void y1(Runnable runnable) {
        if (z1(runnable)) {
            u1();
        } else {
            k0.f52545i.y1(runnable);
        }
    }
}
