package zendesk.core;

import bj.g;
import com.zendesk.logger.Logger;
import dp.x;
import java.io.IOException;
/* loaded from: classes5.dex */
class ZendeskAccessProvider implements AccessProvider {
    private static final String LOG_TAG = "ZendeskAccessProvider";
    private final AccessService accessService;
    private final IdentityManager identityManager;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ZendeskAccessProvider(IdentityManager identityManager, AccessService accessService) {
        this.identityManager = identityManager;
        this.accessService = accessService;
    }

    @Override // zendesk.core.AccessProvider
    public x<AuthenticationResponse> getAuthTokenViaAnonymous(AnonymousIdentity anonymousIdentity) {
        Logger.b(LOG_TAG, "Requesting an access token for anonymous identity.", new Object[0]);
        try {
            return this.accessService.getAuthTokenForAnonymous(new AuthenticationRequestWrapper(new ApiAnonymousIdentity(anonymousIdentity, this.identityManager.getSdkGuid()))).execute();
        } catch (IOException e10) {
            Logger.d(LOG_TAG, e10.getMessage(), e10, new Object[0]);
            return null;
        }
    }

    @Override // zendesk.core.AccessProvider
    public x<AuthenticationResponse> getAuthTokenViaJwt(JwtIdentity jwtIdentity) {
        Logger.b(LOG_TAG, "Requesting an access token for jwt identity.", new Object[0]);
        if (g.d(jwtIdentity.getJwtUserIdentifier())) {
            Logger.e(LOG_TAG, AccessProvider.NO_JWT_ERROR_MESSAGE, new Object[0]);
            return null;
        }
        try {
            return this.accessService.getAuthTokenForJwt(new AuthenticationRequestWrapper(jwtIdentity)).execute();
        } catch (IOException e10) {
            Logger.d(LOG_TAG, e10.getMessage(), e10, new Object[0]);
            return null;
        }
    }
}
