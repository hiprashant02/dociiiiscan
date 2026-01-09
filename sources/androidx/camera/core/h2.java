package androidx.camera.core;

import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: SingleCloseImageProxy.java */
/* loaded from: classes.dex */
final class h2 extends f0 {

    /* renamed from: d  reason: collision with root package name */
    private final AtomicBoolean f2813d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h2(i1 i1Var) {
        super(i1Var);
        this.f2813d = new AtomicBoolean(false);
    }

    @Override // androidx.camera.core.f0, androidx.camera.core.i1, java.lang.AutoCloseable
    public void close() {
        if (!this.f2813d.getAndSet(true)) {
            super.close();
        }
    }
}
