package sk;

import kotlinx.coroutines.CoroutineStart;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Builders.kt */
/* loaded from: classes5.dex */
public final /* synthetic */ class h {
    public static final <T> T a(bk.i iVar, jk.p<? super g0, ? super bk.e<? super T>, ? extends Object> pVar) {
        y0 y0Var;
        y0 a10;
        bk.i e10;
        Thread currentThread = Thread.currentThread();
        bk.f fVar = (bk.f) iVar.c(bk.f.V0);
        if (fVar == null) {
            a10 = j2.f52543a.b();
            e10 = c0.e(h1.f52540a, iVar.a0(a10));
        } else {
            y0 y0Var2 = null;
            if (fVar instanceof y0) {
                y0Var = (y0) fVar;
            } else {
                y0Var = null;
            }
            if (y0Var != null) {
                if (y0Var.m1()) {
                    y0Var2 = y0Var;
                }
                if (y0Var2 != null) {
                    a10 = y0Var2;
                    e10 = c0.e(h1.f52540a, iVar);
                }
            }
            a10 = j2.f52543a.a();
            e10 = c0.e(h1.f52540a, iVar);
        }
        e eVar = new e(e10, currentThread, a10);
        eVar.P0(CoroutineStart.DEFAULT, eVar, pVar);
        return (T) eVar.Q0();
    }

    public static /* synthetic */ Object b(bk.i iVar, jk.p pVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            iVar = bk.j.f7725a;
        }
        return g.e(iVar, pVar);
    }
}
