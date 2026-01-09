package q;

import android.hardware.camera2.CameraCaptureSession;
import android.view.Surface;
import q.h;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class v implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h.c f50702a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f50703b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Surface f50704c;

    public /* synthetic */ v(h.c cVar, CameraCaptureSession cameraCaptureSession, Surface surface) {
        this.f50702a = cVar;
        this.f50703b = cameraCaptureSession;
        this.f50704c = surface;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f50702a.n(this.f50703b, this.f50704c);
    }
}
