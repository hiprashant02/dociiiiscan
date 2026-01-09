package com.microsoft.identity.common.java.foci;

import com.ironsource.b9;
import com.microsoft.identity.common.java.AuthenticationConstants;
import com.microsoft.identity.common.java.authscheme.AbstractAuthenticationScheme;
import com.microsoft.identity.common.java.authscheme.BearerAuthenticationSchemeInternal;
import com.microsoft.identity.common.java.cache.BrokerOAuth2TokenCache;
import com.microsoft.identity.common.java.cache.ICacheRecord;
import com.microsoft.identity.common.java.controllers.BaseController;
import com.microsoft.identity.common.java.dto.IAccountRecord;
import com.microsoft.identity.common.java.dto.RefreshTokenRecord;
import com.microsoft.identity.common.java.exception.ClientException;
import com.microsoft.identity.common.java.logging.Logger;
import com.microsoft.identity.common.java.opentelemetry.OTelUtility;
import com.microsoft.identity.common.java.opentelemetry.SpanName;
import com.microsoft.identity.common.java.providers.microsoft.MicrosoftTokenResponse;
import com.microsoft.identity.common.java.providers.microsoft.microsoftsts.MicrosoftStsAuthorizationRequest;
import com.microsoft.identity.common.java.providers.microsoft.microsoftsts.MicrosoftStsOAuth2Configuration;
import com.microsoft.identity.common.java.providers.microsoft.microsoftsts.MicrosoftStsOAuth2Strategy;
import com.microsoft.identity.common.java.providers.microsoft.microsoftsts.MicrosoftStsTokenRequest;
import com.microsoft.identity.common.java.providers.oauth2.OAuth2StrategyParameters;
import com.microsoft.identity.common.java.providers.oauth2.OAuth2TokenCache;
import com.microsoft.identity.common.java.providers.oauth2.TokenResult;
import com.microsoft.identity.common.java.util.CommonURIBuilder;
import com.microsoft.identity.common.java.util.StringUtil;
import com.microsoft.identity.common.java.util.ported.ObjectUtils;
import io.opentelemetry.api.trace.Span;
import io.opentelemetry.context.Scope;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.UUID;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class FociQueryUtilities {
    private static final String TAG = "FociQueryUtilities";

    private static void brokerOAuth2TokenCacheSave(@NonNull OAuth2TokenCache oAuth2TokenCache, MicrosoftStsOAuth2Strategy microsoftStsOAuth2Strategy, TokenResult tokenResult, MicrosoftStsAuthorizationRequest microsoftStsAuthorizationRequest) {
        if (oAuth2TokenCache != null) {
            oAuth2TokenCache.save(microsoftStsOAuth2Strategy, microsoftStsAuthorizationRequest, (MicrosoftTokenResponse) tokenResult.getTokenResponse());
            return;
        }
        throw new NullPointerException("brokerOAuth2TokenCache is marked non-null but is null");
    }

    private static MicrosoftStsAuthorizationRequest createAuthRequest(@NonNull MicrosoftStsOAuth2Strategy microsoftStsOAuth2Strategy, @NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull IAccountRecord iAccountRecord, UUID uuid) {
        if (microsoftStsOAuth2Strategy != null) {
            if (str != null) {
                if (str2 != null) {
                    if (str3 != null) {
                        if (iAccountRecord != null) {
                            return ((MicrosoftStsAuthorizationRequest.Builder) ((MicrosoftStsAuthorizationRequest.Builder) ((MicrosoftStsAuthorizationRequest.Builder) microsoftStsOAuth2Strategy.createAuthorizationRequestBuilder(iAccountRecord).setClientId(str)).setRedirectUri(str2)).setCorrelationId(uuid).setScope(str3)).build();
                        }
                        throw new NullPointerException("accountRecord is marked non-null but is null");
                    }
                    throw new NullPointerException("scope is marked non-null but is null");
                }
                throw new NullPointerException("redirectUri is marked non-null but is null");
            }
            throw new NullPointerException("clientId is marked non-null but is null");
        }
        throw new NullPointerException("strategy is marked non-null but is null");
    }

    @NonNull
    public static MicrosoftStsTokenRequest createTokenRequest(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4, @NonNull MicrosoftStsOAuth2Strategy microsoftStsOAuth2Strategy, UUID uuid, @NonNull String str5) {
        if (str != null) {
            if (str2 != null) {
                if (str3 != null) {
                    if (str4 != null) {
                        if (microsoftStsOAuth2Strategy != null) {
                            if (str5 != null) {
                                MicrosoftStsTokenRequest createRefreshTokenRequest = microsoftStsOAuth2Strategy.createRefreshTokenRequest((AbstractAuthenticationScheme) new BearerAuthenticationSchemeInternal());
                                createRefreshTokenRequest.setClientId(str);
                                createRefreshTokenRequest.setScope(str2);
                                createRefreshTokenRequest.setCorrelationId(uuid);
                                createRefreshTokenRequest.setRefreshToken(str3);
                                createRefreshTokenRequest.setRedirectUri(str4);
                                createRefreshTokenRequest.setIdTokenVersion(str5);
                                return createRefreshTokenRequest;
                            }
                            throw new NullPointerException("idTokenVersion is marked non-null but is null");
                        }
                        throw new NullPointerException("strategy is marked non-null but is null");
                    }
                    throw new NullPointerException("redirectUri is marked non-null but is null");
                }
                throw new NullPointerException("refreshToken is marked non-null but is null");
            }
            throw new NullPointerException("scopes is marked non-null but is null");
        }
        throw new NullPointerException("clientId is marked non-null but is null");
    }

    public static boolean tryFociTokenWithGivenClientId(@NonNull BrokerOAuth2TokenCache brokerOAuth2TokenCache, @NonNull String str, @NonNull String str2, @NonNull ICacheRecord iCacheRecord) {
        if (brokerOAuth2TokenCache != null) {
            if (str != null) {
                if (str2 != null) {
                    if (iCacheRecord != null) {
                        return tryFociTokenWithGivenClientId(brokerOAuth2TokenCache, str, str2, iCacheRecord.getRefreshToken(), iCacheRecord.getAccount());
                    }
                    throw new NullPointerException("cacheRecord is marked non-null but is null");
                }
                throw new NullPointerException("redirectUri is marked non-null but is null");
            }
            throw new NullPointerException("clientId is marked non-null but is null");
        }
        throw new NullPointerException("brokerOAuth2TokenCache is marked non-null but is null");
    }

    public static boolean tryFociTokenWithGivenClientId(@NonNull OAuth2TokenCache oAuth2TokenCache, @NonNull String str, @NonNull String str2, @NonNull RefreshTokenRecord refreshTokenRecord, @NonNull IAccountRecord iAccountRecord) {
        String delimitedDefaultScopeString;
        if (oAuth2TokenCache != null) {
            if (str != null) {
                if (str2 != null) {
                    if (refreshTokenRecord != null) {
                        if (iAccountRecord != null) {
                            MicrosoftStsOAuth2Configuration microsoftStsOAuth2Configuration = new MicrosoftStsOAuth2Configuration();
                            CommonURIBuilder commonURIBuilder = new CommonURIBuilder();
                            commonURIBuilder.setScheme(AuthenticationConstants.HTTPS_PROTOCOL_STRING).setHost(refreshTokenRecord.getEnvironment()).setPath(StringUtil.isNullOrEmpty(iAccountRecord.getRealm()) ? "common" : iAccountRecord.getRealm());
                            try {
                                microsoftStsOAuth2Configuration.setAuthorityUrl(new URL(commonURIBuilder.build().toString()));
                                MicrosoftStsOAuth2Strategy microsoftStsOAuth2Strategy = new MicrosoftStsOAuth2Strategy(microsoftStsOAuth2Configuration, OAuth2StrategyParameters.builder().build());
                                String secret = refreshTokenRecord.getSecret();
                                if (ObjectUtils.equals(str, "87749df4-7ccf-48f8-aa87-704bad0e0e16")) {
                                    Span createSpan = OTelUtility.createSpan(SpanName.SetScopeForDMAgentForFoci.name());
                                    try {
                                        Scope makeCurrent = createSpan.makeCurrent();
                                        String str3 = "https://devicemgmt.teams.microsoft.com/.default " + BaseController.getDelimitedDefaultScopeString();
                                        Logger.info(TAG + ":tryFociTokenWithGivenClientId", "Teams agent client ID - making a test request with teams agent resource.");
                                        if (makeCurrent != null) {
                                            makeCurrent.close();
                                        }
                                        createSpan.end();
                                        delimitedDefaultScopeString = str3;
                                    } catch (Throwable th2) {
                                        createSpan.end();
                                        throw th2;
                                    }
                                } else {
                                    delimitedDefaultScopeString = BaseController.getDelimitedDefaultScopeString();
                                }
                                UUID randomUUID = UUID.randomUUID();
                                StringBuilder sb2 = new StringBuilder();
                                String str4 = TAG;
                                sb2.append(str4);
                                sb2.append(":tryFociTokenWithGivenClientId");
                                Logger.verbose(sb2.toString(), "Create the token request with correlationId [" + randomUUID + b9.i.f23668e);
                                MicrosoftStsTokenRequest createTokenRequest = createTokenRequest(str, delimitedDefaultScopeString, secret, str2, microsoftStsOAuth2Strategy, randomUUID, "2");
                                Logger.verbose(str4 + ":tryFociTokenWithGivenClientId", "Start refreshing token (to verify foci) with correlationId [" + randomUUID + b9.i.f23668e);
                                TokenResult requestToken = microsoftStsOAuth2Strategy.requestToken(createTokenRequest);
                                Logger.verbose(str4 + ":tryFociTokenWithGivenClientId", "Is the client ID able to use the foci? [" + requestToken.getSuccess() + "] with correlationId [" + randomUUID + b9.i.f23668e);
                                if (requestToken.getSuccess()) {
                                    MicrosoftStsAuthorizationRequest createAuthRequest = createAuthRequest(microsoftStsOAuth2Strategy, str, str2, delimitedDefaultScopeString, iAccountRecord, randomUUID);
                                    Logger.verbose(str4 + ":tryFociTokenWithGivenClientId", "Saving records to cache with client id" + str);
                                    brokerOAuth2TokenCacheSave(oAuth2TokenCache, microsoftStsOAuth2Strategy, requestToken, createAuthRequest);
                                }
                                return requestToken.getSuccess();
                            } catch (URISyntaxException e10) {
                                throw new ClientException("malformed_url", e10.getMessage(), e10);
                            }
                        }
                        throw new NullPointerException("accountRecord is marked non-null but is null");
                    }
                    throw new NullPointerException("refreshTokenRecord is marked non-null but is null");
                }
                throw new NullPointerException("redirectUri is marked non-null but is null");
            }
            throw new NullPointerException("clientId is marked non-null but is null");
        }
        throw new NullPointerException("brokerOAuth2TokenCache is marked non-null but is null");
    }
}
