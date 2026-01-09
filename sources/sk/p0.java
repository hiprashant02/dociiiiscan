package sk;

import bk.i;
/* compiled from: Delay.kt */
/* loaded from: classes5.dex */
public final class p0 {
    public static final Object a(long j10, bk.e<? super xj.e0> eVar) {
        bk.e c10;
        Object f10;
        Object f11;
        if (j10 > 0) {
            c10 = ck.b.c(eVar);
            n nVar = new n(c10, 1);
            nVar.C();
            if (j10 < Long.MAX_VALUE) {
                b(nVar.getContext()).q(j10, nVar);
            }
            Object v10 = nVar.v();
            f10 = ck.c.f();
            if (v10 == f10) {
                kotlin.coroutines.jvm.internal.h.c(eVar);
            }
            f11 = ck.c.f();
            if (v10 == f11) {
                return v10;
            }
            return xj.e0.f54843a;
        }
        return xj.e0.f54843a;
    }

    public static final o0 b(bk.i iVar) {
        o0 o0Var;
        i.b c10 = iVar.c(bk.f.V0);
        if (c10 instanceof o0) {
            o0Var = (o0) c10;
        } else {
            o0Var = null;
        }
        if (o0Var == null) {
            return l0.a();
        }
        return o0Var;
    }
}
