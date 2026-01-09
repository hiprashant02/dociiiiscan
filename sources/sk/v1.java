package sk;

import bk.i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.CompletionHandlerException;
import kotlinx.coroutines.JobCancellationException;
import kotlinx.coroutines.TimeoutCancellationException;
import sk.o1;
import xk.r;
/* compiled from: JobSupport.kt */
/* loaded from: classes5.dex */
public class v1 implements o1, u, d2 {

    /* renamed from: a  reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f52578a = AtomicReferenceFieldUpdater.newUpdater(v1.class, Object.class, "_state$volatile");

    /* renamed from: b  reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f52579b = AtomicReferenceFieldUpdater.newUpdater(v1.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: JobSupport.kt */
    /* loaded from: classes5.dex */
    public static final class a extends u1 {

        /* renamed from: e  reason: collision with root package name */
        private final v1 f52580e;

        /* renamed from: f  reason: collision with root package name */
        private final b f52581f;

        /* renamed from: g  reason: collision with root package name */
        private final t f52582g;

        /* renamed from: h  reason: collision with root package name */
        private final Object f52583h;

        public a(v1 v1Var, b bVar, t tVar, Object obj) {
            this.f52580e = v1Var;
            this.f52581f = bVar;
            this.f52582g = tVar;
            this.f52583h = obj;
        }

        @Override // jk.l
        public /* bridge */ /* synthetic */ xj.e0 invoke(Throwable th2) {
            y(th2);
            return xj.e0.f54843a;
        }

        @Override // sk.z
        public void y(Throwable th2) {
            this.f52580e.O(this.f52581f, this.f52582g, this.f52583h);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: JobSupport.kt */
    /* loaded from: classes5.dex */
    public static final class b implements j1 {

        /* renamed from: b  reason: collision with root package name */
        private static final /* synthetic */ AtomicIntegerFieldUpdater f52584b = AtomicIntegerFieldUpdater.newUpdater(b.class, "_isCompleting$volatile");

        /* renamed from: c  reason: collision with root package name */
        private static final /* synthetic */ AtomicReferenceFieldUpdater f52585c = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "_rootCause$volatile");

        /* renamed from: d  reason: collision with root package name */
        private static final /* synthetic */ AtomicReferenceFieldUpdater f52586d = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "_exceptionsHolder$volatile");
        private volatile /* synthetic */ Object _exceptionsHolder$volatile;
        private volatile /* synthetic */ int _isCompleting$volatile;
        private volatile /* synthetic */ Object _rootCause$volatile;

        /* renamed from: a  reason: collision with root package name */
        private final a2 f52587a;

        public b(a2 a2Var, boolean z10, Throwable th2) {
            this.f52587a = a2Var;
            this._isCompleting$volatile = z10 ? 1 : 0;
            this._rootCause$volatile = th2;
        }

        private final ArrayList<Throwable> b() {
            return new ArrayList<>(4);
        }

        private final Object c() {
            return f52586d.get(this);
        }

        private final void o(Object obj) {
            f52586d.set(this, obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void a(Throwable th2) {
            Throwable f10 = f();
            if (f10 == null) {
                p(th2);
            } else if (th2 == f10) {
            } else {
                Object c10 = c();
                if (c10 == null) {
                    o(th2);
                } else if (c10 instanceof Throwable) {
                    if (th2 == c10) {
                        return;
                    }
                    ArrayList<Throwable> b10 = b();
                    b10.add(c10);
                    b10.add(th2);
                    o(b10);
                } else if (c10 instanceof ArrayList) {
                    ((ArrayList) c10).add(th2);
                } else {
                    throw new IllegalStateException(("State is " + c10).toString());
                }
            }
        }

        @Override // sk.j1
        public boolean d() {
            if (f() == null) {
                return true;
            }
            return false;
        }

        @Override // sk.j1
        public a2 e() {
            return this.f52587a;
        }

        public final Throwable f() {
            return (Throwable) f52585c.get(this);
        }

        public final boolean j() {
            if (f() != null) {
                return true;
            }
            return false;
        }

        public final boolean k() {
            if (f52584b.get(this) != 0) {
                return true;
            }
            return false;
        }

        public final boolean l() {
            xk.g0 g0Var;
            Object c10 = c();
            g0Var = w1.f52600e;
            if (c10 == g0Var) {
                return true;
            }
            return false;
        }

        public final List<Throwable> m(Throwable th2) {
            ArrayList<Throwable> arrayList;
            xk.g0 g0Var;
            Object c10 = c();
            if (c10 == null) {
                arrayList = b();
            } else if (c10 instanceof Throwable) {
                ArrayList<Throwable> b10 = b();
                b10.add(c10);
                arrayList = b10;
            } else if (c10 instanceof ArrayList) {
                arrayList = (ArrayList) c10;
            } else {
                throw new IllegalStateException(("State is " + c10).toString());
            }
            Throwable f10 = f();
            if (f10 != null) {
                arrayList.add(0, f10);
            }
            if (th2 != null && !kotlin.jvm.internal.r.b(th2, f10)) {
                arrayList.add(th2);
            }
            g0Var = w1.f52600e;
            o(g0Var);
            return arrayList;
        }

        public final void n(boolean z10) {
            f52584b.set(this, z10 ? 1 : 0);
        }

        public final void p(Throwable th2) {
            f52585c.set(this, th2);
        }

        public String toString() {
            return "Finishing[cancelling=" + j() + ", completing=" + k() + ", rootCause=" + f() + ", exceptions=" + c() + ", list=" + e() + ']';
        }
    }

    /* compiled from: LockFreeLinkedList.kt */
    /* loaded from: classes5.dex */
    public static final class c extends r.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ v1 f52588d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ Object f52589e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(xk.r rVar, v1 v1Var, Object obj) {
            super(rVar);
            this.f52588d = v1Var;
            this.f52589e = obj;
        }

        @Override // xk.b
        /* renamed from: g */
        public Object e(xk.r rVar) {
            boolean z10;
            if (this.f52588d.b0() == this.f52589e) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return null;
            }
            return xk.q.a();
        }
    }

    public v1(boolean z10) {
        this._state$volatile = z10 ? w1.f52602g : w1.f52601f;
    }

    private final int C0(Object obj) {
        x0 x0Var;
        if (obj instanceof x0) {
            if (!((x0) obj).d()) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f52578a;
                x0Var = w1.f52602g;
                if (!androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, obj, x0Var)) {
                    return -1;
                }
                x0();
                return 1;
            }
            return 0;
        } else if (!(obj instanceof i1)) {
            return 0;
        } else {
            if (!androidx.concurrent.futures.b.a(f52578a, this, obj, ((i1) obj).e())) {
                return -1;
            }
            x0();
            return 1;
        }
    }

    private final boolean D(Object obj, a2 a2Var, u1 u1Var) {
        int x10;
        c cVar = new c(u1Var, this, obj);
        do {
            x10 = a2Var.p().x(u1Var, a2Var, cVar);
            if (x10 == 1) {
                return true;
            }
        } while (x10 != 2);
        return false;
    }

    private final String D0(Object obj) {
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (bVar.j()) {
                return "Cancelling";
            }
            if (!bVar.k()) {
                return "Active";
            }
            return "Completing";
        } else if (obj instanceof j1) {
            if (((j1) obj).d()) {
                return "Active";
            }
            return "New";
        } else if (obj instanceof x) {
            return "Cancelled";
        } else {
            return "Completed";
        }
    }

    private final void E(Throwable th2, List<? extends Throwable> list) {
        if (list.size() <= 1) {
            return;
        }
        Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap(list.size()));
        for (Throwable th3 : list) {
            if (th3 != th2 && th3 != th2 && !(th3 instanceof CancellationException) && newSetFromMap.add(th3)) {
                xj.f.a(th2, th3);
            }
        }
    }

    public static /* synthetic */ CancellationException F0(v1 v1Var, Throwable th2, String str, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 1) != 0) {
                str = null;
            }
            return v1Var.E0(th2, str);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
    }

    private final boolean H0(j1 j1Var, Object obj) {
        if (!androidx.concurrent.futures.b.a(f52578a, this, j1Var, w1.g(obj))) {
            return false;
        }
        v0(null);
        w0(obj);
        N(j1Var, obj);
        return true;
    }

    private final boolean I0(j1 j1Var, Throwable th2) {
        a2 Y = Y(j1Var);
        if (Y == null) {
            return false;
        }
        if (!androidx.concurrent.futures.b.a(f52578a, this, j1Var, new b(Y, false, th2))) {
            return false;
        }
        t0(Y, th2);
        return true;
    }

    private final Object J(Object obj) {
        xk.g0 g0Var;
        Object J0;
        xk.g0 g0Var2;
        do {
            Object b02 = b0();
            if (!(b02 instanceof j1) || ((b02 instanceof b) && ((b) b02).k())) {
                g0Var = w1.f52596a;
                return g0Var;
            }
            J0 = J0(b02, new x(P(obj), false, 2, null));
            g0Var2 = w1.f52598c;
        } while (J0 == g0Var2);
        return J0;
    }

    private final Object J0(Object obj, Object obj2) {
        xk.g0 g0Var;
        xk.g0 g0Var2;
        if (!(obj instanceof j1)) {
            g0Var2 = w1.f52596a;
            return g0Var2;
        } else if (((obj instanceof x0) || (obj instanceof u1)) && !(obj instanceof t) && !(obj2 instanceof x)) {
            if (!H0((j1) obj, obj2)) {
                g0Var = w1.f52598c;
                return g0Var;
            }
            return obj2;
        } else {
            return K0((j1) obj, obj2);
        }
    }

    private final boolean K(Throwable th2) {
        if (l0()) {
            return true;
        }
        boolean z10 = th2 instanceof CancellationException;
        s Z = Z();
        if (Z != null && Z != b2.f52521a) {
            if (Z.a(th2) || z10) {
                return true;
            }
            return false;
        }
        return z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Throwable, T] */
    /* JADX WARN: Type inference failed for: r2v2 */
    private final Object K0(j1 j1Var, Object obj) {
        b bVar;
        x xVar;
        xk.g0 g0Var;
        xk.g0 g0Var2;
        xk.g0 g0Var3;
        a2 Y = Y(j1Var);
        if (Y == null) {
            g0Var3 = w1.f52598c;
            return g0Var3;
        }
        ?? r22 = 0;
        if (j1Var instanceof b) {
            bVar = (b) j1Var;
        } else {
            bVar = null;
        }
        boolean z10 = false;
        if (bVar == null) {
            bVar = new b(Y, false, null);
        }
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        synchronized (bVar) {
            if (bVar.k()) {
                g0Var2 = w1.f52596a;
                return g0Var2;
            }
            bVar.n(true);
            if (bVar != j1Var && !androidx.concurrent.futures.b.a(f52578a, this, j1Var, bVar)) {
                g0Var = w1.f52598c;
                return g0Var;
            }
            boolean j10 = bVar.j();
            if (obj instanceof x) {
                xVar = (x) obj;
            } else {
                xVar = null;
            }
            if (xVar != null) {
                bVar.a(xVar.f52604a);
            }
            Throwable f10 = bVar.f();
            if (!j10) {
                z10 = true;
            }
            if (Boolean.valueOf(z10).booleanValue()) {
                r22 = f10;
            }
            f0Var.f48048a = r22;
            xj.e0 e0Var = xj.e0.f54843a;
            if (r22 != 0) {
                t0(Y, r22);
            }
            t R = R(j1Var);
            if (R != null && L0(bVar, R, obj)) {
                return w1.f52597b;
            }
            return Q(bVar, obj);
        }
    }

    private final boolean L0(b bVar, t tVar, Object obj) {
        while (o1.a.d(tVar.f52571e, false, false, new a(this, bVar, tVar, obj), 1, null) == b2.f52521a) {
            tVar = s0(tVar);
            if (tVar == null) {
                return false;
            }
        }
        return true;
    }

    private final void N(j1 j1Var, Object obj) {
        x xVar;
        s Z = Z();
        if (Z != null) {
            Z.g();
            B0(b2.f52521a);
        }
        Throwable th2 = null;
        if (obj instanceof x) {
            xVar = (x) obj;
        } else {
            xVar = null;
        }
        if (xVar != null) {
            th2 = xVar.f52604a;
        }
        if (j1Var instanceof u1) {
            try {
                ((u1) j1Var).y(th2);
                return;
            } catch (Throwable th3) {
                g0(new CompletionHandlerException("Exception in completion handler " + j1Var + " for " + this, th3));
                return;
            }
        }
        a2 e10 = j1Var.e();
        if (e10 != null) {
            u0(e10, th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O(b bVar, t tVar, Object obj) {
        t s02 = s0(tVar);
        if (s02 != null && L0(bVar, s02, obj)) {
            return;
        }
        F(Q(bVar, obj));
    }

    private final Throwable P(Object obj) {
        boolean z10;
        if (obj == null) {
            z10 = true;
        } else {
            z10 = obj instanceof Throwable;
        }
        if (z10) {
            Throwable th2 = (Throwable) obj;
            if (th2 == null) {
                return new JobCancellationException(L(), null, this);
            }
            return th2;
        }
        kotlin.jvm.internal.r.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        return ((d2) obj).u();
    }

    private final Object Q(b bVar, Object obj) {
        x xVar;
        Throwable th2;
        boolean j10;
        Throwable U;
        if (obj instanceof x) {
            xVar = (x) obj;
        } else {
            xVar = null;
        }
        if (xVar != null) {
            th2 = xVar.f52604a;
        } else {
            th2 = null;
        }
        synchronized (bVar) {
            j10 = bVar.j();
            List<Throwable> m10 = bVar.m(th2);
            U = U(bVar, m10);
            if (U != null) {
                E(U, m10);
            }
        }
        boolean z10 = false;
        if (U != null && U != th2) {
            obj = new x(U, false, 2, null);
        }
        if (U != null) {
            if ((K(U) || f0(U)) ? true : true) {
                kotlin.jvm.internal.r.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
                ((x) obj).c();
            }
        }
        if (!j10) {
            v0(U);
        }
        w0(obj);
        androidx.concurrent.futures.b.a(f52578a, this, bVar, w1.g(obj));
        N(bVar, obj);
        return obj;
    }

    private final t R(j1 j1Var) {
        t tVar;
        if (j1Var instanceof t) {
            tVar = (t) j1Var;
        } else {
            tVar = null;
        }
        if (tVar == null) {
            a2 e10 = j1Var.e();
            if (e10 == null) {
                return null;
            }
            return s0(e10);
        }
        return tVar;
    }

    private final Throwable T(Object obj) {
        x xVar;
        if (obj instanceof x) {
            xVar = (x) obj;
        } else {
            xVar = null;
        }
        if (xVar == null) {
            return null;
        }
        return xVar.f52604a;
    }

    private final Throwable U(b bVar, List<? extends Throwable> list) {
        Object obj;
        boolean z10;
        Object obj2 = null;
        if (list.isEmpty()) {
            if (!bVar.j()) {
                return null;
            }
            return new JobCancellationException(L(), null, this);
        }
        List<? extends Throwable> list2 = list;
        Iterator<T> it2 = list2.iterator();
        while (true) {
            if (it2.hasNext()) {
                obj = it2.next();
                if (!(((Throwable) obj) instanceof CancellationException)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        Throwable th2 = (Throwable) obj;
        if (th2 != null) {
            return th2;
        }
        Throwable th3 = list.get(0);
        if (th3 instanceof TimeoutCancellationException) {
            Iterator<T> it3 = list2.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                Object next = it3.next();
                Throwable th4 = (Throwable) next;
                if (th4 != th3 && (th4 instanceof TimeoutCancellationException)) {
                    z10 = true;
                    continue;
                } else {
                    z10 = false;
                    continue;
                }
                if (z10) {
                    obj2 = next;
                    break;
                }
            }
            Throwable th5 = (Throwable) obj2;
            if (th5 != null) {
                return th5;
            }
        }
        return th3;
    }

    private final a2 Y(j1 j1Var) {
        a2 e10 = j1Var.e();
        if (e10 == null) {
            if (j1Var instanceof x0) {
                return new a2();
            }
            if (j1Var instanceof u1) {
                z0((u1) j1Var);
                return null;
            }
            throw new IllegalStateException(("State should have list: " + j1Var).toString());
        }
        return e10;
    }

    private final Object m0(Object obj) {
        xk.g0 g0Var;
        xk.g0 g0Var2;
        xk.g0 g0Var3;
        xk.g0 g0Var4;
        xk.g0 g0Var5;
        xk.g0 g0Var6;
        Throwable th2 = null;
        Throwable th3 = null;
        while (true) {
            Object b02 = b0();
            if (b02 instanceof b) {
                synchronized (b02) {
                    if (((b) b02).l()) {
                        g0Var2 = w1.f52599d;
                        return g0Var2;
                    }
                    boolean j10 = ((b) b02).j();
                    if (obj != null || !j10) {
                        if (th3 == null) {
                            th3 = P(obj);
                        }
                        ((b) b02).a(th3);
                    }
                    Throwable f10 = ((b) b02).f();
                    if (!j10) {
                        th2 = f10;
                    }
                    if (th2 != null) {
                        t0(((b) b02).e(), th2);
                    }
                    g0Var = w1.f52596a;
                    return g0Var;
                }
            } else if (!(b02 instanceof j1)) {
                g0Var3 = w1.f52599d;
                return g0Var3;
            } else {
                if (th3 == null) {
                    th3 = P(obj);
                }
                j1 j1Var = (j1) b02;
                if (j1Var.d()) {
                    if (I0(j1Var, th3)) {
                        g0Var4 = w1.f52596a;
                        return g0Var4;
                    }
                } else {
                    Object J0 = J0(b02, new x(th3, false, 2, null));
                    g0Var5 = w1.f52596a;
                    if (J0 != g0Var5) {
                        g0Var6 = w1.f52598c;
                        if (J0 != g0Var6) {
                            return J0;
                        }
                    } else {
                        throw new IllegalStateException(("Cannot happen in " + b02).toString());
                    }
                }
            }
        }
    }

    private final u1 p0(jk.l<? super Throwable, xj.e0> lVar, boolean z10) {
        u1 u1Var = null;
        if (z10) {
            if (lVar instanceof p1) {
                u1Var = (p1) lVar;
            }
            if (u1Var == null) {
                u1Var = new m1(lVar);
            }
        } else {
            if (lVar instanceof u1) {
                u1Var = (u1) lVar;
            }
            if (u1Var == null) {
                u1Var = new n1(lVar);
            }
        }
        u1Var.A(this);
        return u1Var;
    }

    private final t s0(xk.r rVar) {
        while (rVar.t()) {
            rVar = rVar.p();
        }
        while (true) {
            rVar = rVar.o();
            if (!rVar.t()) {
                if (rVar instanceof t) {
                    return (t) rVar;
                }
                if (rVar instanceof a2) {
                    return null;
                }
            }
        }
    }

    private final void t0(a2 a2Var, Throwable th2) {
        v0(th2);
        Object n10 = a2Var.n();
        kotlin.jvm.internal.r.e(n10, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        CompletionHandlerException completionHandlerException = null;
        for (xk.r rVar = (xk.r) n10; !kotlin.jvm.internal.r.b(rVar, a2Var); rVar = rVar.o()) {
            if (rVar instanceof p1) {
                u1 u1Var = (u1) rVar;
                try {
                    u1Var.y(th2);
                } catch (Throwable th3) {
                    if (completionHandlerException != null) {
                        xj.f.a(completionHandlerException, th3);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + u1Var + " for " + this, th3);
                        xj.e0 e0Var = xj.e0.f54843a;
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            g0(completionHandlerException);
        }
        K(th2);
    }

    private final void u0(a2 a2Var, Throwable th2) {
        Object n10 = a2Var.n();
        kotlin.jvm.internal.r.e(n10, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        CompletionHandlerException completionHandlerException = null;
        for (xk.r rVar = (xk.r) n10; !kotlin.jvm.internal.r.b(rVar, a2Var); rVar = rVar.o()) {
            if (rVar instanceof u1) {
                u1 u1Var = (u1) rVar;
                try {
                    u1Var.y(th2);
                } catch (Throwable th3) {
                    if (completionHandlerException != null) {
                        xj.f.a(completionHandlerException, th3);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + u1Var + " for " + this, th3);
                        xj.e0 e0Var = xj.e0.f54843a;
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            g0(completionHandlerException);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [sk.i1] */
    private final void y0(x0 x0Var) {
        a2 a2Var = new a2();
        if (!x0Var.d()) {
            a2Var = new i1(a2Var);
        }
        androidx.concurrent.futures.b.a(f52578a, this, x0Var, a2Var);
    }

    private final void z0(u1 u1Var) {
        u1Var.j(new a2());
        androidx.concurrent.futures.b.a(f52578a, this, u1Var, u1Var.o());
    }

    public final void A0(u1 u1Var) {
        Object b02;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        x0 x0Var;
        do {
            b02 = b0();
            if (b02 instanceof u1) {
                if (b02 == u1Var) {
                    atomicReferenceFieldUpdater = f52578a;
                    x0Var = w1.f52602g;
                } else {
                    return;
                }
            } else if ((b02 instanceof j1) && ((j1) b02).e() != null) {
                u1Var.u();
                return;
            } else {
                return;
            }
        } while (!androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, b02, x0Var));
    }

    public final void B0(s sVar) {
        f52579b.set(this, sVar);
    }

    protected final CancellationException E0(Throwable th2, String str) {
        CancellationException cancellationException;
        if (th2 instanceof CancellationException) {
            cancellationException = (CancellationException) th2;
        } else {
            cancellationException = null;
        }
        if (cancellationException == null) {
            if (str == null) {
                str = L();
            }
            cancellationException = new JobCancellationException(str, th2, this);
        }
        return cancellationException;
    }

    public final boolean G(Throwable th2) {
        return H(th2);
    }

    public final String G0() {
        return r0() + '{' + D0(b0()) + '}';
    }

    public final boolean H(Object obj) {
        Object obj2;
        xk.g0 g0Var;
        xk.g0 g0Var2;
        xk.g0 g0Var3;
        obj2 = w1.f52596a;
        if (!X() || (obj2 = J(obj)) != w1.f52597b) {
            g0Var = w1.f52596a;
            if (obj2 == g0Var) {
                obj2 = m0(obj);
            }
            g0Var2 = w1.f52596a;
            if (obj2 != g0Var2 && obj2 != w1.f52597b) {
                g0Var3 = w1.f52599d;
                if (obj2 == g0Var3) {
                    return false;
                }
                F(obj2);
                return true;
            }
            return true;
        }
        return true;
    }

    public void I(Throwable th2) {
        H(th2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String L() {
        return "Job was cancelled";
    }

    public boolean M(Throwable th2) {
        if (th2 instanceof CancellationException) {
            return true;
        }
        if (H(th2) && W()) {
            return true;
        }
        return false;
    }

    public final Object S() {
        Object b02 = b0();
        if (!(b02 instanceof j1)) {
            if (!(b02 instanceof x)) {
                return w1.h(b02);
            }
            throw ((x) b02).f52604a;
        }
        throw new IllegalStateException("This job has not completed yet".toString());
    }

    public boolean W() {
        return true;
    }

    public boolean X() {
        return false;
    }

    public final s Z() {
        return (s) f52579b.get(this);
    }

    @Override // bk.i
    public bk.i a0(bk.i iVar) {
        return o1.a.f(this, iVar);
    }

    @Override // sk.o1
    public void b(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(L(), null, this);
        }
        I(cancellationException);
    }

    public final Object b0() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f52578a;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof xk.z)) {
                return obj;
            }
            ((xk.z) obj).a(this);
        }
    }

    @Override // bk.i.b, bk.i
    public <E extends i.b> E c(i.c<E> cVar) {
        return (E) o1.a.c(this, cVar);
    }

    @Override // sk.o1
    public final v0 c0(jk.l<? super Throwable, xj.e0> lVar) {
        return w(false, true, lVar);
    }

    @Override // sk.o1
    public boolean d() {
        Object b02 = b0();
        if ((b02 instanceof j1) && ((j1) b02).d()) {
            return true;
        }
        return false;
    }

    protected boolean f0(Throwable th2) {
        return false;
    }

    @Override // bk.i.b
    public final i.c<?> getKey() {
        return o1.G2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void h0(o1 o1Var) {
        if (o1Var == null) {
            B0(b2.f52521a);
            return;
        }
        o1Var.start();
        s q02 = o1Var.q0(this);
        B0(q02);
        if (k0()) {
            q02.g();
            B0(b2.f52521a);
        }
    }

    public final boolean j0() {
        Object b02 = b0();
        if (!(b02 instanceof x) && (!(b02 instanceof b) || !((b) b02).j())) {
            return false;
        }
        return true;
    }

    @Override // sk.o1
    public final CancellationException k() {
        Object b02 = b0();
        if (b02 instanceof b) {
            Throwable f10 = ((b) b02).f();
            if (f10 != null) {
                CancellationException E0 = E0(f10, j0.a(this) + " is cancelling");
                if (E0 != null) {
                    return E0;
                }
            }
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        } else if (!(b02 instanceof j1)) {
            if (b02 instanceof x) {
                return F0(this, ((x) b02).f52604a, null, 1, null);
            }
            return new JobCancellationException(j0.a(this) + " has completed normally", null, this);
        } else {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
    }

    public final boolean k0() {
        return !(b0() instanceof j1);
    }

    protected boolean l0() {
        return false;
    }

    public final Object n0(Object obj) {
        Object J0;
        xk.g0 g0Var;
        xk.g0 g0Var2;
        do {
            J0 = J0(b0(), obj);
            g0Var = w1.f52596a;
            if (J0 != g0Var) {
                g0Var2 = w1.f52598c;
            } else {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + obj, T(obj));
            }
        } while (J0 == g0Var2);
        return J0;
    }

    @Override // bk.i
    public bk.i o0(i.c<?> cVar) {
        return o1.a.e(this, cVar);
    }

    @Override // sk.o1
    public final s q0(u uVar) {
        v0 d10 = o1.a.d(this, true, false, new t(uVar), 2, null);
        kotlin.jvm.internal.r.e(d10, "null cannot be cast to non-null type kotlinx.coroutines.ChildHandle");
        return (s) d10;
    }

    public String r0() {
        return j0.a(this);
    }

    @Override // sk.o1
    public final boolean start() {
        int C0;
        do {
            C0 = C0(b0());
            if (C0 == 0) {
                return false;
            }
        } while (C0 != 1);
        return true;
    }

    @Override // bk.i
    public <R> R t(R r10, jk.p<? super R, ? super i.b, ? extends R> pVar) {
        return (R) o1.a.b(this, r10, pVar);
    }

    public String toString() {
        return G0() + '@' + j0.b(this);
    }

    @Override // sk.d2
    public CancellationException u() {
        Throwable th2;
        Object b02 = b0();
        CancellationException cancellationException = null;
        if (b02 instanceof b) {
            th2 = ((b) b02).f();
        } else if (b02 instanceof x) {
            th2 = ((x) b02).f52604a;
        } else if (!(b02 instanceof j1)) {
            th2 = null;
        } else {
            throw new IllegalStateException(("Cannot be cancelling child in this state: " + b02).toString());
        }
        if (th2 instanceof CancellationException) {
            cancellationException = th2;
        }
        if (cancellationException == null) {
            return new JobCancellationException("Parent job is " + D0(b02), th2, this);
        }
        return cancellationException;
    }

    @Override // sk.o1
    public final v0 w(boolean z10, boolean z11, jk.l<? super Throwable, xj.e0> lVar) {
        x xVar;
        u1 p02 = p0(lVar, z10);
        while (true) {
            Object b02 = b0();
            if (b02 instanceof x0) {
                x0 x0Var = (x0) b02;
                if (x0Var.d()) {
                    if (androidx.concurrent.futures.b.a(f52578a, this, b02, p02)) {
                        return p02;
                    }
                } else {
                    y0(x0Var);
                }
            } else {
                Throwable th2 = null;
                if (b02 instanceof j1) {
                    a2 e10 = ((j1) b02).e();
                    if (e10 == null) {
                        kotlin.jvm.internal.r.e(b02, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                        z0((u1) b02);
                    } else {
                        v0 v0Var = b2.f52521a;
                        if (z10 && (b02 instanceof b)) {
                            synchronized (b02) {
                                th2 = ((b) b02).f();
                                if (th2 == null || ((lVar instanceof t) && !((b) b02).k())) {
                                    if (D(b02, e10, p02)) {
                                        if (th2 == null) {
                                            return p02;
                                        }
                                        v0Var = p02;
                                    }
                                }
                                xj.e0 e0Var = xj.e0.f54843a;
                            }
                        }
                        if (th2 != null) {
                            if (z11) {
                                lVar.invoke(th2);
                            }
                            return v0Var;
                        } else if (D(b02, e10, p02)) {
                            return p02;
                        }
                    }
                } else {
                    if (z11) {
                        if (b02 instanceof x) {
                            xVar = (x) b02;
                        } else {
                            xVar = null;
                        }
                        if (xVar != null) {
                            th2 = xVar.f52604a;
                        }
                        lVar.invoke(th2);
                    }
                    return b2.f52521a;
                }
            }
        }
    }

    @Override // sk.u
    public final void x(d2 d2Var) {
        H(d2Var);
    }

    protected void x0() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void F(Object obj) {
    }

    public void g0(Throwable th2) {
        throw th2;
    }

    protected void v0(Throwable th2) {
    }

    protected void w0(Object obj) {
    }
}
