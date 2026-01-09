package androidx.camera.camera2.internal;

import android.graphics.Rect;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.util.ArrayMap;
import android.util.Rational;
import androidx.camera.camera2.internal.v;
import androidx.camera.core.CameraControl;
import androidx.camera.core.d1;
import androidx.camera.core.impl.CameraCaptureFailure;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.g0;
import androidx.concurrent.futures.c;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicLong;
import p.a;
import v.j;
/* compiled from: Camera2CameraControlImpl.java */
/* loaded from: classes.dex */
public class v implements CameraControlInternal {

    /* renamed from: b  reason: collision with root package name */
    final b f2520b;

    /* renamed from: c  reason: collision with root package name */
    final Executor f2521c;

    /* renamed from: d  reason: collision with root package name */
    private final Object f2522d = new Object();

    /* renamed from: e  reason: collision with root package name */
    private final q.c0 f2523e;

    /* renamed from: f  reason: collision with root package name */
    private final CameraControlInternal.c f2524f;

    /* renamed from: g  reason: collision with root package name */
    private final SessionConfig.b f2525g;

    /* renamed from: h  reason: collision with root package name */
    private final a4 f2526h;

    /* renamed from: i  reason: collision with root package name */
    private final j5 f2527i;

    /* renamed from: j  reason: collision with root package name */
    private final g5 f2528j;

    /* renamed from: k  reason: collision with root package name */
    private final j3 f2529k;

    /* renamed from: l  reason: collision with root package name */
    l5 f2530l;

    /* renamed from: m  reason: collision with root package name */
    private final v.g f2531m;

    /* renamed from: n  reason: collision with root package name */
    private final z0 f2532n;

    /* renamed from: o  reason: collision with root package name */
    private final i5 f2533o;

    /* renamed from: p  reason: collision with root package name */
    private int f2534p;

    /* renamed from: q  reason: collision with root package name */
    private d1.i f2535q;

    /* renamed from: r  reason: collision with root package name */
    private volatile boolean f2536r;

    /* renamed from: s  reason: collision with root package name */
    private volatile int f2537s;

    /* renamed from: t  reason: collision with root package name */
    private final t.a f2538t;

    /* renamed from: u  reason: collision with root package name */
    private final t.b f2539u;

    /* renamed from: v  reason: collision with root package name */
    private final AtomicLong f2540v;

    /* renamed from: w  reason: collision with root package name */
    private volatile com.google.common.util.concurrent.f<Void> f2541w;

    /* renamed from: x  reason: collision with root package name */
    private int f2542x;

    /* renamed from: y  reason: collision with root package name */
    private long f2543y;

    /* renamed from: z  reason: collision with root package name */
    private final a f2544z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Camera2CameraControlImpl.java */
    /* loaded from: classes.dex */
    public static final class a extends androidx.camera.core.impl.m {

        /* renamed from: a  reason: collision with root package name */
        Set<androidx.camera.core.impl.m> f2545a = new HashSet();

        /* renamed from: b  reason: collision with root package name */
        Map<androidx.camera.core.impl.m, Executor> f2546b = new ArrayMap();

        a() {
        }

        @Override // androidx.camera.core.impl.m
        public void a(final int i10) {
            for (final androidx.camera.core.impl.m mVar : this.f2545a) {
                try {
                    this.f2546b.get(mVar).execute(new Runnable() { // from class: androidx.camera.camera2.internal.t
                        @Override // java.lang.Runnable
                        public final void run() {
                            androidx.camera.core.impl.m.this.a(i10);
                        }
                    });
                } catch (RejectedExecutionException e10) {
                    androidx.camera.core.n1.d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureCancelled.", e10);
                }
            }
        }

        @Override // androidx.camera.core.impl.m
        public void b(final int i10, final androidx.camera.core.impl.o oVar) {
            for (final androidx.camera.core.impl.m mVar : this.f2545a) {
                try {
                    this.f2546b.get(mVar).execute(new Runnable() { // from class: androidx.camera.camera2.internal.u
                        @Override // java.lang.Runnable
                        public final void run() {
                            androidx.camera.core.impl.m.this.b(i10, oVar);
                        }
                    });
                } catch (RejectedExecutionException e10) {
                    androidx.camera.core.n1.d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureCompleted.", e10);
                }
            }
        }

        @Override // androidx.camera.core.impl.m
        public void c(final int i10, final CameraCaptureFailure cameraCaptureFailure) {
            for (final androidx.camera.core.impl.m mVar : this.f2545a) {
                try {
                    this.f2546b.get(mVar).execute(new Runnable() { // from class: androidx.camera.camera2.internal.s
                        @Override // java.lang.Runnable
                        public final void run() {
                            androidx.camera.core.impl.m.this.c(i10, cameraCaptureFailure);
                        }
                    });
                } catch (RejectedExecutionException e10) {
                    androidx.camera.core.n1.d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureFailed.", e10);
                }
            }
        }

        void i(Executor executor, androidx.camera.core.impl.m mVar) {
            this.f2545a.add(mVar);
            this.f2546b.put(mVar, executor);
        }

        void m(androidx.camera.core.impl.m mVar) {
            this.f2545a.remove(mVar);
            this.f2546b.remove(mVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Camera2CameraControlImpl.java */
    /* loaded from: classes.dex */
    public static final class b extends CameraCaptureSession.CaptureCallback {

        /* renamed from: a  reason: collision with root package name */
        final Set<c> f2547a = new HashSet();

        /* renamed from: b  reason: collision with root package name */
        private final Executor f2548b;

        b(Executor executor) {
            this.f2548b = executor;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(TotalCaptureResult totalCaptureResult) {
            HashSet hashSet = new HashSet();
            for (c cVar : this.f2547a) {
                if (cVar.a(totalCaptureResult)) {
                    hashSet.add(cVar);
                }
            }
            if (!hashSet.isEmpty()) {
                this.f2547a.removeAll(hashSet);
            }
        }

        void b(c cVar) {
            this.f2547a.add(cVar);
        }

        void d(c cVar) {
            this.f2547a.remove(cVar);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, final TotalCaptureResult totalCaptureResult) {
            this.f2548b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.w
                @Override // java.lang.Runnable
                public final void run() {
                    v.b.this.c(totalCaptureResult);
                }
            });
        }
    }

    /* compiled from: Camera2CameraControlImpl.java */
    /* loaded from: classes.dex */
    public interface c {
        boolean a(TotalCaptureResult totalCaptureResult);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public v(q.c0 c0Var, ScheduledExecutorService scheduledExecutorService, Executor executor, CameraControlInternal.c cVar, androidx.camera.core.impl.v1 v1Var) {
        SessionConfig.b bVar = new SessionConfig.b();
        this.f2525g = bVar;
        this.f2534p = 0;
        this.f2536r = false;
        this.f2537s = 2;
        this.f2540v = new AtomicLong(0L);
        this.f2541w = z.n.p(null);
        this.f2542x = 1;
        this.f2543y = 0L;
        a aVar = new a();
        this.f2544z = aVar;
        this.f2523e = c0Var;
        this.f2524f = cVar;
        this.f2521c = executor;
        this.f2533o = new i5(executor);
        b bVar2 = new b(executor);
        this.f2520b = bVar2;
        bVar.x(this.f2542x);
        bVar.j(s2.f(bVar2));
        bVar.j(aVar);
        this.f2529k = new j3(this, c0Var, executor);
        this.f2526h = new a4(this, scheduledExecutorService, executor, v1Var);
        this.f2527i = new j5(this, c0Var, executor);
        this.f2528j = new g5(this, c0Var, executor);
        this.f2530l = new p5(c0Var);
        this.f2538t = new t.a(v1Var);
        this.f2539u = new t.b(v1Var);
        this.f2531m = new v.g(this, executor);
        this.f2532n = new z0(this, c0Var, v1Var, executor, scheduledExecutorService);
    }

    public static int K(q.c0 c0Var, int i10) {
        int[] iArr = (int[]) c0Var.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (U(i10, iArr)) {
            return i10;
        }
        if (!U(1, iArr)) {
            return 0;
        }
        return 1;
    }

    private int M(int i10) {
        int[] iArr = (int[]) this.f2523e.a(CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (U(i10, iArr)) {
            return i10;
        }
        if (!U(1, iArr)) {
            return 0;
        }
        return 1;
    }

    private boolean S() {
        if (O() > 0) {
            return true;
        }
        return false;
    }

    private static boolean U(int i10, int[] iArr) {
        for (int i11 : iArr) {
            if (i10 == i11) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean V(TotalCaptureResult totalCaptureResult, long j10) {
        Long l10;
        if (totalCaptureResult.getRequest() == null) {
            return false;
        }
        Object tag = totalCaptureResult.getRequest().getTag();
        if (!(tag instanceof androidx.camera.core.impl.i2) || (l10 = (Long) ((androidx.camera.core.impl.i2) tag).d("CameraControlSessionUpdateId")) == null || l10.longValue() < j10) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y(Executor executor, androidx.camera.core.impl.m mVar) {
        this.f2544z.i(executor, mVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.google.common.util.concurrent.f a0(int i10, int i11, int i12, Void r42) {
        return z.n.p(this.f2532n.c(i10, i11, i12));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b0(androidx.camera.core.impl.m mVar) {
        this.f2544z.m(mVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.google.common.util.concurrent.f c0(List list, int i10, int i11, int i12, Void r52) {
        return this.f2532n.i(list, i10, i11, i12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d0(c.a aVar) {
        z.n.C(r0(q0()), aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object e0(final c.a aVar) {
        this.f2521c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.r
            @Override // java.lang.Runnable
            public final void run() {
                v.this.d0(aVar);
            }
        });
        return "updateSessionConfigAsync";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean f0(long j10, c.a aVar, TotalCaptureResult totalCaptureResult) {
        if (V(totalCaptureResult, j10)) {
            aVar.c(null);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object g0(final long j10, final c.a aVar) {
        w(new c() { // from class: androidx.camera.camera2.internal.j
            @Override // androidx.camera.camera2.internal.v.c
            public final boolean a(TotalCaptureResult totalCaptureResult) {
                boolean f02;
                f02 = v.f0(j10, aVar, totalCaptureResult);
                return f02;
            }
        });
        return "waitForSessionUpdateId:" + j10;
    }

    private com.google.common.util.concurrent.f<Void> r0(final long j10) {
        return androidx.concurrent.futures.c.a(new c.InterfaceC0040c() { // from class: androidx.camera.camera2.internal.i
            @Override // androidx.concurrent.futures.c.InterfaceC0040c
            public final Object a(c.a aVar) {
                Object g02;
                g02 = v.this.g0(j10, aVar);
                return g02;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Rect A() {
        return this.f2527i.c();
    }

    public int B() {
        return this.f2537s;
    }

    public a4 C() {
        return this.f2526h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int D() {
        Integer num = (Integer) this.f2523e.a(CameraCharacteristics.CONTROL_MAX_REGIONS_AE);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int E() {
        Integer num = (Integer) this.f2523e.a(CameraCharacteristics.CONTROL_MAX_REGIONS_AF);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int F() {
        Integer num = (Integer) this.f2523e.a(CameraCharacteristics.CONTROL_MAX_REGIONS_AWB);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public d1.i G() {
        return this.f2535q;
    }

    public SessionConfig H() {
        this.f2525g.x(this.f2542x);
        this.f2525g.t(I());
        this.f2525g.n("CameraControlSessionUpdateId", Long.valueOf(this.f2543y));
        return this.f2525g.o();
    }

    Config I() {
        int i10;
        a.C0657a c0657a = new a.C0657a();
        CaptureRequest.Key key = CaptureRequest.CONTROL_MODE;
        Config.OptionPriority optionPriority = Config.OptionPriority.REQUIRED;
        c0657a.g(key, 1, optionPriority);
        this.f2526h.p(c0657a);
        this.f2538t.a(c0657a);
        this.f2527i.a(c0657a);
        if (this.f2526h.J()) {
            i10 = 5;
        } else {
            i10 = 1;
        }
        if (this.f2536r) {
            c0657a.g(CaptureRequest.FLASH_MODE, 2, optionPriority);
        } else {
            int i11 = this.f2537s;
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 == 2) {
                        i10 = 1;
                    }
                } else {
                    i10 = 3;
                }
            } else {
                i10 = this.f2539u.a(2);
            }
        }
        c0657a.g(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(J(i10)), optionPriority);
        c0657a.g(CaptureRequest.CONTROL_AWB_MODE, Integer.valueOf(M(1)), optionPriority);
        this.f2529k.c(c0657a);
        this.f2531m.i(c0657a);
        return c0657a.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int J(int i10) {
        return K(this.f2523e, i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int L(int i10) {
        int[] iArr = (int[]) this.f2523e.a(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (U(i10, iArr)) {
            return i10;
        }
        if (U(4, iArr)) {
            return 4;
        }
        if (!U(1, iArr)) {
            return 0;
        }
        return 1;
    }

    public g5 N() {
        return this.f2528j;
    }

    int O() {
        int i10;
        synchronized (this.f2522d) {
            i10 = this.f2534p;
        }
        return i10;
    }

    public j5 P() {
        return this.f2527i;
    }

    public l5 Q() {
        return this.f2530l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void R() {
        synchronized (this.f2522d) {
            this.f2534p++;
        }
    }

    public boolean T() {
        int a10 = this.f2533o.a();
        androidx.camera.core.n1.a("Camera2CameraControlImp", "isInVideoUsage: mVideoUsageControl value = " + a10);
        if (a10 > 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean W() {
        return this.f2536r;
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void a(SessionConfig.b bVar) {
        this.f2530l.a(bVar);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public com.google.common.util.concurrent.f<List<Void>> b(final List<androidx.camera.core.impl.g0> list, final int i10, final int i11) {
        if (!S()) {
            androidx.camera.core.n1.l("Camera2CameraControlImp", "Camera is not active.");
            return z.n.n(new CameraControl.OperationCanceledException("Camera is not active."));
        }
        final int B = B();
        return z.d.a(z.n.B(this.f2541w)).e(new z.a() { // from class: androidx.camera.camera2.internal.p
            @Override // z.a
            public final com.google.common.util.concurrent.f apply(Object obj) {
                com.google.common.util.concurrent.f c02;
                c02 = v.this.c0(list, i10, B, i11, (Void) obj);
                return c02;
            }
        }, this.f2521c);
    }

    @Override // androidx.camera.core.CameraControl
    public com.google.common.util.concurrent.f<Void> c() {
        if (!S()) {
            return z.n.n(new CameraControl.OperationCanceledException("Camera is not active."));
        }
        return z.n.B(this.f2526h.r());
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public Rect d() {
        Rect rect = (Rect) this.f2523e.a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        if ("robolectric".equals(Build.FINGERPRINT) && rect == null) {
            return new Rect(0, 0, 4000, 3000);
        }
        return (Rect) androidx.core.util.i.g(rect);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void e(int i10) {
        if (!S()) {
            androidx.camera.core.n1.l("Camera2CameraControlImp", "Camera is not active.");
            return;
        }
        this.f2537s = i10;
        androidx.camera.core.n1.a("Camera2CameraControlImp", "setFlashMode: mFlashMode = " + this.f2537s);
        l5 l5Var = this.f2530l;
        boolean z10 = true;
        if (this.f2537s != 1 && this.f2537s != 0) {
            z10 = false;
        }
        l5Var.c(z10);
        this.f2541w = p0();
    }

    @Override // androidx.camera.core.CameraControl
    public com.google.common.util.concurrent.f<Void> f(boolean z10) {
        if (!S()) {
            return z.n.n(new CameraControl.OperationCanceledException("Camera is not active."));
        }
        return z.n.B(this.f2528j.d(z10));
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public Config g() {
        return this.f2531m.n();
    }

    @Override // androidx.camera.core.CameraControl
    public com.google.common.util.concurrent.f<androidx.camera.core.e0> h(androidx.camera.core.d0 d0Var) {
        if (!S()) {
            return z.n.n(new CameraControl.OperationCanceledException("Camera is not active."));
        }
        return z.n.B(this.f2526h.f0(d0Var));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h0(c cVar) {
        this.f2520b.d(cVar);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void i(Config config) {
        this.f2531m.g(j.a.e(config).c()).addListener(new Runnable() { // from class: androidx.camera.camera2.internal.q
            @Override // java.lang.Runnable
            public final void run() {
                v.X();
            }
        }, androidx.camera.core.impl.utils.executor.a.a());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i0(final androidx.camera.core.impl.m mVar) {
        this.f2521c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.k
            @Override // java.lang.Runnable
            public final void run() {
                v.this.b0(mVar);
            }
        });
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public com.google.common.util.concurrent.f<x.k> j(final int i10, final int i11) {
        if (!S()) {
            androidx.camera.core.n1.l("Camera2CameraControlImp", "Camera is not active.");
            return z.n.n(new CameraControl.OperationCanceledException("Camera is not active."));
        }
        final int B = B();
        return z.d.a(z.n.B(this.f2541w)).e(new z.a() { // from class: androidx.camera.camera2.internal.m
            @Override // z.a
            public final com.google.common.util.concurrent.f apply(Object obj) {
                com.google.common.util.concurrent.f a02;
                a02 = v.this.a0(i10, B, i11, (Void) obj);
                return a02;
            }
        }, this.f2521c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j0() {
        m0(1);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void k(d1.i iVar) {
        this.f2535q = iVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k0(boolean z10) {
        androidx.camera.core.n1.a("Camera2CameraControlImp", "setActive: isActive = " + z10);
        this.f2526h.b0(z10);
        this.f2527i.g(z10);
        this.f2528j.j(z10);
        this.f2529k.b(z10);
        this.f2531m.t(z10);
        if (!z10) {
            this.f2535q = null;
            this.f2533o.b();
        }
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void l() {
        this.f2531m.j().addListener(new Runnable() { // from class: androidx.camera.camera2.internal.n
            @Override // java.lang.Runnable
            public final void run() {
                v.Z();
            }
        }, androidx.camera.core.impl.utils.executor.a.a());
    }

    public void l0(Rational rational) {
        this.f2526h.c0(rational);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m0(int i10) {
        this.f2542x = i10;
        this.f2526h.d0(i10);
        this.f2532n.h(this.f2542x);
    }

    public void n0(boolean z10) {
        this.f2530l.d(z10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o0(List<androidx.camera.core.impl.g0> list) {
        this.f2524f.b(list);
    }

    public com.google.common.util.concurrent.f<Void> p0() {
        return z.n.B(androidx.concurrent.futures.c.a(new c.InterfaceC0040c() { // from class: androidx.camera.camera2.internal.l
            @Override // androidx.concurrent.futures.c.InterfaceC0040c
            public final Object a(c.a aVar) {
                Object e02;
                e02 = v.this.e0(aVar);
                return e02;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long q0() {
        this.f2543y = this.f2540v.getAndIncrement();
        this.f2524f.a();
        return this.f2543y;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void w(c cVar) {
        this.f2520b.b(cVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void x(final Executor executor, final androidx.camera.core.impl.m mVar) {
        this.f2521c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.o
            @Override // java.lang.Runnable
            public final void run() {
                v.this.Y(executor, mVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void y() {
        synchronized (this.f2522d) {
            int i10 = this.f2534p;
            if (i10 != 0) {
                this.f2534p = i10 - 1;
            } else {
                throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void z(boolean z10) {
        this.f2536r = z10;
        if (!z10) {
            g0.a aVar = new g0.a();
            aVar.u(this.f2542x);
            aVar.v(true);
            a.C0657a c0657a = new a.C0657a();
            c0657a.f(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(J(1)));
            c0657a.f(CaptureRequest.FLASH_MODE, 0);
            aVar.e(c0657a.b());
            o0(Collections.singletonList(aVar.h()));
        }
        q0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void X() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Z() {
    }
}
