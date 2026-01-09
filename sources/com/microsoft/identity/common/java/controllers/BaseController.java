package com.microsoft.identity.common.java.controllers;

import com.ironsource.b9;
import com.microsoft.identity.common.java.AuthenticationConstants;
import com.microsoft.identity.common.java.authorities.Authority;
import com.microsoft.identity.common.java.authorities.AzureActiveDirectoryAudience;
import com.microsoft.identity.common.java.authorities.AzureActiveDirectoryAuthority;
import com.microsoft.identity.common.java.authscheme.AbstractAuthenticationScheme;
import com.microsoft.identity.common.java.authscheme.ITokenAuthenticationSchemeInternal;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import com.microsoft.identity.common.java.cache.ICacheRecord;
import com.microsoft.identity.common.java.cache.MsalOAuth2TokenCache;
import com.microsoft.identity.common.java.commands.parameters.BrokerSilentTokenCommandParameters;
import com.microsoft.identity.common.java.commands.parameters.CommandParameters;
import com.microsoft.identity.common.java.commands.parameters.DeviceCodeFlowCommandParameters;
import com.microsoft.identity.common.java.commands.parameters.GenerateShrCommandParameters;
import com.microsoft.identity.common.java.commands.parameters.IHasExtraParameters;
import com.microsoft.identity.common.java.commands.parameters.InteractiveTokenCommandParameters;
import com.microsoft.identity.common.java.commands.parameters.RemoveAccountCommandParameters;
import com.microsoft.identity.common.java.commands.parameters.RopcTokenCommandParameters;
import com.microsoft.identity.common.java.commands.parameters.SilentTokenCommandParameters;
import com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters;
import com.microsoft.identity.common.java.constants.OAuth2SubErrorCode;
import com.microsoft.identity.common.java.dto.AccessTokenRecord;
import com.microsoft.identity.common.java.dto.AccountRecord;
import com.microsoft.identity.common.java.dto.IdTokenRecord;
import com.microsoft.identity.common.java.dto.RefreshTokenRecord;
import com.microsoft.identity.common.java.exception.ClientException;
import com.microsoft.identity.common.java.exception.ServiceException;
import com.microsoft.identity.common.java.foci.FociQueryUtilities;
import com.microsoft.identity.common.java.logging.DiagnosticContext;
import com.microsoft.identity.common.java.logging.Logger;
import com.microsoft.identity.common.java.providers.microsoft.MicrosoftAuthorizationRequest;
import com.microsoft.identity.common.java.providers.microsoft.MicrosoftTokenRequest;
import com.microsoft.identity.common.java.providers.microsoft.MicrosoftTokenResponse;
import com.microsoft.identity.common.java.providers.microsoft.microsoftsts.MicrosoftStsAuthorizationRequest;
import com.microsoft.identity.common.java.providers.oauth2.AuthorizationRequest;
import com.microsoft.identity.common.java.providers.oauth2.AuthorizationResponse;
import com.microsoft.identity.common.java.providers.oauth2.AuthorizationResult;
import com.microsoft.identity.common.java.providers.oauth2.IResult;
import com.microsoft.identity.common.java.providers.oauth2.OAuth2Strategy;
import com.microsoft.identity.common.java.providers.oauth2.OAuth2StrategyParameters;
import com.microsoft.identity.common.java.providers.oauth2.OAuth2TokenCache;
import com.microsoft.identity.common.java.providers.oauth2.OpenIdConnectPromptParameter;
import com.microsoft.identity.common.java.providers.oauth2.TokenRequest;
import com.microsoft.identity.common.java.providers.oauth2.TokenResponse;
import com.microsoft.identity.common.java.providers.oauth2.TokenResult;
import com.microsoft.identity.common.java.request.SdkType;
import com.microsoft.identity.common.java.result.AcquireTokenResult;
import com.microsoft.identity.common.java.result.GenerateShrResult;
import com.microsoft.identity.common.java.result.LocalAuthenticationResult;
import com.microsoft.identity.common.java.telemetry.CliTelemInfo;
import com.microsoft.identity.common.java.telemetry.Telemetry;
import com.microsoft.identity.common.java.telemetry.events.CacheEndEvent;
import com.microsoft.identity.common.java.util.ObjectMapper;
import com.microsoft.identity.common.java.util.ResultUtil;
import com.microsoft.identity.common.java.util.SchemaUtil;
import com.microsoft.identity.common.java.util.StringUtil;
import com.microsoft.identity.common.java.util.ported.PropertyBag;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Pattern;
import lombok.NonNull;
/* loaded from: classes4.dex */
public abstract class BaseController {
    private static final String TAG = "BaseController";

    private AccountRecord getAccountWithFRTIfAvailable(@NonNull SilentTokenCommandParameters silentTokenCommandParameters, @NonNull MsalOAuth2TokenCache msalOAuth2TokenCache) {
        if (silentTokenCommandParameters != null) {
            if (msalOAuth2TokenCache != null) {
                String str = TAG + ":getAccountWithFRTIfAvailable";
                String homeAccountId = silentTokenCommandParameters.getAccount().getHomeAccountId();
                String clientId = silentTokenCommandParameters.getClientId();
                RefreshTokenRecord familyRefreshTokenForHomeAccountId = msalOAuth2TokenCache.getFamilyRefreshTokenForHomeAccountId(homeAccountId);
                if (familyRefreshTokenForHomeAccountId != null) {
                    try {
                        FociQueryUtilities.tryFociTokenWithGivenClientId(silentTokenCommandParameters.getOAuth2TokenCache(), clientId, silentTokenCommandParameters.getRedirectUri(), familyRefreshTokenForHomeAccountId, silentTokenCommandParameters.getAccount());
                        return silentTokenCommandParameters.getOAuth2TokenCache().getAccountByLocalAccountId(null, clientId, silentTokenCommandParameters.getAccount().getLocalAccountId());
                    } catch (ClientException | IOException e10) {
                        Logger.warn(str, "Error while attempting to validate client: " + clientId + " is part of family " + e10.getMessage());
                    }
                } else {
                    Logger.info(str, "No Foci tokens found for homeAccountId " + homeAccountId);
                }
                return null;
            }
            throw new NullPointerException("msalOAuth2TokenCache is marked non-null but is null");
        }
        throw new NullPointerException("parameters is marked non-null but is null");
    }

    private AccountRecord getCachedAccountRecordFromCallingAppCache(@NonNull SilentTokenCommandParameters silentTokenCommandParameters) {
        if (silentTokenCommandParameters != null) {
            boolean equalsIgnoreCase = Authority.B2C.equalsIgnoreCase(silentTokenCommandParameters.getAuthority().getAuthorityTypeString());
            String clientId = silentTokenCommandParameters.getClientId();
            String homeAccountId = silentTokenCommandParameters.getAccount().getHomeAccountId();
            String localAccountId = silentTokenCommandParameters.getAccount().getLocalAccountId();
            String environment = silentTokenCommandParameters.getAccount().getEnvironment();
            if (equalsIgnoreCase) {
                return silentTokenCommandParameters.getOAuth2TokenCache().getAccountByHomeAccountId(null, clientId, homeAccountId);
            }
            return silentTokenCommandParameters.getOAuth2TokenCache().getAccountByLocalAccountId(environment, clientId, localAccountId);
        }
        throw new NullPointerException("parameters is marked non-null but is null");
    }

    public static String getDelimitedDefaultScopeString() {
        StringBuilder sb2 = new StringBuilder();
        for (String str : AuthenticationConstants.DEFAULT_SCOPES) {
            sb2.append(str);
            sb2.append(' ');
        }
        return sb2.toString().trim();
    }

    public static void logResult(@NonNull String str, @NonNull IResult iResult) {
        AuthorizationResult authorizationResult;
        if (str != null) {
            if (iResult != null) {
                String str2 = str + ":" + iResult.getClass().getSimpleName();
                if (iResult.getSuccess()) {
                    Logger.info(str2, "Success Result");
                    ResultUtil.logExposedFieldsOfObject(str2, iResult.getSuccessResponse());
                } else {
                    Logger.warn(str2, "Failure Result");
                    if (iResult.getErrorResponse() != null) {
                        if (iResult.getErrorResponse().getError() != null) {
                            Logger.warn(str2, "Error: " + iResult.getErrorResponse().getError());
                        }
                        if (iResult.getErrorResponse().getErrorDescription() != null) {
                            Logger.warnPII(str2, "Description: " + iResult.getErrorResponse().getErrorDescription());
                        }
                        ResultUtil.logExposedFieldsOfObject(str2, iResult.getErrorResponse());
                    }
                }
                if (iResult instanceof AuthorizationResult) {
                    if (((AuthorizationResult) iResult).getAuthorizationStatus() != null) {
                        Logger.info(str2, "Authorization Status: " + authorizationResult.getAuthorizationStatus().toString());
                        return;
                    }
                    return;
                }
                return;
            }
            throw new NullPointerException("result is marked non-null but is null");
        }
        throw new NullPointerException("tag is marked non-null but is null");
    }

    private void setBuilderProperties(@NonNull AuthorizationRequest.Builder builder, @NonNull TokenCommandParameters tokenCommandParameters, InteractiveTokenCommandParameters interactiveTokenCommandParameters, HashMap<String, String> hashMap) {
        if (builder != null) {
            if (tokenCommandParameters != null) {
                builder.setExtraQueryParams(interactiveTokenCommandParameters.getExtraQueryStringParameters()).setClaims(tokenCommandParameters.getClaimsRequestJson()).setRequestHeaders(hashMap).setWebViewZoomEnabled(interactiveTokenCommandParameters.isWebViewZoomEnabled()).setWebViewZoomControlsEnabled(interactiveTokenCommandParameters.isWebViewZoomControlsEnabled());
                if (builder instanceof MicrosoftStsAuthorizationRequest.Builder) {
                    MicrosoftStsAuthorizationRequest.Builder builder2 = (MicrosoftStsAuthorizationRequest.Builder) builder;
                    builder2.setLoginHint(interactiveTokenCommandParameters.getLoginHint()).setPrompt(interactiveTokenCommandParameters.getPrompt().toString());
                    String installedCompanyPortalVersion = tokenCommandParameters.getPlatformComponents().getPlatformUtil().getInstalledCompanyPortalVersion();
                    if (!StringUtil.isNullOrEmpty(installedCompanyPortalVersion)) {
                        builder2.setInstalledCompanyPortalVersion(installedCompanyPortalVersion);
                        return;
                    }
                    return;
                }
                return;
            }
            throw new NullPointerException("parameters is marked non-null but is null");
        }
        throw new NullPointerException("builder is marked non-null but is null");
    }

    private TokenResult strategyRequestToken(@NonNull OAuth2Strategy oAuth2Strategy, TokenRequest tokenRequest) {
        if (oAuth2Strategy != null) {
            return oAuth2Strategy.requestToken(tokenRequest);
        }
        throw new NullPointerException("strategy is marked non-null but is null");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean accessTokenIsNull(@NonNull ICacheRecord iCacheRecord) {
        if (iCacheRecord != null) {
            if (iCacheRecord.getAccessToken() == null) {
                return true;
            }
            return false;
        }
        throw new NullPointerException("cacheRecord is marked non-null but is null");
    }

    public abstract AcquireTokenResult acquireDeviceCodeFlowToken(AuthorizationResult authorizationResult, DeviceCodeFlowCommandParameters deviceCodeFlowCommandParameters);

    public abstract AcquireTokenResult acquireToken(InteractiveTokenCommandParameters interactiveTokenCommandParameters);

    public abstract AcquireTokenResult acquireTokenSilent(SilentTokenCommandParameters silentTokenCommandParameters);

    public AcquireTokenResult acquireTokenWithPassword(@NonNull RopcTokenCommandParameters ropcTokenCommandParameters) {
        if (ropcTokenCommandParameters != null) {
            StringBuilder sb2 = new StringBuilder();
            String str = TAG;
            sb2.append(str);
            sb2.append(":acquireToken");
            Logger.verbose(sb2.toString(), "Acquiring token...");
            AcquireTokenResult acquireTokenResult = new AcquireTokenResult();
            ropcTokenCommandParameters.validate();
            RopcTokenCommandParameters build = ((RopcTokenCommandParameters.RopcTokenCommandParametersBuilder) ropcTokenCommandParameters.toBuilder().scopes(addDefaultScopes(ropcTokenCommandParameters))).build();
            logParameters(str, build);
            build.getPlatformComponents().getPlatformUtil().throwIfNetworkNotAvailable(build.isPowerOptCheckEnabled());
            Authority.KnownAuthorityResult knownAuthorityResult = Authority.getKnownAuthorityResult(build.getAuthority());
            if (knownAuthorityResult.getKnown()) {
                OAuth2Strategy createOAuth2Strategy = build.getAuthority().createOAuth2Strategy(OAuth2StrategyParameters.builder().platformComponents(ropcTokenCommandParameters.getPlatformComponents()).authenticationScheme(ropcTokenCommandParameters.getAuthenticationScheme()).build());
                TokenResult requestToken = createOAuth2Strategy.requestToken(createOAuth2Strategy.createRopcTokenRequest(build));
                acquireTokenResult.setTokenResult(requestToken);
                OAuth2TokenCache oAuth2TokenCache = ropcTokenCommandParameters.getOAuth2TokenCache();
                if (requestToken != null && requestToken.getSuccess()) {
                    List<ICacheRecord> saveAndLoadAggregatedAccountData = oAuth2TokenCache.saveAndLoadAggregatedAccountData(createOAuth2Strategy, getAuthorizationRequest(createOAuth2Strategy, ropcTokenCommandParameters), requestToken.getTokenResponse());
                    LocalAuthenticationResult localAuthenticationResult = new LocalAuthenticationResult(finalizeCacheRecordForResult(saveAndLoadAggregatedAccountData.get(0), ropcTokenCommandParameters.getAuthenticationScheme()), saveAndLoadAggregatedAccountData, ropcTokenCommandParameters.getSdkType(), false);
                    if (requestToken.getCliTelemInfo() != null) {
                        CliTelemInfo cliTelemInfo = requestToken.getCliTelemInfo();
                        localAuthenticationResult.setSpeRing(cliTelemInfo.getSpeRing());
                        localAuthenticationResult.setRefreshTokenAge(cliTelemInfo.getRefreshTokenAge());
                        Telemetry.emit(new CacheEndEvent().putSpeInfo(requestToken.getCliTelemInfo().getSpeRing()));
                    } else {
                        Telemetry.emit(new CacheEndEvent());
                    }
                    acquireTokenResult.setLocalAuthenticationResult(localAuthenticationResult);
                }
                return acquireTokenResult;
            }
            Logger.error(str + ":acquireToken", "Authority is not known.", knownAuthorityResult.getClientException());
            throw knownAuthorityResult.getClientException();
        }
        throw new NullPointerException("parameters is marked non-null but is null");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Set<String> addDefaultScopes(@NonNull TokenCommandParameters tokenCommandParameters) {
        if (tokenCommandParameters != null) {
            Set<String> scopes = tokenCommandParameters.getScopes();
            scopes.addAll(AuthenticationConstants.DEFAULT_SCOPES);
            scopes.removeAll(Arrays.asList("", null));
            return scopes;
        }
        throw new NullPointerException("commandParameters is marked non-null but is null");
    }

    protected boolean canEqual(Object obj) {
        return obj instanceof BaseController;
    }

    public abstract AuthorizationResult deviceCodeFlowAuthRequest(DeviceCodeFlowCommandParameters deviceCodeFlowCommandParameters);

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof BaseController) && ((BaseController) obj).canEqual(this)) {
            return true;
        }
        return false;
    }

    public ICacheRecord finalizeCacheRecordForResult(@NonNull ICacheRecord iCacheRecord, @NonNull AbstractAuthenticationScheme abstractAuthenticationScheme) {
        if (iCacheRecord != null) {
            if (abstractAuthenticationScheme != null) {
                if ((abstractAuthenticationScheme instanceof ITokenAuthenticationSchemeInternal) && !StringUtil.isNullOrEmpty(iCacheRecord.getAccessToken().getSecret())) {
                    iCacheRecord.getAccessToken().setSecret(((ITokenAuthenticationSchemeInternal) abstractAuthenticationScheme).getAccessTokenForScheme(iCacheRecord.getAccessToken().getSecret()));
                }
                return iCacheRecord;
            }
            throw new NullPointerException("scheme is marked non-null but is null");
        }
        throw new NullPointerException("cacheRecord is marked non-null but is null");
    }

    public abstract GenerateShrResult generateSignedHttpRequest(GenerateShrCommandParameters generateShrCommandParameters);

    public abstract List<ICacheRecord> getAccounts(CommandParameters commandParameters);

    /* JADX INFO: Access modifiers changed from: protected */
    public AuthorizationRequest getAuthorizationRequest(@NonNull OAuth2Strategy oAuth2Strategy, @NonNull TokenCommandParameters tokenCommandParameters) {
        if (oAuth2Strategy != null) {
            if (tokenCommandParameters != null) {
                AuthorizationRequest.Builder createAuthorizationRequestBuilder = oAuth2Strategy.createAuthorizationRequestBuilder(tokenCommandParameters.getAccount());
                initializeAuthorizationRequestBuilder(createAuthorizationRequestBuilder, tokenCommandParameters);
                return createAuthorizationRequestBuilder.build();
            }
            throw new NullPointerException("parameters is marked non-null but is null");
        }
        throw new NullPointerException("strategy is marked non-null but is null");
    }

    public ICacheRecord getCacheRecord(@NonNull SilentTokenCommandParameters silentTokenCommandParameters) {
        if (silentTokenCommandParameters != null) {
            return silentTokenCommandParameters.getOAuth2TokenCache().loadWithAggregatedAccountData(silentTokenCommandParameters.getClientId(), silentTokenCommandParameters.getApplicationIdentifier(), silentTokenCommandParameters.getMamEnrollmentId(), StringUtil.join(TokenAuthenticationScheme.SCHEME_DELIMITER, silentTokenCommandParameters.getScopes()), getCachedAccountRecord(silentTokenCommandParameters), silentTokenCommandParameters.getAuthenticationScheme()).get(0);
        }
        throw new NullPointerException("parameters is marked non-null but is null");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AccountRecord getCachedAccountRecord(@NonNull SilentTokenCommandParameters silentTokenCommandParameters) {
        String str;
        if (silentTokenCommandParameters != null) {
            String str2 = TAG + ":getCachedAccountRecord";
            if (silentTokenCommandParameters.getAccount() != null) {
                boolean equalsIgnoreCase = Authority.B2C.equalsIgnoreCase(silentTokenCommandParameters.getAuthority().getAuthorityTypeString());
                AccountRecord cachedAccountRecordFromCallingAppCache = getCachedAccountRecordFromCallingAppCache(silentTokenCommandParameters);
                if (cachedAccountRecordFromCallingAppCache != null) {
                    return cachedAccountRecordFromCallingAppCache;
                }
                Logger.info(str2, "Account not found in app cache..");
                AccountRecord cachedAccountRecordFromAllCaches = getCachedAccountRecordFromAllCaches(silentTokenCommandParameters);
                if (cachedAccountRecordFromAllCaches == null) {
                    String clientId = silentTokenCommandParameters.getClientId();
                    String homeAccountId = silentTokenCommandParameters.getAccount().getHomeAccountId();
                    if (Logger.isAllowPii()) {
                        Logger.errorPII(str2, "No accounts found for clientId [" + clientId + "], homeAccountId [" + homeAccountId + b9.i.f23668e, null);
                    } else {
                        Logger.error(str2, "No accounts found for clientId [" + clientId + b9.i.f23668e, null);
                    }
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("No cached accounts found for the supplied ");
                    if (equalsIgnoreCase) {
                        str = "homeAccountId";
                    } else {
                        str = "localAccountId";
                    }
                    sb2.append(str);
                    throw new ClientException("no_account_found", sb2.toString());
                }
                return cachedAccountRecordFromAllCaches;
            }
            throw new ClientException("no_account_found", "No cached accounts found for the supplied homeAccountId and clientId");
        }
        throw new NullPointerException("parameters is marked non-null but is null");
    }

    protected AccountRecord getCachedAccountRecordFromAllCaches(@NonNull SilentTokenCommandParameters silentTokenCommandParameters) {
        if (silentTokenCommandParameters != null) {
            if (silentTokenCommandParameters.getOAuth2TokenCache() instanceof MsalOAuth2TokenCache) {
                return getAccountWithFRTIfAvailable(silentTokenCommandParameters, (MsalOAuth2TokenCache) silentTokenCommandParameters.getOAuth2TokenCache());
            }
            return null;
        }
        throw new NullPointerException("parameters is marked non-null but is null");
    }

    public abstract List<ICacheRecord> getCurrentAccount(CommandParameters commandParameters);

    public abstract boolean getDeviceMode(CommandParameters commandParameters);

    public OAuth2Strategy getStrategy(@NonNull SilentTokenCommandParameters silentTokenCommandParameters) {
        if (silentTokenCommandParameters != null) {
            return silentTokenCommandParameters.getAuthority().createOAuth2Strategy(OAuth2StrategyParameters.builder().platformComponents(silentTokenCommandParameters.getPlatformComponents()).authenticationScheme(silentTokenCommandParameters.getAuthenticationScheme()).build());
        }
        throw new NullPointerException("parameters is marked non-null but is null");
    }

    public OAuth2TokenCache getTokenCache(@NonNull SilentTokenCommandParameters silentTokenCommandParameters) {
        if (silentTokenCommandParameters != null) {
            return silentTokenCommandParameters.getOAuth2TokenCache();
        }
        throw new NullPointerException("parameters is marked non-null but is null");
    }

    public int hashCode() {
        return 1;
    }

    protected boolean idTokenIsNull(@NonNull ICacheRecord iCacheRecord, @NonNull SdkType sdkType) {
        IdTokenRecord idToken;
        if (iCacheRecord != null) {
            if (sdkType != null) {
                if (sdkType == SdkType.ADAL) {
                    idToken = iCacheRecord.getV1IdToken();
                } else {
                    idToken = iCacheRecord.getIdToken();
                }
                if (idToken == null) {
                    return true;
                }
                return false;
            }
            throw new NullPointerException("sdkType is marked non-null but is null");
        }
        throw new NullPointerException("cacheRecord is marked non-null but is null");
    }

    protected final AuthorizationRequest.Builder initializeAuthorizationRequestBuilder(@NonNull AuthorizationRequest.Builder builder, @NonNull TokenCommandParameters tokenCommandParameters) {
        UUID uuid;
        if (builder != null) {
            if (tokenCommandParameters != null) {
                try {
                    uuid = UUID.fromString(DiagnosticContext.INSTANCE.getRequestContext().get("correlation_id"));
                } catch (IllegalArgumentException e10) {
                    Logger.error(TAG, "correlation id from diagnostic context is not a UUID", e10);
                    uuid = null;
                }
                builder.setClientId(tokenCommandParameters.getClientId()).setRedirectUri(tokenCommandParameters.getRedirectUri());
                boolean z10 = builder instanceof MicrosoftAuthorizationRequest.Builder;
                if (z10) {
                    ((MicrosoftAuthorizationRequest.Builder) builder).setCorrelationId(uuid);
                }
                boolean z11 = builder instanceof MicrosoftStsAuthorizationRequest.Builder;
                if (z11) {
                    ((MicrosoftStsAuthorizationRequest.Builder) builder).setApplicationIdentifier(tokenCommandParameters.getApplicationIdentifier());
                }
                Set<String> scopes = tokenCommandParameters.getScopes();
                if (tokenCommandParameters instanceof InteractiveTokenCommandParameters) {
                    InteractiveTokenCommandParameters interactiveTokenCommandParameters = (InteractiveTokenCommandParameters) tokenCommandParameters;
                    if (z10) {
                        MicrosoftStsAuthorizationRequest.Builder builder2 = (MicrosoftStsAuthorizationRequest.Builder) builder;
                        builder2.setTokenScope(StringUtil.join(TokenAuthenticationScheme.SCHEME_DELIMITER, tokenCommandParameters.getScopes()));
                        if (interactiveTokenCommandParameters.getAuthority() instanceof AzureActiveDirectoryAuthority) {
                            AzureActiveDirectoryAuthority azureActiveDirectoryAuthority = (AzureActiveDirectoryAuthority) interactiveTokenCommandParameters.getAuthority();
                            ((MicrosoftStsAuthorizationRequest.Builder) builder2.setAuthority(azureActiveDirectoryAuthority.getAuthorityURL()).setMultipleCloudAware(azureActiveDirectoryAuthority.isMultipleCloudsSupported()).setState(interactiveTokenCommandParameters.getPlatformComponents().getStateGenerator().generate())).setSlice(azureActiveDirectoryAuthority.mSlice).setApplicationIdentifier(tokenCommandParameters.getApplicationIdentifier());
                        }
                    }
                    if (interactiveTokenCommandParameters.getExtraScopesToConsent() != null) {
                        scopes.addAll(interactiveTokenCommandParameters.getExtraScopesToConsent());
                    }
                    HashMap<String, String> hashMap = new HashMap<>();
                    if (interactiveTokenCommandParameters.getRequestHeaders() != null) {
                        hashMap.putAll(interactiveTokenCommandParameters.getRequestHeaders());
                    }
                    hashMap.put("x-app-name", tokenCommandParameters.getApplicationName());
                    hashMap.put("x-app-ver", tokenCommandParameters.getApplicationVersion());
                    hashMap.put("x-ms-PKeyAuth", "1.0");
                    setBuilderProperties(builder, tokenCommandParameters, interactiveTokenCommandParameters, hashMap);
                    if (!StringUtil.isNullOrEmpty(interactiveTokenCommandParameters.getLoginHint()) && interactiveTokenCommandParameters.getPrompt() == OpenIdConnectPromptParameter.SELECT_ACCOUNT && z11) {
                        ((MicrosoftStsAuthorizationRequest.Builder) builder).setPrompt(null);
                    }
                }
                builder.setScope(StringUtil.join(TokenAuthenticationScheme.SCHEME_DELIMITER, scopes));
                return builder;
            }
            throw new NullPointerException("parameters is marked non-null but is null");
        }
        throw new NullPointerException("builder is marked non-null but is null");
    }

    protected boolean isMsaAccount(MicrosoftTokenResponse microsoftTokenResponse) {
        return AzureActiveDirectoryAudience.MSA_MEGA_TENANT_ID.equalsIgnoreCase(SchemaUtil.getTenantId(microsoftTokenResponse.getClientInfo(), microsoftTokenResponse.getIdToken()));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isRequestAuthorityRealmSameAsATRealm(@NonNull Authority authority, @NonNull AccessTokenRecord accessTokenRecord) {
        if (authority != null) {
            if (accessTokenRecord != null) {
                if (!(authority instanceof AzureActiveDirectoryAuthority)) {
                    return true;
                }
                AzureActiveDirectoryAuthority azureActiveDirectoryAuthority = (AzureActiveDirectoryAuthority) authority;
                if (AzureActiveDirectoryAudience.isHomeTenantAlias(azureActiveDirectoryAuthority.getAudience().getTenantId())) {
                    return accessTokenRecord.getHomeAccountId().split(Pattern.quote("."))[1].equalsIgnoreCase(accessTokenRecord.getRealm());
                }
                return azureActiveDirectoryAuthority.getAudience().getTenantUuidForAlias(authority.getAuthorityURL().toString()).equalsIgnoreCase(accessTokenRecord.getRealm());
            }
            throw new NullPointerException("accessTokenRecord is marked non-null but is null");
        }
        throw new NullPointerException("requestAuthority is marked non-null but is null");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void logParameters(String str, Object obj) {
        String str2 = str + ":" + obj.getClass().getSimpleName();
        if (Logger.isAllowPii()) {
            Logger.infoPII(str2, ObjectMapper.serializeObjectToJsonString(obj));
        } else {
            Logger.info(str2, ObjectMapper.serializeExposedFieldsOfObjectToJsonString(obj));
        }
    }

    public abstract void onFinishAuthorizationSession(int i10, int i11, @NonNull PropertyBag propertyBag);

    protected TokenResult performSilentTokenRequest(@NonNull OAuth2Strategy oAuth2Strategy, @NonNull RefreshTokenRecord refreshTokenRecord, @NonNull SilentTokenCommandParameters silentTokenCommandParameters) {
        if (oAuth2Strategy != null) {
            if (refreshTokenRecord != null) {
                if (silentTokenCommandParameters != null) {
                    StringBuilder sb2 = new StringBuilder();
                    String str = TAG;
                    sb2.append(str);
                    sb2.append(":performSilentTokenRequest");
                    Logger.info(sb2.toString(), "Requesting tokens...");
                    silentTokenCommandParameters.getPlatformComponents().getPlatformUtil().throwIfNetworkNotAvailable(silentTokenCommandParameters.isPowerOptCheckEnabled());
                    Authority.KnownAuthorityResult knownAuthorityResult = Authority.getKnownAuthorityResult(silentTokenCommandParameters.getAuthority());
                    if (knownAuthorityResult.getKnown()) {
                        TokenRequest createRefreshTokenRequest = oAuth2Strategy.createRefreshTokenRequest(silentTokenCommandParameters.getAuthenticationScheme());
                        createRefreshTokenRequest.setClientId(silentTokenCommandParameters.getClientId());
                        createRefreshTokenRequest.setScope(StringUtil.join(TokenAuthenticationScheme.SCHEME_DELIMITER, silentTokenCommandParameters.getScopes()));
                        createRefreshTokenRequest.setRefreshToken(refreshTokenRecord.getSecret());
                        if (createRefreshTokenRequest instanceof MicrosoftTokenRequest) {
                            MicrosoftTokenRequest microsoftTokenRequest = (MicrosoftTokenRequest) createRefreshTokenRequest;
                            microsoftTokenRequest.setClaims(silentTokenCommandParameters.getClaimsRequestJson());
                            microsoftTokenRequest.setClientAppName(silentTokenCommandParameters.getApplicationName());
                            microsoftTokenRequest.setClientAppVersion(silentTokenCommandParameters.getApplicationVersion());
                            if (silentTokenCommandParameters.getSdkType() == SdkType.ADAL) {
                                microsoftTokenRequest.setIdTokenVersion("1");
                            }
                            if (silentTokenCommandParameters instanceof BrokerSilentTokenCommandParameters) {
                                BrokerSilentTokenCommandParameters brokerSilentTokenCommandParameters = (BrokerSilentTokenCommandParameters) silentTokenCommandParameters;
                                microsoftTokenRequest.setBrokerVersion(brokerSilentTokenCommandParameters.getBrokerVersion());
                                microsoftTokenRequest.setPKeyAuthHeaderAllowed(brokerSilentTokenCommandParameters.isPKeyAuthHeaderAllowed());
                            }
                        }
                        if (!StringUtil.isNullOrEmpty(createRefreshTokenRequest.getScope())) {
                            Logger.infoPII(str + ":performSilentTokenRequest", "Scopes: [" + createRefreshTokenRequest.getScope() + b9.i.f23668e);
                        }
                        return strategyRequestToken(oAuth2Strategy, createRefreshTokenRequest);
                    }
                    throw knownAuthorityResult.getClientException();
                }
                throw new NullPointerException("parameters is marked non-null but is null");
            }
            throw new NullPointerException("refreshToken is marked non-null but is null");
        }
        throw new NullPointerException("strategy is marked non-null but is null");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public TokenResult performTokenRequest(@NonNull OAuth2Strategy oAuth2Strategy, @NonNull AuthorizationRequest authorizationRequest, @NonNull AuthorizationResponse authorizationResponse, @NonNull InteractiveTokenCommandParameters interactiveTokenCommandParameters) {
        if (oAuth2Strategy != null) {
            if (authorizationRequest != null) {
                if (authorizationResponse != null) {
                    if (interactiveTokenCommandParameters != null) {
                        interactiveTokenCommandParameters.getPlatformComponents().getPlatformUtil().throwIfNetworkNotAvailable(interactiveTokenCommandParameters.isPowerOptCheckEnabled());
                        TokenRequest createTokenRequest = oAuth2Strategy.createTokenRequest(authorizationRequest, authorizationResponse, interactiveTokenCommandParameters.getAuthenticationScheme());
                        if (createTokenRequest instanceof MicrosoftTokenRequest) {
                            MicrosoftTokenRequest microsoftTokenRequest = (MicrosoftTokenRequest) createTokenRequest;
                            microsoftTokenRequest.setClientAppName(interactiveTokenCommandParameters.getApplicationName());
                            microsoftTokenRequest.setClientAppVersion(interactiveTokenCommandParameters.getApplicationVersion());
                        }
                        if (interactiveTokenCommandParameters instanceof IHasExtraParameters) {
                            createTokenRequest.setExtraParameters(((IHasExtraParameters) interactiveTokenCommandParameters).getExtraParameters());
                        }
                        StringBuilder sb2 = new StringBuilder();
                        String str = TAG;
                        sb2.append(str);
                        sb2.append(":performTokenRequest");
                        ResultUtil.logExposedFieldsOfObject(sb2.toString(), createTokenRequest);
                        TokenResult requestToken = oAuth2Strategy.requestToken(createTokenRequest);
                        ResultUtil.logResult(str, requestToken);
                        return requestToken;
                    }
                    throw new NullPointerException("parameters is marked non-null but is null");
                }
                throw new NullPointerException("response is marked non-null but is null");
            }
            throw new NullPointerException("request is marked non-null but is null");
        }
        throw new NullPointerException("strategy is marked non-null but is null");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean refreshTokenIsNull(@NonNull ICacheRecord iCacheRecord) {
        if (iCacheRecord != null) {
            if (iCacheRecord.getRefreshToken() == null) {
                return true;
            }
            return false;
        }
        throw new NullPointerException("cacheRecord is marked non-null but is null");
    }

    public abstract boolean removeAccount(RemoveAccountCommandParameters removeAccountCommandParameters);

    public abstract boolean removeCurrentAccount(RemoveAccountCommandParameters removeAccountCommandParameters);

    /* JADX INFO: Access modifiers changed from: protected */
    public void renewAccessToken(@NonNull SilentTokenCommandParameters silentTokenCommandParameters, @NonNull AcquireTokenResult acquireTokenResult, @NonNull OAuth2TokenCache oAuth2TokenCache, @NonNull OAuth2Strategy oAuth2Strategy, @NonNull ICacheRecord iCacheRecord) {
        if (silentTokenCommandParameters == null) {
            throw new NullPointerException("parameters is marked non-null but is null");
        }
        if (acquireTokenResult == null) {
            throw new NullPointerException("acquireTokenSilentResult is marked non-null but is null");
        }
        if (oAuth2TokenCache == null) {
            throw new NullPointerException("tokenCache is marked non-null but is null");
        }
        if (oAuth2Strategy == null) {
            throw new NullPointerException("strategy is marked non-null but is null");
        }
        if (iCacheRecord != null) {
            String str = TAG + ":renewAccessToken";
            Logger.info(str, "Renewing access token...");
            RefreshTokenRecord refreshToken = iCacheRecord.getRefreshToken();
            logParameters(str, silentTokenCommandParameters);
            TokenResult performSilentTokenRequest = performSilentTokenRequest(oAuth2Strategy, refreshToken, silentTokenCommandParameters);
            acquireTokenResult.setTokenResult(performSilentTokenRequest);
            ResultUtil.logResult(str, performSilentTokenRequest);
            if (performSilentTokenRequest.getSuccess()) {
                Logger.info(str, "Token request was successful");
                List<ICacheRecord> saveAndLoadAggregatedAccountData = oAuth2TokenCache.saveAndLoadAggregatedAccountData(oAuth2Strategy, getAuthorizationRequest(oAuth2Strategy, silentTokenCommandParameters), performSilentTokenRequest.getTokenResponse());
                LocalAuthenticationResult localAuthenticationResult = new LocalAuthenticationResult(finalizeCacheRecordForResult(saveAndLoadAggregatedAccountData.get(0), silentTokenCommandParameters.getAuthenticationScheme()), saveAndLoadAggregatedAccountData, silentTokenCommandParameters.getSdkType(), false);
                if (performSilentTokenRequest.getCliTelemInfo() != null) {
                    CliTelemInfo cliTelemInfo = performSilentTokenRequest.getCliTelemInfo();
                    localAuthenticationResult.setSpeRing(cliTelemInfo.getSpeRing());
                    localAuthenticationResult.setRefreshTokenAge(cliTelemInfo.getRefreshTokenAge());
                    Telemetry.emit(new CacheEndEvent().putSpeInfo(performSilentTokenRequest.getCliTelemInfo().getSpeRing()));
                } else {
                    Telemetry.emit(new CacheEndEvent());
                }
                acquireTokenResult.setLocalAuthenticationResult(localAuthenticationResult);
                return;
            } else if (performSilentTokenRequest.getErrorResponse() != null) {
                String error = performSilentTokenRequest.getErrorResponse().getError();
                String subError = performSilentTokenRequest.getErrorResponse().getSubError();
                Logger.info(str, "Error: " + error + " Suberror: " + subError);
                if ("invalid_grant".equals(error) && OAuth2SubErrorCode.BAD_TOKEN.equals(subError)) {
                    Logger.info(str, "Refresh token is invalid, attempting to delete the RT from cache, result:" + oAuth2TokenCache.removeCredential(iCacheRecord.getRefreshToken()));
                }
                if ("service_not_available".equals(error)) {
                    throw new ServiceException("service_not_available", "AAD is not available.", performSilentTokenRequest.getErrorResponse().getStatusCode(), null);
                }
                return;
            } else {
                Logger.warn(str, "Invalid state, No token success or error response on the token result");
                return;
            }
        }
        throw new NullPointerException("cacheRecord is marked non-null but is null");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public List<ICacheRecord> saveTokens(@NonNull OAuth2Strategy oAuth2Strategy, @NonNull AuthorizationRequest authorizationRequest, @NonNull TokenResponse tokenResponse, @NonNull OAuth2TokenCache oAuth2TokenCache) {
        if (oAuth2Strategy != null) {
            if (authorizationRequest != null) {
                if (tokenResponse != null) {
                    if (oAuth2TokenCache != null) {
                        Logger.info(TAG + ":saveTokens", "Saving tokens...");
                        return oAuth2TokenCache.saveAndLoadAggregatedAccountData(oAuth2Strategy, authorizationRequest, tokenResponse);
                    }
                    throw new NullPointerException("tokenCache is marked non-null but is null");
                }
                throw new NullPointerException("tokenResponse is marked non-null but is null");
            }
            throw new NullPointerException("request is marked non-null but is null");
        }
        throw new NullPointerException("strategy is marked non-null but is null");
    }

    public TokenResult renewAccessToken(@NonNull SilentTokenCommandParameters silentTokenCommandParameters) {
        if (silentTokenCommandParameters != null) {
            StringBuilder sb2 = new StringBuilder();
            String str = TAG;
            sb2.append(str);
            sb2.append(":renewAccessToken");
            String sb3 = sb2.toString();
            Logger.info(sb3, "Renewing access token...");
            OAuth2Strategy strategy = getStrategy(silentTokenCommandParameters);
            OAuth2TokenCache tokenCache = getTokenCache(silentTokenCommandParameters);
            ICacheRecord cacheRecord = getCacheRecord(silentTokenCommandParameters);
            Logger.info(sb3, "Attempting renewal of Access Token because it's refresh-expired. RefreshIn was expired at " + cacheRecord.getAccessToken().getRefreshOn() + ". Regular expiry is at " + cacheRecord.getAccessToken().getExpiresOn() + ".Currently executing acquireTokenSilent(..), SilentTokenCommand with CorrelationId: " + silentTokenCommandParameters.getCorrelationId());
            RefreshTokenRecord refreshToken = cacheRecord.getRefreshToken();
            logParameters(str, silentTokenCommandParameters);
            TokenResult performSilentTokenRequest = performSilentTokenRequest(strategy, refreshToken, silentTokenCommandParameters);
            logResult(sb3, performSilentTokenRequest);
            if (performSilentTokenRequest.getSuccess()) {
                Logger.info(sb3, "Token request was successful");
                Logger.info(sb3, "Access token is refresh-expired. Removing from cache...");
                tokenCache.removeCredential(cacheRecord.getAccessToken());
                finalizeCacheRecordForResult(tokenCache.saveAndLoadAggregatedAccountData(strategy, getAuthorizationRequest(strategy, silentTokenCommandParameters), performSilentTokenRequest.getTokenResponse()).get(0), silentTokenCommandParameters.getAuthenticationScheme());
                if (performSilentTokenRequest.getCliTelemInfo() != null) {
                    Telemetry.emit(new CacheEndEvent().putSpeInfo(performSilentTokenRequest.getCliTelemInfo().getSpeRing()));
                } else {
                    Telemetry.emit(new CacheEndEvent());
                }
            } else if (performSilentTokenRequest.getErrorResponse() != null) {
                String error = performSilentTokenRequest.getErrorResponse().getError();
                String subError = performSilentTokenRequest.getErrorResponse().getSubError();
                Logger.warn(sb3, "Error: " + error + " Suberror: " + subError);
                if ("invalid_grant".equals(error) && OAuth2SubErrorCode.BAD_TOKEN.equals(subError)) {
                    boolean removeCredential = tokenCache.removeCredential(cacheRecord.getRefreshToken());
                    Logger.info(sb3, "Refresh token is invalid, attempting to delete the RT from cache, result:" + removeCredential);
                }
                if ("service_not_available".equals(error)) {
                    throw new ServiceException("service_not_available", "AAD is not available.", performSilentTokenRequest.getErrorResponse().getStatusCode(), null);
                }
            } else {
                Logger.warn(sb3, "Invalid state, No token success or error response on the token result");
            }
            return performSilentTokenRequest;
        }
        throw new NullPointerException("parameters is marked non-null but is null");
    }
}
