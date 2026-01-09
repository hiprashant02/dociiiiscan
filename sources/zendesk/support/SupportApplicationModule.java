package zendesk.support;

import android.content.Context;
import java.util.Locale;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class SupportApplicationModule {
    private ApplicationScope applicationScope;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SupportApplicationModule(ApplicationScope applicationScope) {
        this.applicationScope = applicationScope;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Locale provideLocale() {
        return this.applicationScope.getLocale();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SupportSdkMetadata provideMetadata(Context context) {
        return new SupportSdkMetadata(context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ZendeskTracker providesZendeskTracker() {
        return this.applicationScope.getZendeskTracker();
    }
}
