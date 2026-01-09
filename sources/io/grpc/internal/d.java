package io.grpc.internal;

import io.grpc.internal.MessageDeframer;
import io.grpc.internal.d2;
import io.grpc.internal.f;
import io.grpc.k;
import java.io.InputStream;
/* compiled from: AbstractStream.java */
/* loaded from: classes5.dex */
public abstract class d implements c2 {

    /* compiled from: AbstractStream.java */
    /* loaded from: classes5.dex */
    public static abstract class a implements f.h, MessageDeframer.b {

        /* renamed from: a  reason: collision with root package name */
        private x f45675a;

        /* renamed from: b  reason: collision with root package name */
        private final Object f45676b = new Object();

        /* renamed from: c  reason: collision with root package name */
        private final b2 f45677c;

        /* renamed from: d  reason: collision with root package name */
        private final h2 f45678d;

        /* renamed from: e  reason: collision with root package name */
        private final MessageDeframer f45679e;

        /* renamed from: f  reason: collision with root package name */
        private int f45680f;

        /* renamed from: g  reason: collision with root package name */
        private boolean f45681g;

        /* renamed from: h  reason: collision with root package name */
        private boolean f45682h;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: AbstractStream.java */
        /* renamed from: io.grpc.internal.d$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public class RunnableC0585a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ rj.b f45683a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ int f45684b;

            RunnableC0585a(rj.b bVar, int i10) {
                this.f45683a = bVar;
                this.f45684b = i10;
            }

            @Override // java.lang.Runnable
            public void run() {
                rj.c.f("AbstractStream.request");
                rj.c.d(this.f45683a);
                try {
                    a.this.f45675a.b(this.f45684b);
                } finally {
                    try {
                    } finally {
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public a(int i10, b2 b2Var, h2 h2Var) {
            this.f45677c = (b2) com.google.common.base.o.o(b2Var, "statsTraceCtx");
            this.f45678d = (h2) com.google.common.base.o.o(h2Var, "transportTracer");
            MessageDeframer messageDeframer = new MessageDeframer(this, k.b.f46247a, i10, b2Var, h2Var);
            this.f45679e = messageDeframer;
            this.f45675a = messageDeframer;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean m() {
            boolean z10;
            synchronized (this.f45676b) {
                if (this.f45681g && this.f45680f < 32768 && !this.f45682h) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            return z10;
        }

        private void o() {
            boolean m10;
            synchronized (this.f45676b) {
                m10 = m();
            }
            if (m10) {
                n().onReady();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void p(int i10) {
            synchronized (this.f45676b) {
                this.f45680f += i10;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void u(int i10) {
            e(new RunnableC0585a(rj.c.e(), i10));
        }

        @Override // io.grpc.internal.MessageDeframer.b
        public void a(d2.a aVar) {
            n().a(aVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public final void j(boolean z10) {
            if (z10) {
                this.f45675a.close();
            } else {
                this.f45675a.k();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public final void k(o1 o1Var) {
            try {
                this.f45675a.f(o1Var);
            } catch (Throwable th2) {
                c(th2);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public h2 l() {
            return this.f45678d;
        }

        protected abstract d2 n();

        public final void q(int i10) {
            boolean z10;
            boolean z11;
            boolean z12;
            synchronized (this.f45676b) {
                com.google.common.base.o.u(this.f45681g, "onStreamAllocated was not called, but it seems the stream is active");
                int i11 = this.f45680f;
                z10 = true;
                if (i11 < 32768) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                int i12 = i11 - i10;
                this.f45680f = i12;
                if (i12 < 32768) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (z11 || !z12) {
                    z10 = false;
                }
            }
            if (z10) {
                o();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public void r() {
            boolean z10;
            boolean z11 = false;
            if (n() != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            com.google.common.base.o.t(z10);
            synchronized (this.f45676b) {
                if (!this.f45681g) {
                    z11 = true;
                }
                com.google.common.base.o.u(z11, "Already allocated");
                this.f45681g = true;
            }
            o();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public final void s() {
            synchronized (this.f45676b) {
                this.f45682h = true;
            }
        }

        final void t() {
            this.f45679e.y(this);
            this.f45675a = this.f45679e;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public final void v(io.grpc.r rVar) {
            this.f45675a.d(rVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public void w(GzipInflatingBuffer gzipInflatingBuffer) {
            this.f45679e.x(gzipInflatingBuffer);
            this.f45675a = new f(this, this, this.f45679e);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final void x(int i10) {
            this.f45675a.c(i10);
        }
    }

    @Override // io.grpc.internal.c2
    public final void a(io.grpc.m mVar) {
        r().a((io.grpc.m) com.google.common.base.o.o(mVar, "compressor"));
    }

    @Override // io.grpc.internal.c2
    public final void b(int i10) {
        t().u(i10);
    }

    @Override // io.grpc.internal.c2
    public final void flush() {
        if (!r().isClosed()) {
            r().flush();
        }
    }

    @Override // io.grpc.internal.c2
    public final void g(InputStream inputStream) {
        com.google.common.base.o.o(inputStream, "message");
        try {
            if (!r().isClosed()) {
                r().b(inputStream);
            }
        } finally {
            GrpcUtil.e(inputStream);
        }
    }

    @Override // io.grpc.internal.c2
    public void h() {
        t().t();
    }

    @Override // io.grpc.internal.c2
    public boolean isReady() {
        return t().m();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void q() {
        r().close();
    }

    protected abstract n0 r();

    /* JADX INFO: Access modifiers changed from: protected */
    public final void s(int i10) {
        t().p(i10);
    }

    protected abstract a t();
}
