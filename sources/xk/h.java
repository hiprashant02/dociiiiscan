package xk;

import kotlinx.coroutines.internal.DiagnosticCoroutineContextException;
import kotlinx.coroutines.internal.ExceptionSuccessfullyProcessed;
/* compiled from: CoroutineExceptionHandlerImpl.common.kt */
/* loaded from: classes5.dex */
public final class h {
    public static final void a(bk.i iVar, Throwable th2) {
        for (sk.e0 e0Var : g.a()) {
            try {
                e0Var.n(iVar, th2);
            } catch (ExceptionSuccessfullyProcessed unused) {
                return;
            } catch (Throwable th3) {
                g.b(sk.f0.b(th2, th3));
            }
        }
        try {
            xj.f.a(th2, new DiagnosticCoroutineContextException(iVar));
        } catch (Throwable unused2) {
        }
        g.b(th2);
    }
}
