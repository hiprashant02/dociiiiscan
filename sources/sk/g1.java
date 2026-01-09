package sk;

import java.util.concurrent.Executor;
/* compiled from: Executors.kt */
/* loaded from: classes5.dex */
public final class g1 {
    public static final d0 a(Executor executor) {
        t0 t0Var;
        d0 d0Var;
        if (executor instanceof t0) {
            t0Var = (t0) executor;
        } else {
            t0Var = null;
        }
        if (t0Var == null || (d0Var = t0Var.f52572a) == null) {
            return new f1(executor);
        }
        return d0Var;
    }
}
