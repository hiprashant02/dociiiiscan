package xk;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
/* compiled from: LimitedDispatcher.kt */
/* loaded from: classes5.dex */
public final class n extends sk.d0 implements sk.o0 {

    /* renamed from: h  reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f54917h = AtomicIntegerFieldUpdater.newUpdater(n.class, "runningWorkers$volatile");

    /* renamed from: c  reason: collision with root package name */
    private final sk.d0 f54918c;

    /* renamed from: d  reason: collision with root package name */
    private final int f54919d;

    /* renamed from: e  reason: collision with root package name */
    private final /* synthetic */ sk.o0 f54920e;

    /* renamed from: f  reason: collision with root package name */
    private final s<Runnable> f54921f;

    /* renamed from: g  reason: collision with root package name */
    private final Object f54922g;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* compiled from: LimitedDispatcher.kt */
    /* loaded from: classes5.dex */
    private final class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private Runnable f54923a;

        public a(Runnable runnable) {
            this.f54923a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10 = 0;
            while (true) {
                try {
                    this.f54923a.run();
                } catch (Throwable th2) {
                    sk.f0.a(bk.j.f7725a, th2);
                }
                Runnable T0 = n.this.T0();
                if (T0 == null) {
                    return;
                }
                this.f54923a = T0;
                i10++;
                if (i10 >= 16 && n.this.f54918c.B0(n.this)) {
                    n.this.f54918c.s0(n.this, this);
                    return;
                }
            }
        }
    }

    public n(sk.d0 d0Var, int i10) {
        sk.o0 o0Var;
        this.f54918c = d0Var;
        this.f54919d = i10;
        if (d0Var instanceof sk.o0) {
            o0Var = (sk.o0) d0Var;
        } else {
            o0Var = null;
        }
        this.f54920e = o0Var == null ? sk.l0.a() : o0Var;
        this.f54921f = new s<>(false);
        this.f54922g = new Object();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Runnable T0() {
        while (true) {
            Runnable e10 = this.f54921f.e();
            if (e10 == null) {
                synchronized (this.f54922g) {
                    f54917h.decrementAndGet(this);
                    if (this.f54921f.c() == 0) {
                        return null;
                    }
                    f54917h.incrementAndGet(this);
                }
            } else {
                return e10;
            }
        }
    }

    private final boolean X0() {
        synchronized (this.f54922g) {
            if (f54917h.get(this) >= this.f54919d) {
                return false;
            }
            f54917h.incrementAndGet(this);
            return true;
        }
    }

    @Override // sk.o0
    public void q(long j10, sk.m<? super xj.e0> mVar) {
        this.f54920e.q(j10, mVar);
    }

    @Override // sk.d0
    public void s0(bk.i iVar, Runnable runnable) {
        Runnable T0;
        this.f54921f.a(runnable);
        if (f54917h.get(this) < this.f54919d && X0() && (T0 = T0()) != null) {
            this.f54918c.s0(this, new a(T0));
        }
    }

    @Override // sk.d0
    public void u0(bk.i iVar, Runnable runnable) {
        Runnable T0;
        this.f54921f.a(runnable);
        if (f54917h.get(this) < this.f54919d && X0() && (T0 = T0()) != null) {
            this.f54918c.u0(this, new a(T0));
        }
    }
}
