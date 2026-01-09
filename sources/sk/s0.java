package sk;

import xj.p;
/* compiled from: DispatchedTask.kt */
/* loaded from: classes5.dex */
public final class s0 {
    public static final <T> void a(r0<? super T> r0Var, int i10) {
        boolean z10;
        bk.e<? super T> c10 = r0Var.c();
        if (i10 == 4) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10 && (c10 instanceof xk.i) && b(i10) == b(r0Var.f52570c)) {
            d0 d0Var = ((xk.i) c10).f54899d;
            bk.i context = c10.getContext();
            if (d0Var.B0(context)) {
                d0Var.s0(context, r0Var);
                return;
            } else {
                e(r0Var);
                return;
            }
        }
        d(r0Var, c10, z10);
    }

    public static final boolean b(int i10) {
        if (i10 == 1 || i10 == 2) {
            return true;
        }
        return false;
    }

    public static final boolean c(int i10) {
        if (i10 == 2) {
            return true;
        }
        return false;
    }

    public static final <T> void d(r0<? super T> r0Var, bk.e<? super T> eVar, boolean z10) {
        Object e10;
        l2<?> l2Var;
        boolean Q0;
        Object g10 = r0Var.g();
        Throwable d10 = r0Var.d(g10);
        if (d10 != null) {
            p.a aVar = xj.p.f54856b;
            e10 = xj.q.a(d10);
        } else {
            p.a aVar2 = xj.p.f54856b;
            e10 = r0Var.e(g10);
        }
        Object b10 = xj.p.b(e10);
        if (z10) {
            kotlin.jvm.internal.r.e(eVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
            xk.i iVar = (xk.i) eVar;
            bk.e<T> eVar2 = iVar.f54900e;
            Object obj = iVar.f54902g;
            bk.i context = eVar2.getContext();
            Object c10 = xk.k0.c(context, obj);
            if (c10 != xk.k0.f54907a) {
                l2Var = c0.g(eVar2, context, c10);
            } else {
                l2Var = null;
            }
            try {
                iVar.f54900e.resumeWith(b10);
                xj.e0 e0Var = xj.e0.f54843a;
                if (l2Var != null) {
                    if (!Q0) {
                        return;
                    }
                }
                return;
            } finally {
                if (l2Var == null || l2Var.Q0()) {
                    xk.k0.a(context, c10);
                }
            }
        }
        eVar.resumeWith(b10);
    }

    private static final void e(r0<?> r0Var) {
        y0 b10 = j2.f52543a.b();
        if (b10.b1()) {
            b10.T0(r0Var);
            return;
        }
        b10.Z0(true);
        try {
            d(r0Var, r0Var.c(), true);
            do {
            } while (b10.k1());
        } finally {
            try {
            } finally {
            }
        }
    }
}
