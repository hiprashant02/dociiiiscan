package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import sk.r1;
import sk.u0;
/* compiled from: Lifecycle.kt */
/* loaded from: classes.dex */
public final class LifecycleCoroutineScopeImpl extends g implements i {

    /* renamed from: a  reason: collision with root package name */
    private final Lifecycle f5651a;

    /* renamed from: b  reason: collision with root package name */
    private final bk.i f5652b;

    /* compiled from: Lifecycle.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.lifecycle.LifecycleCoroutineScopeImpl$register$1", f = "Lifecycle.kt", l = {}, m = "invokeSuspend")
    /* loaded from: classes.dex */
    static final class a extends kotlin.coroutines.jvm.internal.l implements jk.p<sk.g0, bk.e<? super xj.e0>, Object> {

        /* renamed from: f  reason: collision with root package name */
        int f5653f;

        /* renamed from: g  reason: collision with root package name */
        private /* synthetic */ Object f5654g;

        a(bk.e<? super a> eVar) {
            super(2, eVar);
        }

        @Override // jk.p
        /* renamed from: b */
        public final Object invoke(sk.g0 g0Var, bk.e<? super xj.e0> eVar) {
            return ((a) create(g0Var, eVar)).invokeSuspend(xj.e0.f54843a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final bk.e<xj.e0> create(Object obj, bk.e<?> eVar) {
            a aVar = new a(eVar);
            aVar.f5654g = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            ck.c.f();
            if (this.f5653f == 0) {
                xj.q.b(obj);
                sk.g0 g0Var = (sk.g0) this.f5654g;
                if (LifecycleCoroutineScopeImpl.this.b().b().compareTo(Lifecycle.State.INITIALIZED) >= 0) {
                    LifecycleCoroutineScopeImpl.this.b().a(LifecycleCoroutineScopeImpl.this);
                } else {
                    r1.d(g0Var.q(), null, 1, null);
                }
                return xj.e0.f54843a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public LifecycleCoroutineScopeImpl(Lifecycle lifecycle, bk.i coroutineContext) {
        kotlin.jvm.internal.r.g(lifecycle, "lifecycle");
        kotlin.jvm.internal.r.g(coroutineContext, "coroutineContext");
        this.f5651a = lifecycle;
        this.f5652b = coroutineContext;
        if (b().b() == Lifecycle.State.DESTROYED) {
            r1.d(q(), null, 1, null);
        }
    }

    public Lifecycle b() {
        return this.f5651a;
    }

    public final void c() {
        sk.g.d(this, u0.c().G0(), null, new a(null), 2, null);
    }

    @Override // androidx.lifecycle.i
    public void onStateChanged(l source, Lifecycle.Event event) {
        kotlin.jvm.internal.r.g(source, "source");
        kotlin.jvm.internal.r.g(event, "event");
        if (b().b().compareTo(Lifecycle.State.DESTROYED) <= 0) {
            b().d(this);
            r1.d(q(), null, 1, null);
        }
    }

    @Override // sk.g0
    public bk.i q() {
        return this.f5652b;
    }
}
