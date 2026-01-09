package androidx.camera.camera2.internal;

import android.graphics.PointF;
import android.graphics.Rect;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.MeteringRectangle;
import android.os.Build;
import android.util.Log;
import android.util.Rational;
import androidx.camera.camera2.internal.v;
import androidx.camera.core.CameraControl;
import androidx.camera.core.impl.CameraCaptureFailure;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.g0;
import androidx.concurrent.futures.c;
import com.inmobi.commons.core.configs.TelemetryConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p.a;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FocusMeteringControl.java */
/* loaded from: classes.dex */
public class a4 {

    /* renamed from: x  reason: collision with root package name */
    private static final MeteringRectangle[] f2127x = new MeteringRectangle[0];

    /* renamed from: a  reason: collision with root package name */
    private final v f2128a;

    /* renamed from: b  reason: collision with root package name */
    final Executor f2129b;

    /* renamed from: c  reason: collision with root package name */
    private final ScheduledExecutorService f2130c;

    /* renamed from: f  reason: collision with root package name */
    private final t.m f2133f;

    /* renamed from: i  reason: collision with root package name */
    private ScheduledFuture<?> f2136i;

    /* renamed from: j  reason: collision with root package name */
    private ScheduledFuture<?> f2137j;

    /* renamed from: q  reason: collision with root package name */
    private MeteringRectangle[] f2144q;

    /* renamed from: r  reason: collision with root package name */
    private MeteringRectangle[] f2145r;

    /* renamed from: s  reason: collision with root package name */
    private MeteringRectangle[] f2146s;

    /* renamed from: t  reason: collision with root package name */
    c.a<androidx.camera.core.e0> f2147t;

    /* renamed from: u  reason: collision with root package name */
    c.a<Void> f2148u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f2149v;

    /* renamed from: w  reason: collision with root package name */
    private v.c f2150w;

    /* renamed from: d  reason: collision with root package name */
    private volatile boolean f2131d = false;

    /* renamed from: e  reason: collision with root package name */
    private volatile Rational f2132e = null;

    /* renamed from: g  reason: collision with root package name */
    private boolean f2134g = false;

    /* renamed from: h  reason: collision with root package name */
    Integer f2135h = 0;

    /* renamed from: k  reason: collision with root package name */
    long f2138k = 0;

    /* renamed from: l  reason: collision with root package name */
    boolean f2139l = false;

    /* renamed from: m  reason: collision with root package name */
    boolean f2140m = false;

    /* renamed from: n  reason: collision with root package name */
    private int f2141n = 1;

    /* renamed from: o  reason: collision with root package name */
    private v.c f2142o = null;

    /* renamed from: p  reason: collision with root package name */
    private v.c f2143p = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FocusMeteringControl.java */
    /* loaded from: classes.dex */
    public class a extends androidx.camera.core.impl.m {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c.a f2151a;

        a(c.a aVar) {
            this.f2151a = aVar;
        }

        @Override // androidx.camera.core.impl.m
        public void a(int i10) {
            c.a aVar = this.f2151a;
            if (aVar != null) {
                aVar.f(new CameraControl.OperationCanceledException("Camera is closed"));
            }
        }

        @Override // androidx.camera.core.impl.m
        public void b(int i10, androidx.camera.core.impl.o oVar) {
            c.a aVar = this.f2151a;
            if (aVar != null) {
                aVar.c(oVar);
            }
        }

        @Override // androidx.camera.core.impl.m
        public void c(int i10, CameraCaptureFailure cameraCaptureFailure) {
            c.a aVar = this.f2151a;
            if (aVar != null) {
                aVar.f(new CameraControlInternal.CameraControlException(cameraCaptureFailure));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FocusMeteringControl.java */
    /* loaded from: classes.dex */
    public class b extends androidx.camera.core.impl.m {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c.a f2153a;

        b(c.a aVar) {
            this.f2153a = aVar;
        }

        @Override // androidx.camera.core.impl.m
        public void a(int i10) {
            c.a aVar = this.f2153a;
            if (aVar != null) {
                aVar.f(new CameraControl.OperationCanceledException("Camera is closed"));
            }
        }

        @Override // androidx.camera.core.impl.m
        public void b(int i10, androidx.camera.core.impl.o oVar) {
            if (this.f2153a != null) {
                androidx.camera.core.n1.a("FocusMeteringControl", "triggerAePrecapture: triggering capture request completed");
                this.f2153a.c(null);
            }
        }

        @Override // androidx.camera.core.impl.m
        public void c(int i10, CameraCaptureFailure cameraCaptureFailure) {
            c.a aVar = this.f2153a;
            if (aVar != null) {
                aVar.f(new CameraControlInternal.CameraControlException(cameraCaptureFailure));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a4(v vVar, ScheduledExecutorService scheduledExecutorService, Executor executor, androidx.camera.core.impl.v1 v1Var) {
        MeteringRectangle[] meteringRectangleArr = f2127x;
        this.f2144q = meteringRectangleArr;
        this.f2145r = meteringRectangleArr;
        this.f2146s = meteringRectangleArr;
        this.f2147t = null;
        this.f2148u = null;
        this.f2149v = false;
        this.f2150w = null;
        this.f2128a = vVar;
        this.f2129b = executor;
        this.f2130c = scheduledExecutorService;
        this.f2133f = new t.m(v1Var);
    }

    private void A(MeteringRectangle[] meteringRectangleArr, MeteringRectangle[] meteringRectangleArr2, MeteringRectangle[] meteringRectangleArr3, androidx.camera.core.d0 d0Var, long j10) {
        final long q02;
        this.f2128a.h0(this.f2142o);
        x();
        u();
        this.f2144q = meteringRectangleArr;
        this.f2145r = meteringRectangleArr2;
        this.f2146s = meteringRectangleArr3;
        if (e0()) {
            this.f2134g = true;
            this.f2139l = false;
            this.f2140m = false;
            q02 = this.f2128a.q0();
            k0(null, true);
        } else {
            this.f2134g = false;
            this.f2139l = true;
            this.f2140m = false;
            q02 = this.f2128a.q0();
        }
        this.f2135h = 0;
        final boolean I = I();
        v.c cVar = new v.c() { // from class: androidx.camera.camera2.internal.l3
            @Override // androidx.camera.camera2.internal.v.c
            public final boolean a(TotalCaptureResult totalCaptureResult) {
                boolean T;
                T = a4.this.T(I, q02, totalCaptureResult);
                return T;
            }
        };
        this.f2142o = cVar;
        this.f2128a.w(cVar);
        final long j11 = this.f2138k + 1;
        this.f2138k = j11;
        Runnable runnable = new Runnable() { // from class: androidx.camera.camera2.internal.r3
            @Override // java.lang.Runnable
            public final void run() {
                a4.this.V(j11);
            }
        };
        ScheduledExecutorService scheduledExecutorService = this.f2130c;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.f2137j = scheduledExecutorService.schedule(runnable, j10, timeUnit);
        if (d0Var.e()) {
            this.f2136i = this.f2130c.schedule(new Runnable() { // from class: androidx.camera.camera2.internal.s3
                @Override // java.lang.Runnable
                public final void run() {
                    a4.this.S(j11);
                }
            }, d0Var.a(), timeUnit);
        }
    }

    private void B(String str) {
        this.f2128a.h0(this.f2142o);
        c.a<androidx.camera.core.e0> aVar = this.f2147t;
        if (aVar != null) {
            aVar.f(new CameraControl.OperationCanceledException(str));
            this.f2147t = null;
        }
    }

    private void C(String str) {
        this.f2128a.h0(this.f2143p);
        c.a<Void> aVar = this.f2148u;
        if (aVar != null) {
            aVar.f(new CameraControl.OperationCanceledException(str));
            this.f2148u = null;
        }
    }

    private Rational E() {
        if (this.f2132e != null) {
            return this.f2132e;
        }
        Rect A = this.f2128a.A();
        return new Rational(A.width(), A.height());
    }

    private static PointF F(androidx.camera.core.r1 r1Var, Rational rational, Rational rational2, int i10, t.m mVar) {
        if (r1Var.b() != null) {
            rational2 = r1Var.b();
        }
        PointF a10 = mVar.a(r1Var, i10);
        if (!rational2.equals(rational)) {
            if (rational2.compareTo(rational) > 0) {
                float doubleValue = (float) (rational2.doubleValue() / rational.doubleValue());
                a10.y = (((float) ((doubleValue - 1.0d) / 2.0d)) + a10.y) * (1.0f / doubleValue);
            } else {
                float doubleValue2 = (float) (rational.doubleValue() / rational2.doubleValue());
                a10.x = (((float) ((doubleValue2 - 1.0d) / 2.0d)) + a10.x) * (1.0f / doubleValue2);
            }
        }
        return a10;
    }

    private static MeteringRectangle G(androidx.camera.core.r1 r1Var, PointF pointF, Rect rect) {
        int width = (int) (rect.left + (pointF.x * rect.width()));
        int height = (int) (rect.top + (pointF.y * rect.height()));
        int a10 = ((int) (r1Var.a() * rect.width())) / 2;
        int a11 = ((int) (r1Var.a() * rect.height())) / 2;
        Rect rect2 = new Rect(width - a10, height - a11, width + a10, height + a11);
        rect2.left = a0(rect2.left, rect.right, rect.left);
        rect2.right = a0(rect2.right, rect.right, rect.left);
        rect2.top = a0(rect2.top, rect.bottom, rect.top);
        rect2.bottom = a0(rect2.bottom, rect.bottom, rect.top);
        return new MeteringRectangle(rect2, 1000);
    }

    private List<MeteringRectangle> H(List<androidx.camera.core.r1> list, int i10, Rational rational, Rect rect, int i11) {
        if (!list.isEmpty() && i10 != 0) {
            ArrayList arrayList = new ArrayList();
            Rational rational2 = new Rational(rect.width(), rect.height());
            for (androidx.camera.core.r1 r1Var : list) {
                if (arrayList.size() == i10) {
                    break;
                } else if (K(r1Var)) {
                    MeteringRectangle G = G(r1Var, F(r1Var, rational2, rational, i11, this.f2133f), rect);
                    if (G.getWidth() != 0 && G.getHeight() != 0) {
                        arrayList.add(G);
                    }
                }
            }
            return Collections.unmodifiableList(arrayList);
        }
        return Collections.emptyList();
    }

    private boolean I() {
        if (this.f2128a.L(1) == 1) {
            return true;
        }
        return false;
    }

    private static boolean K(androidx.camera.core.r1 r1Var) {
        if (r1Var.c() >= 0.0f && r1Var.c() <= 1.0f && r1Var.d() >= 0.0f && r1Var.d() <= 1.0f) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object M(final c.a aVar) {
        this.f2129b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.p3
            @Override // java.lang.Runnable
            public final void run() {
                a4.this.L(aVar);
            }
        });
        return "cancelFocusAndMetering";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean N(int i10, long j10, TotalCaptureResult totalCaptureResult) {
        if (((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_MODE)).intValue() == i10 && v.V(totalCaptureResult, j10)) {
            w();
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O(boolean z10, c.a aVar) {
        this.f2128a.h0(this.f2150w);
        this.f2149v = z10;
        z(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object P(final boolean z10, final c.a aVar) {
        this.f2129b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.w3
            @Override // java.lang.Runnable
            public final void run() {
                a4.this.O(z10, aVar);
            }
        });
        return "enableExternalFlashAeMode";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean Q(long j10, c.a aVar, TotalCaptureResult totalCaptureResult) {
        boolean z10;
        if (((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_MODE)).intValue() == 5) {
            z10 = true;
        } else {
            z10 = false;
        }
        androidx.camera.core.n1.a("FocusMeteringControl", "enableExternalFlashAeMode: isAeModeExternalFlash = " + z10);
        if (z10 != this.f2149v || !v.V(totalCaptureResult, j10)) {
            return false;
        }
        androidx.camera.core.n1.a("FocusMeteringControl", "enableExternalFlashAeMode: session updated with isAeModeExternalFlash = " + z10);
        if (aVar != null) {
            aVar.c(null);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R(long j10) {
        if (j10 == this.f2138k) {
            t();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S(final long j10) {
        this.f2129b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.t3
            @Override // java.lang.Runnable
            public final void run() {
                a4.this.R(j10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean T(boolean z10, long j10, TotalCaptureResult totalCaptureResult) {
        Integer num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
        if (e0()) {
            if (z10 && num != null) {
                if (this.f2135h.intValue() == 3) {
                    if (num.intValue() == 4) {
                        this.f2140m = true;
                        this.f2139l = true;
                    } else if (num.intValue() == 5) {
                        this.f2140m = false;
                        this.f2139l = true;
                    }
                }
            } else {
                this.f2140m = true;
                this.f2139l = true;
            }
        }
        if (this.f2139l && v.V(totalCaptureResult, j10)) {
            v(this.f2140m);
            return true;
        }
        if (!this.f2135h.equals(num) && num != null) {
            this.f2135h = num;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U(long j10) {
        if (j10 == this.f2138k) {
            this.f2140m = false;
            v(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V(final long j10) {
        this.f2129b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.v3
            @Override // java.lang.Runnable
            public final void run() {
                a4.this.U(j10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object X(final androidx.camera.core.d0 d0Var, final long j10, final c.a aVar) {
        this.f2129b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.o3
            @Override // java.lang.Runnable
            public final void run() {
                a4.this.W(aVar, d0Var, j10);
            }
        });
        return "startFocusAndMetering";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object Z(final c.a aVar) {
        this.f2129b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.y3
            @Override // java.lang.Runnable
            public final void run() {
                a4.this.Y(aVar);
            }
        });
        return "triggerAePrecapture";
    }

    private static int a0(int i10, int i11, int i12) {
        return Math.min(Math.max(i10, i12), i11);
    }

    private boolean e0() {
        if (this.f2144q.length > 0) {
            return true;
        }
        return false;
    }

    private void u() {
        ScheduledFuture<?> scheduledFuture = this.f2137j;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.f2137j = null;
        }
    }

    private void w() {
        c.a<Void> aVar = this.f2148u;
        if (aVar != null) {
            aVar.c(null);
            this.f2148u = null;
        }
    }

    private void x() {
        ScheduledFuture<?> scheduledFuture = this.f2136i;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.f2136i = null;
        }
    }

    private void z(final c.a<Void> aVar) {
        if (!this.f2131d) {
            if (aVar != null) {
                aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
                return;
            }
            return;
        }
        final long q02 = this.f2128a.q0();
        v.c cVar = new v.c() { // from class: androidx.camera.camera2.internal.z3
            @Override // androidx.camera.camera2.internal.v.c
            public final boolean a(TotalCaptureResult totalCaptureResult) {
                boolean Q;
                Q = a4.this.Q(q02, aVar, totalCaptureResult);
                return Q;
            }
        };
        this.f2150w = cVar;
        this.f2128a.w(cVar);
    }

    int D() {
        if (this.f2141n == 3) {
            return 3;
        }
        return 4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean J() {
        return this.f2149v;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b0(boolean z10) {
        if (z10 == this.f2131d) {
            return;
        }
        this.f2131d = z10;
        if (!this.f2131d) {
            t();
        }
    }

    public void c0(Rational rational) {
        this.f2132e = rational;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d0(int i10) {
        this.f2141n = i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.google.common.util.concurrent.f<androidx.camera.core.e0> f0(androidx.camera.core.d0 d0Var) {
        return g0(d0Var, TelemetryConfig.DEFAULT_LOG_RETRY_INTERVAL);
    }

    com.google.common.util.concurrent.f<androidx.camera.core.e0> g0(final androidx.camera.core.d0 d0Var, final long j10) {
        return androidx.concurrent.futures.c.a(new c.InterfaceC0040c() { // from class: androidx.camera.camera2.internal.m3
            @Override // androidx.concurrent.futures.c.InterfaceC0040c
            public final Object a(c.a aVar) {
                Object X;
                X = a4.this.X(d0Var, j10, aVar);
                return X;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h0 */
    public void W(c.a<androidx.camera.core.e0> aVar, androidx.camera.core.d0 d0Var, long j10) {
        if (!this.f2131d) {
            aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
            return;
        }
        Rect A = this.f2128a.A();
        Rational E = E();
        List<MeteringRectangle> H = H(d0Var.c(), this.f2128a.E(), E, A, 1);
        List<MeteringRectangle> H2 = H(d0Var.b(), this.f2128a.D(), E, A, 2);
        List<MeteringRectangle> H3 = H(d0Var.d(), this.f2128a.F(), E, A, 4);
        if (H.isEmpty() && H2.isEmpty() && H3.isEmpty()) {
            aVar.f(new IllegalArgumentException("None of the specified AF/AE/AWB MeteringPoints is supported on this camera."));
            return;
        }
        B("Cancelled by another startFocusAndMetering()");
        C("Cancelled by another startFocusAndMetering()");
        x();
        this.f2147t = aVar;
        MeteringRectangle[] meteringRectangleArr = f2127x;
        A((MeteringRectangle[]) H.toArray(meteringRectangleArr), (MeteringRectangle[]) H2.toArray(meteringRectangleArr), (MeteringRectangle[]) H3.toArray(meteringRectangleArr), d0Var, j10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.google.common.util.concurrent.f<Void> i0() {
        return androidx.concurrent.futures.c.a(new c.InterfaceC0040c() { // from class: androidx.camera.camera2.internal.x3
            @Override // androidx.concurrent.futures.c.InterfaceC0040c
            public final Object a(c.a aVar) {
                Object Z;
                Z = a4.this.Z(aVar);
                return Z;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j0 */
    public void Y(c.a<Void> aVar) {
        androidx.camera.core.n1.a("FocusMeteringControl", "triggerAePrecapture");
        if (!this.f2131d) {
            if (aVar != null) {
                aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
                return;
            }
            return;
        }
        g0.a aVar2 = new g0.a();
        aVar2.u(this.f2141n);
        aVar2.v(true);
        a.C0657a c0657a = new a.C0657a();
        c0657a.f(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 1);
        aVar2.e(c0657a.b());
        aVar2.c(new b(aVar));
        this.f2128a.o0(Collections.singletonList(aVar2.h()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k0(c.a<androidx.camera.core.impl.o> aVar, boolean z10) {
        if (!this.f2131d) {
            if (aVar != null) {
                aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
                return;
            }
            return;
        }
        g0.a aVar2 = new g0.a();
        aVar2.u(this.f2141n);
        aVar2.v(true);
        a.C0657a c0657a = new a.C0657a();
        c0657a.f(CaptureRequest.CONTROL_AF_TRIGGER, 1);
        if (z10) {
            c0657a.g(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(this.f2128a.J(1)), Config.OptionPriority.HIGH_PRIORITY_REQUIRED);
        }
        aVar2.e(c0657a.b());
        aVar2.c(new a(aVar));
        this.f2128a.o0(Collections.singletonList(aVar2.h()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p(a.C0657a c0657a) {
        int D;
        if (this.f2134g) {
            D = 1;
        } else {
            D = D();
        }
        CaptureRequest.Key key = CaptureRequest.CONTROL_AF_MODE;
        Integer valueOf = Integer.valueOf(this.f2128a.L(D));
        Config.OptionPriority optionPriority = Config.OptionPriority.REQUIRED;
        c0657a.g(key, valueOf, optionPriority);
        MeteringRectangle[] meteringRectangleArr = this.f2144q;
        if (meteringRectangleArr.length != 0) {
            c0657a.g(CaptureRequest.CONTROL_AF_REGIONS, meteringRectangleArr, optionPriority);
        }
        MeteringRectangle[] meteringRectangleArr2 = this.f2145r;
        if (meteringRectangleArr2.length != 0) {
            c0657a.g(CaptureRequest.CONTROL_AE_REGIONS, meteringRectangleArr2, optionPriority);
        }
        MeteringRectangle[] meteringRectangleArr3 = this.f2146s;
        if (meteringRectangleArr3.length != 0) {
            c0657a.g(CaptureRequest.CONTROL_AWB_REGIONS, meteringRectangleArr3, optionPriority);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q(boolean z10, boolean z11) {
        if (!this.f2131d) {
            return;
        }
        g0.a aVar = new g0.a();
        aVar.v(true);
        aVar.u(this.f2141n);
        a.C0657a c0657a = new a.C0657a();
        if (z10) {
            c0657a.f(CaptureRequest.CONTROL_AF_TRIGGER, 2);
        }
        if (z11) {
            c0657a.f(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 2);
        }
        aVar.e(c0657a.b());
        this.f2128a.o0(Collections.singletonList(aVar.h()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.google.common.util.concurrent.f<Void> r() {
        return androidx.concurrent.futures.c.a(new c.InterfaceC0040c() { // from class: androidx.camera.camera2.internal.n3
            @Override // androidx.concurrent.futures.c.InterfaceC0040c
            public final Object a(c.a aVar) {
                Object M;
                M = a4.this.M(aVar);
                return M;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: s */
    public void L(c.a<Void> aVar) {
        C("Cancelled by another cancelFocusAndMetering()");
        B("Cancelled by cancelFocusAndMetering()");
        this.f2148u = aVar;
        x();
        u();
        if (e0()) {
            q(true, false);
        }
        MeteringRectangle[] meteringRectangleArr = f2127x;
        this.f2144q = meteringRectangleArr;
        this.f2145r = meteringRectangleArr;
        this.f2146s = meteringRectangleArr;
        this.f2134g = false;
        final long q02 = this.f2128a.q0();
        if (this.f2148u != null) {
            final int L = this.f2128a.L(D());
            v.c cVar = new v.c() { // from class: androidx.camera.camera2.internal.q3
                @Override // androidx.camera.camera2.internal.v.c
                public final boolean a(TotalCaptureResult totalCaptureResult) {
                    boolean N;
                    N = a4.this.N(L, q02, totalCaptureResult);
                    return N;
                }
            };
            this.f2143p = cVar;
            this.f2128a.w(cVar);
        }
    }

    void t() {
        L(null);
    }

    void v(boolean z10) {
        u();
        c.a<androidx.camera.core.e0> aVar = this.f2147t;
        if (aVar != null) {
            aVar.c(androidx.camera.core.e0.a(z10));
            this.f2147t = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.google.common.util.concurrent.f<Void> y(final boolean z10) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 28) {
            Log.d("FocusMeteringControl", "CONTROL_AE_MODE_ON_EXTERNAL_FLASH is not supported in API " + i10);
            return z.n.p(null);
        } else if (this.f2128a.J(5) != 5) {
            Log.d("FocusMeteringControl", "CONTROL_AE_MODE_ON_EXTERNAL_FLASH is not supported in this device");
            return z.n.p(null);
        } else {
            Log.d("FocusMeteringControl", "enableExternalFlashAeMode: CONTROL_AE_MODE_ON_EXTERNAL_FLASH supported");
            return androidx.concurrent.futures.c.a(new c.InterfaceC0040c() { // from class: androidx.camera.camera2.internal.u3
                @Override // androidx.concurrent.futures.c.InterfaceC0040c
                public final Object a(c.a aVar) {
                    Object P;
                    P = a4.this.P(z10, aVar);
                    return P;
                }
            });
        }
    }
}
