package io.grpc.internal;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Rescheduler.java */
/* loaded from: classes5.dex */
public final class r1 {

    /* renamed from: a  reason: collision with root package name */
    private final ScheduledExecutorService f45935a;

    /* renamed from: b  reason: collision with root package name */
    private final Executor f45936b;

    /* renamed from: c  reason: collision with root package name */
    private final Runnable f45937c;

    /* renamed from: d  reason: collision with root package name */
    private final com.google.common.base.s f45938d;

    /* renamed from: e  reason: collision with root package name */
    private long f45939e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f45940f;

    /* renamed from: g  reason: collision with root package name */
    private ScheduledFuture<?> f45941g;

    /* compiled from: Rescheduler.java */
    /* loaded from: classes5.dex */
    private final class b implements Runnable {
        private b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!r1.this.f45940f) {
                r1.this.f45941g = null;
                return;
            }
            long j10 = r1.this.j();
            if (r1.this.f45939e - j10 <= 0) {
                r1.this.f45940f = false;
                r1.this.f45941g = null;
                r1.this.f45937c.run();
                return;
            }
            r1 r1Var = r1.this;
            r1Var.f45941g = r1Var.f45935a.schedule(new c(), r1.this.f45939e - j10, TimeUnit.NANOSECONDS);
        }
    }

    /* compiled from: Rescheduler.java */
    /* loaded from: classes5.dex */
    private final class c implements Runnable {
        private c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            r1.this.f45936b.execute(new b());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public r1(Runnable runnable, Executor executor, ScheduledExecutorService scheduledExecutorService, com.google.common.base.s sVar) {
        this.f45937c = runnable;
        this.f45936b = executor;
        this.f45935a = scheduledExecutorService;
        this.f45938d = sVar;
        sVar.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long j() {
        return this.f45938d.d(TimeUnit.NANOSECONDS);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i(boolean z10) {
        ScheduledFuture<?> scheduledFuture;
        this.f45940f = false;
        if (z10 && (scheduledFuture = this.f45941g) != null) {
            scheduledFuture.cancel(false);
            this.f45941g = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k(long j10, TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j10);
        long j11 = j() + nanos;
        this.f45940f = true;
        if (j11 - this.f45939e < 0 || this.f45941g == null) {
            ScheduledFuture<?> scheduledFuture = this.f45941g;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            this.f45941g = this.f45935a.schedule(new c(), nanos, TimeUnit.NANOSECONDS);
        }
        this.f45939e = j11;
    }
}
