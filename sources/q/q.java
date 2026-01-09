package q;

import android.hardware.camera2.CameraCaptureSession;
import q.h;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class q implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h.c f50684a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f50685b;

    public /* synthetic */ q(h.c cVar, CameraCaptureSession cameraCaptureSession) {
        this.f50684a = cVar;
        this.f50685b = cameraCaptureSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f50684a.j(this.f50685b);
    }
}
