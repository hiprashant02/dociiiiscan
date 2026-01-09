package yk;

import bk.e;
import bk.i;
import ck.c;
import jk.p;
import kotlin.coroutines.jvm.internal.h;
import sk.w1;
import sk.x;
import xj.p;
import xj.q;
import xk.c0;
import xk.k0;
/* compiled from: Undispatched.kt */
/* loaded from: classes5.dex */
public final class b {
    public static final <R, T> void a(p<? super R, ? super e<? super T>, ? extends Object> pVar, R r10, e<? super T> eVar) {
        Object invoke;
        Object f10;
        e a10 = h.a(eVar);
        try {
            i context = eVar.getContext();
            Object c10 = k0.c(context, null);
            if (!(pVar instanceof kotlin.coroutines.jvm.internal.a)) {
                invoke = ck.b.d(pVar, r10, a10);
            } else {
                invoke = ((p) kotlin.jvm.internal.k0.d(pVar, 2)).invoke(r10, a10);
            }
            k0.a(context, c10);
            f10 = c.f();
            if (invoke != f10) {
                a10.resumeWith(xj.p.b(invoke));
            }
        } catch (Throwable th2) {
            p.a aVar = xj.p.f54856b;
            a10.resumeWith(xj.p.b(q.a(th2)));
        }
    }

    public static final <T, R> Object b(c0<? super T> c0Var, R r10, jk.p<? super R, ? super e<? super T>, ? extends Object> pVar) {
        Object xVar;
        Object f10;
        Object f11;
        Object f12;
        Object d10;
        try {
            if (!(pVar instanceof kotlin.coroutines.jvm.internal.a)) {
                d10 = ck.b.d(pVar, r10, c0Var);
                xVar = d10;
            } else {
                xVar = ((jk.p) kotlin.jvm.internal.k0.d(pVar, 2)).invoke(r10, c0Var);
            }
        } catch (Throwable th2) {
            xVar = new x(th2, false, 2, null);
        }
        f10 = c.f();
        if (xVar == f10) {
            f12 = c.f();
            return f12;
        }
        Object n02 = c0Var.n0(xVar);
        if (n02 == w1.f52597b) {
            f11 = c.f();
            return f11;
        } else if (!(n02 instanceof x)) {
            return w1.h(n02);
        } else {
            throw ((x) n02).f52604a;
        }
    }
}
