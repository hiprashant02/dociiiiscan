package sk;

import java.util.concurrent.CancellationException;
import xj.p;
/* compiled from: DispatchedTask.kt */
/* loaded from: classes5.dex */
public abstract class r0<T> extends zk.g {

    /* renamed from: c  reason: collision with root package name */
    public int f52570c;

    public r0(int i10) {
        this.f52570c = i10;
    }

    public abstract bk.e<T> c();

    public Throwable d(Object obj) {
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

    public final void f(Throwable th2, Throwable th3) {
        if (th2 == null && th3 == null) {
            return;
        }
        if (th2 != null && th3 != null) {
            xj.f.a(th2, th3);
        }
        if (th2 == null) {
            th2 = th3;
        }
        kotlin.jvm.internal.r.d(th2);
        f0.a(c().getContext(), new i0("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th2));
    }

    public abstract Object g();

    @Override // java.lang.Runnable
    public final void run() {
        Object b10;
        l2<?> l2Var;
        o1 o1Var;
        Object b11;
        zk.h hVar = this.f56816b;
        try {
            bk.e<T> c10 = c();
            kotlin.jvm.internal.r.e(c10, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            xk.i iVar = (xk.i) c10;
            bk.e<T> eVar = iVar.f54900e;
            Object obj = iVar.f54902g;
            bk.i context = eVar.getContext();
            Object c11 = xk.k0.c(context, obj);
            if (c11 != xk.k0.f54907a) {
                l2Var = c0.g(eVar, context, c11);
            } else {
                l2Var = null;
            }
            bk.i context2 = eVar.getContext();
            Object g10 = g();
            Throwable d10 = d(g10);
            if (d10 == null && s0.b(this.f52570c)) {
                o1Var = (o1) context2.c(o1.G2);
            } else {
                o1Var = null;
            }
            if (o1Var != null && !o1Var.d()) {
                CancellationException k10 = o1Var.k();
                b(g10, k10);
                p.a aVar = xj.p.f54856b;
                eVar.resumeWith(xj.p.b(xj.q.a(k10)));
            } else if (d10 != null) {
                p.a aVar2 = xj.p.f54856b;
                eVar.resumeWith(xj.p.b(xj.q.a(d10)));
            } else {
                p.a aVar3 = xj.p.f54856b;
                eVar.resumeWith(xj.p.b(e(g10)));
            }
            xj.e0 e0Var = xj.e0.f54843a;
            if (l2Var == null || l2Var.Q0()) {
                xk.k0.a(context, c11);
            }
            try {
                hVar.a();
                b11 = xj.p.b(xj.e0.f54843a);
            } catch (Throwable th2) {
                p.a aVar4 = xj.p.f54856b;
                b11 = xj.p.b(xj.q.a(th2));
            }
            f(null, xj.p.e(b11));
        } catch (Throwable th3) {
            try {
                p.a aVar5 = xj.p.f54856b;
                hVar.a();
                b10 = xj.p.b(xj.e0.f54843a);
            } catch (Throwable th4) {
                p.a aVar6 = xj.p.f54856b;
                b10 = xj.p.b(xj.q.a(th4));
            }
            f(th3, xj.p.e(b10));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T e(Object obj) {
        return obj;
    }

    public void b(Object obj, Throwable th2) {
    }
}
