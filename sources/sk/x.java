package sk;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
/* compiled from: CompletionState.kt */
/* loaded from: classes5.dex */
public class x {

    /* renamed from: b  reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f52603b = AtomicIntegerFieldUpdater.newUpdater(x.class, "_handled$volatile");
    private volatile /* synthetic */ int _handled$volatile;

    /* renamed from: a  reason: collision with root package name */
    public final Throwable f52604a;

    public x(Throwable th2, boolean z10) {
        this.f52604a = th2;
        this._handled$volatile = z10 ? 1 : 0;
    }

    public final boolean a() {
        if (f52603b.get(this) != 0) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        return f52603b.compareAndSet(this, 0, 1);
    }

    public String toString() {
        return j0.a(this) + '[' + this.f52604a + ']';
    }

    public /* synthetic */ x(Throwable th2, boolean z10, int i10, kotlin.jvm.internal.j jVar) {
        this(th2, (i10 & 2) != 0 ? false : z10);
    }
}
