package sk;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.KotlinNothingValueException;
import kotlinx.coroutines.CompletionHandlerException;
import sk.o1;
/* compiled from: CancellableContinuationImpl.kt */
/* loaded from: classes5.dex */
public class n<T> extends r0<T> implements m<T>, kotlin.coroutines.jvm.internal.e, n2 {

    /* renamed from: f  reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f52556f = AtomicIntegerFieldUpdater.newUpdater(n.class, "_decisionAndIndex$volatile");

    /* renamed from: g  reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f52557g = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "_state$volatile");

    /* renamed from: h  reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f52558h = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* renamed from: d  reason: collision with root package name */
    private final bk.e<T> f52559d;

    /* renamed from: e  reason: collision with root package name */
    private final bk.i f52560e;

    /* JADX WARN: Multi-variable type inference failed */
    public n(bk.e<? super T> eVar, int i10) {
        super(i10);
        this.f52559d = eVar;
        this.f52560e = eVar.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = d.f52528a;
    }

    private final v0 D() {
        o1 o1Var = (o1) getContext().c(o1.G2);
        if (o1Var == null) {
            return null;
        }
        v0 d10 = o1.a.d(o1Var, true, false, new r(this), 2, null);
        androidx.concurrent.futures.b.a(f52558h, this, null, d10);
        return d10;
    }

    private final void E(Object obj) {
        boolean z10;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f52557g;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof d) {
                if (androidx.concurrent.futures.b.a(f52557g, this, obj2, obj)) {
                    return;
                }
            } else {
                if (obj2 instanceof k) {
                    z10 = true;
                } else {
                    z10 = obj2 instanceof xk.d0;
                }
                if (z10) {
                    I(obj, obj2);
                } else {
                    boolean z11 = obj2 instanceof x;
                    if (z11) {
                        x xVar = (x) obj2;
                        if (!xVar.c()) {
                            I(obj, obj2);
                        }
                        if (obj2 instanceof q) {
                            Throwable th2 = null;
                            if (!z11) {
                                xVar = null;
                            }
                            if (xVar != null) {
                                th2 = xVar.f52604a;
                            }
                            if (obj instanceof k) {
                                i((k) obj, th2);
                                return;
                            }
                            kotlin.jvm.internal.r.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                            n((xk.d0) obj, th2);
                            return;
                        }
                        return;
                    } else if (obj2 instanceof w) {
                        w wVar = (w) obj2;
                        if (wVar.f52591b != null) {
                            I(obj, obj2);
                        }
                        if (obj instanceof xk.d0) {
                            return;
                        }
                        kotlin.jvm.internal.r.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                        k kVar = (k) obj;
                        if (wVar.c()) {
                            i(kVar, wVar.f52594e);
                            return;
                        }
                        if (androidx.concurrent.futures.b.a(f52557g, this, obj2, w.b(wVar, null, kVar, null, null, null, 29, null))) {
                            return;
                        }
                    } else if (obj instanceof xk.d0) {
                        return;
                    } else {
                        kotlin.jvm.internal.r.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                        if (androidx.concurrent.futures.b.a(f52557g, this, obj2, new w(obj2, (k) obj, null, null, null, 28, null))) {
                            return;
                        }
                    }
                }
            }
        }
    }

    private final boolean G() {
        if (s0.c(this.f52570c)) {
            bk.e<T> eVar = this.f52559d;
            kotlin.jvm.internal.r.e(eVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            if (((xk.i) eVar).p()) {
                return true;
            }
        }
        return false;
    }

    private final k H(jk.l<? super Throwable, xj.e0> lVar) {
        if (lVar instanceof k) {
            return (k) lVar;
        }
        return new l1(lVar);
    }

    private final void I(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    private final void O(Object obj, int i10, jk.l<? super Throwable, xj.e0> lVar) {
        Object obj2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f52557g;
        do {
            obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof c2) {
            } else {
                if (obj2 instanceof q) {
                    q qVar = (q) obj2;
                    if (qVar.e()) {
                        if (lVar != null) {
                            k(lVar, qVar.f52604a);
                            return;
                        }
                        return;
                    }
                }
                h(obj);
                throw new KotlinNothingValueException();
            }
        } while (!androidx.concurrent.futures.b.a(f52557g, this, obj2, Q((c2) obj2, obj, i10, lVar, null)));
        r();
        s(i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void P(n nVar, Object obj, int i10, jk.l lVar, int i11, Object obj2) {
        if (obj2 == null) {
            if ((i11 & 4) != 0) {
                lVar = null;
            }
            nVar.O(obj, i10, lVar);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
    }

    private final Object Q(c2 c2Var, Object obj, int i10, jk.l<? super Throwable, xj.e0> lVar, Object obj2) {
        k kVar;
        if (!(obj instanceof x)) {
            if (s0.b(i10) || obj2 != null) {
                if (lVar != null || (c2Var instanceof k) || obj2 != null) {
                    if (c2Var instanceof k) {
                        kVar = (k) c2Var;
                    } else {
                        kVar = null;
                    }
                    return new w(obj, kVar, lVar, obj2, null, 16, null);
                }
                return obj;
            }
            return obj;
        }
        return obj;
    }

    private final boolean R() {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f52556f;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = i10 >> 29;
            if (i11 != 0) {
                if (i11 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed".toString());
            }
        } while (!f52556f.compareAndSet(this, i10, 1073741824 + (536870911 & i10)));
        return true;
    }

    private final xk.g0 S(Object obj, Object obj2, jk.l<? super Throwable, xj.e0> lVar) {
        Object obj3;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f52557g;
        do {
            obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj3 instanceof c2) {
            } else if (!(obj3 instanceof w) || obj2 == null || ((w) obj3).f52593d != obj2) {
                return null;
            } else {
                return o.f52562a;
            }
        } while (!androidx.concurrent.futures.b.a(f52557g, this, obj3, Q((c2) obj3, obj, this.f52570c, lVar, obj2)));
        r();
        return o.f52562a;
    }

    private final boolean T() {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f52556f;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = i10 >> 29;
            if (i11 != 0) {
                if (i11 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended".toString());
            }
        } while (!f52556f.compareAndSet(this, i10, 536870912 + (536870911 & i10)));
        return true;
    }

    private final Void h(Object obj) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
    }

    private final void n(xk.d0<?> d0Var, Throwable th2) {
        boolean z10;
        int i10 = f52556f.get(this) & 536870911;
        if (i10 != 536870911) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            try {
                d0Var.r(i10, th2, getContext());
                return;
            } catch (Throwable th3) {
                bk.i context = getContext();
                f0.a(context, new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th3));
                return;
            }
        }
        throw new IllegalStateException("The index for Segment.onCancellation(..) is broken".toString());
    }

    private final boolean p(Throwable th2) {
        if (!G()) {
            return false;
        }
        bk.e<T> eVar = this.f52559d;
        kotlin.jvm.internal.r.e(eVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((xk.i) eVar).q(th2);
    }

    private final void r() {
        if (!G()) {
            q();
        }
    }

    private final void s(int i10) {
        if (R()) {
            return;
        }
        s0.a(this, i10);
    }

    private final v0 u() {
        return (v0) f52558h.get(this);
    }

    private final String x() {
        Object w10 = w();
        if (w10 instanceof c2) {
            return "Active";
        }
        if (w10 instanceof q) {
            return "Cancelled";
        }
        return "Completed";
    }

    @Override // sk.m
    public void A(Object obj) {
        s(this.f52570c);
    }

    public void C() {
        v0 D = D();
        if (D != null && F()) {
            D.g();
            f52558h.set(this, b2.f52521a);
        }
    }

    public boolean F() {
        return !(w() instanceof c2);
    }

    protected String J() {
        return "CancellableContinuation";
    }

    public final void K(Throwable th2) {
        if (p(th2)) {
            return;
        }
        o(th2);
        r();
    }

    public final void L() {
        xk.i iVar;
        Throwable s10;
        bk.e<T> eVar = this.f52559d;
        if (eVar instanceof xk.i) {
            iVar = (xk.i) eVar;
        } else {
            iVar = null;
        }
        if (iVar != null && (s10 = iVar.s(this)) != null) {
            q();
            o(s10);
        }
    }

    public final boolean M() {
        Object obj = f52557g.get(this);
        if ((obj instanceof w) && ((w) obj).f52593d != null) {
            q();
            return false;
        }
        f52556f.set(this, 536870911);
        f52557g.set(this, d.f52528a);
        return true;
    }

    public void N(T t10, jk.l<? super Throwable, xj.e0> lVar) {
        O(t10, this.f52570c, lVar);
    }

    @Override // sk.n2
    public void a(xk.d0<?> d0Var, int i10) {
        int i11;
        boolean z10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f52556f;
        do {
            i11 = atomicIntegerFieldUpdater.get(this);
            if ((i11 & 536870911) == 536870911) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once".toString());
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i11, ((i11 >> 29) << 29) + i10));
        E(d0Var);
    }

    @Override // sk.r0
    public void b(Object obj, Throwable th2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f52557g;
        while (true) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof c2)) {
                if (obj2 instanceof x) {
                    return;
                }
                if (obj2 instanceof w) {
                    w wVar = (w) obj2;
                    if (!wVar.c()) {
                        if (androidx.concurrent.futures.b.a(f52557g, this, obj2, w.b(wVar, null, null, null, null, th2, 15, null))) {
                            wVar.d(this, th2);
                            return;
                        }
                    } else {
                        throw new IllegalStateException("Must be called at most once".toString());
                    }
                } else if (androidx.concurrent.futures.b.a(f52557g, this, obj2, new w(obj2, null, null, null, th2, 14, null))) {
                    return;
                }
            } else {
                throw new IllegalStateException("Not completed".toString());
            }
        }
    }

    @Override // sk.r0
    public final bk.e<T> c() {
        return this.f52559d;
    }

    @Override // sk.r0
    public Throwable d(Object obj) {
        Throwable d10 = super.d(obj);
        if (d10 == null) {
            return null;
        }
        return d10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sk.r0
    public <T> T e(Object obj) {
        if (obj instanceof w) {
            return (T) ((w) obj).f52590a;
        }
        return obj;
    }

    @Override // sk.r0
    public Object g() {
        return w();
    }

    @Override // kotlin.coroutines.jvm.internal.e
    public kotlin.coroutines.jvm.internal.e getCallerFrame() {
        bk.e<T> eVar = this.f52559d;
        if (eVar instanceof kotlin.coroutines.jvm.internal.e) {
            return (kotlin.coroutines.jvm.internal.e) eVar;
        }
        return null;
    }

    @Override // bk.e
    public bk.i getContext() {
        return this.f52560e;
    }

    public final void i(k kVar, Throwable th2) {
        try {
            kVar.d(th2);
        } catch (Throwable th3) {
            bk.i context = getContext();
            f0.a(context, new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th3));
        }
    }

    @Override // sk.m
    public Object j(T t10, Object obj, jk.l<? super Throwable, xj.e0> lVar) {
        return S(t10, obj, lVar);
    }

    public final void k(jk.l<? super Throwable, xj.e0> lVar, Throwable th2) {
        try {
            lVar.invoke(th2);
        } catch (Throwable th3) {
            bk.i context = getContext();
            f0.a(context, new CompletionHandlerException("Exception in resume onCancellation handler for " + this, th3));
        }
    }

    @Override // sk.m
    public void l(jk.l<? super Throwable, xj.e0> lVar) {
        E(H(lVar));
    }

    @Override // sk.m
    public void m(d0 d0Var, T t10) {
        xk.i iVar;
        int i10;
        bk.e<T> eVar = this.f52559d;
        d0 d0Var2 = null;
        if (eVar instanceof xk.i) {
            iVar = (xk.i) eVar;
        } else {
            iVar = null;
        }
        if (iVar != null) {
            d0Var2 = iVar.f54899d;
        }
        if (d0Var2 == d0Var) {
            i10 = 4;
        } else {
            i10 = this.f52570c;
        }
        P(this, t10, i10, null, 4, null);
    }

    public boolean o(Throwable th2) {
        Object obj;
        boolean z10;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f52557g;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            z10 = false;
            if (!(obj instanceof c2)) {
                return false;
            }
            if ((obj instanceof k) || (obj instanceof xk.d0)) {
                z10 = true;
            }
        } while (!androidx.concurrent.futures.b.a(f52557g, this, obj, new q(this, th2, z10)));
        c2 c2Var = (c2) obj;
        if (c2Var instanceof k) {
            i((k) obj, th2);
        } else if (c2Var instanceof xk.d0) {
            n((xk.d0) obj, th2);
        }
        r();
        s(this.f52570c);
        return true;
    }

    public final void q() {
        v0 u10 = u();
        if (u10 == null) {
            return;
        }
        u10.g();
        f52558h.set(this, b2.f52521a);
    }

    @Override // bk.e
    public void resumeWith(Object obj) {
        P(this, a0.c(obj, this), this.f52570c, null, 4, null);
    }

    public Throwable t(o1 o1Var) {
        return o1Var.k();
    }

    public String toString() {
        return J() + '(' + j0.c(this.f52559d) + "){" + x() + "}@" + j0.b(this);
    }

    public final Object v() {
        o1 o1Var;
        Object f10;
        boolean G = G();
        if (T()) {
            if (u() == null) {
                D();
            }
            if (G) {
                L();
            }
            f10 = ck.c.f();
            return f10;
        }
        if (G) {
            L();
        }
        Object w10 = w();
        if (!(w10 instanceof x)) {
            if (s0.b(this.f52570c) && (o1Var = (o1) getContext().c(o1.G2)) != null && !o1Var.d()) {
                CancellationException k10 = o1Var.k();
                b(w10, k10);
                throw k10;
            }
            return e(w10);
        }
        throw ((x) w10).f52604a;
    }

    public final Object w() {
        return f52557g.get(this);
    }
}
