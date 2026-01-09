package com.google.firebase.firestore.util;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import xc.d;
import xc.e;
/* loaded from: classes2.dex */
public class AsyncQueue {

    /* renamed from: c */
    private final ArrayList<TimerId> f19299c = new ArrayList<>();

    /* renamed from: b */
    private final ArrayList<b> f19298b = new ArrayList<>();

    /* renamed from: a */
    private final c f19297a = new c();

    /* loaded from: classes2.dex */
    public enum TimerId {
        ALL,
        LISTEN_STREAM_IDLE,
        LISTEN_STREAM_CONNECTION_BACKOFF,
        WRITE_STREAM_IDLE,
        WRITE_STREAM_CONNECTION_BACKOFF,
        HEALTH_CHECK_TIMEOUT,
        ONLINE_STATE_TIMEOUT,
        GARBAGE_COLLECTION,
        RETRY_TRANSACTION,
        CONNECTIVITY_ATTEMPT_TIMER,
        INDEX_BACKFILL
    }

    /* loaded from: classes2.dex */
    public class b {

        /* renamed from: a */
        private final TimerId f19300a;

        /* renamed from: b */
        private final long f19301b;

        /* renamed from: c */
        private final Runnable f19302c;

        /* renamed from: d */
        private ScheduledFuture f19303d;

        public void d() {
            AsyncQueue.this.p();
            if (this.f19303d != null) {
                e();
                this.f19302c.run();
            }
        }

        private void e() {
            boolean z10;
            if (this.f19303d != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            xc.b.d(z10, "Caller should have verified scheduledFuture is non-null.", new Object[0]);
            this.f19303d = null;
            AsyncQueue.this.o(this);
        }

        public void f(long j10) {
            this.f19303d = AsyncQueue.this.f19297a.schedule(new e(this), j10, TimeUnit.MILLISECONDS);
        }

        public void c() {
            AsyncQueue.this.p();
            ScheduledFuture scheduledFuture = this.f19303d;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                e();
            }
        }

        private b(TimerId timerId, long j10, Runnable runnable) {
            AsyncQueue.this = r1;
            this.f19300a = timerId;
            this.f19301b = j10;
            this.f19302c = runnable;
        }
    }

    /* loaded from: classes2.dex */
    public class c implements Executor {

        /* renamed from: a */
        private final ScheduledThreadPoolExecutor f19305a;

        /* renamed from: b */
        private boolean f19306b;

        /* renamed from: c */
        private final Thread f19307c;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public class a extends ScheduledThreadPoolExecutor {

            /* renamed from: a */
            final /* synthetic */ AsyncQueue f19309a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(int i10, ThreadFactory threadFactory, AsyncQueue asyncQueue) {
                super(i10, threadFactory);
                c.this = r1;
                this.f19309a = asyncQueue;
            }

            @Override // java.util.concurrent.ThreadPoolExecutor
            protected void afterExecute(Runnable runnable, Throwable th2) {
                super.afterExecute(runnable, th2);
                if (th2 == null && (runnable instanceof Future)) {
                    Future future = (Future) runnable;
                    try {
                        if (future.isDone()) {
                            future.get();
                        }
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    } catch (CancellationException unused2) {
                    } catch (ExecutionException e10) {
                        th2 = e10.getCause();
                    }
                }
                if (th2 != null) {
                    AsyncQueue.this.n(th2);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes2.dex */
        public class b implements Runnable, ThreadFactory {

            /* renamed from: a */
            private final CountDownLatch f19311a;

            /* renamed from: b */
            private Runnable f19312b;

            private b() {
                c.this = r2;
                this.f19311a = new CountDownLatch(1);
            }

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                boolean z10;
                if (this.f19312b == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                xc.b.d(z10, "Only one thread may be created in an AsyncQueue.", new Object[0]);
                this.f19312b = runnable;
                this.f19311a.countDown();
                return c.this.f19307c;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    this.f19311a.await();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
                this.f19312b.run();
            }
        }

        c() {
            AsyncQueue.this = r5;
            b bVar = new b();
            Thread newThread = Executors.defaultThreadFactory().newThread(bVar);
            this.f19307c = newThread;
            newThread.setName("FirestoreWorker");
            newThread.setDaemon(true);
            newThread.setUncaughtExceptionHandler(new com.google.firebase.firestore.util.a(this));
            a aVar = new a(1, bVar, r5);
            this.f19305a = aVar;
            aVar.setKeepAliveTime(3L, TimeUnit.SECONDS);
            this.f19306b = false;
        }

        public <T> Task<T> h(Callable<T> callable) {
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            try {
                execute(new com.google.firebase.firestore.util.b(taskCompletionSource, callable));
            } catch (RejectedExecutionException unused) {
                Logger.d(AsyncQueue.class.getSimpleName(), "Refused to enqueue task after panic", new Object[0]);
            }
            return taskCompletionSource.getTask();
        }

        public synchronized boolean i() {
            return this.f19306b;
        }

        public static /* synthetic */ void j(TaskCompletionSource taskCompletionSource, Callable callable) {
            try {
                taskCompletionSource.setResult(callable.call());
            } catch (Exception e10) {
                taskCompletionSource.setException(e10);
                throw new RuntimeException(e10);
            }
        }

        public /* synthetic */ void k(Thread thread, Throwable th2) {
            AsyncQueue.this.n(th2);
        }

        public void l() {
            this.f19305a.shutdownNow();
        }

        public synchronized ScheduledFuture<?> schedule(Runnable runnable, long j10, TimeUnit timeUnit) {
            if (!this.f19306b) {
                return this.f19305a.schedule(runnable, j10, timeUnit);
            }
            return null;
        }

        @Override // java.util.concurrent.Executor
        public synchronized void execute(Runnable runnable) {
            if (!this.f19306b) {
                this.f19305a.execute(runnable);
            }
        }
    }

    private b e(TimerId timerId, long j10, Runnable runnable) {
        b bVar = new b(timerId, System.currentTimeMillis() + j10, runnable);
        bVar.f(j10);
        return bVar;
    }

    public static /* synthetic */ Void l(Runnable runnable) {
        runnable.run();
        return null;
    }

    public static /* synthetic */ void m(Throwable th2) {
        if (th2 instanceof OutOfMemoryError) {
            OutOfMemoryError outOfMemoryError = new OutOfMemoryError("Firestore (24.3.1) ran out of memory. Check your queries to make sure they are not loading an excessive amount of data.");
            outOfMemoryError.initCause(th2);
            throw outOfMemoryError;
        }
        throw new RuntimeException("Internal error in Cloud Firestore (24.3.1).", th2);
    }

    public void o(b bVar) {
        xc.b.d(this.f19298b.remove(bVar), "Delayed task not found.", new Object[0]);
    }

    public Task<Void> f(Runnable runnable) {
        return g(new d(runnable));
    }

    public <T> Task<T> g(Callable<T> callable) {
        return this.f19297a.h(callable);
    }

    public b h(TimerId timerId, long j10, Runnable runnable) {
        if (this.f19299c.contains(timerId)) {
            j10 = 0;
        }
        b e10 = e(timerId, j10, runnable);
        this.f19298b.add(e10);
        return e10;
    }

    public void i(Runnable runnable) {
        f(runnable);
    }

    public Executor j() {
        return this.f19297a;
    }

    public boolean k() {
        return this.f19297a.i();
    }

    public void n(Throwable th2) {
        this.f19297a.l();
        new Handler(Looper.getMainLooper()).post(new xc.c(th2));
    }

    public void p() {
        Thread currentThread = Thread.currentThread();
        if (this.f19297a.f19307c == currentThread) {
            return;
        }
        throw xc.b.a("We are running on the wrong thread. Expected to be on the AsyncQueue thread %s/%d but was %s/%d", this.f19297a.f19307c.getName(), Long.valueOf(this.f19297a.f19307c.getId()), currentThread.getName(), Long.valueOf(currentThread.getId()));
    }
}
