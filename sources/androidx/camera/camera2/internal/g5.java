package androidx.camera.camera2.internal;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.camera2.internal.v;
import androidx.camera.core.CameraControl;
import androidx.concurrent.futures.c;
import androidx.lifecycle.LiveData;
import java.util.Objects;
import java.util.concurrent.Executor;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TorchControl.java */
/* loaded from: classes.dex */
public final class g5 {

    /* renamed from: a  reason: collision with root package name */
    private final v f2292a;

    /* renamed from: b  reason: collision with root package name */
    private final androidx.lifecycle.t<Integer> f2293b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f2294c;

    /* renamed from: d  reason: collision with root package name */
    private final Executor f2295d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f2296e;

    /* renamed from: f  reason: collision with root package name */
    c.a<Void> f2297f;

    /* renamed from: g  reason: collision with root package name */
    boolean f2298g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g5(v vVar, q.c0 c0Var, Executor executor) {
        this.f2292a = vVar;
        this.f2295d = executor;
        Objects.requireNonNull(c0Var);
        this.f2294c = t.g.a(new w0(c0Var));
        this.f2293b = new androidx.lifecycle.t<>(0);
        vVar.w(new v.c() { // from class: androidx.camera.camera2.internal.e5
            @Override // androidx.camera.camera2.internal.v.c
            public final boolean a(TotalCaptureResult totalCaptureResult) {
                boolean i10;
                i10 = g5.this.i(totalCaptureResult);
                return i10;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object h(final boolean z10, final c.a aVar) {
        this.f2295d.execute(new Runnable() { // from class: androidx.camera.camera2.internal.f5
            @Override // java.lang.Runnable
            public final void run() {
                g5.this.g(aVar, z10);
            }
        });
        return "enableTorch: " + z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean i(TotalCaptureResult totalCaptureResult) {
        boolean z10;
        if (this.f2297f != null) {
            Integer num = (Integer) totalCaptureResult.getRequest().get(CaptureRequest.FLASH_MODE);
            if (num != null && num.intValue() == 2) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10 == this.f2298g) {
                this.f2297f.c(null);
                this.f2297f = null;
            }
        }
        return false;
    }

    private <T> void k(androidx.lifecycle.t<T> tVar, T t10) {
        if (y.l.c()) {
            tVar.o(t10);
        } else {
            tVar.m(t10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.google.common.util.concurrent.f<Void> d(final boolean z10) {
        if (!this.f2294c) {
            androidx.camera.core.n1.a("TorchControl", "Unable to enableTorch due to there is no flash unit.");
            return z.n.n(new IllegalStateException("No flash unit"));
        }
        k(this.f2293b, Integer.valueOf(z10 ? 1 : 0));
        return androidx.concurrent.futures.c.a(new c.InterfaceC0040c() { // from class: androidx.camera.camera2.internal.d5
            @Override // androidx.concurrent.futures.c.InterfaceC0040c
            public final Object a(c.a aVar) {
                Object h10;
                h10 = g5.this.h(z10, aVar);
                return h10;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void g(c.a<Void> aVar, boolean z10) {
        if (!this.f2294c) {
            if (aVar != null) {
                aVar.f(new IllegalStateException("No flash unit"));
            }
        } else if (!this.f2296e) {
            k(this.f2293b, 0);
            if (aVar != null) {
                aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
            }
        } else {
            this.f2298g = z10;
            this.f2292a.z(z10);
            k(this.f2293b, Integer.valueOf(z10 ? 1 : 0));
            c.a<Void> aVar2 = this.f2297f;
            if (aVar2 != null) {
                aVar2.f(new CameraControl.OperationCanceledException("There is a new enableTorch being set"));
            }
            this.f2297f = aVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LiveData<Integer> f() {
        return this.f2293b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j(boolean z10) {
        if (this.f2296e == z10) {
            return;
        }
        this.f2296e = z10;
        if (!z10) {
            if (this.f2298g) {
                this.f2298g = false;
                this.f2292a.z(false);
                k(this.f2293b, 0);
            }
            c.a<Void> aVar = this.f2297f;
            if (aVar != null) {
                aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
                this.f2297f = null;
            }
        }
    }
}
