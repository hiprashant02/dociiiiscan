package q;

import android.hardware.camera2.CameraCaptureSession;
import q.h;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class t implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h.c f50698a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f50699b;

    public /* synthetic */ t(h.c cVar, CameraCaptureSession cameraCaptureSession) {
        this.f50698a = cVar;
        this.f50699b = cameraCaptureSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f50698a.k(this.f50699b);
    }
}
