package zendesk.support;

import bj.a;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes5.dex */
final class RequestDataList {
    final List<RequestData> requestDataList;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RequestDataList(List<RequestData> list) {
        ArrayList arrayList = new ArrayList(0);
        this.requestDataList = arrayList;
        if (a.i(list)) {
            arrayList.addAll(list);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && RequestDataList.class == obj.getClass()) {
            return this.requestDataList.equals(((RequestDataList) obj).requestDataList);
        }
        return false;
    }

    public int hashCode() {
        return this.requestDataList.hashCode();
    }
}
