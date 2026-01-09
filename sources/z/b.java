package z;

import java.lang.reflect.UndeclaredThrowableException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ChainingListenableFuture.java */
/* loaded from: classes.dex */
public class b<I, O> extends d<O> implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    private z.a<? super I, ? extends O> f55441c;

    /* renamed from: d  reason: collision with root package name */
    private final BlockingQueue<Boolean> f55442d = new LinkedBlockingQueue(1);

    /* renamed from: e  reason: collision with root package name */
    private final CountDownLatch f55443e = new CountDownLatch(1);

    /* renamed from: f  reason: collision with root package name */
    private com.google.common.util.concurrent.f<? extends I> f55444f;

    /* renamed from: g  reason: collision with root package name */
    volatile com.google.common.util.concurrent.f<? extends O> f55445g;

    /* compiled from: ChainingListenableFuture.java */
    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.google.common.util.concurrent.f f55446a;

        a(com.google.common.util.concurrent.f fVar) {
            this.f55446a = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    b.this.b(n.m(this.f55446a));
                } catch (CancellationException unused) {
                    b.this.cancel(false);
                    b.this.f55445g = null;
                    return;
                } catch (ExecutionException e10) {
                    b.this.c(e10.getCause());
                }
                b.this.f55445g = null;
            } catch (Throwable th2) {
                b.this.f55445g = null;
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(z.a<? super I, ? extends O> aVar, com.google.common.util.concurrent.f<? extends I> fVar) {
        this.f55441c = (z.a) androidx.core.util.i.g(aVar);
        this.f55444f = (com.google.common.util.concurrent.f) androidx.core.util.i.g(fVar);
    }

    private void f(Future<?> future, boolean z10) {
        if (future != null) {
            future.cancel(z10);
        }
    }

    private <E> void g(BlockingQueue<E> blockingQueue, E e10) {
        boolean z10 = false;
        while (true) {
            try {
                blockingQueue.put(e10);
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th2) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
    }

    private <E> E h(BlockingQueue<E> blockingQueue) {
        E take;
        boolean z10 = false;
        while (true) {
            try {
                take = blockingQueue.take();
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th2) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        return take;
    }

    @Override // z.d, java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        if (super.cancel(z10)) {
            g(this.f55442d, Boolean.valueOf(z10));
            f(this.f55444f, z10);
            f(this.f55445g, z10);
            return true;
        }
        return false;
    }

    @Override // z.d, java.util.concurrent.Future
    public O get() {
        if (!isDone()) {
            com.google.common.util.concurrent.f<? extends I> fVar = this.f55444f;
            if (fVar != null) {
                fVar.get();
            }
            this.f55443e.await();
            com.google.common.util.concurrent.f<? extends O> fVar2 = this.f55445g;
            if (fVar2 != null) {
                fVar2.get();
            }
        }
        return (O) super.get();
    }

    @Override // java.lang.Runnable
    public void run() {
        com.google.common.util.concurrent.f<? extends O> apply;
        try {
            try {
                try {
                    try {
                        apply = this.f55441c.apply(n.m(this.f55444f));
                        this.f55445g = apply;
                    } catch (Error e10) {
                        c(e10);
                    } catch (UndeclaredThrowableException e11) {
                        c(e11.getCause());
                    }
                } catch (Throwable th2) {
                    this.f55441c = null;
                    this.f55444f = null;
                    this.f55443e.countDown();
                    throw th2;
                }
            } catch (CancellationException unused) {
                cancel(false);
            } catch (ExecutionException e12) {
                c(e12.getCause());
            }
        } catch (Exception e13) {
            c(e13);
        }
        if (isCancelled()) {
            apply.cancel(((Boolean) h(this.f55442d)).booleanValue());
            this.f55445g = null;
            this.f55441c = null;
            this.f55444f = null;
            this.f55443e.countDown();
            return;
        }
        apply.addListener(new a(apply), androidx.camera.core.impl.utils.executor.a.a());
        this.f55441c = null;
        this.f55444f = null;
        this.f55443e.countDown();
    }

    @Override // z.d, java.util.concurrent.Future
    public O get(long j10, TimeUnit timeUnit) {
        if (!isDone()) {
            TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
            if (timeUnit != timeUnit2) {
                j10 = timeUnit2.convert(j10, timeUnit);
                timeUnit = timeUnit2;
            }
            com.google.common.util.concurrent.f<? extends I> fVar = this.f55444f;
            if (fVar != null) {
                long nanoTime = System.nanoTime();
                fVar.get(j10, timeUnit);
                j10 -= Math.max(0L, System.nanoTime() - nanoTime);
            }
            long nanoTime2 = System.nanoTime();
            if (this.f55443e.await(j10, timeUnit)) {
                j10 -= Math.max(0L, System.nanoTime() - nanoTime2);
                com.google.common.util.concurrent.f<? extends O> fVar2 = this.f55445g;
                if (fVar2 != null) {
                    fVar2.get(j10, timeUnit);
                }
            } else {
                throw new TimeoutException();
            }
        }
        return (O) super.get(j10, timeUnit);
    }
}
