package x;

import android.util.Size;
import androidx.camera.core.f0;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.g0;
import androidx.camera.core.internal.utils.ImageUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import x.v;
import x.z0;
/* compiled from: ImagePipeline.java */
/* loaded from: classes.dex */
public class z {

    /* renamed from: f  reason: collision with root package name */
    private static int f54595f;

    /* renamed from: g  reason: collision with root package name */
    static final d0.b f54596g = new d0.b();

    /* renamed from: a  reason: collision with root package name */
    private final androidx.camera.core.impl.v0 f54597a;

    /* renamed from: b  reason: collision with root package name */
    private final androidx.camera.core.impl.g0 f54598b;

    /* renamed from: c  reason: collision with root package name */
    private final v f54599c;

    /* renamed from: d  reason: collision with root package name */
    private final p0 f54600d;

    /* renamed from: e  reason: collision with root package name */
    private final v.c f54601e;

    public z(androidx.camera.core.impl.v0 v0Var, Size size, androidx.camera.core.o oVar, boolean z10, Size size2, int i10) {
        f0.y yVar;
        y.l.a();
        this.f54597a = v0Var;
        this.f54598b = g0.a.j(v0Var).h();
        v vVar = new v();
        this.f54599c = vVar;
        Executor d02 = v0Var.d0(androidx.camera.core.impl.utils.executor.a.c());
        Objects.requireNonNull(d02);
        Executor executor = d02;
        if (oVar != null) {
            yVar = new f0.y(oVar);
        } else {
            yVar = null;
        }
        p0 p0Var = new p0(executor, yVar);
        this.f54600d = p0Var;
        v.c m10 = v.c.m(size, v0Var.n(), i(), z10, v0Var.c0(), size2, i10);
        this.f54601e = m10;
        p0Var.x(vVar.v(m10));
    }

    private l b(int i10, androidx.camera.core.impl.f0 f0Var, f1 f1Var, v0 v0Var) {
        ArrayList arrayList = new ArrayList();
        String valueOf = String.valueOf(f0Var.hashCode());
        List<androidx.camera.core.impl.h0> a10 = f0Var.a();
        Objects.requireNonNull(a10);
        for (androidx.camera.core.impl.h0 h0Var : a10) {
            g0.a aVar = new g0.a();
            aVar.u(this.f54598b.k());
            aVar.e(this.f54598b.g());
            aVar.a(f1Var.p());
            aVar.f(this.f54601e.k());
            aVar.s(l());
            if (ImageUtil.j(this.f54601e.d())) {
                if (f54596g.a()) {
                    aVar.d(androidx.camera.core.impl.g0.f2936i, Integer.valueOf(f1Var.n()));
                }
                aVar.d(androidx.camera.core.impl.g0.f2937j, Integer.valueOf(g(f1Var)));
            }
            aVar.e(h0Var.a().g());
            aVar.g(valueOf, Integer.valueOf(h0Var.getId()));
            aVar.q(i10);
            aVar.c(this.f54601e.a());
            arrayList.add(aVar.h());
        }
        return new l(arrayList, v0Var);
    }

    private androidx.camera.core.impl.f0 c() {
        androidx.camera.core.impl.f0 Y = this.f54597a.Y(androidx.camera.core.z.b());
        Objects.requireNonNull(Y);
        return Y;
    }

    private q0 d(int i10, androidx.camera.core.impl.f0 f0Var, f1 f1Var, v0 v0Var, com.google.common.util.concurrent.f<Void> fVar) {
        return new q0(f0Var, f1Var.m(), f1Var.i(), f1Var.n(), f1Var.k(), f1Var.o(), v0Var, fVar, i10);
    }

    private int i() {
        Integer num = (Integer) this.f54597a.g(androidx.camera.core.impl.v0.M, null);
        if (num != null) {
            return num.intValue();
        }
        Integer num2 = (Integer) this.f54597a.g(androidx.camera.core.impl.w0.f3122l, null);
        if (num2 != null && num2.intValue() == 4101) {
            return 4101;
        }
        return 256;
    }

    private boolean l() {
        if (this.f54601e.h() != null) {
            return true;
        }
        return false;
    }

    public void a() {
        y.l.a();
        this.f54599c.r();
        this.f54600d.v();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public androidx.core.util.d<l, q0> e(f1 f1Var, v0 v0Var, com.google.common.util.concurrent.f<Void> fVar) {
        y.l.a();
        androidx.camera.core.impl.f0 c10 = c();
        int i10 = f54595f;
        f54595f = i10 + 1;
        return new androidx.core.util.d<>(b(i10, c10, f1Var, v0Var), d(i10, c10, f1Var, v0Var, fVar));
    }

    public SessionConfig.b f(Size size) {
        SessionConfig.b p10 = SessionConfig.b.p(this.f54597a, size);
        p10.h(this.f54601e.k());
        if (this.f54601e.h() != null) {
            p10.v(this.f54601e.h());
        }
        return p10;
    }

    int g(f1 f1Var) {
        boolean z10;
        if (f1Var.l() != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean h10 = y.m.h(f1Var.i(), this.f54601e.j());
        if (z10 && h10) {
            if (f1Var.h() == 0) {
                return 100;
            }
            return 95;
        }
        return f1Var.k();
    }

    public int h() {
        y.l.a();
        return this.f54599c.h();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j(z0.b bVar) {
        y.l.a();
        this.f54601e.b().accept(bVar);
    }

    public void k(f0.a aVar) {
        y.l.a();
        this.f54599c.u(aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m(q0 q0Var) {
        y.l.a();
        this.f54601e.i().accept(q0Var);
    }
}
