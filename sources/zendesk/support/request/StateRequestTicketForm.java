package zendesk.support.request;

import bj.g;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import zendesk.support.CustomField;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class StateRequestTicketForm implements Serializable {
    static final long NO_ID = -1;

    /* renamed from: id  reason: collision with root package name */
    private final long f56727id;
    private final Map<Long, String> ticketFields;

    public StateRequestTicketForm(long j10, List<CustomField> list) {
        this.f56727id = j10;
        this.ticketFields = fieldsToMap(list);
    }

    private static Map<Long, String> fieldsToMap(List<CustomField> list) {
        HashMap hashMap = new HashMap(list.size());
        for (CustomField customField : list) {
            if (customField != null && g.b(customField.getValueString())) {
                hashMap.put(customField.getId(), customField.getValueString());
            }
        }
        return hashMap;
    }

    private static List<CustomField> mapToFields(Map<Long, String> map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<Long, String> entry : map.entrySet()) {
            arrayList.add(new CustomField(entry.getKey(), entry.getValue()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getId() {
        return this.f56727id;
    }

    Map<Long, String> getTicketFields() {
        return this.ticketFields;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<CustomField> getTicketFieldsForApi() {
        return mapToFields(this.ticketFields);
    }

    StateRequestTicketForm(List<CustomField> list) {
        this(-1L, list);
    }
}
