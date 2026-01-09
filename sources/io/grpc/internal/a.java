package io.grpc.internal;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import io.grpc.Status;
import io.grpc.internal.ClientStreamListener;
import io.grpc.internal.d;
import io.grpc.internal.f1;
import io.grpc.p0;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
/* compiled from: AbstractClientStream.java */
/* loaded from: classes5.dex */
public abstract class a extends d implements q, f1.d {

    /* renamed from: g  reason: collision with root package name */
    private static final Logger f45555g = Logger.getLogger(a.class.getName());

    /* renamed from: a  reason: collision with root package name */
    private final h2 f45556a;

    /* renamed from: b  reason: collision with root package name */
    private final n0 f45557b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f45558c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f45559d;

    /* renamed from: e  reason: collision with root package name */
    private io.grpc.p0 f45560e;

    /* renamed from: f  reason: collision with root package name */
    private volatile boolean f45561f;

    /* compiled from: AbstractClientStream.java */
    /* loaded from: classes5.dex */
    protected interface b {
        void e(Status status);

        void f(i2 i2Var, boolean z10, boolean z11, int i10);

        void g(io.grpc.p0 p0Var, byte[] bArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: AbstractClientStream.java */
    /* loaded from: classes5.dex */
    public static abstract class c extends d.a {

        /* renamed from: i  reason: collision with root package name */
        private final b2 f45567i;

        /* renamed from: j  reason: collision with root package name */
        private boolean f45568j;

        /* renamed from: k  reason: collision with root package name */
        private ClientStreamListener f45569k;

        /* renamed from: l  reason: collision with root package name */
        private boolean f45570l;

        /* renamed from: m  reason: collision with root package name */
        private io.grpc.s f45571m;

        /* renamed from: n  reason: collision with root package name */
        private boolean f45572n;

        /* renamed from: o  reason: collision with root package name */
        private Runnable f45573o;

        /* renamed from: p  reason: collision with root package name */
        private volatile boolean f45574p;

        /* renamed from: q  reason: collision with root package name */
        private boolean f45575q;

        /* renamed from: r  reason: collision with root package name */
        private boolean f45576r;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: AbstractClientStream.java */
        /* renamed from: io.grpc.internal.a$c$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public class RunnableC0584a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Status f45577a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ ClientStreamListener.RpcProgress f45578b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ io.grpc.p0 f45579c;

            RunnableC0584a(Status status, ClientStreamListener.RpcProgress rpcProgress, io.grpc.p0 p0Var) {
                this.f45577a = status;
                this.f45578b = rpcProgress;
                this.f45579c = p0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.C(this.f45577a, this.f45578b, this.f45579c);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public c(int i10, b2 b2Var, h2 h2Var) {
            super(i10, b2Var, h2Var);
            this.f45571m = io.grpc.s.c();
            this.f45572n = false;
            this.f45567i = (b2) com.google.common.base.o.o(b2Var, "statsTraceCtx");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void C(Status status, ClientStreamListener.RpcProgress rpcProgress, io.grpc.p0 p0Var) {
            if (!this.f45568j) {
                this.f45568j = true;
                this.f45567i.m(status);
                n().c(status, rpcProgress, p0Var);
                if (l() != null) {
                    l().f(status.o());
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void I(io.grpc.s sVar) {
            boolean z10;
            if (this.f45569k == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            com.google.common.base.o.u(z10, "Already called start");
            this.f45571m = (io.grpc.s) com.google.common.base.o.o(sVar, "decompressorRegistry");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void J(boolean z10) {
            this.f45570l = z10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void L() {
            this.f45574p = true;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public void D(o1 o1Var) {
            com.google.common.base.o.o(o1Var, "frame");
            boolean z10 = true;
            try {
                if (this.f45575q) {
                    a.f45555g.log(Level.INFO, "Received data on closed stream");
                    o1Var.close();
                    return;
                }
                try {
                    k(o1Var);
                } catch (Throwable th2) {
                    th = th2;
                    z10 = false;
                    if (z10) {
                        o1Var.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Removed duplicated region for block: B:15:0x005a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void E(io.grpc.p0 r6) {
            /*
                r5 = this;
                boolean r0 = r5.f45575q
                r1 = 1
                r0 = r0 ^ r1
                java.lang.String r2 = "Received headers on closed stream"
                com.google.common.base.o.u(r0, r2)
                io.grpc.internal.b2 r0 = r5.f45567i
                r0.a()
                io.grpc.p0$g<java.lang.String> r0 = io.grpc.internal.GrpcUtil.f45344f
                java.lang.Object r0 = r6.g(r0)
                java.lang.String r0 = (java.lang.String) r0
                boolean r2 = r5.f45570l
                r3 = 0
                if (r2 == 0) goto L4f
                if (r0 == 0) goto L4f
                java.lang.String r2 = "gzip"
                boolean r2 = r0.equalsIgnoreCase(r2)
                if (r2 == 0) goto L2f
                io.grpc.internal.GzipInflatingBuffer r0 = new io.grpc.internal.GzipInflatingBuffer
                r0.<init>()
                r5.w(r0)
                r0 = r1
                goto L50
            L2f:
                java.lang.String r2 = "identity"
                boolean r2 = r0.equalsIgnoreCase(r2)
                if (r2 != 0) goto L4f
                io.grpc.Status r6 = io.grpc.Status.f45253t
                java.lang.Object[] r1 = new java.lang.Object[r1]
                r1[r3] = r0
                java.lang.String r0 = "Can't find full stream decompressor for %s"
                java.lang.String r0 = java.lang.String.format(r0, r1)
                io.grpc.Status r6 = r6.q(r0)
                io.grpc.StatusRuntimeException r6 = r6.d()
                r5.c(r6)
                return
            L4f:
                r0 = r3
            L50:
                io.grpc.p0$g<java.lang.String> r2 = io.grpc.internal.GrpcUtil.f45342d
                java.lang.Object r2 = r6.g(r2)
                java.lang.String r2 = (java.lang.String) r2
                if (r2 == 0) goto L99
                io.grpc.s r4 = r5.f45571m
                io.grpc.r r4 = r4.e(r2)
                if (r4 != 0) goto L7a
                io.grpc.Status r6 = io.grpc.Status.f45253t
                java.lang.Object[] r0 = new java.lang.Object[r1]
                r0[r3] = r2
                java.lang.String r1 = "Can't find decompressor for %s"
                java.lang.String r0 = java.lang.String.format(r1, r0)
                io.grpc.Status r6 = r6.q(r0)
                io.grpc.StatusRuntimeException r6 = r6.d()
                r5.c(r6)
                return
            L7a:
                io.grpc.k r1 = io.grpc.k.b.f46247a
                if (r4 == r1) goto L99
                if (r0 == 0) goto L96
                io.grpc.Status r6 = io.grpc.Status.f45253t
                java.lang.String r0 = "Full stream and gRPC message encoding cannot both be set"
                java.lang.Object[] r1 = new java.lang.Object[r3]
                java.lang.String r0 = java.lang.String.format(r0, r1)
                io.grpc.Status r6 = r6.q(r0)
                io.grpc.StatusRuntimeException r6 = r6.d()
                r5.c(r6)
                return
            L96:
                r5.v(r4)
            L99:
                io.grpc.internal.ClientStreamListener r0 = r5.n()
                r0.b(r6)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.grpc.internal.a.c.E(io.grpc.p0):void");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public void F(io.grpc.p0 p0Var, Status status) {
            com.google.common.base.o.o(status, "status");
            com.google.common.base.o.o(p0Var, "trailers");
            if (this.f45575q) {
                a.f45555g.log(Level.INFO, "Received trailers on closed stream:\n {1}\n {2}", new Object[]{status, p0Var});
                return;
            }
            this.f45567i.b(p0Var);
            N(status, false, p0Var);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public final boolean G() {
            return this.f45574p;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.grpc.internal.d.a
        /* renamed from: H */
        public final ClientStreamListener n() {
            return this.f45569k;
        }

        public final void K(ClientStreamListener clientStreamListener) {
            boolean z10;
            if (this.f45569k == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            com.google.common.base.o.u(z10, "Already called setListener");
            this.f45569k = (ClientStreamListener) com.google.common.base.o.o(clientStreamListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        }

        public final void M(Status status, ClientStreamListener.RpcProgress rpcProgress, boolean z10, io.grpc.p0 p0Var) {
            com.google.common.base.o.o(status, "status");
            com.google.common.base.o.o(p0Var, "trailers");
            if (this.f45575q && !z10) {
                return;
            }
            this.f45575q = true;
            this.f45576r = status.o();
            s();
            if (this.f45572n) {
                this.f45573o = null;
                C(status, rpcProgress, p0Var);
                return;
            }
            this.f45573o = new RunnableC0584a(status, rpcProgress, p0Var);
            j(z10);
        }

        public final void N(Status status, boolean z10, io.grpc.p0 p0Var) {
            M(status, ClientStreamListener.RpcProgress.PROCESSED, z10, p0Var);
        }

        @Override // io.grpc.internal.MessageDeframer.b
        public void d(boolean z10) {
            com.google.common.base.o.u(this.f45575q, "status should have been reported on deframer closed");
            this.f45572n = true;
            if (this.f45576r && z10) {
                N(Status.f45253t.q("Encountered end-of-stream mid-frame"), true, new io.grpc.p0());
            }
            Runnable runnable = this.f45573o;
            if (runnable != null) {
                runnable.run();
                this.f45573o = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public a(j2 j2Var, b2 b2Var, h2 h2Var, io.grpc.p0 p0Var, io.grpc.c cVar, boolean z10) {
        com.google.common.base.o.o(p0Var, "headers");
        this.f45556a = (h2) com.google.common.base.o.o(h2Var, "transportTracer");
        this.f45558c = GrpcUtil.n(cVar);
        this.f45559d = z10;
        if (!z10) {
            this.f45557b = new f1(this, j2Var, b2Var);
            this.f45560e = p0Var;
            return;
        }
        this.f45557b = new C0583a(p0Var, b2Var);
    }

    @Override // io.grpc.internal.q
    public void c(int i10) {
        t().x(i10);
    }

    @Override // io.grpc.internal.q
    public void d(int i10) {
        this.f45557b.d(i10);
    }

    @Override // io.grpc.internal.q
    public final void e(Status status) {
        com.google.common.base.o.e(!status.o(), "Should not cancel with OK status");
        this.f45561f = true;
        u().e(status);
    }

    @Override // io.grpc.internal.q
    public final void f(io.grpc.s sVar) {
        t().I(sVar);
    }

    @Override // io.grpc.internal.q
    public final void i(boolean z10) {
        t().J(z10);
    }

    @Override // io.grpc.internal.d, io.grpc.internal.c2
    public final boolean isReady() {
        if (super.isReady() && !this.f45561f) {
            return true;
        }
        return false;
    }

    @Override // io.grpc.internal.q
    public final void k(t0 t0Var) {
        t0Var.b("remote_addr", m().b(io.grpc.x.f46567a));
    }

    @Override // io.grpc.internal.q
    public final void l() {
        if (!t().G()) {
            t().L();
            q();
        }
    }

    @Override // io.grpc.internal.q
    public void n(io.grpc.q qVar) {
        io.grpc.p0 p0Var = this.f45560e;
        p0.g<Long> gVar = GrpcUtil.f45341c;
        p0Var.e(gVar);
        this.f45560e.p(gVar, Long.valueOf(Math.max(0L, qVar.i(TimeUnit.NANOSECONDS))));
    }

    @Override // io.grpc.internal.q
    public final void o(ClientStreamListener clientStreamListener) {
        t().K(clientStreamListener);
        if (!this.f45559d) {
            u().g(this.f45560e, null);
            this.f45560e = null;
        }
    }

    @Override // io.grpc.internal.f1.d
    public final void p(i2 i2Var, boolean z10, boolean z11, int i10) {
        boolean z12;
        if (i2Var == null && !z10) {
            z12 = false;
        } else {
            z12 = true;
        }
        com.google.common.base.o.e(z12, "null frame before EOS");
        u().f(i2Var, z10, z11, i10);
    }

    @Override // io.grpc.internal.d
    protected final n0 r() {
        return this.f45557b;
    }

    protected abstract b u();

    /* JADX INFO: Access modifiers changed from: protected */
    public h2 w() {
        return this.f45556a;
    }

    public final boolean x() {
        return this.f45558c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.grpc.internal.d
    /* renamed from: y */
    public abstract c t();

    /* compiled from: AbstractClientStream.java */
    /* renamed from: io.grpc.internal.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    private class C0583a implements n0 {

        /* renamed from: a  reason: collision with root package name */
        private io.grpc.p0 f45562a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f45563b;

        /* renamed from: c  reason: collision with root package name */
        private final b2 f45564c;

        /* renamed from: d  reason: collision with root package name */
        private byte[] f45565d;

        public C0583a(io.grpc.p0 p0Var, b2 b2Var) {
            this.f45562a = (io.grpc.p0) com.google.common.base.o.o(p0Var, "headers");
            this.f45564c = (b2) com.google.common.base.o.o(b2Var, "statsTraceCtx");
        }

        @Override // io.grpc.internal.n0
        public void b(InputStream inputStream) {
            boolean z10;
            if (this.f45565d == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            com.google.common.base.o.u(z10, "writePayload should not be called multiple times");
            try {
                this.f45565d = com.google.common.io.a.d(inputStream);
                this.f45564c.i(0);
                b2 b2Var = this.f45564c;
                byte[] bArr = this.f45565d;
                b2Var.j(0, bArr.length, bArr.length);
                this.f45564c.k(this.f45565d.length);
                this.f45564c.l(this.f45565d.length);
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            }
        }

        @Override // io.grpc.internal.n0
        public void close() {
            boolean z10 = true;
            this.f45563b = true;
            if (this.f45565d == null) {
                z10 = false;
            }
            com.google.common.base.o.u(z10, "Lack of request message. GET request is only supported for unary requests");
            a.this.u().g(this.f45562a, this.f45565d);
            this.f45565d = null;
            this.f45562a = null;
        }

        @Override // io.grpc.internal.n0
        public boolean isClosed() {
            return this.f45563b;
        }

        @Override // io.grpc.internal.n0
        public void flush() {
        }

        @Override // io.grpc.internal.n0
        public n0 a(io.grpc.m mVar) {
            return this;
        }

        @Override // io.grpc.internal.n0
        public void d(int i10) {
        }
    }
}
