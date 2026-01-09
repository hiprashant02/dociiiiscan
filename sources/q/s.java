package q;

import android.hardware.camera2.CameraCaptureSession;
import q.h;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class s implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h.c f50696a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f50697b;

    public /* synthetic */ s(h.c cVar, CameraCaptureSession cameraCaptureSession) {
        this.f50696a = cVar;
        this.f50697b = cameraCaptureSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f50696a.h(this.f50697b);
    }
}
