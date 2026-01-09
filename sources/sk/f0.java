package sk;
/* compiled from: CoroutineExceptionHandler.kt */
/* loaded from: classes5.dex */
public final class f0 {
    public static final void a(bk.i iVar, Throwable th2) {
        try {
            e0 e0Var = (e0) iVar.c(e0.F2);
            if (e0Var != null) {
                e0Var.n(iVar, th2);
            } else {
                xk.h.a(iVar, th2);
            }
        } catch (Throwable th3) {
            xk.h.a(iVar, b(th2, th3));
        }
    }

    public static final Throwable b(Throwable th2, Throwable th3) {
        if (th2 == th3) {
            return th2;
        }
        RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th3);
        xj.f.a(runtimeException, th2);
        return runtimeException;
    }
}
