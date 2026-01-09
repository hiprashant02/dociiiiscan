package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import sk.o1;
import xj.p;
/* compiled from: RepeatOnLifecycle.kt */
/* loaded from: classes.dex */
final class RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1 implements i {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ Lifecycle.Event f5677a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ kotlin.jvm.internal.f0<o1> f5678b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ sk.g0 f5679c;

    /* renamed from: d  reason: collision with root package name */
    final /* synthetic */ Lifecycle.Event f5680d;

    /* renamed from: e  reason: collision with root package name */
    final /* synthetic */ sk.m<xj.e0> f5681e;

    /* renamed from: f  reason: collision with root package name */
    final /* synthetic */ bl.a f5682f;

    /* renamed from: g  reason: collision with root package name */
    final /* synthetic */ jk.p<sk.g0, bk.e<? super xj.e0>, Object> f5683g;

    /* compiled from: RepeatOnLifecycle.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1", f = "RepeatOnLifecycle.kt", l = {171, 110}, m = "invokeSuspend")
    /* loaded from: classes.dex */
    static final class a extends kotlin.coroutines.jvm.internal.l implements jk.p<sk.g0, bk.e<? super xj.e0>, Object> {

        /* renamed from: f  reason: collision with root package name */
        Object f5684f;

        /* renamed from: g  reason: collision with root package name */
        Object f5685g;

        /* renamed from: h  reason: collision with root package name */
        int f5686h;

        /* renamed from: i  reason: collision with root package name */
        final /* synthetic */ bl.a f5687i;

        /* renamed from: j  reason: collision with root package name */
        final /* synthetic */ jk.p<sk.g0, bk.e<? super xj.e0>, Object> f5688j;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: RepeatOnLifecycle.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1", f = "RepeatOnLifecycle.kt", l = {111}, m = "invokeSuspend")
        /* renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0075a extends kotlin.coroutines.jvm.internal.l implements jk.p<sk.g0, bk.e<? super xj.e0>, Object> {

            /* renamed from: f  reason: collision with root package name */
            int f5689f;

            /* renamed from: g  reason: collision with root package name */
            private /* synthetic */ Object f5690g;

            /* renamed from: h  reason: collision with root package name */
            final /* synthetic */ jk.p<sk.g0, bk.e<? super xj.e0>, Object> f5691h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0075a(jk.p<? super sk.g0, ? super bk.e<? super xj.e0>, ? extends Object> pVar, bk.e<? super C0075a> eVar) {
                super(2, eVar);
                this.f5691h = pVar;
            }

            @Override // jk.p
            /* renamed from: b */
            public final Object invoke(sk.g0 g0Var, bk.e<? super xj.e0> eVar) {
                return ((C0075a) create(g0Var, eVar)).invokeSuspend(xj.e0.f54843a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final bk.e<xj.e0> create(Object obj, bk.e<?> eVar) {
                C0075a c0075a = new C0075a(this.f5691h, eVar);
                c0075a.f5690g = obj;
                return c0075a;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object f10;
                f10 = ck.c.f();
                int i10 = this.f5689f;
                if (i10 != 0) {
                    if (i10 == 1) {
                        xj.q.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    xj.q.b(obj);
                    jk.p<sk.g0, bk.e<? super xj.e0>, Object> pVar = this.f5691h;
                    this.f5689f = 1;
                    if (pVar.invoke((sk.g0) this.f5690g, this) == f10) {
                        return f10;
                    }
                }
                return xj.e0.f54843a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(bl.a aVar, jk.p<? super sk.g0, ? super bk.e<? super xj.e0>, ? extends Object> pVar, bk.e<? super a> eVar) {
            super(2, eVar);
            this.f5687i = aVar;
            this.f5688j = pVar;
        }

        @Override // jk.p
        /* renamed from: b */
        public final Object invoke(sk.g0 g0Var, bk.e<? super xj.e0> eVar) {
            return ((a) create(g0Var, eVar)).invokeSuspend(xj.e0.f54843a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final bk.e<xj.e0> create(Object obj, bk.e<?> eVar) {
            return new a(this.f5687i, this.f5688j, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object f10;
            bl.a aVar;
            jk.p<sk.g0, bk.e<? super xj.e0>, Object> pVar;
            bl.a aVar2;
            Throwable th2;
            f10 = ck.c.f();
            int i10 = this.f5686h;
            try {
                if (i10 != 0) {
                    if (i10 != 1) {
                        if (i10 == 2) {
                            aVar2 = (bl.a) this.f5684f;
                            try {
                                xj.q.b(obj);
                                xj.e0 e0Var = xj.e0.f54843a;
                                aVar2.b(null);
                                return xj.e0.f54843a;
                            } catch (Throwable th3) {
                                th2 = th3;
                                aVar2.b(null);
                                throw th2;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    pVar = (jk.p) this.f5685g;
                    xj.q.b(obj);
                    aVar = (bl.a) this.f5684f;
                } else {
                    xj.q.b(obj);
                    aVar = this.f5687i;
                    pVar = this.f5688j;
                    this.f5684f = aVar;
                    this.f5685g = pVar;
                    this.f5686h = 1;
                    if (aVar.a(null, this) == f10) {
                        return f10;
                    }
                }
                C0075a c0075a = new C0075a(pVar, null);
                this.f5684f = aVar;
                this.f5685g = null;
                this.f5686h = 2;
                if (sk.h0.b(c0075a, this) == f10) {
                    return f10;
                }
                aVar2 = aVar;
                xj.e0 e0Var2 = xj.e0.f54843a;
                aVar2.b(null);
                return xj.e0.f54843a;
            } catch (Throwable th4) {
                aVar2 = aVar;
                th2 = th4;
                aVar2.b(null);
                throw th2;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r9v5, types: [T, sk.o1] */
    @Override // androidx.lifecycle.i
    public final void onStateChanged(l lVar, Lifecycle.Event event) {
        ?? d10;
        kotlin.jvm.internal.r.g(lVar, "<anonymous parameter 0>");
        kotlin.jvm.internal.r.g(event, "event");
        if (event == this.f5677a) {
            kotlin.jvm.internal.f0<o1> f0Var = this.f5678b;
            d10 = sk.i.d(this.f5679c, null, null, new a(this.f5682f, this.f5683g, null), 3, null);
            f0Var.f48048a = d10;
            return;
        }
        if (event == this.f5680d) {
            o1 o1Var = this.f5678b.f48048a;
            if (o1Var != null) {
                o1.a.a(o1Var, null, 1, null);
            }
            this.f5678b.f48048a = null;
        }
        if (event == Lifecycle.Event.ON_DESTROY) {
            sk.m<xj.e0> mVar = this.f5681e;
            p.a aVar = xj.p.f54856b;
            mVar.resumeWith(xj.p.b(xj.e0.f54843a));
        }
    }
}
