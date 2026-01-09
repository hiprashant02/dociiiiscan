package uk;

import java.util.concurrent.CancellationException;
import kotlinx.coroutines.JobCancellationException;
import sk.v1;
import xj.e0;
/* compiled from: ChannelCoroutine.kt */
/* loaded from: classes5.dex */
public class d<E> extends sk.a<e0> implements c<E> {

    /* renamed from: d  reason: collision with root package name */
    private final c<E> f53804d;

    public d(bk.i iVar, c<E> cVar, boolean z10, boolean z11) {
        super(iVar, z10, z11);
        this.f53804d = cVar;
    }

    @Override // sk.v1
    public void I(Throwable th2) {
        CancellationException F0 = v1.F0(this, th2, null, 1, null);
        this.f53804d.b(F0);
        G(F0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final c<E> R0() {
        return this.f53804d;
    }

    @Override // uk.r
    public Object a(E e10, bk.e<? super e0> eVar) {
        return this.f53804d.a(e10, eVar);
    }

    @Override // sk.v1, sk.o1
    public final void b(CancellationException cancellationException) {
        if (j0()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(L(), null, this);
        }
        I(cancellationException);
    }

    @Override // uk.r
    public void g(jk.l<? super Throwable, e0> lVar) {
        this.f53804d.g(lVar);
    }

    @Override // uk.q
    public Object h(bk.e<? super g<? extends E>> eVar) {
        Object h10 = this.f53804d.h(eVar);
        ck.c.f();
        return h10;
    }

    @Override // uk.r
    public Object i(E e10) {
        return this.f53804d.i(e10);
    }

    @Override // uk.q
    public e<E> iterator() {
        return this.f53804d.iterator();
    }

    @Override // uk.q
    public Object o() {
        return this.f53804d.o();
    }

    @Override // uk.r
    public boolean p(Throwable th2) {
        return this.f53804d.p(th2);
    }

    @Override // uk.r
    public boolean z() {
        return this.f53804d.z();
    }

    public final c<E> Q0() {
        return this;
    }
}
