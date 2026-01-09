package com.microsoft.identity.common.internal.controllers;

import android.text.TextUtils;
import com.microsoft.identity.common.internal.commands.RefreshOnCommand;
import com.microsoft.identity.common.internal.telemetry.events.ApiEndEvent;
import com.microsoft.identity.common.internal.telemetry.events.ApiStartEvent;
import com.microsoft.identity.common.java.authorities.Authority;
import com.microsoft.identity.common.java.authscheme.AbstractAuthenticationScheme;
import com.microsoft.identity.common.java.authscheme.IPoPAuthenticationSchemeParams;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import com.microsoft.identity.common.java.cache.ICacheRecord;
import com.microsoft.identity.common.java.commands.parameters.CommandParameters;
import com.microsoft.identity.common.java.commands.parameters.DeviceCodeFlowCommandParameters;
import com.microsoft.identity.common.java.commands.parameters.GenerateShrCommandParameters;
import com.microsoft.identity.common.java.commands.parameters.InteractiveTokenCommandParameters;
import com.microsoft.identity.common.java.commands.parameters.RemoveAccountCommandParameters;
import com.microsoft.identity.common.java.commands.parameters.SilentTokenCommandParameters;
import com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters;
import com.microsoft.identity.common.java.configuration.LibraryConfiguration;
import com.microsoft.identity.common.java.controllers.BaseController;
import com.microsoft.identity.common.java.controllers.CommandDispatcher;
import com.microsoft.identity.common.java.dto.AccountRecord;
import com.microsoft.identity.common.java.eststelemetry.PublicApiId;
import com.microsoft.identity.common.java.exception.ErrorStrings;
import com.microsoft.identity.common.java.exception.ServiceException;
import com.microsoft.identity.common.java.exception.UiRequiredException;
import com.microsoft.identity.common.java.platform.DevicePoPUtils;
import com.microsoft.identity.common.java.providers.RawAuthorizationResult;
import com.microsoft.identity.common.java.providers.microsoft.microsoftsts.MicrosoftStsAuthorizationRequest;
import com.microsoft.identity.common.java.providers.microsoft.microsoftsts.MicrosoftStsAuthorizationResponse;
import com.microsoft.identity.common.java.providers.microsoft.microsoftsts.MicrosoftStsTokenRequest;
import com.microsoft.identity.common.java.providers.oauth2.AuthorizationRequest;
import com.microsoft.identity.common.java.providers.oauth2.AuthorizationResult;
import com.microsoft.identity.common.java.providers.oauth2.AuthorizationStatus;
import com.microsoft.identity.common.java.providers.oauth2.IAuthorizationStrategy;
import com.microsoft.identity.common.java.providers.oauth2.IResult;
import com.microsoft.identity.common.java.providers.oauth2.OAuth2Strategy;
import com.microsoft.identity.common.java.providers.oauth2.OAuth2StrategyParameters;
import com.microsoft.identity.common.java.providers.oauth2.OAuth2TokenCache;
import com.microsoft.identity.common.java.providers.oauth2.TokenResult;
import com.microsoft.identity.common.java.request.SdkType;
import com.microsoft.identity.common.java.result.AcquireTokenResult;
import com.microsoft.identity.common.java.result.GenerateShrResult;
import com.microsoft.identity.common.java.result.LocalAuthenticationResult;
import com.microsoft.identity.common.java.telemetry.Telemetry;
import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
import com.microsoft.identity.common.java.util.ResultUtil;
import com.microsoft.identity.common.java.util.ThreadUtils;
import com.microsoft.identity.common.java.util.ported.PropertyBag;
import com.microsoft.identity.common.logging.Logger;
import java.util.List;
/* loaded from: classes4.dex */
public class LocalMSALController extends BaseController {
    private static final String TAG = "LocalMSALController";
    private IAuthorizationStrategy mAuthorizationStrategy = null;
    private AuthorizationRequest mAuthorizationRequest = null;

    private boolean authorizationPending(String str) {
        return str.equals(ErrorStrings.DEVICE_CODE_FLOW_AUTHORIZATION_PENDING_ERROR_CODE);
    }

    private AuthorizationResult performAuthorizationRequest(OAuth2Strategy oAuth2Strategy, InteractiveTokenCommandParameters interactiveTokenCommandParameters) {
        interactiveTokenCommandParameters.getPlatformComponents().getPlatformUtil().throwIfNetworkNotAvailable(interactiveTokenCommandParameters.isPowerOptCheckEnabled());
        interactiveTokenCommandParameters.getPlatformComponents().getAuthorizationStrategyFactory();
        this.mAuthorizationStrategy = interactiveTokenCommandParameters.getPlatformComponents().getAuthorizationStrategyFactory().getAuthorizationStrategy(interactiveTokenCommandParameters);
        AuthorizationRequest authorizationRequest = getAuthorizationRequest(oAuth2Strategy, interactiveTokenCommandParameters);
        this.mAuthorizationRequest = authorizationRequest;
        return oAuth2Strategy.requestAuthorization(authorizationRequest, this.mAuthorizationStrategy).get();
    }

    private void renewAT(SilentTokenCommandParameters silentTokenCommandParameters, AcquireTokenResult acquireTokenResult, OAuth2TokenCache oAuth2TokenCache, OAuth2Strategy oAuth2Strategy, ICacheRecord iCacheRecord, String str) {
        Logger.verbose(str, "Renewing access token...");
        renewAccessToken(silentTokenCommandParameters, acquireTokenResult, oAuth2TokenCache, oAuth2Strategy, iCacheRecord);
    }

    private void setAcquireTokenResult(AcquireTokenResult acquireTokenResult, SilentTokenCommandParameters silentTokenCommandParameters, List<ICacheRecord> list) {
        acquireTokenResult.setLocalAuthenticationResult(new LocalAuthenticationResult(finalizeCacheRecordForResult(list.get(0), silentTokenCommandParameters.getAuthenticationScheme()), list, SdkType.MSAL, true));
    }

    private boolean userHasLocalAccountRecord(OAuth2TokenCache oAuth2TokenCache, String str, String str2) {
        if (oAuth2TokenCache.getAccountByHomeAccountId(null, str, str2) != null) {
            return true;
        }
        return false;
    }

    private void validateServiceResult(IResult iResult) {
        String str;
        if (!iResult.getSuccess()) {
            String error = iResult.getErrorResponse().getError();
            error.hashCode();
            char c10 = 65535;
            switch (error.hashCode()) {
                case -2084735017:
                    if (error.equals(ErrorStrings.DEVICE_CODE_FLOW_BAD_VERIFICATION_ERROR_CODE)) {
                        c10 = 0;
                        break;
                    }
                    break;
                case -847806252:
                    if (error.equals("invalid_grant")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case -837157364:
                    if (error.equals("invalid_scope")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 967558452:
                    if (error.equals(ErrorStrings.DEVICE_CODE_FLOW_AUTHORIZATION_DECLINED_ERROR_CODE)) {
                        c10 = 3;
                        break;
                    }
                    break;
                case 1612125279:
                    if (error.equals(ErrorStrings.DEVICE_CODE_FLOW_EXPIRED_TOKEN_ERROR_CODE)) {
                        c10 = 4;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    str = ErrorStrings.DEVICE_CODE_FLOW_BAD_VERIFICATION_ERROR_MESSAGE;
                    break;
                case 1:
                    str = ErrorStrings.DEVICE_CODE_FLOW_INVALID_GRANT_ERROR_MESSAGE;
                    break;
                case 2:
                    str = ErrorStrings.DEVICE_CODE_FLOW_INVALID_SCOPE_ERROR_MESSAGE;
                    break;
                case 3:
                    str = ErrorStrings.DEVICE_CODE_FLOW_AUTHORIZATION_DECLINED_ERROR_MESSAGE;
                    break;
                case 4:
                    str = ErrorStrings.DEVICE_CODE_FLOW_EXPIRED_TOKEN_ERROR_MESSAGE;
                    break;
                default:
                    str = ErrorStrings.DEVICE_CODE_FLOW_DEFAULT_ERROR_MESSAGE;
                    break;
            }
            throw new ServiceException(error, str, 0, null);
        }
    }

    @Override // com.microsoft.identity.common.java.controllers.BaseController
    public AcquireTokenResult acquireDeviceCodeFlowToken(AuthorizationResult authorizationResult, DeviceCodeFlowCommandParameters deviceCodeFlowCommandParameters) {
        Logger.verbose(TAG + ":acquireDeviceCodeFlowToken", "Device Code Flow: Polling for token...");
        Telemetry.emit(new ApiStartEvent().putApiId(TelemetryEventStrings.Api.LOCAL_DEVICE_CODE_FLOW_POLLING));
        AcquireTokenResult acquireTokenResult = new AcquireTokenResult();
        acquireTokenResult.setAuthorizationResult(authorizationResult);
        MicrosoftStsAuthorizationResponse microsoftStsAuthorizationResponse = (MicrosoftStsAuthorizationResponse) authorizationResult.getAuthorizationResponse();
        try {
            OAuth2Strategy createOAuth2Strategy = deviceCodeFlowCommandParameters.getAuthority().createOAuth2Strategy(OAuth2StrategyParameters.builder().platformComponents(deviceCodeFlowCommandParameters.getPlatformComponents()).authenticationScheme(deviceCodeFlowCommandParameters.getAuthenticationScheme()).build());
            MicrosoftStsTokenRequest microsoftStsTokenRequest = (MicrosoftStsTokenRequest) createOAuth2Strategy.createTokenRequest(this.mAuthorizationRequest, microsoftStsAuthorizationResponse, deviceCodeFlowCommandParameters.getAuthenticationScheme());
            int parseInt = Integer.parseInt(microsoftStsAuthorizationResponse.getInterval()) * 1000;
            String str = ErrorStrings.DEVICE_CODE_FLOW_AUTHORIZATION_PENDING_ERROR_CODE;
            TokenResult tokenResult = null;
            while (authorizationPending(str)) {
                ThreadUtils.sleepSafely(parseInt, TAG, "Attempting to sleep thread during Device Code Flow token polling...");
                str = "";
                tokenResult = createOAuth2Strategy.requestToken(microsoftStsTokenRequest);
                if (tokenResult.getErrorResponse() != null) {
                    str = tokenResult.getErrorResponse().getError();
                }
            }
            validateServiceResult(tokenResult);
            acquireTokenResult.setTokenResult(tokenResult);
            List<ICacheRecord> saveTokens = saveTokens(createOAuth2Strategy, this.mAuthorizationRequest, acquireTokenResult.getTokenResult().getTokenResponse(), deviceCodeFlowCommandParameters.getOAuth2TokenCache());
            acquireTokenResult.setLocalAuthenticationResult(new LocalAuthenticationResult(finalizeCacheRecordForResult(saveTokens.get(0), deviceCodeFlowCommandParameters.getAuthenticationScheme()), saveTokens, SdkType.MSAL, false));
            ResultUtil.logResult(TAG, tokenResult);
            Telemetry.emit(new ApiEndEvent().putResult(acquireTokenResult).putApiId(TelemetryEventStrings.Api.LOCAL_DEVICE_CODE_FLOW_POLLING));
            return acquireTokenResult;
        } catch (Exception e10) {
            Telemetry.emit(new ApiEndEvent().putException(e10).putApiId(TelemetryEventStrings.Api.LOCAL_DEVICE_CODE_FLOW_POLLING));
            throw e10;
        }
    }

    @Override // com.microsoft.identity.common.java.controllers.BaseController
    public AcquireTokenResult acquireToken(InteractiveTokenCommandParameters interactiveTokenCommandParameters) {
        StringBuilder sb2 = new StringBuilder();
        String str = TAG;
        sb2.append(str);
        sb2.append(":acquireToken");
        Logger.verbose(sb2.toString(), "Acquiring token...");
        Telemetry.emit(new ApiStartEvent().putProperties(interactiveTokenCommandParameters).putApiId("101"));
        AcquireTokenResult acquireTokenResult = new AcquireTokenResult();
        interactiveTokenCommandParameters.validate();
        InteractiveTokenCommandParameters build = ((InteractiveTokenCommandParameters.InteractiveTokenCommandParametersBuilder) interactiveTokenCommandParameters.toBuilder().scopes(addDefaultScopes(interactiveTokenCommandParameters))).build();
        logParameters(str, build);
        build.getPlatformComponents().getPlatformUtil().throwIfNetworkNotAvailable(build.isPowerOptCheckEnabled());
        Authority.KnownAuthorityResult knownAuthorityResult = Authority.getKnownAuthorityResult(build.getAuthority());
        if (knownAuthorityResult.getKnown()) {
            OAuth2Strategy createOAuth2Strategy = build.getAuthority().createOAuth2Strategy(OAuth2StrategyParameters.builder().platformComponents(interactiveTokenCommandParameters.getPlatformComponents()).authenticationScheme(interactiveTokenCommandParameters.getAuthenticationScheme()).build());
            AuthorizationResult performAuthorizationRequest = performAuthorizationRequest(createOAuth2Strategy, build);
            acquireTokenResult.setAuthorizationResult(performAuthorizationRequest);
            ResultUtil.logResult(str, performAuthorizationRequest);
            if (performAuthorizationRequest.getAuthorizationStatus().equals(AuthorizationStatus.SUCCESS)) {
                TokenResult performTokenRequest = performTokenRequest(createOAuth2Strategy, this.mAuthorizationRequest, performAuthorizationRequest.getAuthorizationResponse(), build);
                acquireTokenResult.setTokenResult(performTokenRequest);
                if (performTokenRequest != null && performTokenRequest.getSuccess()) {
                    List<ICacheRecord> saveTokens = saveTokens(createOAuth2Strategy, this.mAuthorizationRequest, performTokenRequest.getTokenResponse(), build.getOAuth2TokenCache());
                    acquireTokenResult.setLocalAuthenticationResult(new LocalAuthenticationResult(finalizeCacheRecordForResult(saveTokens.get(0), build.getAuthenticationScheme()), saveTokens, SdkType.MSAL, false));
                }
            }
            Telemetry.emit(new ApiEndEvent().putResult(acquireTokenResult).putApiId("101"));
            return acquireTokenResult;
        }
        Telemetry.emit(new ApiEndEvent().putException(knownAuthorityResult.getClientException()).putApiId("101"));
        throw knownAuthorityResult.getClientException();
    }

    @Override // com.microsoft.identity.common.java.controllers.BaseController
    public AcquireTokenResult acquireTokenSilent(SilentTokenCommandParameters silentTokenCommandParameters) {
        String str = TAG + ":acquireTokenSilent";
        Logger.verbose(str, "Acquiring token silently...");
        Telemetry.emit(new ApiStartEvent().putProperties(silentTokenCommandParameters).putApiId(TelemetryEventStrings.Api.LOCAL_ACQUIRE_TOKEN_SILENT));
        AcquireTokenResult acquireTokenResult = new AcquireTokenResult();
        silentTokenCommandParameters.validate();
        SilentTokenCommandParameters build = ((SilentTokenCommandParameters.SilentTokenCommandParametersBuilder) silentTokenCommandParameters.toBuilder().scopes(addDefaultScopes(silentTokenCommandParameters))).build();
        OAuth2TokenCache oAuth2TokenCache = build.getOAuth2TokenCache();
        AccountRecord cachedAccountRecord = getCachedAccountRecord(build);
        AbstractAuthenticationScheme authenticationScheme = build.getAuthenticationScheme();
        OAuth2Strategy createOAuth2Strategy = build.getAuthority().createOAuth2Strategy(OAuth2StrategyParameters.builder().platformComponents(silentTokenCommandParameters.getPlatformComponents()).authenticationScheme(authenticationScheme).build());
        List<ICacheRecord> loadWithAggregatedAccountData = oAuth2TokenCache.loadWithAggregatedAccountData(build.getClientId(), silentTokenCommandParameters.getApplicationIdentifier(), silentTokenCommandParameters.getMamEnrollmentId(), TextUtils.join(TokenAuthenticationScheme.SCHEME_DELIMITER, build.getScopes()), cachedAccountRecord, authenticationScheme);
        ICacheRecord iCacheRecord = loadWithAggregatedAccountData.get(0);
        if (LibraryConfiguration.getInstance().isRefreshInEnabled() && iCacheRecord.getAccessToken() != null && iCacheRecord.getAccessToken().refreshOnIsActive()) {
            Logger.info(str, "RefreshOn is active. This will extend your token usage in the rare case servers are not available.");
        }
        if (LibraryConfiguration.getInstance().isRefreshInEnabled() && iCacheRecord.getAccessToken() != null && iCacheRecord.getAccessToken().shouldRefresh()) {
            if (!iCacheRecord.getAccessToken().isExpired()) {
                setAcquireTokenResult(acquireTokenResult, build, loadWithAggregatedAccountData);
                CommandDispatcher.submitAndForget(new RefreshOnCommand(silentTokenCommandParameters, this, PublicApiId.MSAL_REFRESH_ON));
            } else {
                Logger.warn(str, "Access token is expired. Removing from cache...");
                oAuth2TokenCache.removeCredential(iCacheRecord.getAccessToken());
                renewAT(build, acquireTokenResult, oAuth2TokenCache, createOAuth2Strategy, iCacheRecord, str);
            }
        } else if (!accessTokenIsNull(iCacheRecord) && !refreshTokenIsNull(iCacheRecord) && !build.isForceRefresh() && isRequestAuthorityRealmSameAsATRealm(build.getAuthority(), iCacheRecord.getAccessToken()) && createOAuth2Strategy.validateCachedResult(authenticationScheme, iCacheRecord)) {
            if (iCacheRecord.getAccessToken().isExpired()) {
                Logger.warn(str, "Access token is expired. Removing from cache...");
                oAuth2TokenCache.removeCredential(iCacheRecord.getAccessToken());
                renewAT(build, acquireTokenResult, oAuth2TokenCache, createOAuth2Strategy, iCacheRecord, str);
            } else {
                Logger.verbose(str, "Returning silent result");
                setAcquireTokenResult(acquireTokenResult, build, loadWithAggregatedAccountData);
            }
        } else if (!refreshTokenIsNull(iCacheRecord)) {
            renewAT(build, acquireTokenResult, oAuth2TokenCache, createOAuth2Strategy, iCacheRecord, str);
        } else {
            UiRequiredException uiRequiredException = new UiRequiredException("no_tokens_found", "No refresh token was found. ");
            Telemetry.emit(new ApiEndEvent().putException(uiRequiredException).putApiId(TelemetryEventStrings.Api.LOCAL_ACQUIRE_TOKEN_SILENT));
            throw uiRequiredException;
        }
        Telemetry.emit(new ApiEndEvent().putResult(acquireTokenResult).putApiId(TelemetryEventStrings.Api.LOCAL_ACQUIRE_TOKEN_SILENT));
        return acquireTokenResult;
    }

    @Override // com.microsoft.identity.common.java.controllers.BaseController
    protected boolean canEqual(Object obj) {
        return obj instanceof LocalMSALController;
    }

    @Override // com.microsoft.identity.common.java.controllers.BaseController
    public AuthorizationResult deviceCodeFlowAuthRequest(DeviceCodeFlowCommandParameters deviceCodeFlowCommandParameters) {
        StringBuilder sb2 = new StringBuilder();
        String str = TAG;
        sb2.append(str);
        sb2.append(":deviceCodeFlowAuthRequest");
        String sb3 = sb2.toString();
        Logger.verbose(sb3, "Device Code Flow: Authorizing user code...");
        TokenCommandParameters build = ((DeviceCodeFlowCommandParameters.DeviceCodeFlowCommandParametersBuilder) deviceCodeFlowCommandParameters.toBuilder().scopes(addDefaultScopes(deviceCodeFlowCommandParameters))).build();
        logParameters(str, build);
        Telemetry.emit(new ApiStartEvent().putProperties(build).putApiId(TelemetryEventStrings.Api.LOCAL_DEVICE_CODE_FLOW_ACQUIRE_URL_AND_CODE));
        Authority.KnownAuthorityResult knownAuthorityResult = Authority.getKnownAuthorityResult(build.getAuthority());
        if (knownAuthorityResult.getKnown()) {
            try {
                OAuth2Strategy createOAuth2Strategy = build.getAuthority().createOAuth2Strategy(OAuth2StrategyParameters.builder().platformComponents(deviceCodeFlowCommandParameters.getPlatformComponents()).authenticationScheme(deviceCodeFlowCommandParameters.getAuthenticationScheme()).build());
                AuthorizationRequest authorizationRequest = getAuthorizationRequest(createOAuth2Strategy, build);
                this.mAuthorizationRequest = authorizationRequest;
                AuthorizationResult deviceCode = createOAuth2Strategy.getDeviceCode((MicrosoftStsAuthorizationRequest) authorizationRequest);
                validateServiceResult(deviceCode);
                Logger.verbose(sb3, "Device Code Flow authorization step finished...");
                ResultUtil.logResult(str, deviceCode);
                Telemetry.emit(new ApiEndEvent().putApiId(TelemetryEventStrings.Api.LOCAL_DEVICE_CODE_FLOW_ACQUIRE_URL_AND_CODE));
                return deviceCode;
            } catch (Exception e10) {
                Telemetry.emit(new ApiEndEvent().putException(e10).putApiId(TelemetryEventStrings.Api.LOCAL_DEVICE_CODE_FLOW_ACQUIRE_URL_AND_CODE));
                throw e10;
            }
        }
        Telemetry.emit(new ApiEndEvent().putException(knownAuthorityResult.getClientException()).putApiId(TelemetryEventStrings.Api.LOCAL_DEVICE_CODE_FLOW_ACQUIRE_URL_AND_CODE));
        throw knownAuthorityResult.getClientException();
    }

    @Override // com.microsoft.identity.common.java.controllers.BaseController
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof LocalMSALController) && ((LocalMSALController) obj).canEqual(this) && super.equals(obj)) {
            return true;
        }
        return false;
    }

    @Override // com.microsoft.identity.common.java.controllers.BaseController
    public GenerateShrResult generateSignedHttpRequest(GenerateShrCommandParameters generateShrCommandParameters) {
        OAuth2TokenCache oAuth2TokenCache = generateShrCommandParameters.getOAuth2TokenCache();
        String clientId = generateShrCommandParameters.getClientId();
        String homeAccountId = generateShrCommandParameters.getHomeAccountId();
        IPoPAuthenticationSchemeParams popParameters = generateShrCommandParameters.getPopParameters();
        if (userHasLocalAccountRecord(oAuth2TokenCache, clientId, homeAccountId)) {
            return DevicePoPUtils.generateSignedHttpRequest(generateShrCommandParameters.getPlatformComponents(), popParameters);
        }
        GenerateShrResult generateShrResult = new GenerateShrResult();
        generateShrResult.setErrorCode("no_account_found");
        generateShrResult.setErrorMessage("Account does not exist.");
        return generateShrResult;
    }

    @Override // com.microsoft.identity.common.java.controllers.BaseController
    public List<ICacheRecord> getAccounts(CommandParameters commandParameters) {
        Telemetry.emit(new ApiStartEvent().putProperties(commandParameters).putApiId(TelemetryEventStrings.Api.LOCAL_GET_ACCOUNTS));
        List<ICacheRecord> accountsWithAggregatedAccountData = commandParameters.getOAuth2TokenCache().getAccountsWithAggregatedAccountData(null, commandParameters.getClientId());
        Telemetry.emit(new ApiEndEvent().putApiId(TelemetryEventStrings.Api.LOCAL_GET_ACCOUNTS).put(TelemetryEventStrings.Key.ACCOUNTS_NUMBER, Integer.toString(accountsWithAggregatedAccountData.size())).put(TelemetryEventStrings.Key.IS_SUCCESSFUL, "true"));
        return accountsWithAggregatedAccountData;
    }

    @Override // com.microsoft.identity.common.java.controllers.BaseController
    public List<ICacheRecord> getCurrentAccount(CommandParameters commandParameters) {
        return getAccounts(commandParameters);
    }

    @Override // com.microsoft.identity.common.java.controllers.BaseController
    public boolean getDeviceMode(CommandParameters commandParameters) {
        com.microsoft.identity.common.internal.logging.Logger.warn(TAG + ":getDeviceMode", "LocalMSALController is not eligible to use the broker. Do not check sharedDevice mode and return false immediately.");
        return false;
    }

    @Override // com.microsoft.identity.common.java.controllers.BaseController
    public int hashCode() {
        return super.hashCode();
    }

    @Override // com.microsoft.identity.common.java.controllers.BaseController
    public void onFinishAuthorizationSession(int i10, int i11, PropertyBag propertyBag) {
        Logger.verbose(TAG + ":onFinishAuthorizationSession", "Completing authorization...");
        Telemetry.emit(new ApiStartEvent().putApiId(TelemetryEventStrings.Api.LOCAL_COMPLETE_ACQUIRE_TOKEN_INTERACTIVE).put(TelemetryEventStrings.Key.RESULT_CODE, String.valueOf(i11)).put(TelemetryEventStrings.Key.REQUEST_CODE, String.valueOf(i10)));
        this.mAuthorizationStrategy.completeAuthorization(i10, RawAuthorizationResult.fromPropertyBag(propertyBag));
        Telemetry.emit(new ApiEndEvent().putApiId(TelemetryEventStrings.Api.LOCAL_COMPLETE_ACQUIRE_TOKEN_INTERACTIVE));
    }

    @Override // com.microsoft.identity.common.java.controllers.BaseController
    public boolean removeAccount(RemoveAccountCommandParameters removeAccountCommandParameters) {
        String str;
        String homeAccountId;
        Telemetry.emit(new ApiStartEvent().putProperties(removeAccountCommandParameters).putApiId(TelemetryEventStrings.Api.LOCAL_REMOVE_ACCOUNT));
        if (removeAccountCommandParameters.getAccount() != null) {
            str = removeAccountCommandParameters.getAccount().getRealm();
        } else {
            str = null;
        }
        OAuth2TokenCache oAuth2TokenCache = removeAccountCommandParameters.getOAuth2TokenCache();
        String clientId = removeAccountCommandParameters.getClientId();
        if (removeAccountCommandParameters.getAccount() == null) {
            homeAccountId = null;
        } else {
            homeAccountId = removeAccountCommandParameters.getAccount().getHomeAccountId();
        }
        boolean z10 = !oAuth2TokenCache.removeAccount(null, clientId, homeAccountId, str).isEmpty();
        Telemetry.emit(new ApiEndEvent().put(TelemetryEventStrings.Key.IS_SUCCESSFUL, String.valueOf(z10)).putApiId(TelemetryEventStrings.Api.LOCAL_REMOVE_ACCOUNT));
        return z10;
    }

    @Override // com.microsoft.identity.common.java.controllers.BaseController
    public boolean removeCurrentAccount(RemoveAccountCommandParameters removeAccountCommandParameters) {
        return removeAccount(removeAccountCommandParameters);
    }
}
