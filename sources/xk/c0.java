package xk;
/* compiled from: Scopes.kt */
/* loaded from: classes5.dex */
public class c0<T> extends sk.a<T> implements kotlin.coroutines.jvm.internal.e {

    /* renamed from: d  reason: collision with root package name */
    public final bk.e<T> f54886d;

    /* JADX WARN: Multi-variable type inference failed */
    public c0(bk.i iVar, bk.e<? super T> eVar) {
        super(iVar, true, true);
        this.f54886d = eVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // sk.v1
    public void F(Object obj) {
        bk.e c10;
        c10 = ck.b.c(this.f54886d);
        j.c(c10, sk.a0.a(obj, this.f54886d), null, 2, null);
    }

    @Override // sk.a
    protected void M0(Object obj) {
        bk.e<T> eVar = this.f54886d;
        eVar.resumeWith(sk.a0.a(obj, eVar));
    }

    @Override // kotlin.coroutines.jvm.internal.e
    public final kotlin.coroutines.jvm.internal.e getCallerFrame() {
        bk.e<T> eVar = this.f54886d;
        if (eVar instanceof kotlin.coroutines.jvm.internal.e) {
            return (kotlin.coroutines.jvm.internal.e) eVar;
        }
        return null;
    }

    @Override // sk.v1
    protected final boolean l0() {
        return true;
    }
}
