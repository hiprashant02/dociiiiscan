package io.grpc.internal;

import com.ironsource.b9;
import io.grpc.ChannelLogger;
import io.grpc.ConnectivityState;
import io.grpc.MethodDescriptor;
import io.grpc.Status;
import io.grpc.internal.ClientStreamListener;
import io.grpc.internal.e1;
import io.grpc.internal.k;
import io.grpc.internal.s;
import io.grpc.y0;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InternalSubchannel.java */
/* loaded from: classes5.dex */
public final class u0 implements io.grpc.c0<Object>, g2 {

    /* renamed from: a  reason: collision with root package name */
    private final io.grpc.d0 f46077a;

    /* renamed from: b  reason: collision with root package name */
    private final String f46078b;

    /* renamed from: c  reason: collision with root package name */
    private final String f46079c;

    /* renamed from: d  reason: collision with root package name */
    private final k.a f46080d;

    /* renamed from: e  reason: collision with root package name */
    private final j f46081e;

    /* renamed from: f  reason: collision with root package name */
    private final s f46082f;

    /* renamed from: g  reason: collision with root package name */
    private final ScheduledExecutorService f46083g;

    /* renamed from: h  reason: collision with root package name */
    private final io.grpc.z f46084h;

    /* renamed from: i  reason: collision with root package name */
    private final io.grpc.internal.m f46085i;

    /* renamed from: j  reason: collision with root package name */
    private final o f46086j;

    /* renamed from: k  reason: collision with root package name */
    private final ChannelLogger f46087k;

    /* renamed from: l  reason: collision with root package name */
    private final io.grpc.y0 f46088l;

    /* renamed from: m  reason: collision with root package name */
    private final k f46089m;

    /* renamed from: n  reason: collision with root package name */
    private volatile List<io.grpc.u> f46090n;

    /* renamed from: o  reason: collision with root package name */
    private io.grpc.internal.k f46091o;

    /* renamed from: p  reason: collision with root package name */
    private final com.google.common.base.s f46092p;

    /* renamed from: q  reason: collision with root package name */
    private y0.c f46093q;

    /* renamed from: r  reason: collision with root package name */
    private y0.c f46094r;

    /* renamed from: s  reason: collision with root package name */
    private e1 f46095s;

    /* renamed from: v  reason: collision with root package name */
    private u f46098v;

    /* renamed from: w  reason: collision with root package name */
    private volatile e1 f46099w;

    /* renamed from: y  reason: collision with root package name */
    private Status f46101y;

    /* renamed from: t  reason: collision with root package name */
    private final Collection<u> f46096t = new ArrayList();

    /* renamed from: u  reason: collision with root package name */
    private final s0<u> f46097u = new a();

    /* renamed from: x  reason: collision with root package name */
    private volatile io.grpc.o f46100x = io.grpc.o.a(ConnectivityState.IDLE);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InternalSubchannel.java */
    /* loaded from: classes5.dex */
    public class a extends s0<u> {
        a() {
        }

        @Override // io.grpc.internal.s0
        protected void b() {
            u0.this.f46081e.a(u0.this);
        }

        @Override // io.grpc.internal.s0
        protected void c() {
            u0.this.f46081e.b(u0.this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InternalSubchannel.java */
    /* loaded from: classes5.dex */
    public class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            u0.this.f46093q = null;
            u0.this.f46087k.a(ChannelLogger.ChannelLogLevel.INFO, "CONNECTING after backoff");
            u0.this.N(ConnectivityState.CONNECTING);
            u0.this.T();
        }
    }

    /* compiled from: InternalSubchannel.java */
    /* loaded from: classes5.dex */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.this.f46100x.c() == ConnectivityState.IDLE) {
                u0.this.f46087k.a(ChannelLogger.ChannelLogLevel.INFO, "CONNECTING as requested");
                u0.this.N(ConnectivityState.CONNECTING);
                u0.this.T();
            }
        }
    }

    /* compiled from: InternalSubchannel.java */
    /* loaded from: classes5.dex */
    class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f46105a;

        /* compiled from: InternalSubchannel.java */
        /* loaded from: classes5.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                e1 e1Var = u0.this.f46095s;
                u0.this.f46094r = null;
                u0.this.f46095s = null;
                e1Var.f(Status.f45254u.q("InternalSubchannel closed transport due to address change"));
            }
        }

        d(List list) {
            this.f46105a = list;
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0094  */
        /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                r7 = this;
                io.grpc.internal.u0 r0 = io.grpc.internal.u0.this
                io.grpc.internal.u0$k r0 = io.grpc.internal.u0.I(r0)
                java.net.SocketAddress r0 = r0.a()
                io.grpc.internal.u0 r1 = io.grpc.internal.u0.this
                io.grpc.internal.u0$k r1 = io.grpc.internal.u0.I(r1)
                java.util.List r2 = r7.f46105a
                r1.h(r2)
                io.grpc.internal.u0 r1 = io.grpc.internal.u0.this
                java.util.List r2 = r7.f46105a
                io.grpc.internal.u0.J(r1, r2)
                io.grpc.internal.u0 r1 = io.grpc.internal.u0.this
                io.grpc.o r1 = io.grpc.internal.u0.i(r1)
                io.grpc.ConnectivityState r1 = r1.c()
                io.grpc.ConnectivityState r2 = io.grpc.ConnectivityState.READY
                r3 = 0
                if (r1 == r2) goto L39
                io.grpc.internal.u0 r1 = io.grpc.internal.u0.this
                io.grpc.o r1 = io.grpc.internal.u0.i(r1)
                io.grpc.ConnectivityState r1 = r1.c()
                io.grpc.ConnectivityState r4 = io.grpc.ConnectivityState.CONNECTING
                if (r1 != r4) goto L91
            L39:
                io.grpc.internal.u0 r1 = io.grpc.internal.u0.this
                io.grpc.internal.u0$k r1 = io.grpc.internal.u0.I(r1)
                boolean r0 = r1.g(r0)
                if (r0 != 0) goto L91
                io.grpc.internal.u0 r0 = io.grpc.internal.u0.this
                io.grpc.o r0 = io.grpc.internal.u0.i(r0)
                io.grpc.ConnectivityState r0 = r0.c()
                if (r0 != r2) goto L6d
                io.grpc.internal.u0 r0 = io.grpc.internal.u0.this
                io.grpc.internal.e1 r0 = io.grpc.internal.u0.j(r0)
                io.grpc.internal.u0 r1 = io.grpc.internal.u0.this
                io.grpc.internal.u0.k(r1, r3)
                io.grpc.internal.u0 r1 = io.grpc.internal.u0.this
                io.grpc.internal.u0$k r1 = io.grpc.internal.u0.I(r1)
                r1.f()
                io.grpc.internal.u0 r1 = io.grpc.internal.u0.this
                io.grpc.ConnectivityState r2 = io.grpc.ConnectivityState.IDLE
                io.grpc.internal.u0.E(r1, r2)
                goto L92
            L6d:
                io.grpc.internal.u0 r0 = io.grpc.internal.u0.this
                io.grpc.internal.u r0 = io.grpc.internal.u0.l(r0)
                io.grpc.Status r1 = io.grpc.Status.f45254u
                java.lang.String r2 = "InternalSubchannel closed pending transport due to address change"
                io.grpc.Status r1 = r1.q(r2)
                r0.f(r1)
                io.grpc.internal.u0 r0 = io.grpc.internal.u0.this
                io.grpc.internal.u0.m(r0, r3)
                io.grpc.internal.u0 r0 = io.grpc.internal.u0.this
                io.grpc.internal.u0$k r0 = io.grpc.internal.u0.I(r0)
                r0.f()
                io.grpc.internal.u0 r0 = io.grpc.internal.u0.this
                io.grpc.internal.u0.F(r0)
            L91:
                r0 = r3
            L92:
                if (r0 == 0) goto Le1
                io.grpc.internal.u0 r1 = io.grpc.internal.u0.this
                io.grpc.y0$c r1 = io.grpc.internal.u0.n(r1)
                if (r1 == 0) goto Lc0
                io.grpc.internal.u0 r1 = io.grpc.internal.u0.this
                io.grpc.internal.e1 r1 = io.grpc.internal.u0.p(r1)
                io.grpc.Status r2 = io.grpc.Status.f45254u
                java.lang.String r4 = "InternalSubchannel closed transport early due to address change"
                io.grpc.Status r2 = r2.q(r4)
                r1.f(r2)
                io.grpc.internal.u0 r1 = io.grpc.internal.u0.this
                io.grpc.y0$c r1 = io.grpc.internal.u0.n(r1)
                r1.a()
                io.grpc.internal.u0 r1 = io.grpc.internal.u0.this
                io.grpc.internal.u0.o(r1, r3)
                io.grpc.internal.u0 r1 = io.grpc.internal.u0.this
                io.grpc.internal.u0.q(r1, r3)
            Lc0:
                io.grpc.internal.u0 r1 = io.grpc.internal.u0.this
                io.grpc.internal.u0.q(r1, r0)
                io.grpc.internal.u0 r0 = io.grpc.internal.u0.this
                io.grpc.y0 r1 = io.grpc.internal.u0.s(r0)
                io.grpc.internal.u0$d$a r2 = new io.grpc.internal.u0$d$a
                r2.<init>()
                r3 = 5
                java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.SECONDS
                io.grpc.internal.u0 r6 = io.grpc.internal.u0.this
                java.util.concurrent.ScheduledExecutorService r6 = io.grpc.internal.u0.r(r6)
                io.grpc.y0$c r1 = r1.c(r2, r3, r5, r6)
                io.grpc.internal.u0.o(r0, r1)
            Le1:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.grpc.internal.u0.d.run():void");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InternalSubchannel.java */
    /* loaded from: classes5.dex */
    public class e implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Status f46108a;

        e(Status status) {
            this.f46108a = status;
        }

        @Override // java.lang.Runnable
        public void run() {
            ConnectivityState c10 = u0.this.f46100x.c();
            ConnectivityState connectivityState = ConnectivityState.SHUTDOWN;
            if (c10 == connectivityState) {
                return;
            }
            u0.this.f46101y = this.f46108a;
            e1 e1Var = u0.this.f46099w;
            u uVar = u0.this.f46098v;
            u0.this.f46099w = null;
            u0.this.f46098v = null;
            u0.this.N(connectivityState);
            u0.this.f46089m.f();
            if (u0.this.f46096t.isEmpty()) {
                u0.this.P();
            }
            u0.this.K();
            if (u0.this.f46094r != null) {
                u0.this.f46094r.a();
                u0.this.f46095s.f(this.f46108a);
                u0.this.f46094r = null;
                u0.this.f46095s = null;
            }
            if (e1Var != null) {
                e1Var.f(this.f46108a);
            }
            if (uVar != null) {
                uVar.f(this.f46108a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InternalSubchannel.java */
    /* loaded from: classes5.dex */
    public class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            u0.this.f46087k.a(ChannelLogger.ChannelLogLevel.INFO, "Terminated");
            u0.this.f46081e.d(u0.this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InternalSubchannel.java */
    /* loaded from: classes5.dex */
    public class g implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ u f46111a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f46112b;

        g(u uVar, boolean z10) {
            this.f46111a = uVar;
            this.f46112b = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            u0.this.f46097u.e(this.f46111a, this.f46112b);
        }
    }

    /* compiled from: InternalSubchannel.java */
    /* loaded from: classes5.dex */
    class h implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Status f46114a;

        h(Status status) {
            this.f46114a = status;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (e1 e1Var : new ArrayList(u0.this.f46096t)) {
                e1Var.b(this.f46114a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InternalSubchannel.java */
    /* loaded from: classes5.dex */
    public static final class i extends i0 {

        /* renamed from: a  reason: collision with root package name */
        private final u f46116a;

        /* renamed from: b  reason: collision with root package name */
        private final io.grpc.internal.m f46117b;

        /* compiled from: InternalSubchannel.java */
        /* loaded from: classes5.dex */
        class a extends g0 {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ q f46118a;

            /* compiled from: InternalSubchannel.java */
            /* renamed from: io.grpc.internal.u0$i$a$a  reason: collision with other inner class name */
            /* loaded from: classes5.dex */
            class C0589a extends h0 {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ ClientStreamListener f46120a;

                C0589a(ClientStreamListener clientStreamListener) {
                    this.f46120a = clientStreamListener;
                }

                @Override // io.grpc.internal.h0, io.grpc.internal.ClientStreamListener
                public void c(Status status, ClientStreamListener.RpcProgress rpcProgress, io.grpc.p0 p0Var) {
                    i.this.f46117b.a(status.o());
                    super.c(status, rpcProgress, p0Var);
                }

                @Override // io.grpc.internal.h0
                protected ClientStreamListener d() {
                    return this.f46120a;
                }
            }

            a(q qVar) {
                this.f46118a = qVar;
            }

            @Override // io.grpc.internal.g0, io.grpc.internal.q
            public void o(ClientStreamListener clientStreamListener) {
                i.this.f46117b.b();
                super.o(new C0589a(clientStreamListener));
            }

            @Override // io.grpc.internal.g0
            protected q p() {
                return this.f46118a;
            }
        }

        /* synthetic */ i(u uVar, io.grpc.internal.m mVar, a aVar) {
            this(uVar, mVar);
        }

        @Override // io.grpc.internal.i0
        protected u a() {
            return this.f46116a;
        }

        @Override // io.grpc.internal.i0, io.grpc.internal.r
        public q e(MethodDescriptor<?, ?> methodDescriptor, io.grpc.p0 p0Var, io.grpc.c cVar, io.grpc.j[] jVarArr) {
            return new a(super.e(methodDescriptor, p0Var, cVar, jVarArr));
        }

        private i(u uVar, io.grpc.internal.m mVar) {
            this.f46116a = uVar;
            this.f46117b = mVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InternalSubchannel.java */
    /* loaded from: classes5.dex */
    public static abstract class j {
        abstract void a(u0 u0Var);

        abstract void b(u0 u0Var);

        abstract void c(u0 u0Var, io.grpc.o oVar);

        abstract void d(u0 u0Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InternalSubchannel.java */
    /* loaded from: classes5.dex */
    public static final class k {

        /* renamed from: a  reason: collision with root package name */
        private List<io.grpc.u> f46122a;

        /* renamed from: b  reason: collision with root package name */
        private int f46123b;

        /* renamed from: c  reason: collision with root package name */
        private int f46124c;

        public k(List<io.grpc.u> list) {
            this.f46122a = list;
        }

        public SocketAddress a() {
            return this.f46122a.get(this.f46123b).a().get(this.f46124c);
        }

        public io.grpc.a b() {
            return this.f46122a.get(this.f46123b).b();
        }

        public void c() {
            int i10 = this.f46124c + 1;
            this.f46124c = i10;
            if (i10 >= this.f46122a.get(this.f46123b).a().size()) {
                this.f46123b++;
                this.f46124c = 0;
            }
        }

        public boolean d() {
            if (this.f46123b == 0 && this.f46124c == 0) {
                return true;
            }
            return false;
        }

        public boolean e() {
            if (this.f46123b < this.f46122a.size()) {
                return true;
            }
            return false;
        }

        public void f() {
            this.f46123b = 0;
            this.f46124c = 0;
        }

        public boolean g(SocketAddress socketAddress) {
            for (int i10 = 0; i10 < this.f46122a.size(); i10++) {
                int indexOf = this.f46122a.get(i10).a().indexOf(socketAddress);
                if (indexOf != -1) {
                    this.f46123b = i10;
                    this.f46124c = indexOf;
                    return true;
                }
            }
            return false;
        }

        public void h(List<io.grpc.u> list) {
            this.f46122a = list;
            f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: InternalSubchannel.java */
    /* loaded from: classes5.dex */
    public class l implements e1.a {

        /* renamed from: a  reason: collision with root package name */
        final u f46125a;

        /* renamed from: b  reason: collision with root package name */
        final SocketAddress f46126b;

        /* renamed from: c  reason: collision with root package name */
        boolean f46127c = false;

        /* compiled from: InternalSubchannel.java */
        /* loaded from: classes5.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean z10;
                u0.this.f46091o = null;
                if (u0.this.f46101y == null) {
                    u uVar = u0.this.f46098v;
                    l lVar = l.this;
                    u uVar2 = lVar.f46125a;
                    if (uVar == uVar2) {
                        u0.this.f46099w = uVar2;
                        u0.this.f46098v = null;
                        u0.this.N(ConnectivityState.READY);
                        return;
                    }
                    return;
                }
                if (u0.this.f46099w == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                com.google.common.base.o.u(z10, "Unexpected non-null activeTransport");
                l lVar2 = l.this;
                lVar2.f46125a.f(u0.this.f46101y);
            }
        }

        /* compiled from: InternalSubchannel.java */
        /* loaded from: classes5.dex */
        class b implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Status f46130a;

            b(Status status) {
                this.f46130a = status;
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean z10;
                if (u0.this.f46100x.c() != ConnectivityState.SHUTDOWN) {
                    e1 e1Var = u0.this.f46099w;
                    l lVar = l.this;
                    if (e1Var == lVar.f46125a) {
                        u0.this.f46099w = null;
                        u0.this.f46089m.f();
                        u0.this.N(ConnectivityState.IDLE);
                        return;
                    }
                    u uVar = u0.this.f46098v;
                    l lVar2 = l.this;
                    if (uVar == lVar2.f46125a) {
                        if (u0.this.f46100x.c() == ConnectivityState.CONNECTING) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        com.google.common.base.o.w(z10, "Expected state is CONNECTING, actual state is %s", u0.this.f46100x.c());
                        u0.this.f46089m.c();
                        if (!u0.this.f46089m.e()) {
                            u0.this.f46098v = null;
                            u0.this.f46089m.f();
                            u0.this.S(this.f46130a);
                            return;
                        }
                        u0.this.T();
                    }
                }
            }
        }

        /* compiled from: InternalSubchannel.java */
        /* loaded from: classes5.dex */
        class c implements Runnable {
            c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                u0.this.f46096t.remove(l.this.f46125a);
                if (u0.this.f46100x.c() == ConnectivityState.SHUTDOWN && u0.this.f46096t.isEmpty()) {
                    u0.this.P();
                }
            }
        }

        l(u uVar, SocketAddress socketAddress) {
            this.f46125a = uVar;
            this.f46126b = socketAddress;
        }

        @Override // io.grpc.internal.e1.a
        public void a(Status status) {
            u0.this.f46087k.b(ChannelLogger.ChannelLogLevel.INFO, "{0} SHUTDOWN with {1}", this.f46125a.c(), u0.this.R(status));
            this.f46127c = true;
            u0.this.f46088l.execute(new b(status));
        }

        @Override // io.grpc.internal.e1.a
        public void b() {
            u0.this.f46087k.a(ChannelLogger.ChannelLogLevel.INFO, "READY");
            u0.this.f46088l.execute(new a());
        }

        @Override // io.grpc.internal.e1.a
        public void c(boolean z10) {
            u0.this.Q(this.f46125a, z10);
        }

        @Override // io.grpc.internal.e1.a
        public void d() {
            com.google.common.base.o.u(this.f46127c, "transportShutdown() must be called before transportTerminated().");
            u0.this.f46087k.b(ChannelLogger.ChannelLogLevel.INFO, "{0} Terminated", this.f46125a.c());
            u0.this.f46084h.i(this.f46125a);
            u0.this.Q(this.f46125a, false);
            u0.this.f46088l.execute(new c());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: InternalSubchannel.java */
    /* loaded from: classes5.dex */
    public static final class m extends ChannelLogger {

        /* renamed from: a  reason: collision with root package name */
        io.grpc.d0 f46133a;

        m() {
        }

        @Override // io.grpc.ChannelLogger
        public void a(ChannelLogger.ChannelLogLevel channelLogLevel, String str) {
            n.d(this.f46133a, channelLogLevel, str);
        }

        @Override // io.grpc.ChannelLogger
        public void b(ChannelLogger.ChannelLogLevel channelLogLevel, String str, Object... objArr) {
            n.e(this.f46133a, channelLogLevel, str, objArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public u0(List<io.grpc.u> list, String str, String str2, k.a aVar, s sVar, ScheduledExecutorService scheduledExecutorService, com.google.common.base.u<com.google.common.base.s> uVar, io.grpc.y0 y0Var, j jVar, io.grpc.z zVar, io.grpc.internal.m mVar, o oVar, io.grpc.d0 d0Var, ChannelLogger channelLogger) {
        com.google.common.base.o.o(list, "addressGroups");
        com.google.common.base.o.e(!list.isEmpty(), "addressGroups is empty");
        L(list, "addressGroups contains null entry");
        List<io.grpc.u> unmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        this.f46090n = unmodifiableList;
        this.f46089m = new k(unmodifiableList);
        this.f46078b = str;
        this.f46079c = str2;
        this.f46080d = aVar;
        this.f46082f = sVar;
        this.f46083g = scheduledExecutorService;
        this.f46092p = uVar.get();
        this.f46088l = y0Var;
        this.f46081e = jVar;
        this.f46084h = zVar;
        this.f46085i = mVar;
        this.f46086j = (o) com.google.common.base.o.o(oVar, "channelTracer");
        this.f46077a = (io.grpc.d0) com.google.common.base.o.o(d0Var, "logId");
        this.f46087k = (ChannelLogger) com.google.common.base.o.o(channelLogger, "channelLogger");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K() {
        this.f46088l.d();
        y0.c cVar = this.f46093q;
        if (cVar != null) {
            cVar.a();
            this.f46093q = null;
            this.f46091o = null;
        }
    }

    private static void L(List<?> list, String str) {
        Iterator<?> it2 = list.iterator();
        while (it2.hasNext()) {
            com.google.common.base.o.o(it2.next(), str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N(ConnectivityState connectivityState) {
        this.f46088l.d();
        O(io.grpc.o.a(connectivityState));
    }

    private void O(io.grpc.o oVar) {
        boolean z10;
        this.f46088l.d();
        if (this.f46100x.c() != oVar.c()) {
            if (this.f46100x.c() != ConnectivityState.SHUTDOWN) {
                z10 = true;
            } else {
                z10 = false;
            }
            com.google.common.base.o.u(z10, "Cannot transition out of SHUTDOWN to " + oVar);
            this.f46100x = oVar;
            this.f46081e.c(this, oVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P() {
        this.f46088l.execute(new f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q(u uVar, boolean z10) {
        this.f46088l.execute(new g(uVar, z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String R(Status status) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(status.m());
        if (status.n() != null) {
            sb2.append("(");
            sb2.append(status.n());
            sb2.append(")");
        }
        if (status.l() != null) {
            sb2.append(b9.i.f23666d);
            sb2.append(status.l());
            sb2.append(b9.i.f23668e);
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S(Status status) {
        this.f46088l.d();
        O(io.grpc.o.b(status));
        if (this.f46091o == null) {
            this.f46091o = this.f46080d.get();
        }
        long a10 = this.f46091o.a();
        com.google.common.base.s sVar = this.f46092p;
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        long d10 = a10 - sVar.d(timeUnit);
        boolean z10 = false;
        this.f46087k.b(ChannelLogger.ChannelLogLevel.INFO, "TRANSIENT_FAILURE ({0}). Will reconnect after {1} ns", R(status), Long.valueOf(d10));
        if (this.f46093q == null) {
            z10 = true;
        }
        com.google.common.base.o.u(z10, "previous reconnectTask is not done");
        this.f46093q = this.f46088l.c(new b(), d10, timeUnit, this.f46083g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T() {
        boolean z10;
        InetSocketAddress inetSocketAddress;
        io.grpc.y yVar;
        this.f46088l.d();
        if (this.f46093q == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.common.base.o.u(z10, "Should have no reconnectTask scheduled");
        if (this.f46089m.d()) {
            this.f46092p.f().g();
        }
        SocketAddress a10 = this.f46089m.a();
        if (a10 instanceof io.grpc.y) {
            yVar = (io.grpc.y) a10;
            inetSocketAddress = yVar.c();
        } else {
            inetSocketAddress = a10;
            yVar = null;
        }
        io.grpc.a b10 = this.f46089m.b();
        String str = (String) b10.b(io.grpc.u.f46562d);
        s.a aVar = new s.a();
        if (str == null) {
            str = this.f46078b;
        }
        s.a g10 = aVar.e(str).f(b10).h(this.f46079c).g(yVar);
        m mVar = new m();
        mVar.f46133a = c();
        i iVar = new i(this.f46082f.M0(inetSocketAddress, g10, mVar), this.f46085i, null);
        mVar.f46133a = iVar.c();
        this.f46084h.c(iVar);
        this.f46098v = iVar;
        this.f46096t.add(iVar);
        Runnable g11 = iVar.g(new l(iVar, inetSocketAddress));
        if (g11 != null) {
            this.f46088l.b(g11);
        }
        this.f46087k.b(ChannelLogger.ChannelLogLevel.INFO, "Started transport {0}", mVar.f46133a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ConnectivityState M() {
        return this.f46100x.c();
    }

    public void U(List<io.grpc.u> list) {
        com.google.common.base.o.o(list, "newAddressGroups");
        L(list, "newAddressGroups contains null entry");
        com.google.common.base.o.e(!list.isEmpty(), "newAddressGroups is empty");
        this.f46088l.execute(new d(Collections.unmodifiableList(new ArrayList(list))));
    }

    @Override // io.grpc.internal.g2
    public r a() {
        e1 e1Var = this.f46099w;
        if (e1Var != null) {
            return e1Var;
        }
        this.f46088l.execute(new c());
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(Status status) {
        f(status);
        this.f46088l.execute(new h(status));
    }

    @Override // io.grpc.i0
    public io.grpc.d0 c() {
        return this.f46077a;
    }

    public void f(Status status) {
        this.f46088l.execute(new e(status));
    }

    public String toString() {
        return com.google.common.base.i.c(this).c("logId", this.f46077a.d()).d("addressGroups", this.f46090n).toString();
    }
}
