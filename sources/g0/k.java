package g0;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import androidx.camera.core.t2;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class k implements androidx.core.util.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o f42688a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SurfaceTexture f42689b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Surface f42690c;

    public /* synthetic */ k(o oVar, SurfaceTexture surfaceTexture, Surface surface) {
        this.f42688a = oVar;
        this.f42689b = surfaceTexture;
        this.f42690c = surface;
    }

    @Override // androidx.core.util.a
    public final void accept(Object obj) {
        this.f42688a.u(this.f42689b, this.f42690c, (t2.g) obj);
    }
}
