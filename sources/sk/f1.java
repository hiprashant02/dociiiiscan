package sk;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
/* compiled from: Executors.kt */
/* loaded from: classes5.dex */
public final class f1 extends e1 implements o0 {

    /* renamed from: d  reason: collision with root package name */
    private final Executor f52539d;

    public f1(Executor executor) {
        this.f52539d = executor;
        xk.c.a(I0());
    }

    private final void G0(bk.i iVar, RejectedExecutionException rejectedExecutionException) {
        r1.c(iVar, d1.a("The task was rejected", rejectedExecutionException));
    }

    private final ScheduledFuture<?> R0(ScheduledExecutorService scheduledExecutorService, Runnable runnable, bk.i iVar, long j10) {
        try {
            return scheduledExecutorService.schedule(runnable, j10, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e10) {
            G0(iVar, e10);
            return null;
        }
    }

    public Executor I0() {
        return this.f52539d;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ExecutorService executorService;
        Executor I0 = I0();
        if (I0 instanceof ExecutorService) {
            executorService = (ExecutorService) I0;
        } else {
            executorService = null;
        }
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public boolean equals(Object obj) {
        if ((obj instanceof f1) && ((f1) obj).I0() == I0()) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return System.identityHashCode(I0());
    }

    @Override // sk.o0
    public void q(long j10, m<? super xj.e0> mVar) {
        ScheduledExecutorService scheduledExecutorService;
        Executor I0 = I0();
        ScheduledFuture<?> scheduledFuture = null;
        if (I0 instanceof ScheduledExecutorService) {
            scheduledExecutorService = (ScheduledExecutorService) I0;
        } else {
            scheduledExecutorService = null;
        }
        if (scheduledExecutorService != null) {
            scheduledFuture = R0(scheduledExecutorService, new e2(this, mVar), mVar.getContext(), j10);
        }
        if (scheduledFuture != null) {
            r1.e(mVar, scheduledFuture);
        } else {
            k0.f52545i.q(j10, mVar);
        }
    }

    @Override // sk.d0
    public void s0(bk.i iVar, Runnable runnable) {
        try {
            Executor I0 = I0();
            c.a();
            I0.execute(runnable);
        } catch (RejectedExecutionException e10) {
            c.a();
            G0(iVar, e10);
            u0.b().s0(iVar, runnable);
        }
    }

    @Override // sk.d0
    public String toString() {
        return I0().toString();
    }
}
