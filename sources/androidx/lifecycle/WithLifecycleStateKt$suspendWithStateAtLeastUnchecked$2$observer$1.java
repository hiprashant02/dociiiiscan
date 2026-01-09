package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import xj.p;
/* compiled from: WithLifecycleState.kt */
/* loaded from: classes.dex */
public final class WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 implements i {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ Lifecycle.State f5697a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ Lifecycle f5698b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ sk.m<Object> f5699c;

    /* renamed from: d  reason: collision with root package name */
    final /* synthetic */ jk.a<Object> f5700d;

    @Override // androidx.lifecycle.i
    public void onStateChanged(l source, Lifecycle.Event event) {
        Object b10;
        kotlin.jvm.internal.r.g(source, "source");
        kotlin.jvm.internal.r.g(event, "event");
        if (event == Lifecycle.Event.Companion.d(this.f5697a)) {
            this.f5698b.d(this);
            sk.m<Object> mVar = this.f5699c;
            jk.a<Object> aVar = this.f5700d;
            try {
                p.a aVar2 = xj.p.f54856b;
                b10 = xj.p.b(aVar.invoke());
            } catch (Throwable th2) {
                p.a aVar3 = xj.p.f54856b;
                b10 = xj.p.b(xj.q.a(th2));
            }
            mVar.resumeWith(b10);
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            this.f5698b.d(this);
            sk.m<Object> mVar2 = this.f5699c;
            p.a aVar4 = xj.p.f54856b;
            mVar2.resumeWith(xj.p.b(xj.q.a(new LifecycleDestroyedException())));
        }
    }
}
