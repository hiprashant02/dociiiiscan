package androidx.camera.core.impl;

import android.view.Surface;
/* compiled from: SessionProcessorSurface.java */
/* loaded from: classes.dex */
public final class d2 extends DeferrableSurface {

    /* renamed from: o  reason: collision with root package name */
    private final Surface f2903o;

    /* renamed from: p  reason: collision with root package name */
    private final int f2904p;

    @Override // androidx.camera.core.impl.DeferrableSurface
    public com.google.common.util.concurrent.f<Surface> r() {
        return z.n.p(this.f2903o);
    }

    public int t() {
        return this.f2904p;
    }
}
