package zendesk.support;

import bj.a;
import java.util.List;
import md.c;
/* loaded from: classes5.dex */
public class EndUserComment {
    @c("uploads")
    private List<String> attachments;
    private String value;

    public List<String> getAttachments() {
        return a.c(this.attachments);
    }

    public void setAttachments(List<String> list) {
        this.attachments = list;
    }

    public void setValue(String str) {
        this.value = str;
    }
}
