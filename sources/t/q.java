package t;

import t.t;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class q implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ t f52759a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ t.a f52760b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ com.google.common.util.concurrent.f f52761c;

    public /* synthetic */ q(t tVar, t.a aVar, com.google.common.util.concurrent.f fVar) {
        this.f52759a = tVar;
        this.f52760b = aVar;
        this.f52761c = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t.b(this.f52759a, this.f52760b, this.f52761c);
    }
}
