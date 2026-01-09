package f0;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import androidx.camera.core.t2;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class f implements androidx.core.util.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ t f42347a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ t2 f42348b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SurfaceTexture f42349c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Surface f42350d;

    public /* synthetic */ f(t tVar, t2 t2Var, SurfaceTexture surfaceTexture, Surface surface) {
        this.f42347a = tVar;
        this.f42348b = t2Var;
        this.f42349c = surfaceTexture;
        this.f42350d = surface;
    }

    @Override // androidx.core.util.a
    public final void accept(Object obj) {
        this.f42347a.B(this.f42348b, this.f42349c, this.f42350d, (t2.g) obj);
    }
}
