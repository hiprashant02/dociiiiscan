package zk;

import sk.d0;
import xk.o;
/* compiled from: Dispatcher.kt */
/* loaded from: classes5.dex */
final class l extends d0 {

    /* renamed from: c  reason: collision with root package name */
    public static final l f56827c = new l();

    private l() {
    }

    @Override // sk.d0
    public d0 C0(int i10) {
        o.a(i10);
        if (i10 >= k.f56822d) {
            return this;
        }
        return super.C0(i10);
    }

    @Override // sk.d0
    public void s0(bk.i iVar, Runnable runnable) {
        b.f56808i.I0(runnable, k.f56826h, false);
    }

    @Override // sk.d0
    public void u0(bk.i iVar, Runnable runnable) {
        b.f56808i.I0(runnable, k.f56826h, true);
    }
}
