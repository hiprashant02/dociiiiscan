package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
/* compiled from: CaptureCallbackContainer.java */
/* loaded from: classes.dex */
final class s2 extends androidx.camera.core.impl.m {

    /* renamed from: a  reason: collision with root package name */
    private final CameraCaptureSession.CaptureCallback f2496a;

    private s2(CameraCaptureSession.CaptureCallback captureCallback) {
        if (captureCallback != null) {
            this.f2496a = captureCallback;
            return;
        }
        throw new NullPointerException("captureCallback is null");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static s2 f(CameraCaptureSession.CaptureCallback captureCallback) {
        return new s2(captureCallback);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CameraCaptureSession.CaptureCallback g() {
        return this.f2496a;
    }
}
