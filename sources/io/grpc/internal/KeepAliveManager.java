package io.grpc.internal;

import io.grpc.Status;
import io.grpc.internal.r;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
/* loaded from: classes5.dex */
public class KeepAliveManager {

    /* renamed from: l  reason: collision with root package name */
    private static final long f45380l = TimeUnit.SECONDS.toNanos(10);

    /* renamed from: m  reason: collision with root package name */
    private static final long f45381m = TimeUnit.MILLISECONDS.toNanos(10);

    /* renamed from: a  reason: collision with root package name */
    private final ScheduledExecutorService f45382a;

    /* renamed from: b  reason: collision with root package name */
    private final com.google.common.base.s f45383b;

    /* renamed from: c  reason: collision with root package name */
    private final d f45384c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f45385d;

    /* renamed from: e  reason: collision with root package name */
    private State f45386e;

    /* renamed from: f  reason: collision with root package name */
    private ScheduledFuture<?> f45387f;

    /* renamed from: g  reason: collision with root package name */
    private ScheduledFuture<?> f45388g;

    /* renamed from: h  reason: collision with root package name */
    private final Runnable f45389h;

    /* renamed from: i  reason: collision with root package name */
    private final Runnable f45390i;

    /* renamed from: j  reason: collision with root package name */
    private final long f45391j;

    /* renamed from: k  reason: collision with root package name */
    private final long f45392k;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public enum State {
        IDLE,
        PING_SCHEDULED,
        PING_DELAYED,
        PING_SENT,
        IDLE_AND_PING_SENT,
        DISCONNECTED
    }

    /* loaded from: classes5.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z10;
            synchronized (KeepAliveManager.this) {
                State state = KeepAliveManager.this.f45386e;
                State state2 = State.DISCONNECTED;
                if (state != state2) {
                    KeepAliveManager.this.f45386e = state2;
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            if (z10) {
                KeepAliveManager.this.f45384c.b();
            }
        }
    }

    /* loaded from: classes5.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z10;
            synchronized (KeepAliveManager.this) {
                KeepAliveManager.this.f45388g = null;
                State state = KeepAliveManager.this.f45386e;
                State state2 = State.PING_SCHEDULED;
                if (state == state2) {
                    KeepAliveManager.this.f45386e = State.PING_SENT;
                    KeepAliveManager keepAliveManager = KeepAliveManager.this;
                    keepAliveManager.f45387f = keepAliveManager.f45382a.schedule(KeepAliveManager.this.f45389h, KeepAliveManager.this.f45392k, TimeUnit.NANOSECONDS);
                    z10 = true;
                } else {
                    if (KeepAliveManager.this.f45386e == State.PING_DELAYED) {
                        KeepAliveManager keepAliveManager2 = KeepAliveManager.this;
                        ScheduledExecutorService scheduledExecutorService = keepAliveManager2.f45382a;
                        Runnable runnable = KeepAliveManager.this.f45390i;
                        long j10 = KeepAliveManager.this.f45391j;
                        com.google.common.base.s sVar = KeepAliveManager.this.f45383b;
                        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                        keepAliveManager2.f45388g = scheduledExecutorService.schedule(runnable, j10 - sVar.d(timeUnit), timeUnit);
                        KeepAliveManager.this.f45386e = state2;
                    }
                    z10 = false;
                }
            }
            if (z10) {
                KeepAliveManager.this.f45384c.a();
            }
        }
    }

    /* loaded from: classes5.dex */
    public interface d {
        void a();

        void b();
    }

    public KeepAliveManager(d dVar, ScheduledExecutorService scheduledExecutorService, long j10, long j11, boolean z10) {
        this(dVar, scheduledExecutorService, com.google.common.base.s.c(), j10, j11, z10);
    }

    public static long l(long j10) {
        return Math.max(j10, f45380l);
    }

    public synchronized void m() {
        this.f45383b.f().g();
        State state = this.f45386e;
        State state2 = State.PING_SCHEDULED;
        if (state == state2) {
            this.f45386e = State.PING_DELAYED;
        } else if (state == State.PING_SENT || state == State.IDLE_AND_PING_SENT) {
            ScheduledFuture<?> scheduledFuture = this.f45387f;
            boolean z10 = false;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            if (this.f45386e == State.IDLE_AND_PING_SENT) {
                this.f45386e = State.IDLE;
                return;
            }
            this.f45386e = state2;
            if (this.f45388g == null) {
                z10 = true;
            }
            com.google.common.base.o.u(z10, "There should be no outstanding pingFuture");
            this.f45388g = this.f45382a.schedule(this.f45390i, this.f45391j, TimeUnit.NANOSECONDS);
        }
    }

    public synchronized void n() {
        State state = this.f45386e;
        if (state == State.IDLE) {
            this.f45386e = State.PING_SCHEDULED;
            if (this.f45388g == null) {
                ScheduledExecutorService scheduledExecutorService = this.f45382a;
                Runnable runnable = this.f45390i;
                long j10 = this.f45391j;
                com.google.common.base.s sVar = this.f45383b;
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                this.f45388g = scheduledExecutorService.schedule(runnable, j10 - sVar.d(timeUnit), timeUnit);
            }
        } else if (state == State.IDLE_AND_PING_SENT) {
            this.f45386e = State.PING_SENT;
        }
    }

    public synchronized void o() {
        if (this.f45385d) {
            return;
        }
        State state = this.f45386e;
        if (state == State.PING_SCHEDULED || state == State.PING_DELAYED) {
            this.f45386e = State.IDLE;
        }
        if (this.f45386e == State.PING_SENT) {
            this.f45386e = State.IDLE_AND_PING_SENT;
        }
    }

    public synchronized void p() {
        if (this.f45385d) {
            n();
        }
    }

    public synchronized void q() {
        State state = this.f45386e;
        State state2 = State.DISCONNECTED;
        if (state != state2) {
            this.f45386e = state2;
            ScheduledFuture<?> scheduledFuture = this.f45387f;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            ScheduledFuture<?> scheduledFuture2 = this.f45388g;
            if (scheduledFuture2 != null) {
                scheduledFuture2.cancel(false);
                this.f45388g = null;
            }
        }
    }

    KeepAliveManager(d dVar, ScheduledExecutorService scheduledExecutorService, com.google.common.base.s sVar, long j10, long j11, boolean z10) {
        this.f45386e = State.IDLE;
        this.f45389h = new y0(new a());
        this.f45390i = new y0(new b());
        this.f45384c = (d) com.google.common.base.o.o(dVar, "keepAlivePinger");
        this.f45382a = (ScheduledExecutorService) com.google.common.base.o.o(scheduledExecutorService, "scheduler");
        this.f45383b = (com.google.common.base.s) com.google.common.base.o.o(sVar, "stopwatch");
        this.f45391j = j10;
        this.f45392k = j11;
        this.f45385d = z10;
        sVar.f().g();
    }

    /* loaded from: classes5.dex */
    public static final class c implements d {

        /* renamed from: a  reason: collision with root package name */
        private final u f45395a;

        public c(u uVar) {
            this.f45395a = uVar;
        }

        @Override // io.grpc.internal.KeepAliveManager.d
        public void a() {
            this.f45395a.d(new a(), com.google.common.util.concurrent.g.a());
        }

        @Override // io.grpc.internal.KeepAliveManager.d
        public void b() {
            this.f45395a.b(Status.f45254u.q("Keepalive failed. The connection is likely gone"));
        }

        /* loaded from: classes5.dex */
        class a implements r.a {
            a() {
            }

            @Override // io.grpc.internal.r.a
            public void a(Throwable th2) {
                c.this.f45395a.b(Status.f45254u.q("Keepalive failed. The connection is likely gone"));
            }

            @Override // io.grpc.internal.r.a
            public void b(long j10) {
            }
        }
    }
}
