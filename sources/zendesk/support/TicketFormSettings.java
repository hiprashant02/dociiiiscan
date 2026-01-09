package zendesk.support;
/* loaded from: classes5.dex */
public class TicketFormSettings {
    private static TicketFormSettings DEFAULT = new TicketFormSettings(false);
    private boolean available;

    TicketFormSettings(boolean z10) {
        this.available = z10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static TicketFormSettings defaultSettings() {
        return DEFAULT;
    }

    public boolean isAvailable() {
        return this.available;
    }
}
