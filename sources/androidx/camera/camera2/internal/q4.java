package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import androidx.camera.core.impl.DeferrableSurface;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
/* compiled from: SynchronizedCaptureSession.java */
/* loaded from: classes.dex */
public interface q4 {

    /* compiled from: SynchronizedCaptureSession.java */
    /* loaded from: classes.dex */
    public interface a {
        Executor a();

        r.f0 i(int i10, List<r.k> list, c cVar);

        com.google.common.util.concurrent.f<List<Surface>> j(List<DeferrableSurface> list, long j10);

        com.google.common.util.concurrent.f<Void> n(CameraDevice cameraDevice, r.f0 f0Var, List<DeferrableSurface> list);

        boolean stop();
    }

    /* compiled from: SynchronizedCaptureSession.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final Executor f2462a;

        /* renamed from: b  reason: collision with root package name */
        private final ScheduledExecutorService f2463b;

        /* renamed from: c  reason: collision with root package name */
        private final Handler f2464c;

        /* renamed from: d  reason: collision with root package name */
        private final e3 f2465d;

        /* renamed from: e  reason: collision with root package name */
        private final androidx.camera.core.impl.v1 f2466e;

        /* renamed from: f  reason: collision with root package name */
        private final androidx.camera.core.impl.v1 f2467f;

        /* JADX INFO: Access modifiers changed from: package-private */
        public b(Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler, e3 e3Var, androidx.camera.core.impl.v1 v1Var, androidx.camera.core.impl.v1 v1Var2) {
            this.f2462a = executor;
            this.f2463b = scheduledExecutorService;
            this.f2464c = handler;
            this.f2465d = e3Var;
            this.f2466e = v1Var;
            this.f2467f = v1Var2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public a a() {
            return new a5(this.f2466e, this.f2467f, this.f2465d, this.f2462a, this.f2463b, this.f2464c);
        }
    }

    void b();

    void c();

    void close();

    c d();

    void e();

    void f(int i10);

    CameraDevice g();

    int h(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback);

    int k(List<CaptureRequest> list, CameraCaptureSession.CaptureCallback captureCallback);

    q.h l();

    com.google.common.util.concurrent.f<Void> m();

    /* compiled from: SynchronizedCaptureSession.java */
    /* loaded from: classes.dex */
    public static abstract class c {
        /* JADX INFO: Access modifiers changed from: package-private */
        public void o(q4 q4Var) {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void p(q4 q4Var) {
        }

        public void q(q4 q4Var) {
        }

        public void r(q4 q4Var) {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void s(q4 q4Var) {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void t(q4 q4Var) {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void u(q4 q4Var) {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void v(q4 q4Var, Surface surface) {
        }
    }
}
