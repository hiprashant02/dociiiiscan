package bk;

import bk.i;
import jk.p;
import kotlin.jvm.internal.r;
/* compiled from: CoroutineContextImpl.kt */
/* loaded from: classes5.dex */
public abstract class a implements i.b {

    /* renamed from: a  reason: collision with root package name */
    private final i.c<?> f7719a;

    public a(i.c<?> key) {
        r.g(key, "key");
        this.f7719a = key;
    }

    @Override // bk.i
    public i a0(i iVar) {
        return i.b.a.d(this, iVar);
    }

    @Override // bk.i.b, bk.i
    public <E extends i.b> E c(i.c<E> cVar) {
        return (E) i.b.a.b(this, cVar);
    }

    @Override // bk.i.b
    public i.c<?> getKey() {
        return this.f7719a;
    }

    @Override // bk.i
    public i o0(i.c<?> cVar) {
        return i.b.a.c(this, cVar);
    }

    @Override // bk.i
    public <R> R t(R r10, p<? super R, ? super i.b, ? extends R> pVar) {
        return (R) i.b.a.a(this, r10, pVar);
    }
}
