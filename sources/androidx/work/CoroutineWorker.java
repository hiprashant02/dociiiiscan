package androidx.work;

import android.content.Context;
import androidx.work.m;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import sk.d0;
import sk.g0;
import sk.h0;
import sk.o1;
import sk.t1;
import sk.u0;
import xj.e0;
/* compiled from: CoroutineWorker.kt */
/* loaded from: classes.dex */
public abstract class CoroutineWorker extends m {

    /* renamed from: a  reason: collision with root package name */
    private final sk.v f6929a;

    /* renamed from: b  reason: collision with root package name */
    private final androidx.work.impl.utils.futures.b<m.a> f6930b;

    /* renamed from: c  reason: collision with root package name */
    private final d0 f6931c;

    /* compiled from: CoroutineWorker.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.work.CoroutineWorker$getForegroundInfoAsync$1", f = "CoroutineWorker.kt", l = {Sdk$SDKError.Reason.STORE_REGION_CODE_ERROR_VALUE}, m = "invokeSuspend")
    /* loaded from: classes.dex */
    static final class a extends kotlin.coroutines.jvm.internal.l implements jk.p<g0, bk.e<? super e0>, Object> {

        /* renamed from: f  reason: collision with root package name */
        Object f6932f;

        /* renamed from: g  reason: collision with root package name */
        int f6933g;

        /* renamed from: h  reason: collision with root package name */
        final /* synthetic */ l<g> f6934h;

        /* renamed from: i  reason: collision with root package name */
        final /* synthetic */ CoroutineWorker f6935i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(l<g> lVar, CoroutineWorker coroutineWorker, bk.e<? super a> eVar) {
            super(2, eVar);
            this.f6934h = lVar;
            this.f6935i = coroutineWorker;
        }

        @Override // jk.p
        /* renamed from: b */
        public final Object invoke(g0 g0Var, bk.e<? super e0> eVar) {
            return ((a) create(g0Var, eVar)).invokeSuspend(e0.f54843a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final bk.e<e0> create(Object obj, bk.e<?> eVar) {
            return new a(this.f6934h, this.f6935i, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object f10;
            l lVar;
            f10 = ck.c.f();
            int i10 = this.f6933g;
            if (i10 != 0) {
                if (i10 == 1) {
                    lVar = (l) this.f6932f;
                    xj.q.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                xj.q.b(obj);
                l lVar2 = this.f6934h;
                CoroutineWorker coroutineWorker = this.f6935i;
                this.f6932f = lVar2;
                this.f6933g = 1;
                Object f11 = coroutineWorker.f(this);
                if (f11 == f10) {
                    return f10;
                }
                lVar = lVar2;
                obj = f11;
            }
            lVar.b(obj);
            return e0.f54843a;
        }
    }

    /* compiled from: CoroutineWorker.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.work.CoroutineWorker$startWork$1", f = "CoroutineWorker.kt", l = {68}, m = "invokeSuspend")
    /* loaded from: classes.dex */
    static final class b extends kotlin.coroutines.jvm.internal.l implements jk.p<g0, bk.e<? super e0>, Object> {

        /* renamed from: f  reason: collision with root package name */
        int f6936f;

        b(bk.e<? super b> eVar) {
            super(2, eVar);
        }

        @Override // jk.p
        /* renamed from: b */
        public final Object invoke(g0 g0Var, bk.e<? super e0> eVar) {
            return ((b) create(g0Var, eVar)).invokeSuspend(e0.f54843a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final bk.e<e0> create(Object obj, bk.e<?> eVar) {
            return new b(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object f10;
            f10 = ck.c.f();
            int i10 = this.f6936f;
            try {
                if (i10 != 0) {
                    if (i10 == 1) {
                        xj.q.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    xj.q.b(obj);
                    CoroutineWorker coroutineWorker = CoroutineWorker.this;
                    this.f6936f = 1;
                    obj = coroutineWorker.c(this);
                    if (obj == f10) {
                        return f10;
                    }
                }
                CoroutineWorker.this.h().o((m.a) obj);
            } catch (Throwable th2) {
                CoroutineWorker.this.h().p(th2);
            }
            return e0.f54843a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(Context appContext, WorkerParameters params) {
        super(appContext, params);
        sk.v b10;
        kotlin.jvm.internal.r.g(appContext, "appContext");
        kotlin.jvm.internal.r.g(params, "params");
        b10 = t1.b(null, 1, null);
        this.f6929a = b10;
        androidx.work.impl.utils.futures.b<m.a> s10 = androidx.work.impl.utils.futures.b.s();
        kotlin.jvm.internal.r.f(s10, "create()");
        this.f6930b = s10;
        s10.addListener(new Runnable() { // from class: androidx.work.e
            @Override // java.lang.Runnable
            public final void run() {
                CoroutineWorker.b(CoroutineWorker.this);
            }
        }, getTaskExecutor().c());
        this.f6931c = u0.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(CoroutineWorker this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        if (this$0.f6930b.isCancelled()) {
            o1.a.a(this$0.f6929a, null, 1, null);
        }
    }

    static /* synthetic */ Object g(CoroutineWorker coroutineWorker, bk.e<? super g> eVar) {
        throw new IllegalStateException("Not implemented");
    }

    public abstract Object c(bk.e<? super m.a> eVar);

    public d0 d() {
        return this.f6931c;
    }

    public Object f(bk.e<? super g> eVar) {
        return g(this, eVar);
    }

    @Override // androidx.work.m
    public final com.google.common.util.concurrent.f<g> getForegroundInfoAsync() {
        sk.v b10;
        b10 = t1.b(null, 1, null);
        g0 a10 = h0.a(d().a0(b10));
        l lVar = new l(b10, null, 2, null);
        sk.i.d(a10, null, null, new a(lVar, this, null), 3, null);
        return lVar;
    }

    public final androidx.work.impl.utils.futures.b<m.a> h() {
        return this.f6930b;
    }

    @Override // androidx.work.m
    public final void onStopped() {
        super.onStopped();
        this.f6930b.cancel(false);
    }

    @Override // androidx.work.m
    public final com.google.common.util.concurrent.f<m.a> startWork() {
        sk.i.d(h0.a(d().a0(this.f6929a)), null, null, new b(null), 3, null);
        return this.f6930b;
    }
}
