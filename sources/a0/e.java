package a0;

import androidx.camera.core.v2;
/* compiled from: ImmutableZoomState.java */
/* loaded from: classes.dex */
public abstract class e implements v2 {
    public static v2 e(v2 v2Var) {
        return new a(v2Var.d(), v2Var.a(), v2Var.c(), v2Var.b());
    }

    @Override // androidx.camera.core.v2
    public abstract float a();

    @Override // androidx.camera.core.v2
    public abstract float b();

    @Override // androidx.camera.core.v2
    public abstract float c();

    @Override // androidx.camera.core.v2
    public abstract float d();
}
