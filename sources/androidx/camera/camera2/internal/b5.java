package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import android.view.Surface;
import androidx.camera.camera2.internal.q4;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
/* compiled from: SynchronizedCaptureSessionStateCallbacks.java */
/* loaded from: classes.dex */
final class b5 extends q4.c {

    /* renamed from: a  reason: collision with root package name */
    private final List<q4.c> f2166a;

    b5(List<q4.c> list) {
        ArrayList arrayList = new ArrayList();
        this.f2166a = arrayList;
        arrayList.addAll(list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static q4.c w(q4.c... cVarArr) {
        return new b5(Arrays.asList(cVarArr));
    }

    @Override // androidx.camera.camera2.internal.q4.c
    public void o(q4 q4Var) {
        for (q4.c cVar : this.f2166a) {
            cVar.o(q4Var);
        }
    }

    @Override // androidx.camera.camera2.internal.q4.c
    public void p(q4 q4Var) {
        for (q4.c cVar : this.f2166a) {
            cVar.p(q4Var);
        }
    }

    @Override // androidx.camera.camera2.internal.q4.c
    public void q(q4 q4Var) {
        for (q4.c cVar : this.f2166a) {
            cVar.q(q4Var);
        }
    }

    @Override // androidx.camera.camera2.internal.q4.c
    public void r(q4 q4Var) {
        for (q4.c cVar : this.f2166a) {
            cVar.r(q4Var);
        }
    }

    @Override // androidx.camera.camera2.internal.q4.c
    public void s(q4 q4Var) {
        for (q4.c cVar : this.f2166a) {
            cVar.s(q4Var);
        }
    }

    @Override // androidx.camera.camera2.internal.q4.c
    public void t(q4 q4Var) {
        for (q4.c cVar : this.f2166a) {
            cVar.t(q4Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.camera.camera2.internal.q4.c
    public void u(q4 q4Var) {
        for (q4.c cVar : this.f2166a) {
            cVar.u(q4Var);
        }
    }

    @Override // androidx.camera.camera2.internal.q4.c
    public void v(q4 q4Var, Surface surface) {
        for (q4.c cVar : this.f2166a) {
            cVar.v(q4Var, surface);
        }
    }

    /* compiled from: SynchronizedCaptureSessionStateCallbacks.java */
    /* loaded from: classes.dex */
    static class a extends q4.c {

        /* renamed from: a  reason: collision with root package name */
        private final CameraCaptureSession.StateCallback f2167a;

        a(CameraCaptureSession.StateCallback stateCallback) {
            this.f2167a = stateCallback;
        }

        @Override // androidx.camera.camera2.internal.q4.c
        public void o(q4 q4Var) {
            this.f2167a.onActive(q4Var.l().c());
        }

        @Override // androidx.camera.camera2.internal.q4.c
        public void p(q4 q4Var) {
            q.e.a(this.f2167a, q4Var.l().c());
        }

        @Override // androidx.camera.camera2.internal.q4.c
        public void q(q4 q4Var) {
            this.f2167a.onClosed(q4Var.l().c());
        }

        @Override // androidx.camera.camera2.internal.q4.c
        public void r(q4 q4Var) {
            this.f2167a.onConfigureFailed(q4Var.l().c());
        }

        @Override // androidx.camera.camera2.internal.q4.c
        public void s(q4 q4Var) {
            this.f2167a.onConfigured(q4Var.l().c());
        }

        @Override // androidx.camera.camera2.internal.q4.c
        public void t(q4 q4Var) {
            this.f2167a.onReady(q4Var.l().c());
        }

        @Override // androidx.camera.camera2.internal.q4.c
        public void v(q4 q4Var, Surface surface) {
            q.b.a(this.f2167a, q4Var.l().c(), surface);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(List<CameraCaptureSession.StateCallback> list) {
            this(l2.a(list));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.camera.camera2.internal.q4.c
        public void u(q4 q4Var) {
        }
    }
}
