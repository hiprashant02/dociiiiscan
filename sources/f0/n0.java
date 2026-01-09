package f0;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.i2;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.f2;
import androidx.camera.core.t2;
import androidx.concurrent.futures.c;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
/* compiled from: SurfaceEdge.java */
/* loaded from: classes.dex */
public class n0 {

    /* renamed from: a */
    private final int f42377a;

    /* renamed from: b */
    private final Matrix f42378b;

    /* renamed from: c */
    private final boolean f42379c;

    /* renamed from: d */
    private final Rect f42380d;

    /* renamed from: e */
    private final boolean f42381e;

    /* renamed from: f */
    private final int f42382f;

    /* renamed from: g */
    private final f2 f42383g;

    /* renamed from: h */
    private int f42384h;

    /* renamed from: i */
    private int f42385i;

    /* renamed from: k */
    private t2 f42387k;

    /* renamed from: l */
    private a f42388l;

    /* renamed from: j */
    private boolean f42386j = false;

    /* renamed from: m */
    private final Set<Runnable> f42389m = new HashSet();

    /* renamed from: n */
    private boolean f42390n = false;

    /* renamed from: o */
    private final List<androidx.core.util.a<t2.h>> f42391o = new ArrayList();

    /* compiled from: SurfaceEdge.java */
    /* loaded from: classes.dex */
    public static class a extends DeferrableSurface {

        /* renamed from: o */
        final com.google.common.util.concurrent.f<Surface> f42392o;

        /* renamed from: p */
        c.a<Surface> f42393p;

        /* renamed from: q */
        private DeferrableSurface f42394q;

        /* renamed from: r */
        private q0 f42395r;

        a(Size size, int i10) {
            super(size, i10);
            this.f42392o = androidx.concurrent.futures.c.a(new k0(this));
        }

        public /* synthetic */ Object n(c.a aVar) {
            this.f42393p = aVar;
            return "SettableFuture hashCode: " + hashCode();
        }

        public /* synthetic */ void w() {
            q0 q0Var = this.f42395r;
            if (q0Var != null) {
                q0Var.r();
            }
            if (this.f42394q == null) {
                this.f42393p.d();
            }
        }

        @Override // androidx.camera.core.impl.DeferrableSurface
        public void d() {
            super.d();
            y.l.d(new l0(this));
        }

        @Override // androidx.camera.core.impl.DeferrableSurface
        protected com.google.common.util.concurrent.f<Surface> r() {
            return this.f42392o;
        }

        boolean v() {
            y.l.a();
            if (this.f42394q == null && !m()) {
                return true;
            }
            return false;
        }

        public void x(q0 q0Var) {
            boolean z10;
            if (this.f42395r == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            androidx.core.util.i.j(z10, "Consumer can only be linked once.");
            this.f42395r = q0Var;
        }

        public boolean y(DeferrableSurface deferrableSurface, Runnable runnable) {
            boolean z10;
            boolean z11;
            y.l.a();
            androidx.core.util.i.g(deferrableSurface);
            DeferrableSurface deferrableSurface2 = this.f42394q;
            if (deferrableSurface2 == deferrableSurface) {
                return false;
            }
            if (deferrableSurface2 == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            androidx.core.util.i.j(z10, "A different provider has been set. To change the provider, call SurfaceEdge#invalidate before calling SurfaceEdge#setProvider");
            androidx.core.util.i.b(h().equals(deferrableSurface.h()), String.format("The provider's size(%s) must match the parent(%s)", h(), deferrableSurface.h()));
            if (i() == deferrableSurface.i()) {
                z11 = true;
            } else {
                z11 = false;
            }
            androidx.core.util.i.b(z11, String.format("The provider's format(%s) must match the parent(%s)", Integer.valueOf(i()), Integer.valueOf(deferrableSurface.i())));
            androidx.core.util.i.j(!m(), "The parent is closed. Call SurfaceEdge#invalidate() before setting a new provider.");
            this.f42394q = deferrableSurface;
            z.n.C(deferrableSurface.j(), this.f42393p);
            deferrableSurface.l();
            k().addListener(new m0(deferrableSurface), androidx.camera.core.impl.utils.executor.a.a());
            deferrableSurface.f().addListener(runnable, androidx.camera.core.impl.utils.executor.a.d());
            return true;
        }
    }

    public n0(int i10, int i11, f2 f2Var, Matrix matrix, boolean z10, Rect rect, int i12, int i13, boolean z11) {
        this.f42382f = i10;
        this.f42377a = i11;
        this.f42383g = f2Var;
        this.f42378b = matrix;
        this.f42379c = z10;
        this.f42380d = rect;
        this.f42385i = i12;
        this.f42384h = i13;
        this.f42381e = z11;
        this.f42388l = new a(f2Var.e(), i11);
    }

    public /* synthetic */ void A(int i10, int i11) {
        boolean z10;
        boolean z11 = true;
        if (this.f42385i != i10) {
            this.f42385i = i10;
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.f42384h != i11) {
            this.f42384h = i11;
        } else {
            z11 = z10;
        }
        if (z11) {
            B();
        }
    }

    private void B() {
        y.l.a();
        t2.h g10 = t2.h.g(this.f42380d, this.f42385i, this.f42384h, u(), this.f42378b, this.f42381e);
        t2 t2Var = this.f42387k;
        if (t2Var != null) {
            t2Var.D(g10);
        }
        for (androidx.core.util.a<t2.h> aVar : this.f42391o) {
            aVar.accept(g10);
        }
    }

    private void g() {
        androidx.core.util.i.j(!this.f42386j, "Consumer can only be linked once.");
        this.f42386j = true;
    }

    private void h() {
        androidx.core.util.i.j(!this.f42390n, "Edge is already closed.");
    }

    public /* synthetic */ com.google.common.util.concurrent.f x(a aVar, int i10, i2.a aVar2, i2.a aVar3, Surface surface) {
        androidx.core.util.i.g(surface);
        try {
            aVar.l();
            q0 q0Var = new q0(surface, t(), i10, this.f42383g.e(), aVar2, aVar3, this.f42378b);
            q0Var.k().addListener(new j0(aVar), androidx.camera.core.impl.utils.executor.a.a());
            aVar.x(q0Var);
            return z.n.p(q0Var);
        } catch (DeferrableSurface.SurfaceClosedException e10) {
            return z.n.n(e10);
        }
    }

    public /* synthetic */ void y() {
        if (!this.f42390n) {
            v();
        }
    }

    public /* synthetic */ void z() {
        androidx.camera.core.impl.utils.executor.a.d().execute(new h0(this));
    }

    public void C(DeferrableSurface deferrableSurface) {
        y.l.a();
        h();
        a aVar = this.f42388l;
        Objects.requireNonNull(aVar);
        aVar.y(deferrableSurface, new d0(aVar));
    }

    public void D(int i10, int i11) {
        y.l.d(new g0(this, i10, i11));
    }

    public void e(Runnable runnable) {
        y.l.a();
        h();
        this.f42389m.add(runnable);
    }

    public void f(androidx.core.util.a<t2.h> aVar) {
        androidx.core.util.i.g(aVar);
        this.f42391o.add(aVar);
    }

    public final void i() {
        y.l.a();
        this.f42388l.d();
        this.f42390n = true;
    }

    public com.google.common.util.concurrent.f<i2> j(int i10, i2.a aVar, i2.a aVar2) {
        y.l.a();
        h();
        g();
        a aVar3 = this.f42388l;
        return z.n.H(aVar3.j(), new i0(this, aVar3, i10, aVar, aVar2), androidx.camera.core.impl.utils.executor.a.d());
    }

    public t2 k(CameraInternal cameraInternal) {
        return l(cameraInternal, true);
    }

    public t2 l(CameraInternal cameraInternal, boolean z10) {
        y.l.a();
        h();
        t2 t2Var = new t2(this.f42383g.e(), cameraInternal, z10, this.f42383g.b(), this.f42383g.c(), new e0(this));
        try {
            DeferrableSurface m10 = t2Var.m();
            a aVar = this.f42388l;
            Objects.requireNonNull(aVar);
            if (aVar.y(m10, new d0(aVar))) {
                com.google.common.util.concurrent.f<Void> k10 = aVar.k();
                Objects.requireNonNull(m10);
                k10.addListener(new f0(m10), androidx.camera.core.impl.utils.executor.a.a());
            }
            this.f42387k = t2Var;
            B();
            return t2Var;
        } catch (DeferrableSurface.SurfaceClosedException e10) {
            throw new AssertionError("Surface is somehow already closed", e10);
        } catch (RuntimeException e11) {
            t2Var.E();
            throw e11;
        }
    }

    public final void m() {
        y.l.a();
        h();
        this.f42388l.d();
    }

    public Rect n() {
        return this.f42380d;
    }

    public DeferrableSurface o() {
        y.l.a();
        h();
        g();
        return this.f42388l;
    }

    public int p() {
        return this.f42377a;
    }

    public int q() {
        return this.f42385i;
    }

    public Matrix r() {
        return this.f42378b;
    }

    public f2 s() {
        return this.f42383g;
    }

    public int t() {
        return this.f42382f;
    }

    public boolean u() {
        return this.f42379c;
    }

    public void v() {
        y.l.a();
        h();
        if (this.f42388l.v()) {
            return;
        }
        this.f42386j = false;
        this.f42388l.d();
        this.f42388l = new a(this.f42383g.e(), this.f42377a);
        for (Runnable runnable : this.f42389m) {
            runnable.run();
        }
    }

    public boolean w() {
        return this.f42381e;
    }
}
