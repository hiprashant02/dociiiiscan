package g0;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.ProcessingException;
import androidx.camera.core.i2;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.f2;
import androidx.camera.core.n1;
import f0.n0;
import f0.r0;
import f0.z0;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
/* compiled from: DualSurfaceProcessorNode.java */
/* loaded from: classes.dex */
public class r {

    /* renamed from: a */
    final r0 f42712a;

    /* renamed from: b */
    final CameraInternal f42713b;

    /* renamed from: c */
    final CameraInternal f42714c;

    /* renamed from: d */
    private c f42715d;

    /* renamed from: e */
    private b f42716e;

    /* compiled from: DualSurfaceProcessorNode.java */
    /* loaded from: classes.dex */
    public class a implements z.c<i2> {

        /* renamed from: a */
        final /* synthetic */ n0 f42717a;

        a(n0 n0Var) {
            r.this = r1;
            this.f42717a = n0Var;
        }

        @Override // z.c
        public void a(Throwable th2) {
            if (this.f42717a.t() == 2 && (th2 instanceof CancellationException)) {
                n1.a("DualSurfaceProcessorNode", "Downstream VideoCapture failed to provide Surface.");
                return;
            }
            n1.m("DualSurfaceProcessorNode", "Downstream node failed to provide Surface. Target: " + z0.a(this.f42717a.t()), th2);
        }

        @Override // z.c
        /* renamed from: b */
        public void onSuccess(i2 i2Var) {
            androidx.core.util.i.g(i2Var);
            try {
                r.this.f42712a.c(i2Var);
            } catch (ProcessingException e10) {
                n1.d("DualSurfaceProcessorNode", "Failed to send SurfaceOutput to SurfaceProcessor.", e10);
            }
        }
    }

    /* compiled from: DualSurfaceProcessorNode.java */
    /* loaded from: classes.dex */
    public static abstract class b {
        public static b d(n0 n0Var, n0 n0Var2, List<d> list) {
            return new g0.b(n0Var, n0Var2, list);
        }

        public abstract List<d> a();

        public abstract n0 b();

        public abstract n0 c();
    }

    /* compiled from: DualSurfaceProcessorNode.java */
    /* loaded from: classes.dex */
    public static class c extends HashMap<d, n0> {
    }

    public r(CameraInternal cameraInternal, CameraInternal cameraInternal2, r0 r0Var) {
        this.f42713b = cameraInternal;
        this.f42714c = cameraInternal2;
        this.f42712a = r0Var;
    }

    /* renamed from: c */
    public void e(CameraInternal cameraInternal, CameraInternal cameraInternal2, n0 n0Var, n0 n0Var2, Map.Entry<d, n0> entry) {
        n0 value = entry.getValue();
        Size e10 = n0Var.s().e();
        Rect a10 = entry.getKey().a().a();
        if (!n0Var.u()) {
            cameraInternal = null;
        }
        i2.a f10 = i2.a.f(e10, a10, cameraInternal, entry.getKey().a().c(), entry.getKey().a().g());
        Size e11 = n0Var2.s().e();
        Rect a11 = entry.getKey().b().a();
        if (!n0Var2.u()) {
            cameraInternal2 = null;
        }
        z.n.j(value.j(entry.getKey().a().b(), f10, i2.a.f(e11, a11, cameraInternal2, entry.getKey().b().c(), entry.getKey().b().g())), new a(value), androidx.camera.core.impl.utils.executor.a.d());
    }

    public /* synthetic */ void d() {
        c cVar = this.f42715d;
        if (cVar != null) {
            for (n0 n0Var : cVar.values()) {
                n0Var.i();
            }
        }
    }

    private void g(CameraInternal cameraInternal, CameraInternal cameraInternal2, n0 n0Var, n0 n0Var2, Map<d, n0> map) {
        for (Map.Entry<d, n0> entry : map.entrySet()) {
            e(cameraInternal, cameraInternal2, n0Var, n0Var2, entry);
            entry.getValue().e(new q(this, cameraInternal, cameraInternal2, n0Var, n0Var2, entry));
        }
    }

    private void h(CameraInternal cameraInternal, n0 n0Var, Map<d, n0> map, boolean z10) {
        try {
            this.f42712a.a(n0Var.l(cameraInternal, z10));
        } catch (ProcessingException e10) {
            n1.d("DualSurfaceProcessorNode", "Failed to send SurfaceRequest to SurfaceProcessor.", e10);
        }
    }

    private n0 j(n0 n0Var, h0.e eVar) {
        boolean z10;
        Rect a10 = eVar.a();
        int c10 = eVar.c();
        boolean g10 = eVar.g();
        Matrix matrix = new Matrix();
        androidx.core.util.i.a(y.m.j(y.m.f(a10, c10), eVar.d()));
        Rect p10 = y.m.p(eVar.d());
        f2 a11 = n0Var.s().g().e(eVar.d()).a();
        int e10 = eVar.e();
        int b10 = eVar.b();
        int q10 = n0Var.q() - c10;
        if (n0Var.w() != g10) {
            z10 = true;
        } else {
            z10 = false;
        }
        return new n0(e10, b10, a11, matrix, false, p10, q10, -1, z10);
    }

    public void f() {
        this.f42712a.release();
        y.l.d(new p(this));
    }

    public c i(b bVar) {
        y.l.a();
        this.f42716e = bVar;
        this.f42715d = new c();
        n0 b10 = this.f42716e.b();
        n0 c10 = this.f42716e.c();
        for (d dVar : this.f42716e.a()) {
            this.f42715d.put(dVar, j(b10, dVar.a()));
        }
        h(this.f42713b, b10, this.f42715d, true);
        h(this.f42714c, c10, this.f42715d, false);
        g(this.f42713b, this.f42714c, b10, c10, this.f42715d);
        return this.f42715d;
    }
}
