package sk;
/* compiled from: CoroutineScope.kt */
/* loaded from: classes5.dex */
public final class h0 {
    public static final g0 a(bk.i iVar) {
        v b10;
        if (iVar.c(o1.G2) == null) {
            b10 = t1.b(null, 1, null);
            iVar = iVar.a0(b10);
        }
        return new xk.f(iVar);
    }

    public static final <R> Object b(jk.p<? super g0, ? super bk.e<? super R>, ? extends Object> pVar, bk.e<? super R> eVar) {
        Object f10;
        xk.c0 c0Var = new xk.c0(eVar.getContext(), eVar);
        Object b10 = yk.b.b(c0Var, c0Var, pVar);
        f10 = ck.c.f();
        if (b10 == f10) {
            kotlin.coroutines.jvm.internal.h.c(eVar);
        }
        return b10;
    }
}
