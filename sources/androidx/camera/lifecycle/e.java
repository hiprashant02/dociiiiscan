package androidx.camera.lifecycle;

import android.content.Context;
import androidx.camera.core.CameraX;
import androidx.camera.core.UseCase;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.q;
import androidx.camera.core.impl.q0;
import androidx.camera.core.impl.w;
import androidx.camera.core.impl.z1;
import androidx.camera.core.internal.CameraUseCaseAdapter;
import androidx.camera.core.m1;
import androidx.camera.core.o;
import androidx.camera.core.t;
import androidx.camera.core.u;
import androidx.camera.core.u2;
import androidx.camera.core.y;
import androidx.camera.lifecycle.e;
import androidx.concurrent.futures.c;
import androidx.core.util.i;
import com.google.common.util.concurrent.f;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jk.l;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.j0;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
import xj.e0;
import z.n;
/* compiled from: ProcessCameraProvider.kt */
/* loaded from: classes.dex */
public final class e implements t {

    /* renamed from: i  reason: collision with root package name */
    public static final a f3465i = new a(null);

    /* renamed from: j  reason: collision with root package name */
    private static final e f3466j = new e();

    /* renamed from: a  reason: collision with root package name */
    private final Object f3467a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private y.b f3468b;

    /* renamed from: c  reason: collision with root package name */
    private f<CameraX> f3469c;

    /* renamed from: d  reason: collision with root package name */
    private f<Void> f3470d;

    /* renamed from: e  reason: collision with root package name */
    private final LifecycleCameraRepository f3471e;

    /* renamed from: f  reason: collision with root package name */
    private CameraX f3472f;

    /* renamed from: g  reason: collision with root package name */
    private Context f3473g;

    /* renamed from: h  reason: collision with root package name */
    private final Map<CameraUseCaseAdapter.a, z1> f3474h;

    /* compiled from: ProcessCameraProvider.kt */
    /* loaded from: classes.dex */
    public static final class a {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: ProcessCameraProvider.kt */
        /* renamed from: androidx.camera.lifecycle.e$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0035a extends s implements l<CameraX, e> {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ Context f3475e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0035a(Context context) {
                super(1);
                this.f3475e = context;
            }

            @Override // jk.l
            /* renamed from: a */
            public final e invoke(CameraX cameraX) {
                e eVar = e.f3466j;
                r.f(cameraX, "cameraX");
                eVar.y(cameraX);
                e eVar2 = e.f3466j;
                Context a10 = y.f.a(this.f3475e);
                r.f(a10, "getApplicationContext(context)");
                eVar2.z(a10);
                return e.f3466j;
            }
        }

        private a() {
        }

        public /* synthetic */ a(j jVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final e c(l tmp0, Object obj) {
            r.g(tmp0, "$tmp0");
            return (e) tmp0.invoke(obj);
        }

        public final f<e> b(Context context) {
            r.g(context, "context");
            i.g(context);
            f t10 = e.f3466j.t(context);
            final C0035a c0035a = new C0035a(context);
            f<e> G = n.G(t10, new m.a() { // from class: androidx.camera.lifecycle.d
                @Override // m.a
                public final Object apply(Object obj) {
                    e c10;
                    c10 = e.a.c(l.this, obj);
                    return c10;
                }
            }, androidx.camera.core.impl.utils.executor.a.a());
            r.f(G, "context: Context): Liste…tExecutor()\n            )");
            return G;
        }
    }

    /* compiled from: ProcessCameraProvider.kt */
    /* loaded from: classes.dex */
    public static final class b implements z.c<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c.a<CameraX> f3476a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ CameraX f3477b;

        b(c.a<CameraX> aVar, CameraX cameraX) {
            this.f3476a = aVar;
            this.f3477b = cameraX;
        }

        @Override // z.c
        public void a(Throwable t10) {
            r.g(t10, "t");
            this.f3476a.f(t10);
        }

        @Override // z.c
        /* renamed from: b */
        public void onSuccess(Void r22) {
            this.f3476a.c(this.f3477b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProcessCameraProvider.kt */
    /* loaded from: classes.dex */
    public static final class c extends s implements l<Void, f<Void>> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ CameraX f3478e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(CameraX cameraX) {
            super(1);
            this.f3478e = cameraX;
        }

        @Override // jk.l
        /* renamed from: a */
        public final f<Void> invoke(Void r12) {
            return this.f3478e.i();
        }
    }

    private e() {
        f<Void> p10 = n.p(null);
        r.f(p10, "immediateFuture<Void>(null)");
        this.f3470d = p10;
        this.f3471e = new LifecycleCameraRepository();
        this.f3474h = new HashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final q p(u uVar, androidx.camera.core.s sVar) {
        Iterator<androidx.camera.core.r> it2 = uVar.c().iterator();
        q qVar = null;
        while (it2.hasNext()) {
            androidx.camera.core.r next = it2.next();
            r.f(next, "cameraSelector.cameraFilterSet");
            androidx.camera.core.r rVar = next;
            if (!r.b(rVar.getIdentifier(), androidx.camera.core.r.f3302a)) {
                androidx.camera.core.impl.s a10 = q0.a(rVar.getIdentifier());
                Context context = this.f3473g;
                r.d(context);
                q a11 = a10.a(sVar, context);
                if (a11 == null) {
                    continue;
                } else if (qVar == null) {
                    qVar = a11;
                } else {
                    throw new IllegalArgumentException("Cannot apply multiple extended camera configs at the same time.");
                }
            }
        }
        if (qVar == null) {
            return androidx.camera.core.impl.t.a();
        }
        return qVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int r() {
        CameraX cameraX = this.f3472f;
        if (cameraX == null) {
            return 0;
        }
        r.d(cameraX);
        return cameraX.e().d().c();
    }

    public static final f<e> s(Context context) {
        return f3465i.b(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final f<CameraX> t(Context context) {
        synchronized (this.f3467a) {
            f<CameraX> fVar = this.f3469c;
            if (fVar != null) {
                r.e(fVar, "null cannot be cast to non-null type com.google.common.util.concurrent.ListenableFuture<androidx.camera.core.CameraX>");
                return fVar;
            }
            final CameraX cameraX = new CameraX(context, this.f3468b);
            f<CameraX> a10 = androidx.concurrent.futures.c.a(new c.InterfaceC0040c() { // from class: androidx.camera.lifecycle.b
                @Override // androidx.concurrent.futures.c.InterfaceC0040c
                public final Object a(c.a aVar) {
                    Object u10;
                    u10 = e.u(e.this, cameraX, aVar);
                    return u10;
                }
            });
            this.f3469c = a10;
            r.e(a10, "null cannot be cast to non-null type com.google.common.util.concurrent.ListenableFuture<androidx.camera.core.CameraX>");
            return a10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object u(e this$0, CameraX cameraX, c.a completer) {
        r.g(this$0, "this$0");
        r.g(cameraX, "$cameraX");
        r.g(completer, "completer");
        synchronized (this$0.f3467a) {
            z.d a10 = z.d.a(this$0.f3470d);
            final c cVar = new c(cameraX);
            z.d e10 = a10.e(new z.a() { // from class: androidx.camera.lifecycle.c
                @Override // z.a
                public final f apply(Object obj) {
                    f v10;
                    v10 = e.v(l.this, obj);
                    return v10;
                }
            }, androidx.camera.core.impl.utils.executor.a.a());
            r.f(e10, "cameraX = CameraX(contex…                        )");
            n.j(e10, new b(completer, cameraX), androidx.camera.core.impl.utils.executor.a.a());
            e0 e0Var = e0.f54843a;
        }
        return "ProcessCameraProvider-initializeCameraX";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f v(l tmp0, Object obj) {
        r.g(tmp0, "$tmp0");
        return (f) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x(int i10) {
        CameraX cameraX = this.f3472f;
        if (cameraX == null) {
            return;
        }
        r.d(cameraX);
        cameraX.e().d().d(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y(CameraX cameraX) {
        this.f3472f = cameraX;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z(Context context) {
        this.f3473g = context;
    }

    public void A() {
        y1.a.a("CX:unbindAll");
        try {
            y.l.a();
            x(0);
            this.f3471e.k();
            e0 e0Var = e0.f54843a;
        } finally {
            y1.a.b();
        }
    }

    public final androidx.camera.core.n n(androidx.lifecycle.l lifecycleOwner, u cameraSelector, UseCase... useCases) {
        List<? extends o> j10;
        r.g(lifecycleOwner, "lifecycleOwner");
        r.g(cameraSelector, "cameraSelector");
        r.g(useCases, "useCases");
        y1.a.a("CX:bindToLifecycle");
        try {
            if (r() != 2) {
                x(1);
                m1 DEFAULT = m1.f3205f;
                r.f(DEFAULT, "DEFAULT");
                r.f(DEFAULT, "DEFAULT");
                j10 = yj.r.j();
                return o(lifecycleOwner, cameraSelector, null, DEFAULT, DEFAULT, null, j10, (UseCase[]) Arrays.copyOf(useCases, useCases.length));
            }
            throw new UnsupportedOperationException("bindToLifecycle for single camera is not supported in concurrent camera mode, call unbindAll() first");
        } finally {
            y1.a.b();
        }
    }

    public final androidx.camera.core.n o(androidx.lifecycle.l lifecycleOwner, u primaryCameraSelector, u uVar, m1 primaryLayoutSettings, m1 secondaryLayoutSettings, u2 u2Var, List<? extends o> effects, UseCase... useCases) {
        CameraInternal cameraInternal;
        z1 z1Var;
        List<UseCase> v10;
        List m10;
        r.g(lifecycleOwner, "lifecycleOwner");
        r.g(primaryCameraSelector, "primaryCameraSelector");
        r.g(primaryLayoutSettings, "primaryLayoutSettings");
        r.g(secondaryLayoutSettings, "secondaryLayoutSettings");
        r.g(effects, "effects");
        r.g(useCases, "useCases");
        y1.a.a("CX:bindToLifecycle-internal");
        try {
            y.l.a();
            CameraX cameraX = this.f3472f;
            r.d(cameraX);
            CameraInternal e10 = primaryCameraSelector.e(cameraX.f().a());
            r.f(e10, "primaryCameraSelector.se…cameraRepository.cameras)");
            boolean z10 = true;
            e10.p(true);
            androidx.camera.core.s q10 = q(primaryCameraSelector);
            r.e(q10, "null cannot be cast to non-null type androidx.camera.core.impl.RestrictedCameraInfo");
            z1 z1Var2 = (z1) q10;
            boolean z11 = false;
            if (uVar != null) {
                CameraX cameraX2 = this.f3472f;
                r.d(cameraX2);
                CameraInternal e11 = uVar.e(cameraX2.f().a());
                e11.p(false);
                androidx.camera.core.s q11 = q(uVar);
                r.e(q11, "null cannot be cast to non-null type androidx.camera.core.impl.RestrictedCameraInfo");
                z1Var = (z1) q11;
                cameraInternal = e11;
            } else {
                cameraInternal = null;
                z1Var = null;
            }
            LifecycleCamera c10 = this.f3471e.c(lifecycleOwner, CameraUseCaseAdapter.B(z1Var2, z1Var));
            Collection<LifecycleCamera> e12 = this.f3471e.e();
            v10 = yj.n.v(useCases);
            for (UseCase useCase : v10) {
                for (LifecycleCamera lifecycleCameras : e12) {
                    r.f(lifecycleCameras, "lifecycleCameras");
                    LifecycleCamera lifecycleCamera = lifecycleCameras;
                    if (lifecycleCamera.u(useCase) && !r.b(lifecycleCamera, c10)) {
                        j0 j0Var = j0.f48060a;
                        String format = String.format("Use case %s already bound to a different lifecycle.", Arrays.copyOf(new Object[]{useCase}, 1));
                        r.f(format, "format(format, *args)");
                        throw new IllegalStateException(format);
                    }
                    z11 = false;
                    z10 = true;
                }
            }
            boolean z12 = z11;
            if (c10 == null) {
                LifecycleCameraRepository lifecycleCameraRepository = this.f3471e;
                CameraX cameraX3 = this.f3472f;
                r.d(cameraX3);
                w.a d10 = cameraX3.e().d();
                CameraX cameraX4 = this.f3472f;
                r.d(cameraX4);
                androidx.camera.core.impl.u d11 = cameraX4.d();
                CameraX cameraX5 = this.f3472f;
                r.d(cameraX5);
                c10 = lifecycleCameraRepository.b(lifecycleOwner, new CameraUseCaseAdapter(e10, cameraInternal, z1Var2, z1Var, primaryLayoutSettings, secondaryLayoutSettings, d10, d11, cameraX5.h()));
            }
            if (useCases.length != 0) {
                z10 = z12;
            }
            if (!z10) {
                LifecycleCameraRepository lifecycleCameraRepository2 = this.f3471e;
                r.d(c10);
                m10 = yj.r.m(Arrays.copyOf(useCases, useCases.length));
                List list = m10;
                CameraX cameraX6 = this.f3472f;
                r.d(cameraX6);
                lifecycleCameraRepository2.a(c10, u2Var, effects, list, cameraX6.e().d());
            } else {
                r.d(c10);
            }
            return c10;
        } finally {
            y1.a.b();
        }
    }

    public androidx.camera.core.s q(u cameraSelector) {
        Object obj;
        r.g(cameraSelector, "cameraSelector");
        y1.a.a("CX:getCameraInfo");
        try {
            CameraX cameraX = this.f3472f;
            r.d(cameraX);
            w j10 = cameraSelector.e(cameraX.f().a()).j();
            r.f(j10, "cameraSelector.select(mC…meras).cameraInfoInternal");
            q p10 = p(cameraSelector, j10);
            CameraUseCaseAdapter.a a10 = CameraUseCaseAdapter.a.a(j10.b(), p10.R());
            r.f(a10, "create(\n                …ilityId\n                )");
            synchronized (this.f3467a) {
                obj = this.f3474h.get(a10);
                if (obj == null) {
                    obj = new z1(j10, p10);
                    this.f3474h.put(a10, obj);
                }
                e0 e0Var = e0.f54843a;
            }
            return (z1) obj;
        } finally {
            y1.a.b();
        }
    }

    public boolean w(u cameraSelector) {
        boolean z10;
        r.g(cameraSelector, "cameraSelector");
        y1.a.a("CX:hasCamera");
        try {
            CameraX cameraX = this.f3472f;
            r.d(cameraX);
            cameraSelector.e(cameraX.f().a());
            z10 = true;
        } catch (IllegalArgumentException unused) {
            z10 = false;
        } catch (Throwable th2) {
            y1.a.b();
            throw th2;
        }
        y1.a.b();
        return z10;
    }
}
