package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionShouldUseMrirQuirk;
import androidx.camera.camera2.internal.q4;
import androidx.camera.core.impl.CameraCaptureFailure;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.c2;
import androidx.camera.core.impl.o;
import com.inmobi.commons.core.configs.TelemetryConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import p.a;
import v.j;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class ProcessingCaptureSession implements b3 {

    /* renamed from: p  reason: collision with root package name */
    private static List<DeferrableSurface> f2101p = new ArrayList();

    /* renamed from: q  reason: collision with root package name */
    private static int f2102q = 0;

    /* renamed from: a  reason: collision with root package name */
    private final androidx.camera.core.impl.c2 f2103a;

    /* renamed from: b  reason: collision with root package name */
    private final s0 f2104b;

    /* renamed from: c  reason: collision with root package name */
    final Executor f2105c;

    /* renamed from: d  reason: collision with root package name */
    private final ScheduledExecutorService f2106d;

    /* renamed from: e  reason: collision with root package name */
    private final CaptureSession f2107e;

    /* renamed from: g  reason: collision with root package name */
    private SessionConfig f2109g;

    /* renamed from: h  reason: collision with root package name */
    private h2 f2110h;

    /* renamed from: i  reason: collision with root package name */
    private SessionConfig f2111i;

    /* renamed from: j  reason: collision with root package name */
    private ProcessorState f2112j;

    /* renamed from: l  reason: collision with root package name */
    private final c f2114l;

    /* renamed from: o  reason: collision with root package name */
    private int f2117o;

    /* renamed from: f  reason: collision with root package name */
    private List<DeferrableSurface> f2108f = new ArrayList();

    /* renamed from: k  reason: collision with root package name */
    private volatile List<androidx.camera.core.impl.g0> f2113k = null;

    /* renamed from: m  reason: collision with root package name */
    private v.j f2115m = new j.a().c();

    /* renamed from: n  reason: collision with root package name */
    private v.j f2116n = new j.a().c();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public enum ProcessorState {
        UNINITIALIZED,
        SESSION_INITIALIZED,
        ON_CAPTURE_SESSION_STARTED,
        ON_CAPTURE_SESSION_ENDED,
        DE_INITIALIZED
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b implements c2.a {

        /* renamed from: a  reason: collision with root package name */
        private List<androidx.camera.core.impl.m> f2119a;

        /* renamed from: b  reason: collision with root package name */
        private final int f2120b;

        /* renamed from: c  reason: collision with root package name */
        private androidx.camera.core.impl.o f2121c;

        /* synthetic */ b(int i10, List list, a aVar) {
            this(i10, list);
        }

        @Override // androidx.camera.core.impl.c2.a
        public void a(int i10) {
            androidx.camera.core.impl.o oVar = this.f2121c;
            if (oVar == null) {
                oVar = new o.a();
            }
            for (androidx.camera.core.impl.m mVar : this.f2119a) {
                mVar.b(this.f2120b, oVar);
            }
        }

        @Override // androidx.camera.core.impl.c2.a
        public void b(int i10) {
            for (androidx.camera.core.impl.m mVar : this.f2119a) {
                mVar.c(this.f2120b, new CameraCaptureFailure(CameraCaptureFailure.Reason.ERROR));
            }
        }

        @Override // androidx.camera.core.impl.c2.a
        public void c(int i10, long j10) {
            for (androidx.camera.core.impl.m mVar : this.f2119a) {
                mVar.e(this.f2120b);
            }
        }

        @Override // androidx.camera.core.impl.c2.a
        public void e(long j10, int i10, androidx.camera.core.impl.o oVar) {
            this.f2121c = oVar;
        }

        @Override // androidx.camera.core.impl.c2.a
        public void onCaptureProcessProgressed(int i10) {
            for (androidx.camera.core.impl.m mVar : this.f2119a) {
                mVar.d(this.f2120b, i10);
            }
        }

        private b(int i10, List<androidx.camera.core.impl.m> list) {
            this.f2121c = null;
            this.f2120b = i10;
            this.f2119a = list;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ProcessingCaptureSession(androidx.camera.core.impl.c2 c2Var, s0 s0Var, r.f fVar, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        this.f2117o = 0;
        this.f2107e = new CaptureSession(fVar, androidx.camera.camera2.internal.compat.quirk.b.b(CaptureSessionShouldUseMrirQuirk.class) != null);
        this.f2103a = c2Var;
        this.f2104b = s0Var;
        this.f2105c = executor;
        this.f2106d = scheduledExecutorService;
        this.f2112j = ProcessorState.UNINITIALIZED;
        this.f2114l = new c();
        int i10 = f2102q;
        f2102q = i10 + 1;
        this.f2117o = i10;
        androidx.camera.core.n1.a("ProcessingCaptureSession", "New ProcessingCaptureSession (id=" + this.f2117o + ")");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.google.common.util.concurrent.f A(SessionConfig sessionConfig, CameraDevice cameraDevice, q4.a aVar, List list) {
        androidx.camera.core.impl.n1 n1Var;
        androidx.camera.core.n1.a("ProcessingCaptureSession", "-- getSurfaces done, start init (id=" + this.f2117o + ")");
        if (this.f2112j == ProcessorState.DE_INITIALIZED) {
            return z.n.n(new IllegalStateException("SessionProcessorCaptureSession is closed."));
        }
        final DeferrableSurface deferrableSurface = null;
        if (list.contains(null)) {
            return z.n.n(new DeferrableSurface.SurfaceClosedException("Surface closed", sessionConfig.o().get(list.indexOf(null))));
        }
        androidx.camera.core.impl.n1 n1Var2 = null;
        androidx.camera.core.impl.n1 n1Var3 = null;
        androidx.camera.core.impl.n1 n1Var4 = null;
        for (int i10 = 0; i10 < sessionConfig.o().size(); i10++) {
            DeferrableSurface deferrableSurface2 = sessionConfig.o().get(i10);
            if (!t(deferrableSurface2) && !u(deferrableSurface2)) {
                if (s(deferrableSurface2)) {
                    n1Var3 = androidx.camera.core.impl.n1.a(deferrableSurface2.j().get(), deferrableSurface2.h(), deferrableSurface2.i());
                } else if (r(deferrableSurface2)) {
                    n1Var4 = androidx.camera.core.impl.n1.a(deferrableSurface2.j().get(), deferrableSurface2.h(), deferrableSurface2.i());
                }
            } else {
                n1Var2 = androidx.camera.core.impl.n1.a(deferrableSurface2.j().get(), deferrableSurface2.h(), deferrableSurface2.i());
            }
        }
        if (sessionConfig.i() != null) {
            deferrableSurface = sessionConfig.i().f();
            n1Var = androidx.camera.core.impl.n1.a(deferrableSurface.j().get(), deferrableSurface.h(), deferrableSurface.i());
        } else {
            n1Var = null;
        }
        this.f2112j = ProcessorState.SESSION_INITIALIZED;
        try {
            ArrayList arrayList = new ArrayList(this.f2108f);
            if (deferrableSurface != null) {
                arrayList.add(deferrableSurface);
            }
            androidx.camera.core.impl.o0.d(arrayList);
            androidx.camera.core.n1.l("ProcessingCaptureSession", "== initSession (id=" + this.f2117o + ")");
            try {
                SessionConfig k10 = this.f2103a.k(this.f2104b, androidx.camera.core.impl.o1.a(n1Var2, n1Var3, n1Var4, n1Var));
                this.f2111i = k10;
                k10.o().get(0).k().addListener(new Runnable() { // from class: androidx.camera.camera2.internal.k4
                    @Override // java.lang.Runnable
                    public final void run() {
                        ProcessingCaptureSession.this.y(deferrableSurface);
                    }
                }, androidx.camera.core.impl.utils.executor.a.a());
                for (final DeferrableSurface deferrableSurface3 : this.f2111i.o()) {
                    f2101p.add(deferrableSurface3);
                    deferrableSurface3.k().addListener(new Runnable() { // from class: androidx.camera.camera2.internal.l4
                        @Override // java.lang.Runnable
                        public final void run() {
                            ProcessingCaptureSession.z(DeferrableSurface.this);
                        }
                    }, this.f2105c);
                }
                SessionConfig.g gVar = new SessionConfig.g();
                gVar.b(sessionConfig);
                gVar.d();
                gVar.b(this.f2111i);
                androidx.core.util.i.b(gVar.f(), "Cannot transform the SessionConfig");
                com.google.common.util.concurrent.f<Void> a10 = this.f2107e.a(gVar.c(), (CameraDevice) androidx.core.util.i.g(cameraDevice), aVar);
                z.n.j(a10, new a(), this.f2105c);
                return a10;
            } catch (Throwable th2) {
                androidx.camera.core.n1.d("ProcessingCaptureSession", "initSession failed", th2);
                androidx.camera.core.impl.o0.c(this.f2108f);
                if (deferrableSurface != null) {
                    deferrableSurface.e();
                }
                throw th2;
            }
        } catch (DeferrableSurface.SurfaceClosedException e10) {
            return z.n.n(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Void B(Void r12) {
        D(this.f2107e);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C() {
        androidx.camera.core.n1.a("ProcessingCaptureSession", "== deInitSession (id=" + this.f2117o + ")");
        this.f2103a.f();
    }

    private void E(v.j jVar, v.j jVar2) {
        a.C0657a c0657a = new a.C0657a();
        c0657a.c(jVar);
        c0657a.c(jVar2);
        this.f2103a.j(c0657a.b());
    }

    private static void o(List<androidx.camera.core.impl.g0> list) {
        for (androidx.camera.core.impl.g0 g0Var : list) {
            for (androidx.camera.core.impl.m mVar : g0Var.c()) {
                mVar.a(g0Var.f());
            }
        }
    }

    private static List<androidx.camera.core.impl.d2> p(List<DeferrableSurface> list) {
        ArrayList arrayList = new ArrayList();
        for (DeferrableSurface deferrableSurface : list) {
            androidx.core.util.i.b(deferrableSurface instanceof androidx.camera.core.impl.d2, "Surface must be SessionProcessorSurface");
            arrayList.add((androidx.camera.core.impl.d2) deferrableSurface);
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean q(androidx.camera.core.impl.g0 r2) {
        /*
            java.util.List r2 = r2.i()
            java.util.Iterator r2 = r2.iterator()
        L8:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L22
            java.lang.Object r0 = r2.next()
            androidx.camera.core.impl.DeferrableSurface r0 = (androidx.camera.core.impl.DeferrableSurface) r0
            boolean r1 = t(r0)
            if (r1 != 0) goto L20
            boolean r0 = u(r0)
            if (r0 == 0) goto L8
        L20:
            r2 = 1
            return r2
        L22:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.internal.ProcessingCaptureSession.q(androidx.camera.core.impl.g0):boolean");
    }

    private static boolean r(DeferrableSurface deferrableSurface) {
        return Objects.equals(deferrableSurface.g(), androidx.camera.core.o0.class);
    }

    private static boolean s(DeferrableSurface deferrableSurface) {
        return Objects.equals(deferrableSurface.g(), androidx.camera.core.d1.class);
    }

    private static boolean t(DeferrableSurface deferrableSurface) {
        return Objects.equals(deferrableSurface.g(), androidx.camera.core.z1.class);
    }

    private static boolean u(DeferrableSurface deferrableSurface) {
        return Objects.equals(deferrableSurface.g(), j0.h.class);
    }

    private boolean v(int i10) {
        if (i10 != 2 && i10 != 4) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y(DeferrableSurface deferrableSurface) {
        androidx.camera.core.impl.o0.c(this.f2108f);
        if (deferrableSurface != null) {
            deferrableSurface.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void z(DeferrableSurface deferrableSurface) {
        f2101p.remove(deferrableSurface);
    }

    void D(CaptureSession captureSession) {
        if (this.f2112j != ProcessorState.SESSION_INITIALIZED) {
            return;
        }
        this.f2110h = new h2(captureSession, p(this.f2111i.o()));
        androidx.camera.core.n1.a("ProcessingCaptureSession", "== onCaptureSessinStarted (id = " + this.f2117o + ")");
        this.f2103a.a(this.f2110h);
        this.f2112j = ProcessorState.ON_CAPTURE_SESSION_STARTED;
        SessionConfig sessionConfig = this.f2109g;
        if (sessionConfig != null) {
            h(sessionConfig);
        }
        if (this.f2113k != null) {
            b(this.f2113k);
            this.f2113k = null;
        }
    }

    @Override // androidx.camera.camera2.internal.b3
    public com.google.common.util.concurrent.f<Void> a(final SessionConfig sessionConfig, final CameraDevice cameraDevice, final q4.a aVar) {
        boolean z10;
        if (this.f2112j == ProcessorState.UNINITIALIZED) {
            z10 = true;
        } else {
            z10 = false;
        }
        androidx.core.util.i.b(z10, "Invalid state state:" + this.f2112j);
        androidx.core.util.i.b(sessionConfig.o().isEmpty() ^ true, "SessionConfig contains no surfaces");
        androidx.camera.core.n1.a("ProcessingCaptureSession", "open (id=" + this.f2117o + ")");
        List<DeferrableSurface> o10 = sessionConfig.o();
        this.f2108f = o10;
        return z.d.a(androidx.camera.core.impl.o0.g(o10, false, TelemetryConfig.DEFAULT_LOG_RETRY_INTERVAL, this.f2105c, this.f2106d)).e(new z.a() { // from class: androidx.camera.camera2.internal.i4
            @Override // z.a
            public final com.google.common.util.concurrent.f apply(Object obj) {
                com.google.common.util.concurrent.f A;
                A = ProcessingCaptureSession.this.A(sessionConfig, cameraDevice, aVar, (List) obj);
                return A;
            }
        }, this.f2105c).d(new m.a() { // from class: androidx.camera.camera2.internal.j4
            @Override // m.a
            public final Object apply(Object obj) {
                Void B;
                B = ProcessingCaptureSession.this.B((Void) obj);
                return B;
            }
        }, this.f2105c);
    }

    @Override // androidx.camera.camera2.internal.b3
    public void b(List<androidx.camera.core.impl.g0> list) {
        if (list.isEmpty()) {
            return;
        }
        androidx.camera.core.n1.a("ProcessingCaptureSession", "issueCaptureRequests (id=" + this.f2117o + ") + state =" + this.f2112j);
        int ordinal = this.f2112j.ordinal();
        if (ordinal != 0 && ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal == 3 || ordinal == 4) {
                    androidx.camera.core.n1.a("ProcessingCaptureSession", "Run issueCaptureRequests in wrong state, state = " + this.f2112j);
                    o(list);
                    return;
                }
                return;
            }
            for (androidx.camera.core.impl.g0 g0Var : list) {
                if (v(g0Var.k())) {
                    w(g0Var);
                } else {
                    x(g0Var);
                }
            }
        } else if (this.f2113k != null) {
            o(list);
            androidx.camera.core.n1.a("ProcessingCaptureSession", "cancel the request because are pending un-submitted request");
        } else {
            this.f2113k = list;
        }
    }

    @Override // androidx.camera.camera2.internal.b3
    public boolean c() {
        return this.f2107e.c();
    }

    @Override // androidx.camera.camera2.internal.b3
    public void close() {
        androidx.camera.core.n1.a("ProcessingCaptureSession", "close (id=" + this.f2117o + ") state=" + this.f2112j);
        if (this.f2112j == ProcessorState.ON_CAPTURE_SESSION_STARTED) {
            androidx.camera.core.n1.a("ProcessingCaptureSession", "== onCaptureSessionEnd (id = " + this.f2117o + ")");
            this.f2103a.e();
            h2 h2Var = this.f2110h;
            if (h2Var != null) {
                h2Var.g();
            }
            this.f2112j = ProcessorState.ON_CAPTURE_SESSION_ENDED;
        }
        this.f2107e.close();
    }

    @Override // androidx.camera.camera2.internal.b3
    public void d() {
        androidx.camera.core.n1.a("ProcessingCaptureSession", "cancelIssuedCaptureRequests (id=" + this.f2117o + ")");
        if (this.f2113k != null) {
            for (androidx.camera.core.impl.g0 g0Var : this.f2113k) {
                for (androidx.camera.core.impl.m mVar : g0Var.c()) {
                    mVar.a(g0Var.f());
                }
            }
            this.f2113k = null;
        }
    }

    @Override // androidx.camera.camera2.internal.b3
    public com.google.common.util.concurrent.f<Void> e(boolean z10) {
        androidx.camera.core.n1.a("ProcessingCaptureSession", "release (id=" + this.f2117o + ") mProcessorState=" + this.f2112j);
        com.google.common.util.concurrent.f<Void> e10 = this.f2107e.e(z10);
        int ordinal = this.f2112j.ordinal();
        if (ordinal == 1 || ordinal == 3) {
            e10.addListener(new Runnable() { // from class: androidx.camera.camera2.internal.h4
                @Override // java.lang.Runnable
                public final void run() {
                    ProcessingCaptureSession.this.C();
                }
            }, androidx.camera.core.impl.utils.executor.a.a());
        }
        this.f2112j = ProcessorState.DE_INITIALIZED;
        return e10;
    }

    @Override // androidx.camera.camera2.internal.b3
    public List<androidx.camera.core.impl.g0> f() {
        if (this.f2113k != null) {
            return this.f2113k;
        }
        return Collections.emptyList();
    }

    @Override // androidx.camera.camera2.internal.b3
    public SessionConfig g() {
        return this.f2109g;
    }

    @Override // androidx.camera.camera2.internal.b3
    public void h(SessionConfig sessionConfig) {
        androidx.camera.core.n1.a("ProcessingCaptureSession", "setSessionConfig (id=" + this.f2117o + ")");
        this.f2109g = sessionConfig;
        if (sessionConfig == null) {
            return;
        }
        h2 h2Var = this.f2110h;
        if (h2Var != null) {
            h2Var.k(sessionConfig);
        }
        if (this.f2112j == ProcessorState.ON_CAPTURE_SESSION_STARTED) {
            v.j c10 = j.a.e(sessionConfig.f()).c();
            this.f2115m = c10;
            E(c10, this.f2116n);
            if (!q(sessionConfig.k())) {
                this.f2103a.b();
            } else {
                this.f2103a.c(sessionConfig.k().j(), this.f2114l);
            }
        }
    }

    void w(androidx.camera.core.impl.g0 g0Var) {
        j.a e10 = j.a.e(g0Var.g());
        Config g10 = g0Var.g();
        Config.a<Integer> aVar = androidx.camera.core.impl.g0.f2936i;
        if (g10.b(aVar)) {
            e10.g(CaptureRequest.JPEG_ORIENTATION, (Integer) g0Var.g().a(aVar));
        }
        Config g11 = g0Var.g();
        Config.a<Integer> aVar2 = androidx.camera.core.impl.g0.f2937j;
        if (g11.b(aVar2)) {
            e10.g(CaptureRequest.JPEG_QUALITY, Byte.valueOf(((Integer) g0Var.g().a(aVar2)).byteValue()));
        }
        v.j c10 = e10.c();
        this.f2116n = c10;
        E(this.f2115m, c10);
        this.f2103a.h(g0Var.m(), g0Var.j(), new b(g0Var.f(), g0Var.c(), null));
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void x(androidx.camera.core.impl.g0 r7) {
        /*
            r6 = this;
            java.lang.String r0 = "ProcessingCaptureSession"
            java.lang.String r1 = "issueTriggerRequest"
            androidx.camera.core.n1.a(r0, r1)
            androidx.camera.core.impl.Config r0 = r7.g()
            v.j$a r0 = v.j.a.e(r0)
            v.j r0 = r0.c()
            java.util.Set r1 = r0.e()
            java.util.Iterator r1 = r1.iterator()
        L1b:
            boolean r2 = r1.hasNext()
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L41
            java.lang.Object r2 = r1.next()
            androidx.camera.core.impl.Config$a r2 = (androidx.camera.core.impl.Config.a) r2
            java.lang.Object r2 = r2.d()
            android.hardware.camera2.CaptureRequest$Key r2 = (android.hardware.camera2.CaptureRequest.Key) r2
            android.hardware.camera2.CaptureRequest$Key r5 = android.hardware.camera2.CaptureRequest.CONTROL_AF_TRIGGER
            boolean r5 = r2.equals(r5)
            if (r5 != 0) goto L3f
            android.hardware.camera2.CaptureRequest$Key r5 = android.hardware.camera2.CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER
            boolean r2 = r2.equals(r5)
            if (r2 == 0) goto L1b
        L3f:
            r1 = r3
            goto L42
        L41:
            r1 = r4
        L42:
            if (r1 != 0) goto L50
            androidx.camera.core.impl.g0[] r0 = new androidx.camera.core.impl.g0[r3]
            r0[r4] = r7
            java.util.List r7 = java.util.Arrays.asList(r0)
            o(r7)
            return
        L50:
            androidx.camera.core.impl.c2 r1 = r6.f2103a
            androidx.camera.core.impl.i2 r2 = r7.j()
            androidx.camera.camera2.internal.ProcessingCaptureSession$b r3 = new androidx.camera.camera2.internal.ProcessingCaptureSession$b
            int r4 = r7.f()
            java.util.List r7 = r7.c()
            r5 = 0
            r3.<init>(r4, r7, r5)
            r1.d(r0, r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.internal.ProcessingCaptureSession.x(androidx.camera.core.impl.g0):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements z.c<Void> {
        a() {
        }

        @Override // z.c
        public void a(Throwable th2) {
            androidx.camera.core.n1.d("ProcessingCaptureSession", "open session failed ", th2);
            ProcessingCaptureSession.this.close();
            ProcessingCaptureSession.this.e(false);
        }

        @Override // z.c
        /* renamed from: b */
        public void onSuccess(Void r12) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class c implements c2.a {
        c() {
        }

        @Override // androidx.camera.core.impl.c2.a
        public void a(int i10) {
        }

        @Override // androidx.camera.core.impl.c2.a
        public void b(int i10) {
        }

        @Override // androidx.camera.core.impl.c2.a
        public void d(int i10) {
        }

        @Override // androidx.camera.core.impl.c2.a
        public void onCaptureSequenceAborted(int i10) {
        }

        @Override // androidx.camera.core.impl.c2.a
        public void c(int i10, long j10) {
        }

        @Override // androidx.camera.core.impl.c2.a
        public void e(long j10, int i10, androidx.camera.core.impl.o oVar) {
        }
    }

    @Override // androidx.camera.camera2.internal.b3
    public void i(Map<DeferrableSurface, Long> map) {
    }
}
