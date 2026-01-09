package q;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.view.Surface;
import q.h;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h.b f50650a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f50651b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ CaptureRequest f50652c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Surface f50653d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ long f50654e;

    public /* synthetic */ j(h.b bVar, CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, Surface surface, long j10) {
        this.f50650a = bVar;
        this.f50651b = cameraCaptureSession;
        this.f50652c = captureRequest;
        this.f50653d = surface;
        this.f50654e = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f50650a.h(this.f50651b, this.f50652c, this.f50653d, this.f50654e);
    }
}
