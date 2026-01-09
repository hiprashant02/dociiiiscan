package sk;

import bk.f;
import kotlinx.coroutines.CoroutineStart;
/* compiled from: Builders.common.kt */
/* loaded from: classes5.dex */
public final /* synthetic */ class i {
    public static final <T> m0<T> a(g0 g0Var, bk.i iVar, CoroutineStart coroutineStart, jk.p<? super g0, ? super bk.e<? super T>, ? extends Object> pVar) {
        n0 n0Var;
        bk.i e10 = c0.e(g0Var, iVar);
        if (coroutineStart.isLazy()) {
            n0Var = new x1(e10, pVar);
        } else {
            n0Var = new n0(e10, true);
        }
        ((a) n0Var).P0(coroutineStart, n0Var, pVar);
        return n0Var;
    }

    public static /* synthetic */ m0 b(g0 g0Var, bk.i iVar, CoroutineStart coroutineStart, jk.p pVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            iVar = bk.j.f7725a;
        }
        if ((i10 & 2) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        return g.a(g0Var, iVar, coroutineStart, pVar);
    }

    public static final o1 c(g0 g0Var, bk.i iVar, CoroutineStart coroutineStart, jk.p<? super g0, ? super bk.e<? super xj.e0>, ? extends Object> pVar) {
        a f2Var;
        bk.i e10 = c0.e(g0Var, iVar);
        if (coroutineStart.isLazy()) {
            f2Var = new y1(e10, pVar);
        } else {
            f2Var = new f2(e10, true);
        }
        f2Var.P0(coroutineStart, f2Var, pVar);
        return f2Var;
    }

    public static /* synthetic */ o1 d(g0 g0Var, bk.i iVar, CoroutineStart coroutineStart, jk.p pVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            iVar = bk.j.f7725a;
        }
        if ((i10 & 2) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        return g.c(g0Var, iVar, coroutineStart, pVar);
    }

    public static final <T> Object e(bk.i iVar, jk.p<? super g0, ? super bk.e<? super T>, ? extends Object> pVar, bk.e<? super T> eVar) {
        Object Q0;
        Object f10;
        bk.i context = eVar.getContext();
        bk.i d10 = c0.d(context, iVar);
        r1.f(d10);
        if (d10 == context) {
            xk.c0 c0Var = new xk.c0(d10, eVar);
            Q0 = yk.b.b(c0Var, c0Var, pVar);
        } else {
            f.b bVar = bk.f.V0;
            if (kotlin.jvm.internal.r.b(d10.c(bVar), context.c(bVar))) {
                l2 l2Var = new l2(d10, eVar);
                bk.i context2 = l2Var.getContext();
                Object c10 = xk.k0.c(context2, null);
                try {
                    Object b10 = yk.b.b(l2Var, l2Var, pVar);
                    xk.k0.a(context2, c10);
                    Q0 = b10;
                } catch (Throwable th2) {
                    xk.k0.a(context2, c10);
                    throw th2;
                }
            } else {
                q0 q0Var = new q0(d10, eVar);
                yk.a.d(pVar, q0Var, q0Var, null, 4, null);
                Q0 = q0Var.Q0();
            }
        }
        f10 = ck.c.f();
        if (Q0 == f10) {
            kotlin.coroutines.jvm.internal.h.c(eVar);
        }
        return Q0;
    }
}
