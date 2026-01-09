package sk;
/* compiled from: CancellableContinuation.kt */
/* loaded from: classes5.dex */
final class w0 extends k {

    /* renamed from: a  reason: collision with root package name */
    private final v0 f52595a;

    public w0(v0 v0Var) {
        this.f52595a = v0Var;
    }

    @Override // sk.l
    public void d(Throwable th2) {
        this.f52595a.g();
    }

    @Override // jk.l
    public /* bridge */ /* synthetic */ xj.e0 invoke(Throwable th2) {
        d(th2);
        return xj.e0.f54843a;
    }

    public String toString() {
        return "DisposeOnCancel[" + this.f52595a + ']';
    }
}
