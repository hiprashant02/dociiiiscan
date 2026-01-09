package sk;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: JobSupport.kt */
/* loaded from: classes5.dex */
public final class m1 extends p1 {

    /* renamed from: f  reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f52553f = AtomicIntegerFieldUpdater.newUpdater(m1.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile;

    /* renamed from: e  reason: collision with root package name */
    private final jk.l<Throwable, xj.e0> f52554e;

    /* JADX WARN: Multi-variable type inference failed */
    public m1(jk.l<? super Throwable, xj.e0> lVar) {
        this.f52554e = lVar;
    }

    @Override // jk.l
    public /* bridge */ /* synthetic */ xj.e0 invoke(Throwable th2) {
        y(th2);
        return xj.e0.f54843a;
    }

    @Override // sk.z
    public void y(Throwable th2) {
        if (f52553f.compareAndSet(this, 0, 1)) {
            this.f52554e.invoke(th2);
        }
    }
}
