package q;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import q.h;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class l implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h.b f50659a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f50660b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ CaptureRequest f50661c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ CaptureResult f50662d;

    public /* synthetic */ l(h.b bVar, CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult) {
        this.f50659a = bVar;
        this.f50660b = cameraCaptureSession;
        this.f50661c = captureRequest;
        this.f50662d = captureResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f50659a.k(this.f50660b, this.f50661c, this.f50662d);
    }
}
