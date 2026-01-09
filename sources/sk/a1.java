package sk;

import java.util.concurrent.locks.LockSupport;
import sk.z0;
/* compiled from: EventLoop.kt */
/* loaded from: classes5.dex */
public abstract class a1 extends y0 {
    protected abstract Thread s1();

    /* JADX INFO: Access modifiers changed from: protected */
    public void t1(long j10, z0.b bVar) {
        k0.f52545i.H1(j10, bVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void u1() {
        Thread s12 = s1();
        if (Thread.currentThread() != s12) {
            c.a();
            LockSupport.unpark(s12);
        }
    }
}
