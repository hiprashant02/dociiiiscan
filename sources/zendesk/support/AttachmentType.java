package zendesk.support;

import javax.mail.Part;
/* loaded from: classes5.dex */
public enum AttachmentType {
    INLINE(Part.INLINE),
    BLOCK("block");
    
    private String attachmentType;

    AttachmentType(String str) {
        this.attachmentType = str;
    }

    public String getAttachmentType() {
        return this.attachmentType;
    }
}
