package androidx.camera.core;

import androidx.camera.core.f0;
import androidx.camera.core.t0;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ImageAnalysisNonBlockingAnalyzer.java */
/* loaded from: classes.dex */
public final class t0 extends r0 {

    /* renamed from: t  reason: collision with root package name */
    final Executor f3333t;

    /* renamed from: u  reason: collision with root package name */
    private final Object f3334u = new Object();

    /* renamed from: v  reason: collision with root package name */
    i1 f3335v;

    /* renamed from: w  reason: collision with root package name */
    private b f3336w;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ImageAnalysisNonBlockingAnalyzer.java */
    /* loaded from: classes.dex */
    public static class b extends f0 {

        /* renamed from: d  reason: collision with root package name */
        final WeakReference<t0> f3339d;

        b(i1 i1Var, t0 t0Var) {
            super(i1Var);
            this.f3339d = new WeakReference<>(t0Var);
            b(new f0.a() { // from class: androidx.camera.core.u0
                @Override // androidx.camera.core.f0.a
                public final void b(i1 i1Var2) {
                    t0.b.this.n(i1Var2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void n(i1 i1Var) {
            final t0 t0Var = this.f3339d.get();
            if (t0Var != null) {
                t0Var.f3333t.execute(new Runnable() { // from class: androidx.camera.core.v0
                    @Override // java.lang.Runnable
                    public final void run() {
                        t0.this.z();
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public t0(Executor executor) {
        this.f3333t = executor;
    }

    @Override // androidx.camera.core.r0
    i1 d(androidx.camera.core.impl.y0 y0Var) {
        return y0Var.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.camera.core.r0
    public void g() {
        synchronized (this.f3334u) {
            i1 i1Var = this.f3335v;
            if (i1Var != null) {
                i1Var.close();
                this.f3335v = null;
            }
        }
    }

    @Override // androidx.camera.core.r0
    void o(i1 i1Var) {
        synchronized (this.f3334u) {
            if (!this.f3321s) {
                i1Var.close();
            } else if (this.f3336w != null) {
                if (i1Var.Q0().a() <= this.f3336w.Q0().a()) {
                    i1Var.close();
                } else {
                    i1 i1Var2 = this.f3335v;
                    if (i1Var2 != null) {
                        i1Var2.close();
                    }
                    this.f3335v = i1Var;
                }
            } else {
                b bVar = new b(i1Var, this);
                this.f3336w = bVar;
                z.n.j(e(bVar), new a(bVar), androidx.camera.core.impl.utils.executor.a.a());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void z() {
        synchronized (this.f3334u) {
            this.f3336w = null;
            i1 i1Var = this.f3335v;
            if (i1Var != null) {
                this.f3335v = null;
                o(i1Var);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ImageAnalysisNonBlockingAnalyzer.java */
    /* loaded from: classes.dex */
    public class a implements z.c<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f3337a;

        a(b bVar) {
            this.f3337a = bVar;
        }

        @Override // z.c
        public void a(Throwable th2) {
            this.f3337a.close();
        }

        @Override // z.c
        /* renamed from: b */
        public void onSuccess(Void r12) {
        }
    }
}
