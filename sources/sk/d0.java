package sk;

import bk.f;
import bk.i;
/* compiled from: CoroutineDispatcher.kt */
/* loaded from: classes5.dex */
public abstract class d0 extends bk.a implements bk.f {

    /* renamed from: b  reason: collision with root package name */
    public static final a f52529b = new a(null);

    /* compiled from: CoroutineDispatcher.kt */
    /* loaded from: classes5.dex */
    public static final class a extends bk.b<bk.f, d0> {

        /* compiled from: CoroutineDispatcher.kt */
        /* renamed from: sk.d0$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        static final class C0703a extends kotlin.jvm.internal.s implements jk.l<i.b, d0> {

            /* renamed from: e  reason: collision with root package name */
            public static final C0703a f52530e = new C0703a();

            C0703a() {
                super(1);
            }

            @Override // jk.l
            /* renamed from: a */
            public final d0 invoke(i.b bVar) {
                if (bVar instanceof d0) {
                    return (d0) bVar;
                }
                return null;
            }
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }

        private a() {
            super(bk.f.V0, C0703a.f52530e);
        }
    }

    public d0() {
        super(bk.f.V0);
    }

    public boolean B0(bk.i iVar) {
        return true;
    }

    public d0 C0(int i10) {
        xk.o.a(i10);
        return new xk.n(this, i10);
    }

    @Override // bk.f
    public final <T> bk.e<T> V(bk.e<? super T> eVar) {
        return new xk.i(this, eVar);
    }

    @Override // bk.a, bk.i.b, bk.i
    public <E extends i.b> E c(i.c<E> cVar) {
        return (E) f.a.a(this, cVar);
    }

    @Override // bk.a, bk.i
    public bk.i o0(i.c<?> cVar) {
        return f.a.b(this, cVar);
    }

    @Override // bk.f
    public final void r(bk.e<?> eVar) {
        kotlin.jvm.internal.r.e(eVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        ((xk.i) eVar).r();
    }

    public abstract void s0(bk.i iVar, Runnable runnable);

    public String toString() {
        return j0.a(this) + '@' + j0.b(this);
    }

    public void u0(bk.i iVar, Runnable runnable) {
        s0(iVar, runnable);
    }
}
