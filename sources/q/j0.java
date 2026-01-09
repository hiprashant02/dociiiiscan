package q;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.InputConfiguration;
import android.os.Handler;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import java.util.List;
import q.h;
import q.n0;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CameraDeviceCompatApi24Impl.java */
/* loaded from: classes.dex */
public class j0 extends i0 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public j0(CameraDevice cameraDevice, Object obj) {
        super(cameraDevice, obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static j0 e(CameraDevice cameraDevice, Handler handler) {
        return new j0(cameraDevice, new n0.a(handler));
    }

    @Override // q.d0.a
    public void a(r.f0 f0Var) {
        n0.c(this.f50672a, f0Var);
        h.c cVar = new h.c(f0Var.a(), f0Var.e());
        List<r.k> c10 = f0Var.c();
        Handler handler = ((n0.a) androidx.core.util.i.g((n0.a) this.f50673b)).f50674a;
        r.j b10 = f0Var.b();
        try {
            if (b10 != null) {
                InputConfiguration inputConfiguration = (InputConfiguration) b10.a();
                androidx.core.util.i.g(inputConfiguration);
                this.f50672a.createReprocessableCaptureSessionByConfigurations(inputConfiguration, r.f0.h(c10), cVar, handler);
            } else if (f0Var.d() == 1) {
                this.f50672a.createConstrainedHighSpeedCaptureSession(n0.d(c10), cVar, handler);
            } else {
                this.f50672a.createCaptureSessionByOutputConfigurations(r.f0.h(c10), cVar, handler);
            }
        } catch (CameraAccessException e10) {
            throw CameraAccessExceptionCompat.e(e10);
        }
    }
}
