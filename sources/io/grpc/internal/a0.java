package io.grpc.internal;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import io.grpc.Status;
import io.grpc.internal.ClientStreamListener;
import io.grpc.internal.d2;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
/* compiled from: DelayedStream.java */
/* loaded from: classes5.dex */
class a0 implements q {

    /* renamed from: a  reason: collision with root package name */
    private volatile boolean f45581a;

    /* renamed from: b  reason: collision with root package name */
    private ClientStreamListener f45582b;

    /* renamed from: c  reason: collision with root package name */
    private q f45583c;

    /* renamed from: d  reason: collision with root package name */
    private Status f45584d;

    /* renamed from: f  reason: collision with root package name */
    private o f45586f;

    /* renamed from: g  reason: collision with root package name */
    private long f45587g;

    /* renamed from: h  reason: collision with root package name */
    private long f45588h;

    /* renamed from: e  reason: collision with root package name */
    private List<Runnable> f45585e = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    private List<Runnable> f45589i = new ArrayList();

    /* compiled from: DelayedStream.java */
    /* loaded from: classes5.dex */
    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f45590a;

        a(int i10) {
            this.f45590a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            a0.this.f45583c.b(this.f45590a);
        }
    }

    /* compiled from: DelayedStream.java */
    /* loaded from: classes5.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a0.this.f45583c.h();
        }
    }

    /* compiled from: DelayedStream.java */
    /* loaded from: classes5.dex */
    class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ io.grpc.m f45593a;

        c(io.grpc.m mVar) {
            this.f45593a = mVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            a0.this.f45583c.a(this.f45593a);
        }
    }

    /* compiled from: DelayedStream.java */
    /* loaded from: classes5.dex */
    class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f45595a;

        d(boolean z10) {
            this.f45595a = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            a0.this.f45583c.i(this.f45595a);
        }
    }

    /* compiled from: DelayedStream.java */
    /* loaded from: classes5.dex */
    class e implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ io.grpc.s f45597a;

        e(io.grpc.s sVar) {
            this.f45597a = sVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            a0.this.f45583c.f(this.f45597a);
        }
    }

    /* compiled from: DelayedStream.java */
    /* loaded from: classes5.dex */
    class f implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f45599a;

        f(int i10) {
            this.f45599a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            a0.this.f45583c.c(this.f45599a);
        }
    }

    /* compiled from: DelayedStream.java */
    /* loaded from: classes5.dex */
    class g implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f45601a;

        g(int i10) {
            this.f45601a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            a0.this.f45583c.d(this.f45601a);
        }
    }

    /* compiled from: DelayedStream.java */
    /* loaded from: classes5.dex */
    class h implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ io.grpc.q f45603a;

        h(io.grpc.q qVar) {
            this.f45603a = qVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            a0.this.f45583c.n(this.f45603a);
        }
    }

    /* compiled from: DelayedStream.java */
    /* loaded from: classes5.dex */
    class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a0.this.s();
        }
    }

    /* compiled from: DelayedStream.java */
    /* loaded from: classes5.dex */
    class j implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f45606a;

        j(String str) {
            this.f45606a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            a0.this.f45583c.j(this.f45606a);
        }
    }

    /* compiled from: DelayedStream.java */
    /* loaded from: classes5.dex */
    class k implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ InputStream f45608a;

        k(InputStream inputStream) {
            this.f45608a = inputStream;
        }

        @Override // java.lang.Runnable
        public void run() {
            a0.this.f45583c.g(this.f45608a);
        }
    }

    /* compiled from: DelayedStream.java */
    /* loaded from: classes5.dex */
    class l implements Runnable {
        l() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a0.this.f45583c.flush();
        }
    }

    /* compiled from: DelayedStream.java */
    /* loaded from: classes5.dex */
    class m implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Status f45611a;

        m(Status status) {
            this.f45611a = status;
        }

        @Override // java.lang.Runnable
        public void run() {
            a0.this.f45583c.e(this.f45611a);
        }
    }

    /* compiled from: DelayedStream.java */
    /* loaded from: classes5.dex */
    class n implements Runnable {
        n() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a0.this.f45583c.l();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DelayedStream.java */
    /* loaded from: classes5.dex */
    public static class o implements ClientStreamListener {

        /* renamed from: a  reason: collision with root package name */
        private final ClientStreamListener f45614a;

        /* renamed from: b  reason: collision with root package name */
        private volatile boolean f45615b;

        /* renamed from: c  reason: collision with root package name */
        private List<Runnable> f45616c = new ArrayList();

        /* compiled from: DelayedStream.java */
        /* loaded from: classes5.dex */
        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ d2.a f45617a;

            a(d2.a aVar) {
                this.f45617a = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                o.this.f45614a.a(this.f45617a);
            }
        }

        /* compiled from: DelayedStream.java */
        /* loaded from: classes5.dex */
        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                o.this.f45614a.onReady();
            }
        }

        /* compiled from: DelayedStream.java */
        /* loaded from: classes5.dex */
        class c implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ io.grpc.p0 f45620a;

            c(io.grpc.p0 p0Var) {
                this.f45620a = p0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                o.this.f45614a.b(this.f45620a);
            }
        }

        /* compiled from: DelayedStream.java */
        /* loaded from: classes5.dex */
        class d implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Status f45622a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ ClientStreamListener.RpcProgress f45623b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ io.grpc.p0 f45624c;

            d(Status status, ClientStreamListener.RpcProgress rpcProgress, io.grpc.p0 p0Var) {
                this.f45622a = status;
                this.f45623b = rpcProgress;
                this.f45624c = p0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                o.this.f45614a.c(this.f45622a, this.f45623b, this.f45624c);
            }
        }

        public o(ClientStreamListener clientStreamListener) {
            this.f45614a = clientStreamListener;
        }

        private void e(Runnable runnable) {
            synchronized (this) {
                if (!this.f45615b) {
                    this.f45616c.add(runnable);
                } else {
                    runnable.run();
                }
            }
        }

        @Override // io.grpc.internal.d2
        public void a(d2.a aVar) {
            if (this.f45615b) {
                this.f45614a.a(aVar);
            } else {
                e(new a(aVar));
            }
        }

        @Override // io.grpc.internal.ClientStreamListener
        public void b(io.grpc.p0 p0Var) {
            e(new c(p0Var));
        }

        @Override // io.grpc.internal.ClientStreamListener
        public void c(Status status, ClientStreamListener.RpcProgress rpcProgress, io.grpc.p0 p0Var) {
            e(new d(status, rpcProgress, p0Var));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void f() {
            List<Runnable> list;
            List arrayList = new ArrayList();
            while (true) {
                synchronized (this) {
                    if (this.f45616c.isEmpty()) {
                        this.f45616c = null;
                        this.f45615b = true;
                        return;
                    }
                    list = this.f45616c;
                    this.f45616c = arrayList;
                }
                for (Runnable runnable : list) {
                    runnable.run();
                }
                list.clear();
                arrayList = list;
            }
        }

        @Override // io.grpc.internal.d2
        public void onReady() {
            if (this.f45615b) {
                this.f45614a.onReady();
            } else {
                e(new b());
            }
        }
    }

    private void r(Runnable runnable) {
        boolean z10;
        if (this.f45582b != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.common.base.o.u(z10, "May only be called after start");
        synchronized (this) {
            if (!this.f45581a) {
                this.f45585e.add(runnable);
            } else {
                runnable.run();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0022, code lost:
        r0 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002a, code lost:
        if (r0.hasNext() == false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
        ((java.lang.Runnable) r0.next()).run();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void s() {
        /*
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L5:
            monitor-enter(r3)
            java.util.List<java.lang.Runnable> r1 = r3.f45585e     // Catch: java.lang.Throwable -> L3b
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L3b
            if (r1 == 0) goto L1d
            r0 = 0
            r3.f45585e = r0     // Catch: java.lang.Throwable -> L3b
            r0 = 1
            r3.f45581a = r0     // Catch: java.lang.Throwable -> L3b
            io.grpc.internal.a0$o r0 = r3.f45586f     // Catch: java.lang.Throwable -> L3b
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L3b
            if (r0 == 0) goto L1c
            r0.f()
        L1c:
            return
        L1d:
            java.util.List<java.lang.Runnable> r1 = r3.f45585e     // Catch: java.lang.Throwable -> L3b
            r3.f45585e = r0     // Catch: java.lang.Throwable -> L3b
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L3b
            java.util.Iterator r0 = r1.iterator()
        L26:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L36
            java.lang.Object r2 = r0.next()
            java.lang.Runnable r2 = (java.lang.Runnable) r2
            r2.run()
            goto L26
        L36:
            r1.clear()
            r0 = r1
            goto L5
        L3b:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L3b
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.grpc.internal.a0.s():void");
    }

    private void t(ClientStreamListener clientStreamListener) {
        for (Runnable runnable : this.f45589i) {
            runnable.run();
        }
        this.f45589i = null;
        this.f45583c.o(clientStreamListener);
    }

    private void v(q qVar) {
        boolean z10;
        q qVar2 = this.f45583c;
        if (qVar2 == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.common.base.o.w(z10, "realStream already set to %s", qVar2);
        this.f45583c = qVar;
        this.f45588h = System.nanoTime();
    }

    @Override // io.grpc.internal.c2
    public void a(io.grpc.m mVar) {
        boolean z10;
        if (this.f45582b == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.common.base.o.u(z10, "May only be called before start");
        com.google.common.base.o.o(mVar, "compressor");
        this.f45589i.add(new c(mVar));
    }

    @Override // io.grpc.internal.c2
    public void b(int i10) {
        boolean z10;
        if (this.f45582b != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.common.base.o.u(z10, "May only be called after start");
        if (this.f45581a) {
            this.f45583c.b(i10);
        } else {
            r(new a(i10));
        }
    }

    @Override // io.grpc.internal.q
    public void c(int i10) {
        boolean z10;
        if (this.f45582b == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.common.base.o.u(z10, "May only be called before start");
        this.f45589i.add(new f(i10));
    }

    @Override // io.grpc.internal.q
    public void d(int i10) {
        boolean z10;
        if (this.f45582b == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.common.base.o.u(z10, "May only be called before start");
        this.f45589i.add(new g(i10));
    }

    @Override // io.grpc.internal.q
    public void e(Status status) {
        boolean z10;
        boolean z11 = true;
        if (this.f45582b != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.common.base.o.u(z10, "May only be called after start");
        com.google.common.base.o.o(status, "reason");
        synchronized (this) {
            if (this.f45583c == null) {
                v(h1.f45768a);
                this.f45584d = status;
                z11 = false;
            }
        }
        if (z11) {
            r(new m(status));
            return;
        }
        s();
        u(status);
        this.f45582b.c(status, ClientStreamListener.RpcProgress.PROCESSED, new io.grpc.p0());
    }

    @Override // io.grpc.internal.q
    public void f(io.grpc.s sVar) {
        boolean z10;
        if (this.f45582b == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.common.base.o.u(z10, "May only be called before start");
        com.google.common.base.o.o(sVar, "decompressorRegistry");
        this.f45589i.add(new e(sVar));
    }

    @Override // io.grpc.internal.c2
    public void flush() {
        boolean z10;
        if (this.f45582b != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.common.base.o.u(z10, "May only be called after start");
        if (this.f45581a) {
            this.f45583c.flush();
        } else {
            r(new l());
        }
    }

    @Override // io.grpc.internal.c2
    public void g(InputStream inputStream) {
        boolean z10;
        if (this.f45582b != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.common.base.o.u(z10, "May only be called after start");
        com.google.common.base.o.o(inputStream, "message");
        if (this.f45581a) {
            this.f45583c.g(inputStream);
        } else {
            r(new k(inputStream));
        }
    }

    @Override // io.grpc.internal.c2
    public void h() {
        boolean z10;
        if (this.f45582b == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.common.base.o.u(z10, "May only be called before start");
        this.f45589i.add(new b());
    }

    @Override // io.grpc.internal.q
    public void i(boolean z10) {
        boolean z11;
        if (this.f45582b == null) {
            z11 = true;
        } else {
            z11 = false;
        }
        com.google.common.base.o.u(z11, "May only be called before start");
        this.f45589i.add(new d(z10));
    }

    @Override // io.grpc.internal.c2
    public boolean isReady() {
        if (this.f45581a) {
            return this.f45583c.isReady();
        }
        return false;
    }

    @Override // io.grpc.internal.q
    public void j(String str) {
        boolean z10;
        if (this.f45582b == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.common.base.o.u(z10, "May only be called before start");
        com.google.common.base.o.o(str, "authority");
        this.f45589i.add(new j(str));
    }

    @Override // io.grpc.internal.q
    public void k(t0 t0Var) {
        synchronized (this) {
            if (this.f45582b == null) {
                return;
            }
            if (this.f45583c != null) {
                t0Var.b("buffered_nanos", Long.valueOf(this.f45588h - this.f45587g));
                this.f45583c.k(t0Var);
            } else {
                t0Var.b("buffered_nanos", Long.valueOf(System.nanoTime() - this.f45587g));
                t0Var.a("waiting_for_connection");
            }
        }
    }

    @Override // io.grpc.internal.q
    public void l() {
        boolean z10;
        if (this.f45582b != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.common.base.o.u(z10, "May only be called after start");
        r(new n());
    }

    @Override // io.grpc.internal.q
    public void n(io.grpc.q qVar) {
        boolean z10;
        if (this.f45582b == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.common.base.o.u(z10, "May only be called before start");
        this.f45589i.add(new h(qVar));
    }

    @Override // io.grpc.internal.q
    public void o(ClientStreamListener clientStreamListener) {
        boolean z10;
        Status status;
        boolean z11;
        com.google.common.base.o.o(clientStreamListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        if (this.f45582b == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.common.base.o.u(z10, "already started");
        synchronized (this) {
            status = this.f45584d;
            z11 = this.f45581a;
            if (!z11) {
                o oVar = new o(clientStreamListener);
                this.f45586f = oVar;
                clientStreamListener = oVar;
            }
            this.f45582b = clientStreamListener;
            this.f45587g = System.nanoTime();
        }
        if (status != null) {
            clientStreamListener.c(status, ClientStreamListener.RpcProgress.PROCESSED, new io.grpc.p0());
        } else if (z11) {
            t(clientStreamListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Runnable w(q qVar) {
        synchronized (this) {
            if (this.f45583c != null) {
                return null;
            }
            v((q) com.google.common.base.o.o(qVar, "stream"));
            ClientStreamListener clientStreamListener = this.f45582b;
            if (clientStreamListener == null) {
                this.f45585e = null;
                this.f45581a = true;
            }
            if (clientStreamListener == null) {
                return null;
            }
            t(clientStreamListener);
            return new i();
        }
    }

    protected void u(Status status) {
    }
}
