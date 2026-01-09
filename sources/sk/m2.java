package sk;

import bk.i;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CoroutineContext.kt */
/* loaded from: classes5.dex */
public final class m2 implements i.b, i.c<m2> {

    /* renamed from: a  reason: collision with root package name */
    public static final m2 f52555a = new m2();

    private m2() {
    }

    @Override // bk.i
    public bk.i a0(bk.i iVar) {
        return i.b.a.d(this, iVar);
    }

    @Override // bk.i.b, bk.i
    public <E extends i.b> E c(i.c<E> cVar) {
        return (E) i.b.a.b(this, cVar);
    }

    @Override // bk.i
    public bk.i o0(i.c<?> cVar) {
        return i.b.a.c(this, cVar);
    }

    @Override // bk.i
    public <R> R t(R r10, jk.p<? super R, ? super i.b, ? extends R> pVar) {
        return (R) i.b.a.a(this, r10, pVar);
    }

    @Override // bk.i.b
    public i.c<?> getKey() {
        return this;
    }
}
