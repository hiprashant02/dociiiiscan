package q;

import android.hardware.camera2.CameraCaptureSession;
import q.h;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class k implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h.b f50655a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f50656b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f50657c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ long f50658d;

    public /* synthetic */ k(h.b bVar, CameraCaptureSession cameraCaptureSession, int i10, long j10) {
        this.f50655a = bVar;
        this.f50656b = cameraCaptureSession;
        this.f50657c = i10;
        this.f50658d = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f50655a.m(this.f50656b, this.f50657c, this.f50658d);
    }
}
