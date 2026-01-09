package q;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import java.util.List;
import java.util.concurrent.Executor;
import q.h;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CameraCaptureSessionCompatBaseImpl.java */
/* loaded from: classes.dex */
public class z implements h.a {

    /* renamed from: a  reason: collision with root package name */
    final CameraCaptureSession f50709a;

    /* renamed from: b  reason: collision with root package name */
    final Object f50710b;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CameraCaptureSessionCompatBaseImpl.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        final Handler f50711a;

        a(Handler handler) {
            this.f50711a = handler;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public z(CameraCaptureSession cameraCaptureSession, Object obj) {
        this.f50709a = (CameraCaptureSession) androidx.core.util.i.g(cameraCaptureSession);
        this.f50710b = obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static h.a d(CameraCaptureSession cameraCaptureSession, Handler handler) {
        return new z(cameraCaptureSession, new a(handler));
    }

    @Override // q.h.a
    public CameraCaptureSession a() {
        return this.f50709a;
    }

    @Override // q.h.a
    public int b(List<CaptureRequest> list, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) {
        return this.f50709a.captureBurst(list, new h.b(executor, captureCallback), ((a) this.f50710b).f50711a);
    }

    @Override // q.h.a
    public int c(CaptureRequest captureRequest, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) {
        return this.f50709a.setRepeatingRequest(captureRequest, new h.b(executor, captureCallback), ((a) this.f50710b).f50711a);
    }
}
