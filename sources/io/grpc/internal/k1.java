package io.grpc.internal;

import io.grpc.ConnectivityState;
import io.grpc.Status;
import io.grpc.k0;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: PickFirstLoadBalancer.java */
/* loaded from: classes5.dex */
final class k1 extends io.grpc.k0 {

    /* renamed from: b  reason: collision with root package name */
    private final k0.d f45801b;

    /* renamed from: c  reason: collision with root package name */
    private k0.h f45802c;

    /* compiled from: PickFirstLoadBalancer.java */
    /* loaded from: classes5.dex */
    class a implements k0.j {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ k0.h f45803a;

        a(k0.h hVar) {
            this.f45803a = hVar;
        }

        @Override // io.grpc.k0.j
        public void a(io.grpc.o oVar) {
            k1.this.h(this.f45803a, oVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PickFirstLoadBalancer.java */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f45805a;

        static {
            int[] iArr = new int[ConnectivityState.values().length];
            f45805a = iArr;
            try {
                iArr[ConnectivityState.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f45805a[ConnectivityState.CONNECTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f45805a[ConnectivityState.READY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f45805a[ConnectivityState.TRANSIENT_FAILURE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PickFirstLoadBalancer.java */
    /* loaded from: classes5.dex */
    public static final class c extends k0.i {

        /* renamed from: a  reason: collision with root package name */
        private final k0.e f45806a;

        c(k0.e eVar) {
            this.f45806a = (k0.e) com.google.common.base.o.o(eVar, "result");
        }

        @Override // io.grpc.k0.i
        public k0.e a(k0.f fVar) {
            return this.f45806a;
        }

        public String toString() {
            return com.google.common.base.i.b(c.class).d("result", this.f45806a).toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PickFirstLoadBalancer.java */
    /* loaded from: classes5.dex */
    public final class d extends k0.i {

        /* renamed from: a  reason: collision with root package name */
        private final k0.h f45807a;

        /* renamed from: b  reason: collision with root package name */
        private final AtomicBoolean f45808b = new AtomicBoolean(false);

        /* compiled from: PickFirstLoadBalancer.java */
        /* loaded from: classes5.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.f45807a.e();
            }
        }

        d(k0.h hVar) {
            this.f45807a = (k0.h) com.google.common.base.o.o(hVar, "subchannel");
        }

        @Override // io.grpc.k0.i
        public k0.e a(k0.f fVar) {
            if (this.f45808b.compareAndSet(false, true)) {
                k1.this.f45801b.c().execute(new a());
            }
            return k0.e.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public k1(k0.d dVar) {
        this.f45801b = (k0.d) com.google.common.base.o.o(dVar, "helper");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(k0.h hVar, io.grpc.o oVar) {
        k0.i dVar;
        k0.i iVar;
        ConnectivityState c10 = oVar.c();
        if (c10 == ConnectivityState.SHUTDOWN) {
            return;
        }
        if (oVar.c() == ConnectivityState.TRANSIENT_FAILURE || oVar.c() == ConnectivityState.IDLE) {
            this.f45801b.d();
        }
        int i10 = b.f45805a[c10.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        iVar = new c(k0.e.f(oVar.d()));
                    } else {
                        throw new IllegalArgumentException("Unsupported state:" + c10);
                    }
                } else {
                    dVar = new c(k0.e.h(hVar));
                }
            } else {
                iVar = new c(k0.e.g());
            }
            this.f45801b.e(c10, iVar);
        }
        dVar = new d(hVar);
        iVar = dVar;
        this.f45801b.e(c10, iVar);
    }

    @Override // io.grpc.k0
    public void b(Status status) {
        k0.h hVar = this.f45802c;
        if (hVar != null) {
            hVar.f();
            this.f45802c = null;
        }
        this.f45801b.e(ConnectivityState.TRANSIENT_FAILURE, new c(k0.e.f(status)));
    }

    @Override // io.grpc.k0
    public void c(k0.g gVar) {
        List<io.grpc.u> a10 = gVar.a();
        k0.h hVar = this.f45802c;
        if (hVar == null) {
            k0.h a11 = this.f45801b.a(k0.b.c().e(a10).b());
            a11.g(new a(a11));
            this.f45802c = a11;
            this.f45801b.e(ConnectivityState.CONNECTING, new c(k0.e.h(a11)));
            a11.e();
            return;
        }
        hVar.h(a10);
    }

    @Override // io.grpc.k0
    public void d() {
        k0.h hVar = this.f45802c;
        if (hVar != null) {
            hVar.e();
        }
    }

    @Override // io.grpc.k0
    public void e() {
        k0.h hVar = this.f45802c;
        if (hVar != null) {
            hVar.f();
        }
    }
}
