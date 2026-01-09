package f0;

import android.view.Surface;
import androidx.camera.core.i2;
import f0.n0;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class i0 implements z.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n0 f42361a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ n0.a f42362b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f42363c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ i2.a f42364d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ i2.a f42365e;

    public /* synthetic */ i0(n0 n0Var, n0.a aVar, int i10, i2.a aVar2, i2.a aVar3) {
        this.f42361a = n0Var;
        this.f42362b = aVar;
        this.f42363c = i10;
        this.f42364d = aVar2;
        this.f42365e = aVar3;
    }

    @Override // z.a
    public final com.google.common.util.concurrent.f apply(Object obj) {
        com.google.common.util.concurrent.f x10;
        x10 = this.f42361a.x(this.f42362b, this.f42363c, this.f42364d, this.f42365e, (Surface) obj);
        return x10;
    }
}
