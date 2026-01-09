package sk;

import java.util.concurrent.Future;
/* compiled from: Future.kt */
/* loaded from: classes5.dex */
final class j extends k {

    /* renamed from: a  reason: collision with root package name */
    private final Future<?> f52542a;

    public j(Future<?> future) {
        this.f52542a = future;
    }

    @Override // sk.l
    public void d(Throwable th2) {
        if (th2 != null) {
            this.f52542a.cancel(false);
        }
    }

    @Override // jk.l
    public /* bridge */ /* synthetic */ xj.e0 invoke(Throwable th2) {
        d(th2);
        return xj.e0.f54843a;
    }

    public String toString() {
        return "CancelFutureOnCancel[" + this.f52542a + ']';
    }
}
