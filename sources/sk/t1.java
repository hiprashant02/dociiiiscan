package sk;

import java.util.concurrent.CancellationException;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Job.kt */
/* loaded from: classes5.dex */
public final /* synthetic */ class t1 {
    public static final v a(o1 o1Var) {
        return new q1(o1Var);
    }

    public static /* synthetic */ v b(o1 o1Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            o1Var = null;
        }
        return r1.a(o1Var);
    }

    public static final void c(bk.i iVar, CancellationException cancellationException) {
        o1 o1Var = (o1) iVar.c(o1.G2);
        if (o1Var != null) {
            o1Var.b(cancellationException);
        }
    }

    public static /* synthetic */ void d(bk.i iVar, CancellationException cancellationException, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cancellationException = null;
        }
        r1.c(iVar, cancellationException);
    }

    public static final void e(bk.i iVar) {
        o1 o1Var = (o1) iVar.c(o1.G2);
        if (o1Var != null) {
            r1.g(o1Var);
        }
    }

    public static final void f(o1 o1Var) {
        if (o1Var.d()) {
            return;
        }
        throw o1Var.k();
    }
}
