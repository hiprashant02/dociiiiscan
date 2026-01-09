package zendesk.support;
/* loaded from: classes5.dex */
class AttachmentSettings {
    private static AttachmentSettings DEFAULT = new AttachmentSettings(false, 0);
    private boolean enabled;
    private long maxAttachmentSize;

    AttachmentSettings(boolean z10, long j10) {
        this.enabled = z10;
        this.maxAttachmentSize = j10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static AttachmentSettings defaultSettings() {
        return DEFAULT;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getMaxAttachmentSize() {
        return this.maxAttachmentSize;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isEnabled() {
        return this.enabled;
    }

    AttachmentSettings() {
    }
}
