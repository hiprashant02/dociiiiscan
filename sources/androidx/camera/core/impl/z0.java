package androidx.camera.core.impl;

import android.util.Size;
import android.view.Surface;
/* compiled from: ImmediateSurface.java */
/* loaded from: classes.dex */
public final class z0 extends DeferrableSurface {

    /* renamed from: o  reason: collision with root package name */
    private final Surface f3144o;

    public z0(Surface surface, Size size, int i10) {
        super(size, i10);
        this.f3144o = surface;
    }

    @Override // androidx.camera.core.impl.DeferrableSurface
    public com.google.common.util.concurrent.f<Surface> r() {
        return z.n.p(this.f3144o);
    }

    public z0(Surface surface) {
        this.f3144o = surface;
    }
}
