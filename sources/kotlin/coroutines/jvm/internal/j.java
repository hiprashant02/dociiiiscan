package kotlin.coroutines.jvm.internal;
/* compiled from: ContinuationImpl.kt */
/* loaded from: classes5.dex */
public abstract class j extends a {
    public j(bk.e<Object> eVar) {
        super(eVar);
        boolean z10;
        if (eVar != null) {
            if (eVar.getContext() == bk.j.f7725a) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext".toString());
            }
        }
    }

    @Override // bk.e
    public bk.i getContext() {
        return bk.j.f7725a;
    }
}
