package q;

import android.hardware.camera2.CameraDevice;
import q.d0;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class g0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d0.b f50637a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraDevice f50638b;

    public /* synthetic */ g0(d0.b bVar, CameraDevice cameraDevice) {
        this.f50637a = bVar;
        this.f50638b = cameraDevice;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f50637a.h(this.f50638b);
    }
}
