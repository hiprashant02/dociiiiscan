package zendesk.support;

import bj.a;
import java.util.Collections;
import java.util.Map;
/* loaded from: classes5.dex */
public final class RequestUpdates {
    private final Map<String, Integer> requestIds;

    public RequestUpdates(Map<String, Integer> map) {
        if (map == null) {
            this.requestIds = Collections.emptyMap();
        } else {
            this.requestIds = map;
        }
    }

    public Map<String, Integer> getRequestUpdates() {
        return a.d(this.requestIds);
    }

    public boolean hasUpdatedRequests() {
        return !this.requestIds.isEmpty();
    }

    public boolean isRequestUnread(String str) {
        if (this.requestIds.containsKey(str) && this.requestIds.get(str).intValue() > 0) {
            return true;
        }
        return false;
    }

    public int totalUpdates() {
        int i10 = 0;
        for (Integer num : this.requestIds.values()) {
            i10 += num.intValue();
        }
        return i10;
    }
}
