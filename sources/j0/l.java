package j0;

import android.graphics.Rect;
import android.util.Pair;
import android.util.Size;
import androidx.camera.core.UseCase;
import androidx.camera.core.b0;
import androidx.camera.core.d1;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.g1;
import androidx.camera.core.impl.p2;
import androidx.camera.core.impl.w0;
import androidx.camera.core.impl.x0;
import androidx.camera.core.z1;
import f0.n0;
import j0.h;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: VirtualCameraAdapter.java */
/* loaded from: classes.dex */
public class l implements UseCase.a {

    /* renamed from: a  reason: collision with root package name */
    final Set<UseCase> f46811a;

    /* renamed from: e  reason: collision with root package name */
    private final UseCaseConfigFactory f46815e;

    /* renamed from: f  reason: collision with root package name */
    private final CameraInternal f46816f;

    /* renamed from: g  reason: collision with root package name */
    private final CameraInternal f46817g;

    /* renamed from: i  reason: collision with root package name */
    private final Set<p2<?>> f46819i;

    /* renamed from: j  reason: collision with root package name */
    private final Map<UseCase, p2<?>> f46820j;

    /* renamed from: k  reason: collision with root package name */
    private final b f46821k;

    /* renamed from: l  reason: collision with root package name */
    private b f46822l;

    /* renamed from: b  reason: collision with root package name */
    final Map<UseCase, n0> f46812b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private final Map<UseCase, k> f46813c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    final Map<UseCase, Boolean> f46814d = new HashMap();

    /* renamed from: h  reason: collision with root package name */
    private final androidx.camera.core.impl.m f46818h = t();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: VirtualCameraAdapter.java */
    /* loaded from: classes.dex */
    public class a extends androidx.camera.core.impl.m {
        a() {
        }

        @Override // androidx.camera.core.impl.m
        public void b(int i10, androidx.camera.core.impl.o oVar) {
            super.b(i10, oVar);
            for (UseCase useCase : l.this.f46811a) {
                l.K(oVar, useCase.x(), i10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(CameraInternal cameraInternal, CameraInternal cameraInternal2, Set<UseCase> set, UseCaseConfigFactory useCaseConfigFactory, h.a aVar) {
        this.f46816f = cameraInternal;
        this.f46817g = cameraInternal2;
        this.f46815e = useCaseConfigFactory;
        this.f46811a = set;
        Map<UseCase, p2<?>> M = M(cameraInternal, set, useCaseConfigFactory);
        this.f46820j = M;
        HashSet hashSet = new HashSet(M.values());
        this.f46819i = hashSet;
        this.f46821k = new b(cameraInternal, hashSet);
        if (cameraInternal2 != null) {
            this.f46822l = new b(cameraInternal2, hashSet);
        }
        for (UseCase useCase : set) {
            this.f46814d.put(useCase, Boolean.FALSE);
            this.f46813c.put(useCase, new k(cameraInternal, this, aVar));
        }
    }

    private static int C(Set<p2<?>> set) {
        int i10 = 0;
        for (p2<?> p2Var : set) {
            i10 = Math.max(i10, p2Var.B(0));
        }
        return i10;
    }

    private n0 E(UseCase useCase) {
        n0 n0Var = this.f46812b.get(useCase);
        Objects.requireNonNull(n0Var);
        return n0Var;
    }

    private boolean F(UseCase useCase) {
        Boolean bool = this.f46814d.get(useCase);
        Objects.requireNonNull(bool);
        return bool.booleanValue();
    }

    static void K(androidx.camera.core.impl.o oVar, SessionConfig sessionConfig, int i10) {
        for (androidx.camera.core.impl.m mVar : sessionConfig.j()) {
            mVar.b(i10, new m(sessionConfig.k().j(), oVar));
        }
    }

    private static Map<UseCase, p2<?>> M(CameraInternal cameraInternal, Set<UseCase> set, UseCaseConfigFactory useCaseConfigFactory) {
        HashMap hashMap = new HashMap();
        for (UseCase useCase : set) {
            hashMap.put(useCase, useCase.E(cameraInternal.j(), null, useCase.k(true, useCaseConfigFactory)));
        }
        return hashMap;
    }

    private h0.e s(UseCase useCase, b bVar, CameraInternal cameraInternal, n0 n0Var, int i10, boolean z10) {
        int k10 = cameraInternal.c().k(i10);
        boolean l10 = y.m.l(n0Var.r());
        p2<?> p2Var = this.f46820j.get(useCase);
        Objects.requireNonNull(p2Var);
        Pair<Rect, Size> s10 = bVar.s(p2Var, n0Var.n(), y.m.g(n0Var.r()), z10);
        Rect rect = (Rect) s10.first;
        int w10 = w(useCase, this.f46816f);
        k kVar = this.f46813c.get(useCase);
        Objects.requireNonNull(kVar);
        kVar.r(w10);
        int u10 = y.m.u((n0Var.q() + w10) - k10);
        return h0.e.h(y(useCase), v(useCase), rect, y.m.o((Size) s10.second, u10), u10, useCase.D(cameraInternal) ^ l10);
    }

    private static void u(n0 n0Var, DeferrableSurface deferrableSurface, SessionConfig sessionConfig) {
        n0Var.v();
        try {
            n0Var.C(deferrableSurface);
        } catch (DeferrableSurface.SurfaceClosedException unused) {
            if (sessionConfig.d() != null) {
                sessionConfig.d().a(sessionConfig, SessionConfig.SessionError.SESSION_ERROR_SURFACE_NEEDS_RESET);
            }
        }
    }

    private static int v(UseCase useCase) {
        if (useCase instanceof d1) {
            return 256;
        }
        return 34;
    }

    private int w(UseCase useCase, CameraInternal cameraInternal) {
        return cameraInternal.c().k(((x0) useCase.j()).E(0));
    }

    static DeferrableSurface x(UseCase useCase) {
        List<DeferrableSurface> i10;
        boolean z10;
        if (useCase instanceof d1) {
            i10 = useCase.x().o();
        } else {
            i10 = useCase.x().k().i();
        }
        if (i10.size() <= 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        androidx.core.util.i.i(z10);
        if (i10.size() == 1) {
            return i10.get(0);
        }
        return null;
    }

    private static int y(UseCase useCase) {
        if (useCase instanceof z1) {
            return 1;
        }
        if (useCase instanceof d1) {
            return 4;
        }
        return 2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Map<UseCase, h0.e> A(n0 n0Var, int i10, boolean z10) {
        HashMap hashMap = new HashMap();
        for (UseCase useCase : this.f46811a) {
            hashMap.put(useCase, s(useCase, this.f46821k, this.f46816f, n0Var, i10, z10));
        }
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Map<UseCase, g0.d> B(n0 n0Var, n0 n0Var2, int i10, boolean z10) {
        HashMap hashMap = new HashMap();
        for (UseCase useCase : this.f46811a) {
            h0.e s10 = s(useCase, this.f46821k, this.f46816f, n0Var, i10, z10);
            b bVar = this.f46822l;
            CameraInternal cameraInternal = this.f46817g;
            Objects.requireNonNull(cameraInternal);
            hashMap.put(useCase, g0.d.c(s10, s(useCase, bVar, cameraInternal, n0Var2, i10, z10)));
        }
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public androidx.camera.core.impl.m D() {
        return this.f46818h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void G(g1 g1Var) {
        g1Var.r(x0.f3133w, this.f46821k.o(g1Var));
        g1Var.r(p2.B, Integer.valueOf(C(this.f46819i)));
        b0 d10 = j0.a.d(this.f46819i);
        if (d10 != null) {
            g1Var.r(w0.f3123m, d10);
            for (UseCase useCase : this.f46811a) {
                if (useCase.j().x() != 0) {
                    g1Var.r(p2.H, Integer.valueOf(useCase.j().x()));
                }
                if (useCase.j().D() != 0) {
                    g1Var.r(p2.G, Integer.valueOf(useCase.j().D()));
                }
            }
            return;
        }
        throw new IllegalArgumentException("Failed to merge child dynamic ranges, can not find a dynamic range that satisfies all children.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void H() {
        for (UseCase useCase : this.f46811a) {
            useCase.M();
            useCase.K();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void I() {
        for (UseCase useCase : this.f46811a) {
            useCase.N();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void J() {
        y.l.a();
        for (UseCase useCase : this.f46811a) {
            l(useCase);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void L(Map<UseCase, n0> map) {
        this.f46812b.clear();
        this.f46812b.putAll(map);
        for (Map.Entry<UseCase, n0> entry : this.f46812b.entrySet()) {
            UseCase key = entry.getKey();
            n0 value = entry.getValue();
            key.V(value.n());
            key.T(value.r());
            key.Y(value.s(), null);
            key.I();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void N() {
        for (UseCase useCase : this.f46811a) {
            k kVar = this.f46813c.get(useCase);
            Objects.requireNonNull(kVar);
            useCase.W(kVar);
        }
    }

    @Override // androidx.camera.core.UseCase.a
    public void a(UseCase useCase) {
        y.l.a();
        if (F(useCase)) {
            return;
        }
        this.f46814d.put(useCase, Boolean.TRUE);
        DeferrableSurface x10 = x(useCase);
        if (x10 != null) {
            u(E(useCase), x10, useCase.x());
        }
    }

    @Override // androidx.camera.core.UseCase.a
    public void d(UseCase useCase) {
        y.l.a();
        if (!F(useCase)) {
            return;
        }
        n0 E = E(useCase);
        DeferrableSurface x10 = x(useCase);
        if (x10 != null) {
            u(E, x10, useCase.x());
        } else {
            E.m();
        }
    }

    @Override // androidx.camera.core.UseCase.a
    public void l(UseCase useCase) {
        DeferrableSurface x10;
        y.l.a();
        n0 E = E(useCase);
        if (F(useCase) && (x10 = x(useCase)) != null) {
            u(E, x10, useCase.x());
        }
    }

    @Override // androidx.camera.core.UseCase.a
    public void q(UseCase useCase) {
        y.l.a();
        if (!F(useCase)) {
            return;
        }
        this.f46814d.put(useCase, Boolean.FALSE);
        E(useCase).m();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r() {
        for (UseCase useCase : this.f46811a) {
            k kVar = this.f46813c.get(useCase);
            Objects.requireNonNull(kVar);
            useCase.b(kVar, null, null, useCase.k(true, this.f46815e));
        }
    }

    androidx.camera.core.impl.m t() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Set<UseCase> z() {
        return this.f46811a;
    }
}
