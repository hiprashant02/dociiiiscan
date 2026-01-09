package q;

import android.hardware.camera2.CameraCaptureSession;
/* compiled from: ApiCompat.java */
/* loaded from: classes.dex */
public class e {
    public static void a(CameraCaptureSession.StateCallback stateCallback, CameraCaptureSession cameraCaptureSession) {
        stateCallback.onCaptureQueueEmpty(cameraCaptureSession);
    }
}
