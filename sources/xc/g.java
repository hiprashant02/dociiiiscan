package xc;

import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;
/* compiled from: BackgroundQueue.java */
/* loaded from: classes2.dex */
public class g implements Executor {

    /* renamed from: a */
    private Semaphore f54714a = new Semaphore(0);

    /* renamed from: b */
    private int f54715b = 0;

    public /* synthetic */ void c(Runnable runnable) {
        runnable.run();
        this.f54714a.release();
    }

    public void b() {
        try {
            this.f54714a.acquire(this.f54715b);
            this.f54715b = 0;
        } catch (InterruptedException e10) {
            Thread.currentThread().interrupt();
            b.a("Interrupted while waiting for background task", e10);
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f54715b++;
        i.f54718c.execute(new f(this, runnable));
    }
}
