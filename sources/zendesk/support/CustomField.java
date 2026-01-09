package zendesk.support;

import bj.a;
import com.zendesk.logger.Logger;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes5.dex */
public class CustomField implements Serializable {
    private static final String LOG_TAG = "CustomField";

    /* renamed from: id  reason: collision with root package name */
    private Long f56689id;
    private Object value;

    public CustomField(Long l10, Object obj) {
        this.f56689id = l10;
        this.value = obj;
    }

    public Long getId() {
        return this.f56689id;
    }

    @Deprecated
    public String getValue() {
        Object obj = this.value;
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof Boolean) {
            return String.valueOf(obj);
        }
        Logger.k(LOG_TAG, "Custom Field Value is of a type other than String or Boolean. Is this a multi-select field?", new Object[0]);
        return null;
    }

    public Boolean getValueBoolean() {
        Object obj = this.value;
        if (obj == null) {
            return null;
        }
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        Logger.k(LOG_TAG, "Custom field value is not a boolean", new Object[0]);
        return null;
    }

    public List<String> getValueList() {
        Object obj = this.value;
        if (obj == null) {
            return null;
        }
        if (obj instanceof List) {
            List<Object> list = (List) obj;
            if (a.i(list)) {
                ArrayList arrayList = new ArrayList(list.size());
                for (Object obj2 : list) {
                    arrayList.add(String.valueOf(obj2));
                }
                return arrayList;
            }
        }
        Logger.k(LOG_TAG, "Custom field value is not a list.", new Object[0]);
        return null;
    }

    public Object getValueObject() {
        return this.value;
    }

    public String getValueString() {
        Object obj = this.value;
        if (obj == null) {
            return null;
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        Logger.k(LOG_TAG, "Custom field value is not a string", new Object[0]);
        return null;
    }
}
