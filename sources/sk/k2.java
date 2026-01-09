package sk;
/* compiled from: Unconfined.kt */
/* loaded from: classes5.dex */
public final class k2 extends d0 {

    /* renamed from: c  reason: collision with root package name */
    public static final k2 f52548c = new k2();

    private k2() {
    }

    @Override // sk.d0
    public boolean B0(bk.i iVar) {
        return false;
    }

    @Override // sk.d0
    public void s0(bk.i iVar, Runnable runnable) {
        o2 o2Var = (o2) iVar.c(o2.f52564c);
        if (o2Var != null) {
            o2Var.f52565b = true;
            return;
        }
        throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
    }

    @Override // sk.d0
    public String toString() {
        return "Dispatchers.Unconfined";
    }
}
