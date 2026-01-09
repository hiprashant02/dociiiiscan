package q;

import android.hardware.camera2.CameraDevice;
import q.d0;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class f0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d0.b f50635a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraDevice f50636b;

    public /* synthetic */ f0(d0.b bVar, CameraDevice cameraDevice) {
        this.f50635a = bVar;
        this.f50636b = cameraDevice;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f50635a.f(this.f50636b);
    }
}
