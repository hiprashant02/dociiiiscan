package f0;

import androidx.camera.core.impl.DeferrableSurface;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class f0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DeferrableSurface f42351a;

    public /* synthetic */ f0(DeferrableSurface deferrableSurface) {
        this.f42351a = deferrableSurface;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f42351a.d();
    }
}
