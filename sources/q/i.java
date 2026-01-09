package q;

import android.hardware.camera2.CameraCaptureSession;
import q.h;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h.b f50647a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f50648b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f50649c;

    public /* synthetic */ i(h.b bVar, CameraCaptureSession cameraCaptureSession, int i10) {
        this.f50647a = bVar;
        this.f50648b = cameraCaptureSession;
        this.f50649c = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h.b.c(this.f50647a, this.f50648b, this.f50649c);
    }
}
