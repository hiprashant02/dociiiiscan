package j2;

import java.util.concurrent.Executor;
/* compiled from: SynchronousExecutor.java */
/* loaded from: classes.dex */
public class x implements Executor {
    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        runnable.run();
    }
}
