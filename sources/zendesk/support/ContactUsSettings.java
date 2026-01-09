package zendesk.support;

import bj.a;
import java.util.Collections;
import java.util.List;
/* loaded from: classes5.dex */
class ContactUsSettings {
    private static ContactUsSettings DEFAULT = new ContactUsSettings(Collections.emptyList());
    private List<String> tags;

    ContactUsSettings(List<String> list) {
        this.tags = list;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ContactUsSettings defaultSettings() {
        return DEFAULT;
    }

    public List<String> getTags() {
        return a.c(this.tags);
    }

    ContactUsSettings() {
    }
}
