package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import androidx.camera.camera2.internal.q4;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.concurrent.futures.c;
import com.ironsource.b9;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SynchronizedCaptureSessionBaseImpl.java */
/* loaded from: classes.dex */
public class w4 extends q4.c implements q4, q4.a {

    /* renamed from: b  reason: collision with root package name */
    final e3 f2564b;

    /* renamed from: c  reason: collision with root package name */
    final Handler f2565c;

    /* renamed from: d  reason: collision with root package name */
    final Executor f2566d;

    /* renamed from: e  reason: collision with root package name */
    private final ScheduledExecutorService f2567e;

    /* renamed from: f  reason: collision with root package name */
    q4.c f2568f;

    /* renamed from: g  reason: collision with root package name */
    q.h f2569g;

    /* renamed from: h  reason: collision with root package name */
    com.google.common.util.concurrent.f<Void> f2570h;

    /* renamed from: i  reason: collision with root package name */
    c.a<Void> f2571i;

    /* renamed from: j  reason: collision with root package name */
    private com.google.common.util.concurrent.f<List<Surface>> f2572j;

    /* renamed from: a  reason: collision with root package name */
    final Object f2563a = new Object();

    /* renamed from: k  reason: collision with root package name */
    private List<DeferrableSurface> f2573k = null;

    /* renamed from: l  reason: collision with root package name */
    private boolean f2574l = false;

    /* renamed from: m  reason: collision with root package name */
    private boolean f2575m = false;

    /* renamed from: n  reason: collision with root package name */
    private boolean f2576n = false;

    /* compiled from: SynchronizedCaptureSessionBaseImpl.java */
    /* loaded from: classes.dex */
    class b extends CameraCaptureSession.StateCallback {
        b() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onActive(CameraCaptureSession cameraCaptureSession) {
            w4.this.B(cameraCaptureSession);
            w4 w4Var = w4.this;
            w4Var.o(w4Var);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onCaptureQueueEmpty(CameraCaptureSession cameraCaptureSession) {
            w4.this.B(cameraCaptureSession);
            w4 w4Var = w4.this;
            w4Var.p(w4Var);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onClosed(CameraCaptureSession cameraCaptureSession) {
            w4.this.B(cameraCaptureSession);
            w4 w4Var = w4.this;
            w4Var.q(w4Var);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
            c.a<Void> aVar;
            try {
                w4.this.B(cameraCaptureSession);
                w4 w4Var = w4.this;
                w4Var.r(w4Var);
                synchronized (w4.this.f2563a) {
                    androidx.core.util.i.h(w4.this.f2571i, "OpenCaptureSession completer should not null");
                    w4 w4Var2 = w4.this;
                    aVar = w4Var2.f2571i;
                    w4Var2.f2571i = null;
                }
                aVar.f(new IllegalStateException("onConfigureFailed"));
            } catch (Throwable th2) {
                synchronized (w4.this.f2563a) {
                    androidx.core.util.i.h(w4.this.f2571i, "OpenCaptureSession completer should not null");
                    w4 w4Var3 = w4.this;
                    c.a<Void> aVar2 = w4Var3.f2571i;
                    w4Var3.f2571i = null;
                    aVar2.f(new IllegalStateException("onConfigureFailed"));
                    throw th2;
                }
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(CameraCaptureSession cameraCaptureSession) {
            c.a<Void> aVar;
            try {
                w4.this.B(cameraCaptureSession);
                w4 w4Var = w4.this;
                w4Var.s(w4Var);
                synchronized (w4.this.f2563a) {
                    androidx.core.util.i.h(w4.this.f2571i, "OpenCaptureSession completer should not null");
                    w4 w4Var2 = w4.this;
                    aVar = w4Var2.f2571i;
                    w4Var2.f2571i = null;
                }
                aVar.c(null);
            } catch (Throwable th2) {
                synchronized (w4.this.f2563a) {
                    androidx.core.util.i.h(w4.this.f2571i, "OpenCaptureSession completer should not null");
                    w4 w4Var3 = w4.this;
                    c.a<Void> aVar2 = w4Var3.f2571i;
                    w4Var3.f2571i = null;
                    aVar2.c(null);
                    throw th2;
                }
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onReady(CameraCaptureSession cameraCaptureSession) {
            w4.this.B(cameraCaptureSession);
            w4 w4Var = w4.this;
            w4Var.t(w4Var);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onSurfacePrepared(CameraCaptureSession cameraCaptureSession, Surface surface) {
            w4.this.B(cameraCaptureSession);
            w4 w4Var = w4.this;
            w4Var.v(w4Var, surface);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public w4(e3 e3Var, Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler) {
        this.f2564b = e3Var;
        this.f2565c = handler;
        this.f2566d = executor;
        this.f2567e = scheduledExecutorService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E() {
        u(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(q4 q4Var) {
        this.f2564b.g(this);
        u(q4Var);
        if (this.f2569g != null) {
            Objects.requireNonNull(this.f2568f);
            this.f2568f.q(q4Var);
            return;
        }
        androidx.camera.core.n1.l("SyncCaptureSessionBase", b9.i.f23666d + this + "] Cannot call onClosed() when the CameraCaptureSession is not correctly configured.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G(q4 q4Var) {
        Objects.requireNonNull(this.f2568f);
        this.f2568f.u(q4Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object H(List list, q.d0 d0Var, r.f0 f0Var, c.a aVar) {
        boolean z10;
        String str;
        synchronized (this.f2563a) {
            C(list);
            if (this.f2571i == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            androidx.core.util.i.j(z10, "The openCaptureSessionCompleter can only set once!");
            this.f2571i = aVar;
            d0Var.a(f0Var);
            str = "openCaptureSession[session=" + this + b9.i.f23668e;
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.google.common.util.concurrent.f I(List list, List list2) {
        androidx.camera.core.n1.a("SyncCaptureSessionBase", b9.i.f23666d + this + "] getSurface done with results: " + list2);
        if (list2.isEmpty()) {
            return z.n.n(new IllegalArgumentException("Unable to open capture session without surfaces"));
        }
        if (list2.contains(null)) {
            return z.n.n(new DeferrableSurface.SurfaceClosedException("Surface closed", (DeferrableSurface) list.get(list2.indexOf(null))));
        }
        return z.n.p(list2);
    }

    void B(CameraCaptureSession cameraCaptureSession) {
        if (this.f2569g == null) {
            this.f2569g = q.h.d(cameraCaptureSession, this.f2565c);
        }
    }

    void C(List<DeferrableSurface> list) {
        synchronized (this.f2563a) {
            J();
            androidx.camera.core.impl.o0.d(list);
            this.f2573k = list;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean D() {
        boolean z10;
        synchronized (this.f2563a) {
            if (this.f2570h != null) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    void J() {
        synchronized (this.f2563a) {
            List<DeferrableSurface> list = this.f2573k;
            if (list != null) {
                androidx.camera.core.impl.o0.c(list);
                this.f2573k = null;
            }
        }
    }

    @Override // androidx.camera.camera2.internal.q4.a
    public Executor a() {
        return this.f2566d;
    }

    @Override // androidx.camera.camera2.internal.q4
    public void b() {
        androidx.core.util.i.h(this.f2569g, "Need to call openCaptureSession before using this API.");
        this.f2569g.c().stopRepeating();
    }

    @Override // androidx.camera.camera2.internal.q4
    public void c() {
        androidx.core.util.i.h(this.f2569g, "Need to call openCaptureSession before using this API.");
        this.f2569g.c().abortCaptures();
    }

    public void close() {
        androidx.core.util.i.h(this.f2569g, "Need to call openCaptureSession before using this API.");
        this.f2564b.h(this);
        this.f2569g.c().close();
        a().execute(new Runnable() { // from class: androidx.camera.camera2.internal.t4
            @Override // java.lang.Runnable
            public final void run() {
                w4.this.E();
            }
        });
    }

    public void e() {
        J();
    }

    @Override // androidx.camera.camera2.internal.q4
    public CameraDevice g() {
        androidx.core.util.i.g(this.f2569g);
        return this.f2569g.c().getDevice();
    }

    public int h(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) {
        androidx.core.util.i.h(this.f2569g, "Need to call openCaptureSession before using this API.");
        return this.f2569g.b(captureRequest, a(), captureCallback);
    }

    @Override // androidx.camera.camera2.internal.q4.a
    public r.f0 i(int i10, List<r.k> list, q4.c cVar) {
        this.f2568f = cVar;
        return new r.f0(i10, list, a(), new b());
    }

    public com.google.common.util.concurrent.f<List<Surface>> j(final List<DeferrableSurface> list, long j10) {
        synchronized (this.f2563a) {
            if (this.f2575m) {
                return z.n.n(new CancellationException("Opener is disabled"));
            }
            z.d e10 = z.d.a(androidx.camera.core.impl.o0.g(list, false, j10, a(), this.f2567e)).e(new z.a() { // from class: androidx.camera.camera2.internal.u4
                @Override // z.a
                public final com.google.common.util.concurrent.f apply(Object obj) {
                    com.google.common.util.concurrent.f I;
                    I = w4.this.I(list, (List) obj);
                    return I;
                }
            }, a());
            this.f2572j = e10;
            return z.n.B(e10);
        }
    }

    public int k(List<CaptureRequest> list, CameraCaptureSession.CaptureCallback captureCallback) {
        androidx.core.util.i.h(this.f2569g, "Need to call openCaptureSession before using this API.");
        return this.f2569g.a(list, a(), captureCallback);
    }

    @Override // androidx.camera.camera2.internal.q4
    public q.h l() {
        androidx.core.util.i.g(this.f2569g);
        return this.f2569g;
    }

    public com.google.common.util.concurrent.f<Void> n(CameraDevice cameraDevice, final r.f0 f0Var, final List<DeferrableSurface> list) {
        synchronized (this.f2563a) {
            if (this.f2575m) {
                return z.n.n(new CancellationException("Opener is disabled"));
            }
            this.f2564b.k(this);
            final q.d0 b10 = q.d0.b(cameraDevice, this.f2565c);
            com.google.common.util.concurrent.f<Void> a10 = androidx.concurrent.futures.c.a(new c.InterfaceC0040c() { // from class: androidx.camera.camera2.internal.s4
                @Override // androidx.concurrent.futures.c.InterfaceC0040c
                public final Object a(c.a aVar) {
                    Object H;
                    H = w4.this.H(list, b10, f0Var, aVar);
                    return H;
                }
            });
            this.f2570h = a10;
            z.n.j(a10, new a(), androidx.camera.core.impl.utils.executor.a.a());
            return z.n.B(this.f2570h);
        }
    }

    @Override // androidx.camera.camera2.internal.q4.c
    public void o(q4 q4Var) {
        Objects.requireNonNull(this.f2568f);
        this.f2568f.o(q4Var);
    }

    @Override // androidx.camera.camera2.internal.q4.c
    public void p(q4 q4Var) {
        Objects.requireNonNull(this.f2568f);
        this.f2568f.p(q4Var);
    }

    @Override // androidx.camera.camera2.internal.q4.c
    public void q(final q4 q4Var) {
        com.google.common.util.concurrent.f<Void> fVar;
        synchronized (this.f2563a) {
            if (!this.f2574l) {
                this.f2574l = true;
                androidx.core.util.i.h(this.f2570h, "Need to call openCaptureSession before using this API.");
                fVar = this.f2570h;
            } else {
                fVar = null;
            }
        }
        e();
        if (fVar != null) {
            fVar.addListener(new Runnable() { // from class: androidx.camera.camera2.internal.v4
                @Override // java.lang.Runnable
                public final void run() {
                    w4.this.F(q4Var);
                }
            }, androidx.camera.core.impl.utils.executor.a.a());
        }
    }

    @Override // androidx.camera.camera2.internal.q4.c
    public void r(q4 q4Var) {
        Objects.requireNonNull(this.f2568f);
        e();
        this.f2564b.i(this);
        this.f2568f.r(q4Var);
    }

    @Override // androidx.camera.camera2.internal.q4.c
    public void s(q4 q4Var) {
        Objects.requireNonNull(this.f2568f);
        this.f2564b.j(this);
        this.f2568f.s(q4Var);
    }

    public boolean stop() {
        boolean z10;
        com.google.common.util.concurrent.f<List<Surface>> fVar = null;
        try {
            synchronized (this.f2563a) {
                if (!this.f2575m) {
                    com.google.common.util.concurrent.f<List<Surface>> fVar2 = this.f2572j;
                    if (fVar2 != null) {
                        fVar = fVar2;
                    }
                    this.f2575m = true;
                }
                if (!D()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            return z10;
        } finally {
            if (fVar != null) {
                fVar.cancel(true);
            }
        }
    }

    @Override // androidx.camera.camera2.internal.q4.c
    public void t(q4 q4Var) {
        Objects.requireNonNull(this.f2568f);
        this.f2568f.t(q4Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.camera.camera2.internal.q4.c
    public void u(final q4 q4Var) {
        com.google.common.util.concurrent.f<Void> fVar;
        synchronized (this.f2563a) {
            if (!this.f2576n) {
                this.f2576n = true;
                androidx.core.util.i.h(this.f2570h, "Need to call openCaptureSession before using this API.");
                fVar = this.f2570h;
            } else {
                fVar = null;
            }
        }
        if (fVar != null) {
            fVar.addListener(new Runnable() { // from class: androidx.camera.camera2.internal.r4
                @Override // java.lang.Runnable
                public final void run() {
                    w4.this.G(q4Var);
                }
            }, androidx.camera.core.impl.utils.executor.a.a());
        }
    }

    @Override // androidx.camera.camera2.internal.q4.c
    public void v(q4 q4Var, Surface surface) {
        Objects.requireNonNull(this.f2568f);
        this.f2568f.v(q4Var, surface);
    }

    @Override // androidx.camera.camera2.internal.q4
    public q4.c d() {
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SynchronizedCaptureSessionBaseImpl.java */
    /* loaded from: classes.dex */
    public class a implements z.c<Void> {
        a() {
        }

        @Override // z.c
        public void a(Throwable th2) {
            w4.this.e();
            w4 w4Var = w4.this;
            w4Var.f2564b.i(w4Var);
        }

        @Override // z.c
        /* renamed from: b */
        public void onSuccess(Void r12) {
        }
    }

    public void f(int i10) {
    }
}
