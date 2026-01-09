package xk;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
/* compiled from: LockFreeTaskQueue.kt */
/* loaded from: classes5.dex */
public class s<E> {

    /* renamed from: a  reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f54935a = AtomicReferenceFieldUpdater.newUpdater(s.class, Object.class, "_cur$volatile");
    private volatile /* synthetic */ Object _cur$volatile;

    public s(boolean z10) {
        this._cur$volatile = new t(8, z10);
    }

    public final boolean a(E e10) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f54935a;
        while (true) {
            t tVar = (t) atomicReferenceFieldUpdater.get(this);
            int a10 = tVar.a(e10);
            if (a10 == 0) {
                return true;
            }
            if (a10 != 1) {
                if (a10 == 2) {
                    return false;
                }
            } else {
                androidx.concurrent.futures.b.a(f54935a, this, tVar, tVar.l());
            }
        }
    }

    public final void b() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f54935a;
        while (true) {
            t tVar = (t) atomicReferenceFieldUpdater.get(this);
            if (tVar.d()) {
                return;
            }
            androidx.concurrent.futures.b.a(f54935a, this, tVar, tVar.l());
        }
    }

    public final int c() {
        return ((t) f54935a.get(this)).g();
    }

    public final E e() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f54935a;
        while (true) {
            t tVar = (t) atomicReferenceFieldUpdater.get(this);
            E e10 = (E) tVar.m();
            if (e10 != t.f54939h) {
                return e10;
            }
            androidx.concurrent.futures.b.a(f54935a, this, tVar, tVar.l());
        }
    }
}
