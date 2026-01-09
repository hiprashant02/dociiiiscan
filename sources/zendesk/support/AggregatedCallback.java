package zendesk.support;

import aj.a;
import aj.e;
import aj.f;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
/* loaded from: classes5.dex */
public final class AggregatedCallback<T> extends f<T> {
    private final Set<e<T>> callbackSet = Collections.synchronizedSet(new HashSet());

    public boolean add(f<T> fVar) {
        boolean isEmpty = this.callbackSet.isEmpty();
        this.callbackSet.add(e.a(fVar));
        return isEmpty;
    }

    public void cancel() {
        for (e<T> eVar : this.callbackSet) {
            eVar.cancel();
        }
        this.callbackSet.clear();
    }

    @Override // aj.f
    public void onError(a aVar) {
        for (e<T> eVar : this.callbackSet) {
            eVar.onError(aVar);
        }
        this.callbackSet.clear();
    }

    @Override // aj.f
    public void onSuccess(T t10) {
        for (e<T> eVar : this.callbackSet) {
            eVar.onSuccess(t10);
        }
        this.callbackSet.clear();
    }
}
