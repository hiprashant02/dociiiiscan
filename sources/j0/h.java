package j0;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Log;
import android.util.Size;
import androidx.camera.core.UseCase;
import androidx.camera.core.i0;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.f2;
import androidx.camera.core.impl.g1;
import androidx.camera.core.impl.h1;
import androidx.camera.core.impl.p2;
import androidx.camera.core.impl.w;
import androidx.camera.core.impl.w0;
import androidx.camera.core.impl.x0;
import androidx.camera.core.m1;
import f0.n0;
import f0.t;
import f0.v0;
import g0.o;
import g0.r;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
/* compiled from: StreamSharing.java */
/* loaded from: classes.dex */
public class h extends UseCase {
    private n0 A;
    SessionConfig.b B;
    SessionConfig.b C;
    private SessionConfig.c D;

    /* renamed from: q */
    private final j f46796q;

    /* renamed from: r */
    private final l f46797r;

    /* renamed from: s */
    private final m1 f46798s;

    /* renamed from: t */
    private final m1 f46799t;

    /* renamed from: u */
    private v0 f46800u;

    /* renamed from: v */
    private v0 f46801v;

    /* renamed from: w */
    private g0.r f46802w;

    /* renamed from: x */
    private n0 f46803x;

    /* renamed from: y */
    private n0 f46804y;

    /* renamed from: z */
    private n0 f46805z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StreamSharing.java */
    /* loaded from: classes.dex */
    public interface a {
        com.google.common.util.concurrent.f<Void> a(int i10, int i11);
    }

    public h(CameraInternal cameraInternal, CameraInternal cameraInternal2, m1 m1Var, m1 m1Var2, Set<UseCase> set, UseCaseConfigFactory useCaseConfigFactory) {
        super(n0(set));
        this.f46796q = n0(set);
        this.f46798s = m1Var;
        this.f46799t = m1Var2;
        this.f46797r = new l(cameraInternal, cameraInternal2, set, useCaseConfigFactory, new f(this));
    }

    private void c0(SessionConfig.b bVar, String str, String str2, p2<?> p2Var, f2 f2Var, f2 f2Var2) {
        SessionConfig.c cVar = this.D;
        if (cVar != null) {
            cVar.b();
        }
        SessionConfig.c cVar2 = new SessionConfig.c(new g(this, str, str2, p2Var, f2Var, f2Var2));
        this.D = cVar2;
        bVar.r(cVar2);
    }

    private void d0() {
        SessionConfig.c cVar = this.D;
        if (cVar != null) {
            cVar.b();
            this.D = null;
        }
        n0 n0Var = this.f46803x;
        if (n0Var != null) {
            n0Var.i();
            this.f46803x = null;
        }
        n0 n0Var2 = this.f46804y;
        if (n0Var2 != null) {
            n0Var2.i();
            this.f46804y = null;
        }
        n0 n0Var3 = this.f46805z;
        if (n0Var3 != null) {
            n0Var3.i();
            this.f46805z = null;
        }
        n0 n0Var4 = this.A;
        if (n0Var4 != null) {
            n0Var4.i();
            this.A = null;
        }
        v0 v0Var = this.f46801v;
        if (v0Var != null) {
            v0Var.i();
            this.f46801v = null;
        }
        g0.r rVar = this.f46802w;
        if (rVar != null) {
            rVar.f();
            this.f46802w = null;
        }
        v0 v0Var2 = this.f46800u;
        if (v0Var2 != null) {
            v0Var2.i();
            this.f46800u = null;
        }
    }

    private List<SessionConfig> e0(String str, String str2, p2<?> p2Var, f2 f2Var, f2 f2Var2) {
        List<SessionConfig> a10;
        List<SessionConfig> a11;
        y.l.a();
        boolean z10 = true;
        if (f2Var2 == null) {
            f0(str, str2, p2Var, f2Var, null);
            CameraInternal g10 = g();
            Objects.requireNonNull(g10);
            this.f46801v = s0(g10, f2Var);
            if (B() == null) {
                z10 = false;
            }
            Map<UseCase, h0.e> A = this.f46797r.A(this.f46805z, z(), z10);
            v0.c m10 = this.f46801v.m(v0.b.c(this.f46805z, new ArrayList(A.values())));
            HashMap hashMap = new HashMap();
            for (Map.Entry<UseCase, h0.e> entry : A.entrySet()) {
                hashMap.put(entry.getKey(), m10.get(entry.getValue()));
            }
            this.f46797r.L(hashMap);
            a11 = i0.a(new Object[]{this.B.o()});
            return a11;
        }
        f0(str, str2, p2Var, f2Var, f2Var2);
        g0(str, str2, p2Var, f2Var, f2Var2);
        this.f46802w = o0(g(), t(), f2Var, this.f46798s, this.f46799t);
        if (B() == null) {
            z10 = false;
        }
        Map<UseCase, g0.d> B = this.f46797r.B(this.f46805z, this.A, z(), z10);
        r.c i10 = this.f46802w.i(r.b.d(this.f46805z, this.A, new ArrayList(B.values())));
        HashMap hashMap2 = new HashMap();
        for (Map.Entry<UseCase, g0.d> entry2 : B.entrySet()) {
            hashMap2.put(entry2.getKey(), i10.get(entry2.getValue()));
        }
        this.f46797r.L(hashMap2);
        a10 = i0.a(new Object[]{this.B.o(), this.C.o()});
        return a10;
    }

    private void f0(String str, String str2, p2<?> p2Var, f2 f2Var, f2 f2Var2) {
        Matrix w10 = w();
        CameraInternal g10 = g();
        Objects.requireNonNull(g10);
        boolean o10 = g10.o();
        Rect l02 = l0(f2Var.e());
        Objects.requireNonNull(l02);
        CameraInternal g11 = g();
        Objects.requireNonNull(g11);
        int q10 = q(g11);
        CameraInternal g12 = g();
        Objects.requireNonNull(g12);
        n0 n0Var = new n0(3, 34, f2Var, w10, o10, l02, q10, -1, D(g12));
        this.f46803x = n0Var;
        CameraInternal g13 = g();
        Objects.requireNonNull(g13);
        this.f46805z = r0(n0Var, g13);
        SessionConfig.b h02 = h0(this.f46803x, p2Var, f2Var);
        this.B = h02;
        c0(h02, str, str2, p2Var, f2Var, f2Var2);
    }

    private void g0(String str, String str2, p2<?> p2Var, f2 f2Var, f2 f2Var2) {
        Matrix w10 = w();
        CameraInternal t10 = t();
        Objects.requireNonNull(t10);
        boolean o10 = t10.o();
        Rect l02 = l0(f2Var2.e());
        Objects.requireNonNull(l02);
        CameraInternal t11 = t();
        Objects.requireNonNull(t11);
        int q10 = q(t11);
        CameraInternal t12 = t();
        Objects.requireNonNull(t12);
        n0 n0Var = new n0(3, 34, f2Var2, w10, o10, l02, q10, -1, D(t12));
        this.f46804y = n0Var;
        CameraInternal t13 = t();
        Objects.requireNonNull(t13);
        this.A = r0(n0Var, t13);
        SessionConfig.b h02 = h0(this.f46804y, p2Var, f2Var2);
        this.C = h02;
        c0(h02, str, str2, p2Var, f2Var, f2Var2);
    }

    private SessionConfig.b h0(n0 n0Var, p2<?> p2Var, f2 f2Var) {
        SessionConfig.b p10 = SessionConfig.b.p(p2Var, f2Var.e());
        x0(p10);
        w0(f2Var.e(), p10);
        p10.m(n0Var.o(), f2Var.b(), null, -1);
        p10.j(this.f46797r.D());
        if (f2Var.d() != null) {
            p10.g(f2Var.d());
        }
        return p10;
    }

    public static List<UseCaseConfigFactory.CaptureType> i0(UseCase useCase) {
        ArrayList arrayList = new ArrayList();
        if (t0(useCase)) {
            for (UseCase useCase2 : ((h) useCase).k0()) {
                arrayList.add(useCase2.j().N());
            }
        } else {
            arrayList.add(useCase.j().N());
        }
        return arrayList;
    }

    private static int j0(UseCase useCase) {
        return useCase.j().J().p();
    }

    private Rect l0(Size size) {
        if (B() != null) {
            return B();
        }
        return new Rect(0, 0, size.getWidth(), size.getHeight());
    }

    private Rect m0(n0 n0Var) {
        if (((androidx.camera.core.o) androidx.core.util.i.g(l())).h() == 1) {
            return y.m.p(n0Var.s().e());
        }
        return n0Var.n();
    }

    private static j n0(Set<UseCase> set) {
        g1 a10 = new i().a();
        a10.r(w0.f3122l, 34);
        ArrayList arrayList = new ArrayList();
        for (UseCase useCase : set) {
            if (useCase.j().b(p2.F)) {
                arrayList.add(useCase.j().N());
            } else {
                Log.e("StreamSharing", "A child does not have capture type.");
            }
        }
        a10.r(j.J, arrayList);
        a10.r(x0.f3127q, 2);
        return new j(androidx.camera.core.impl.m1.a0(a10));
    }

    private g0.r o0(CameraInternal cameraInternal, CameraInternal cameraInternal2, f2 f2Var, m1 m1Var, m1 m1Var2) {
        return new g0.r(cameraInternal, cameraInternal2, o.a.a(f2Var.b(), m1Var, m1Var2));
    }

    private boolean p0() {
        if (((androidx.camera.core.o) androidx.core.util.i.g(l())).h() != 1) {
            return false;
        }
        CameraInternal cameraInternal = (CameraInternal) androidx.core.util.i.g(g());
        if (!cameraInternal.k() || !cameraInternal.o()) {
            return false;
        }
        return true;
    }

    private int q0() {
        if (((androidx.camera.core.o) androidx.core.util.i.g(l())).h() == 1) {
            return q((CameraInternal) androidx.core.util.i.g(g()));
        }
        return 0;
    }

    private n0 r0(n0 n0Var, CameraInternal cameraInternal) {
        if (l() == null) {
            return n0Var;
        }
        if (l().h() == 2) {
            return n0Var;
        }
        if (l().e() == 1) {
            return n0Var;
        }
        this.f46800u = new v0(cameraInternal, l().a());
        int q02 = q0();
        Rect m02 = m0(n0Var);
        h0.e i10 = h0.e.i(n0Var.t(), n0Var.p(), m02, y.m.f(m02, q02), q02, p0(), true);
        n0 n0Var2 = this.f46800u.m(v0.b.c(n0Var, Collections.singletonList(i10))).get(i10);
        Objects.requireNonNull(n0Var2);
        return n0Var2;
    }

    private v0 s0(CameraInternal cameraInternal, f2 f2Var) {
        if (l() != null && l().e() == 1) {
            v0 v0Var = new v0(cameraInternal, l().a());
            this.f46800u = v0Var;
            return v0Var;
        }
        return new v0(cameraInternal, t.a.a(f2Var.b()));
    }

    public static boolean t0(UseCase useCase) {
        return useCase instanceof h;
    }

    public /* synthetic */ void u0(String str, String str2, p2 p2Var, f2 f2Var, f2 f2Var2, SessionConfig sessionConfig, SessionConfig.SessionError sessionError) {
        if (g() == null) {
            return;
        }
        d0();
        X(e0(str, str2, p2Var, f2Var, f2Var2));
        H();
        this.f46797r.J();
    }

    public /* synthetic */ com.google.common.util.concurrent.f v0(int i10, int i11) {
        v0 v0Var = this.f46801v;
        if (v0Var != null) {
            return v0Var.e().b(i10, i11);
        }
        return z.n.n(new Exception("Failed to take picture: pipeline is not ready."));
    }

    private void w0(Size size, SessionConfig.b bVar) {
        for (UseCase useCase : k0()) {
            SessionConfig o10 = SessionConfig.b.p(useCase.j(), size).o();
            bVar.c(o10.j());
            bVar.a(o10.n());
            bVar.d(o10.l());
            bVar.b(o10.c());
            bVar.g(o10.f());
        }
    }

    private void x0(SessionConfig.b bVar) {
        int i10 = -1;
        for (UseCase useCase : k0()) {
            i10 = SessionConfig.e(i10, j0(useCase));
        }
        if (i10 != -1) {
            bVar.x(i10);
        }
    }

    @Override // androidx.camera.core.UseCase
    public p2.a<?, ?, ?> A(Config config) {
        return new i(h1.d0(config));
    }

    @Override // androidx.camera.core.UseCase
    public void J() {
        super.J();
        this.f46797r.r();
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [androidx.camera.core.impl.p2<?>, androidx.camera.core.impl.p2] */
    @Override // androidx.camera.core.UseCase
    protected p2<?> L(w wVar, p2.a<?, ?, ?> aVar) {
        this.f46797r.G(aVar.a());
        return aVar.d();
    }

    @Override // androidx.camera.core.UseCase
    public void M() {
        super.M();
        this.f46797r.H();
    }

    @Override // androidx.camera.core.UseCase
    public void N() {
        super.N();
        this.f46797r.I();
    }

    @Override // androidx.camera.core.UseCase
    protected f2 O(Config config) {
        List<SessionConfig> a10;
        this.B.g(config);
        a10 = i0.a(new Object[]{this.B.o()});
        X(a10);
        return e().g().d(config).a();
    }

    @Override // androidx.camera.core.UseCase
    protected f2 P(f2 f2Var, f2 f2Var2) {
        X(e0(i(), u(), j(), f2Var, f2Var2));
        F();
        return f2Var;
    }

    @Override // androidx.camera.core.UseCase
    public void Q() {
        super.Q();
        d0();
        this.f46797r.N();
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [androidx.camera.core.impl.p2<?>, androidx.camera.core.impl.p2] */
    @Override // androidx.camera.core.UseCase
    public p2<?> k(boolean z10, UseCaseConfigFactory useCaseConfigFactory) {
        Config a10 = useCaseConfigFactory.a(this.f46796q.N(), 1);
        if (z10) {
            a10 = Config.O(a10, this.f46796q.m());
        }
        if (a10 == null) {
            return null;
        }
        return A(a10).d();
    }

    public Set<UseCase> k0() {
        return this.f46797r.z();
    }

    @Override // androidx.camera.core.UseCase
    public Set<Integer> y() {
        HashSet hashSet = new HashSet();
        hashSet.add(3);
        return hashSet;
    }
}
