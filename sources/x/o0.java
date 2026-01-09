package x;

import androidx.camera.core.ImageCaptureException;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class o0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ q0 f54520a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ImageCaptureException f54521b;

    public /* synthetic */ o0(q0 q0Var, ImageCaptureException imageCaptureException) {
        this.f54520a = q0Var;
        this.f54521b = imageCaptureException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f54520a.s(this.f54521b);
    }
}
