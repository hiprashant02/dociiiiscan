package zendesk.support;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public interface ZendeskTracker {
    void requestCreated();

    void requestUpdated();

    /* loaded from: classes5.dex */
    public static class DefaultTracker implements ZendeskTracker {
        @Override // zendesk.support.ZendeskTracker
        public void requestCreated() {
        }

        @Override // zendesk.support.ZendeskTracker
        public void requestUpdated() {
        }
    }
}
