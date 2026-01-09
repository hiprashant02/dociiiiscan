package wk;

import bk.i;
import kotlinx.coroutines.flow.internal.ChildCancelledException;
import xk.c0;
/* compiled from: FlowCoroutine.kt */
/* loaded from: classes5.dex */
final class c<T> extends c0<T> {
    public c(i iVar, bk.e<? super T> eVar) {
        super(iVar, eVar);
    }

    @Override // sk.v1
    public boolean M(Throwable th2) {
        if (th2 instanceof ChildCancelledException) {
            return true;
        }
        return H(th2);
    }
}
