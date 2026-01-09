package androidx.camera.camera2.internal;

import android.hardware.camera2.CaptureFailure;
import androidx.camera.core.impl.CameraCaptureFailure;
/* compiled from: Camera2CameraCaptureFailure.java */
/* loaded from: classes.dex */
public final class g extends CameraCaptureFailure {

    /* renamed from: b  reason: collision with root package name */
    private final CaptureFailure f2264b;

    public g(CameraCaptureFailure.Reason reason, CaptureFailure captureFailure) {
        super(reason);
        this.f2264b = captureFailure;
    }

    @Override // androidx.camera.core.impl.CameraCaptureFailure
    public Object a() {
        return this.f2264b;
    }
}
