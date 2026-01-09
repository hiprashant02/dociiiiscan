package zendesk.support.requestlist;

import aj.e;
import java.util.HashSet;
import java.util.Set;
/* loaded from: classes5.dex */
class CancelableCompositeCallback {
    private Set<e> zendeskCallbacks = new HashSet();

    public void add(e... eVarArr) {
        for (e eVar : eVarArr) {
            add(eVar);
        }
    }

    public void cancel() {
        for (e eVar : this.zendeskCallbacks) {
            eVar.cancel();
        }
        this.zendeskCallbacks.clear();
    }

    public void add(e eVar) {
        this.zendeskCallbacks.add(eVar);
    }
}
