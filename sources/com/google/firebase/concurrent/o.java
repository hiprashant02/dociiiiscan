package com.google.firebase.concurrent;

import com.google.firebase.concurrent.p;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
/* compiled from: DelegatingScheduledExecutorService.java */
/* loaded from: classes2.dex */
public class o implements ScheduledExecutorService {

    /* renamed from: a */
    private final ExecutorService f18529a;

    /* renamed from: b */
    private final ScheduledExecutorService f18530b;

    public o(ExecutorService executorService, ScheduledExecutorService scheduledExecutorService) {
        this.f18529a = executorService;
        this.f18530b = scheduledExecutorService;
    }

    public static /* synthetic */ void m(Runnable runnable, p.b bVar) {
        try {
            runnable.run();
            bVar.set(null);
        } catch (Exception e10) {
            bVar.a(e10);
        }
    }

    public /* synthetic */ void n(Runnable runnable, p.b bVar) {
        this.f18529a.execute(new d(runnable, bVar));
    }

    public /* synthetic */ ScheduledFuture o(Runnable runnable, long j10, TimeUnit timeUnit, p.b bVar) {
        return this.f18530b.schedule(new k(this, runnable, bVar), j10, timeUnit);
    }

    public static /* synthetic */ void p(Callable callable, p.b bVar) {
        try {
            bVar.set(callable.call());
        } catch (Exception e10) {
            bVar.a(e10);
        }
    }

    public /* synthetic */ Future q(Callable callable, p.b bVar) {
        return this.f18529a.submit(new m(callable, bVar));
    }

    public /* synthetic */ ScheduledFuture r(Callable callable, long j10, TimeUnit timeUnit, p.b bVar) {
        return this.f18530b.schedule(new l(this, callable, bVar), j10, timeUnit);
    }

    public static /* synthetic */ void s(Runnable runnable, p.b bVar) {
        try {
            runnable.run();
        } catch (Exception e10) {
            bVar.a(e10);
            throw e10;
        }
    }

    public /* synthetic */ void t(Runnable runnable, p.b bVar) {
        this.f18529a.execute(new n(runnable, bVar));
    }

    public /* synthetic */ ScheduledFuture u(Runnable runnable, long j10, long j11, TimeUnit timeUnit, p.b bVar) {
        return this.f18530b.scheduleAtFixedRate(new i(this, runnable, bVar), j10, j11, timeUnit);
    }

    public /* synthetic */ void v(Runnable runnable, p.b bVar) {
        this.f18529a.execute(new e(runnable, bVar));
    }

    public /* synthetic */ ScheduledFuture w(Runnable runnable, long j10, long j11, TimeUnit timeUnit, p.b bVar) {
        return this.f18530b.scheduleWithFixedDelay(new j(this, runnable, bVar), j10, j11, timeUnit);
    }

    public static /* synthetic */ void x(Runnable runnable, p.b bVar) {
        try {
            runnable.run();
        } catch (Exception e10) {
            bVar.a(e10);
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j10, TimeUnit timeUnit) {
        return this.f18529a.awaitTermination(j10, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f18529a.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) {
        return this.f18529a.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection) {
        return (T) this.f18529a.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f18529a.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f18529a.isTerminated();
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> schedule(Runnable runnable, long j10, TimeUnit timeUnit) {
        return new p(new f(this, runnable, j10, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleAtFixedRate(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        return new p(new h(this, runnable, j10, j11, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleWithFixedDelay(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        return new p(new g(this, runnable, j10, j11, timeUnit));
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        throw new UnsupportedOperationException("Shutting down is not allowed.");
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        throw new UnsupportedOperationException("Shutting down is not allowed.");
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Callable<T> callable) {
        return this.f18529a.submit(callable);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j10, TimeUnit timeUnit) {
        return this.f18529a.invokeAll(collection, j10, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection, long j10, TimeUnit timeUnit) {
        return (T) this.f18529a.invokeAny(collection, j10, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public <V> ScheduledFuture<V> schedule(Callable<V> callable, long j10, TimeUnit timeUnit) {
        return new p(new c(this, callable, j10, timeUnit));
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Runnable runnable, T t10) {
        return this.f18529a.submit(runnable, t10);
    }

    @Override // java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        return this.f18529a.submit(runnable);
    }
}
