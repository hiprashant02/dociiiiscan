package io.grpc.internal;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.logging.Level;
import java.util.logging.Logger;
/* compiled from: SerializingExecutor.java */
/* loaded from: classes5.dex */
public final class w1 implements Executor, Runnable {

    /* renamed from: d  reason: collision with root package name */
    private static final Logger f46152d = Logger.getLogger(w1.class.getName());

    /* renamed from: e  reason: collision with root package name */
    private static final b f46153e = c();

    /* renamed from: a  reason: collision with root package name */
    private Executor f46154a;

    /* renamed from: b  reason: collision with root package name */
    private final Queue<Runnable> f46155b = new ConcurrentLinkedQueue();

    /* renamed from: c  reason: collision with root package name */
    private volatile int f46156c = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SerializingExecutor.java */
    /* loaded from: classes5.dex */
    public static abstract class b {
        private b() {
        }

        public abstract boolean a(w1 w1Var, int i10, int i11);

        public abstract void b(w1 w1Var, int i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SerializingExecutor.java */
    /* loaded from: classes5.dex */
    public static final class c extends b {

        /* renamed from: a  reason: collision with root package name */
        private final AtomicIntegerFieldUpdater<w1> f46157a;

        @Override // io.grpc.internal.w1.b
        public boolean a(w1 w1Var, int i10, int i11) {
            return this.f46157a.compareAndSet(w1Var, i10, i11);
        }

        @Override // io.grpc.internal.w1.b
        public void b(w1 w1Var, int i10) {
            this.f46157a.set(w1Var, i10);
        }

        private c(AtomicIntegerFieldUpdater<w1> atomicIntegerFieldUpdater) {
            super();
            this.f46157a = atomicIntegerFieldUpdater;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SerializingExecutor.java */
    /* loaded from: classes5.dex */
    public static final class d extends b {
        private d() {
            super();
        }

        @Override // io.grpc.internal.w1.b
        public boolean a(w1 w1Var, int i10, int i11) {
            synchronized (w1Var) {
                if (w1Var.f46156c == i10) {
                    w1Var.f46156c = i11;
                    return true;
                }
                return false;
            }
        }

        @Override // io.grpc.internal.w1.b
        public void b(w1 w1Var, int i10) {
            synchronized (w1Var) {
                w1Var.f46156c = i10;
            }
        }
    }

    public w1(Executor executor) {
        com.google.common.base.o.o(executor, "'executor' must not be null.");
        this.f46154a = executor;
    }

    private static b c() {
        try {
            return new c(AtomicIntegerFieldUpdater.newUpdater(w1.class, "c"));
        } catch (Throwable th2) {
            f46152d.log(Level.SEVERE, "FieldUpdaterAtomicHelper failed", th2);
            return new d();
        }
    }

    private void d(Runnable runnable) {
        if (f46153e.a(this, 0, -1)) {
            try {
                this.f46154a.execute(this);
            } catch (Throwable th2) {
                if (runnable != null) {
                    this.f46155b.remove(runnable);
                }
                f46153e.b(this, 0);
                throw th2;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f46155b.add((Runnable) com.google.common.base.o.o(runnable, "'r' must not be null."));
        d(runnable);
    }

    @Override // java.lang.Runnable
    public void run() {
        Runnable poll;
        try {
            Executor executor = this.f46154a;
            while (executor == this.f46154a && (poll = this.f46155b.poll()) != null) {
                try {
                    poll.run();
                } catch (RuntimeException e10) {
                    Logger logger = f46152d;
                    Level level = Level.SEVERE;
                    logger.log(level, "Exception while executing runnable " + poll, (Throwable) e10);
                }
            }
            f46153e.b(this, 0);
            if (!this.f46155b.isEmpty()) {
                d(null);
            }
        } catch (Throwable th2) {
            f46153e.b(this, 0);
            throw th2;
        }
    }
}
