package x;

import android.util.Size;
import android.view.Surface;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.f0;
import androidx.camera.core.f2;
import androidx.camera.core.i1;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.j1;
import androidx.camera.core.k1;
import androidx.camera.core.n1;
import androidx.camera.core.q1;
import java.util.Objects;
import x.p0;
import x.z0;
/* compiled from: CaptureNode.java */
/* loaded from: classes.dex */
public class v {

    /* renamed from: b */
    f2 f54578b;

    /* renamed from: c */
    f2 f54579c;

    /* renamed from: d */
    private p0.a f54580d;

    /* renamed from: e */
    private c f54581e;

    /* renamed from: a */
    q0 f54577a = null;

    /* renamed from: f */
    private f0 f54582f = null;

    /* compiled from: CaptureNode.java */
    /* loaded from: classes.dex */
    public class a extends androidx.camera.core.impl.m {
        a() {
            v.this = r1;
        }

        public /* synthetic */ void h(int i10) {
            q0 q0Var = v.this.f54577a;
            if (q0Var != null) {
                q0Var.m(i10);
            }
        }

        public /* synthetic */ void i() {
            q0 q0Var = v.this.f54577a;
            if (q0Var != null) {
                q0Var.n();
            }
        }

        @Override // androidx.camera.core.impl.m
        public void d(int i10, int i11) {
            androidx.camera.core.impl.utils.executor.a.d().execute(new u(this, i11));
        }

        @Override // androidx.camera.core.impl.m
        public void e(int i10) {
            androidx.camera.core.impl.utils.executor.a.d().execute(new t(this));
        }
    }

    /* compiled from: CaptureNode.java */
    /* loaded from: classes.dex */
    public static abstract class c {

        /* renamed from: b */
        private DeferrableSurface f54587b;

        /* renamed from: a */
        private androidx.camera.core.impl.m f54586a = new a();

        /* renamed from: c */
        private DeferrableSurface f54588c = null;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: CaptureNode.java */
        /* loaded from: classes.dex */
        public class a extends androidx.camera.core.impl.m {
            a() {
                c.this = r1;
            }
        }

        public static c m(Size size, int i10, int i11, boolean z10, j1 j1Var, Size size2, int i12) {
            return new x.b(size, i10, i11, z10, j1Var, size2, i12, new f0.u(), new f0.u());
        }

        public androidx.camera.core.impl.m a() {
            return this.f54586a;
        }

        public abstract f0.u<z0.b> b();

        public abstract j1 c();

        public abstract int d();

        public abstract int e();

        public abstract int f();

        public abstract Size g();

        public DeferrableSurface h() {
            return this.f54588c;
        }

        public abstract f0.u<q0> i();

        public abstract Size j();

        public DeferrableSurface k() {
            DeferrableSurface deferrableSurface = this.f54587b;
            Objects.requireNonNull(deferrableSurface);
            return deferrableSurface;
        }

        public abstract boolean l();

        void n(androidx.camera.core.impl.m mVar) {
            this.f54586a = mVar;
        }

        void o(Surface surface, Size size, int i10) {
            this.f54588c = new androidx.camera.core.impl.z0(surface, size, i10);
        }

        void p(Surface surface) {
            boolean z10;
            if (this.f54587b == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            androidx.core.util.i.j(z10, "The surface is already set.");
            this.f54587b = new androidx.camera.core.impl.z0(surface, j(), d());
        }
    }

    private static androidx.camera.core.impl.y0 g(j1 j1Var, int i10, int i11, int i12) {
        if (j1Var != null) {
            return j1Var.a(i10, i11, i12, 4, 0L);
        }
        return k1.a(i10, i11, i12, 4);
    }

    public static /* synthetic */ void j(f2 f2Var) {
        if (f2Var != null) {
            f2Var.m();
        }
    }

    public /* synthetic */ void k(q0 q0Var) {
        p(q0Var);
        this.f54582f.i(q0Var);
    }

    public /* synthetic */ void l(androidx.camera.core.impl.y0 y0Var) {
        try {
            i1 c10 = y0Var.c();
            if (c10 != null) {
                o(c10);
            } else {
                q0 q0Var = this.f54577a;
                if (q0Var != null) {
                    t(z0.b.c(q0Var.e(), new ImageCaptureException(2, "Failed to acquire latest image", null)));
                }
            }
        } catch (IllegalStateException e10) {
            q0 q0Var2 = this.f54577a;
            if (q0Var2 != null) {
                t(z0.b.c(q0Var2.e(), new ImageCaptureException(2, "Failed to acquire latest image", e10)));
            }
        }
    }

    public /* synthetic */ void m(androidx.camera.core.impl.y0 y0Var) {
        try {
            i1 c10 = y0Var.c();
            if (c10 != null) {
                q(c10);
            }
        } catch (IllegalStateException e10) {
            n1.d("CaptureNode", "Failed to acquire latest image of postview", e10);
        }
    }

    private void n(i1 i1Var) {
        y.l.a();
        p0.a aVar = this.f54580d;
        Objects.requireNonNull(aVar);
        aVar.a().accept(p0.b.c(this.f54577a, i1Var));
        q0 q0Var = this.f54577a;
        this.f54577a = null;
        q0Var.q();
    }

    private void q(i1 i1Var) {
        if (this.f54577a == null) {
            n1.l("CaptureNode", "Postview image is closed due to request completed or aborted");
            i1Var.close();
            return;
        }
        p0.a aVar = this.f54580d;
        Objects.requireNonNull(aVar);
        aVar.d().accept(p0.b.c(this.f54577a, i1Var));
    }

    private void s(c cVar, f2 f2Var, f2 f2Var2) {
        cVar.k().d();
        cVar.k().k().addListener(new r(f2Var), androidx.camera.core.impl.utils.executor.a.d());
        if (cVar.h() != null) {
            cVar.h().d();
            cVar.h().k().addListener(new s(f2Var2), androidx.camera.core.impl.utils.executor.a.d());
        }
    }

    public int h() {
        boolean z10;
        y.l.a();
        if (this.f54578b != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        androidx.core.util.i.j(z10, "The ImageReader is not initialized.");
        return this.f54578b.j();
    }

    void o(i1 i1Var) {
        y.l.a();
        if (this.f54577a == null) {
            n1.l("CaptureNode", "Discarding ImageProxy which was inadvertently acquired: " + i1Var);
            i1Var.close();
        } else if (((Integer) i1Var.Q0().c().d(this.f54577a.i())) == null) {
            n1.l("CaptureNode", "Discarding ImageProxy which was acquired for aborted request");
            i1Var.close();
        } else {
            n(i1Var);
        }
    }

    public void p(q0 q0Var) {
        boolean z10;
        y.l.a();
        boolean z11 = false;
        if (q0Var.h().size() == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        androidx.core.util.i.j(z10, "only one capture stage is supported.");
        if (h() > 0) {
            z11 = true;
        }
        androidx.core.util.i.j(z11, "Too many acquire images. Close image to be able to process next.");
        this.f54577a = q0Var;
        z.n.j(q0Var.a(), new b(q0Var), androidx.camera.core.impl.utils.executor.a.a());
    }

    public void r() {
        y.l.a();
        c cVar = this.f54581e;
        Objects.requireNonNull(cVar);
        f2 f2Var = this.f54578b;
        Objects.requireNonNull(f2Var);
        s(cVar, f2Var, this.f54579c);
    }

    public void t(z0.b bVar) {
        y.l.a();
        q0 q0Var = this.f54577a;
        if (q0Var != null && q0Var.e() == bVar.b()) {
            this.f54577a.l(bVar.a());
        }
    }

    public void u(f0.a aVar) {
        boolean z10;
        y.l.a();
        if (this.f54578b != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        androidx.core.util.i.j(z10, "The ImageReader is not initialized.");
        this.f54578b.n(aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public p0.a v(c cVar) {
        boolean z10;
        androidx.core.util.a<q0> nVar;
        f0 f0Var;
        if (this.f54581e == null && this.f54578b == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        androidx.core.util.i.j(z10, "CaptureNode does not support recreation yet.");
        this.f54581e = cVar;
        Size j10 = cVar.j();
        int d10 = cVar.d();
        boolean z11 = !cVar.l();
        androidx.camera.core.impl.m aVar = new a();
        if (z11 && cVar.c() == null) {
            q1 q1Var = new q1(j10.getWidth(), j10.getHeight(), d10, 4);
            aVar = androidx.camera.core.impl.n.b(aVar, q1Var.n());
            nVar = new m(this);
            f0Var = q1Var;
        } else {
            f0 f0Var2 = new f0(g(cVar.c(), j10.getWidth(), j10.getHeight(), d10));
            this.f54582f = f0Var2;
            nVar = new n(this);
            f0Var = f0Var2;
        }
        cVar.n(aVar);
        Surface a10 = f0Var.a();
        Objects.requireNonNull(a10);
        cVar.p(a10);
        this.f54578b = new f2(f0Var);
        f0Var.g(new o(this), androidx.camera.core.impl.utils.executor.a.d());
        if (cVar.g() != null) {
            androidx.camera.core.impl.y0 g10 = g(cVar.c(), cVar.g().getWidth(), cVar.g().getHeight(), cVar.f());
            g10.g(new p(this), androidx.camera.core.impl.utils.executor.a.d());
            this.f54579c = new f2(g10);
            cVar.o(g10.a(), cVar.g(), cVar.f());
        }
        cVar.i().a(nVar);
        cVar.b().a(new q(this));
        p0.a e10 = p0.a.e(cVar.d(), cVar.e());
        this.f54580d = e10;
        return e10;
    }

    /* compiled from: CaptureNode.java */
    /* loaded from: classes.dex */
    public class b implements z.c<Void> {

        /* renamed from: a */
        final /* synthetic */ q0 f54584a;

        b(q0 q0Var) {
            v.this = r1;
            this.f54584a = q0Var;
        }

        @Override // z.c
        public void a(Throwable th2) {
            y.l.a();
            if (this.f54584a == v.this.f54577a) {
                n1.l("CaptureNode", "request aborted, id=" + v.this.f54577a.e());
                if (v.this.f54582f != null) {
                    v.this.f54582f.j();
                }
                v.this.f54577a = null;
            }
        }

        @Override // z.c
        /* renamed from: b */
        public void onSuccess(Void r12) {
        }
    }
}
