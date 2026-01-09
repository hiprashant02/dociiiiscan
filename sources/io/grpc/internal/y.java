package io.grpc.internal;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import io.grpc.Context;
import io.grpc.Status;
import io.grpc.f;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
/* compiled from: DelayedClientCall.java */
/* loaded from: classes5.dex */
public class y<ReqT, RespT> extends io.grpc.f<ReqT, RespT> {

    /* renamed from: j  reason: collision with root package name */
    private static final Logger f46163j = Logger.getLogger(y.class.getName());

    /* renamed from: k  reason: collision with root package name */
    private static final io.grpc.f<Object, Object> f46164k = new i();

    /* renamed from: a  reason: collision with root package name */
    private final ScheduledFuture<?> f46165a;

    /* renamed from: b  reason: collision with root package name */
    private final Executor f46166b;

    /* renamed from: c  reason: collision with root package name */
    private final Context f46167c;

    /* renamed from: d  reason: collision with root package name */
    private volatile boolean f46168d;

    /* renamed from: e  reason: collision with root package name */
    private f.a<RespT> f46169e;

    /* renamed from: f  reason: collision with root package name */
    private io.grpc.f<ReqT, RespT> f46170f;

    /* renamed from: g  reason: collision with root package name */
    private Status f46171g;

    /* renamed from: h  reason: collision with root package name */
    private List<Runnable> f46172h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    private k<RespT> f46173i;

    /* compiled from: DelayedClientCall.java */
    /* loaded from: classes5.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            y.this.m();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DelayedClientCall.java */
    /* loaded from: classes5.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ StringBuilder f46175a;

        b(StringBuilder sb2) {
            this.f46175a = sb2;
        }

        @Override // java.lang.Runnable
        public void run() {
            y.this.k(Status.f45243j.q(this.f46175a.toString()), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DelayedClientCall.java */
    /* loaded from: classes5.dex */
    public class c extends w {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ k f46177b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(k kVar) {
            super(y.this.f46167c);
            this.f46177b = kVar;
        }

        @Override // io.grpc.internal.w
        public void a() {
            this.f46177b.g();
        }
    }

    /* compiled from: DelayedClientCall.java */
    /* loaded from: classes5.dex */
    class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f.a f46179a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ io.grpc.p0 f46180b;

        d(f.a aVar, io.grpc.p0 p0Var) {
            this.f46179a = aVar;
            this.f46180b = p0Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            y.this.f46170f.e(this.f46179a, this.f46180b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DelayedClientCall.java */
    /* loaded from: classes5.dex */
    public class e implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Status f46182a;

        e(Status status) {
            this.f46182a = status;
        }

        @Override // java.lang.Runnable
        public void run() {
            y.this.f46170f.a(this.f46182a.n(), this.f46182a.l());
        }
    }

    /* compiled from: DelayedClientCall.java */
    /* loaded from: classes5.dex */
    class f implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Object f46184a;

        f(Object obj) {
            this.f46184a = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            y.this.f46170f.d(this.f46184a);
        }
    }

    /* compiled from: DelayedClientCall.java */
    /* loaded from: classes5.dex */
    class g implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f46186a;

        g(int i10) {
            this.f46186a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            y.this.f46170f.c(this.f46186a);
        }
    }

    /* compiled from: DelayedClientCall.java */
    /* loaded from: classes5.dex */
    class h implements Runnable {
        h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            y.this.f46170f.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DelayedClientCall.java */
    /* loaded from: classes5.dex */
    public final class j extends w {

        /* renamed from: b  reason: collision with root package name */
        final f.a<RespT> f46189b;

        /* renamed from: c  reason: collision with root package name */
        final Status f46190c;

        j(f.a<RespT> aVar, Status status) {
            super(y.this.f46167c);
            this.f46189b = aVar;
            this.f46190c = status;
        }

        @Override // io.grpc.internal.w
        public void a() {
            this.f46189b.a(this.f46190c, new io.grpc.p0());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DelayedClientCall.java */
    /* loaded from: classes5.dex */
    public static final class k<RespT> extends f.a<RespT> {

        /* renamed from: a  reason: collision with root package name */
        private final f.a<RespT> f46192a;

        /* renamed from: b  reason: collision with root package name */
        private volatile boolean f46193b;

        /* renamed from: c  reason: collision with root package name */
        private List<Runnable> f46194c = new ArrayList();

        /* compiled from: DelayedClientCall.java */
        /* loaded from: classes5.dex */
        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ io.grpc.p0 f46195a;

            a(io.grpc.p0 p0Var) {
                this.f46195a = p0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                k.this.f46192a.b(this.f46195a);
            }
        }

        /* compiled from: DelayedClientCall.java */
        /* loaded from: classes5.dex */
        class b implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Object f46197a;

            b(Object obj) {
                this.f46197a = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                k.this.f46192a.c(this.f46197a);
            }
        }

        /* compiled from: DelayedClientCall.java */
        /* loaded from: classes5.dex */
        class c implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Status f46199a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ io.grpc.p0 f46200b;

            c(Status status, io.grpc.p0 p0Var) {
                this.f46199a = status;
                this.f46200b = p0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                k.this.f46192a.a(this.f46199a, this.f46200b);
            }
        }

        /* compiled from: DelayedClientCall.java */
        /* loaded from: classes5.dex */
        class d implements Runnable {
            d() {
            }

            @Override // java.lang.Runnable
            public void run() {
                k.this.f46192a.d();
            }
        }

        public k(f.a<RespT> aVar) {
            this.f46192a = aVar;
        }

        private void f(Runnable runnable) {
            synchronized (this) {
                if (!this.f46193b) {
                    this.f46194c.add(runnable);
                } else {
                    runnable.run();
                }
            }
        }

        @Override // io.grpc.f.a
        public void a(Status status, io.grpc.p0 p0Var) {
            f(new c(status, p0Var));
        }

        @Override // io.grpc.f.a
        public void b(io.grpc.p0 p0Var) {
            if (this.f46193b) {
                this.f46192a.b(p0Var);
            } else {
                f(new a(p0Var));
            }
        }

        @Override // io.grpc.f.a
        public void c(RespT respt) {
            if (this.f46193b) {
                this.f46192a.c(respt);
            } else {
                f(new b(respt));
            }
        }

        @Override // io.grpc.f.a
        public void d() {
            if (this.f46193b) {
                this.f46192a.d();
            } else {
                f(new d());
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        void g() {
            List<Runnable> list;
            List arrayList = new ArrayList();
            while (true) {
                synchronized (this) {
                    if (this.f46194c.isEmpty()) {
                        this.f46194c = null;
                        this.f46193b = true;
                        return;
                    }
                    list = this.f46194c;
                    this.f46194c = arrayList;
                }
                for (Runnable runnable : list) {
                    runnable.run();
                }
                list.clear();
                arrayList = list;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public y(Executor executor, ScheduledExecutorService scheduledExecutorService, io.grpc.q qVar) {
        this.f46166b = (Executor) com.google.common.base.o.o(executor, "callExecutor");
        com.google.common.base.o.o(scheduledExecutorService, "scheduler");
        this.f46167c = Context.e();
        this.f46165a = n(scheduledExecutorService, qVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void k(Status status, boolean z10) {
        boolean z11;
        f.a<RespT> aVar;
        synchronized (this) {
            if (this.f46170f == null) {
                p(f46164k);
                aVar = this.f46169e;
                this.f46171g = status;
                z11 = false;
            } else if (z10) {
                return;
            } else {
                z11 = true;
                aVar = null;
            }
            if (z11) {
                l(new e(status));
            } else {
                if (aVar != null) {
                    this.f46166b.execute(new j(aVar, status));
                }
                m();
            }
            j();
        }
    }

    private void l(Runnable runnable) {
        synchronized (this) {
            if (!this.f46168d) {
                this.f46172h.add(runnable);
            } else {
                runnable.run();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
        r0 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
        if (r0.hasNext() == false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
        ((java.lang.Runnable) r0.next()).run();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m() {
        /*
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L5:
            monitor-enter(r3)
            java.util.List<java.lang.Runnable> r1 = r3.f46172h     // Catch: java.lang.Throwable -> L42
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L42
            if (r1 == 0) goto L24
            r0 = 0
            r3.f46172h = r0     // Catch: java.lang.Throwable -> L42
            r0 = 1
            r3.f46168d = r0     // Catch: java.lang.Throwable -> L42
            io.grpc.internal.y$k<RespT> r0 = r3.f46173i     // Catch: java.lang.Throwable -> L42
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L42
            if (r0 == 0) goto L23
            java.util.concurrent.Executor r1 = r3.f46166b
            io.grpc.internal.y$c r2 = new io.grpc.internal.y$c
            r2.<init>(r0)
            r1.execute(r2)
        L23:
            return
        L24:
            java.util.List<java.lang.Runnable> r1 = r3.f46172h     // Catch: java.lang.Throwable -> L42
            r3.f46172h = r0     // Catch: java.lang.Throwable -> L42
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L42
            java.util.Iterator r0 = r1.iterator()
        L2d:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L3d
            java.lang.Object r2 = r0.next()
            java.lang.Runnable r2 = (java.lang.Runnable) r2
            r2.run()
            goto L2d
        L3d:
            r1.clear()
            r0 = r1
            goto L5
        L42:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L42
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.grpc.internal.y.m():void");
    }

    private ScheduledFuture<?> n(ScheduledExecutorService scheduledExecutorService, io.grpc.q qVar) {
        io.grpc.q g10 = this.f46167c.g();
        if (qVar == null && g10 == null) {
            return null;
        }
        long j10 = Long.MAX_VALUE;
        if (qVar != null) {
            j10 = Math.min(Long.MAX_VALUE, qVar.i(TimeUnit.NANOSECONDS));
        }
        if (g10 != null) {
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            if (g10.i(timeUnit) < j10) {
                j10 = g10.i(timeUnit);
                Logger logger = f46163j;
                if (logger.isLoggable(Level.FINE)) {
                    StringBuilder sb2 = new StringBuilder(String.format("Call timeout set to '%d' ns, due to context deadline.", Long.valueOf(j10)));
                    if (qVar == null) {
                        sb2.append(" Explicit call timeout was not set.");
                    } else {
                        sb2.append(String.format(" Explicit call timeout was '%d' ns.", Long.valueOf(qVar.i(timeUnit))));
                    }
                    logger.fine(sb2.toString());
                }
            }
        }
        long abs = Math.abs(j10);
        TimeUnit timeUnit2 = TimeUnit.SECONDS;
        long nanos = abs / timeUnit2.toNanos(1L);
        long abs2 = Math.abs(j10) % timeUnit2.toNanos(1L);
        StringBuilder sb3 = new StringBuilder();
        if (j10 < 0) {
            sb3.append("ClientCall started after deadline exceeded. Deadline exceeded after -");
        } else {
            sb3.append("Deadline exceeded after ");
        }
        sb3.append(nanos);
        sb3.append(String.format(Locale.US, ".%09d", Long.valueOf(abs2)));
        sb3.append("s. ");
        return scheduledExecutorService.schedule(new b(sb3), j10, TimeUnit.NANOSECONDS);
    }

    private void p(io.grpc.f<ReqT, RespT> fVar) {
        boolean z10;
        io.grpc.f<ReqT, RespT> fVar2 = this.f46170f;
        if (fVar2 == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.common.base.o.w(z10, "realCall already set to %s", fVar2);
        ScheduledFuture<?> scheduledFuture = this.f46165a;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.f46170f = fVar;
    }

    @Override // io.grpc.f
    public final void a(String str, Throwable th2) {
        Status q10;
        Status status = Status.f45240g;
        if (str != null) {
            q10 = status.q(str);
        } else {
            q10 = status.q("Call cancelled without message");
        }
        if (th2 != null) {
            q10 = q10.p(th2);
        }
        k(q10, false);
    }

    @Override // io.grpc.f
    public final void b() {
        l(new h());
    }

    @Override // io.grpc.f
    public final void c(int i10) {
        if (this.f46168d) {
            this.f46170f.c(i10);
        } else {
            l(new g(i10));
        }
    }

    @Override // io.grpc.f
    public final void d(ReqT reqt) {
        if (this.f46168d) {
            this.f46170f.d(reqt);
        } else {
            l(new f(reqt));
        }
    }

    @Override // io.grpc.f
    public final void e(f.a<RespT> aVar, io.grpc.p0 p0Var) {
        boolean z10;
        Status status;
        boolean z11;
        if (this.f46169e == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.common.base.o.u(z10, "already started");
        synchronized (this) {
            this.f46169e = (f.a) com.google.common.base.o.o(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            status = this.f46171g;
            z11 = this.f46168d;
            if (!z11) {
                k<RespT> kVar = new k<>(aVar);
                this.f46173i = kVar;
                aVar = kVar;
            }
        }
        if (status != null) {
            this.f46166b.execute(new j(aVar, status));
        } else if (z11) {
            this.f46170f.e(aVar, p0Var);
        } else {
            l(new d(aVar, p0Var));
        }
    }

    public final Runnable o(io.grpc.f<ReqT, RespT> fVar) {
        synchronized (this) {
            if (this.f46170f != null) {
                return null;
            }
            p((io.grpc.f) com.google.common.base.o.o(fVar, "call"));
            return new a();
        }
    }

    public String toString() {
        return com.google.common.base.i.c(this).d("realCall", this.f46170f).toString();
    }

    /* compiled from: DelayedClientCall.java */
    /* loaded from: classes5.dex */
    class i extends io.grpc.f<Object, Object> {
        i() {
        }

        @Override // io.grpc.f
        public void b() {
        }

        @Override // io.grpc.f
        public void c(int i10) {
        }

        @Override // io.grpc.f
        public void d(Object obj) {
        }

        @Override // io.grpc.f
        public void a(String str, Throwable th2) {
        }

        @Override // io.grpc.f
        public void e(f.a<Object> aVar, io.grpc.p0 p0Var) {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void j() {
    }
}
