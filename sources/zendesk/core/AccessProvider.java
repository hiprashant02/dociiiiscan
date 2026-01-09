package zendesk.core;

import dp.x;
/* loaded from: classes5.dex */
interface AccessProvider {
    public static final String NO_JWT_ERROR_MESSAGE = "The jwt user identifier is null or empty. We cannot proceed to get an access token";

    x<AuthenticationResponse> getAuthTokenViaAnonymous(AnonymousIdentity anonymousIdentity);

    x<AuthenticationResponse> getAuthTokenViaJwt(JwtIdentity jwtIdentity);
}
