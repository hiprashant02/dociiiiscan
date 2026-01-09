package q;

import android.hardware.camera2.CameraDevice;
import q.d0;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class e0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d0.b f50633a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraDevice f50634b;

    public /* synthetic */ e0(d0.b bVar, CameraDevice cameraDevice) {
        this.f50633a = bVar;
        this.f50634b = cameraDevice;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d0.b.d(this.f50633a, this.f50634b);
    }
}
