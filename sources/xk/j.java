package xk;

import java.util.concurrent.CancellationException;
import sk.j2;
import sk.l2;
import sk.o1;
import sk.y0;
import xj.p;
/* compiled from: DispatchedContinuation.kt */
/* loaded from: classes5.dex */
public final class j {

    /* renamed from: a */
    private static final g0 f54904a = new g0("UNDEFINED");

    /* renamed from: b */
    public static final g0 f54905b = new g0("REUSABLE_CLAIMED");

    public static final <T> void b(bk.e<? super T> eVar, Object obj, jk.l<? super Throwable, xj.e0> lVar) {
        boolean z10;
        l2<?> l2Var;
        if (eVar instanceof i) {
            i iVar = (i) eVar;
            Object b10 = sk.a0.b(obj, lVar);
            if (iVar.f54899d.B0(iVar.getContext())) {
                iVar.f54901f = b10;
                iVar.f52570c = 1;
                iVar.f54899d.s0(iVar.getContext(), iVar);
                return;
            }
            y0 b11 = j2.f52543a.b();
            if (b11.b1()) {
                iVar.f54901f = b10;
                iVar.f52570c = 1;
                b11.T0(iVar);
                return;
            }
            b11.Z0(true);
            try {
                o1 o1Var = (o1) iVar.getContext().c(o1.G2);
                if (o1Var != null && !o1Var.d()) {
                    CancellationException k10 = o1Var.k();
                    iVar.b(b10, k10);
                    p.a aVar = xj.p.f54856b;
                    iVar.resumeWith(xj.p.b(xj.q.a(k10)));
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    bk.e<T> eVar2 = iVar.f54900e;
                    Object obj2 = iVar.f54902g;
                    bk.i context = eVar2.getContext();
                    Object c10 = k0.c(context, obj2);
                    if (c10 != k0.f54907a) {
                        l2Var = sk.c0.g(eVar2, context, c10);
                    } else {
                        l2Var = null;
                    }
                    iVar.f54900e.resumeWith(obj);
                    xj.e0 e0Var = xj.e0.f54843a;
                    if (l2Var == null || l2Var.Q0()) {
                        k0.a(context, c10);
                    }
                }
                do {
                } while (b11.k1());
            } finally {
                try {
                    return;
                } finally {
                }
            }
            return;
        }
        eVar.resumeWith(obj);
    }

    public static /* synthetic */ void c(bk.e eVar, Object obj, jk.l lVar, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            lVar = null;
        }
        b(eVar, obj, lVar);
    }

    public static final boolean d(i<? super xj.e0> iVar) {
        xj.e0 e0Var = xj.e0.f54843a;
        y0 b10 = j2.f52543a.b();
        if (b10.e1()) {
            return false;
        }
        if (b10.b1()) {
            iVar.f54901f = e0Var;
            iVar.f52570c = 1;
            b10.T0(iVar);
            return true;
        }
        b10.Z0(true);
        try {
            iVar.run();
            do {
            } while (b10.k1());
        } finally {
            try {
                return false;
            } finally {
            }
        }
        return false;
    }
}
