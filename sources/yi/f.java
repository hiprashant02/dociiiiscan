package yi;

import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class f implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g f55273a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ wi.d f55274b;

    public /* synthetic */ f(g gVar, wi.d dVar) {
        this.f55273a = gVar;
        this.f55274b = dVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return g.a(this.f55273a, this.f55274b);
    }
}
