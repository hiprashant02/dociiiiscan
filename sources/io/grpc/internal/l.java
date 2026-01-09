package io.grpc.internal;

import io.grpc.ChannelLogger;
import io.grpc.MethodDescriptor;
import io.grpc.Status;
import io.grpc.b;
import io.grpc.internal.g1;
import io.grpc.internal.s;
import java.net.SocketAddress;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
/* compiled from: CallCredentialsApplyingTransportFactory.java */
/* loaded from: classes5.dex */
final class l implements s {

    /* renamed from: a  reason: collision with root package name */
    private final s f45811a;

    /* renamed from: b  reason: collision with root package name */
    private final io.grpc.b f45812b;

    /* renamed from: c  reason: collision with root package name */
    private final Executor f45813c;

    /* compiled from: CallCredentialsApplyingTransportFactory.java */
    /* loaded from: classes5.dex */
    private class a extends i0 {

        /* renamed from: a  reason: collision with root package name */
        private final u f45814a;

        /* renamed from: b  reason: collision with root package name */
        private final String f45815b;

        /* renamed from: d  reason: collision with root package name */
        private volatile Status f45817d;

        /* renamed from: e  reason: collision with root package name */
        private Status f45818e;

        /* renamed from: f  reason: collision with root package name */
        private Status f45819f;

        /* renamed from: c  reason: collision with root package name */
        private final AtomicInteger f45816c = new AtomicInteger(-2147483647);

        /* renamed from: g  reason: collision with root package name */
        private final g1.a f45820g = new C0587a();

        /* compiled from: CallCredentialsApplyingTransportFactory.java */
        /* renamed from: io.grpc.internal.l$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        class C0587a implements g1.a {
            C0587a() {
            }

            @Override // io.grpc.internal.g1.a
            public void onComplete() {
                if (a.this.f45816c.decrementAndGet() == 0) {
                    a.this.j();
                }
            }
        }

        /* compiled from: CallCredentialsApplyingTransportFactory.java */
        /* loaded from: classes5.dex */
        class b extends b.AbstractC0582b {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ MethodDescriptor f45823a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ io.grpc.c f45824b;

            b(MethodDescriptor methodDescriptor, io.grpc.c cVar) {
                this.f45823a = methodDescriptor;
                this.f45824b = cVar;
            }
        }

        a(u uVar, String str) {
            this.f45814a = (u) com.google.common.base.o.o(uVar, "delegate");
            this.f45815b = (String) com.google.common.base.o.o(str, "authority");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j() {
            synchronized (this) {
                if (this.f45816c.get() != 0) {
                    return;
                }
                Status status = this.f45818e;
                Status status2 = this.f45819f;
                this.f45818e = null;
                this.f45819f = null;
                if (status != null) {
                    super.f(status);
                }
                if (status2 != null) {
                    super.b(status2);
                }
            }
        }

        @Override // io.grpc.internal.i0
        protected u a() {
            return this.f45814a;
        }

        @Override // io.grpc.internal.i0, io.grpc.internal.e1
        public void b(Status status) {
            com.google.common.base.o.o(status, "status");
            synchronized (this) {
                if (this.f45816c.get() < 0) {
                    this.f45817d = status;
                    this.f45816c.addAndGet(Integer.MAX_VALUE);
                } else if (this.f45819f != null) {
                    return;
                }
                if (this.f45816c.get() != 0) {
                    this.f45819f = status;
                } else {
                    super.b(status);
                }
            }
        }

        @Override // io.grpc.internal.i0, io.grpc.internal.r
        public q e(MethodDescriptor<?, ?> methodDescriptor, io.grpc.p0 p0Var, io.grpc.c cVar, io.grpc.j[] jVarArr) {
            io.grpc.b c10 = cVar.c();
            if (c10 == null) {
                c10 = l.this.f45812b;
            } else if (l.this.f45812b != null) {
                c10 = new io.grpc.l(l.this.f45812b, c10);
            }
            if (c10 != null) {
                g1 g1Var = new g1(this.f45814a, methodDescriptor, p0Var, cVar, this.f45820g, jVarArr);
                if (this.f45816c.incrementAndGet() > 0) {
                    this.f45820g.onComplete();
                    return new d0(this.f45817d, jVarArr);
                }
                try {
                    c10.a(new b(methodDescriptor, cVar), l.this.f45813c, g1Var);
                } catch (Throwable th2) {
                    g1Var.b(Status.f45247n.q("Credentials should use fail() instead of throwing exceptions").p(th2));
                }
                return g1Var.d();
            } else if (this.f45816c.get() >= 0) {
                return new d0(this.f45817d, jVarArr);
            } else {
                return this.f45814a.e(methodDescriptor, p0Var, cVar, jVarArr);
            }
        }

        @Override // io.grpc.internal.i0, io.grpc.internal.e1
        public void f(Status status) {
            com.google.common.base.o.o(status, "status");
            synchronized (this) {
                if (this.f45816c.get() < 0) {
                    this.f45817d = status;
                    this.f45816c.addAndGet(Integer.MAX_VALUE);
                    if (this.f45816c.get() != 0) {
                        this.f45818e = status;
                    } else {
                        super.f(status);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(s sVar, io.grpc.b bVar, Executor executor) {
        this.f45811a = (s) com.google.common.base.o.o(sVar, "delegate");
        this.f45812b = bVar;
        this.f45813c = (Executor) com.google.common.base.o.o(executor, "appExecutor");
    }

    @Override // io.grpc.internal.s
    public u M0(SocketAddress socketAddress, s.a aVar, ChannelLogger channelLogger) {
        return new a(this.f45811a.M0(socketAddress, aVar, channelLogger), aVar.a());
    }

    @Override // io.grpc.internal.s
    public ScheduledExecutorService b0() {
        return this.f45811a.b0();
    }

    @Override // io.grpc.internal.s, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f45811a.close();
    }
}
