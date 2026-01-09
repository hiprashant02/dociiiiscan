package sk;

import java.util.concurrent.locks.LockSupport;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Builders.kt */
/* loaded from: classes5.dex */
public final class e<T> extends a<T> {

    /* renamed from: d  reason: collision with root package name */
    private final Thread f52531d;

    /* renamed from: e  reason: collision with root package name */
    private final y0 f52532e;

    public e(bk.i iVar, Thread thread, y0 y0Var) {
        super(iVar, true, true);
        this.f52531d = thread;
        this.f52532e = y0Var;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // sk.v1
    public void F(Object obj) {
        if (!kotlin.jvm.internal.r.b(Thread.currentThread(), this.f52531d)) {
            Thread thread = this.f52531d;
            c.a();
            LockSupport.unpark(thread);
        }
    }

    public final T Q0() {
        long j10;
        c.a();
        try {
            y0 y0Var = this.f52532e;
            x xVar = null;
            if (y0Var != null) {
                y0.a1(y0Var, false, 1, null);
            }
            while (!Thread.interrupted()) {
                y0 y0Var2 = this.f52532e;
                if (y0Var2 != null) {
                    j10 = y0Var2.f1();
                } else {
                    j10 = Long.MAX_VALUE;
                }
                if (!k0()) {
                    c.a();
                    LockSupport.parkNanos(this, j10);
                } else {
                    y0 y0Var3 = this.f52532e;
                    if (y0Var3 != null) {
                        y0.I0(y0Var3, false, 1, null);
                    }
                    c.a();
                    T t10 = (T) w1.h(b0());
                    if (t10 instanceof x) {
                        xVar = (x) t10;
                    }
                    if (xVar == null) {
                        return t10;
                    }
                    throw xVar.f52604a;
                }
            }
            InterruptedException interruptedException = new InterruptedException();
            G(interruptedException);
            throw interruptedException;
        } catch (Throwable th2) {
            c.a();
            throw th2;
        }
    }

    @Override // sk.v1
    protected boolean l0() {
        return true;
    }
}
