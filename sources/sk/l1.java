package sk;
/* compiled from: CancellableContinuationImpl.kt */
/* loaded from: classes5.dex */
final class l1 extends k {

    /* renamed from: a  reason: collision with root package name */
    private final jk.l<Throwable, xj.e0> f52551a;

    /* JADX WARN: Multi-variable type inference failed */
    public l1(jk.l<? super Throwable, xj.e0> lVar) {
        this.f52551a = lVar;
    }

    @Override // sk.l
    public void d(Throwable th2) {
        this.f52551a.invoke(th2);
    }

    @Override // jk.l
    public /* bridge */ /* synthetic */ xj.e0 invoke(Throwable th2) {
        d(th2);
        return xj.e0.f54843a;
    }

    public String toString() {
        return "InvokeOnCancel[" + j0.a(this.f52551a) + '@' + j0.b(this) + ']';
    }
}
