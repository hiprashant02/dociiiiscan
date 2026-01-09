package io.grpc.internal;

import io.grpc.Context;
import io.grpc.MethodDescriptor;
import io.grpc.Status;
import io.grpc.f;
import io.grpc.internal.ClientStreamListener;
import io.grpc.internal.d1;
import io.grpc.internal.d2;
import io.grpc.k;
import io.grpc.p0;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ClientCallImpl.java */
/* loaded from: classes5.dex */
public final class p<ReqT, RespT> extends io.grpc.f<ReqT, RespT> {

    /* renamed from: t  reason: collision with root package name */
    private static final Logger f45858t = Logger.getLogger(p.class.getName());

    /* renamed from: u  reason: collision with root package name */
    private static final byte[] f45859u = "gzip".getBytes(Charset.forName("US-ASCII"));

    /* renamed from: a  reason: collision with root package name */
    private final MethodDescriptor<ReqT, RespT> f45860a;

    /* renamed from: b  reason: collision with root package name */
    private final rj.d f45861b;

    /* renamed from: c  reason: collision with root package name */
    private final Executor f45862c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f45863d;

    /* renamed from: e  reason: collision with root package name */
    private final m f45864e;

    /* renamed from: f  reason: collision with root package name */
    private final Context f45865f;

    /* renamed from: g  reason: collision with root package name */
    private volatile ScheduledFuture<?> f45866g;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f45867h;

    /* renamed from: i  reason: collision with root package name */
    private io.grpc.c f45868i;

    /* renamed from: j  reason: collision with root package name */
    private q f45869j;

    /* renamed from: k  reason: collision with root package name */
    private volatile boolean f45870k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f45871l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f45872m;

    /* renamed from: n  reason: collision with root package name */
    private final e f45873n;

    /* renamed from: p  reason: collision with root package name */
    private final ScheduledExecutorService f45875p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f45876q;

    /* renamed from: o  reason: collision with root package name */
    private final p<ReqT, RespT>.f f45874o = new f();

    /* renamed from: r  reason: collision with root package name */
    private io.grpc.s f45877r = io.grpc.s.c();

    /* renamed from: s  reason: collision with root package name */
    private io.grpc.n f45878s = io.grpc.n.a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ClientCallImpl.java */
    /* loaded from: classes5.dex */
    public class b extends w {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ f.a f45879b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(f.a aVar) {
            super(p.this.f45865f);
            this.f45879b = aVar;
        }

        @Override // io.grpc.internal.w
        public void a() {
            p pVar = p.this;
            pVar.r(this.f45879b, io.grpc.p.a(pVar.f45865f), new io.grpc.p0());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ClientCallImpl.java */
    /* loaded from: classes5.dex */
    public class c extends w {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ f.a f45881b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f45882c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(f.a aVar, String str) {
            super(p.this.f45865f);
            this.f45881b = aVar;
            this.f45882c = str;
        }

        @Override // io.grpc.internal.w
        public void a() {
            p.this.r(this.f45881b, Status.f45253t.q(String.format("Unable to find compressor by name %s", this.f45882c)), new io.grpc.p0());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ClientCallImpl.java */
    /* loaded from: classes5.dex */
    public class d implements ClientStreamListener {

        /* renamed from: a  reason: collision with root package name */
        private final f.a<RespT> f45884a;

        /* renamed from: b  reason: collision with root package name */
        private Status f45885b;

        /* compiled from: ClientCallImpl.java */
        /* loaded from: classes5.dex */
        final class a extends w {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ rj.b f45887b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ io.grpc.p0 f45888c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(rj.b bVar, io.grpc.p0 p0Var) {
                super(p.this.f45865f);
                this.f45887b = bVar;
                this.f45888c = p0Var;
            }

            private void b() {
                if (d.this.f45885b != null) {
                    return;
                }
                try {
                    d.this.f45884a.b(this.f45888c);
                } catch (Throwable th2) {
                    d.this.h(Status.f45240g.p(th2).q("Failed to read headers"));
                }
            }

            @Override // io.grpc.internal.w
            public void a() {
                rj.c.g("ClientCall$Listener.headersRead", p.this.f45861b);
                rj.c.d(this.f45887b);
                try {
                    b();
                } finally {
                    rj.c.i("ClientCall$Listener.headersRead", p.this.f45861b);
                }
            }
        }

        /* compiled from: ClientCallImpl.java */
        /* loaded from: classes5.dex */
        final class b extends w {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ rj.b f45890b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ d2.a f45891c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(rj.b bVar, d2.a aVar) {
                super(p.this.f45865f);
                this.f45890b = bVar;
                this.f45891c = aVar;
            }

            private void b() {
                if (d.this.f45885b != null) {
                    GrpcUtil.d(this.f45891c);
                    return;
                }
                while (true) {
                    try {
                        InputStream next = this.f45891c.next();
                        if (next != null) {
                            d.this.f45884a.c(p.this.f45860a.i(next));
                            next.close();
                        } else {
                            return;
                        }
                    } catch (Throwable th2) {
                        GrpcUtil.d(this.f45891c);
                        d.this.h(Status.f45240g.p(th2).q("Failed to read message."));
                        return;
                    }
                }
            }

            @Override // io.grpc.internal.w
            public void a() {
                rj.c.g("ClientCall$Listener.messagesAvailable", p.this.f45861b);
                rj.c.d(this.f45890b);
                try {
                    b();
                } finally {
                    rj.c.i("ClientCall$Listener.messagesAvailable", p.this.f45861b);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: ClientCallImpl.java */
        /* loaded from: classes5.dex */
        public final class c extends w {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ rj.b f45893b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ Status f45894c;

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ io.grpc.p0 f45895d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(rj.b bVar, Status status, io.grpc.p0 p0Var) {
                super(p.this.f45865f);
                this.f45893b = bVar;
                this.f45894c = status;
                this.f45895d = p0Var;
            }

            private void b() {
                Status status = this.f45894c;
                io.grpc.p0 p0Var = this.f45895d;
                if (d.this.f45885b != null) {
                    status = d.this.f45885b;
                    p0Var = new io.grpc.p0();
                }
                p.this.f45870k = true;
                try {
                    d dVar = d.this;
                    p.this.r(dVar.f45884a, status, p0Var);
                } finally {
                    p.this.x();
                    p.this.f45864e.a(status.o());
                }
            }

            @Override // io.grpc.internal.w
            public void a() {
                rj.c.g("ClientCall$Listener.onClose", p.this.f45861b);
                rj.c.d(this.f45893b);
                try {
                    b();
                } finally {
                    rj.c.i("ClientCall$Listener.onClose", p.this.f45861b);
                }
            }
        }

        /* compiled from: ClientCallImpl.java */
        /* renamed from: io.grpc.internal.p$d$d  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        final class C0588d extends w {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ rj.b f45897b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0588d(rj.b bVar) {
                super(p.this.f45865f);
                this.f45897b = bVar;
            }

            private void b() {
                if (d.this.f45885b != null) {
                    return;
                }
                try {
                    d.this.f45884a.d();
                } catch (Throwable th2) {
                    d.this.h(Status.f45240g.p(th2).q("Failed to call onReady."));
                }
            }

            @Override // io.grpc.internal.w
            public void a() {
                rj.c.g("ClientCall$Listener.onReady", p.this.f45861b);
                rj.c.d(this.f45897b);
                try {
                    b();
                } finally {
                    rj.c.i("ClientCall$Listener.onReady", p.this.f45861b);
                }
            }
        }

        public d(f.a<RespT> aVar) {
            this.f45884a = (f.a) com.google.common.base.o.o(aVar, "observer");
        }

        private void g(Status status, ClientStreamListener.RpcProgress rpcProgress, io.grpc.p0 p0Var) {
            io.grpc.q s10 = p.this.s();
            if (status.m() == Status.Code.CANCELLED && s10 != null && s10.g()) {
                t0 t0Var = new t0();
                p.this.f45869j.k(t0Var);
                Status status2 = Status.f45243j;
                status = status2.e("ClientCall was cancelled at or after deadline. " + t0Var);
                p0Var = new io.grpc.p0();
            }
            p.this.f45862c.execute(new c(rj.c.e(), status, p0Var));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void h(Status status) {
            this.f45885b = status;
            p.this.f45869j.e(status);
        }

        @Override // io.grpc.internal.d2
        public void a(d2.a aVar) {
            rj.c.g("ClientStreamListener.messagesAvailable", p.this.f45861b);
            try {
                p.this.f45862c.execute(new b(rj.c.e(), aVar));
            } finally {
                rj.c.i("ClientStreamListener.messagesAvailable", p.this.f45861b);
            }
        }

        @Override // io.grpc.internal.ClientStreamListener
        public void b(io.grpc.p0 p0Var) {
            rj.c.g("ClientStreamListener.headersRead", p.this.f45861b);
            try {
                p.this.f45862c.execute(new a(rj.c.e(), p0Var));
            } finally {
                rj.c.i("ClientStreamListener.headersRead", p.this.f45861b);
            }
        }

        @Override // io.grpc.internal.ClientStreamListener
        public void c(Status status, ClientStreamListener.RpcProgress rpcProgress, io.grpc.p0 p0Var) {
            rj.c.g("ClientStreamListener.closed", p.this.f45861b);
            try {
                g(status, rpcProgress, p0Var);
            } finally {
                rj.c.i("ClientStreamListener.closed", p.this.f45861b);
            }
        }

        @Override // io.grpc.internal.d2
        public void onReady() {
            if (p.this.f45860a.e().clientSendsOneMessage()) {
                return;
            }
            rj.c.g("ClientStreamListener.onReady", p.this.f45861b);
            try {
                p.this.f45862c.execute(new C0588d(rj.c.e()));
            } finally {
                rj.c.i("ClientStreamListener.onReady", p.this.f45861b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ClientCallImpl.java */
    /* loaded from: classes5.dex */
    public interface e {
        q a(MethodDescriptor<?, ?> methodDescriptor, io.grpc.c cVar, io.grpc.p0 p0Var, Context context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ClientCallImpl.java */
    /* loaded from: classes5.dex */
    public final class f implements Context.a {
        private f() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ClientCallImpl.java */
    /* loaded from: classes5.dex */
    public class g implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final long f45900a;

        g(long j10) {
            this.f45900a = j10;
        }

        @Override // java.lang.Runnable
        public void run() {
            t0 t0Var = new t0();
            p.this.f45869j.k(t0Var);
            long abs = Math.abs(this.f45900a);
            TimeUnit timeUnit = TimeUnit.SECONDS;
            long nanos = abs / timeUnit.toNanos(1L);
            long abs2 = Math.abs(this.f45900a) % timeUnit.toNanos(1L);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("deadline exceeded after ");
            if (this.f45900a < 0) {
                sb2.append('-');
            }
            sb2.append(nanos);
            sb2.append(String.format(Locale.US, ".%09d", Long.valueOf(abs2)));
            sb2.append("s. ");
            sb2.append(t0Var);
            p.this.f45869j.e(Status.f45243j.e(sb2.toString()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public p(MethodDescriptor<ReqT, RespT> methodDescriptor, Executor executor, io.grpc.c cVar, e eVar, ScheduledExecutorService scheduledExecutorService, m mVar, io.grpc.a0 a0Var) {
        this.f45860a = methodDescriptor;
        rj.d b10 = rj.c.b(methodDescriptor.c(), System.identityHashCode(this));
        this.f45861b = b10;
        boolean z10 = true;
        if (executor == com.google.common.util.concurrent.g.a()) {
            this.f45862c = new v1();
            this.f45863d = true;
        } else {
            this.f45862c = new w1(executor);
            this.f45863d = false;
        }
        this.f45864e = mVar;
        this.f45865f = Context.e();
        if (methodDescriptor.e() != MethodDescriptor.MethodType.UNARY && methodDescriptor.e() != MethodDescriptor.MethodType.SERVER_STREAMING) {
            z10 = false;
        }
        this.f45867h = z10;
        this.f45868i = cVar;
        this.f45873n = eVar;
        this.f45875p = scheduledExecutorService;
        rj.c.c("ClientCall.<init>", b10);
    }

    private ScheduledFuture<?> C(io.grpc.q qVar) {
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        long i10 = qVar.i(timeUnit);
        return this.f45875p.schedule(new y0(new g(i10)), i10, timeUnit);
    }

    private void D(f.a<RespT> aVar, io.grpc.p0 p0Var) {
        boolean z10;
        io.grpc.m mVar;
        boolean z11 = true;
        if (this.f45869j == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.common.base.o.u(z10, "Already started");
        com.google.common.base.o.u(!this.f45871l, "call was cancelled");
        com.google.common.base.o.o(aVar, "observer");
        com.google.common.base.o.o(p0Var, "headers");
        if (this.f45865f.h()) {
            this.f45869j = h1.f45768a;
            this.f45862c.execute(new b(aVar));
            return;
        }
        p();
        String b10 = this.f45868i.b();
        if (b10 != null) {
            mVar = this.f45878s.b(b10);
            if (mVar == null) {
                this.f45869j = h1.f45768a;
                this.f45862c.execute(new c(aVar, b10));
                return;
            }
        } else {
            mVar = k.b.f46247a;
        }
        w(p0Var, this.f45877r, mVar, this.f45876q);
        io.grpc.q s10 = s();
        if (s10 == null || !s10.g()) {
            z11 = false;
        }
        if (!z11) {
            u(s10, this.f45865f.g(), this.f45868i.d());
            this.f45869j = this.f45873n.a(this.f45860a, this.f45868i, p0Var, this.f45865f);
        } else {
            this.f45869j = new d0(Status.f45243j.q("ClientCall started after deadline exceeded: " + s10), GrpcUtil.f(this.f45868i, p0Var, 0, false));
        }
        if (this.f45863d) {
            this.f45869j.h();
        }
        if (this.f45868i.a() != null) {
            this.f45869j.j(this.f45868i.a());
        }
        if (this.f45868i.f() != null) {
            this.f45869j.c(this.f45868i.f().intValue());
        }
        if (this.f45868i.g() != null) {
            this.f45869j.d(this.f45868i.g().intValue());
        }
        if (s10 != null) {
            this.f45869j.n(s10);
        }
        this.f45869j.a(mVar);
        boolean z12 = this.f45876q;
        if (z12) {
            this.f45869j.i(z12);
        }
        this.f45869j.f(this.f45877r);
        this.f45864e.b();
        this.f45869j.o(new d(aVar));
        this.f45865f.a(this.f45874o, com.google.common.util.concurrent.g.a());
        if (s10 != null && !s10.equals(this.f45865f.g()) && this.f45875p != null) {
            this.f45866g = C(s10);
        }
        if (this.f45870k) {
            x();
        }
    }

    private void p() {
        io.grpc.c s10;
        d1.b bVar = (d1.b) this.f45868i.h(d1.b.f45696g);
        if (bVar == null) {
            return;
        }
        Long l10 = bVar.f45697a;
        if (l10 != null) {
            io.grpc.q a10 = io.grpc.q.a(l10.longValue(), TimeUnit.NANOSECONDS);
            io.grpc.q d10 = this.f45868i.d();
            if (d10 == null || a10.compareTo(d10) < 0) {
                this.f45868i = this.f45868i.l(a10);
            }
        }
        Boolean bool = bVar.f45698b;
        if (bool != null) {
            if (bool.booleanValue()) {
                s10 = this.f45868i.r();
            } else {
                s10 = this.f45868i.s();
            }
            this.f45868i = s10;
        }
        if (bVar.f45699c != null) {
            Integer f10 = this.f45868i.f();
            if (f10 != null) {
                this.f45868i = this.f45868i.n(Math.min(f10.intValue(), bVar.f45699c.intValue()));
            } else {
                this.f45868i = this.f45868i.n(bVar.f45699c.intValue());
            }
        }
        if (bVar.f45700d != null) {
            Integer g10 = this.f45868i.g();
            if (g10 != null) {
                this.f45868i = this.f45868i.o(Math.min(g10.intValue(), bVar.f45700d.intValue()));
            } else {
                this.f45868i = this.f45868i.o(bVar.f45700d.intValue());
            }
        }
    }

    private void q(String str, Throwable th2) {
        Status q10;
        if (str == null && th2 == null) {
            th2 = new CancellationException("Cancelled without a message or cause");
            f45858t.log(Level.WARNING, "Cancelling without a message or cause is suboptimal", th2);
        }
        if (this.f45871l) {
            return;
        }
        this.f45871l = true;
        try {
            if (this.f45869j != null) {
                Status status = Status.f45240g;
                if (str != null) {
                    q10 = status.q(str);
                } else {
                    q10 = status.q("Call cancelled without message");
                }
                if (th2 != null) {
                    q10 = q10.p(th2);
                }
                this.f45869j.e(q10);
            }
        } finally {
            x();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(f.a<RespT> aVar, Status status, io.grpc.p0 p0Var) {
        aVar.a(status, p0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public io.grpc.q s() {
        return v(this.f45868i.d(), this.f45865f.g());
    }

    private void t() {
        boolean z10;
        if (this.f45869j != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.common.base.o.u(z10, "Not started");
        com.google.common.base.o.u(!this.f45871l, "call was cancelled");
        com.google.common.base.o.u(!this.f45872m, "call already half-closed");
        this.f45872m = true;
        this.f45869j.l();
    }

    private static void u(io.grpc.q qVar, io.grpc.q qVar2, io.grpc.q qVar3) {
        Logger logger = f45858t;
        if (logger.isLoggable(Level.FINE) && qVar != null && qVar.equals(qVar2)) {
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            StringBuilder sb2 = new StringBuilder(String.format("Call timeout set to '%d' ns, due to context deadline.", Long.valueOf(Math.max(0L, qVar.i(timeUnit)))));
            if (qVar3 == null) {
                sb2.append(" Explicit call timeout was not set.");
            } else {
                sb2.append(String.format(" Explicit call timeout was '%d' ns.", Long.valueOf(qVar3.i(timeUnit))));
            }
            logger.fine(sb2.toString());
        }
    }

    private static io.grpc.q v(io.grpc.q qVar, io.grpc.q qVar2) {
        if (qVar == null) {
            return qVar2;
        }
        if (qVar2 == null) {
            return qVar;
        }
        return qVar.h(qVar2);
    }

    static void w(io.grpc.p0 p0Var, io.grpc.s sVar, io.grpc.m mVar, boolean z10) {
        p0Var.e(GrpcUtil.f45346h);
        p0.g<String> gVar = GrpcUtil.f45342d;
        p0Var.e(gVar);
        if (mVar != k.b.f46247a) {
            p0Var.p(gVar, mVar.a());
        }
        p0.g<byte[]> gVar2 = GrpcUtil.f45343e;
        p0Var.e(gVar2);
        byte[] a10 = io.grpc.b0.a(sVar);
        if (a10.length != 0) {
            p0Var.p(gVar2, a10);
        }
        p0Var.e(GrpcUtil.f45344f);
        p0.g<byte[]> gVar3 = GrpcUtil.f45345g;
        p0Var.e(gVar3);
        if (z10) {
            p0Var.p(gVar3, f45859u);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        this.f45865f.i(this.f45874o);
        ScheduledFuture<?> scheduledFuture = this.f45866g;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
    }

    private void y(ReqT reqt) {
        boolean z10;
        if (this.f45869j != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.common.base.o.u(z10, "Not started");
        com.google.common.base.o.u(!this.f45871l, "call was cancelled");
        com.google.common.base.o.u(!this.f45872m, "call was half-closed");
        try {
            q qVar = this.f45869j;
            if (qVar instanceof s1) {
                ((s1) qVar).j0(reqt);
            } else {
                qVar.g(this.f45860a.j(reqt));
            }
            if (!this.f45867h) {
                this.f45869j.flush();
            }
        } catch (Error e10) {
            this.f45869j.e(Status.f45240g.q("Client sendMessage() failed with Error"));
            throw e10;
        } catch (RuntimeException e11) {
            this.f45869j.e(Status.f45240g.p(e11).q("Failed to stream message"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public p<ReqT, RespT> A(io.grpc.s sVar) {
        this.f45877r = sVar;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public p<ReqT, RespT> B(boolean z10) {
        this.f45876q = z10;
        return this;
    }

    @Override // io.grpc.f
    public void a(String str, Throwable th2) {
        rj.c.g("ClientCall.cancel", this.f45861b);
        try {
            q(str, th2);
        } finally {
            rj.c.i("ClientCall.cancel", this.f45861b);
        }
    }

    @Override // io.grpc.f
    public void b() {
        rj.c.g("ClientCall.halfClose", this.f45861b);
        try {
            t();
        } finally {
            rj.c.i("ClientCall.halfClose", this.f45861b);
        }
    }

    @Override // io.grpc.f
    public void c(int i10) {
        boolean z10;
        rj.c.g("ClientCall.request", this.f45861b);
        try {
            boolean z11 = true;
            if (this.f45869j != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            com.google.common.base.o.u(z10, "Not started");
            if (i10 < 0) {
                z11 = false;
            }
            com.google.common.base.o.e(z11, "Number requested must be non-negative");
            this.f45869j.b(i10);
        } finally {
            rj.c.i("ClientCall.request", this.f45861b);
        }
    }

    @Override // io.grpc.f
    public void d(ReqT reqt) {
        rj.c.g("ClientCall.sendMessage", this.f45861b);
        try {
            y(reqt);
        } finally {
            rj.c.i("ClientCall.sendMessage", this.f45861b);
        }
    }

    @Override // io.grpc.f
    public void e(f.a<RespT> aVar, io.grpc.p0 p0Var) {
        rj.c.g("ClientCall.start", this.f45861b);
        try {
            D(aVar, p0Var);
        } finally {
            rj.c.i("ClientCall.start", this.f45861b);
        }
    }

    public String toString() {
        return com.google.common.base.i.c(this).d("method", this.f45860a).toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public p<ReqT, RespT> z(io.grpc.n nVar) {
        this.f45878s = nVar;
        return this;
    }
}
