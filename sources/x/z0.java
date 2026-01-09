package x;

import android.util.Log;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.f0;
import androidx.camera.core.i1;
import androidx.camera.core.n1;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Objects;
import x.f1;
/* compiled from: TakePictureManager.java */
/* loaded from: classes.dex */
public class z0 implements f0.a, f1.a {

    /* renamed from: b */
    final y f54603b;

    /* renamed from: c */
    z f54604c;

    /* renamed from: d */
    private t0 f54605d;

    /* renamed from: e */
    private final List<t0> f54606e;

    /* renamed from: a */
    final Deque<f1> f54602a = new ArrayDeque();

    /* renamed from: f */
    boolean f54607f = false;

    /* compiled from: TakePictureManager.java */
    /* loaded from: classes.dex */
    public class a implements z.c<Void> {

        /* renamed from: a */
        final /* synthetic */ l f54608a;

        a(l lVar) {
            z0.this = r1;
            this.f54608a = lVar;
        }

        @Override // z.c
        public void a(Throwable th2) {
            if (this.f54608a.b()) {
                return;
            }
            int f10 = this.f54608a.a().get(0).f();
            if (th2 instanceof ImageCaptureException) {
                z0.this.f54604c.j(b.c(f10, (ImageCaptureException) th2));
            } else {
                z0.this.f54604c.j(b.c(f10, new ImageCaptureException(2, "Failed to submit capture request", th2)));
            }
            z0.this.f54603b.c();
        }

        @Override // z.c
        /* renamed from: b */
        public void onSuccess(Void r12) {
            z0.this.f54603b.c();
        }
    }

    /* compiled from: TakePictureManager.java */
    /* loaded from: classes.dex */
    public static abstract class b {
        public static b c(int i10, ImageCaptureException imageCaptureException) {
            return new g(i10, imageCaptureException);
        }

        public abstract ImageCaptureException a();

        public abstract int b();
    }

    public z0(y yVar) {
        y.l.a();
        this.f54603b = yVar;
        this.f54606e = new ArrayList();
    }

    public /* synthetic */ void h() {
        this.f54605d = null;
        g();
    }

    public /* synthetic */ void i(t0 t0Var) {
        this.f54606e.remove(t0Var);
    }

    private com.google.common.util.concurrent.f<Void> n(l lVar) {
        y.l.a();
        this.f54603b.b();
        com.google.common.util.concurrent.f<Void> a10 = this.f54603b.a(lVar.a());
        z.n.j(a10, new a(lVar), androidx.camera.core.impl.utils.executor.a.d());
        return a10;
    }

    private void o(t0 t0Var) {
        androidx.core.util.i.i(!f());
        this.f54605d = t0Var;
        t0Var.n().addListener(new w0(this), androidx.camera.core.impl.utils.executor.a.a());
        this.f54606e.add(t0Var);
        t0Var.o().addListener(new x0(this, t0Var), androidx.camera.core.impl.utils.executor.a.a());
    }

    @Override // x.f1.a
    public void a(f1 f1Var) {
        y.l.a();
        n1.a("TakePictureManager", "Add a new request for retrying.");
        this.f54602a.addFirst(f1Var);
        g();
    }

    @Override // androidx.camera.core.f0.a
    public void b(i1 i1Var) {
        androidx.camera.core.impl.utils.executor.a.d().execute(new y0(this));
    }

    public void e() {
        y.l.a();
        ImageCaptureException imageCaptureException = new ImageCaptureException(3, "Camera is closed.", null);
        for (f1 f1Var : this.f54602a) {
            f1Var.x(imageCaptureException);
        }
        this.f54602a.clear();
        for (t0 t0Var : new ArrayList(this.f54606e)) {
            t0Var.k(imageCaptureException);
        }
    }

    boolean f() {
        if (this.f54605d != null) {
            return true;
        }
        return false;
    }

    public void g() {
        y.l.a();
        Log.d("TakePictureManager", "Issue the next TakePictureRequest.");
        if (f()) {
            Log.d("TakePictureManager", "There is already a request in-flight.");
        } else if (this.f54607f) {
            Log.d("TakePictureManager", "The class is paused.");
        } else if (this.f54604c.h() == 0) {
            Log.d("TakePictureManager", "Too many acquire images. Close image to be able to process next.");
        } else {
            f1 poll = this.f54602a.poll();
            if (poll == null) {
                Log.d("TakePictureManager", "No new request.");
                return;
            }
            t0 t0Var = new t0(poll, this);
            o(t0Var);
            androidx.core.util.d<l, q0> e10 = this.f54604c.e(poll, t0Var, t0Var.n());
            l lVar = e10.f4785a;
            Objects.requireNonNull(lVar);
            q0 q0Var = e10.f4786b;
            Objects.requireNonNull(q0Var);
            this.f54604c.m(q0Var);
            t0Var.t(n(lVar));
        }
    }

    public void j(f1 f1Var) {
        y.l.a();
        this.f54602a.offer(f1Var);
        g();
    }

    public void k() {
        y.l.a();
        this.f54607f = true;
        t0 t0Var = this.f54605d;
        if (t0Var != null) {
            t0Var.l();
        }
    }

    public void l() {
        y.l.a();
        this.f54607f = false;
        g();
    }

    public void m(z zVar) {
        y.l.a();
        this.f54604c = zVar;
        zVar.k(this);
    }
}
