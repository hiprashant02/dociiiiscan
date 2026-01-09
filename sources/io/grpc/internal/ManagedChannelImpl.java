package io.grpc.internal;

import com.ironsource.b9;
import io.grpc.ChannelLogger;
import io.grpc.ConnectivityState;
import io.grpc.Context;
import io.grpc.InternalChannelz$ChannelTrace$Event;
import io.grpc.MethodDescriptor;
import io.grpc.Status;
import io.grpc.a;
import io.grpc.a0;
import io.grpc.f;
import io.grpc.internal.d1;
import io.grpc.internal.e1;
import io.grpc.internal.j;
import io.grpc.internal.k;
import io.grpc.internal.m;
import io.grpc.internal.p;
import io.grpc.internal.s1;
import io.grpc.internal.u0;
import io.grpc.j;
import io.grpc.k0;
import io.grpc.q0;
import io.grpc.y0;
import java.lang.Thread;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public final class ManagedChannelImpl extends io.grpc.n0 implements io.grpc.c0<Object> {

    /* renamed from: n0  reason: collision with root package name */
    static final Logger f45397n0 = Logger.getLogger(ManagedChannelImpl.class.getName());

    /* renamed from: o0  reason: collision with root package name */
    static final Pattern f45398o0 = Pattern.compile("[a-zA-Z][a-zA-Z0-9+.-]*:/.*");

    /* renamed from: p0  reason: collision with root package name */
    static final Status f45399p0;

    /* renamed from: q0  reason: collision with root package name */
    static final Status f45400q0;

    /* renamed from: r0  reason: collision with root package name */
    static final Status f45401r0;

    /* renamed from: s0  reason: collision with root package name */
    private static final d1 f45402s0;

    /* renamed from: t0  reason: collision with root package name */
    private static final io.grpc.a0 f45403t0;

    /* renamed from: u0  reason: collision with root package name */
    private static final io.grpc.f<Object, Object> f45404u0;
    private final io.grpc.d A;
    private final String B;
    private io.grpc.q0 C;
    private boolean D;
    private t E;
    private volatile k0.i F;
    private boolean G;
    private final Set<u0> H;
    private Collection<v.g<?, ?>> I;
    private final Object J;
    private final Set<j1> K;
    private final z L;
    private final y M;
    private final AtomicBoolean N;
    private boolean O;
    private boolean P;
    private volatile boolean Q;
    private final CountDownLatch R;
    private final m.b S;
    private final io.grpc.internal.m T;
    private final io.grpc.internal.o U;
    private final ChannelLogger V;
    private final io.grpc.z W;
    private final v X;
    private ResolutionState Y;
    private d1 Z;

    /* renamed from: a  reason: collision with root package name */
    private final io.grpc.d0 f45405a;

    /* renamed from: a0  reason: collision with root package name */
    private final d1 f45406a0;

    /* renamed from: b  reason: collision with root package name */
    private final String f45407b;

    /* renamed from: b0  reason: collision with root package name */
    private boolean f45408b0;

    /* renamed from: c  reason: collision with root package name */
    private final String f45409c;

    /* renamed from: c0  reason: collision with root package name */
    private final boolean f45410c0;

    /* renamed from: d  reason: collision with root package name */
    private final io.grpc.s0 f45411d;

    /* renamed from: d0  reason: collision with root package name */
    private final s1.t f45412d0;

    /* renamed from: e  reason: collision with root package name */
    private final q0.d f45413e;

    /* renamed from: e0  reason: collision with root package name */
    private final long f45414e0;

    /* renamed from: f  reason: collision with root package name */
    private final q0.b f45415f;

    /* renamed from: f0  reason: collision with root package name */
    private final long f45416f0;

    /* renamed from: g  reason: collision with root package name */
    private final io.grpc.internal.j f45417g;

    /* renamed from: g0  reason: collision with root package name */
    private final boolean f45418g0;

    /* renamed from: h  reason: collision with root package name */
    private final io.grpc.internal.s f45419h;

    /* renamed from: h0  reason: collision with root package name */
    private final e1.a f45420h0;

    /* renamed from: i  reason: collision with root package name */
    private final io.grpc.internal.s f45421i;

    /* renamed from: i0  reason: collision with root package name */
    final s0<Object> f45422i0;

    /* renamed from: j  reason: collision with root package name */
    private final io.grpc.internal.s f45423j;

    /* renamed from: j0  reason: collision with root package name */
    private y0.c f45424j0;

    /* renamed from: k  reason: collision with root package name */
    private final w f45425k;

    /* renamed from: k0  reason: collision with root package name */
    private io.grpc.internal.k f45426k0;

    /* renamed from: l  reason: collision with root package name */
    private final Executor f45427l;

    /* renamed from: l0  reason: collision with root package name */
    private final p.e f45428l0;

    /* renamed from: m  reason: collision with root package name */
    private final i1<? extends Executor> f45429m;

    /* renamed from: m0  reason: collision with root package name */
    private final r1 f45430m0;

    /* renamed from: n  reason: collision with root package name */
    private final i1<? extends Executor> f45431n;

    /* renamed from: o  reason: collision with root package name */
    private final q f45432o;

    /* renamed from: p  reason: collision with root package name */
    private final q f45433p;

    /* renamed from: q  reason: collision with root package name */
    private final e2 f45434q;

    /* renamed from: r  reason: collision with root package name */
    private final int f45435r;

    /* renamed from: s  reason: collision with root package name */
    final io.grpc.y0 f45436s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f45437t;

    /* renamed from: u  reason: collision with root package name */
    private final io.grpc.s f45438u;

    /* renamed from: v  reason: collision with root package name */
    private final io.grpc.n f45439v;

    /* renamed from: w  reason: collision with root package name */
    private final com.google.common.base.u<com.google.common.base.s> f45440w;

    /* renamed from: x  reason: collision with root package name */
    private final long f45441x;

    /* renamed from: y  reason: collision with root package name */
    private final io.grpc.internal.v f45442y;

    /* renamed from: z  reason: collision with root package name */
    private final k.a f45443z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public enum ResolutionState {
        NO_RESOLUTION,
        SUCCESS,
        ERROR
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public class a extends io.grpc.a0 {
        a() {
        }

        @Override // io.grpc.a0
        public a0.b a(k0.f fVar) {
            throw new IllegalStateException("Resolution is pending");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public final class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ManagedChannelImpl.this.y0(true);
        }
    }

    /* loaded from: classes5.dex */
    final class c implements m.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e2 f45445a;

        c(e2 e2Var) {
            this.f45445a = e2Var;
        }

        @Override // io.grpc.internal.m.b
        public io.grpc.internal.m create() {
            return new io.grpc.internal.m(this.f45445a);
        }
    }

    /* loaded from: classes5.dex */
    final class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Runnable f45447a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ConnectivityState f45448b;

        d(Runnable runnable, ConnectivityState connectivityState) {
            this.f45447a = runnable;
            this.f45448b = connectivityState;
        }

        @Override // java.lang.Runnable
        public void run() {
            ManagedChannelImpl.this.f45442y.c(this.f45447a, ManagedChannelImpl.this.f45427l, this.f45448b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public final class e extends k0.i {

        /* renamed from: a  reason: collision with root package name */
        private final k0.e f45450a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Throwable f45451b;

        e(Throwable th2) {
            this.f45451b = th2;
            this.f45450a = k0.e.e(Status.f45253t.q("Panic! This is a bug!").p(th2));
        }

        @Override // io.grpc.k0.i
        public k0.e a(k0.f fVar) {
            return this.f45450a;
        }

        public String toString() {
            return com.google.common.base.i.b(e.class).d("panicPickResult", this.f45450a).toString();
        }
    }

    /* loaded from: classes5.dex */
    final class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!ManagedChannelImpl.this.N.get() && ManagedChannelImpl.this.E != null) {
                ManagedChannelImpl.this.y0(false);
                ManagedChannelImpl.this.A0();
            }
        }
    }

    /* loaded from: classes5.dex */
    final class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ManagedChannelImpl.this.B0();
            if (ManagedChannelImpl.this.F != null) {
                ManagedChannelImpl.this.F.b();
            }
            if (ManagedChannelImpl.this.E != null) {
                ManagedChannelImpl.this.E.f45477a.c();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public final class h implements Runnable {
        h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ManagedChannelImpl.this.V.a(ChannelLogger.ChannelLogLevel.INFO, "Entering SHUTDOWN state");
            ManagedChannelImpl.this.f45442y.b(ConnectivityState.SHUTDOWN);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public final class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!ManagedChannelImpl.this.O) {
                ManagedChannelImpl.this.O = true;
                ManagedChannelImpl.this.F0();
            }
        }
    }

    /* loaded from: classes5.dex */
    class j implements Thread.UncaughtExceptionHandler {
        j() {
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th2) {
            Logger logger = ManagedChannelImpl.f45397n0;
            Level level = Level.SEVERE;
            logger.log(level, b9.i.f23666d + ManagedChannelImpl.this.c() + "] Uncaught exception in the SynchronizationContext. Panic!", th2);
            ManagedChannelImpl.this.H0(th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public class k extends l0 {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f45458b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(io.grpc.q0 q0Var, String str) {
            super(q0Var);
            this.f45458b = str;
        }

        @Override // io.grpc.q0
        public String a() {
            return this.f45458b;
        }
    }

    /* loaded from: classes5.dex */
    private final class m implements p.e {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes5.dex */
        public final class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ManagedChannelImpl.this.B0();
            }
        }

        /* loaded from: classes5.dex */
        final class b<ReqT> extends s1<ReqT> {
            final /* synthetic */ MethodDescriptor C;
            final /* synthetic */ io.grpc.p0 D;
            final /* synthetic */ io.grpc.c E;
            final /* synthetic */ t1 F;
            final /* synthetic */ p0 G;
            final /* synthetic */ s1.c0 H;
            final /* synthetic */ Context I;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(MethodDescriptor methodDescriptor, io.grpc.p0 p0Var, io.grpc.c cVar, t1 t1Var, p0 p0Var2, s1.c0 c0Var, Context context) {
                super(methodDescriptor, p0Var, ManagedChannelImpl.this.f45412d0, ManagedChannelImpl.this.f45414e0, ManagedChannelImpl.this.f45416f0, ManagedChannelImpl.this.C0(cVar), ManagedChannelImpl.this.f45421i.b0(), t1Var, p0Var2, c0Var);
                this.C = methodDescriptor;
                this.D = p0Var;
                this.E = cVar;
                this.F = t1Var;
                this.G = p0Var2;
                this.H = c0Var;
                this.I = context;
            }

            @Override // io.grpc.internal.s1
            io.grpc.internal.q f0(io.grpc.p0 p0Var, j.a aVar, int i10, boolean z10) {
                io.grpc.c q10 = this.E.q(aVar);
                io.grpc.j[] f10 = GrpcUtil.f(q10, p0Var, i10, z10);
                io.grpc.internal.r c10 = m.this.c(new m1(this.C, p0Var, q10));
                Context b10 = this.I.b();
                try {
                    return c10.e(this.C, p0Var, q10, f10);
                } finally {
                    this.I.f(b10);
                }
            }

            @Override // io.grpc.internal.s1
            void g0() {
                ManagedChannelImpl.this.M.d(this);
            }

            @Override // io.grpc.internal.s1
            Status h0() {
                return ManagedChannelImpl.this.M.a(this);
            }
        }

        private m() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public io.grpc.internal.r c(k0.f fVar) {
            k0.i iVar = ManagedChannelImpl.this.F;
            if (ManagedChannelImpl.this.N.get()) {
                return ManagedChannelImpl.this.L;
            }
            if (iVar == null) {
                ManagedChannelImpl.this.f45436s.execute(new a());
                return ManagedChannelImpl.this.L;
            }
            io.grpc.internal.r j10 = GrpcUtil.j(iVar.a(fVar), fVar.a().j());
            if (j10 == null) {
                return ManagedChannelImpl.this.L;
            }
            return j10;
        }

        @Override // io.grpc.internal.p.e
        public io.grpc.internal.q a(MethodDescriptor<?, ?> methodDescriptor, io.grpc.c cVar, io.grpc.p0 p0Var, Context context) {
            t1 t1Var;
            p0 p0Var2;
            if (!ManagedChannelImpl.this.f45418g0) {
                io.grpc.internal.r c10 = c(new m1(methodDescriptor, p0Var, cVar));
                Context b10 = context.b();
                try {
                    return c10.e(methodDescriptor, p0Var, cVar, GrpcUtil.f(cVar, p0Var, 0, false));
                } finally {
                    context.f(b10);
                }
            }
            s1.c0 g10 = ManagedChannelImpl.this.Z.g();
            d1.b bVar = (d1.b) cVar.h(d1.b.f45696g);
            if (bVar == null) {
                t1Var = null;
            } else {
                t1Var = bVar.f45701e;
            }
            if (bVar == null) {
                p0Var2 = null;
            } else {
                p0Var2 = bVar.f45702f;
            }
            return new b(methodDescriptor, p0Var, cVar, t1Var, p0Var2, g10, context);
        }

        /* synthetic */ m(ManagedChannelImpl managedChannelImpl, a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static final class n<ReqT, RespT> extends io.grpc.w<ReqT, RespT> {

        /* renamed from: a  reason: collision with root package name */
        private final io.grpc.a0 f45461a;

        /* renamed from: b  reason: collision with root package name */
        private final io.grpc.d f45462b;

        /* renamed from: c  reason: collision with root package name */
        private final Executor f45463c;

        /* renamed from: d  reason: collision with root package name */
        private final MethodDescriptor<ReqT, RespT> f45464d;

        /* renamed from: e  reason: collision with root package name */
        private final Context f45465e;

        /* renamed from: f  reason: collision with root package name */
        private io.grpc.c f45466f;

        /* renamed from: g  reason: collision with root package name */
        private io.grpc.f<ReqT, RespT> f45467g;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes5.dex */
        public class a extends io.grpc.internal.w {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ f.a f45468b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ Status f45469c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(f.a aVar, Status status) {
                super(n.this.f45465e);
                this.f45468b = aVar;
                this.f45469c = status;
            }

            @Override // io.grpc.internal.w
            public void a() {
                this.f45468b.a(this.f45469c, new io.grpc.p0());
            }
        }

        n(io.grpc.a0 a0Var, io.grpc.d dVar, Executor executor, MethodDescriptor<ReqT, RespT> methodDescriptor, io.grpc.c cVar) {
            this.f45461a = a0Var;
            this.f45462b = dVar;
            this.f45464d = methodDescriptor;
            executor = cVar.e() != null ? cVar.e() : executor;
            this.f45463c = executor;
            this.f45466f = cVar.m(executor);
            this.f45465e = Context.e();
        }

        private void h(f.a<RespT> aVar, Status status) {
            this.f45463c.execute(new a(aVar, status));
        }

        @Override // io.grpc.w, io.grpc.t0, io.grpc.f
        public void a(String str, Throwable th2) {
            io.grpc.f<ReqT, RespT> fVar = this.f45467g;
            if (fVar != null) {
                fVar.a(str, th2);
            }
        }

        @Override // io.grpc.w, io.grpc.f
        public void e(f.a<RespT> aVar, io.grpc.p0 p0Var) {
            a0.b a10 = this.f45461a.a(new m1(this.f45464d, p0Var, this.f45466f));
            Status c10 = a10.c();
            if (!c10.o()) {
                h(aVar, c10);
                this.f45467g = ManagedChannelImpl.f45404u0;
                return;
            }
            io.grpc.g b10 = a10.b();
            d1.b f10 = ((d1) a10.a()).f(this.f45464d);
            if (f10 != null) {
                this.f45466f = this.f45466f.p(d1.b.f45696g, f10);
            }
            if (b10 != null) {
                this.f45467g = b10.a(this.f45464d, this.f45466f, this.f45462b);
            } else {
                this.f45467g = this.f45462b.h(this.f45464d, this.f45466f);
            }
            this.f45467g.e(aVar, p0Var);
        }

        @Override // io.grpc.w, io.grpc.t0
        protected io.grpc.f<ReqT, RespT> f() {
            return this.f45467g;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public class o implements Runnable {
        o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ManagedChannelImpl.this.f45424j0 = null;
            ManagedChannelImpl.this.J0();
        }
    }

    /* loaded from: classes5.dex */
    private final class p implements e1.a {
        private p() {
        }

        @Override // io.grpc.internal.e1.a
        public void a(Status status) {
            com.google.common.base.o.u(ManagedChannelImpl.this.N.get(), "Channel must have been shut down");
        }

        @Override // io.grpc.internal.e1.a
        public void c(boolean z10) {
            ManagedChannelImpl managedChannelImpl = ManagedChannelImpl.this;
            managedChannelImpl.f45422i0.e(managedChannelImpl.L, z10);
        }

        @Override // io.grpc.internal.e1.a
        public void d() {
            com.google.common.base.o.u(ManagedChannelImpl.this.N.get(), "Channel must have been shut down");
            ManagedChannelImpl.this.P = true;
            ManagedChannelImpl.this.M0(false);
            ManagedChannelImpl.this.F0();
            ManagedChannelImpl.this.G0();
        }

        /* synthetic */ p(ManagedChannelImpl managedChannelImpl, a aVar) {
            this();
        }

        @Override // io.grpc.internal.e1.a
        public void b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static final class q implements Executor {

        /* renamed from: a  reason: collision with root package name */
        private final i1<? extends Executor> f45473a;

        /* renamed from: b  reason: collision with root package name */
        private Executor f45474b;

        q(i1<? extends Executor> i1Var) {
            this.f45473a = (i1) com.google.common.base.o.o(i1Var, "executorPool");
        }

        synchronized Executor a() {
            if (this.f45474b == null) {
                this.f45474b = (Executor) com.google.common.base.o.p(this.f45473a.a(), "%s.getObject()", this.f45474b);
            }
            return this.f45474b;
        }

        synchronized void b() {
            Executor executor = this.f45474b;
            if (executor != null) {
                this.f45474b = this.f45473a.b(executor);
            }
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            a().execute(runnable);
        }
    }

    /* loaded from: classes5.dex */
    private final class r extends s0<Object> {
        private r() {
        }

        @Override // io.grpc.internal.s0
        protected void b() {
            ManagedChannelImpl.this.B0();
        }

        @Override // io.grpc.internal.s0
        protected void c() {
            if (!ManagedChannelImpl.this.N.get()) {
                ManagedChannelImpl.this.K0();
            }
        }

        /* synthetic */ r(ManagedChannelImpl managedChannelImpl, a aVar) {
            this();
        }
    }

    /* loaded from: classes5.dex */
    private class s implements Runnable {
        private s() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ManagedChannelImpl.this.E != null) {
                ManagedChannelImpl.this.A0();
            }
        }

        /* synthetic */ s(ManagedChannelImpl managedChannelImpl, a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public final class t extends k0.d {

        /* renamed from: a  reason: collision with root package name */
        j.b f45477a;

        /* renamed from: b  reason: collision with root package name */
        boolean f45478b;

        /* renamed from: c  reason: collision with root package name */
        boolean f45479c;

        /* loaded from: classes5.dex */
        final class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ManagedChannelImpl.this.I0();
            }
        }

        /* loaded from: classes5.dex */
        final class b implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ k0.i f45482a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ ConnectivityState f45483b;

            b(k0.i iVar, ConnectivityState connectivityState) {
                this.f45482a = iVar;
                this.f45483b = connectivityState;
            }

            @Override // java.lang.Runnable
            public void run() {
                t tVar = t.this;
                if (tVar == ManagedChannelImpl.this.E) {
                    ManagedChannelImpl.this.O0(this.f45482a);
                    if (this.f45483b != ConnectivityState.SHUTDOWN) {
                        ManagedChannelImpl.this.V.b(ChannelLogger.ChannelLogLevel.INFO, "Entering {0} state with picker: {1}", this.f45483b, this.f45482a);
                        ManagedChannelImpl.this.f45442y.b(this.f45483b);
                    }
                }
            }
        }

        private t() {
        }

        @Override // io.grpc.k0.d
        public ChannelLogger b() {
            return ManagedChannelImpl.this.V;
        }

        @Override // io.grpc.k0.d
        public io.grpc.y0 c() {
            return ManagedChannelImpl.this.f45436s;
        }

        @Override // io.grpc.k0.d
        public void d() {
            ManagedChannelImpl.this.f45436s.d();
            this.f45478b = true;
            ManagedChannelImpl.this.f45436s.execute(new a());
        }

        @Override // io.grpc.k0.d
        public void e(ConnectivityState connectivityState, k0.i iVar) {
            ManagedChannelImpl.this.f45436s.d();
            com.google.common.base.o.o(connectivityState, "newState");
            com.google.common.base.o.o(iVar, "newPicker");
            ManagedChannelImpl.this.f45436s.execute(new b(iVar, connectivityState));
        }

        @Override // io.grpc.k0.d
        /* renamed from: f */
        public io.grpc.internal.e a(k0.b bVar) {
            ManagedChannelImpl.this.f45436s.d();
            com.google.common.base.o.u(!ManagedChannelImpl.this.P, "Channel is being terminated");
            return new x(bVar, this);
        }

        /* synthetic */ t(ManagedChannelImpl managedChannelImpl, a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public final class u extends q0.e {

        /* renamed from: a  reason: collision with root package name */
        final t f45485a;

        /* renamed from: b  reason: collision with root package name */
        final io.grpc.q0 f45486b;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes5.dex */
        public final class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Status f45488a;

            a(Status status) {
                this.f45488a = status;
            }

            @Override // java.lang.Runnable
            public void run() {
                u.this.e(this.f45488a);
            }
        }

        /* loaded from: classes5.dex */
        final class b implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ q0.g f45490a;

            b(q0.g gVar) {
                this.f45490a = gVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                d1 d1Var;
                Status status;
                d1 d1Var2;
                String str;
                if (ManagedChannelImpl.this.C != u.this.f45486b) {
                    return;
                }
                List<io.grpc.u> a10 = this.f45490a.a();
                ChannelLogger channelLogger = ManagedChannelImpl.this.V;
                ChannelLogger.ChannelLogLevel channelLogLevel = ChannelLogger.ChannelLogLevel.DEBUG;
                channelLogger.b(channelLogLevel, "Resolved address: {0}, config={1}", a10, this.f45490a.b());
                ResolutionState resolutionState = ManagedChannelImpl.this.Y;
                ResolutionState resolutionState2 = ResolutionState.SUCCESS;
                if (resolutionState != resolutionState2) {
                    ManagedChannelImpl.this.V.b(ChannelLogger.ChannelLogLevel.INFO, "Address resolved: {0}", a10);
                    ManagedChannelImpl.this.Y = resolutionState2;
                }
                ManagedChannelImpl.this.f45426k0 = null;
                q0.c c10 = this.f45490a.c();
                io.grpc.a0 a0Var = (io.grpc.a0) this.f45490a.b().b(io.grpc.a0.f45275a);
                if (c10 != null && c10.c() != null) {
                    d1Var = (d1) c10.c();
                } else {
                    d1Var = null;
                }
                if (c10 != null) {
                    status = c10.d();
                } else {
                    status = null;
                }
                if (!ManagedChannelImpl.this.f45410c0) {
                    if (d1Var != null) {
                        ManagedChannelImpl.this.V.a(ChannelLogger.ChannelLogLevel.INFO, "Service config from name resolver discarded by channel settings");
                    }
                    d1Var2 = ManagedChannelImpl.this.f45406a0 == null ? ManagedChannelImpl.f45402s0 : ManagedChannelImpl.this.f45406a0;
                    if (a0Var != null) {
                        ManagedChannelImpl.this.V.a(ChannelLogger.ChannelLogLevel.INFO, "Config selector from name resolver discarded by channel settings");
                    }
                    ManagedChannelImpl.this.X.p(d1Var2.c());
                } else {
                    if (d1Var != null) {
                        if (a0Var != null) {
                            ManagedChannelImpl.this.X.p(a0Var);
                            if (d1Var.c() != null) {
                                ManagedChannelImpl.this.V.a(channelLogLevel, "Method configs in service config will be discarded due to presence ofconfig-selector");
                            }
                        } else {
                            ManagedChannelImpl.this.X.p(d1Var.c());
                        }
                    } else if (ManagedChannelImpl.this.f45406a0 != null) {
                        d1Var = ManagedChannelImpl.this.f45406a0;
                        ManagedChannelImpl.this.X.p(d1Var.c());
                        ManagedChannelImpl.this.V.a(ChannelLogger.ChannelLogLevel.INFO, "Received no service config, using default service config");
                    } else if (status == null) {
                        d1Var = ManagedChannelImpl.f45402s0;
                        ManagedChannelImpl.this.X.p(null);
                    } else if (ManagedChannelImpl.this.f45408b0) {
                        d1Var = ManagedChannelImpl.this.Z;
                    } else {
                        ManagedChannelImpl.this.V.a(ChannelLogger.ChannelLogLevel.INFO, "Fallback to error due to invalid first service config without default config");
                        u.this.a(c10.d());
                        return;
                    }
                    if (!d1Var.equals(ManagedChannelImpl.this.Z)) {
                        ChannelLogger channelLogger2 = ManagedChannelImpl.this.V;
                        ChannelLogger.ChannelLogLevel channelLogLevel2 = ChannelLogger.ChannelLogLevel.INFO;
                        Object[] objArr = new Object[1];
                        if (d1Var == ManagedChannelImpl.f45402s0) {
                            str = " to empty";
                        } else {
                            str = "";
                        }
                        objArr[0] = str;
                        channelLogger2.b(channelLogLevel2, "Service config changed{0}", objArr);
                        ManagedChannelImpl.this.Z = d1Var;
                    }
                    try {
                        ManagedChannelImpl.this.f45408b0 = true;
                    } catch (RuntimeException e10) {
                        ManagedChannelImpl.f45397n0.log(Level.WARNING, b9.i.f23666d + ManagedChannelImpl.this.c() + "] Unexpected exception from parsing service config", (Throwable) e10);
                    }
                    d1Var2 = d1Var;
                }
                io.grpc.a b10 = this.f45490a.b();
                u uVar = u.this;
                if (uVar.f45485a == ManagedChannelImpl.this.E) {
                    a.b c11 = b10.d().c(io.grpc.a0.f45275a);
                    Map<String, ?> d10 = d1Var2.d();
                    if (d10 != null) {
                        c11.d(io.grpc.k0.f46248a, d10).a();
                    }
                    Status e11 = u.this.f45485a.f45477a.e(k0.g.d().b(a10).c(c11.a()).d(d1Var2.e()).a());
                    if (!e11.o()) {
                        u.this.e(e11.e(u.this.f45486b + " was used"));
                    }
                }
            }
        }

        u(t tVar, io.grpc.q0 q0Var) {
            this.f45485a = (t) com.google.common.base.o.o(tVar, "helperImpl");
            this.f45486b = (io.grpc.q0) com.google.common.base.o.o(q0Var, "resolver");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void e(Status status) {
            ManagedChannelImpl.f45397n0.log(Level.WARNING, "[{0}] Failed to resolve name. status={1}", new Object[]{ManagedChannelImpl.this.c(), status});
            ManagedChannelImpl.this.X.m();
            ResolutionState resolutionState = ManagedChannelImpl.this.Y;
            ResolutionState resolutionState2 = ResolutionState.ERROR;
            if (resolutionState != resolutionState2) {
                ManagedChannelImpl.this.V.b(ChannelLogger.ChannelLogLevel.WARNING, "Failed to resolve name: {0}", status);
                ManagedChannelImpl.this.Y = resolutionState2;
            }
            if (this.f45485a != ManagedChannelImpl.this.E) {
                return;
            }
            this.f45485a.f45477a.b(status);
            f();
        }

        private void f() {
            if (ManagedChannelImpl.this.f45424j0 != null && ManagedChannelImpl.this.f45424j0.b()) {
                return;
            }
            if (ManagedChannelImpl.this.f45426k0 == null) {
                ManagedChannelImpl managedChannelImpl = ManagedChannelImpl.this;
                managedChannelImpl.f45426k0 = managedChannelImpl.f45443z.get();
            }
            long a10 = ManagedChannelImpl.this.f45426k0.a();
            ManagedChannelImpl.this.V.b(ChannelLogger.ChannelLogLevel.DEBUG, "Scheduling DNS resolution backoff for {0} ns", Long.valueOf(a10));
            ManagedChannelImpl managedChannelImpl2 = ManagedChannelImpl.this;
            managedChannelImpl2.f45424j0 = managedChannelImpl2.f45436s.c(new o(), a10, TimeUnit.NANOSECONDS, ManagedChannelImpl.this.f45421i.b0());
        }

        @Override // io.grpc.q0.e, io.grpc.q0.f
        public void a(Status status) {
            com.google.common.base.o.e(!status.o(), "the error status must not be OK");
            ManagedChannelImpl.this.f45436s.execute(new a(status));
        }

        @Override // io.grpc.q0.e
        public void c(q0.g gVar) {
            ManagedChannelImpl.this.f45436s.execute(new b(gVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public class v extends io.grpc.d {

        /* renamed from: a  reason: collision with root package name */
        private final AtomicReference<io.grpc.a0> f45492a;

        /* renamed from: b  reason: collision with root package name */
        private final String f45493b;

        /* renamed from: c  reason: collision with root package name */
        private final io.grpc.d f45494c;

        /* loaded from: classes5.dex */
        class a extends io.grpc.d {
            a() {
            }

            @Override // io.grpc.d
            public String a() {
                return v.this.f45493b;
            }

            @Override // io.grpc.d
            public <RequestT, ResponseT> io.grpc.f<RequestT, ResponseT> h(MethodDescriptor<RequestT, ResponseT> methodDescriptor, io.grpc.c cVar) {
                ScheduledExecutorService b02;
                Executor C0 = ManagedChannelImpl.this.C0(cVar);
                p.e eVar = ManagedChannelImpl.this.f45428l0;
                if (ManagedChannelImpl.this.Q) {
                    b02 = null;
                } else {
                    b02 = ManagedChannelImpl.this.f45421i.b0();
                }
                return new io.grpc.internal.p(methodDescriptor, C0, cVar, eVar, b02, ManagedChannelImpl.this.T, null).B(ManagedChannelImpl.this.f45437t).A(ManagedChannelImpl.this.f45438u).z(ManagedChannelImpl.this.f45439v);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes5.dex */
        public final class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (ManagedChannelImpl.this.I == null) {
                    if (v.this.f45492a.get() == ManagedChannelImpl.f45403t0) {
                        v.this.f45492a.set(null);
                    }
                    ManagedChannelImpl.this.M.b(ManagedChannelImpl.f45400q0);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes5.dex */
        public final class c implements Runnable {
            c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (v.this.f45492a.get() == ManagedChannelImpl.f45403t0) {
                    v.this.f45492a.set(null);
                }
                if (ManagedChannelImpl.this.I != null) {
                    for (g gVar : ManagedChannelImpl.this.I) {
                        gVar.a("Channel is forcefully shutdown", null);
                    }
                }
                ManagedChannelImpl.this.M.c(ManagedChannelImpl.f45399p0);
            }
        }

        /* loaded from: classes5.dex */
        class d implements Runnable {
            d() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ManagedChannelImpl.this.B0();
            }
        }

        /* loaded from: classes5.dex */
        class f implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ g f45501a;

            f(g gVar) {
                this.f45501a = gVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (v.this.f45492a.get() == ManagedChannelImpl.f45403t0) {
                    if (ManagedChannelImpl.this.I == null) {
                        ManagedChannelImpl.this.I = new LinkedHashSet();
                        ManagedChannelImpl managedChannelImpl = ManagedChannelImpl.this;
                        managedChannelImpl.f45422i0.e(managedChannelImpl.J, true);
                    }
                    ManagedChannelImpl.this.I.add(this.f45501a);
                    return;
                }
                this.f45501a.q();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes5.dex */
        public final class g<ReqT, RespT> extends io.grpc.internal.y<ReqT, RespT> {

            /* renamed from: l  reason: collision with root package name */
            final Context f45503l;

            /* renamed from: m  reason: collision with root package name */
            final MethodDescriptor<ReqT, RespT> f45504m;

            /* renamed from: n  reason: collision with root package name */
            final io.grpc.c f45505n;

            /* JADX INFO: Access modifiers changed from: package-private */
            /* loaded from: classes5.dex */
            public class a implements Runnable {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ Runnable f45507a;

                a(Runnable runnable) {
                    this.f45507a = runnable;
                }

                @Override // java.lang.Runnable
                public void run() {
                    this.f45507a.run();
                    g gVar = g.this;
                    ManagedChannelImpl.this.f45436s.execute(new b());
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* loaded from: classes5.dex */
            public final class b implements Runnable {
                b() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (ManagedChannelImpl.this.I != null) {
                        ManagedChannelImpl.this.I.remove(g.this);
                        if (ManagedChannelImpl.this.I.isEmpty()) {
                            ManagedChannelImpl managedChannelImpl = ManagedChannelImpl.this;
                            managedChannelImpl.f45422i0.e(managedChannelImpl.J, false);
                            ManagedChannelImpl.this.I = null;
                            if (ManagedChannelImpl.this.N.get()) {
                                ManagedChannelImpl.this.M.b(ManagedChannelImpl.f45400q0);
                            }
                        }
                    }
                }
            }

            g(Context context, MethodDescriptor<ReqT, RespT> methodDescriptor, io.grpc.c cVar) {
                super(ManagedChannelImpl.this.C0(cVar), ManagedChannelImpl.this.f45425k, cVar.d());
                this.f45503l = context;
                this.f45504m = methodDescriptor;
                this.f45505n = cVar;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // io.grpc.internal.y
            public void j() {
                super.j();
                ManagedChannelImpl.this.f45436s.execute(new b());
            }

            void q() {
                Context b10 = this.f45503l.b();
                try {
                    io.grpc.f<ReqT, RespT> l10 = v.this.l(this.f45504m, this.f45505n);
                    this.f45503l.f(b10);
                    Runnable o10 = o(l10);
                    if (o10 == null) {
                        ManagedChannelImpl.this.f45436s.execute(new b());
                    } else {
                        ManagedChannelImpl.this.C0(this.f45505n).execute(new a(o10));
                    }
                } catch (Throwable th2) {
                    this.f45503l.f(b10);
                    throw th2;
                }
            }
        }

        /* synthetic */ v(ManagedChannelImpl managedChannelImpl, String str, a aVar) {
            this(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public <ReqT, RespT> io.grpc.f<ReqT, RespT> l(MethodDescriptor<ReqT, RespT> methodDescriptor, io.grpc.c cVar) {
            io.grpc.a0 a0Var = this.f45492a.get();
            if (a0Var == null) {
                return this.f45494c.h(methodDescriptor, cVar);
            }
            if (a0Var instanceof d1.c) {
                d1.b f10 = ((d1.c) a0Var).f45703b.f(methodDescriptor);
                if (f10 != null) {
                    cVar = cVar.p(d1.b.f45696g, f10);
                }
                return this.f45494c.h(methodDescriptor, cVar);
            }
            return new n(a0Var, this.f45494c, ManagedChannelImpl.this.f45427l, methodDescriptor, cVar);
        }

        @Override // io.grpc.d
        public String a() {
            return this.f45493b;
        }

        @Override // io.grpc.d
        public <ReqT, RespT> io.grpc.f<ReqT, RespT> h(MethodDescriptor<ReqT, RespT> methodDescriptor, io.grpc.c cVar) {
            if (this.f45492a.get() != ManagedChannelImpl.f45403t0) {
                return l(methodDescriptor, cVar);
            }
            ManagedChannelImpl.this.f45436s.execute(new d());
            if (this.f45492a.get() != ManagedChannelImpl.f45403t0) {
                return l(methodDescriptor, cVar);
            }
            if (ManagedChannelImpl.this.N.get()) {
                return new e();
            }
            g gVar = new g(Context.e(), methodDescriptor, cVar);
            ManagedChannelImpl.this.f45436s.execute(new f(gVar));
            return gVar;
        }

        void m() {
            if (this.f45492a.get() == ManagedChannelImpl.f45403t0) {
                p(null);
            }
        }

        void n() {
            ManagedChannelImpl.this.f45436s.execute(new b());
        }

        void o() {
            ManagedChannelImpl.this.f45436s.execute(new c());
        }

        void p(io.grpc.a0 a0Var) {
            io.grpc.a0 a0Var2 = this.f45492a.get();
            this.f45492a.set(a0Var);
            if (a0Var2 == ManagedChannelImpl.f45403t0 && ManagedChannelImpl.this.I != null) {
                for (g gVar : ManagedChannelImpl.this.I) {
                    gVar.q();
                }
            }
        }

        private v(String str) {
            this.f45492a = new AtomicReference<>(ManagedChannelImpl.f45403t0);
            this.f45494c = new a();
            this.f45493b = (String) com.google.common.base.o.o(str, "authority");
        }

        /* JADX INFO: Add missing generic type declarations: [ReqT, RespT] */
        /* loaded from: classes5.dex */
        class e<ReqT, RespT> extends io.grpc.f<ReqT, RespT> {
            e() {
            }

            @Override // io.grpc.f
            public void e(f.a<RespT> aVar, io.grpc.p0 p0Var) {
                aVar.a(ManagedChannelImpl.f45400q0, new io.grpc.p0());
            }

            @Override // io.grpc.f
            public void b() {
            }

            @Override // io.grpc.f
            public void c(int i10) {
            }

            @Override // io.grpc.f
            public void d(ReqT reqt) {
            }

            @Override // io.grpc.f
            public void a(String str, Throwable th2) {
            }
        }
    }

    /* loaded from: classes5.dex */
    private static final class w implements ScheduledExecutorService {

        /* renamed from: a  reason: collision with root package name */
        final ScheduledExecutorService f45510a;

        /* synthetic */ w(ScheduledExecutorService scheduledExecutorService, a aVar) {
            this(scheduledExecutorService);
        }

        @Override // java.util.concurrent.ExecutorService
        public boolean awaitTermination(long j10, TimeUnit timeUnit) {
            return this.f45510a.awaitTermination(j10, timeUnit);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f45510a.execute(runnable);
        }

        @Override // java.util.concurrent.ExecutorService
        public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) {
            return this.f45510a.invokeAll(collection);
        }

        @Override // java.util.concurrent.ExecutorService
        public <T> T invokeAny(Collection<? extends Callable<T>> collection) {
            return (T) this.f45510a.invokeAny(collection);
        }

        @Override // java.util.concurrent.ExecutorService
        public boolean isShutdown() {
            return this.f45510a.isShutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public boolean isTerminated() {
            return this.f45510a.isTerminated();
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        public <V> ScheduledFuture<V> schedule(Callable<V> callable, long j10, TimeUnit timeUnit) {
            return this.f45510a.schedule(callable, j10, timeUnit);
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        public ScheduledFuture<?> scheduleAtFixedRate(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
            return this.f45510a.scheduleAtFixedRate(runnable, j10, j11, timeUnit);
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        public ScheduledFuture<?> scheduleWithFixedDelay(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
            return this.f45510a.scheduleWithFixedDelay(runnable, j10, j11, timeUnit);
        }

        @Override // java.util.concurrent.ExecutorService
        public void shutdown() {
            throw new UnsupportedOperationException("Restricted: shutdown() is not allowed");
        }

        @Override // java.util.concurrent.ExecutorService
        public List<Runnable> shutdownNow() {
            throw new UnsupportedOperationException("Restricted: shutdownNow() is not allowed");
        }

        @Override // java.util.concurrent.ExecutorService
        public <T> Future<T> submit(Callable<T> callable) {
            return this.f45510a.submit(callable);
        }

        private w(ScheduledExecutorService scheduledExecutorService) {
            this.f45510a = (ScheduledExecutorService) com.google.common.base.o.o(scheduledExecutorService, "delegate");
        }

        @Override // java.util.concurrent.ExecutorService
        public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j10, TimeUnit timeUnit) {
            return this.f45510a.invokeAll(collection, j10, timeUnit);
        }

        @Override // java.util.concurrent.ExecutorService
        public <T> T invokeAny(Collection<? extends Callable<T>> collection, long j10, TimeUnit timeUnit) {
            return (T) this.f45510a.invokeAny(collection, j10, timeUnit);
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        public ScheduledFuture<?> schedule(Runnable runnable, long j10, TimeUnit timeUnit) {
            return this.f45510a.schedule(runnable, j10, timeUnit);
        }

        @Override // java.util.concurrent.ExecutorService
        public Future<?> submit(Runnable runnable) {
            return this.f45510a.submit(runnable);
        }

        @Override // java.util.concurrent.ExecutorService
        public <T> Future<T> submit(Runnable runnable, T t10) {
            return this.f45510a.submit(runnable, t10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public final class x extends io.grpc.internal.e {

        /* renamed from: a  reason: collision with root package name */
        final k0.b f45511a;

        /* renamed from: b  reason: collision with root package name */
        final t f45512b;

        /* renamed from: c  reason: collision with root package name */
        final io.grpc.d0 f45513c;

        /* renamed from: d  reason: collision with root package name */
        final io.grpc.internal.n f45514d;

        /* renamed from: e  reason: collision with root package name */
        final io.grpc.internal.o f45515e;

        /* renamed from: f  reason: collision with root package name */
        List<io.grpc.u> f45516f;

        /* renamed from: g  reason: collision with root package name */
        u0 f45517g;

        /* renamed from: h  reason: collision with root package name */
        boolean f45518h;

        /* renamed from: i  reason: collision with root package name */
        boolean f45519i;

        /* renamed from: j  reason: collision with root package name */
        y0.c f45520j;

        /* loaded from: classes5.dex */
        final class a extends u0.j {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ k0.j f45522a;

            a(k0.j jVar) {
                this.f45522a = jVar;
            }

            @Override // io.grpc.internal.u0.j
            void a(u0 u0Var) {
                ManagedChannelImpl.this.f45422i0.e(u0Var, true);
            }

            @Override // io.grpc.internal.u0.j
            void b(u0 u0Var) {
                ManagedChannelImpl.this.f45422i0.e(u0Var, false);
            }

            @Override // io.grpc.internal.u0.j
            void c(u0 u0Var, io.grpc.o oVar) {
                boolean z10;
                if (this.f45522a != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                com.google.common.base.o.u(z10, "listener is null");
                this.f45522a.a(oVar);
                if (oVar.c() == ConnectivityState.TRANSIENT_FAILURE || oVar.c() == ConnectivityState.IDLE) {
                    t tVar = x.this.f45512b;
                    if (!tVar.f45479c && !tVar.f45478b) {
                        ManagedChannelImpl.f45397n0.log(Level.WARNING, "LoadBalancer should call Helper.refreshNameResolution() to refresh name resolution if subchannel state becomes TRANSIENT_FAILURE or IDLE. This will no longer happen automatically in the future releases");
                        ManagedChannelImpl.this.I0();
                        x.this.f45512b.f45478b = true;
                    }
                }
            }

            @Override // io.grpc.internal.u0.j
            void d(u0 u0Var) {
                ManagedChannelImpl.this.H.remove(u0Var);
                ManagedChannelImpl.this.W.k(u0Var);
                ManagedChannelImpl.this.G0();
            }
        }

        /* loaded from: classes5.dex */
        final class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                x.this.f45517g.f(ManagedChannelImpl.f45401r0);
            }
        }

        x(k0.b bVar, t tVar) {
            this.f45516f = bVar.a();
            if (ManagedChannelImpl.this.f45409c != null) {
                bVar = bVar.d().e(i(bVar.a())).b();
            }
            this.f45511a = (k0.b) com.google.common.base.o.o(bVar, "args");
            this.f45512b = (t) com.google.common.base.o.o(tVar, "helper");
            io.grpc.d0 b10 = io.grpc.d0.b("Subchannel", ManagedChannelImpl.this.a());
            this.f45513c = b10;
            int i10 = ManagedChannelImpl.this.f45435r;
            long a10 = ManagedChannelImpl.this.f45434q.a();
            io.grpc.internal.o oVar = new io.grpc.internal.o(b10, i10, a10, "Subchannel for " + bVar.a());
            this.f45515e = oVar;
            this.f45514d = new io.grpc.internal.n(oVar, ManagedChannelImpl.this.f45434q);
        }

        private List<io.grpc.u> i(List<io.grpc.u> list) {
            ArrayList arrayList = new ArrayList();
            for (io.grpc.u uVar : list) {
                arrayList.add(new io.grpc.u(uVar.a(), uVar.b().d().c(io.grpc.u.f46562d).a()));
            }
            return Collections.unmodifiableList(arrayList);
        }

        @Override // io.grpc.k0.h
        public List<io.grpc.u> b() {
            ManagedChannelImpl.this.f45436s.d();
            com.google.common.base.o.u(this.f45518h, "not started");
            return this.f45516f;
        }

        @Override // io.grpc.k0.h
        public io.grpc.a c() {
            return this.f45511a.b();
        }

        @Override // io.grpc.k0.h
        public Object d() {
            com.google.common.base.o.u(this.f45518h, "Subchannel is not started");
            return this.f45517g;
        }

        @Override // io.grpc.k0.h
        public void e() {
            ManagedChannelImpl.this.f45436s.d();
            com.google.common.base.o.u(this.f45518h, "not started");
            this.f45517g.a();
        }

        @Override // io.grpc.k0.h
        public void f() {
            y0.c cVar;
            ManagedChannelImpl.this.f45436s.d();
            if (this.f45517g == null) {
                this.f45519i = true;
                return;
            }
            if (this.f45519i) {
                if (ManagedChannelImpl.this.P && (cVar = this.f45520j) != null) {
                    cVar.a();
                    this.f45520j = null;
                } else {
                    return;
                }
            } else {
                this.f45519i = true;
            }
            if (!ManagedChannelImpl.this.P) {
                this.f45520j = ManagedChannelImpl.this.f45436s.c(new y0(new b()), 5L, TimeUnit.SECONDS, ManagedChannelImpl.this.f45421i.b0());
            } else {
                this.f45517g.f(ManagedChannelImpl.f45400q0);
            }
        }

        @Override // io.grpc.k0.h
        public void g(k0.j jVar) {
            ManagedChannelImpl.this.f45436s.d();
            com.google.common.base.o.u(!this.f45518h, "already started");
            com.google.common.base.o.u(!this.f45519i, "already shutdown");
            com.google.common.base.o.u(!ManagedChannelImpl.this.P, "Channel is being terminated");
            this.f45518h = true;
            u0 u0Var = new u0(this.f45511a.a(), ManagedChannelImpl.this.a(), ManagedChannelImpl.this.B, ManagedChannelImpl.this.f45443z, ManagedChannelImpl.this.f45421i, ManagedChannelImpl.this.f45421i.b0(), ManagedChannelImpl.this.f45440w, ManagedChannelImpl.this.f45436s, new a(jVar), ManagedChannelImpl.this.W, ManagedChannelImpl.this.S.create(), this.f45515e, this.f45513c, this.f45514d);
            ManagedChannelImpl.this.U.e(new InternalChannelz$ChannelTrace$Event.a().b("Child Subchannel started").c(InternalChannelz$ChannelTrace$Event.Severity.CT_INFO).e(ManagedChannelImpl.this.f45434q.a()).d(u0Var).a());
            this.f45517g = u0Var;
            ManagedChannelImpl.this.W.e(u0Var);
            ManagedChannelImpl.this.H.add(u0Var);
        }

        @Override // io.grpc.k0.h
        public void h(List<io.grpc.u> list) {
            ManagedChannelImpl.this.f45436s.d();
            this.f45516f = list;
            if (ManagedChannelImpl.this.f45409c != null) {
                list = i(list);
            }
            this.f45517g.U(list);
        }

        public String toString() {
            return this.f45513c.toString();
        }
    }

    static {
        Status status = Status.f45254u;
        f45399p0 = status.q("Channel shutdownNow invoked");
        f45400q0 = status.q("Channel shutdown invoked");
        f45401r0 = status.q("Subchannel shutdown invoked");
        f45402s0 = d1.a();
        f45403t0 = new a();
        f45404u0 = new l();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ManagedChannelImpl(b1 b1Var, io.grpc.internal.s sVar, k.a aVar, i1<? extends Executor> i1Var, com.google.common.base.u<com.google.common.base.s> uVar, List<io.grpc.g> list, e2 e2Var) {
        a aVar2;
        boolean z10;
        boolean z11;
        io.grpc.y0 y0Var = new io.grpc.y0(new j());
        this.f45436s = y0Var;
        this.f45442y = new io.grpc.internal.v();
        this.H = new HashSet(16, 0.75f);
        this.J = new Object();
        this.K = new HashSet(1, 0.75f);
        this.M = new y(this, null);
        this.N = new AtomicBoolean(false);
        this.R = new CountDownLatch(1);
        this.Y = ResolutionState.NO_RESOLUTION;
        this.Z = f45402s0;
        this.f45408b0 = false;
        this.f45412d0 = new s1.t();
        p pVar = new p(this, null);
        this.f45420h0 = pVar;
        this.f45422i0 = new r(this, null);
        this.f45428l0 = new m(this, null);
        String str = (String) com.google.common.base.o.o(b1Var.f45634f, "target");
        this.f45407b = str;
        io.grpc.d0 b10 = io.grpc.d0.b("Channel", str);
        this.f45405a = b10;
        this.f45434q = (e2) com.google.common.base.o.o(e2Var, "timeProvider");
        i1<? extends Executor> i1Var2 = (i1) com.google.common.base.o.o(b1Var.f45629a, "executorPool");
        this.f45429m = i1Var2;
        Executor executor = (Executor) com.google.common.base.o.o(i1Var2.a(), "executor");
        this.f45427l = executor;
        this.f45419h = sVar;
        q qVar = new q((i1) com.google.common.base.o.o(b1Var.f45630b, "offloadExecutorPool"));
        this.f45433p = qVar;
        io.grpc.internal.l lVar = new io.grpc.internal.l(sVar, b1Var.f45635g, qVar);
        this.f45421i = lVar;
        this.f45423j = new io.grpc.internal.l(sVar, null, qVar);
        w wVar = new w(lVar.b0(), null);
        this.f45425k = wVar;
        this.f45435r = b1Var.f45650v;
        int i10 = b1Var.f45650v;
        long a10 = e2Var.a();
        io.grpc.internal.o oVar = new io.grpc.internal.o(b10, i10, a10, "Channel for '" + str + "'");
        this.U = oVar;
        io.grpc.internal.n nVar = new io.grpc.internal.n(oVar, e2Var);
        this.V = nVar;
        io.grpc.v0 v0Var = b1Var.f45653y;
        v0Var = v0Var == null ? GrpcUtil.f45354p : v0Var;
        boolean z12 = b1Var.f45648t;
        this.f45418g0 = z12;
        io.grpc.internal.j jVar = new io.grpc.internal.j(b1Var.f45639k);
        this.f45417g = jVar;
        this.f45411d = b1Var.f45632d;
        u1 u1Var = new u1(z12, b1Var.f45644p, b1Var.f45645q, jVar);
        q0.b a11 = q0.b.f().c(b1Var.e()).e(v0Var).h(y0Var).f(wVar).g(u1Var).b(nVar).d(qVar).a();
        this.f45415f = a11;
        String str2 = b1Var.f45638j;
        this.f45409c = str2;
        q0.d dVar = b1Var.f45633e;
        this.f45413e = dVar;
        this.C = E0(str, str2, dVar, a11);
        this.f45431n = (i1) com.google.common.base.o.o(i1Var, "balancerRpcExecutorPool");
        this.f45432o = new q(i1Var);
        z zVar = new z(executor, y0Var);
        this.L = zVar;
        zVar.g(pVar);
        this.f45443z = aVar;
        Map<String, ?> map = b1Var.f45651w;
        if (map != null) {
            q0.c a12 = u1Var.a(map);
            if (a12.d() == null) {
                z11 = true;
            } else {
                z11 = false;
            }
            com.google.common.base.o.w(z11, "Default config is invalid: %s", a12.d());
            d1 d1Var = (d1) a12.c();
            this.f45406a0 = d1Var;
            this.Z = d1Var;
            aVar2 = null;
        } else {
            aVar2 = null;
            this.f45406a0 = null;
        }
        boolean z13 = b1Var.f45652x;
        this.f45410c0 = z13;
        v vVar = new v(this, this.C.a(), aVar2);
        this.X = vVar;
        this.A = io.grpc.i.a(vVar, list);
        this.f45440w = (com.google.common.base.u) com.google.common.base.o.o(uVar, "stopwatchSupplier");
        long j10 = b1Var.f45643o;
        if (j10 == -1) {
            this.f45441x = j10;
        } else {
            if (j10 >= b1.J) {
                z10 = true;
            } else {
                z10 = false;
            }
            com.google.common.base.o.i(z10, "invalid idleTimeoutMillis %s", j10);
            this.f45441x = b1Var.f45643o;
        }
        this.f45430m0 = new r1(new s(this, null), y0Var, lVar.b0(), uVar.get());
        this.f45437t = b1Var.f45640l;
        this.f45438u = (io.grpc.s) com.google.common.base.o.o(b1Var.f45641m, "decompressorRegistry");
        this.f45439v = (io.grpc.n) com.google.common.base.o.o(b1Var.f45642n, "compressorRegistry");
        this.B = b1Var.f45637i;
        this.f45416f0 = b1Var.f45646r;
        this.f45414e0 = b1Var.f45647s;
        c cVar = new c(e2Var);
        this.S = cVar;
        this.T = cVar.create();
        io.grpc.z zVar2 = (io.grpc.z) com.google.common.base.o.n(b1Var.f45649u);
        this.W = zVar2;
        zVar2.d(this);
        if (!z13) {
            if (this.f45406a0 != null) {
                nVar.a(ChannelLogger.ChannelLogLevel.INFO, "Service config look-up disabled, using default service config");
            }
            this.f45408b0 = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0() {
        M0(true);
        this.L.r(null);
        this.V.a(ChannelLogger.ChannelLogLevel.INFO, "Entering IDLE state");
        this.f45442y.b(ConnectivityState.IDLE);
        if (this.f45422i0.a(this.J, this.L)) {
            B0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Executor C0(io.grpc.c cVar) {
        Executor e10 = cVar.e();
        if (e10 == null) {
            return this.f45427l;
        }
        return e10;
    }

    private static io.grpc.q0 D0(String str, q0.d dVar, q0.b bVar) {
        URI uri;
        io.grpc.q0 b10;
        StringBuilder sb2 = new StringBuilder();
        try {
            uri = new URI(str);
        } catch (URISyntaxException e10) {
            sb2.append(e10.getMessage());
            uri = null;
        }
        if (uri != null && (b10 = dVar.b(uri, bVar)) != null) {
            return b10;
        }
        String str2 = "";
        if (!f45398o0.matcher(str).matches()) {
            try {
                io.grpc.q0 b11 = dVar.b(new URI(dVar.a(), "", "/" + str, null), bVar);
                if (b11 != null) {
                    return b11;
                }
            } catch (URISyntaxException e11) {
                throw new IllegalArgumentException(e11);
            }
        }
        Object[] objArr = new Object[2];
        objArr[0] = str;
        if (sb2.length() > 0) {
            str2 = " (" + ((Object) sb2) + ")";
        }
        objArr[1] = str2;
        throw new IllegalArgumentException(String.format("cannot find a NameResolver for %s%s", objArr));
    }

    static io.grpc.q0 E0(String str, String str2, q0.d dVar, q0.b bVar) {
        io.grpc.q0 D0 = D0(str, dVar, bVar);
        if (str2 == null) {
            return D0;
        }
        return new k(D0, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F0() {
        if (this.O) {
            for (u0 u0Var : this.H) {
                u0Var.b(f45399p0);
            }
            for (j1 j1Var : this.K) {
                j1Var.m().b(f45399p0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G0() {
        if (!this.Q && this.N.get() && this.H.isEmpty() && this.K.isEmpty()) {
            this.V.a(ChannelLogger.ChannelLogLevel.INFO, "Terminated");
            this.W.j(this);
            this.f45429m.b(this.f45427l);
            this.f45432o.b();
            this.f45433p.b();
            this.f45421i.close();
            this.Q = true;
            this.R.countDown();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I0() {
        this.f45436s.d();
        z0();
        J0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J0() {
        this.f45436s.d();
        if (this.D) {
            this.C.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K0() {
        long j10 = this.f45441x;
        if (j10 == -1) {
            return;
        }
        this.f45430m0.k(j10, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M0(boolean z10) {
        boolean z11;
        this.f45436s.d();
        if (z10) {
            com.google.common.base.o.u(this.D, "nameResolver is not started");
            if (this.E != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            com.google.common.base.o.u(z11, "lbHelper is null");
        }
        if (this.C != null) {
            z0();
            this.C.c();
            this.D = false;
            if (z10) {
                this.C = E0(this.f45407b, this.f45409c, this.f45413e, this.f45415f);
            } else {
                this.C = null;
            }
        }
        t tVar = this.E;
        if (tVar != null) {
            tVar.f45477a.d();
            this.E = null;
        }
        this.F = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O0(k0.i iVar) {
        this.F = iVar;
        this.L.r(iVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y0(boolean z10) {
        this.f45430m0.i(z10);
    }

    private void z0() {
        this.f45436s.d();
        y0.c cVar = this.f45424j0;
        if (cVar != null) {
            cVar.a();
            this.f45424j0 = null;
            this.f45426k0 = null;
        }
    }

    void B0() {
        this.f45436s.d();
        if (!this.N.get() && !this.G) {
            if (this.f45422i0.d()) {
                y0(false);
            } else {
                K0();
            }
            if (this.E != null) {
                return;
            }
            this.V.a(ChannelLogger.ChannelLogLevel.INFO, "Exiting idle mode");
            t tVar = new t(this, null);
            tVar.f45477a = this.f45417g.e(tVar);
            this.E = tVar;
            this.C.d(new u(tVar, this.C));
            this.D = true;
        }
    }

    void H0(Throwable th2) {
        if (this.G) {
            return;
        }
        this.G = true;
        y0(true);
        M0(false);
        O0(new e(th2));
        this.X.p(null);
        this.V.a(ChannelLogger.ChannelLogLevel.ERROR, "PANIC! Entering TRANSIENT_FAILURE");
        this.f45442y.b(ConnectivityState.TRANSIENT_FAILURE);
    }

    public ManagedChannelImpl L0() {
        this.V.a(ChannelLogger.ChannelLogLevel.DEBUG, "shutdown() called");
        if (!this.N.compareAndSet(false, true)) {
            return this;
        }
        this.f45436s.execute(new h());
        this.X.n();
        this.f45436s.execute(new b());
        return this;
    }

    @Override // io.grpc.n0
    /* renamed from: N0 */
    public ManagedChannelImpl l() {
        this.V.a(ChannelLogger.ChannelLogLevel.DEBUG, "shutdownNow() called");
        L0();
        this.X.o();
        this.f45436s.execute(new i());
        return this;
    }

    @Override // io.grpc.d
    public String a() {
        return this.A.a();
    }

    @Override // io.grpc.i0
    public io.grpc.d0 c() {
        return this.f45405a;
    }

    @Override // io.grpc.d
    public <ReqT, RespT> io.grpc.f<ReqT, RespT> h(MethodDescriptor<ReqT, RespT> methodDescriptor, io.grpc.c cVar) {
        return this.A.h(methodDescriptor, cVar);
    }

    @Override // io.grpc.n0
    public void i() {
        this.f45436s.execute(new f());
    }

    @Override // io.grpc.n0
    public ConnectivityState j(boolean z10) {
        ConnectivityState a10 = this.f45442y.a();
        if (z10 && a10 == ConnectivityState.IDLE) {
            this.f45436s.execute(new g());
        }
        return a10;
    }

    @Override // io.grpc.n0
    public void k(ConnectivityState connectivityState, Runnable runnable) {
        this.f45436s.execute(new d(runnable, connectivityState));
    }

    public String toString() {
        return com.google.common.base.i.c(this).c("logId", this.f45405a.d()).d("target", this.f45407b).toString();
    }

    /* loaded from: classes5.dex */
    private final class y {

        /* renamed from: a  reason: collision with root package name */
        final Object f45525a;

        /* renamed from: b  reason: collision with root package name */
        Collection<io.grpc.internal.q> f45526b;

        /* renamed from: c  reason: collision with root package name */
        Status f45527c;

        private y() {
            this.f45525a = new Object();
            this.f45526b = new HashSet();
        }

        Status a(s1<?> s1Var) {
            synchronized (this.f45525a) {
                Status status = this.f45527c;
                if (status != null) {
                    return status;
                }
                this.f45526b.add(s1Var);
                return null;
            }
        }

        void b(Status status) {
            synchronized (this.f45525a) {
                if (this.f45527c != null) {
                    return;
                }
                this.f45527c = status;
                boolean isEmpty = this.f45526b.isEmpty();
                if (isEmpty) {
                    ManagedChannelImpl.this.L.f(status);
                }
            }
        }

        void c(Status status) {
            ArrayList<io.grpc.internal.q> arrayList;
            b(status);
            synchronized (this.f45525a) {
                arrayList = new ArrayList(this.f45526b);
            }
            for (io.grpc.internal.q qVar : arrayList) {
                qVar.e(status);
            }
            ManagedChannelImpl.this.L.b(status);
        }

        void d(s1<?> s1Var) {
            Status status;
            synchronized (this.f45525a) {
                this.f45526b.remove(s1Var);
                if (this.f45526b.isEmpty()) {
                    status = this.f45527c;
                    this.f45526b = new HashSet();
                } else {
                    status = null;
                }
            }
            if (status != null) {
                ManagedChannelImpl.this.L.f(status);
            }
        }

        /* synthetic */ y(ManagedChannelImpl managedChannelImpl, a aVar) {
            this();
        }
    }

    /* loaded from: classes5.dex */
    class l extends io.grpc.f<Object, Object> {
        l() {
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
}
