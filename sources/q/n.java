package q;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import q.h;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class n implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h.b f50667a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f50668b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ CaptureRequest f50669c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ long f50670d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ long f50671e;

    public /* synthetic */ n(h.b bVar, CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j10, long j11) {
        this.f50667a = bVar;
        this.f50668b = cameraCaptureSession;
        this.f50669c = captureRequest;
        this.f50670d = j10;
        this.f50671e = j11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f50667a.n(this.f50668b, this.f50669c, this.f50670d, this.f50671e);
    }
}
