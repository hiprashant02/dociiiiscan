package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Log;
import androidx.camera.camera2.internal.v;
import androidx.camera.camera2.internal.z0;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.d1;
import androidx.camera.core.impl.CameraCaptureFailure;
import androidx.camera.core.impl.g0;
import androidx.concurrent.futures.c;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p.a;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Camera2CapturePipeline.java */
/* loaded from: classes.dex */
public class z0 {

    /* renamed from: a  reason: collision with root package name */
    private final v f2608a;

    /* renamed from: b  reason: collision with root package name */
    private final t.c0 f2609b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f2610c;

    /* renamed from: d  reason: collision with root package name */
    private final androidx.camera.core.impl.v1 f2611d;

    /* renamed from: e  reason: collision with root package name */
    private final Executor f2612e;

    /* renamed from: f  reason: collision with root package name */
    private final ScheduledExecutorService f2613f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f2614g;

    /* renamed from: h  reason: collision with root package name */
    private int f2615h = 1;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Camera2CapturePipeline.java */
    /* loaded from: classes.dex */
    public static class a implements e {

        /* renamed from: a  reason: collision with root package name */
        private final v f2616a;

        /* renamed from: b  reason: collision with root package name */
        private final t.o f2617b;

        /* renamed from: c  reason: collision with root package name */
        private final int f2618c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f2619d = false;

        a(v vVar, int i10, t.o oVar) {
            this.f2616a = vVar;
            this.f2618c = i10;
            this.f2617b = oVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object f(c.a aVar) {
            this.f2616a.C().Y(aVar);
            this.f2617b.b();
            return "AePreCapture";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Boolean g(Void r02) {
            return Boolean.TRUE;
        }

        @Override // androidx.camera.camera2.internal.z0.e
        public com.google.common.util.concurrent.f<Boolean> a(TotalCaptureResult totalCaptureResult) {
            if (z0.e(this.f2618c, totalCaptureResult)) {
                androidx.camera.core.n1.a("Camera2CapturePipeline", "Trigger AE");
                this.f2619d = true;
                return z.d.a(androidx.concurrent.futures.c.a(new c.InterfaceC0040c() { // from class: androidx.camera.camera2.internal.x0
                    @Override // androidx.concurrent.futures.c.InterfaceC0040c
                    public final Object a(c.a aVar) {
                        Object f10;
                        f10 = z0.a.this.f(aVar);
                        return f10;
                    }
                })).d(new m.a() { // from class: androidx.camera.camera2.internal.y0
                    @Override // m.a
                    public final Object apply(Object obj) {
                        Boolean g10;
                        g10 = z0.a.g((Void) obj);
                        return g10;
                    }
                }, androidx.camera.core.impl.utils.executor.a.a());
            }
            return z.n.p(Boolean.FALSE);
        }

        @Override // androidx.camera.camera2.internal.z0.e
        public boolean b() {
            if (this.f2618c == 0) {
                return true;
            }
            return false;
        }

        @Override // androidx.camera.camera2.internal.z0.e
        public void c() {
            if (this.f2619d) {
                androidx.camera.core.n1.a("Camera2CapturePipeline", "cancel TriggerAePreCapture");
                this.f2616a.C().q(false, true);
                this.f2617b.a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Camera2CapturePipeline.java */
    /* loaded from: classes.dex */
    public static class b implements e {

        /* renamed from: a  reason: collision with root package name */
        private final v f2620a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f2621b = false;

        b(v vVar) {
            this.f2620a = vVar;
        }

        @Override // androidx.camera.camera2.internal.z0.e
        public com.google.common.util.concurrent.f<Boolean> a(TotalCaptureResult totalCaptureResult) {
            com.google.common.util.concurrent.f<Boolean> p10 = z.n.p(Boolean.TRUE);
            if (totalCaptureResult == null) {
                return p10;
            }
            Integer num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_MODE);
            if (num == null) {
                return p10;
            }
            int intValue = num.intValue();
            if (intValue == 1 || intValue == 2) {
                androidx.camera.core.n1.a("Camera2CapturePipeline", "TriggerAf? AF mode auto");
                Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
                if (num2 != null && num2.intValue() == 0) {
                    androidx.camera.core.n1.a("Camera2CapturePipeline", "Trigger AF");
                    this.f2621b = true;
                    this.f2620a.C().k0(null, false);
                }
            }
            return p10;
        }

        @Override // androidx.camera.camera2.internal.z0.e
        public boolean b() {
            return true;
        }

        @Override // androidx.camera.camera2.internal.z0.e
        public void c() {
            if (this.f2621b) {
                androidx.camera.core.n1.a("Camera2CapturePipeline", "cancel TriggerAF");
                this.f2620a.C().q(true, false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Camera2CapturePipeline.java */
    /* loaded from: classes.dex */
    public static class c implements x.k {

        /* renamed from: a  reason: collision with root package name */
        private final Executor f2622a;

        /* renamed from: b  reason: collision with root package name */
        private final d f2623b;

        /* renamed from: c  reason: collision with root package name */
        private int f2624c;

        c(d dVar, Executor executor, int i10) {
            this.f2623b = dVar;
            this.f2622a = executor;
            this.f2624c = i10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object e(c.a aVar) {
            this.f2623b.j();
            aVar.c(null);
            return "invokePostCaptureFuture";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Void f(TotalCaptureResult totalCaptureResult) {
            return null;
        }

        @Override // x.k
        public com.google.common.util.concurrent.f<Void> a() {
            androidx.camera.core.n1.a("Camera2CapturePipeline", "invokePreCapture");
            return z.d.a(this.f2623b.k(this.f2624c)).d(new m.a() { // from class: androidx.camera.camera2.internal.b1
                @Override // m.a
                public final Object apply(Object obj) {
                    Void f10;
                    f10 = z0.c.f((TotalCaptureResult) obj);
                    return f10;
                }
            }, this.f2622a);
        }

        @Override // x.k
        public com.google.common.util.concurrent.f<Void> b() {
            return androidx.concurrent.futures.c.a(new c.InterfaceC0040c() { // from class: androidx.camera.camera2.internal.a1
                @Override // androidx.concurrent.futures.c.InterfaceC0040c
                public final Object a(c.a aVar) {
                    Object e10;
                    e10 = z0.c.this.e(aVar);
                    return e10;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Camera2CapturePipeline.java */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: j  reason: collision with root package name */
        private static final long f2625j;

        /* renamed from: k  reason: collision with root package name */
        private static final long f2626k;

        /* renamed from: a  reason: collision with root package name */
        private final int f2627a;

        /* renamed from: b  reason: collision with root package name */
        private final Executor f2628b;

        /* renamed from: c  reason: collision with root package name */
        private final ScheduledExecutorService f2629c;

        /* renamed from: d  reason: collision with root package name */
        private final v f2630d;

        /* renamed from: e  reason: collision with root package name */
        private final t.o f2631e;

        /* renamed from: f  reason: collision with root package name */
        private final boolean f2632f;

        /* renamed from: g  reason: collision with root package name */
        private long f2633g = f2625j;

        /* renamed from: h  reason: collision with root package name */
        final List<e> f2634h = new ArrayList();

        /* renamed from: i  reason: collision with root package name */
        private final e f2635i = new a();

        /* compiled from: Camera2CapturePipeline.java */
        /* loaded from: classes.dex */
        class a implements e {
            a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ Boolean e(List list) {
                return Boolean.valueOf(list.contains(Boolean.TRUE));
            }

            @Override // androidx.camera.camera2.internal.z0.e
            public com.google.common.util.concurrent.f<Boolean> a(TotalCaptureResult totalCaptureResult) {
                ArrayList arrayList = new ArrayList();
                for (e eVar : d.this.f2634h) {
                    arrayList.add(eVar.a(totalCaptureResult));
                }
                return z.n.G(z.n.k(arrayList), new m.a() { // from class: androidx.camera.camera2.internal.i1
                    @Override // m.a
                    public final Object apply(Object obj) {
                        Boolean e10;
                        e10 = z0.d.a.e((List) obj);
                        return e10;
                    }
                }, androidx.camera.core.impl.utils.executor.a.a());
            }

            @Override // androidx.camera.camera2.internal.z0.e
            public boolean b() {
                for (e eVar : d.this.f2634h) {
                    if (eVar.b()) {
                        return true;
                    }
                }
                return false;
            }

            @Override // androidx.camera.camera2.internal.z0.e
            public void c() {
                for (e eVar : d.this.f2634h) {
                    eVar.c();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: Camera2CapturePipeline.java */
        /* loaded from: classes.dex */
        public class b extends androidx.camera.core.impl.m {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ c.a f2637a;

            b(c.a aVar) {
                this.f2637a = aVar;
            }

            @Override // androidx.camera.core.impl.m
            public void a(int i10) {
                this.f2637a.f(new ImageCaptureException(3, "Capture request is cancelled because camera is closed", null));
            }

            @Override // androidx.camera.core.impl.m
            public void b(int i10, androidx.camera.core.impl.o oVar) {
                this.f2637a.c(null);
            }

            @Override // androidx.camera.core.impl.m
            public void c(int i10, CameraCaptureFailure cameraCaptureFailure) {
                this.f2637a.f(new ImageCaptureException(2, "Capture request failed with reason " + cameraCaptureFailure.b(), null));
            }
        }

        static {
            TimeUnit timeUnit = TimeUnit.SECONDS;
            f2625j = timeUnit.toNanos(1L);
            f2626k = timeUnit.toNanos(5L);
        }

        d(int i10, Executor executor, ScheduledExecutorService scheduledExecutorService, v vVar, boolean z10, t.o oVar) {
            this.f2627a = i10;
            this.f2628b = executor;
            this.f2629c = scheduledExecutorService;
            this.f2630d = vVar;
            this.f2632f = z10;
            this.f2631e = oVar;
        }

        private void g(g0.a aVar) {
            a.C0657a c0657a = new a.C0657a();
            c0657a.f(CaptureRequest.CONTROL_AE_MODE, 3);
            aVar.e(c0657a.b());
        }

        private void h(g0.a aVar, androidx.camera.core.impl.g0 g0Var) {
            int i10;
            if (this.f2627a == 3 && !this.f2632f) {
                i10 = 4;
            } else if (g0Var.k() != -1 && g0Var.k() != 5) {
                i10 = -1;
            } else {
                i10 = 2;
            }
            if (i10 != -1) {
                aVar.u(i10);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ com.google.common.util.concurrent.f l(List list, int i10, TotalCaptureResult totalCaptureResult) {
            return r(list, i10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ com.google.common.util.concurrent.f m(int i10, TotalCaptureResult totalCaptureResult) {
            if (z0.e(i10, totalCaptureResult)) {
                q(f2626k);
            }
            return this.f2635i.a(totalCaptureResult);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ com.google.common.util.concurrent.f o(Boolean bool) {
            if (Boolean.TRUE.equals(bool)) {
                return z0.j(this.f2633g, this.f2629c, this.f2630d, new f.a() { // from class: androidx.camera.camera2.internal.f1
                    @Override // androidx.camera.camera2.internal.z0.f.a
                    public final boolean a(TotalCaptureResult totalCaptureResult) {
                        boolean d10;
                        d10 = z0.d(totalCaptureResult, false);
                        return d10;
                    }
                });
            }
            return z.n.p(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object p(g0.a aVar, c.a aVar2) {
            aVar.c(new b(aVar2));
            return "submitStillCapture";
        }

        private void q(long j10) {
            this.f2633g = j10;
        }

        void f(e eVar) {
            this.f2634h.add(eVar);
        }

        com.google.common.util.concurrent.f<List<Void>> i(final List<androidx.camera.core.impl.g0> list, final int i10) {
            z.d e10 = z.d.a(k(i10)).e(new z.a() { // from class: androidx.camera.camera2.internal.g1
                @Override // z.a
                public final com.google.common.util.concurrent.f apply(Object obj) {
                    com.google.common.util.concurrent.f l10;
                    l10 = z0.d.this.l(list, i10, (TotalCaptureResult) obj);
                    return l10;
                }
            }, this.f2628b);
            e10.addListener(new Runnable() { // from class: androidx.camera.camera2.internal.h1
                @Override // java.lang.Runnable
                public final void run() {
                    z0.d.this.j();
                }
            }, this.f2628b);
            return e10;
        }

        public void j() {
            this.f2635i.c();
        }

        public com.google.common.util.concurrent.f<TotalCaptureResult> k(final int i10) {
            com.google.common.util.concurrent.f<TotalCaptureResult> p10;
            com.google.common.util.concurrent.f<TotalCaptureResult> p11 = z.n.p(null);
            if (!this.f2634h.isEmpty()) {
                if (this.f2635i.b()) {
                    p10 = z0.k(this.f2630d, null);
                } else {
                    p10 = z.n.p(null);
                }
                return z.d.a(p10).e(new z.a() { // from class: androidx.camera.camera2.internal.d1
                    @Override // z.a
                    public final com.google.common.util.concurrent.f apply(Object obj) {
                        com.google.common.util.concurrent.f m10;
                        m10 = z0.d.this.m(i10, (TotalCaptureResult) obj);
                        return m10;
                    }
                }, this.f2628b).e(new z.a() { // from class: androidx.camera.camera2.internal.e1
                    @Override // z.a
                    public final com.google.common.util.concurrent.f apply(Object obj) {
                        com.google.common.util.concurrent.f o10;
                        o10 = z0.d.this.o((Boolean) obj);
                        return o10;
                    }
                }, this.f2628b);
            }
            return p11;
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0066  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0075  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0078 A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        com.google.common.util.concurrent.f<java.util.List<java.lang.Void>> r(java.util.List<androidx.camera.core.impl.g0> r7, int r8) {
            /*
                r6 = this;
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                java.util.Iterator r7 = r7.iterator()
            Le:
                boolean r2 = r7.hasNext()
                if (r2 == 0) goto L8c
                java.lang.Object r2 = r7.next()
                androidx.camera.core.impl.g0 r2 = (androidx.camera.core.impl.g0) r2
                androidx.camera.core.impl.g0$a r3 = androidx.camera.core.impl.g0.a.k(r2)
                int r4 = r2.k()
                r5 = 5
                if (r4 != r5) goto L63
                androidx.camera.camera2.internal.v r4 = r6.f2630d
                androidx.camera.camera2.internal.l5 r4 = r4.Q()
                boolean r4 = r4.g()
                if (r4 != 0) goto L63
                androidx.camera.camera2.internal.v r4 = r6.f2630d
                androidx.camera.camera2.internal.l5 r4 = r4.Q()
                boolean r4 = r4.b()
                if (r4 != 0) goto L63
                androidx.camera.camera2.internal.v r4 = r6.f2630d
                androidx.camera.camera2.internal.l5 r4 = r4.Q()
                androidx.camera.core.i1 r4 = r4.e()
                if (r4 == 0) goto L57
                androidx.camera.camera2.internal.v r5 = r6.f2630d
                androidx.camera.camera2.internal.l5 r5 = r5.Q()
                boolean r5 = r5.f(r4)
                if (r5 == 0) goto L57
                r5 = 1
                goto L58
            L57:
                r5 = 0
            L58:
                if (r5 == 0) goto L63
                androidx.camera.core.e1 r4 = r4.Q0()
                androidx.camera.core.impl.o r4 = androidx.camera.core.impl.p.a(r4)
                goto L64
            L63:
                r4 = 0
            L64:
                if (r4 == 0) goto L6a
                r3.o(r4)
                goto L6d
            L6a:
                r6.h(r3, r2)
            L6d:
                t.o r2 = r6.f2631e
                boolean r2 = r2.c(r8)
                if (r2 == 0) goto L78
                r6.g(r3)
            L78:
                androidx.camera.camera2.internal.c1 r2 = new androidx.camera.camera2.internal.c1
                r2.<init>()
                com.google.common.util.concurrent.f r2 = androidx.concurrent.futures.c.a(r2)
                r0.add(r2)
                androidx.camera.core.impl.g0 r2 = r3.h()
                r1.add(r2)
                goto Le
            L8c:
                androidx.camera.camera2.internal.v r7 = r6.f2630d
                r7.o0(r1)
                com.google.common.util.concurrent.f r7 = z.n.k(r0)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.internal.z0.d.r(java.util.List, int):com.google.common.util.concurrent.f");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Camera2CapturePipeline.java */
    /* loaded from: classes.dex */
    public interface e {
        com.google.common.util.concurrent.f<Boolean> a(TotalCaptureResult totalCaptureResult);

        boolean b();

        void c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Camera2CapturePipeline.java */
    /* loaded from: classes.dex */
    public static class f implements v.c {

        /* renamed from: a  reason: collision with root package name */
        private c.a<TotalCaptureResult> f2639a;

        /* renamed from: b  reason: collision with root package name */
        private final com.google.common.util.concurrent.f<TotalCaptureResult> f2640b = androidx.concurrent.futures.c.a(new c.InterfaceC0040c() { // from class: androidx.camera.camera2.internal.j1
            @Override // androidx.concurrent.futures.c.InterfaceC0040c
            public final Object a(c.a aVar) {
                Object d10;
                d10 = z0.f.this.d(aVar);
                return d10;
            }
        });

        /* renamed from: c  reason: collision with root package name */
        private final a f2641c;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: Camera2CapturePipeline.java */
        /* loaded from: classes.dex */
        public interface a {
            boolean a(TotalCaptureResult totalCaptureResult);
        }

        f(a aVar) {
            this.f2641c = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object d(c.a aVar) {
            this.f2639a = aVar;
            return "waitFor3AResult";
        }

        @Override // androidx.camera.camera2.internal.v.c
        public boolean a(TotalCaptureResult totalCaptureResult) {
            a aVar = this.f2641c;
            if (aVar != null && !aVar.a(totalCaptureResult)) {
                return false;
            }
            this.f2639a.c(totalCaptureResult);
            return true;
        }

        public com.google.common.util.concurrent.f<TotalCaptureResult> c() {
            return this.f2640b;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Camera2CapturePipeline.java */
    /* loaded from: classes.dex */
    public static class g implements e {

        /* renamed from: f  reason: collision with root package name */
        private static final long f2642f = TimeUnit.SECONDS.toNanos(2);

        /* renamed from: a  reason: collision with root package name */
        private final v f2643a;

        /* renamed from: b  reason: collision with root package name */
        private final Executor f2644b;

        /* renamed from: c  reason: collision with root package name */
        private final ScheduledExecutorService f2645c;

        /* renamed from: d  reason: collision with root package name */
        private final d1.i f2646d;

        /* renamed from: e  reason: collision with root package name */
        private final t.b0 f2647e;

        g(v vVar, Executor executor, ScheduledExecutorService scheduledExecutorService, t.b0 b0Var) {
            this.f2643a = vVar;
            this.f2644b = executor;
            this.f2645c = scheduledExecutorService;
            this.f2647e = b0Var;
            d1.i G = vVar.G();
            Objects.requireNonNull(G);
            this.f2646d = G;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ com.google.common.util.concurrent.f A(com.google.common.util.concurrent.f fVar, Object obj) {
            return z.n.A(TimeUnit.SECONDS.toMillis(3L), this.f2645c, null, true, fVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ com.google.common.util.concurrent.f B(Void r12) {
            return this.f2643a.C().i0();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void r(c.a aVar) {
            androidx.camera.core.n1.a("Camera2CapturePipeline", "ScreenFlashTask#preCapture: UI change applied");
            aVar.c(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Object s(AtomicReference atomicReference, final c.a aVar) {
            atomicReference.set(new d1.j() { // from class: androidx.camera.camera2.internal.l1
                @Override // androidx.camera.core.d1.j
                public final void a() {
                    z0.g.r(c.a.this);
                }
            });
            return "OnScreenFlashUiApplied";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ com.google.common.util.concurrent.f t(Void r52) {
            return z0.j(f2642f, this.f2645c, this.f2643a, new f.a() { // from class: androidx.camera.camera2.internal.o1
                @Override // androidx.camera.camera2.internal.z0.f.a
                public final boolean a(TotalCaptureResult totalCaptureResult) {
                    boolean d10;
                    d10 = z0.d(totalCaptureResult, false);
                    return d10;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Boolean u(TotalCaptureResult totalCaptureResult) {
            return Boolean.FALSE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void v(AtomicReference atomicReference, c.a aVar) {
            androidx.camera.core.n1.a("Camera2CapturePipeline", "ScreenFlashTask#preCapture: invoking applyScreenFlashUi");
            this.f2646d.a(System.currentTimeMillis() + TimeUnit.SECONDS.toMillis(3L), (d1.j) atomicReference.get());
            aVar.c(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object w(final AtomicReference atomicReference, final c.a aVar) {
            androidx.camera.core.impl.utils.executor.a.d().execute(new Runnable() { // from class: androidx.camera.camera2.internal.n1
                @Override // java.lang.Runnable
                public final void run() {
                    z0.g.this.v(atomicReference, aVar);
                }
            });
            return "OnScreenFlashStart";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ com.google.common.util.concurrent.f x(Void r22) {
            return this.f2643a.C().y(true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object y(c.a aVar) {
            if (!this.f2647e.a()) {
                aVar.c(null);
                return "EnableTorchInternal";
            }
            androidx.camera.core.n1.a("Camera2CapturePipeline", "ScreenFlashTask#preCapture: enable torch");
            this.f2643a.z(true);
            aVar.c(null);
            return "EnableTorchInternal";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ com.google.common.util.concurrent.f z(Void r12) {
            return androidx.concurrent.futures.c.a(new c.InterfaceC0040c() { // from class: androidx.camera.camera2.internal.m1
                @Override // androidx.concurrent.futures.c.InterfaceC0040c
                public final Object a(c.a aVar) {
                    Object y10;
                    y10 = z0.g.this.y(aVar);
                    return y10;
                }
            });
        }

        @Override // androidx.camera.camera2.internal.z0.e
        public com.google.common.util.concurrent.f<Boolean> a(TotalCaptureResult totalCaptureResult) {
            androidx.camera.core.n1.a("Camera2CapturePipeline", "ScreenFlashTask#preCapture");
            final AtomicReference atomicReference = new AtomicReference();
            final com.google.common.util.concurrent.f a10 = androidx.concurrent.futures.c.a(new c.InterfaceC0040c() { // from class: androidx.camera.camera2.internal.q1
                @Override // androidx.concurrent.futures.c.InterfaceC0040c
                public final Object a(c.a aVar) {
                    Object s10;
                    s10 = z0.g.s(atomicReference, aVar);
                    return s10;
                }
            });
            return z.d.a(androidx.concurrent.futures.c.a(new c.InterfaceC0040c() { // from class: androidx.camera.camera2.internal.r1
                @Override // androidx.concurrent.futures.c.InterfaceC0040c
                public final Object a(c.a aVar) {
                    Object w10;
                    w10 = z0.g.this.w(atomicReference, aVar);
                    return w10;
                }
            })).e(new z.a() { // from class: androidx.camera.camera2.internal.s1
                @Override // z.a
                public final com.google.common.util.concurrent.f apply(Object obj) {
                    com.google.common.util.concurrent.f x10;
                    x10 = z0.g.this.x((Void) obj);
                    return x10;
                }
            }, this.f2644b).e(new z.a() { // from class: androidx.camera.camera2.internal.t1
                @Override // z.a
                public final com.google.common.util.concurrent.f apply(Object obj) {
                    com.google.common.util.concurrent.f z10;
                    z10 = z0.g.this.z((Void) obj);
                    return z10;
                }
            }, this.f2644b).e(new z.a() { // from class: androidx.camera.camera2.internal.u1
                @Override // z.a
                public final com.google.common.util.concurrent.f apply(Object obj) {
                    com.google.common.util.concurrent.f A;
                    A = z0.g.this.A(a10, obj);
                    return A;
                }
            }, this.f2644b).e(new z.a() { // from class: androidx.camera.camera2.internal.v1
                @Override // z.a
                public final com.google.common.util.concurrent.f apply(Object obj) {
                    com.google.common.util.concurrent.f B;
                    B = z0.g.this.B((Void) obj);
                    return B;
                }
            }, this.f2644b).e(new z.a() { // from class: androidx.camera.camera2.internal.w1
                @Override // z.a
                public final com.google.common.util.concurrent.f apply(Object obj) {
                    com.google.common.util.concurrent.f t10;
                    t10 = z0.g.this.t((Void) obj);
                    return t10;
                }
            }, this.f2644b).d(new m.a() { // from class: androidx.camera.camera2.internal.x1
                @Override // m.a
                public final Object apply(Object obj) {
                    Boolean u10;
                    u10 = z0.g.u((TotalCaptureResult) obj);
                    return u10;
                }
            }, androidx.camera.core.impl.utils.executor.a.a());
        }

        @Override // androidx.camera.camera2.internal.z0.e
        public boolean b() {
            return false;
        }

        @Override // androidx.camera.camera2.internal.z0.e
        public void c() {
            androidx.camera.core.n1.a("Camera2CapturePipeline", "ScreenFlashTask#postCapture");
            if (this.f2647e.a()) {
                this.f2643a.z(false);
            }
            this.f2643a.C().y(false).addListener(new Runnable() { // from class: androidx.camera.camera2.internal.k1
                @Override // java.lang.Runnable
                public final void run() {
                    Log.d("Camera2CapturePipeline", "enableExternalFlashAeMode disabled");
                }
            }, this.f2644b);
            this.f2643a.C().q(false, true);
            ScheduledExecutorService d10 = androidx.camera.core.impl.utils.executor.a.d();
            final d1.i iVar = this.f2646d;
            Objects.requireNonNull(iVar);
            d10.execute(new Runnable() { // from class: androidx.camera.camera2.internal.p1
                @Override // java.lang.Runnable
                public final void run() {
                    d1.i.this.clear();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Camera2CapturePipeline.java */
    /* loaded from: classes.dex */
    public static class h implements e {

        /* renamed from: g  reason: collision with root package name */
        private static final long f2648g = TimeUnit.SECONDS.toNanos(2);

        /* renamed from: a  reason: collision with root package name */
        private final v f2649a;

        /* renamed from: b  reason: collision with root package name */
        private final int f2650b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f2651c = false;

        /* renamed from: d  reason: collision with root package name */
        private final Executor f2652d;

        /* renamed from: e  reason: collision with root package name */
        private final ScheduledExecutorService f2653e;

        /* renamed from: f  reason: collision with root package name */
        private final boolean f2654f;

        h(v vVar, int i10, Executor executor, ScheduledExecutorService scheduledExecutorService, boolean z10) {
            this.f2649a = vVar;
            this.f2650b = i10;
            this.f2652d = executor;
            this.f2653e = scheduledExecutorService;
            this.f2654f = z10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Object i(c.a aVar) {
            this.f2649a.N().g(aVar, true);
            return "TorchOn";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ com.google.common.util.concurrent.f j(Void r12) {
            if (this.f2654f) {
                return this.f2649a.C().i0();
            }
            return z.n.p(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ com.google.common.util.concurrent.f l(Void r52) {
            return z0.j(f2648g, this.f2653e, this.f2649a, new f.a() { // from class: androidx.camera.camera2.internal.c2
                @Override // androidx.camera.camera2.internal.z0.f.a
                public final boolean a(TotalCaptureResult totalCaptureResult) {
                    boolean d10;
                    d10 = z0.d(totalCaptureResult, true);
                    return d10;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Boolean m(TotalCaptureResult totalCaptureResult) {
            return Boolean.FALSE;
        }

        @Override // androidx.camera.camera2.internal.z0.e
        public com.google.common.util.concurrent.f<Boolean> a(TotalCaptureResult totalCaptureResult) {
            boolean e10 = z0.e(this.f2650b, totalCaptureResult);
            androidx.camera.core.n1.a("Camera2CapturePipeline", "TorchTask#preCapture: isFlashRequired = " + e10);
            if (z0.e(this.f2650b, totalCaptureResult)) {
                if (this.f2649a.W()) {
                    androidx.camera.core.n1.a("Camera2CapturePipeline", "Torch already on, not turn on");
                } else {
                    androidx.camera.core.n1.a("Camera2CapturePipeline", "Turn on torch");
                    this.f2651c = true;
                    return z.d.a(androidx.concurrent.futures.c.a(new c.InterfaceC0040c() { // from class: androidx.camera.camera2.internal.y1
                        @Override // androidx.concurrent.futures.c.InterfaceC0040c
                        public final Object a(c.a aVar) {
                            Object i10;
                            i10 = z0.h.this.i(aVar);
                            return i10;
                        }
                    })).e(new z.a() { // from class: androidx.camera.camera2.internal.z1
                        @Override // z.a
                        public final com.google.common.util.concurrent.f apply(Object obj) {
                            com.google.common.util.concurrent.f j10;
                            j10 = z0.h.this.j((Void) obj);
                            return j10;
                        }
                    }, this.f2652d).e(new z.a() { // from class: androidx.camera.camera2.internal.a2
                        @Override // z.a
                        public final com.google.common.util.concurrent.f apply(Object obj) {
                            com.google.common.util.concurrent.f l10;
                            l10 = z0.h.this.l((Void) obj);
                            return l10;
                        }
                    }, this.f2652d).d(new m.a() { // from class: androidx.camera.camera2.internal.b2
                        @Override // m.a
                        public final Object apply(Object obj) {
                            Boolean m10;
                            m10 = z0.h.m((TotalCaptureResult) obj);
                            return m10;
                        }
                    }, androidx.camera.core.impl.utils.executor.a.a());
                }
            }
            return z.n.p(Boolean.FALSE);
        }

        @Override // androidx.camera.camera2.internal.z0.e
        public boolean b() {
            if (this.f2650b == 0) {
                return true;
            }
            return false;
        }

        @Override // androidx.camera.camera2.internal.z0.e
        public void c() {
            if (this.f2651c) {
                this.f2649a.N().g(null, false);
                androidx.camera.core.n1.a("Camera2CapturePipeline", "Turning off torch");
                if (this.f2654f) {
                    this.f2649a.C().q(false, true);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public z0(v vVar, q.c0 c0Var, androidx.camera.core.impl.v1 v1Var, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        boolean z10 = true;
        this.f2608a = vVar;
        Integer num = (Integer) c0Var.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        this.f2614g = (num == null || num.intValue() != 2) ? false : false;
        this.f2612e = executor;
        this.f2613f = scheduledExecutorService;
        this.f2611d = v1Var;
        this.f2609b = new t.c0(v1Var);
        this.f2610c = t.g.a(new w0(c0Var));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean d(TotalCaptureResult totalCaptureResult, boolean z10) {
        if (totalCaptureResult == null) {
            return false;
        }
        return androidx.camera.core.impl.i0.a(new androidx.camera.camera2.internal.h(totalCaptureResult), z10);
    }

    static boolean e(int i10, TotalCaptureResult totalCaptureResult) {
        Integer num;
        androidx.camera.core.n1.a("Camera2CapturePipeline", "isFlashRequired: flashMode = " + i10);
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 == 2) {
                    return false;
                }
                if (i10 != 3) {
                    throw new AssertionError(i10);
                }
            }
            return true;
        }
        if (totalCaptureResult != null) {
            num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_STATE);
        } else {
            num = null;
        }
        androidx.camera.core.n1.a("Camera2CapturePipeline", "isFlashRequired: aeState = " + num);
        if (num == null || num.intValue() != 4) {
            return false;
        }
        return true;
    }

    private boolean f(int i10) {
        if (this.f2609b.a() || this.f2615h == 3 || i10 == 1) {
            return true;
        }
        return false;
    }

    static com.google.common.util.concurrent.f<TotalCaptureResult> j(long j10, ScheduledExecutorService scheduledExecutorService, v vVar, f.a aVar) {
        return z.n.A(TimeUnit.NANOSECONDS.toMillis(j10), scheduledExecutorService, null, true, k(vVar, aVar));
    }

    static com.google.common.util.concurrent.f<TotalCaptureResult> k(final v vVar, f.a aVar) {
        final f fVar = new f(aVar);
        vVar.w(fVar);
        com.google.common.util.concurrent.f<TotalCaptureResult> c10 = fVar.c();
        c10.addListener(new Runnable() { // from class: androidx.camera.camera2.internal.v0
            @Override // java.lang.Runnable
            public final void run() {
                v.this.h0(fVar);
            }
        }, vVar.f2521c);
        return c10;
    }

    d b(int i10, int i11, int i12) {
        boolean z10;
        t.o oVar = new t.o(this.f2611d);
        d dVar = new d(this.f2615h, this.f2612e, this.f2613f, this.f2608a, this.f2614g, oVar);
        if (i10 == 0) {
            dVar.f(new b(this.f2608a));
        }
        if (i11 == 3) {
            dVar.f(new g(this.f2608a, this.f2612e, this.f2613f, new t.b0(this.f2611d)));
        } else if (this.f2610c) {
            if (f(i12)) {
                if (!this.f2609b.a() && !this.f2608a.T()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                dVar.f(new h(this.f2608a, i11, this.f2612e, this.f2613f, z10));
            } else {
                dVar.f(new a(this.f2608a, i11, oVar));
            }
        }
        androidx.camera.core.n1.a("Camera2CapturePipeline", "createPipeline: captureMode = " + i10 + ", flashMode = " + i11 + ", flashType = " + i12 + ", pipeline tasks = " + dVar.f2634h);
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public x.k c(int i10, int i11, int i12) {
        return new c(b(i10, i11, i12), this.f2612e, i11);
    }

    public void h(int i10) {
        this.f2615h = i10;
    }

    public com.google.common.util.concurrent.f<List<Void>> i(List<androidx.camera.core.impl.g0> list, int i10, int i11, int i12) {
        return z.n.B(b(i10, i11, i12).i(list, i11));
    }
}
