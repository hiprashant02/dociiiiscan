package q;

import android.hardware.camera2.CameraCaptureSession;
import q.h;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class r implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h.c f50688a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f50689b;

    public /* synthetic */ r(h.c cVar, CameraCaptureSession cameraCaptureSession) {
        this.f50688a = cVar;
        this.f50689b = cameraCaptureSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f50688a.i(this.f50689b);
    }
}
