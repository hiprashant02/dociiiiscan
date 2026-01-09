package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.p2;
import androidx.camera.core.impl.x0;
import androidx.camera.core.z1;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import f0.v0;
import i0.c;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
/* compiled from: Preview.java */
/* loaded from: classes.dex */
public final class z1 extends UseCase {

    /* renamed from: y  reason: collision with root package name */
    public static final b f3407y = new b();

    /* renamed from: z  reason: collision with root package name */
    private static final Executor f3408z = androidx.camera.core.impl.utils.executor.a.d();

    /* renamed from: q  reason: collision with root package name */
    private c f3409q;

    /* renamed from: r  reason: collision with root package name */
    private Executor f3410r;

    /* renamed from: s  reason: collision with root package name */
    SessionConfig.b f3411s;

    /* renamed from: t  reason: collision with root package name */
    private DeferrableSurface f3412t;

    /* renamed from: u  reason: collision with root package name */
    private f0.n0 f3413u;

    /* renamed from: v  reason: collision with root package name */
    t2 f3414v;

    /* renamed from: w  reason: collision with root package name */
    private f0.v0 f3415w;

    /* renamed from: x  reason: collision with root package name */
    private SessionConfig.c f3416x;

    /* compiled from: Preview.java */
    /* loaded from: classes.dex */
    public static final class a implements p2.a<z1, androidx.camera.core.impl.p1, a>, x0.a<a> {

        /* renamed from: a  reason: collision with root package name */
        private final androidx.camera.core.impl.h1 f3417a;

        public a() {
            this(androidx.camera.core.impl.h1.c0());
        }

        static a f(Config config) {
            return new a(androidx.camera.core.impl.h1.d0(config));
        }

        @Override // androidx.camera.core.c0
        public androidx.camera.core.impl.g1 a() {
            return this.f3417a;
        }

        public z1 e() {
            androidx.camera.core.impl.p1 d10 = d();
            androidx.camera.core.impl.x0.w(d10);
            return new z1(d10);
        }

        @Override // androidx.camera.core.impl.p2.a
        /* renamed from: g */
        public androidx.camera.core.impl.p1 d() {
            return new androidx.camera.core.impl.p1(androidx.camera.core.impl.m1.a0(this.f3417a));
        }

        public a h(UseCaseConfigFactory.CaptureType captureType) {
            a().r(androidx.camera.core.impl.p2.F, captureType);
            return this;
        }

        public a i(b0 b0Var) {
            a().r(androidx.camera.core.impl.w0.f3123m, b0Var);
            return this;
        }

        public a j(i0.c cVar) {
            a().r(androidx.camera.core.impl.x0.f3132v, cVar);
            return this;
        }

        public a k(int i10) {
            a().r(androidx.camera.core.impl.p2.B, Integer.valueOf(i10));
            return this;
        }

        @Deprecated
        public a l(int i10) {
            if (i10 == -1) {
                i10 = 0;
            }
            a().r(androidx.camera.core.impl.x0.f3124n, Integer.valueOf(i10));
            return this;
        }

        public a m(Class<z1> cls) {
            a().r(a0.k.f35c, cls);
            if (a().g(a0.k.f34b, null) == null) {
                n(cls.getCanonicalName() + CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR + UUID.randomUUID());
            }
            return this;
        }

        public a n(String str) {
            a().r(a0.k.f34b, str);
            return this;
        }

        @Override // androidx.camera.core.impl.x0.a
        @Deprecated
        /* renamed from: o */
        public a c(Size size) {
            a().r(androidx.camera.core.impl.x0.f3128r, size);
            return this;
        }

        @Override // androidx.camera.core.impl.x0.a
        /* renamed from: p */
        public a b(int i10) {
            a().r(androidx.camera.core.impl.x0.f3125o, Integer.valueOf(i10));
            a().r(androidx.camera.core.impl.x0.f3126p, Integer.valueOf(i10));
            return this;
        }

        private a(androidx.camera.core.impl.h1 h1Var) {
            this.f3417a = h1Var;
            Class cls = (Class) h1Var.g(a0.k.f35c, null);
            if (cls != null && !cls.equals(z1.class)) {
                throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
            }
            h(UseCaseConfigFactory.CaptureType.PREVIEW);
            m(z1.class);
            Config.a<Integer> aVar = androidx.camera.core.impl.x0.f3127q;
            if (((Integer) h1Var.g(aVar, -1)).intValue() == -1) {
                h1Var.r(aVar, 2);
            }
        }
    }

    /* compiled from: Preview.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private static final i0.c f3418a;

        /* renamed from: b  reason: collision with root package name */
        private static final androidx.camera.core.impl.p1 f3419b;

        /* renamed from: c  reason: collision with root package name */
        private static final b0 f3420c;

        static {
            i0.c a10 = new c.a().d(i0.a.f44721c).f(i0.d.f44733c).a();
            f3418a = a10;
            b0 b0Var = b0.f2714c;
            f3420c = b0Var;
            f3419b = new a().k(2).l(0).j(a10).i(b0Var).d();
        }

        public androidx.camera.core.impl.p1 a() {
            return f3419b;
        }
    }

    /* compiled from: Preview.java */
    /* loaded from: classes.dex */
    public interface c {
        void a(t2 t2Var);
    }

    z1(androidx.camera.core.impl.p1 p1Var) {
        super(p1Var);
        this.f3410r = f3408z;
    }

    private void d0(SessionConfig.b bVar, androidx.camera.core.impl.f2 f2Var) {
        if (this.f3409q != null) {
            bVar.m(this.f3412t, f2Var.b(), p(), n());
        }
        SessionConfig.c cVar = this.f3416x;
        if (cVar != null) {
            cVar.b();
        }
        SessionConfig.c cVar2 = new SessionConfig.c(new SessionConfig.d() { // from class: androidx.camera.core.y1
            @Override // androidx.camera.core.impl.SessionConfig.d
            public final void a(SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
                z1.this.i0(sessionConfig, sessionError);
            }
        });
        this.f3416x = cVar2;
        bVar.r(cVar2);
    }

    private void e0() {
        SessionConfig.c cVar = this.f3416x;
        if (cVar != null) {
            cVar.b();
            this.f3416x = null;
        }
        DeferrableSurface deferrableSurface = this.f3412t;
        if (deferrableSurface != null) {
            deferrableSurface.d();
            this.f3412t = null;
        }
        f0.v0 v0Var = this.f3415w;
        if (v0Var != null) {
            v0Var.i();
            this.f3415w = null;
        }
        f0.n0 n0Var = this.f3413u;
        if (n0Var != null) {
            n0Var.i();
            this.f3413u = null;
        }
        this.f3414v = null;
    }

    private SessionConfig.b f0(androidx.camera.core.impl.p1 p1Var, androidx.camera.core.impl.f2 f2Var) {
        boolean z10;
        y.l.a();
        CameraInternal g10 = g();
        Objects.requireNonNull(g10);
        final CameraInternal cameraInternal = g10;
        e0();
        if (this.f3413u == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        androidx.core.util.i.i(z10);
        Matrix w10 = w();
        boolean o10 = cameraInternal.o();
        Rect g02 = g0(f2Var.e());
        Objects.requireNonNull(g02);
        this.f3413u = new f0.n0(1, 34, f2Var, w10, o10, g02, r(cameraInternal, D(cameraInternal)), d(), q0(cameraInternal));
        o l10 = l();
        if (l10 != null) {
            this.f3415w = new f0.v0(cameraInternal, l10.a());
            this.f3413u.e(new Runnable() { // from class: androidx.camera.core.v1
                @Override // java.lang.Runnable
                public final void run() {
                    z1.this.H();
                }
            });
            h0.e j10 = h0.e.j(this.f3413u);
            f0.n0 n0Var = this.f3415w.m(v0.b.c(this.f3413u, Collections.singletonList(j10))).get(j10);
            Objects.requireNonNull(n0Var);
            n0Var.e(new Runnable() { // from class: androidx.camera.core.w1
                @Override // java.lang.Runnable
                public final void run() {
                    z1.this.j0(cameraInternal);
                }
            });
            this.f3414v = n0Var.k(cameraInternal);
            this.f3412t = this.f3413u.o();
        } else {
            this.f3413u.e(new Runnable() { // from class: androidx.camera.core.v1
                @Override // java.lang.Runnable
                public final void run() {
                    z1.this.H();
                }
            });
            t2 k10 = this.f3413u.k(cameraInternal);
            this.f3414v = k10;
            this.f3412t = k10.m();
        }
        if (this.f3409q != null) {
            m0();
        }
        SessionConfig.b p10 = SessionConfig.b.p(p1Var, f2Var.e());
        p10.s(f2Var.c());
        p10.w(p1Var.D());
        if (f2Var.d() != null) {
            p10.g(f2Var.d());
        }
        d0(p10, f2Var);
        return p10;
    }

    private Rect g0(Size size) {
        if (B() != null) {
            return B();
        }
        if (size != null) {
            return new Rect(0, 0, size.getWidth(), size.getHeight());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i0(SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
        if (g() == null) {
            return;
        }
        r0((androidx.camera.core.impl.p1) j(), e());
        H();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j0(CameraInternal cameraInternal) {
        l0(this.f3413u, cameraInternal);
    }

    private void l0(f0.n0 n0Var, CameraInternal cameraInternal) {
        y.l.a();
        if (cameraInternal == g()) {
            n0Var.v();
        }
    }

    private void m0() {
        n0();
        final c cVar = (c) androidx.core.util.i.g(this.f3409q);
        final t2 t2Var = (t2) androidx.core.util.i.g(this.f3414v);
        this.f3410r.execute(new Runnable() { // from class: androidx.camera.core.x1
            @Override // java.lang.Runnable
            public final void run() {
                z1.c.this.a(t2Var);
            }
        });
    }

    private void n0() {
        CameraInternal g10 = g();
        f0.n0 n0Var = this.f3413u;
        if (g10 != null && n0Var != null) {
            n0Var.D(r(g10, D(g10)), d());
        }
    }

    private boolean q0(CameraInternal cameraInternal) {
        if (cameraInternal.o() && D(cameraInternal)) {
            return true;
        }
        return false;
    }

    private void r0(androidx.camera.core.impl.p1 p1Var, androidx.camera.core.impl.f2 f2Var) {
        List<SessionConfig> a10;
        SessionConfig.b f02 = f0(p1Var, f2Var);
        this.f3411s = f02;
        a10 = i0.a(new Object[]{f02.o()});
        X(a10);
    }

    @Override // androidx.camera.core.UseCase
    public p2.a<?, ?, ?> A(Config config) {
        return a.f(config);
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [androidx.camera.core.impl.p2<?>, androidx.camera.core.impl.p2] */
    @Override // androidx.camera.core.UseCase
    protected androidx.camera.core.impl.p2<?> L(androidx.camera.core.impl.w wVar, p2.a<?, ?, ?> aVar) {
        aVar.a().r(androidx.camera.core.impl.w0.f3122l, 34);
        return aVar.d();
    }

    @Override // androidx.camera.core.UseCase
    protected androidx.camera.core.impl.f2 O(Config config) {
        List<SessionConfig> a10;
        this.f3411s.g(config);
        a10 = i0.a(new Object[]{this.f3411s.o()});
        X(a10);
        return e().g().d(config).a();
    }

    @Override // androidx.camera.core.UseCase
    protected androidx.camera.core.impl.f2 P(androidx.camera.core.impl.f2 f2Var, androidx.camera.core.impl.f2 f2Var2) {
        r0((androidx.camera.core.impl.p1) j(), f2Var);
        return f2Var;
    }

    @Override // androidx.camera.core.UseCase
    public void Q() {
        e0();
    }

    @Override // androidx.camera.core.UseCase
    public void V(Rect rect) {
        super.V(rect);
        n0();
    }

    public a2 h0() {
        return s();
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [androidx.camera.core.impl.p2<?>, androidx.camera.core.impl.p2] */
    @Override // androidx.camera.core.UseCase
    public androidx.camera.core.impl.p2<?> k(boolean z10, UseCaseConfigFactory useCaseConfigFactory) {
        b bVar = f3407y;
        Config a10 = useCaseConfigFactory.a(bVar.a().N(), 1);
        if (z10) {
            a10 = Config.O(a10, bVar.a());
        }
        if (a10 == null) {
            return null;
        }
        return A(a10).d();
    }

    public void o0(c cVar) {
        p0(f3408z, cVar);
    }

    public void p0(Executor executor, c cVar) {
        y.l.a();
        if (cVar == null) {
            this.f3409q = null;
            G();
            return;
        }
        this.f3409q = cVar;
        this.f3410r = executor;
        if (f() != null) {
            r0((androidx.camera.core.impl.p1) j(), e());
            H();
        }
        F();
    }

    public String toString() {
        return "Preview:" + o();
    }

    @Override // androidx.camera.core.UseCase
    public Set<Integer> y() {
        HashSet hashSet = new HashSet();
        hashSet.add(1);
        return hashSet;
    }
}
