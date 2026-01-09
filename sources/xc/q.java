package xc;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.Semaphore;
/* compiled from: ThrottledForwardingExecutor.java */
/* loaded from: classes2.dex */
public class q implements Executor {

    /* renamed from: a */
    private final Executor f54723a;

    /* renamed from: b */
    private final Semaphore f54724b;

    public q(int i10, Executor executor) {
        this.f54724b = new Semaphore(i10);
        this.f54723a = executor;
    }

    public /* synthetic */ void b(Runnable runnable) {
        runnable.run();
        this.f54724b.release();
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (this.f54724b.tryAcquire()) {
            try {
                this.f54723a.execute(new p(this, runnable));
                return;
            } catch (RejectedExecutionException unused) {
                runnable.run();
                return;
            }
        }
        runnable.run();
    }
}
