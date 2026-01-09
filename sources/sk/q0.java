package sk;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
/* compiled from: Builders.common.kt */
/* loaded from: classes5.dex */
public final class q0<T> extends xk.c0<T> {

    /* renamed from: e  reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f52567e = AtomicIntegerFieldUpdater.newUpdater(q0.class, "_decision$volatile");
    private volatile /* synthetic */ int _decision$volatile;

    public q0(bk.i iVar, bk.e<? super T> eVar) {
        super(iVar, eVar);
    }

    private final boolean S0() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f52567e;
        do {
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed".toString());
            }
        } while (!f52567e.compareAndSet(this, 0, 2));
        return true;
    }

    private final boolean T0() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f52567e;
        do {
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended".toString());
            }
        } while (!f52567e.compareAndSet(this, 0, 1));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // xk.c0, sk.v1
    public void F(Object obj) {
        M0(obj);
    }

    @Override // xk.c0, sk.a
    protected void M0(Object obj) {
        bk.e c10;
        if (!S0()) {
            c10 = ck.b.c(this.f54886d);
            xk.j.c(c10, a0.a(obj, this.f54886d), null, 2, null);
        }
    }

    public final Object Q0() {
        Object f10;
        if (T0()) {
            f10 = ck.c.f();
            return f10;
        }
        Object h10 = w1.h(b0());
        if (!(h10 instanceof x)) {
            return h10;
        }
        throw ((x) h10).f52604a;
    }
}
