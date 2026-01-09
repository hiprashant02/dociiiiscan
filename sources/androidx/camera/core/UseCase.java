package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.p2;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
/* loaded from: classes.dex */
public abstract class UseCase {

    /* renamed from: d  reason: collision with root package name */
    private androidx.camera.core.impl.p2<?> f2685d;

    /* renamed from: e  reason: collision with root package name */
    private androidx.camera.core.impl.p2<?> f2686e;

    /* renamed from: f  reason: collision with root package name */
    private androidx.camera.core.impl.p2<?> f2687f;

    /* renamed from: g  reason: collision with root package name */
    private androidx.camera.core.impl.f2 f2688g;

    /* renamed from: h  reason: collision with root package name */
    private androidx.camera.core.impl.p2<?> f2689h;

    /* renamed from: i  reason: collision with root package name */
    private Rect f2690i;

    /* renamed from: k  reason: collision with root package name */
    private CameraInternal f2692k;

    /* renamed from: l  reason: collision with root package name */
    private CameraInternal f2693l;

    /* renamed from: m  reason: collision with root package name */
    private o f2694m;

    /* renamed from: n  reason: collision with root package name */
    private String f2695n;

    /* renamed from: a  reason: collision with root package name */
    private final Set<a> f2682a = new HashSet();

    /* renamed from: b  reason: collision with root package name */
    private final Object f2683b = new Object();

    /* renamed from: c  reason: collision with root package name */
    private State f2684c = State.INACTIVE;

    /* renamed from: j  reason: collision with root package name */
    private Matrix f2691j = new Matrix();

    /* renamed from: o  reason: collision with root package name */
    private SessionConfig f2696o = SessionConfig.b();

    /* renamed from: p  reason: collision with root package name */
    private SessionConfig f2697p = SessionConfig.b();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public enum State {
        ACTIVE,
        INACTIVE
    }

    /* loaded from: classes.dex */
    public interface a {
        void a(UseCase useCase);

        void d(UseCase useCase);

        void l(UseCase useCase);

        void q(UseCase useCase);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public UseCase(androidx.camera.core.impl.p2<?> p2Var) {
        this.f2686e = p2Var;
        this.f2687f = p2Var;
    }

    private void R(a aVar) {
        this.f2682a.remove(aVar);
    }

    private void a(a aVar) {
        this.f2682a.add(aVar);
    }

    public abstract p2.a<?, ?, ?> A(Config config);

    public Rect B() {
        return this.f2690i;
    }

    public boolean C(int i10) {
        for (Integer num : y()) {
            if (f0.z0.c(i10, num.intValue())) {
                return true;
            }
        }
        return false;
    }

    public boolean D(CameraInternal cameraInternal) {
        int n10 = n();
        if (n10 != -1 && n10 != 0) {
            if (n10 == 1) {
                return true;
            }
            if (n10 == 2) {
                return cameraInternal.k();
            }
            throw new AssertionError("Unknown mirrorMode: " + n10);
        }
        return false;
    }

    public androidx.camera.core.impl.p2<?> E(androidx.camera.core.impl.w wVar, androidx.camera.core.impl.p2<?> p2Var, androidx.camera.core.impl.p2<?> p2Var2) {
        androidx.camera.core.impl.h1 c02;
        if (p2Var2 != null) {
            c02 = androidx.camera.core.impl.h1.d0(p2Var2);
            c02.e0(a0.k.f34b);
        } else {
            c02 = androidx.camera.core.impl.h1.c0();
        }
        if (this.f2686e.b(androidx.camera.core.impl.x0.f3124n) || this.f2686e.b(androidx.camera.core.impl.x0.f3128r)) {
            Config.a<i0.c> aVar = androidx.camera.core.impl.x0.f3132v;
            if (c02.b(aVar)) {
                c02.e0(aVar);
            }
        }
        androidx.camera.core.impl.p2<?> p2Var3 = this.f2686e;
        Config.a<i0.c> aVar2 = androidx.camera.core.impl.x0.f3132v;
        if (p2Var3.b(aVar2)) {
            Config.a<Size> aVar3 = androidx.camera.core.impl.x0.f3130t;
            if (c02.b(aVar3) && ((i0.c) this.f2686e.a(aVar2)).d() != null) {
                c02.e0(aVar3);
            }
        }
        for (Config.a<?> aVar4 : this.f2686e.e()) {
            Config.F(c02, c02, this.f2686e, aVar4);
        }
        if (p2Var != null) {
            for (Config.a<?> aVar5 : p2Var.e()) {
                if (!aVar5.c().equals(a0.k.f34b.c())) {
                    Config.F(c02, c02, p2Var, aVar5);
                }
            }
        }
        if (c02.b(androidx.camera.core.impl.x0.f3128r)) {
            Config.a<Integer> aVar6 = androidx.camera.core.impl.x0.f3124n;
            if (c02.b(aVar6)) {
                c02.e0(aVar6);
            }
        }
        Config.a<i0.c> aVar7 = androidx.camera.core.impl.x0.f3132v;
        if (c02.b(aVar7) && ((i0.c) c02.a(aVar7)).a() != 0) {
            c02.r(androidx.camera.core.impl.p2.D, Boolean.TRUE);
        }
        return L(wVar, A(c02));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void F() {
        this.f2684c = State.ACTIVE;
        I();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void G() {
        this.f2684c = State.INACTIVE;
        I();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void H() {
        for (a aVar : this.f2682a) {
            aVar.l(this);
        }
    }

    public final void I() {
        int ordinal = this.f2684c.ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                for (a aVar : this.f2682a) {
                    aVar.q(this);
                }
                return;
            }
            return;
        }
        for (a aVar2 : this.f2682a) {
            aVar2.a(this);
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.camera.core.impl.p2<?>, androidx.camera.core.impl.p2] */
    protected androidx.camera.core.impl.p2<?> L(androidx.camera.core.impl.w wVar, p2.a<?, ?, ?> aVar) {
        return aVar.d();
    }

    protected androidx.camera.core.impl.f2 O(Config config) {
        androidx.camera.core.impl.f2 f2Var = this.f2688g;
        if (f2Var != null) {
            return f2Var.g().d(config).a();
        }
        throw new UnsupportedOperationException("Attempt to update the implementation options for a use case without attached stream specifications.");
    }

    public void S(o oVar) {
        boolean z10;
        if (oVar != null && !C(oVar.g())) {
            z10 = false;
        } else {
            z10 = true;
        }
        androidx.core.util.i.a(z10);
        this.f2694m = oVar;
    }

    public void T(Matrix matrix) {
        this.f2691j = new Matrix(matrix);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Type inference failed for: r3v1, types: [androidx.camera.core.impl.p2<?>, androidx.camera.core.impl.p2] */
    public boolean U(int i10) {
        int E = ((androidx.camera.core.impl.x0) j()).E(-1);
        if (E != -1 && E == i10) {
            return false;
        }
        p2.a<?, ?, ?> A = A(this.f2686e);
        e0.d.a(A, i10);
        this.f2686e = A.d();
        CameraInternal g10 = g();
        if (g10 == null) {
            this.f2687f = this.f2686e;
            return true;
        }
        this.f2687f = E(g10.j(), this.f2685d, this.f2689h);
        return true;
    }

    public void V(Rect rect) {
        this.f2690i = rect;
    }

    public final void W(CameraInternal cameraInternal) {
        Q();
        synchronized (this.f2683b) {
            CameraInternal cameraInternal2 = this.f2692k;
            if (cameraInternal == cameraInternal2) {
                R(cameraInternal2);
                this.f2692k = null;
            }
            CameraInternal cameraInternal3 = this.f2693l;
            if (cameraInternal == cameraInternal3) {
                R(cameraInternal3);
                this.f2693l = null;
            }
        }
        this.f2688g = null;
        this.f2690i = null;
        this.f2687f = this.f2686e;
        this.f2685d = null;
        this.f2689h = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void X(List<SessionConfig> list) {
        if (list.isEmpty()) {
            return;
        }
        this.f2696o = list.get(0);
        if (list.size() > 1) {
            this.f2697p = list.get(1);
        }
        for (SessionConfig sessionConfig : list) {
            for (DeferrableSurface deferrableSurface : sessionConfig.o()) {
                if (deferrableSurface.g() == null) {
                    deferrableSurface.s(getClass());
                }
            }
        }
    }

    public void Y(androidx.camera.core.impl.f2 f2Var, androidx.camera.core.impl.f2 f2Var2) {
        this.f2688g = P(f2Var, f2Var2);
    }

    public void Z(Config config) {
        this.f2688g = O(config);
    }

    public final void b(CameraInternal cameraInternal, CameraInternal cameraInternal2, androidx.camera.core.impl.p2<?> p2Var, androidx.camera.core.impl.p2<?> p2Var2) {
        synchronized (this.f2683b) {
            this.f2692k = cameraInternal;
            this.f2693l = cameraInternal2;
            a(cameraInternal);
            if (cameraInternal2 != null) {
                a(cameraInternal2);
            }
        }
        this.f2685d = p2Var;
        this.f2689h = p2Var2;
        this.f2687f = E(cameraInternal.j(), this.f2685d, this.f2689h);
        J();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public androidx.camera.core.impl.p2<?> c() {
        return this.f2686e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int d() {
        return ((androidx.camera.core.impl.x0) this.f2687f).t(-1);
    }

    public androidx.camera.core.impl.f2 e() {
        return this.f2688g;
    }

    public Size f() {
        androidx.camera.core.impl.f2 f2Var = this.f2688g;
        if (f2Var != null) {
            return f2Var.e();
        }
        return null;
    }

    public CameraInternal g() {
        CameraInternal cameraInternal;
        synchronized (this.f2683b) {
            cameraInternal = this.f2692k;
        }
        return cameraInternal;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public CameraControlInternal h() {
        synchronized (this.f2683b) {
            CameraInternal cameraInternal = this.f2692k;
            if (cameraInternal == null) {
                return CameraControlInternal.f2821a;
            }
            return cameraInternal.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String i() {
        CameraInternal g10 = g();
        return ((CameraInternal) androidx.core.util.i.h(g10, "No camera attached to use case: " + this)).j().b();
    }

    public androidx.camera.core.impl.p2<?> j() {
        return this.f2687f;
    }

    public abstract androidx.camera.core.impl.p2<?> k(boolean z10, UseCaseConfigFactory useCaseConfigFactory);

    public o l() {
        return this.f2694m;
    }

    public int m() {
        return this.f2687f.n();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int n() {
        return ((androidx.camera.core.impl.x0) this.f2687f).W(-1);
    }

    public String o() {
        androidx.camera.core.impl.p2<?> p2Var = this.f2687f;
        String u10 = p2Var.u("<UnknownUseCase-" + hashCode() + ">");
        Objects.requireNonNull(u10);
        return u10;
    }

    public String p() {
        return this.f2695n;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int q(CameraInternal cameraInternal) {
        return r(cameraInternal, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int r(CameraInternal cameraInternal, boolean z10) {
        boolean z11;
        int k10 = cameraInternal.j().k(z());
        if (!cameraInternal.o() && z10) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            return y.m.u(-k10);
        }
        return k10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public a2 s() {
        CameraInternal g10 = g();
        Size f10 = f();
        if (g10 != null && f10 != null) {
            Rect B = B();
            if (B == null) {
                B = new Rect(0, 0, f10.getWidth(), f10.getHeight());
            }
            return new a2(f10, B, q(g10));
        }
        return null;
    }

    public CameraInternal t() {
        CameraInternal cameraInternal;
        synchronized (this.f2683b) {
            cameraInternal = this.f2693l;
        }
        return cameraInternal;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String u() {
        if (t() == null) {
            return null;
        }
        return t().j().b();
    }

    public SessionConfig v() {
        return this.f2697p;
    }

    public Matrix w() {
        return this.f2691j;
    }

    public SessionConfig x() {
        return this.f2696o;
    }

    protected Set<Integer> y() {
        return Collections.emptySet();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int z() {
        return ((androidx.camera.core.impl.x0) this.f2687f).E(0);
    }

    public void J() {
    }

    public void K() {
    }

    public void M() {
    }

    public void N() {
    }

    public void Q() {
    }

    protected androidx.camera.core.impl.f2 P(androidx.camera.core.impl.f2 f2Var, androidx.camera.core.impl.f2 f2Var2) {
        return f2Var;
    }
}
