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
import androidx.camera.core.internal.compat.quirk.OnePixelShiftQuirk;
import androidx.camera.core.o0;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import i0.c;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;
/* compiled from: ImageAnalysis.java */
/* loaded from: classes.dex */
public final class o0 extends UseCase {

    /* renamed from: w  reason: collision with root package name */
    public static final d f3229w = new d();

    /* renamed from: x  reason: collision with root package name */
    private static final Boolean f3230x = null;

    /* renamed from: q  reason: collision with root package name */
    final r0 f3231q;

    /* renamed from: r  reason: collision with root package name */
    private final Object f3232r;

    /* renamed from: s  reason: collision with root package name */
    private a f3233s;

    /* renamed from: t  reason: collision with root package name */
    SessionConfig.b f3234t;

    /* renamed from: u  reason: collision with root package name */
    private DeferrableSurface f3235u;

    /* renamed from: v  reason: collision with root package name */
    private SessionConfig.c f3236v;

    /* compiled from: ImageAnalysis.java */
    /* loaded from: classes.dex */
    public interface a {
        default Size a() {
            return null;
        }

        void b(i1 i1Var);
    }

    /* compiled from: ImageAnalysis.java */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface b {
    }

    /* compiled from: ImageAnalysis.java */
    /* loaded from: classes.dex */
    public static final class c implements x0.a<c>, p2.a<o0, androidx.camera.core.impl.u0, c> {

        /* renamed from: a  reason: collision with root package name */
        private final androidx.camera.core.impl.h1 f3237a;

        public c() {
            this(androidx.camera.core.impl.h1.c0());
        }

        static c f(Config config) {
            return new c(androidx.camera.core.impl.h1.d0(config));
        }

        @Override // androidx.camera.core.c0
        public androidx.camera.core.impl.g1 a() {
            return this.f3237a;
        }

        public o0 e() {
            androidx.camera.core.impl.u0 d10 = d();
            androidx.camera.core.impl.x0.w(d10);
            return new o0(d10);
        }

        @Override // androidx.camera.core.impl.p2.a
        /* renamed from: g */
        public androidx.camera.core.impl.u0 d() {
            return new androidx.camera.core.impl.u0(androidx.camera.core.impl.m1.a0(this.f3237a));
        }

        public c h(int i10) {
            a().r(androidx.camera.core.impl.u0.J, Integer.valueOf(i10));
            return this;
        }

        public c i(UseCaseConfigFactory.CaptureType captureType) {
            a().r(androidx.camera.core.impl.p2.F, captureType);
            return this;
        }

        public c j(Size size) {
            a().r(androidx.camera.core.impl.x0.f3129s, size);
            return this;
        }

        public c k(b0 b0Var) {
            if (Objects.equals(b0.f2715d, b0Var)) {
                a().r(androidx.camera.core.impl.w0.f3123m, b0Var);
                return this;
            }
            throw new UnsupportedOperationException("ImageAnalysis currently only supports SDR");
        }

        public c l(i0.c cVar) {
            a().r(androidx.camera.core.impl.x0.f3132v, cVar);
            return this;
        }

        public c m(int i10) {
            a().r(androidx.camera.core.impl.p2.B, Integer.valueOf(i10));
            return this;
        }

        @Deprecated
        public c n(int i10) {
            if (i10 == -1) {
                i10 = 0;
            }
            a().r(androidx.camera.core.impl.x0.f3124n, Integer.valueOf(i10));
            return this;
        }

        public c o(Class<o0> cls) {
            a().r(a0.k.f35c, cls);
            if (a().g(a0.k.f34b, null) == null) {
                p(cls.getCanonicalName() + CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR + UUID.randomUUID());
            }
            return this;
        }

        public c p(String str) {
            a().r(a0.k.f34b, str);
            return this;
        }

        @Override // androidx.camera.core.impl.x0.a
        @Deprecated
        /* renamed from: q */
        public c c(Size size) {
            a().r(androidx.camera.core.impl.x0.f3128r, size);
            return this;
        }

        @Override // androidx.camera.core.impl.x0.a
        /* renamed from: r */
        public c b(int i10) {
            a().r(androidx.camera.core.impl.x0.f3125o, Integer.valueOf(i10));
            return this;
        }

        private c(androidx.camera.core.impl.h1 h1Var) {
            this.f3237a = h1Var;
            Class cls = (Class) h1Var.g(a0.k.f35c, null);
            if (cls != null && !cls.equals(o0.class)) {
                throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
            }
            i(UseCaseConfigFactory.CaptureType.IMAGE_ANALYSIS);
            o(o0.class);
        }
    }

    /* compiled from: ImageAnalysis.java */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        private static final Size f3238a;

        /* renamed from: b  reason: collision with root package name */
        private static final b0 f3239b;

        /* renamed from: c  reason: collision with root package name */
        private static final i0.c f3240c;

        /* renamed from: d  reason: collision with root package name */
        private static final androidx.camera.core.impl.u0 f3241d;

        static {
            Size size = new Size(640, 480);
            f3238a = size;
            b0 b0Var = b0.f2715d;
            f3239b = b0Var;
            i0.c a10 = new c.a().d(i0.a.f44721c).f(new i0.d(e0.c.f41746c, 1)).a();
            f3240c = a10;
            f3241d = new c().j(size).m(1).n(0).l(a10).k(b0Var).d();
        }

        public androidx.camera.core.impl.u0 a() {
            return f3241d;
        }
    }

    /* compiled from: ImageAnalysis.java */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface e {
    }

    o0(androidx.camera.core.impl.u0 u0Var) {
        super(u0Var);
        this.f3232r = new Object();
        if (((androidx.camera.core.impl.u0) j()).Y(0) == 1) {
            this.f3231q = new s0();
        } else {
            this.f3231q = new t0(u0Var.U(androidx.camera.core.impl.utils.executor.a.b()));
        }
        this.f3231q.t(k0());
        this.f3231q.u(m0());
    }

    private boolean l0(CameraInternal cameraInternal) {
        if (!m0() || q(cameraInternal) % SubsamplingScaleImageView.ORIENTATION_180 == 0) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void n0(f2 f2Var, f2 f2Var2) {
        f2Var.m();
        if (f2Var2 != null) {
            f2Var2.m();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o0(SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
        List<SessionConfig> a10;
        if (g() == null) {
            return;
        }
        f0();
        this.f3231q.g();
        SessionConfig.b g02 = g0(i(), (androidx.camera.core.impl.u0) j(), (androidx.camera.core.impl.f2) androidx.core.util.i.g(e()));
        this.f3234t = g02;
        a10 = i0.a(new Object[]{g02.o()});
        X(a10);
        H();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List p0(Size size, List list, int i10) {
        ArrayList arrayList = new ArrayList(list);
        if (arrayList.contains(size)) {
            arrayList.remove(size);
            arrayList.add(0, size);
        }
        return arrayList;
    }

    private void s0() {
        CameraInternal g10 = g();
        if (g10 != null) {
            this.f3231q.w(q(g10));
        }
    }

    @Override // androidx.camera.core.UseCase
    public p2.a<?, ?, ?> A(Config config) {
        return c.f(config);
    }

    @Override // androidx.camera.core.UseCase
    public void J() {
        this.f3231q.f();
    }

    /* JADX WARN: Type inference failed for: r6v16, types: [androidx.camera.core.impl.p2<?>, androidx.camera.core.impl.p2] */
    /* JADX WARN: Type inference failed for: r6v4, types: [androidx.camera.core.impl.w1, androidx.camera.core.impl.p2] */
    /* JADX WARN: Type inference failed for: r6v6, types: [androidx.camera.core.impl.w1, androidx.camera.core.impl.p2] */
    /* JADX WARN: Type inference failed for: r6v8, types: [androidx.camera.core.impl.p2<?>, androidx.camera.core.impl.p2] */
    @Override // androidx.camera.core.UseCase
    protected androidx.camera.core.impl.p2<?> L(androidx.camera.core.impl.w wVar, p2.a<?, ?, ?> aVar) {
        final Size size;
        c.a b10;
        Boolean j02 = j0();
        boolean a10 = wVar.f().a(OnePixelShiftQuirk.class);
        r0 r0Var = this.f3231q;
        if (j02 != null) {
            a10 = j02.booleanValue();
        }
        r0Var.s(a10);
        synchronized (this.f3232r) {
            a aVar2 = this.f3233s;
            if (aVar2 != null) {
                size = aVar2.a();
            } else {
                size = null;
            }
        }
        if (size == null) {
            return aVar.d();
        }
        if (wVar.k(((Integer) aVar.a().g(androidx.camera.core.impl.x0.f3125o, 0)).intValue()) % SubsamplingScaleImageView.ORIENTATION_180 == 90) {
            size = new Size(size.getHeight(), size.getWidth());
        }
        ?? d10 = aVar.d();
        Config.a<Size> aVar3 = androidx.camera.core.impl.x0.f3128r;
        if (!d10.b(aVar3)) {
            aVar.a().r(aVar3, size);
        }
        ?? d11 = aVar.d();
        Config.a aVar4 = androidx.camera.core.impl.x0.f3132v;
        if (d11.b(aVar4)) {
            i0.c cVar = (i0.c) c().g(aVar4, null);
            if (cVar == null) {
                b10 = new c.a();
            } else {
                b10 = c.a.b(cVar);
            }
            if (cVar == null || cVar.d() == null) {
                b10.f(new i0.d(size, 1));
            }
            if (cVar == null) {
                b10.e(new i0.b() { // from class: androidx.camera.core.k0
                    @Override // i0.b
                    public final List a(List list, int i10) {
                        List p02;
                        p02 = o0.p0(size, list, i10);
                        return p02;
                    }
                });
            }
            aVar.a().r(aVar4, b10.a());
        }
        return aVar.d();
    }

    @Override // androidx.camera.core.UseCase
    protected androidx.camera.core.impl.f2 O(Config config) {
        List<SessionConfig> a10;
        this.f3234t.g(config);
        a10 = i0.a(new Object[]{this.f3234t.o()});
        X(a10);
        return e().g().d(config).a();
    }

    @Override // androidx.camera.core.UseCase
    protected androidx.camera.core.impl.f2 P(androidx.camera.core.impl.f2 f2Var, androidx.camera.core.impl.f2 f2Var2) {
        List<SessionConfig> a10;
        SessionConfig.b g02 = g0(i(), (androidx.camera.core.impl.u0) j(), f2Var);
        this.f3234t = g02;
        a10 = i0.a(new Object[]{g02.o()});
        X(a10);
        return f2Var;
    }

    @Override // androidx.camera.core.UseCase
    public void Q() {
        f0();
        this.f3231q.j();
    }

    @Override // androidx.camera.core.UseCase
    public void T(Matrix matrix) {
        super.T(matrix);
        this.f3231q.x(matrix);
    }

    @Override // androidx.camera.core.UseCase
    public void V(Rect rect) {
        super.V(rect);
        this.f3231q.y(rect);
    }

    public void e0() {
        synchronized (this.f3232r) {
            this.f3231q.r(null, null);
            if (this.f3233s != null) {
                G();
            }
            this.f3233s = null;
        }
    }

    void f0() {
        y.l.a();
        SessionConfig.c cVar = this.f3236v;
        if (cVar != null) {
            cVar.b();
            this.f3236v = null;
        }
        DeferrableSurface deferrableSurface = this.f3235u;
        if (deferrableSurface != null) {
            deferrableSurface.d();
            this.f3235u = null;
        }
    }

    SessionConfig.b g0(String str, androidx.camera.core.impl.u0 u0Var, androidx.camera.core.impl.f2 f2Var) {
        int i10;
        final f2 f2Var2;
        boolean z10;
        int width;
        int height;
        int i11;
        boolean z11;
        final f2 f2Var3;
        y.l.a();
        Size e10 = f2Var.e();
        Executor executor = (Executor) androidx.core.util.i.g(u0Var.U(androidx.camera.core.impl.utils.executor.a.b()));
        boolean z12 = true;
        if (h0() == 1) {
            i10 = i0();
        } else {
            i10 = 4;
        }
        int i12 = i10;
        if (u0Var.a0() != null) {
            f2Var2 = new f2(u0Var.a0().a(e10.getWidth(), e10.getHeight(), m(), i12, 0L));
        } else {
            f2Var2 = new f2(k1.a(e10.getWidth(), e10.getHeight(), m(), i12));
        }
        if (g() != null) {
            z10 = l0(g());
        } else {
            z10 = false;
        }
        if (z10) {
            width = e10.getHeight();
        } else {
            width = e10.getWidth();
        }
        if (z10) {
            height = e10.getWidth();
        } else {
            height = e10.getHeight();
        }
        if (k0() == 2) {
            i11 = 1;
        } else {
            i11 = 35;
        }
        if (m() == 35 && k0() == 2) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (m() != 35 || ((g() == null || q(g()) == 0) && !Boolean.TRUE.equals(j0()))) {
            z12 = false;
        }
        if (!z11 && !z12) {
            f2Var3 = null;
        } else {
            f2Var3 = new f2(k1.a(width, height, i11, f2Var2.f()));
        }
        if (f2Var3 != null) {
            this.f3231q.v(f2Var3);
        }
        s0();
        f2Var2.g(this.f3231q, executor);
        SessionConfig.b p10 = SessionConfig.b.p(u0Var, f2Var.e());
        if (f2Var.d() != null) {
            p10.g(f2Var.d());
        }
        DeferrableSurface deferrableSurface = this.f3235u;
        if (deferrableSurface != null) {
            deferrableSurface.d();
        }
        androidx.camera.core.impl.z0 z0Var = new androidx.camera.core.impl.z0(f2Var2.a(), e10, m());
        this.f3235u = z0Var;
        z0Var.k().addListener(new Runnable() { // from class: androidx.camera.core.m0
            @Override // java.lang.Runnable
            public final void run() {
                o0.n0(f2.this, f2Var3);
            }
        }, androidx.camera.core.impl.utils.executor.a.d());
        p10.s(f2Var.c());
        p10.m(this.f3235u, f2Var.b(), null, -1);
        SessionConfig.c cVar = this.f3236v;
        if (cVar != null) {
            cVar.b();
        }
        SessionConfig.c cVar2 = new SessionConfig.c(new SessionConfig.d() { // from class: androidx.camera.core.n0
            @Override // androidx.camera.core.impl.SessionConfig.d
            public final void a(SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
                o0.this.o0(sessionConfig, sessionError);
            }
        });
        this.f3236v = cVar2;
        p10.r(cVar2);
        return p10;
    }

    public int h0() {
        return ((androidx.camera.core.impl.u0) j()).Y(0);
    }

    public int i0() {
        return ((androidx.camera.core.impl.u0) j()).Z(6);
    }

    public Boolean j0() {
        return ((androidx.camera.core.impl.u0) j()).b0(f3230x);
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [androidx.camera.core.impl.p2<?>, androidx.camera.core.impl.p2] */
    @Override // androidx.camera.core.UseCase
    public androidx.camera.core.impl.p2<?> k(boolean z10, UseCaseConfigFactory useCaseConfigFactory) {
        d dVar = f3229w;
        Config a10 = useCaseConfigFactory.a(dVar.a().N(), 1);
        if (z10) {
            a10 = Config.O(a10, dVar.a());
        }
        if (a10 == null) {
            return null;
        }
        return A(a10).d();
    }

    public int k0() {
        return ((androidx.camera.core.impl.u0) j()).c0(1);
    }

    public boolean m0() {
        return ((androidx.camera.core.impl.u0) j()).d0(Boolean.FALSE).booleanValue();
    }

    public void r0(Executor executor, final a aVar) {
        synchronized (this.f3232r) {
            this.f3231q.r(executor, new a() { // from class: androidx.camera.core.l0
                @Override // androidx.camera.core.o0.a
                public final void b(i1 i1Var) {
                    o0.a.this.b(i1Var);
                }
            });
            if (this.f3233s == null) {
                F();
            }
            this.f3233s = aVar;
        }
    }

    public String toString() {
        return "ImageAnalysis:" + o();
    }
}
