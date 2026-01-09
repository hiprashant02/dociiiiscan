package xk;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sk.j2;
import sk.r0;
import sk.y0;
/* compiled from: DispatchedContinuation.kt */
/* loaded from: classes5.dex */
public final class i<T> extends r0<T> implements kotlin.coroutines.jvm.internal.e, bk.e<T> {

    /* renamed from: h  reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f54898h = AtomicReferenceFieldUpdater.newUpdater(i.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    /* renamed from: d  reason: collision with root package name */
    public final sk.d0 f54899d;

    /* renamed from: e  reason: collision with root package name */
    public final bk.e<T> f54900e;

    /* renamed from: f  reason: collision with root package name */
    public Object f54901f;

    /* renamed from: g  reason: collision with root package name */
    public final Object f54902g;

    /* JADX WARN: Multi-variable type inference failed */
    public i(sk.d0 d0Var, bk.e<? super T> eVar) {
        super(-1);
        this.f54899d = d0Var;
        this.f54900e = eVar;
        this.f54901f = j.a();
        this.f54902g = k0.b(getContext());
    }

    private final sk.n<?> n() {
        Object obj = f54898h.get(this);
        if (obj instanceof sk.n) {
            return (sk.n) obj;
        }
        return null;
    }

    @Override // sk.r0
    public void b(Object obj, Throwable th2) {
        if (obj instanceof sk.y) {
            ((sk.y) obj).f52608b.invoke(th2);
        }
    }

    @Override // sk.r0
    public Object g() {
        Object obj = this.f54901f;
        this.f54901f = j.a();
        return obj;
    }

    @Override // kotlin.coroutines.jvm.internal.e
    public kotlin.coroutines.jvm.internal.e getCallerFrame() {
        bk.e<T> eVar = this.f54900e;
        if (eVar instanceof kotlin.coroutines.jvm.internal.e) {
            return (kotlin.coroutines.jvm.internal.e) eVar;
        }
        return null;
    }

    @Override // bk.e
    public bk.i getContext() {
        return this.f54900e.getContext();
    }

    public final void h() {
        do {
        } while (f54898h.get(this) == j.f54905b);
    }

    public final sk.n<T> i() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f54898h;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                f54898h.set(this, j.f54905b);
                return null;
            } else if (obj instanceof sk.n) {
                if (androidx.concurrent.futures.b.a(f54898h, this, obj, j.f54905b)) {
                    return (sk.n) obj;
                }
            } else if (obj != j.f54905b && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
    }

    public final void k(bk.i iVar, T t10) {
        this.f54901f = t10;
        this.f52570c = 1;
        this.f54899d.u0(iVar, this);
    }

    public final boolean p() {
        if (f54898h.get(this) != null) {
            return true;
        }
        return false;
    }

    public final boolean q(Throwable th2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f54898h;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            g0 g0Var = j.f54905b;
            if (kotlin.jvm.internal.r.b(obj, g0Var)) {
                if (androidx.concurrent.futures.b.a(f54898h, this, g0Var, th2)) {
                    return true;
                }
            } else if (obj instanceof Throwable) {
                return true;
            } else {
                if (androidx.concurrent.futures.b.a(f54898h, this, obj, null)) {
                    return false;
                }
            }
        }
    }

    public final void r() {
        h();
        sk.n<?> n10 = n();
        if (n10 != null) {
            n10.q();
        }
    }

    @Override // bk.e
    public void resumeWith(Object obj) {
        bk.i context = this.f54900e.getContext();
        Object d10 = sk.a0.d(obj, null, 1, null);
        if (this.f54899d.B0(context)) {
            this.f54901f = d10;
            this.f52570c = 0;
            this.f54899d.s0(context, this);
            return;
        }
        y0 b10 = j2.f52543a.b();
        if (b10.b1()) {
            this.f54901f = d10;
            this.f52570c = 0;
            b10.T0(this);
            return;
        }
        b10.Z0(true);
        try {
            bk.i context2 = getContext();
            Object c10 = k0.c(context2, this.f54902g);
            this.f54900e.resumeWith(obj);
            xj.e0 e0Var = xj.e0.f54843a;
            k0.a(context2, c10);
            do {
            } while (b10.k1());
        } finally {
            try {
            } finally {
            }
        }
    }

    public final Throwable s(sk.m<?> mVar) {
        g0 g0Var;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f54898h;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            g0Var = j.f54905b;
            if (obj != g0Var) {
                if (obj instanceof Throwable) {
                    if (androidx.concurrent.futures.b.a(f54898h, this, obj, null)) {
                        return (Throwable) obj;
                    }
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        } while (!androidx.concurrent.futures.b.a(f54898h, this, g0Var, mVar));
        return null;
    }

    public String toString() {
        return "DispatchedContinuation[" + this.f54899d + ", " + sk.j0.c(this.f54900e) + ']';
    }

    @Override // sk.r0
    public bk.e<T> c() {
        return this;
    }
}
