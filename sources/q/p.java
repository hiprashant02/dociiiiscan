package q;

import android.hardware.camera2.CameraCaptureSession;
import q.h;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class p implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h.c f50680a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f50681b;

    public /* synthetic */ p(h.c cVar, CameraCaptureSession cameraCaptureSession) {
        this.f50680a = cVar;
        this.f50681b = cameraCaptureSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f50680a.l(this.f50681b);
    }
}
