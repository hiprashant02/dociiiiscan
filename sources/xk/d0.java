package xk;

import com.facebook.spectrum.image.ImageSize;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sk.c2;
import xk.d0;
/* compiled from: ConcurrentLinkedList.kt */
/* loaded from: classes5.dex */
public abstract class d0<S extends d0<S>> extends e<S> implements c2 {

    /* renamed from: d  reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f54888d = AtomicIntegerFieldUpdater.newUpdater(d0.class, "cleanedAndPointers$volatile");

    /* renamed from: c  reason: collision with root package name */
    public final long f54889c;
    private volatile /* synthetic */ int cleanedAndPointers$volatile;

    public d0(long j10, S s10, int i10) {
        super(s10);
        this.f54889c = j10;
        this.cleanedAndPointers$volatile = i10 << 16;
    }

    @Override // xk.e
    public boolean j() {
        if (f54888d.get(this) == q() && !k()) {
            return true;
        }
        return false;
    }

    public final boolean o() {
        if (f54888d.addAndGet(this, -65536) == q() && !k()) {
            return true;
        }
        return false;
    }

    public abstract int q();

    public abstract void r(int i10, Throwable th2, bk.i iVar);

    public final void s() {
        if (f54888d.incrementAndGet(this) == q()) {
            m();
        }
    }

    public final boolean t() {
        int i10;
        boolean z10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f54888d;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 == q() && !k()) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!z10) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, ImageSize.MAX_IMAGE_SIDE_DIMENSION + i10));
        return true;
    }
}
