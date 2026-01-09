package f0;

import androidx.camera.core.impl.DeferrableSurface;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class m0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DeferrableSurface f42375a;

    public /* synthetic */ m0(DeferrableSurface deferrableSurface) {
        this.f42375a = deferrableSurface;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f42375a.e();
    }
}
