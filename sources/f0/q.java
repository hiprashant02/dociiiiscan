package f0;

import androidx.concurrent.futures.c;
import java.util.Map;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class q implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ t f42405a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ androidx.camera.core.b0 f42406b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Map f42407c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ c.a f42408d;

    public /* synthetic */ q(t tVar, androidx.camera.core.b0 b0Var, Map map, c.a aVar) {
        this.f42405a = tVar;
        this.f42406b = b0Var;
        this.f42407c = map;
        this.f42408d = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f42405a.z(this.f42406b, this.f42407c, this.f42408d);
    }
}
