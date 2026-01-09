package q;

import android.hardware.camera2.CameraDevice;
import q.d0;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class h0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d0.b f50644a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraDevice f50645b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f50646c;

    public /* synthetic */ h0(d0.b bVar, CameraDevice cameraDevice, int i10) {
        this.f50644a = bVar;
        this.f50645b = cameraDevice;
        this.f50646c = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f50644a.g(this.f50645b, this.f50646c);
    }
}
