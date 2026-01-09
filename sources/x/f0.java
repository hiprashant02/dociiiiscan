package x;

import android.util.Pair;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.g2;
import androidx.camera.core.i1;
import androidx.camera.core.impl.i2;
import androidx.camera.core.impl.y0;
import java.util.concurrent.Executor;
/* compiled from: NoMetadataImageReader.java */
/* loaded from: classes.dex */
public class f0 implements androidx.camera.core.impl.y0 {

    /* renamed from: a */
    private final androidx.camera.core.impl.y0 f54487a;

    /* renamed from: b */
    private q0 f54488b;

    public f0(androidx.camera.core.impl.y0 y0Var) {
        this.f54487a = y0Var;
    }

    private i1 k(i1 i1Var) {
        i2 a10;
        if (i1Var == null) {
            return null;
        }
        if (this.f54488b == null) {
            a10 = i2.b();
        } else {
            a10 = i2.a(new Pair(this.f54488b.i(), this.f54488b.h().get(0)));
        }
        this.f54488b = null;
        return new g2(i1Var, new Size(i1Var.getWidth(), i1Var.getHeight()), new a0.b(new j0.m(a10, i1Var.Q0().a())));
    }

    public /* synthetic */ void l(y0.a aVar, androidx.camera.core.impl.y0 y0Var) {
        aVar.a(this);
    }

    @Override // androidx.camera.core.impl.y0
    public Surface a() {
        return this.f54487a.a();
    }

    @Override // androidx.camera.core.impl.y0
    public i1 c() {
        return k(this.f54487a.c());
    }

    @Override // androidx.camera.core.impl.y0
    public void close() {
        this.f54487a.close();
    }

    @Override // androidx.camera.core.impl.y0
    public int d() {
        return this.f54487a.d();
    }

    @Override // androidx.camera.core.impl.y0
    public void e() {
        this.f54487a.e();
    }

    @Override // androidx.camera.core.impl.y0
    public int f() {
        return this.f54487a.f();
    }

    @Override // androidx.camera.core.impl.y0
    public void g(y0.a aVar, Executor executor) {
        this.f54487a.g(new e0(this, aVar), executor);
    }

    @Override // androidx.camera.core.impl.y0
    public int getHeight() {
        return this.f54487a.getHeight();
    }

    @Override // androidx.camera.core.impl.y0
    public int getWidth() {
        return this.f54487a.getWidth();
    }

    @Override // androidx.camera.core.impl.y0
    public i1 h() {
        return k(this.f54487a.h());
    }

    public void i(q0 q0Var) {
        boolean z10;
        if (this.f54488b == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        androidx.core.util.i.j(z10, "Pending request should be null");
        this.f54488b = q0Var;
    }

    public void j() {
        this.f54488b = null;
    }
}
