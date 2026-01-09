package q;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import q.h;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class o implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h.b f50675a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f50676b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ CaptureRequest f50677c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ CaptureFailure f50678d;

    public /* synthetic */ o(h.b bVar, CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
        this.f50675a = bVar;
        this.f50676b = cameraCaptureSession;
        this.f50677c = captureRequest;
        this.f50678d = captureFailure;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f50675a.j(this.f50676b, this.f50677c, this.f50678d);
    }
}
