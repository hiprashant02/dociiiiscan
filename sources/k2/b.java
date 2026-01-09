package k2;

import java.util.concurrent.Executor;
import sk.d0;
import sk.g1;
/* compiled from: TaskExecutor.java */
/* loaded from: classes.dex */
public interface b {
    Executor a();

    default d0 b() {
        return g1.a(c());
    }

    a c();

    default void d(Runnable runnable) {
        c().execute(runnable);
    }
}
