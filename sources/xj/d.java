package xj;

import kotlin.jvm.internal.k0;
import xj.p;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DeepRecursive.kt */
/* loaded from: classes5.dex */
public final class d<T, R> extends c<T, R> implements bk.e<R> {

    /* renamed from: a  reason: collision with root package name */
    private jk.q<? super c<?, ?>, Object, ? super bk.e<Object>, ? extends Object> f54836a;

    /* renamed from: b  reason: collision with root package name */
    private Object f54837b;

    /* renamed from: c  reason: collision with root package name */
    private bk.e<Object> f54838c;

    /* renamed from: d  reason: collision with root package name */
    private Object f54839d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public d(jk.q<? super c<T, R>, ? super T, ? super bk.e<? super R>, ? extends Object> block, T t10) {
        super(null);
        Object obj;
        kotlin.jvm.internal.r.g(block, "block");
        this.f54836a = block;
        this.f54837b = t10;
        kotlin.jvm.internal.r.e(this, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        this.f54838c = this;
        obj = b.f54832a;
        this.f54839d = obj;
    }

    @Override // xj.c
    public Object a(T t10, bk.e<? super R> eVar) {
        Object f10;
        Object f11;
        kotlin.jvm.internal.r.e(eVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        this.f54838c = eVar;
        this.f54837b = t10;
        f10 = ck.c.f();
        f11 = ck.c.f();
        if (f10 == f11) {
            kotlin.coroutines.jvm.internal.h.c(eVar);
        }
        return f10;
    }

    public final R b() {
        Object obj;
        Object obj2;
        Object invoke;
        Object f10;
        while (true) {
            R r10 = (R) this.f54839d;
            bk.e<Object> eVar = this.f54838c;
            if (eVar != null) {
                obj = b.f54832a;
                if (!p.d(obj, r10)) {
                    obj2 = b.f54832a;
                    this.f54839d = obj2;
                    eVar.resumeWith(r10);
                } else {
                    try {
                        jk.q<? super c<?, ?>, Object, ? super bk.e<Object>, ? extends Object> qVar = this.f54836a;
                        Object obj3 = this.f54837b;
                        if (!(qVar instanceof kotlin.coroutines.jvm.internal.a)) {
                            invoke = ck.b.e(qVar, this, obj3, eVar);
                        } else {
                            invoke = ((jk.q) k0.d(qVar, 3)).invoke(this, obj3, eVar);
                        }
                        f10 = ck.c.f();
                        if (invoke != f10) {
                            eVar.resumeWith(p.b(invoke));
                        }
                    } catch (Throwable th2) {
                        p.a aVar = p.f54856b;
                        eVar.resumeWith(p.b(q.a(th2)));
                    }
                }
            } else {
                q.b(r10);
                return r10;
            }
        }
    }

    @Override // bk.e
    public bk.i getContext() {
        return bk.j.f7725a;
    }

    @Override // bk.e
    public void resumeWith(Object obj) {
        this.f54838c = null;
        this.f54839d = obj;
    }
}
