package q;

import android.hardware.camera2.CameraDevice;
import android.os.Build;
import android.os.Handler;
import java.util.concurrent.Executor;
/* compiled from: CameraDeviceCompat.java */
/* loaded from: classes.dex */
public final class d0 {

    /* renamed from: a */
    private final a f50630a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CameraDeviceCompat.java */
    /* loaded from: classes.dex */
    public interface a {
        void a(r.f0 f0Var);
    }

    /* compiled from: CameraDeviceCompat.java */
    /* loaded from: classes.dex */
    public static final class b extends CameraDevice.StateCallback {

        /* renamed from: a */
        final CameraDevice.StateCallback f50631a;

        /* renamed from: b */
        private final Executor f50632b;

        public b(Executor executor, CameraDevice.StateCallback stateCallback) {
            this.f50632b = executor;
            this.f50631a = stateCallback;
        }

        public /* synthetic */ void e(CameraDevice cameraDevice) {
            this.f50631a.onClosed(cameraDevice);
        }

        public /* synthetic */ void f(CameraDevice cameraDevice) {
            this.f50631a.onDisconnected(cameraDevice);
        }

        public /* synthetic */ void g(CameraDevice cameraDevice, int i10) {
            this.f50631a.onError(cameraDevice, i10);
        }

        public /* synthetic */ void h(CameraDevice cameraDevice) {
            this.f50631a.onOpened(cameraDevice);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(CameraDevice cameraDevice) {
            this.f50632b.execute(new e0(this, cameraDevice));
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            this.f50632b.execute(new f0(this, cameraDevice));
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i10) {
            this.f50632b.execute(new h0(this, cameraDevice, i10));
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(CameraDevice cameraDevice) {
            this.f50632b.execute(new g0(this, cameraDevice));
        }
    }

    private d0(CameraDevice cameraDevice, Handler handler) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f50630a = new m0(cameraDevice);
        } else {
            this.f50630a = j0.e(cameraDevice, handler);
        }
    }

    public static d0 b(CameraDevice cameraDevice, Handler handler) {
        return new d0(cameraDevice, handler);
    }

    public void a(r.f0 f0Var) {
        this.f50630a.a(f0Var);
    }
}
