package zendesk.core;

import bj.g;
import com.zendesk.logger.Logger;
/* loaded from: classes5.dex */
class ApiAnonymousIdentity implements Identity {
    private static final transient String LOG_TAG = "ApiAnonymousIdentity";
    private String email;
    private String name;
    private String sdkGuid;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ApiAnonymousIdentity(AnonymousIdentity anonymousIdentity, String str) {
        if (g.d(str)) {
            this.sdkGuid = "";
            Logger.k(LOG_TAG, "SdkGuid cannot be null or empty.", new Object[0]);
        } else {
            this.sdkGuid = str;
        }
        if (anonymousIdentity == null) {
            Logger.k(LOG_TAG, "Identity is null.", new Object[0]);
            return;
        }
        this.email = anonymousIdentity.getEmail();
        this.name = anonymousIdentity.getName();
    }
}
