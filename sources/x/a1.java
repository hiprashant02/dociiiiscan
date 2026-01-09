package x;

import androidx.camera.core.ImageCaptureException;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class a1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f1 f54456a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ImageCaptureException f54457b;

    public /* synthetic */ a1(f1 f1Var, ImageCaptureException imageCaptureException) {
        this.f54456a = f1Var;
        this.f54457b = imageCaptureException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f54456a.r(this.f54457b);
    }
}
