package zendesk.core;

import com.microsoft.identity.common.java.providers.oauth2.IDToken;
import java.util.Date;
import md.c;
/* loaded from: classes5.dex */
public class CoreSettings implements Settings {
    private AuthenticationType authentication;
    @c("brand_id")
    private String brandId;
    private String identifier;
    @c(IDToken.UPDATED_AT)
    private Date updatedAt;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CoreSettings(Date date, AuthenticationType authenticationType) {
        this.updatedAt = date;
        this.authentication = authenticationType;
    }

    public AuthenticationType getAuthentication() {
        return this.authentication;
    }

    Date getUpdatedAt() {
        if (this.updatedAt != null) {
            return new Date(this.updatedAt.getTime());
        }
        return new Date(0L);
    }
}
