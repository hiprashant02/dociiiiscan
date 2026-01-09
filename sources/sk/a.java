package sk;

import kotlinx.coroutines.CoroutineStart;
/* compiled from: AbstractCoroutine.kt */
/* loaded from: classes5.dex */
public abstract class a<T> extends v1 implements bk.e<T>, g0 {

    /* renamed from: c  reason: collision with root package name */
    private final bk.i f52520c;

    public a(bk.i iVar, boolean z10, boolean z11) {
        super(z11);
        if (z10) {
            h0((o1) iVar.c(o1.G2));
        }
        this.f52520c = iVar.a0(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // sk.v1
    public String L() {
        return j0.a(this) + " was cancelled";
    }

    protected void M0(Object obj) {
        F(obj);
    }

    public final <R> void P0(CoroutineStart coroutineStart, R r10, jk.p<? super R, ? super bk.e<? super T>, ? extends Object> pVar) {
        coroutineStart.invoke(pVar, r10, this);
    }

    @Override // sk.v1, sk.o1
    public boolean d() {
        return super.d();
    }

    @Override // sk.v1
    public final void g0(Throwable th2) {
        f0.a(this.f52520c, th2);
    }

    @Override // bk.e
    public final bk.i getContext() {
        return this.f52520c;
    }

    @Override // sk.g0
    public bk.i q() {
        return this.f52520c;
    }

    @Override // sk.v1
    public String r0() {
        String b10 = c0.b(this.f52520c);
        if (b10 == null) {
            return super.r0();
        }
        return '\"' + b10 + "\":" + super.r0();
    }

    @Override // bk.e
    public final void resumeWith(Object obj) {
        Object n02 = n0(a0.d(obj, null, 1, null));
        if (n02 == w1.f52597b) {
            return;
        }
        M0(n02);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sk.v1
    protected final void w0(Object obj) {
        if (obj instanceof x) {
            x xVar = (x) obj;
            N0(xVar.f52604a, xVar.a());
            return;
        }
        O0(obj);
    }

    protected void O0(T t10) {
    }

    protected void N0(Throwable th2, boolean z10) {
    }
}
