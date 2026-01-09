package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.core.impl.CameraCaptureFailure;
/* compiled from: CaptureCallbackAdapter.java */
/* loaded from: classes.dex */
final class r2 extends CameraCaptureSession.CaptureCallback {

    /* renamed from: a  reason: collision with root package name */
    private final androidx.camera.core.impl.m f2473a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public r2(androidx.camera.core.impl.m mVar) {
        if (mVar != null) {
            this.f2473a = mVar;
            return;
        }
        throw new NullPointerException("cameraCaptureCallback is null");
    }

    private int a(CaptureRequest captureRequest) {
        Integer num;
        if (!(captureRequest.getTag() instanceof androidx.camera.core.impl.i2) || (num = (Integer) ((androidx.camera.core.impl.i2) captureRequest.getTag()).d("CAPTURE_CONFIG_ID_KEY")) == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        androidx.camera.core.impl.i2 b10;
        super.onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
        Object tag = captureRequest.getTag();
        if (tag != null) {
            androidx.core.util.i.b(tag instanceof androidx.camera.core.impl.i2, "The tagBundle object from the CaptureResult is not a TagBundle object.");
            b10 = (androidx.camera.core.impl.i2) tag;
        } else {
            b10 = androidx.camera.core.impl.i2.b();
        }
        this.f2473a.b(a(captureRequest), new h(b10, totalCaptureResult));
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
        super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
        this.f2473a.c(a(captureRequest), new CameraCaptureFailure(CameraCaptureFailure.Reason.ERROR));
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j10, long j11) {
        super.onCaptureStarted(cameraCaptureSession, captureRequest, j10, j11);
        this.f2473a.e(a(captureRequest));
    }
}
