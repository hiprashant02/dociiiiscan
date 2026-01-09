package dp;

import dp.g;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g.b.a f41576a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ d f41577b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Throwable f41578c;

    public /* synthetic */ i(g.b.a aVar, d dVar, Throwable th2) {
        this.f41576a = aVar;
        this.f41577b = dVar;
        this.f41578c = th2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g.b.a.c(this.f41576a, this.f41577b, this.f41578c);
    }
}
