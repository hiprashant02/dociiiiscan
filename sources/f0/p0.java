package f0;

import java.util.concurrent.atomic.AtomicReference;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class p0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ q0 f42403a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AtomicReference f42404b;

    public /* synthetic */ p0(q0 q0Var, AtomicReference atomicReference) {
        this.f42403a = q0Var;
        this.f42404b = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q0.b(this.f42403a, this.f42404b);
    }
}
