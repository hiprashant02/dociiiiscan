package f0;

import androidx.camera.core.ProcessingException;
import androidx.camera.core.i2;
import androidx.camera.core.j2;
import androidx.camera.core.n1;
import androidx.camera.core.t2;
import java.util.Objects;
import java.util.concurrent.Executor;
/* compiled from: SurfaceProcessorWithExecutor.java */
/* loaded from: classes.dex */
public class y0 implements r0 {

    /* renamed from: a */
    private final j2 f42465a;

    /* renamed from: b */
    private final Executor f42466b;

    /* renamed from: c */
    private final androidx.core.util.a<Throwable> f42467c;

    public y0(androidx.camera.core.o oVar) {
        j2 f10 = oVar.f();
        Objects.requireNonNull(f10);
        this.f42465a = f10;
        this.f42466b = oVar.c();
        this.f42467c = oVar.b();
    }

    public /* synthetic */ void f(t2 t2Var) {
        try {
            this.f42465a.a(t2Var);
        } catch (ProcessingException e10) {
            n1.d("SurfaceProcessor", "Failed to setup SurfaceProcessor input.", e10);
            this.f42467c.accept(e10);
        }
    }

    public /* synthetic */ void g(i2 i2Var) {
        try {
            this.f42465a.c(i2Var);
        } catch (ProcessingException e10) {
            n1.d("SurfaceProcessor", "Failed to setup SurfaceProcessor output.", e10);
            this.f42467c.accept(e10);
        }
    }

    @Override // androidx.camera.core.j2
    public void a(t2 t2Var) {
        this.f42466b.execute(new w0(this, t2Var));
    }

    @Override // f0.r0
    public com.google.common.util.concurrent.f<Void> b(int i10, int i11) {
        return z.n.n(new Exception("Snapshot not supported by external SurfaceProcessor"));
    }

    @Override // androidx.camera.core.j2
    public void c(i2 i2Var) {
        this.f42466b.execute(new x0(this, i2Var));
    }

    @Override // f0.r0
    public void release() {
    }
}
