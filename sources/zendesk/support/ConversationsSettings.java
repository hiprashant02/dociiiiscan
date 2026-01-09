package zendesk.support;
/* loaded from: classes5.dex */
class ConversationsSettings {
    private static ConversationsSettings DEFAULT = new ConversationsSettings(false);
    private boolean enabled;

    ConversationsSettings(boolean z10) {
        this.enabled = z10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ConversationsSettings defaultSettings() {
        return DEFAULT;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isEnabled() {
        return this.enabled;
    }

    ConversationsSettings() {
    }
}
