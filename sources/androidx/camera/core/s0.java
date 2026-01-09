package androidx.camera.core;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ImageAnalysisBlockingAnalyzer.java */
/* loaded from: classes.dex */
public final class s0 extends r0 {
    @Override // androidx.camera.core.r0
    i1 d(androidx.camera.core.impl.y0 y0Var) {
        return y0Var.h();
    }

    @Override // androidx.camera.core.r0
    void o(i1 i1Var) {
        z.n.j(e(i1Var), new a(i1Var), androidx.camera.core.impl.utils.executor.a.a());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.camera.core.r0
    public void g() {
    }

    /* compiled from: ImageAnalysisBlockingAnalyzer.java */
    /* loaded from: classes.dex */
    class a implements z.c<Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ i1 f3328a;

        a(i1 i1Var) {
            this.f3328a = i1Var;
        }

        @Override // z.c
        public void a(Throwable th2) {
            this.f3328a.close();
        }

        @Override // z.c
        /* renamed from: b */
        public void onSuccess(Void r12) {
        }
    }
}
