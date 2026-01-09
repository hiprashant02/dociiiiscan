package g0;

import androidx.camera.core.impl.CameraInternal;
import f0.n0;
import java.util.Map;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class q implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r f42706a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CameraInternal f42707b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ CameraInternal f42708c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ n0 f42709d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ n0 f42710e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Map.Entry f42711f;

    public /* synthetic */ q(r rVar, CameraInternal cameraInternal, CameraInternal cameraInternal2, n0 n0Var, n0 n0Var2, Map.Entry entry) {
        this.f42706a = rVar;
        this.f42707b = cameraInternal;
        this.f42708c = cameraInternal2;
        this.f42709d = n0Var;
        this.f42710e = n0Var2;
        this.f42711f = entry;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f42706a.e(this.f42707b, this.f42708c, this.f42709d, this.f42710e, this.f42711f);
    }
}
