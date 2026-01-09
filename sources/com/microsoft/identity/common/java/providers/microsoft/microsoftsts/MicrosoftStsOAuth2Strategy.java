package com.microsoft.identity.common.java.providers.microsoft.microsoftsts;

import com.google.api.client.http.UrlEncodedParser;
import com.ironsource.b9;
import com.microsoft.identity.common.java.authscheme.AbstractAuthenticationScheme;
import com.microsoft.identity.common.java.authscheme.AuthenticationSchemeFactory;
import com.microsoft.identity.common.java.authscheme.PopAuthenticationSchemeInternal;
import com.microsoft.identity.common.java.authscheme.PopAuthenticationSchemeWithClientKeyInternal;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import com.microsoft.identity.common.java.cache.ICacheRecord;
import com.microsoft.identity.common.java.challengehandlers.PKeyAuthChallengeFactory;
import com.microsoft.identity.common.java.commands.parameters.RopcTokenCommandParameters;
import com.microsoft.identity.common.java.crypto.IDevicePopManager;
import com.microsoft.identity.common.java.dto.IAccountRecord;
import com.microsoft.identity.common.java.exception.ClientException;
import com.microsoft.identity.common.java.exception.ServiceException;
import com.microsoft.identity.common.java.flighting.CommonFlight;
import com.microsoft.identity.common.java.flighting.CommonFlightManager;
import com.microsoft.identity.common.java.logging.DiagnosticContext;
import com.microsoft.identity.common.java.logging.Logger;
import com.microsoft.identity.common.java.net.HttpClient;
import com.microsoft.identity.common.java.net.HttpConstants;
import com.microsoft.identity.common.java.net.HttpResponse;
import com.microsoft.identity.common.java.net.UrlConnectionHttpClient;
import com.microsoft.identity.common.java.opentelemetry.AttributeName;
import com.microsoft.identity.common.java.opentelemetry.SpanExtension;
import com.microsoft.identity.common.java.platform.Device;
import com.microsoft.identity.common.java.providers.microsoft.MicrosoftAuthorizationResponse;
import com.microsoft.identity.common.java.providers.microsoft.MicrosoftTokenErrorResponse;
import com.microsoft.identity.common.java.providers.microsoft.azureactivedirectory.AzureActiveDirectory;
import com.microsoft.identity.common.java.providers.microsoft.azureactivedirectory.AzureActiveDirectoryCloud;
import com.microsoft.identity.common.java.providers.microsoft.azureactivedirectory.ClientInfo;
import com.microsoft.identity.common.java.providers.microsoft.microsoftsts.MicrosoftStsAuthorizationRequest;
import com.microsoft.identity.common.java.providers.oauth2.AuthorizationResult;
import com.microsoft.identity.common.java.providers.oauth2.AuthorizationResultFactory;
import com.microsoft.identity.common.java.providers.oauth2.IAuthorizationStrategy;
import com.microsoft.identity.common.java.providers.oauth2.IDToken;
import com.microsoft.identity.common.java.providers.oauth2.OAuth2Strategy;
import com.microsoft.identity.common.java.providers.oauth2.OAuth2StrategyParameters;
import com.microsoft.identity.common.java.providers.oauth2.OpenIdProviderConfiguration;
import com.microsoft.identity.common.java.providers.oauth2.OpenIdProviderConfigurationClient;
import com.microsoft.identity.common.java.providers.oauth2.TokenErrorResponse;
import com.microsoft.identity.common.java.providers.oauth2.TokenRequest;
import com.microsoft.identity.common.java.providers.oauth2.TokenResult;
import com.microsoft.identity.common.java.telemetry.CliTelemInfo;
import com.microsoft.identity.common.java.util.CommonURIBuilder;
import com.microsoft.identity.common.java.util.HeaderSerializationUtil;
import com.microsoft.identity.common.java.util.ObjectMapper;
import com.microsoft.identity.common.java.util.ResultUtil;
import com.microsoft.identity.common.java.util.StringUtil;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class MicrosoftStsOAuth2Strategy extends OAuth2Strategy<MicrosoftStsAccessToken, MicrosoftStsAccount, MicrosoftStsAuthorizationRequest, MicrosoftStsAuthorizationRequest.Builder, IAuthorizationStrategy, MicrosoftStsOAuth2Configuration, OAuth2StrategyParameters, MicrosoftStsAuthorizationResponse, MicrosoftStsRefreshToken, MicrosoftStsTokenRequest, MicrosoftStsTokenResponse, TokenResult, AuthorizationResult> {
    private static final String RESOURCE_DEFAULT_SCOPE = "/.default";
    private static final String TAG = "MicrosoftStsOAuth2Strategy";
    private final HttpClient httpClient;
    private OpenIdProviderConfiguration mOpenIdProviderConfiguration;

    public MicrosoftStsOAuth2Strategy(@NonNull MicrosoftStsOAuth2Configuration microsoftStsOAuth2Configuration, @NonNull OAuth2StrategyParameters oAuth2StrategyParameters) {
        super(microsoftStsOAuth2Configuration, oAuth2StrategyParameters);
        this.httpClient = UrlConnectionHttpClient.getDefaultInstance();
        if (microsoftStsOAuth2Configuration != null) {
            if (oAuth2StrategyParameters != null) {
                setTokenEndpoint(microsoftStsOAuth2Configuration.getTokenEndpoint().toString());
                if (oAuth2StrategyParameters.isUsingOpenIdConfiguration()) {
                    loadOpenIdProviderConfiguration();
                    return;
                }
                return;
            }
            throw new NullPointerException("parameters is marked non-null but is null");
        }
        throw new NullPointerException("config is marked non-null but is null");
    }

    private String buildCloudSpecificTokenEndpoint(@NonNull MicrosoftStsAuthorizationResponse microsoftStsAuthorizationResponse) {
        if (microsoftStsAuthorizationResponse != null) {
            if (!StringUtil.isNullOrEmpty(microsoftStsAuthorizationResponse.getCloudInstanceHostName())) {
                try {
                    return new CommonURIBuilder(this.mTokenEndpoint).setHost(microsoftStsAuthorizationResponse.getCloudInstanceHostName()).build().toString();
                } catch (URISyntaxException e10) {
                    throw new ClientException("malformed_url", "Failed to construct token endpoint from getCloudInstanceHostName()", e10);
                }
            }
            return this.mTokenEndpoint;
        }
        throw new NullPointerException("response is marked non-null but is null");
    }

    private boolean cachedAccessTokenKidMatchesKeystoreKid(String str) {
        String deviceAtPopThumbprint = getDeviceAtPopThumbprint();
        if (StringUtil.isNullOrEmpty(deviceAtPopThumbprint)) {
            return false;
        }
        return deviceAtPopThumbprint.equals(str);
    }

    private String getCloudSpecificTokenEndpoint(MicrosoftAuthorizationResponse microsoftAuthorizationResponse) {
        if (StringUtil.isNullOrEmpty(microsoftAuthorizationResponse.getCloudInstanceHostName())) {
            return this.mTokenEndpoint;
        }
        return buildCloudSpecificTokenEndpoint((MicrosoftStsAuthorizationResponse) microsoftAuthorizationResponse);
    }

    private String getIssuerCacheIdentifierFromAuthority(URL url) {
        AzureActiveDirectoryCloud azureActiveDirectoryCloud = AzureActiveDirectory.getAzureActiveDirectoryCloud(url);
        if (azureActiveDirectoryCloud != null) {
            String preferredCacheHostName = azureActiveDirectoryCloud.getPreferredCacheHostName();
            StringBuilder sb2 = new StringBuilder();
            String str = TAG;
            sb2.append(str);
            sb2.append(":getIssuerCacheIdentifierFromAuthority");
            Logger.info(sb2.toString(), "Using preferred cache host name...");
            Logger.infoPII(str + ":getIssuerCacheIdentifierFromAuthority", "Preferred cache hostname: [" + preferredCacheHostName + b9.i.f23668e);
            return preferredCacheHostName;
        }
        return url.getHost();
    }

    @NonNull
    public static String getScopeFromResource(@NonNull String str) {
        if (str != null) {
            return str + RESOURCE_DEFAULT_SCOPE;
        }
        throw new NullPointerException("resource is marked non-null but is null");
    }

    private void loadOpenIdProviderConfiguration() {
        try {
            this.mOpenIdProviderConfiguration = new OpenIdProviderConfigurationClient().loadOpenIdProviderConfigurationFromAuthority(((MicrosoftStsOAuth2Configuration) this.mConfig).getAuthorityUrl().toString());
        } catch (ServiceException e10) {
            Logger.error(TAG, "There was a problem with loading the openIdConfiguration", e10);
        }
    }

    private HttpResponse performPKeyAuthRequest(@NonNull HttpResponse httpResponse, @NonNull MicrosoftStsTokenRequest microsoftStsTokenRequest) {
        if (httpResponse != null) {
            if (microsoftStsTokenRequest != null) {
                String serializeObjectToFormUrlEncoded = ObjectMapper.serializeObjectToFormUrlEncoded(microsoftStsTokenRequest);
                TreeMap treeMap = new TreeMap();
                DiagnosticContext diagnosticContext = DiagnosticContext.INSTANCE;
                treeMap.put("client-request-id", diagnosticContext.getRequestContext().get("correlation_id"));
                treeMap.putAll(Device.getPlatformIdParameters());
                treeMap.put("x-client-SKU", diagnosticContext.getRequestContext().get("x-client-SKU"));
                treeMap.put("x-client-Ver", Device.getProductVersion());
                treeMap.put("x-app-name", microsoftStsTokenRequest.getClientAppName());
                treeMap.put("x-app-ver", microsoftStsTokenRequest.getClientAppVersion());
                String str = httpResponse.getHeaders().get("WWW-Authenticate").get(0);
                StringBuilder sb2 = new StringBuilder();
                String str2 = TAG;
                sb2.append(str2);
                sb2.append("#performPkeyAuthRequest");
                Logger.info(sb2.toString(), "Device certificate challenge request. ");
                Logger.infoPII(str2 + "#performPkeyAuthRequest", "Challenge header: " + str);
                try {
                    PKeyAuthChallengeFactory pKeyAuthChallengeFactory = new PKeyAuthChallengeFactory();
                    URL url = new URL(this.mTokenEndpoint);
                    treeMap.putAll(pKeyAuthChallengeFactory.getPKeyAuthChallengeFromTokenEndpointResponse(str, url.toString()).getChallengeHeader());
                    treeMap.put("Content-Type", UrlEncodedParser.CONTENT_TYPE);
                    return this.httpClient.post(url, treeMap, serializeObjectToFormUrlEncoded.getBytes("UTF-8"));
                } catch (UnsupportedEncodingException e10) {
                    throw new ClientException("unsupported_encoding", "Unsupported encoding", e10);
                }
            }
            throw new NullPointerException("request is marked non-null but is null");
        }
        throw new NullPointerException("response is marked non-null but is null");
    }

    private void setTokenRequestCorrelationId(@NonNull MicrosoftStsTokenRequest microsoftStsTokenRequest) {
        if (microsoftStsTokenRequest != null) {
            try {
                microsoftStsTokenRequest.setCorrelationId(UUID.fromString(DiagnosticContext.INSTANCE.getRequestContext().get("correlation_id")));
                return;
            } catch (IllegalArgumentException e10) {
                Logger.error("MicrosoftSTSOAuth2Strategy", "Correlation id on diagnostic context is not a UUID.", e10);
                return;
            }
        }
        throw new NullPointerException("tokenRequest is marked non-null but is null");
    }

    private void validateAuthScheme(@NonNull MicrosoftStsTokenRequest microsoftStsTokenRequest, @NonNull MicrosoftStsTokenResponse microsoftStsTokenResponse) {
        if (microsoftStsTokenRequest != null) {
            if (microsoftStsTokenResponse != null) {
                String tokenType = microsoftStsTokenRequest.getTokenType();
                String tokenType2 = microsoftStsTokenResponse.getTokenType();
                if (tokenType != null && !tokenType.equalsIgnoreCase(tokenType2)) {
                    throw new ClientException(ClientException.AUTH_SCHEME_MISMATCH, "Expected: [" + tokenType + "]\nActual: [" + tokenType2 + b9.i.f23668e);
                }
                return;
            }
            throw new NullPointerException("response is marked non-null but is null");
        }
        throw new NullPointerException("request is marked non-null but is null");
    }

    private void validateTokensAreInResponse(@NonNull MicrosoftStsTokenRequest microsoftStsTokenRequest, @NonNull MicrosoftStsTokenResponse microsoftStsTokenResponse) {
        String str;
        if (microsoftStsTokenRequest != null) {
            if (microsoftStsTokenResponse != null) {
                boolean containsSubString = StringUtil.containsSubString(microsoftStsTokenRequest.getScope(), "urn:aad:tb:update:prt/.default");
                String str2 = ClientException.TOKENS_MISSING;
                String str3 = "";
                if (!containsSubString && StringUtil.isNullOrEmpty(microsoftStsTokenResponse.getAccessToken())) {
                    str3 = "".concat("access_token");
                    str = ClientException.TOKENS_MISSING;
                } else {
                    str = null;
                }
                if (!TokenRequest.GrantTypes.CLIENT_CREDENTIALS.equalsIgnoreCase(microsoftStsTokenRequest.getGrantType()) && StringUtil.isNullOrEmpty(microsoftStsTokenResponse.getIdToken())) {
                    str3 = str3.concat(" id_token");
                    str = ClientException.TOKENS_MISSING;
                }
                if (!TokenRequest.GrantTypes.CLIENT_CREDENTIALS.equalsIgnoreCase(microsoftStsTokenRequest.getGrantType()) && StringUtil.isNullOrEmpty(microsoftStsTokenResponse.getRefreshToken())) {
                    str3 = str3.concat(" refresh_token");
                } else {
                    str2 = str;
                }
                if (str2 == null) {
                    return;
                }
                throw new ClientException(str2, String.format("Missing required tokens of type: %s", str3));
            }
            throw new NullPointerException("response is marked non-null but is null");
        }
        throw new NullPointerException("request is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2Strategy
    public AuthorizationResultFactory getAuthorizationResultFactory() {
        return new MicrosoftStsAuthorizationResultFactory();
    }

    protected String getBodyFromSuccessfulResponse(@NonNull String str) {
        if (str != null) {
            return str;
        }
        throw new NullPointerException("responseBody is marked non-null but is null");
    }

    protected String getBodyFromUnsuccessfulResponse(@NonNull String str) {
        if (str != null) {
            if (str.isEmpty()) {
                return "{}";
            }
            return str;
        }
        throw new NullPointerException("responseBody is marked non-null but is null");
    }

    public String getDeviceAtPopThumbprint() {
        IDevicePopManager iDevicePopManager;
        if (this.mStrategyParameters.getAuthenticationScheme() instanceof PopAuthenticationSchemeWithClientKeyInternal) {
            return ((PopAuthenticationSchemeWithClientKeyInternal) this.mStrategyParameters.getAuthenticationScheme()).getKid();
        }
        try {
            iDevicePopManager = this.mStrategyParameters.getPlatformComponents().getDefaultDevicePopManager();
        } catch (ClientException e10) {
            Logger.error(TAG, e10.getMessage(), e10);
            iDevicePopManager = null;
        }
        if (iDevicePopManager != null) {
            if (iDevicePopManager.asymmetricKeyExists()) {
                try {
                    return iDevicePopManager.getAsymmetricKeyThumbprint();
                } catch (ClientException e11) {
                    Logger.error(TAG, "Key exists. But failed to load thumbprint.", e11);
                    throw new RuntimeException(e11);
                }
            }
            throw new RuntimeException("Symmetric keys do not exist.");
        }
        Logger.warn(TAG, "DevicePopManager does not exist.");
        return null;
    }

    public String getIssuerCacheIdentifierFromTokenEndpoint() {
        URL url;
        try {
            url = new URL(this.mTokenEndpoint);
        } catch (MalformedURLException e10) {
            Logger.error(TAG + ":getIssuerCacheIdentifierFromTokenEndpoint", "Getting issuer cache identifier from token endpoint failed due to malformed URL (mTokenEndpoint)...", e10);
            url = null;
        }
        if (url == null) {
            return null;
        }
        return getIssuerCacheIdentifierFromAuthority(url);
    }

    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2Strategy
    @NonNull
    protected TokenResult getTokenResultFromHttpResponse(@NonNull HttpResponse httpResponse) {
        TokenErrorResponse tokenErrorResponse;
        if (httpResponse != null) {
            StringBuilder sb2 = new StringBuilder();
            String str = TAG;
            sb2.append(str);
            sb2.append(":getTokenResultFromHttpResponse");
            Logger.verbose(sb2.toString(), "Getting TokenResult from HttpResponse...");
            MicrosoftStsTokenResponse microsoftStsTokenResponse = null;
            if (httpResponse.getStatusCode() >= 400) {
                tokenErrorResponse = (TokenErrorResponse) ObjectMapper.deserializeJsonStringToObject(getBodyFromUnsuccessfulResponse(httpResponse.getBody()), MicrosoftTokenErrorResponse.class);
                tokenErrorResponse.setStatusCode(httpResponse.getStatusCode());
                if (httpResponse.getHeaders() != null) {
                    tokenErrorResponse.setResponseHeadersJson(HeaderSerializationUtil.toJson(httpResponse.getHeaders()));
                }
                tokenErrorResponse.setResponseBody(httpResponse.getBody());
            } else {
                microsoftStsTokenResponse = (MicrosoftStsTokenResponse) ObjectMapper.deserializeJsonStringToObject(getBodyFromSuccessfulResponse(httpResponse.getBody()), MicrosoftStsTokenResponse.class);
                tokenErrorResponse = null;
            }
            TokenResult tokenResult = new TokenResult(microsoftStsTokenResponse, tokenErrorResponse);
            ResultUtil.logResult(str, tokenResult);
            if (httpResponse.getHeaders() != null) {
                List<String> list = httpResponse.getHeaders().get(HttpConstants.HeaderField.X_MS_CLITELEM);
                if (list != null && !list.isEmpty()) {
                    CliTelemInfo fromXMsCliTelemHeader = CliTelemInfo.fromXMsCliTelemHeader(list.get(0));
                    tokenResult.setCliTelemInfo(fromXMsCliTelemHeader);
                    if (microsoftStsTokenResponse != null && fromXMsCliTelemHeader != null) {
                        microsoftStsTokenResponse.setSpeRing(fromXMsCliTelemHeader.getSpeRing());
                        microsoftStsTokenResponse.setRefreshTokenAge(fromXMsCliTelemHeader.getRefreshTokenAge());
                        microsoftStsTokenResponse.setCliTelemErrorCode(fromXMsCliTelemHeader.getServerErrorCode());
                        microsoftStsTokenResponse.setCliTelemSubErrorCode(fromXMsCliTelemHeader.getServerSubErrorCode());
                    }
                }
                String headerValue = httpResponse.getHeaderValue(HttpConstants.HeaderField.XMS_CCS_REQUEST_ID, 0);
                if (headerValue != null) {
                    if (CommonFlightManager.isFlightEnabled(CommonFlight.EXPOSE_CCS_REQUEST_ID_IN_TOKENRESPONSE) && microsoftStsTokenResponse != null) {
                        HashMap hashMap = new HashMap();
                        hashMap.put(HttpConstants.HeaderField.XMS_CCS_REQUEST_ID, headerValue);
                        if (microsoftStsTokenResponse.getExtraParameters() != null) {
                            for (Map.Entry<String, String> entry : microsoftStsTokenResponse.getExtraParameters()) {
                                hashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                        microsoftStsTokenResponse.setExtraParameters(hashMap.entrySet());
                    }
                    SpanExtension.current().setAttribute(AttributeName.ccs_request_id.name(), headerValue);
                }
            }
            return tokenResult;
        }
        throw new NullPointerException("response is marked non-null but is null");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2Strategy
    public void validateAuthorizationRequest(MicrosoftStsAuthorizationRequest microsoftStsAuthorizationRequest) {
    }

    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2Strategy
    public boolean validateCachedResult(@NonNull AbstractAuthenticationScheme abstractAuthenticationScheme, @NonNull ICacheRecord iCacheRecord) {
        if (abstractAuthenticationScheme != null) {
            if (iCacheRecord != null) {
                super.validateCachedResult(abstractAuthenticationScheme, iCacheRecord);
                if (abstractAuthenticationScheme instanceof PopAuthenticationSchemeInternal) {
                    return cachedAccessTokenKidMatchesKeystoreKid(iCacheRecord.getAccessToken().getKid());
                }
                if (abstractAuthenticationScheme instanceof PopAuthenticationSchemeWithClientKeyInternal) {
                    return ((PopAuthenticationSchemeWithClientKeyInternal) abstractAuthenticationScheme).getKid().equalsIgnoreCase(iCacheRecord.getAccessToken().getKid());
                }
                return true;
            }
            throw new NullPointerException("cacheRecord is marked non-null but is null");
        }
        throw new NullPointerException("authScheme is marked non-null but is null");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2Strategy
    public void validateTokenRequest(MicrosoftStsTokenRequest microsoftStsTokenRequest) {
    }

    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2Strategy
    public MicrosoftStsAccount createAccount(@NonNull MicrosoftStsTokenResponse microsoftStsTokenResponse) {
        if (microsoftStsTokenResponse != null) {
            Logger.verbose(TAG + ":createAccount", "Creating account from TokenResponse...");
            try {
                MicrosoftStsAccount microsoftStsAccount = new MicrosoftStsAccount(new IDToken(microsoftStsTokenResponse.getIdToken()), new ClientInfo(microsoftStsTokenResponse.getClientInfo()));
                microsoftStsAccount.setEnvironment(getIssuerCacheIdentifierFromTokenEndpoint());
                return microsoftStsAccount;
            } catch (ServiceException e10) {
                StringBuilder sb2 = new StringBuilder();
                String str = TAG;
                sb2.append(str);
                sb2.append(":createAccount");
                Logger.error(sb2.toString(), "Failed to construct IDToken or ClientInfo", null);
                Logger.errorPII(str + ":createAccount", "Failed with Exception", e10);
                throw new RuntimeException();
            }
        }
        throw new NullPointerException("response is marked non-null but is null");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2Strategy
    public MicrosoftStsTokenRequest createRefreshTokenRequest(@NonNull AbstractAuthenticationScheme abstractAuthenticationScheme) {
        if (abstractAuthenticationScheme != null) {
            Logger.verbose(TAG + ":createRefreshTokenRequest", "Creating refresh token request");
            MicrosoftStsTokenRequest microsoftStsTokenRequest = new MicrosoftStsTokenRequest();
            microsoftStsTokenRequest.setGrantType("refresh_token");
            if (abstractAuthenticationScheme instanceof PopAuthenticationSchemeInternal) {
                microsoftStsTokenRequest.setTokenType(TokenRequest.TokenType.POP);
                IDevicePopManager defaultDevicePopManager = this.mStrategyParameters.getPlatformComponents().getDefaultDevicePopManager();
                if (!defaultDevicePopManager.asymmetricKeyExists()) {
                    defaultDevicePopManager.generateAsymmetricKey();
                }
                microsoftStsTokenRequest.setRequestConfirmation(defaultDevicePopManager.getRequestConfirmation());
            } else if (abstractAuthenticationScheme instanceof PopAuthenticationSchemeWithClientKeyInternal) {
                microsoftStsTokenRequest.setTokenType(TokenRequest.TokenType.POP);
                microsoftStsTokenRequest.setRequestConfirmation(((PopAuthenticationSchemeWithClientKeyInternal) abstractAuthenticationScheme).getRequestConfirmation());
            }
            return microsoftStsTokenRequest;
        }
        throw new NullPointerException("authScheme is marked non-null but is null");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2Strategy
    public MicrosoftStsTokenRequest createRopcTokenRequest(@NonNull RopcTokenCommandParameters ropcTokenCommandParameters) {
        if (ropcTokenCommandParameters != null) {
            Logger.verbose(TAG + ":createPasswordTokenRequest", "Creating password token request");
            MicrosoftStsRopcTokenRequest microsoftStsRopcTokenRequest = new MicrosoftStsRopcTokenRequest();
            microsoftStsRopcTokenRequest.setGrantType("password");
            microsoftStsRopcTokenRequest.setUsername(ropcTokenCommandParameters.getUsername());
            microsoftStsRopcTokenRequest.setPassword(ropcTokenCommandParameters.getPassword());
            microsoftStsRopcTokenRequest.setClaims(ropcTokenCommandParameters.getClaimsRequestJson());
            microsoftStsRopcTokenRequest.setClientId(ropcTokenCommandParameters.getClientId());
            microsoftStsRopcTokenRequest.setRedirectUri(ropcTokenCommandParameters.getRedirectUri());
            microsoftStsRopcTokenRequest.setScope(StringUtil.join(TokenAuthenticationScheme.SCHEME_DELIMITER, ropcTokenCommandParameters.getScopes()));
            setTokenRequestCorrelationId(microsoftStsRopcTokenRequest);
            if (AuthenticationSchemeFactory.isPopAuthenticationScheme(ropcTokenCommandParameters.getAuthenticationScheme())) {
                throw new UnsupportedOperationException("MSAL Android supports ROPC on Bearer flows only for testing purposes.");
            }
            return microsoftStsRopcTokenRequest;
        }
        throw new NullPointerException("parameters is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2Strategy
    public MicrosoftStsTokenRequest createTokenRequest(@NonNull MicrosoftStsAuthorizationRequest microsoftStsAuthorizationRequest, @NonNull MicrosoftStsAuthorizationResponse microsoftStsAuthorizationResponse, @NonNull AbstractAuthenticationScheme abstractAuthenticationScheme) {
        if (microsoftStsAuthorizationRequest != null) {
            if (microsoftStsAuthorizationResponse != null) {
                if (abstractAuthenticationScheme != null) {
                    StringBuilder sb2 = new StringBuilder();
                    String str = TAG;
                    sb2.append(str);
                    sb2.append(":createTokenRequest");
                    Logger.verbose(sb2.toString(), "Creating TokenRequest...");
                    if (((MicrosoftStsOAuth2Configuration) this.mConfig).getMultipleCloudsSupported() || microsoftStsAuthorizationRequest.getMultipleCloudAware().booleanValue()) {
                        Logger.verbose(str, "get cloud specific authority based on authorization response.");
                        setTokenEndpoint(getCloudSpecificTokenEndpoint(microsoftStsAuthorizationResponse));
                    }
                    MicrosoftStsTokenRequest microsoftStsTokenRequest = new MicrosoftStsTokenRequest();
                    microsoftStsTokenRequest.setCodeVerifier(microsoftStsAuthorizationRequest.getPkceCodeVerifier());
                    microsoftStsTokenRequest.setCode(microsoftStsAuthorizationResponse.getCode());
                    microsoftStsTokenRequest.setRedirectUri(microsoftStsAuthorizationRequest.getRedirectUri());
                    microsoftStsTokenRequest.setClientId(microsoftStsAuthorizationRequest.getClientId());
                    microsoftStsTokenRequest.setScope(microsoftStsAuthorizationRequest.getTokenScope());
                    microsoftStsTokenRequest.setClaims(microsoftStsAuthorizationRequest.getClaims());
                    setTokenRequestCorrelationId(microsoftStsTokenRequest);
                    if (microsoftStsAuthorizationResponse.getDeviceCode() != null) {
                        microsoftStsTokenRequest.setGrantType(TokenRequest.GrantTypes.DEVICE_CODE);
                        microsoftStsTokenRequest.setDeviceCode(microsoftStsAuthorizationResponse.getDeviceCode());
                    } else {
                        microsoftStsTokenRequest.setGrantType("authorization_code");
                    }
                    if (abstractAuthenticationScheme instanceof PopAuthenticationSchemeInternal) {
                        microsoftStsTokenRequest.setTokenType(TokenRequest.TokenType.POP);
                        IDevicePopManager defaultDevicePopManager = this.mStrategyParameters.getPlatformComponents().getDefaultDevicePopManager();
                        if (!defaultDevicePopManager.asymmetricKeyExists()) {
                            String generateAsymmetricKey = defaultDevicePopManager.generateAsymmetricKey();
                            Logger.verbosePII(str, "Generated new PoP asymmetric key with thumbprint: " + generateAsymmetricKey);
                        }
                        microsoftStsTokenRequest.setRequestConfirmation(defaultDevicePopManager.getRequestConfirmation());
                    } else if (abstractAuthenticationScheme instanceof PopAuthenticationSchemeWithClientKeyInternal) {
                        microsoftStsTokenRequest.setTokenType(TokenRequest.TokenType.POP);
                        microsoftStsTokenRequest.setRequestConfirmation(((PopAuthenticationSchemeWithClientKeyInternal) abstractAuthenticationScheme).getRequestConfirmation());
                    }
                    return microsoftStsTokenRequest;
                }
                throw new NullPointerException("authScheme is marked non-null but is null");
            }
            throw new NullPointerException("response is marked non-null but is null");
        }
        throw new NullPointerException("request is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2Strategy
    public MicrosoftStsAccessToken getAccessTokenFromResponse(@NonNull MicrosoftStsTokenResponse microsoftStsTokenResponse) {
        if (microsoftStsTokenResponse != null) {
            Logger.verbose(TAG + ":getAccessTokenFromResponse", "Getting AT from TokenResponse...");
            return new MicrosoftStsAccessToken(microsoftStsTokenResponse);
        }
        throw new NullPointerException("response is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2Strategy
    public String getIssuerCacheIdentifier(@NonNull MicrosoftStsAuthorizationRequest microsoftStsAuthorizationRequest) {
        if (microsoftStsAuthorizationRequest != null) {
            URL authority = microsoftStsAuthorizationRequest.getAuthority();
            AzureActiveDirectoryCloud azureActiveDirectoryCloud = AzureActiveDirectory.getAzureActiveDirectoryCloud(authority);
            if (azureActiveDirectoryCloud != null) {
                String preferredCacheHostName = azureActiveDirectoryCloud.getPreferredCacheHostName();
                StringBuilder sb2 = new StringBuilder();
                String str = TAG;
                sb2.append(str);
                sb2.append(":getIssuerCacheIdentifier");
                Logger.info(sb2.toString(), "Using preferred cache host name...");
                Logger.infoPII(str + ":getIssuerCacheIdentifier", "Preferred cache hostname: [" + preferredCacheHostName + b9.i.f23668e);
                return preferredCacheHostName;
            }
            return authority.getHost();
        }
        throw new NullPointerException("request is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2Strategy
    public MicrosoftStsRefreshToken getRefreshTokenFromResponse(@NonNull MicrosoftStsTokenResponse microsoftStsTokenResponse) {
        if (microsoftStsTokenResponse != null) {
            Logger.verbose(TAG + ":getRefreshTokenFromResponse", "Getting RT from TokenResponse...");
            return new MicrosoftStsRefreshToken(microsoftStsTokenResponse);
        }
        throw new NullPointerException("response is marked non-null but is null");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2Strategy
    public HttpResponse performTokenRequest(MicrosoftStsTokenRequest microsoftStsTokenRequest) {
        HttpResponse performTokenRequest = super.performTokenRequest((MicrosoftStsOAuth2Strategy) microsoftStsTokenRequest);
        if (performTokenRequest.getStatusCode() == 401 && performTokenRequest.getHeaders() != null && performTokenRequest.getHeaders().containsKey("WWW-Authenticate")) {
            Logger.info(TAG + ":performTokenRequest", "Receiving device certificate challenge request. ");
            return performPKeyAuthRequest(performTokenRequest, microsoftStsTokenRequest);
        }
        return performTokenRequest;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2Strategy
    public void validateTokenResponse(@NonNull MicrosoftStsTokenRequest microsoftStsTokenRequest, @NonNull MicrosoftStsTokenResponse microsoftStsTokenResponse) {
        if (microsoftStsTokenRequest == null) {
            throw new NullPointerException("request is marked non-null but is null");
        }
        if (microsoftStsTokenResponse != null) {
            validateAuthScheme(microsoftStsTokenRequest, microsoftStsTokenResponse);
            validateTokensAreInResponse(microsoftStsTokenRequest, microsoftStsTokenResponse);
            return;
        }
        throw new NullPointerException("response is marked non-null but is null");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2Strategy
    public MicrosoftStsAuthorizationRequest.Builder createAuthorizationRequestBuilder() {
        StringBuilder sb2 = new StringBuilder();
        String str = TAG;
        sb2.append(str);
        sb2.append(":createAuthorizationRequestBuilder");
        Logger.info(sb2.toString(), "Creating AuthorizationRequestBuilder...");
        MicrosoftStsAuthorizationRequest.Builder builder = new MicrosoftStsAuthorizationRequest.Builder();
        builder.setAuthority(((MicrosoftStsOAuth2Configuration) this.mConfig).getAuthorityUrl());
        if (((MicrosoftStsOAuth2Configuration) this.mConfig).getSlice() != null) {
            Logger.info(str + ":createAuthorizationRequestBuilder", "Setting slice params...");
            builder.setSlice(((MicrosoftStsOAuth2Configuration) this.mConfig).getSlice());
        }
        builder.setLibraryName(DiagnosticContext.INSTANCE.getRequestContext().get("x-client-SKU"));
        builder.setLibraryVersion(Device.getProductVersion());
        builder.setFlightParameters(((MicrosoftStsOAuth2Configuration) this.mConfig).getFlightParameters());
        builder.setMultipleCloudAware(((MicrosoftStsOAuth2Configuration) this.mConfig).getMultipleCloudsSupported());
        builder.setOpenIdProviderConfiguration(this.mOpenIdProviderConfiguration);
        return builder;
    }

    private void loadOpenIdProviderConfiguration(@NonNull String str) {
        if (str != null) {
            try {
                this.mOpenIdProviderConfiguration = new OpenIdProviderConfigurationClient().loadOpenIdProviderConfigurationFromAuthorityWithExtraParams(((MicrosoftStsOAuth2Configuration) this.mConfig).getAuthorityUrl().toString(), str);
                return;
            } catch (ServiceException e10) {
                Logger.error(TAG, "There was a problem with loading the openIdConfiguration", e10);
                return;
            }
        }
        throw new NullPointerException("extraParams is marked non-null but is null");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2Strategy
    public MicrosoftStsAuthorizationRequest.Builder createAuthorizationRequestBuilder(IAccountRecord iAccountRecord) {
        StringBuilder sb2 = new StringBuilder();
        String str = TAG;
        sb2.append(str);
        sb2.append(":createAuthorizationRequestBuilder");
        Logger.info(sb2.toString(), "Creating AuthorizationRequestBuilder");
        MicrosoftStsAuthorizationRequest.Builder createAuthorizationRequestBuilder = createAuthorizationRequestBuilder();
        if (iAccountRecord != null) {
            Map.Entry<String, String> tenantInfo = StringUtil.getTenantInfo(iAccountRecord.getHomeAccountId());
            if (!StringUtil.isNullOrEmpty(tenantInfo.getKey()) && !StringUtil.isNullOrEmpty(tenantInfo.getValue())) {
                createAuthorizationRequestBuilder.setUid(tenantInfo.getKey());
                createAuthorizationRequestBuilder.setUtid(tenantInfo.getValue());
                Logger.infoPII(str + ":createAuthorizationRequestBuilder", "Builder w/ uid: [" + tenantInfo.getKey() + b9.i.f23668e);
                StringBuilder sb3 = new StringBuilder();
                sb3.append(str);
                sb3.append(":createAuthorizationRequestBuilder");
                Logger.infoPII(sb3.toString(), "Builder w/ utid: [" + tenantInfo.getValue() + b9.i.f23668e);
            }
        }
        return createAuthorizationRequestBuilder;
    }
}
