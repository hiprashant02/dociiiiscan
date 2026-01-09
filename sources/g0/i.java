package g0;

import androidx.camera.core.b0;
import androidx.concurrent.futures.c;
import java.util.Map;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o f42682a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ b0 f42683b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Map f42684c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ c.a f42685d;

    public /* synthetic */ i(o oVar, b0 b0Var, Map map, c.a aVar) {
        this.f42682a = oVar;
        this.f42683b = b0Var;
        this.f42684c = map;
        this.f42685d = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f42682a.s(this.f42683b, this.f42684c, this.f42685d);
    }
}
