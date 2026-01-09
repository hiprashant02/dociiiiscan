package sk;
/* compiled from: Yield.kt */
/* loaded from: classes5.dex */
public final class p2 {
    public static final Object a(bk.e<? super xj.e0> eVar) {
        bk.e c10;
        xk.i iVar;
        Object f10;
        Object f11;
        Object f12;
        bk.i context = eVar.getContext();
        r1.f(context);
        c10 = ck.b.c(eVar);
        if (c10 instanceof xk.i) {
            iVar = (xk.i) c10;
        } else {
            iVar = null;
        }
        if (iVar == null) {
            f10 = xj.e0.f54843a;
        } else {
            if (iVar.f54899d.B0(context)) {
                iVar.k(context, xj.e0.f54843a);
            } else {
                o2 o2Var = new o2();
                bk.i a02 = context.a0(o2Var);
                xj.e0 e0Var = xj.e0.f54843a;
                iVar.k(a02, e0Var);
                if (o2Var.f52565b) {
                    f10 = xk.j.d(iVar) ? ck.c.f() : e0Var;
                }
            }
            f10 = ck.c.f();
        }
        f11 = ck.c.f();
        if (f10 == f11) {
            kotlin.coroutines.jvm.internal.h.c(eVar);
        }
        f12 = ck.c.f();
        if (f10 == f12) {
            return f10;
        }
        return xj.e0.f54843a;
    }
}
