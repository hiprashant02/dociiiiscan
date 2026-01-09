package io.grpc;

import java.lang.Thread;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: SynchronizationContext.java */
/* loaded from: classes5.dex */
public final class y0 implements Executor {

    /* renamed from: a  reason: collision with root package name */
    private final Thread.UncaughtExceptionHandler f46578a;

    /* renamed from: b  reason: collision with root package name */
    private final Queue<Runnable> f46579b = new ConcurrentLinkedQueue();

    /* renamed from: c  reason: collision with root package name */
    private final AtomicReference<Thread> f46580c = new AtomicReference<>();

    /* compiled from: SynchronizationContext.java */
    /* loaded from: classes5.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f46581a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Runnable f46582b;

        a(b bVar, Runnable runnable) {
            this.f46581a = bVar;
            this.f46582b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            y0.this.execute(this.f46581a);
        }

        public String toString() {
            return this.f46582b.toString() + "(scheduled in SynchronizationContext)";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SynchronizationContext.java */
    /* loaded from: classes5.dex */
    public static class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final Runnable f46584a;

        /* renamed from: b  reason: collision with root package name */
        boolean f46585b;

        /* renamed from: c  reason: collision with root package name */
        boolean f46586c;

        b(Runnable runnable) {
            this.f46584a = (Runnable) com.google.common.base.o.o(runnable, "task");
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f46585b) {
                this.f46586c = true;
                this.f46584a.run();
            }
        }
    }

    /* compiled from: SynchronizationContext.java */
    /* loaded from: classes5.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        private final b f46587a;

        /* renamed from: b  reason: collision with root package name */
        private final ScheduledFuture<?> f46588b;

        /* synthetic */ c(b bVar, ScheduledFuture scheduledFuture, a aVar) {
            this(bVar, scheduledFuture);
        }

        public void a() {
            this.f46587a.f46585b = true;
            this.f46588b.cancel(false);
        }

        public boolean b() {
            b bVar = this.f46587a;
            if (!bVar.f46586c && !bVar.f46585b) {
                return true;
            }
            return false;
        }

        private c(b bVar, ScheduledFuture<?> scheduledFuture) {
            this.f46587a = (b) com.google.common.base.o.o(bVar, "runnable");
            this.f46588b = (ScheduledFuture) com.google.common.base.o.o(scheduledFuture, "future");
        }
    }

    public y0(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f46578a = (Thread.UncaughtExceptionHandler) com.google.common.base.o.o(uncaughtExceptionHandler, "uncaughtExceptionHandler");
    }

    public final void a() {
        while (androidx.camera.view.i.a(this.f46580c, null, Thread.currentThread())) {
            while (true) {
                try {
                    Runnable poll = this.f46579b.poll();
                    if (poll != null) {
                        poll.run();
                    } else {
                        this.f46580c.set(null);
                        if (this.f46579b.isEmpty()) {
                            return;
                        }
                    }
                } catch (Throwable th2) {
                    this.f46580c.set(null);
                    throw th2;
                }
            }
        }
    }

    public final void b(Runnable runnable) {
        this.f46579b.add((Runnable) com.google.common.base.o.o(runnable, "runnable is null"));
    }

    public final c c(Runnable runnable, long j10, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        b bVar = new b(runnable);
        return new c(bVar, scheduledExecutorService.schedule(new a(bVar, runnable), j10, timeUnit), null);
    }

    public void d() {
        boolean z10;
        if (Thread.currentThread() == this.f46580c.get()) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.common.base.o.u(z10, "Not called from the SynchronizationContext");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b(runnable);
        a();
    }
}
