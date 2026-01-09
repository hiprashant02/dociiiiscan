package io.opentelemetry.context;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
/* loaded from: classes5.dex */
class ContextExecutorService extends ForwardingExecutorService {
    private final Context context;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ContextExecutorService(Context context, ExecutorService executorService) {
        super(executorService);
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Context context() {
        return this.context;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        delegate().execute(this.context.wrap(runnable));
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) {
        return delegate().invokeAll(ForwardingExecutorService.wrap(this.context, collection));
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection) {
        return (T) delegate().invokeAny(ForwardingExecutorService.wrap(this.context, collection));
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Callable<T> callable) {
        return delegate().submit(this.context.wrap(callable));
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j10, TimeUnit timeUnit) {
        return delegate().invokeAll(ForwardingExecutorService.wrap(this.context, collection), j10, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection, long j10, TimeUnit timeUnit) {
        return (T) delegate().invokeAny(ForwardingExecutorService.wrap(this.context, collection), j10, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Runnable runnable, T t10) {
        return delegate().submit(this.context.wrap(runnable), t10);
    }

    @Override // java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        return delegate().submit(this.context.wrap(runnable));
    }
}
