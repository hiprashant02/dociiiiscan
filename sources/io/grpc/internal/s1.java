package io.grpc.internal;

import io.grpc.MethodDescriptor;
import io.grpc.Status;
import io.grpc.internal.ClientStreamListener;
import io.grpc.internal.d2;
import io.grpc.j;
import io.grpc.p0;
import java.io.InputStream;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RetriableStream.java */
/* loaded from: classes5.dex */
public abstract class s1<ReqT> implements io.grpc.internal.q {
    private static final Status A;
    private static Random B;

    /* renamed from: y  reason: collision with root package name */
    static final p0.g<String> f45949y;

    /* renamed from: z  reason: collision with root package name */
    static final p0.g<String> f45950z;

    /* renamed from: a  reason: collision with root package name */
    private final MethodDescriptor<ReqT, ?> f45951a;

    /* renamed from: b  reason: collision with root package name */
    private final Executor f45952b;

    /* renamed from: d  reason: collision with root package name */
    private final ScheduledExecutorService f45954d;

    /* renamed from: e  reason: collision with root package name */
    private final io.grpc.p0 f45955e;

    /* renamed from: f  reason: collision with root package name */
    private final t1 f45956f;

    /* renamed from: g  reason: collision with root package name */
    private final p0 f45957g;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f45958h;

    /* renamed from: j  reason: collision with root package name */
    private final t f45960j;

    /* renamed from: k  reason: collision with root package name */
    private final long f45961k;

    /* renamed from: l  reason: collision with root package name */
    private final long f45962l;

    /* renamed from: m  reason: collision with root package name */
    private final c0 f45963m;

    /* renamed from: r  reason: collision with root package name */
    private long f45968r;

    /* renamed from: s  reason: collision with root package name */
    private ClientStreamListener f45969s;

    /* renamed from: t  reason: collision with root package name */
    private u f45970t;

    /* renamed from: u  reason: collision with root package name */
    private u f45971u;

    /* renamed from: v  reason: collision with root package name */
    private long f45972v;

    /* renamed from: w  reason: collision with root package name */
    private Status f45973w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f45974x;

    /* renamed from: c  reason: collision with root package name */
    private final Executor f45953c = new io.grpc.y0(new a());

    /* renamed from: i  reason: collision with root package name */
    private final Object f45959i = new Object();

    /* renamed from: n  reason: collision with root package name */
    private final t0 f45964n = new t0();

    /* renamed from: o  reason: collision with root package name */
    private volatile z f45965o = new z(new ArrayList(8), Collections.emptyList(), null, null, false, false, false, 0);

    /* renamed from: p  reason: collision with root package name */
    private final AtomicBoolean f45966p = new AtomicBoolean();

    /* renamed from: q  reason: collision with root package name */
    private final AtomicInteger f45967q = new AtomicInteger();

    /* compiled from: RetriableStream.java */
    /* loaded from: classes5.dex */
    class a implements Thread.UncaughtExceptionHandler {
        a() {
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th2) {
            throw Status.k(th2).q("Uncaught exception in the SynchronizationContext. Re-thrown.").d();
        }
    }

    /* compiled from: RetriableStream.java */
    /* loaded from: classes5.dex */
    private final class a0 implements ClientStreamListener {

        /* renamed from: a  reason: collision with root package name */
        final b0 f45976a;

        /* compiled from: RetriableStream.java */
        /* loaded from: classes5.dex */
        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ io.grpc.p0 f45978a;

            a(io.grpc.p0 p0Var) {
                this.f45978a = p0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                s1.this.f45969s.b(this.f45978a);
            }
        }

        /* compiled from: RetriableStream.java */
        /* loaded from: classes5.dex */
        class b implements Runnable {

            /* compiled from: RetriableStream.java */
            /* loaded from: classes5.dex */
            class a implements Runnable {
                a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    a0 a0Var = a0.this;
                    s1.this.c0(s1.this.a0(a0Var.f45976a.f46004d + 1, false));
                }
            }

            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                s1.this.f45952b.execute(new a());
            }
        }

        /* compiled from: RetriableStream.java */
        /* loaded from: classes5.dex */
        class c implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Status f45982a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ ClientStreamListener.RpcProgress f45983b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ io.grpc.p0 f45984c;

            c(Status status, ClientStreamListener.RpcProgress rpcProgress, io.grpc.p0 p0Var) {
                this.f45982a = status;
                this.f45983b = rpcProgress;
                this.f45984c = p0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                s1.this.f45974x = true;
                s1.this.f45969s.c(this.f45982a, this.f45983b, this.f45984c);
            }
        }

        /* compiled from: RetriableStream.java */
        /* loaded from: classes5.dex */
        class d implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Status f45986a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ ClientStreamListener.RpcProgress f45987b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ io.grpc.p0 f45988c;

            d(Status status, ClientStreamListener.RpcProgress rpcProgress, io.grpc.p0 p0Var) {
                this.f45986a = status;
                this.f45987b = rpcProgress;
                this.f45988c = p0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                s1.this.f45974x = true;
                s1.this.f45969s.c(this.f45986a, this.f45987b, this.f45988c);
            }
        }

        /* compiled from: RetriableStream.java */
        /* loaded from: classes5.dex */
        class e implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ b0 f45990a;

            e(b0 b0Var) {
                this.f45990a = b0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                s1.this.c0(this.f45990a);
            }
        }

        /* compiled from: RetriableStream.java */
        /* loaded from: classes5.dex */
        class f implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Status f45992a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ ClientStreamListener.RpcProgress f45993b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ io.grpc.p0 f45994c;

            f(Status status, ClientStreamListener.RpcProgress rpcProgress, io.grpc.p0 p0Var) {
                this.f45992a = status;
                this.f45993b = rpcProgress;
                this.f45994c = p0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                s1.this.f45974x = true;
                s1.this.f45969s.c(this.f45992a, this.f45993b, this.f45994c);
            }
        }

        /* compiled from: RetriableStream.java */
        /* loaded from: classes5.dex */
        class g implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ d2.a f45996a;

            g(d2.a aVar) {
                this.f45996a = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                s1.this.f45969s.a(this.f45996a);
            }
        }

        /* compiled from: RetriableStream.java */
        /* loaded from: classes5.dex */
        class h implements Runnable {
            h() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (!s1.this.f45974x) {
                    s1.this.f45969s.onReady();
                }
            }
        }

        a0(b0 b0Var) {
            this.f45976a = b0Var;
        }

        private Integer d(io.grpc.p0 p0Var) {
            String str = (String) p0Var.g(s1.f45950z);
            if (str != null) {
                try {
                    return Integer.valueOf(str);
                } catch (NumberFormatException unused) {
                    return -1;
                }
            }
            return null;
        }

        private v e(Status status, io.grpc.p0 p0Var) {
            boolean z10;
            Integer d10 = d(p0Var);
            boolean z11 = true;
            boolean z12 = !s1.this.f45957g.f45904c.contains(status.m());
            if (s1.this.f45963m != null && (!z12 || (d10 != null && d10.intValue() < 0))) {
                z10 = !s1.this.f45963m.b();
            } else {
                z10 = false;
            }
            if (z12 || z10) {
                z11 = false;
            }
            return new v(z11, d10);
        }

        private x f(Status status, io.grpc.p0 p0Var) {
            boolean z10;
            s1 s1Var;
            long j10 = 0;
            boolean z11 = false;
            if (s1.this.f45956f == null) {
                return new x(false, 0L);
            }
            boolean contains = s1.this.f45956f.f46076f.contains(status.m());
            Integer d10 = d(p0Var);
            if (s1.this.f45963m != null && (contains || (d10 != null && d10.intValue() < 0))) {
                z10 = !s1.this.f45963m.b();
            } else {
                z10 = false;
            }
            if (s1.this.f45956f.f46071a > this.f45976a.f46004d + 1 && !z10) {
                if (d10 == null) {
                    if (contains) {
                        j10 = (long) (s1.this.f45972v * s1.B.nextDouble());
                        s1.this.f45972v = Math.min((long) (s1Var.f45972v * s1.this.f45956f.f46074d), s1.this.f45956f.f46073c);
                        z11 = true;
                    }
                } else if (d10.intValue() >= 0) {
                    j10 = TimeUnit.MILLISECONDS.toNanos(d10.intValue());
                    s1 s1Var2 = s1.this;
                    s1Var2.f45972v = s1Var2.f45956f.f46072b;
                    z11 = true;
                }
            }
            return new x(z11, j10);
        }

        @Override // io.grpc.internal.d2
        public void a(d2.a aVar) {
            boolean z10;
            z zVar = s1.this.f45965o;
            if (zVar.f46058f != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            com.google.common.base.o.u(z10, "Headers should be received prior to messages.");
            if (zVar.f46058f != this.f45976a) {
                return;
            }
            s1.this.f45953c.execute(new g(aVar));
        }

        @Override // io.grpc.internal.ClientStreamListener
        public void b(io.grpc.p0 p0Var) {
            s1.this.Z(this.f45976a);
            if (s1.this.f45965o.f46058f == this.f45976a) {
                if (s1.this.f45963m != null) {
                    s1.this.f45963m.c();
                }
                s1.this.f45953c.execute(new a(p0Var));
            }
        }

        @Override // io.grpc.internal.ClientStreamListener
        public void c(Status status, ClientStreamListener.RpcProgress rpcProgress, io.grpc.p0 p0Var) {
            u uVar;
            synchronized (s1.this.f45959i) {
                s1 s1Var = s1.this;
                s1Var.f45965o = s1Var.f45965o.g(this.f45976a);
                s1.this.f45964n.a(status.m());
            }
            b0 b0Var = this.f45976a;
            if (b0Var.f46003c) {
                s1.this.Z(b0Var);
                if (s1.this.f45965o.f46058f == this.f45976a) {
                    s1.this.f45953c.execute(new c(status, rpcProgress, p0Var));
                    return;
                }
                return;
            }
            ClientStreamListener.RpcProgress rpcProgress2 = ClientStreamListener.RpcProgress.MISCARRIED;
            if (rpcProgress == rpcProgress2 && s1.this.f45967q.incrementAndGet() > 1000) {
                s1.this.Z(this.f45976a);
                if (s1.this.f45965o.f46058f == this.f45976a) {
                    s1.this.f45953c.execute(new d(Status.f45253t.q("Too many transparent retries. Might be a bug in gRPC").p(status.d()), rpcProgress, p0Var));
                    return;
                }
                return;
            }
            if (s1.this.f45965o.f46058f == null) {
                boolean z10 = false;
                if (rpcProgress == rpcProgress2 || (rpcProgress == ClientStreamListener.RpcProgress.REFUSED && s1.this.f45966p.compareAndSet(false, true))) {
                    b0 a02 = s1.this.a0(this.f45976a.f46004d, true);
                    if (s1.this.f45958h) {
                        synchronized (s1.this.f45959i) {
                            s1 s1Var2 = s1.this;
                            s1Var2.f45965o = s1Var2.f45965o.f(this.f45976a, a02);
                            s1 s1Var3 = s1.this;
                            if (!s1Var3.e0(s1Var3.f45965o) && s1.this.f45965o.f46056d.size() == 1) {
                                z10 = true;
                            }
                        }
                        if (z10) {
                            s1.this.Z(a02);
                        }
                    } else if (s1.this.f45956f == null || s1.this.f45956f.f46071a == 1) {
                        s1.this.Z(a02);
                    }
                    s1.this.f45952b.execute(new e(a02));
                    return;
                } else if (rpcProgress == ClientStreamListener.RpcProgress.DROPPED) {
                    if (s1.this.f45958h) {
                        s1.this.d0();
                    }
                } else {
                    s1.this.f45966p.set(true);
                    if (s1.this.f45958h) {
                        v e10 = e(status, p0Var);
                        if (e10.f46045a) {
                            s1.this.i0(e10.f46046b);
                        }
                        synchronized (s1.this.f45959i) {
                            s1 s1Var4 = s1.this;
                            s1Var4.f45965o = s1Var4.f45965o.e(this.f45976a);
                            if (e10.f46045a) {
                                s1 s1Var5 = s1.this;
                                if (s1Var5.e0(s1Var5.f45965o) || !s1.this.f45965o.f46056d.isEmpty()) {
                                    return;
                                }
                            }
                        }
                    } else {
                        x f10 = f(status, p0Var);
                        if (f10.f46050a) {
                            synchronized (s1.this.f45959i) {
                                s1 s1Var6 = s1.this;
                                uVar = new u(s1Var6.f45959i);
                                s1Var6.f45970t = uVar;
                            }
                            uVar.c(s1.this.f45954d.schedule(new b(), f10.f46051b, TimeUnit.NANOSECONDS));
                            return;
                        }
                    }
                }
            }
            s1.this.Z(this.f45976a);
            if (s1.this.f45965o.f46058f == this.f45976a) {
                s1.this.f45953c.execute(new f(status, rpcProgress, p0Var));
            }
        }

        @Override // io.grpc.internal.d2
        public void onReady() {
            if (!s1.this.isReady()) {
                return;
            }
            s1.this.f45953c.execute(new h());
        }
    }

    /* compiled from: RetriableStream.java */
    /* loaded from: classes5.dex */
    class b implements r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f45999a;

        b(String str) {
            this.f45999a = str;
        }

        @Override // io.grpc.internal.s1.r
        public void a(b0 b0Var) {
            b0Var.f46001a.j(this.f45999a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RetriableStream.java */
    /* loaded from: classes5.dex */
    public static final class b0 {

        /* renamed from: a  reason: collision with root package name */
        io.grpc.internal.q f46001a;

        /* renamed from: b  reason: collision with root package name */
        boolean f46002b;

        /* renamed from: c  reason: collision with root package name */
        boolean f46003c;

        /* renamed from: d  reason: collision with root package name */
        final int f46004d;

        b0(int i10) {
            this.f46004d = i10;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RetriableStream.java */
    /* loaded from: classes5.dex */
    public class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Collection f46005a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ b0 f46006b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Future f46007c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Future f46008d;

        c(Collection collection, b0 b0Var, Future future, Future future2) {
            this.f46005a = collection;
            this.f46006b = b0Var;
            this.f46007c = future;
            this.f46008d = future2;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (b0 b0Var : this.f46005a) {
                if (b0Var != this.f46006b) {
                    b0Var.f46001a.e(s1.A);
                }
            }
            Future future = this.f46007c;
            if (future != null) {
                future.cancel(false);
            }
            Future future2 = this.f46008d;
            if (future2 != null) {
                future2.cancel(false);
            }
            s1.this.g0();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RetriableStream.java */
    /* loaded from: classes5.dex */
    public static final class c0 {

        /* renamed from: a  reason: collision with root package name */
        final int f46010a;

        /* renamed from: b  reason: collision with root package name */
        final int f46011b;

        /* renamed from: c  reason: collision with root package name */
        final int f46012c;

        /* renamed from: d  reason: collision with root package name */
        final AtomicInteger f46013d;

        /* JADX INFO: Access modifiers changed from: package-private */
        public c0(float f10, float f11) {
            AtomicInteger atomicInteger = new AtomicInteger();
            this.f46013d = atomicInteger;
            this.f46012c = (int) (f11 * 1000.0f);
            int i10 = (int) (f10 * 1000.0f);
            this.f46010a = i10;
            this.f46011b = i10 / 2;
            atomicInteger.set(i10);
        }

        boolean a() {
            if (this.f46013d.get() > this.f46011b) {
                return true;
            }
            return false;
        }

        boolean b() {
            int i10;
            int i11;
            do {
                i10 = this.f46013d.get();
                if (i10 == 0) {
                    return false;
                }
                i11 = i10 - 1000;
            } while (!this.f46013d.compareAndSet(i10, Math.max(i11, 0)));
            if (i11 <= this.f46011b) {
                return false;
            }
            return true;
        }

        void c() {
            int i10;
            int i11;
            do {
                i10 = this.f46013d.get();
                i11 = this.f46010a;
                if (i10 == i11) {
                    return;
                }
            } while (!this.f46013d.compareAndSet(i10, Math.min(this.f46012c + i10, i11)));
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c0)) {
                return false;
            }
            c0 c0Var = (c0) obj;
            if (this.f46010a == c0Var.f46010a && this.f46012c == c0Var.f46012c) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return com.google.common.base.k.b(Integer.valueOf(this.f46010a), Integer.valueOf(this.f46012c));
        }
    }

    /* compiled from: RetriableStream.java */
    /* loaded from: classes5.dex */
    class d implements r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ io.grpc.m f46014a;

        d(io.grpc.m mVar) {
            this.f46014a = mVar;
        }

        @Override // io.grpc.internal.s1.r
        public void a(b0 b0Var) {
            b0Var.f46001a.a(this.f46014a);
        }
    }

    /* compiled from: RetriableStream.java */
    /* loaded from: classes5.dex */
    class e implements r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ io.grpc.q f46016a;

        e(io.grpc.q qVar) {
            this.f46016a = qVar;
        }

        @Override // io.grpc.internal.s1.r
        public void a(b0 b0Var) {
            b0Var.f46001a.n(this.f46016a);
        }
    }

    /* compiled from: RetriableStream.java */
    /* loaded from: classes5.dex */
    class f implements r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ io.grpc.s f46018a;

        f(io.grpc.s sVar) {
            this.f46018a = sVar;
        }

        @Override // io.grpc.internal.s1.r
        public void a(b0 b0Var) {
            b0Var.f46001a.f(this.f46018a);
        }
    }

    /* compiled from: RetriableStream.java */
    /* loaded from: classes5.dex */
    class g implements r {
        g() {
        }

        @Override // io.grpc.internal.s1.r
        public void a(b0 b0Var) {
            b0Var.f46001a.flush();
        }
    }

    /* compiled from: RetriableStream.java */
    /* loaded from: classes5.dex */
    class h implements r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f46021a;

        h(boolean z10) {
            this.f46021a = z10;
        }

        @Override // io.grpc.internal.s1.r
        public void a(b0 b0Var) {
            b0Var.f46001a.i(this.f46021a);
        }
    }

    /* compiled from: RetriableStream.java */
    /* loaded from: classes5.dex */
    class i implements r {
        i() {
        }

        @Override // io.grpc.internal.s1.r
        public void a(b0 b0Var) {
            b0Var.f46001a.l();
        }
    }

    /* compiled from: RetriableStream.java */
    /* loaded from: classes5.dex */
    class j implements r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f46024a;

        j(int i10) {
            this.f46024a = i10;
        }

        @Override // io.grpc.internal.s1.r
        public void a(b0 b0Var) {
            b0Var.f46001a.c(this.f46024a);
        }
    }

    /* compiled from: RetriableStream.java */
    /* loaded from: classes5.dex */
    class k implements r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f46026a;

        k(int i10) {
            this.f46026a = i10;
        }

        @Override // io.grpc.internal.s1.r
        public void a(b0 b0Var) {
            b0Var.f46001a.d(this.f46026a);
        }
    }

    /* compiled from: RetriableStream.java */
    /* loaded from: classes5.dex */
    class l implements r {
        l() {
        }

        @Override // io.grpc.internal.s1.r
        public void a(b0 b0Var) {
            b0Var.f46001a.h();
        }
    }

    /* compiled from: RetriableStream.java */
    /* loaded from: classes5.dex */
    class m implements r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f46029a;

        m(int i10) {
            this.f46029a = i10;
        }

        @Override // io.grpc.internal.s1.r
        public void a(b0 b0Var) {
            b0Var.f46001a.b(this.f46029a);
        }
    }

    /* compiled from: RetriableStream.java */
    /* loaded from: classes5.dex */
    class n implements r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Object f46031a;

        n(Object obj) {
            this.f46031a = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.grpc.internal.s1.r
        public void a(b0 b0Var) {
            b0Var.f46001a.g(s1.this.f45951a.j(this.f46031a));
            b0Var.f46001a.flush();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RetriableStream.java */
    /* loaded from: classes5.dex */
    public class o extends j.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ io.grpc.j f46033a;

        o(io.grpc.j jVar) {
            this.f46033a = jVar;
        }

        @Override // io.grpc.j.a
        public io.grpc.j a(j.b bVar, io.grpc.p0 p0Var) {
            return this.f46033a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RetriableStream.java */
    /* loaded from: classes5.dex */
    public class p implements Runnable {
        p() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!s1.this.f45974x) {
                s1.this.f45969s.onReady();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RetriableStream.java */
    /* loaded from: classes5.dex */
    public class q implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Status f46036a;

        q(Status status) {
            this.f46036a = status;
        }

        @Override // java.lang.Runnable
        public void run() {
            s1.this.f45974x = true;
            s1.this.f45969s.c(this.f46036a, ClientStreamListener.RpcProgress.PROCESSED, new io.grpc.p0());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RetriableStream.java */
    /* loaded from: classes5.dex */
    public interface r {
        void a(b0 b0Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RetriableStream.java */
    /* loaded from: classes5.dex */
    public class s extends io.grpc.j {

        /* renamed from: a  reason: collision with root package name */
        private final b0 f46038a;

        /* renamed from: b  reason: collision with root package name */
        long f46039b;

        s(b0 b0Var) {
            this.f46038a = b0Var;
        }

        @Override // io.grpc.x0
        public void h(long j10) {
            Runnable runnable;
            if (s1.this.f45965o.f46058f == null) {
                synchronized (s1.this.f45959i) {
                    if (s1.this.f45965o.f46058f == null && !this.f46038a.f46002b) {
                        long j11 = this.f46039b + j10;
                        this.f46039b = j11;
                        if (j11 <= s1.this.f45968r) {
                            return;
                        }
                        if (this.f46039b > s1.this.f45961k) {
                            this.f46038a.f46003c = true;
                        } else {
                            long a10 = s1.this.f45960j.a(this.f46039b - s1.this.f45968r);
                            s1.this.f45968r = this.f46039b;
                            if (a10 > s1.this.f45962l) {
                                this.f46038a.f46003c = true;
                            }
                        }
                        b0 b0Var = this.f46038a;
                        if (b0Var.f46003c) {
                            runnable = s1.this.Y(b0Var);
                        } else {
                            runnable = null;
                        }
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RetriableStream.java */
    /* loaded from: classes5.dex */
    public static final class t {

        /* renamed from: a  reason: collision with root package name */
        private final AtomicLong f46041a = new AtomicLong();

        long a(long j10) {
            return this.f46041a.addAndGet(j10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RetriableStream.java */
    /* loaded from: classes5.dex */
    public static final class u {

        /* renamed from: a  reason: collision with root package name */
        final Object f46042a;

        /* renamed from: b  reason: collision with root package name */
        Future<?> f46043b;

        /* renamed from: c  reason: collision with root package name */
        boolean f46044c;

        u(Object obj) {
            this.f46042a = obj;
        }

        boolean a() {
            return this.f46044c;
        }

        Future<?> b() {
            this.f46044c = true;
            return this.f46043b;
        }

        void c(Future<?> future) {
            synchronized (this.f46042a) {
                if (!this.f46044c) {
                    this.f46043b = future;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RetriableStream.java */
    /* loaded from: classes5.dex */
    public static final class v {

        /* renamed from: a  reason: collision with root package name */
        final boolean f46045a;

        /* renamed from: b  reason: collision with root package name */
        final Integer f46046b;

        public v(boolean z10, Integer num) {
            this.f46045a = z10;
            this.f46046b = num;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RetriableStream.java */
    /* loaded from: classes5.dex */
    public final class w implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final u f46047a;

        /* compiled from: RetriableStream.java */
        /* loaded from: classes5.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                u uVar;
                s1 s1Var = s1.this;
                boolean z10 = false;
                b0 a02 = s1Var.a0(s1Var.f45965o.f46057e, false);
                synchronized (s1.this.f45959i) {
                    uVar = null;
                    if (w.this.f46047a.a()) {
                        z10 = true;
                    } else {
                        s1 s1Var2 = s1.this;
                        s1Var2.f45965o = s1Var2.f45965o.a(a02);
                        s1 s1Var3 = s1.this;
                        if (s1Var3.e0(s1Var3.f45965o) && (s1.this.f45963m == null || s1.this.f45963m.a())) {
                            s1 s1Var4 = s1.this;
                            uVar = new u(s1Var4.f45959i);
                            s1Var4.f45971u = uVar;
                        } else {
                            s1 s1Var5 = s1.this;
                            s1Var5.f45965o = s1Var5.f45965o.d();
                            s1.this.f45971u = null;
                        }
                    }
                }
                if (z10) {
                    a02.f46001a.e(Status.f45240g.q("Unneeded hedging"));
                    return;
                }
                if (uVar != null) {
                    uVar.c(s1.this.f45954d.schedule(new w(uVar), s1.this.f45957g.f45903b, TimeUnit.NANOSECONDS));
                }
                s1.this.c0(a02);
            }
        }

        w(u uVar) {
            this.f46047a = uVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            s1.this.f45952b.execute(new a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RetriableStream.java */
    /* loaded from: classes5.dex */
    public static final class x {

        /* renamed from: a  reason: collision with root package name */
        final boolean f46050a;

        /* renamed from: b  reason: collision with root package name */
        final long f46051b;

        x(boolean z10, long j10) {
            this.f46050a = z10;
            this.f46051b = j10;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RetriableStream.java */
    /* loaded from: classes5.dex */
    public class y implements r {
        y() {
        }

        @Override // io.grpc.internal.s1.r
        public void a(b0 b0Var) {
            b0Var.f46001a.o(new a0(b0Var));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RetriableStream.java */
    /* loaded from: classes5.dex */
    public static final class z {

        /* renamed from: a  reason: collision with root package name */
        final boolean f46053a;

        /* renamed from: b  reason: collision with root package name */
        final List<r> f46054b;

        /* renamed from: c  reason: collision with root package name */
        final Collection<b0> f46055c;

        /* renamed from: d  reason: collision with root package name */
        final Collection<b0> f46056d;

        /* renamed from: e  reason: collision with root package name */
        final int f46057e;

        /* renamed from: f  reason: collision with root package name */
        final b0 f46058f;

        /* renamed from: g  reason: collision with root package name */
        final boolean f46059g;

        /* renamed from: h  reason: collision with root package name */
        final boolean f46060h;

        z(List<r> list, Collection<b0> collection, Collection<b0> collection2, b0 b0Var, boolean z10, boolean z11, boolean z12, int i10) {
            boolean z13;
            boolean z14;
            boolean z15;
            this.f46054b = list;
            this.f46055c = (Collection) com.google.common.base.o.o(collection, "drainedSubstreams");
            this.f46058f = b0Var;
            this.f46056d = collection2;
            this.f46059g = z10;
            this.f46053a = z11;
            this.f46060h = z12;
            this.f46057e = i10;
            boolean z16 = false;
            if (z11 && list != null) {
                z13 = false;
            } else {
                z13 = true;
            }
            com.google.common.base.o.u(z13, "passThrough should imply buffer is null");
            if (z11 && b0Var == null) {
                z14 = false;
            } else {
                z14 = true;
            }
            com.google.common.base.o.u(z14, "passThrough should imply winningSubstream != null");
            if (z11 && ((collection.size() != 1 || !collection.contains(b0Var)) && (collection.size() != 0 || !b0Var.f46002b))) {
                z15 = false;
            } else {
                z15 = true;
            }
            com.google.common.base.o.u(z15, "passThrough should imply winningSubstream is drained");
            com.google.common.base.o.u((z10 && b0Var == null) ? z16 : true, "cancelled should imply committed");
        }

        z a(b0 b0Var) {
            boolean z10;
            Collection unmodifiableCollection;
            com.google.common.base.o.u(!this.f46060h, "hedging frozen");
            if (this.f46058f == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            com.google.common.base.o.u(z10, "already committed");
            if (this.f46056d == null) {
                unmodifiableCollection = Collections.singleton(b0Var);
            } else {
                ArrayList arrayList = new ArrayList(this.f46056d);
                arrayList.add(b0Var);
                unmodifiableCollection = Collections.unmodifiableCollection(arrayList);
            }
            return new z(this.f46054b, this.f46055c, unmodifiableCollection, this.f46058f, this.f46059g, this.f46053a, this.f46060h, this.f46057e + 1);
        }

        z b() {
            return new z(this.f46054b, this.f46055c, this.f46056d, this.f46058f, true, this.f46053a, this.f46060h, this.f46057e);
        }

        z c(b0 b0Var) {
            boolean z10;
            List<r> list;
            Collection emptyList;
            boolean z11;
            if (this.f46058f == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            com.google.common.base.o.u(z10, "Already committed");
            List<r> list2 = this.f46054b;
            if (this.f46055c.contains(b0Var)) {
                emptyList = Collections.singleton(b0Var);
                z11 = true;
                list = null;
            } else {
                list = list2;
                emptyList = Collections.emptyList();
                z11 = false;
            }
            return new z(list, emptyList, this.f46056d, b0Var, this.f46059g, z11, this.f46060h, this.f46057e);
        }

        z d() {
            if (this.f46060h) {
                return this;
            }
            return new z(this.f46054b, this.f46055c, this.f46056d, this.f46058f, this.f46059g, this.f46053a, true, this.f46057e);
        }

        z e(b0 b0Var) {
            ArrayList arrayList = new ArrayList(this.f46056d);
            arrayList.remove(b0Var);
            return new z(this.f46054b, this.f46055c, Collections.unmodifiableCollection(arrayList), this.f46058f, this.f46059g, this.f46053a, this.f46060h, this.f46057e);
        }

        z f(b0 b0Var, b0 b0Var2) {
            ArrayList arrayList = new ArrayList(this.f46056d);
            arrayList.remove(b0Var);
            arrayList.add(b0Var2);
            return new z(this.f46054b, this.f46055c, Collections.unmodifiableCollection(arrayList), this.f46058f, this.f46059g, this.f46053a, this.f46060h, this.f46057e);
        }

        z g(b0 b0Var) {
            b0Var.f46002b = true;
            if (this.f46055c.contains(b0Var)) {
                ArrayList arrayList = new ArrayList(this.f46055c);
                arrayList.remove(b0Var);
                return new z(this.f46054b, Collections.unmodifiableCollection(arrayList), this.f46056d, this.f46058f, this.f46059g, this.f46053a, this.f46060h, this.f46057e);
            }
            return this;
        }

        z h(b0 b0Var) {
            Collection unmodifiableCollection;
            boolean z10;
            boolean z11 = true;
            com.google.common.base.o.u(!this.f46053a, "Already passThrough");
            if (b0Var.f46002b) {
                unmodifiableCollection = this.f46055c;
            } else if (this.f46055c.isEmpty()) {
                unmodifiableCollection = Collections.singletonList(b0Var);
            } else {
                ArrayList arrayList = new ArrayList(this.f46055c);
                arrayList.add(b0Var);
                unmodifiableCollection = Collections.unmodifiableCollection(arrayList);
            }
            Collection collection = unmodifiableCollection;
            b0 b0Var2 = this.f46058f;
            if (b0Var2 != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            List<r> list = this.f46054b;
            if (z10) {
                if (b0Var2 != b0Var) {
                    z11 = false;
                }
                com.google.common.base.o.u(z11, "Another RPC attempt has already committed");
                list = null;
            }
            return new z(list, collection, this.f46056d, this.f46058f, this.f46059g, z10, this.f46060h, this.f46057e);
        }
    }

    static {
        p0.d<String> dVar = io.grpc.p0.f46499e;
        f45949y = p0.g.e("grpc-previous-rpc-attempts", dVar);
        f45950z = p0.g.e("grpc-retry-pushback-ms", dVar);
        A = Status.f45240g.q("Stream thrown away because RetriableStream committed");
        B = new Random();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public s1(MethodDescriptor<ReqT, ?> methodDescriptor, io.grpc.p0 p0Var, t tVar, long j10, long j11, Executor executor, ScheduledExecutorService scheduledExecutorService, t1 t1Var, p0 p0Var2, c0 c0Var) {
        boolean z10;
        this.f45951a = methodDescriptor;
        this.f45960j = tVar;
        this.f45961k = j10;
        this.f45962l = j11;
        this.f45952b = executor;
        this.f45954d = scheduledExecutorService;
        this.f45955e = p0Var;
        this.f45956f = t1Var;
        if (t1Var != null) {
            this.f45972v = t1Var.f46072b;
        }
        this.f45957g = p0Var2;
        if (t1Var != null && p0Var2 != null) {
            z10 = false;
        } else {
            z10 = true;
        }
        com.google.common.base.o.e(z10, "Should not provide both retryPolicy and hedgingPolicy");
        this.f45958h = p0Var2 != null;
        this.f45963m = c0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Runnable Y(b0 b0Var) {
        Future<?> future;
        Future<?> future2;
        synchronized (this.f45959i) {
            if (this.f45965o.f46058f != null) {
                return null;
            }
            Collection<b0> collection = this.f45965o.f46055c;
            this.f45965o = this.f45965o.c(b0Var);
            this.f45960j.a(-this.f45968r);
            u uVar = this.f45970t;
            if (uVar != null) {
                Future<?> b10 = uVar.b();
                this.f45970t = null;
                future = b10;
            } else {
                future = null;
            }
            u uVar2 = this.f45971u;
            if (uVar2 != null) {
                Future<?> b11 = uVar2.b();
                this.f45971u = null;
                future2 = b11;
            } else {
                future2 = null;
            }
            return new c(collection, b0Var, future, future2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z(b0 b0Var) {
        Runnable Y = Y(b0Var);
        if (Y != null) {
            Y.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public b0 a0(int i10, boolean z10) {
        b0 b0Var = new b0(i10);
        b0Var.f46001a = f0(k0(this.f45955e, i10), new o(new s(b0Var)), i10, z10);
        return b0Var;
    }

    private void b0(r rVar) {
        Collection<b0> collection;
        synchronized (this.f45959i) {
            if (!this.f45965o.f46053a) {
                this.f45965o.f46054b.add(rVar);
            }
            collection = this.f45965o.f46055c;
        }
        for (b0 b0Var : collection) {
            rVar.a(b0Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0035, code lost:
        if (r1 == null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0037, code lost:
        r8.f45953c.execute(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x003c, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x003d, code lost:
        r0 = r9.f46001a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0043, code lost:
        if (r8.f45965o.f46058f != r9) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0045, code lost:
        r9 = r8.f45973w;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0048, code lost:
        r9 = io.grpc.internal.s1.A;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x004a, code lost:
        r0.e(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x004d, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x007b, code lost:
        r2 = r3.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0083, code lost:
        if (r2.hasNext() == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0085, code lost:
        r4 = (io.grpc.internal.s1.r) r2.next();
        r4.a(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0090, code lost:
        if ((r4 instanceof io.grpc.internal.s1.y) == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0092, code lost:
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0093, code lost:
        if (r0 == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0095, code lost:
        r4 = r8.f45965o;
        r5 = r4.f46058f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0099, code lost:
        if (r5 == null) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x009b, code lost:
        if (r5 == r9) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00a0, code lost:
        if (r4.f46059g == false) goto L52;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void c0(io.grpc.internal.s1.b0 r9) {
        /*
            r8 = this;
            r0 = 0
            r1 = 0
            r2 = r0
            r3 = r1
        L4:
            java.lang.Object r4 = r8.f45959i
            monitor-enter(r4)
            io.grpc.internal.s1$z r5 = r8.f45965o     // Catch: java.lang.Throwable -> La5
            if (r0 == 0) goto L19
            io.grpc.internal.s1$b0 r6 = r5.f46058f     // Catch: java.lang.Throwable -> La5
            if (r6 == 0) goto L13
            if (r6 == r9) goto L13
            monitor-exit(r4)     // Catch: java.lang.Throwable -> La5
            goto L35
        L13:
            boolean r6 = r5.f46059g     // Catch: java.lang.Throwable -> La5
            if (r6 == 0) goto L19
            monitor-exit(r4)     // Catch: java.lang.Throwable -> La5
            goto L35
        L19:
            java.util.List<io.grpc.internal.s1$r> r6 = r5.f46054b     // Catch: java.lang.Throwable -> La5
            int r6 = r6.size()     // Catch: java.lang.Throwable -> La5
            if (r2 != r6) goto L4e
            io.grpc.internal.s1$z r0 = r5.h(r9)     // Catch: java.lang.Throwable -> La5
            r8.f45965o = r0     // Catch: java.lang.Throwable -> La5
            boolean r0 = r8.isReady()     // Catch: java.lang.Throwable -> La5
            if (r0 != 0) goto L2f
            monitor-exit(r4)     // Catch: java.lang.Throwable -> La5
            return
        L2f:
            io.grpc.internal.s1$p r1 = new io.grpc.internal.s1$p     // Catch: java.lang.Throwable -> La5
            r1.<init>()     // Catch: java.lang.Throwable -> La5
            monitor-exit(r4)     // Catch: java.lang.Throwable -> La5
        L35:
            if (r1 == 0) goto L3d
            java.util.concurrent.Executor r9 = r8.f45953c
            r9.execute(r1)
            return
        L3d:
            io.grpc.internal.q r0 = r9.f46001a
            io.grpc.internal.s1$z r1 = r8.f45965o
            io.grpc.internal.s1$b0 r1 = r1.f46058f
            if (r1 != r9) goto L48
            io.grpc.Status r9 = r8.f45973w
            goto L4a
        L48:
            io.grpc.Status r9 = io.grpc.internal.s1.A
        L4a:
            r0.e(r9)
            return
        L4e:
            boolean r6 = r9.f46002b     // Catch: java.lang.Throwable -> La5
            if (r6 == 0) goto L54
            monitor-exit(r4)     // Catch: java.lang.Throwable -> La5
            return
        L54:
            int r6 = r2 + 128
            java.util.List<io.grpc.internal.s1$r> r7 = r5.f46054b     // Catch: java.lang.Throwable -> La5
            int r7 = r7.size()     // Catch: java.lang.Throwable -> La5
            int r6 = java.lang.Math.min(r6, r7)     // Catch: java.lang.Throwable -> La5
            if (r3 != 0) goto L6e
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> La5
            java.util.List<io.grpc.internal.s1$r> r5 = r5.f46054b     // Catch: java.lang.Throwable -> La5
            java.util.List r2 = r5.subList(r2, r6)     // Catch: java.lang.Throwable -> La5
            r3.<init>(r2)     // Catch: java.lang.Throwable -> La5
            goto L7a
        L6e:
            r3.clear()     // Catch: java.lang.Throwable -> La5
            java.util.List<io.grpc.internal.s1$r> r5 = r5.f46054b     // Catch: java.lang.Throwable -> La5
            java.util.List r2 = r5.subList(r2, r6)     // Catch: java.lang.Throwable -> La5
            r3.addAll(r2)     // Catch: java.lang.Throwable -> La5
        L7a:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> La5
            java.util.Iterator r2 = r3.iterator()
        L7f:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto La2
            java.lang.Object r4 = r2.next()
            io.grpc.internal.s1$r r4 = (io.grpc.internal.s1.r) r4
            r4.a(r9)
            boolean r4 = r4 instanceof io.grpc.internal.s1.y
            if (r4 == 0) goto L93
            r0 = 1
        L93:
            if (r0 == 0) goto L7f
            io.grpc.internal.s1$z r4 = r8.f45965o
            io.grpc.internal.s1$b0 r5 = r4.f46058f
            if (r5 == 0) goto L9e
            if (r5 == r9) goto L9e
            goto La2
        L9e:
            boolean r4 = r4.f46059g
            if (r4 == 0) goto L7f
        La2:
            r2 = r6
            goto L4
        La5:
            r9 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> La5
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.grpc.internal.s1.c0(io.grpc.internal.s1$b0):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d0() {
        Future<?> future;
        synchronized (this.f45959i) {
            u uVar = this.f45971u;
            future = null;
            if (uVar != null) {
                Future<?> b10 = uVar.b();
                this.f45971u = null;
                future = b10;
            }
            this.f45965o = this.f45965o.d();
        }
        if (future != null) {
            future.cancel(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e0(z zVar) {
        if (zVar.f46058f == null && zVar.f46057e < this.f45957g.f45902a && !zVar.f46060h) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i0(Integer num) {
        if (num == null) {
            return;
        }
        if (num.intValue() < 0) {
            d0();
            return;
        }
        synchronized (this.f45959i) {
            u uVar = this.f45971u;
            if (uVar == null) {
                return;
            }
            Future<?> b10 = uVar.b();
            u uVar2 = new u(this.f45959i);
            this.f45971u = uVar2;
            if (b10 != null) {
                b10.cancel(false);
            }
            uVar2.c(this.f45954d.schedule(new w(uVar2), num.intValue(), TimeUnit.MILLISECONDS));
        }
    }

    @Override // io.grpc.internal.c2
    public final void a(io.grpc.m mVar) {
        b0(new d(mVar));
    }

    @Override // io.grpc.internal.c2
    public final void b(int i10) {
        z zVar = this.f45965o;
        if (zVar.f46053a) {
            zVar.f46058f.f46001a.b(i10);
        } else {
            b0(new m(i10));
        }
    }

    @Override // io.grpc.internal.q
    public final void c(int i10) {
        b0(new j(i10));
    }

    @Override // io.grpc.internal.q
    public final void d(int i10) {
        b0(new k(i10));
    }

    @Override // io.grpc.internal.q
    public final void e(Status status) {
        b0 b0Var;
        b0 b0Var2 = new b0(0);
        b0Var2.f46001a = new h1();
        Runnable Y = Y(b0Var2);
        if (Y != null) {
            Y.run();
            this.f45953c.execute(new q(status));
            return;
        }
        synchronized (this.f45959i) {
            if (this.f45965o.f46055c.contains(this.f45965o.f46058f)) {
                b0Var = this.f45965o.f46058f;
            } else {
                this.f45973w = status;
                b0Var = null;
            }
            this.f45965o = this.f45965o.b();
        }
        if (b0Var != null) {
            b0Var.f46001a.e(status);
        }
    }

    @Override // io.grpc.internal.q
    public final void f(io.grpc.s sVar) {
        b0(new f(sVar));
    }

    abstract io.grpc.internal.q f0(io.grpc.p0 p0Var, j.a aVar, int i10, boolean z10);

    @Override // io.grpc.internal.c2
    public final void flush() {
        z zVar = this.f45965o;
        if (zVar.f46053a) {
            zVar.f46058f.f46001a.flush();
        } else {
            b0(new g());
        }
    }

    @Override // io.grpc.internal.c2
    public final void g(InputStream inputStream) {
        throw new IllegalStateException("RetriableStream.writeMessage() should not be called directly");
    }

    abstract void g0();

    @Override // io.grpc.internal.c2
    public void h() {
        b0(new l());
    }

    abstract Status h0();

    @Override // io.grpc.internal.q
    public final void i(boolean z10) {
        b0(new h(z10));
    }

    @Override // io.grpc.internal.c2
    public final boolean isReady() {
        for (b0 b0Var : this.f45965o.f46055c) {
            if (b0Var.f46001a.isReady()) {
                return true;
            }
        }
        return false;
    }

    @Override // io.grpc.internal.q
    public final void j(String str) {
        b0(new b(str));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void j0(ReqT reqt) {
        z zVar = this.f45965o;
        if (zVar.f46053a) {
            zVar.f46058f.f46001a.g(this.f45951a.j(reqt));
        } else {
            b0(new n(reqt));
        }
    }

    @Override // io.grpc.internal.q
    public void k(t0 t0Var) {
        z zVar;
        synchronized (this.f45959i) {
            t0Var.b("closed", this.f45964n);
            zVar = this.f45965o;
        }
        if (zVar.f46058f != null) {
            t0 t0Var2 = new t0();
            zVar.f46058f.f46001a.k(t0Var2);
            t0Var.b("committed", t0Var2);
            return;
        }
        t0 t0Var3 = new t0();
        for (b0 b0Var : zVar.f46055c) {
            t0 t0Var4 = new t0();
            b0Var.f46001a.k(t0Var4);
            t0Var3.a(t0Var4);
        }
        t0Var.b(com.vungle.ads.internal.presenter.i.OPEN, t0Var3);
    }

    final io.grpc.p0 k0(io.grpc.p0 p0Var, int i10) {
        io.grpc.p0 p0Var2 = new io.grpc.p0();
        p0Var2.m(p0Var);
        if (i10 > 0) {
            p0Var2.p(f45949y, String.valueOf(i10));
        }
        return p0Var2;
    }

    @Override // io.grpc.internal.q
    public final void l() {
        b0(new i());
    }

    @Override // io.grpc.internal.q
    public final void n(io.grpc.q qVar) {
        b0(new e(qVar));
    }

    @Override // io.grpc.internal.q
    public final void o(ClientStreamListener clientStreamListener) {
        u uVar;
        c0 c0Var;
        this.f45969s = clientStreamListener;
        Status h02 = h0();
        if (h02 != null) {
            e(h02);
            return;
        }
        synchronized (this.f45959i) {
            this.f45965o.f46054b.add(new y());
        }
        b0 a02 = a0(0, false);
        if (this.f45958h) {
            synchronized (this.f45959i) {
                this.f45965o = this.f45965o.a(a02);
                if (e0(this.f45965o) && ((c0Var = this.f45963m) == null || c0Var.a())) {
                    uVar = new u(this.f45959i);
                    this.f45971u = uVar;
                } else {
                    uVar = null;
                }
            }
            if (uVar != null) {
                uVar.c(this.f45954d.schedule(new w(uVar), this.f45957g.f45903b, TimeUnit.NANOSECONDS));
            }
        }
        c0(a02);
    }
}
