package zendesk.core;

import aj.a;
import aj.f;
/* loaded from: classes5.dex */
abstract class PassThroughErrorZendeskCallback<E> extends f<E> {
    private final f callback;

    /* JADX INFO: Access modifiers changed from: package-private */
    public PassThroughErrorZendeskCallback(f fVar) {
        this.callback = fVar;
    }

    @Override // aj.f
    public void onError(a aVar) {
        f fVar = this.callback;
        if (fVar != null) {
            fVar.onError(aVar);
        }
    }

    @Override // aj.f
    public abstract void onSuccess(E e10);
}
