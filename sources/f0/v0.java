package f0;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import androidx.camera.core.ProcessingException;
import androidx.camera.core.i2;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.f2;
import androidx.camera.core.n1;
import androidx.camera.core.t2;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
/* compiled from: SurfaceProcessorNode.java */
/* loaded from: classes.dex */
public class v0 {

    /* renamed from: a */
    final r0 f42447a;

    /* renamed from: b */
    final CameraInternal f42448b;

    /* renamed from: c */
    private c f42449c;

    /* renamed from: d */
    private b f42450d;

    /* compiled from: SurfaceProcessorNode.java */
    /* loaded from: classes.dex */
    public class a implements z.c<i2> {

        /* renamed from: a */
        final /* synthetic */ n0 f42451a;

        a(n0 n0Var) {
            v0.this = r1;
            this.f42451a = n0Var;
        }

        @Override // z.c
        public void a(Throwable th2) {
            if (this.f42451a.t() == 2 && (th2 instanceof CancellationException)) {
                n1.a("SurfaceProcessorNode", "Downstream VideoCapture failed to provide Surface.");
                return;
            }
            n1.m("SurfaceProcessorNode", "Downstream node failed to provide Surface. Target: " + z0.a(this.f42451a.t()), th2);
        }

        @Override // z.c
        /* renamed from: b */
        public void onSuccess(i2 i2Var) {
            androidx.core.util.i.g(i2Var);
            try {
                v0.this.f42447a.c(i2Var);
            } catch (ProcessingException e10) {
                n1.d("SurfaceProcessorNode", "Failed to send SurfaceOutput to SurfaceProcessor.", e10);
            }
        }
    }

    /* compiled from: SurfaceProcessorNode.java */
    /* loaded from: classes.dex */
    public static abstract class b {
        public static b c(n0 n0Var, List<h0.e> list) {
            return new f0.c(n0Var, list);
        }

        public abstract List<h0.e> a();

        public abstract n0 b();
    }

    /* compiled from: SurfaceProcessorNode.java */
    /* loaded from: classes.dex */
    public static class c extends HashMap<h0.e, n0> {
    }

    public v0(CameraInternal cameraInternal, r0 r0Var) {
        this.f42448b = cameraInternal;
        this.f42447a = r0Var;
    }

    /* renamed from: d */
    public void g(n0 n0Var, Map.Entry<h0.e, n0> entry) {
        CameraInternal cameraInternal;
        n0 value = entry.getValue();
        Size e10 = n0Var.s().e();
        Rect a10 = entry.getKey().a();
        if (n0Var.u()) {
            cameraInternal = this.f42448b;
        } else {
            cameraInternal = null;
        }
        z.n.j(value.j(entry.getKey().b(), i2.a.f(e10, a10, cameraInternal, entry.getKey().c(), entry.getKey().g()), null), new a(value), androidx.camera.core.impl.utils.executor.a.d());
    }

    public /* synthetic */ void f() {
        c cVar = this.f42449c;
        if (cVar != null) {
            for (n0 n0Var : cVar.values()) {
                n0Var.i();
            }
        }
    }

    public static /* synthetic */ void h(Map map, t2.h hVar) {
        for (Map.Entry entry : map.entrySet()) {
            int b10 = hVar.b() - ((h0.e) entry.getKey()).c();
            if (((h0.e) entry.getKey()).g()) {
                b10 = -b10;
            }
            ((n0) entry.getValue()).D(y.m.u(b10), -1);
        }
    }

    private void j(n0 n0Var, Map<h0.e, n0> map) {
        for (Map.Entry<h0.e, n0> entry : map.entrySet()) {
            g(n0Var, entry);
            entry.getValue().e(new t0(this, n0Var, entry));
        }
    }

    private void k(n0 n0Var) {
        try {
            this.f42447a.a(n0Var.k(this.f42448b));
        } catch (ProcessingException e10) {
            n1.d("SurfaceProcessorNode", "Failed to send SurfaceRequest to SurfaceProcessor.", e10);
        }
    }

    private n0 n(n0 n0Var, h0.e eVar) {
        Rect p10;
        boolean z10;
        Rect a10 = eVar.a();
        int c10 = eVar.c();
        boolean g10 = eVar.g();
        Matrix matrix = new Matrix(n0Var.r());
        Matrix e10 = y.m.e(new RectF(a10), y.m.r(eVar.d()), c10, g10);
        matrix.postConcat(e10);
        androidx.core.util.i.a(y.m.j(y.m.f(a10, c10), eVar.d()));
        if (eVar.k()) {
            androidx.core.util.i.b(eVar.a().contains(n0Var.n()), String.format("Output crop rect %s must contain input crop rect %s", eVar.a(), n0Var.n()));
            p10 = new Rect();
            RectF rectF = new RectF(n0Var.n());
            e10.mapRect(rectF);
            rectF.round(p10);
        } else {
            p10 = y.m.p(eVar.d());
        }
        Rect rect = p10;
        f2 a11 = n0Var.s().g().e(eVar.d()).a();
        int e11 = eVar.e();
        int b10 = eVar.b();
        int q10 = n0Var.q() - c10;
        if (n0Var.w() != g10) {
            z10 = true;
        } else {
            z10 = false;
        }
        return new n0(e11, b10, a11, matrix, false, rect, q10, -1, z10);
    }

    public r0 e() {
        return this.f42447a;
    }

    public void i() {
        this.f42447a.release();
        y.l.d(new u0(this));
    }

    void l(n0 n0Var, Map<h0.e, n0> map) {
        n0Var.f(new s0(map));
    }

    public c m(b bVar) {
        y.l.a();
        this.f42450d = bVar;
        this.f42449c = new c();
        n0 b10 = bVar.b();
        for (h0.e eVar : bVar.a()) {
            this.f42449c.put(eVar, n(b10, eVar));
        }
        k(b10);
        j(b10, this.f42449c);
        l(b10, this.f42449c);
        return this.f42449c;
    }
}
