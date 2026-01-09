package q;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import q.h;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class m implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h.b f50663a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f50664b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ CaptureRequest f50665c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ TotalCaptureResult f50666d;

    public /* synthetic */ m(h.b bVar, CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        this.f50663a = bVar;
        this.f50664b = cameraCaptureSession;
        this.f50665c = captureRequest;
        this.f50666d = totalCaptureResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f50663a.i(this.f50664b, this.f50665c, this.f50666d);
    }
}
