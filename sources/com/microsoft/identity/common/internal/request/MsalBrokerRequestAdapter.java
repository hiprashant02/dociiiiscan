package com.microsoft.identity.common.internal.request;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.microsoft.identity.client.internal.MsalUtils;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import com.microsoft.identity.common.internal.broker.BrokerRequest;
import com.microsoft.identity.common.internal.util.GzipUtil;
import com.microsoft.identity.common.java.authorities.AzureActiveDirectoryAuthority;
import com.microsoft.identity.common.java.authscheme.AuthenticationSchemeFactory;
import com.microsoft.identity.common.java.authscheme.INameable;
import com.microsoft.identity.common.java.authscheme.PopAuthenticationSchemeInternal;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import com.microsoft.identity.common.java.commands.parameters.AcquirePrtSsoTokenCommandParameters;
import com.microsoft.identity.common.java.commands.parameters.CommandParameters;
import com.microsoft.identity.common.java.commands.parameters.GenerateShrCommandParameters;
import com.microsoft.identity.common.java.commands.parameters.InteractiveTokenCommandParameters;
import com.microsoft.identity.common.java.commands.parameters.RemoveAccountCommandParameters;
import com.microsoft.identity.common.java.commands.parameters.SilentTokenCommandParameters;
import com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters;
import com.microsoft.identity.common.java.opentelemetry.SerializableSpanContext;
import com.microsoft.identity.common.java.opentelemetry.SpanExtension;
import com.microsoft.identity.common.java.providers.microsoft.azureactivedirectory.AzureActiveDirectory;
import com.microsoft.identity.common.java.providers.oauth2.OpenIdConnectPromptParameter;
import com.microsoft.identity.common.java.ui.AuthorizationAgent;
import com.microsoft.identity.common.java.ui.BrowserDescriptor;
import com.microsoft.identity.common.java.util.BrokerProtocolVersionUtil;
import com.microsoft.identity.common.java.util.QueryParamsAdapter;
import com.microsoft.identity.common.java.util.StringUtil;
import com.microsoft.identity.common.logging.Logger;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
/* loaded from: classes4.dex */
public class MsalBrokerRequestAdapter implements IBrokerRequestAdapter {
    private static final String TAG = "com.microsoft.identity.common.internal.request.MsalBrokerRequestAdapter";

    public static List<BrowserDescriptor> getBrowserSafeListForBroker() {
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        hashSet.add("7fmduHKTdHHrlMvldlEqAIlSfii1tl35bxj1OXN5Ve8c4lU6URVu4xtSHc3BVZxS6WWJnxMDhIfQN0N0K2NDJg==");
        arrayList.add(new BrowserDescriptor(MsalUtils.CHROME_PACKAGE, hashSet, (String) null, (String) null));
        return arrayList;
    }

    private boolean getMultipleCloudsSupported(TokenCommandParameters tokenCommandParameters) {
        if (tokenCommandParameters.getAuthority() instanceof AzureActiveDirectoryAuthority) {
            return ((AzureActiveDirectoryAuthority) tokenCommandParameters.getAuthority()).isMultipleCloudsSupported();
        }
        return false;
    }

    private Bundle getRequestBundleFromBrokerRequest(BrokerRequest brokerRequest, String str, String str2) {
        String y10;
        String str3 = TAG + ":getRequestBundleFromBrokerRequest";
        Bundle bundle = new Bundle();
        if (BrokerProtocolVersionUtil.canCompressBrokerPayloads(str)) {
            try {
                byte[] compressString = GzipUtil.compressString(AuthenticationSchemeTypeAdapter.getGsonInstance().y(brokerRequest, BrokerRequest.class));
                Logger.info(str3, "Broker Result, raw payload size:" + y10.getBytes(AuthenticationConstants.CHARSET_UTF8).length + " ,compressed bytes size: " + compressString.length);
                bundle.putByteArray(AuthenticationConstants.Broker.BROKER_REQUEST_V2_COMPRESSED, compressString);
            } catch (IOException e10) {
                Logger.error(str3, "Compression to bytes failed, sending broker request as json String", e10);
                bundle.putString(AuthenticationConstants.Broker.BROKER_REQUEST_V2, AuthenticationSchemeTypeAdapter.getGsonInstance().y(brokerRequest, BrokerRequest.class));
            }
        } else {
            Logger.info(str3, "Broker protocol version: " + str + " lower than compression changes, sending as string");
            bundle.putString(AuthenticationConstants.Broker.BROKER_REQUEST_V2, AuthenticationSchemeTypeAdapter.getGsonInstance().y(brokerRequest, BrokerRequest.class));
        }
        bundle.putString(AuthenticationConstants.Broker.NEGOTIATED_BP_VERSION_KEY, str);
        bundle.putBoolean(AuthenticationConstants.Broker.SHOULD_SEND_PKEYAUTH_HEADER_TO_THE_TOKEN_ENDPOINT, BrokerProtocolVersionUtil.canSendPKeyAuthHeaderToTheTokenEndpoint(str2));
        return bundle;
    }

    @Override // com.microsoft.identity.common.internal.request.IBrokerRequestAdapter
    public BrokerRequest brokerRequestFromAcquireTokenParameters(InteractiveTokenCommandParameters interactiveTokenCommandParameters) {
        String str;
        String str2;
        String name;
        Logger.info(TAG + ":brokerRequestFromAcquireTokenParameters", "Constructing result bundle from AcquireTokenOperationParameters.");
        String str3 = null;
        if (interactiveTokenCommandParameters.getExtraQueryStringParameters() != null) {
            str = QueryParamsAdapter._toJson(interactiveTokenCommandParameters.getExtraQueryStringParameters());
        } else {
            str = null;
        }
        if (interactiveTokenCommandParameters.getExtraOptions() != null) {
            str2 = QueryParamsAdapter._toJson(interactiveTokenCommandParameters.getExtraOptions());
        } else {
            str2 = null;
        }
        BrokerRequest.BrokerRequestBuilder extraOptions = BrokerRequest.builder().authority(interactiveTokenCommandParameters.getAuthority().getAuthorityURL().toString()).scope(TextUtils.join(TokenAuthenticationScheme.SCHEME_DELIMITER, interactiveTokenCommandParameters.getScopes())).redirect(interactiveTokenCommandParameters.getRedirectUri()).clientId(interactiveTokenCommandParameters.getClientId()).userName(interactiveTokenCommandParameters.getLoginHint()).extraQueryStringParameter(str).extraOptions(str2);
        if (!OpenIdConnectPromptParameter.UNSET.name().equals(interactiveTokenCommandParameters.getPrompt().name())) {
            str3 = interactiveTokenCommandParameters.getPrompt().name();
        }
        BrokerRequest.BrokerRequestBuilder multipleCloudsSupported = extraOptions.prompt(str3).claims(interactiveTokenCommandParameters.getClaimsRequestJson()).forceRefresh(interactiveTokenCommandParameters.isForceRefresh()).correlationId(interactiveTokenCommandParameters.getCorrelationId()).applicationName(interactiveTokenCommandParameters.getApplicationName()).applicationVersion(interactiveTokenCommandParameters.getApplicationVersion()).msalVersion(interactiveTokenCommandParameters.getSdkVersion()).sdkType(interactiveTokenCommandParameters.getSdkType()).environment(AzureActiveDirectory.getEnvironment().name()).multipleCloudsSupported(getMultipleCloudsSupported(interactiveTokenCommandParameters));
        if (interactiveTokenCommandParameters.isBrokerBrowserSupportEnabled()) {
            name = AuthorizationAgent.BROWSER.name();
        } else {
            name = AuthorizationAgent.WEBVIEW.name();
        }
        return multipleCloudsSupported.authorizationAgent(name).authenticationScheme(interactiveTokenCommandParameters.getAuthenticationScheme()).powerOptCheckEnabled(interactiveTokenCommandParameters.isPowerOptCheckEnabled()).spanContext(SerializableSpanContext.builder().traceId(SpanExtension.current().getSpanContext().getTraceId()).spanId(SpanExtension.current().getSpanContext().getSpanId()).traceFlags(SpanExtension.current().getSpanContext().getTraceFlags().asByte()).build()).preferredBrowser(interactiveTokenCommandParameters.getPreferredBrowser()).build();
    }

    @Override // com.microsoft.identity.common.internal.request.IBrokerRequestAdapter
    public BrokerRequest brokerRequestFromSilentOperationParameters(SilentTokenCommandParameters silentTokenCommandParameters) {
        String str;
        Logger.info(TAG + ":brokerRequestFromSilentOperationParameters", "Constructing result bundle from AcquireTokenSilentOperationParameters.");
        if (silentTokenCommandParameters.getExtraOptions() != null) {
            str = QueryParamsAdapter._toJson(silentTokenCommandParameters.getExtraOptions());
        } else {
            str = null;
        }
        return BrokerRequest.builder().authority(silentTokenCommandParameters.getAuthority().getAuthorityURL().toString()).scope(TextUtils.join(TokenAuthenticationScheme.SCHEME_DELIMITER, silentTokenCommandParameters.getScopes())).redirect(silentTokenCommandParameters.getRedirectUri()).extraOptions(str).clientId(silentTokenCommandParameters.getClientId()).homeAccountId(silentTokenCommandParameters.getAccount().getHomeAccountId()).localAccountId(silentTokenCommandParameters.getAccount().getLocalAccountId()).userName(silentTokenCommandParameters.getAccount().getUsername()).claims(silentTokenCommandParameters.getClaimsRequestJson()).forceRefresh(silentTokenCommandParameters.isForceRefresh()).correlationId(silentTokenCommandParameters.getCorrelationId()).applicationName(silentTokenCommandParameters.getApplicationName()).applicationVersion(silentTokenCommandParameters.getApplicationVersion()).msalVersion(silentTokenCommandParameters.getSdkVersion()).sdkType(silentTokenCommandParameters.getSdkType()).environment(AzureActiveDirectory.getEnvironment().name()).multipleCloudsSupported(getMultipleCloudsSupported(silentTokenCommandParameters)).authenticationScheme(silentTokenCommandParameters.getAuthenticationScheme()).powerOptCheckEnabled(silentTokenCommandParameters.isPowerOptCheckEnabled()).spanContext(SerializableSpanContext.builder().traceId(SpanExtension.current().getSpanContext().getTraceId()).spanId(SpanExtension.current().getSpanContext().getSpanId()).traceFlags(SpanExtension.current().getSpanContext().getTraceFlags().asByte()).build()).build();
    }

    public Bundle getRequestBundleForAcquireTokenInteractive(InteractiveTokenCommandParameters interactiveTokenCommandParameters, String str) {
        return getRequestBundleFromBrokerRequest(brokerRequestFromAcquireTokenParameters(interactiveTokenCommandParameters), str, interactiveTokenCommandParameters.getRequiredBrokerProtocolVersion());
    }

    public Bundle getRequestBundleForAcquireTokenSilent(Context context, SilentTokenCommandParameters silentTokenCommandParameters, String str) {
        Bundle requestBundleFromBrokerRequest = getRequestBundleFromBrokerRequest(new MsalBrokerRequestAdapter().brokerRequestFromSilentOperationParameters(silentTokenCommandParameters), str, silentTokenCommandParameters.getRequiredBrokerProtocolVersion());
        requestBundleFromBrokerRequest.putInt(AuthenticationConstants.Broker.CALLER_INFO_UID, context.getApplicationInfo().uid);
        return requestBundleFromBrokerRequest;
    }

    public Bundle getRequestBundleForGenerateShr(GenerateShrCommandParameters generateShrCommandParameters, String str) {
        String clientId = generateShrCommandParameters.getClientId();
        String homeAccountId = generateShrCommandParameters.getHomeAccountId();
        String y10 = AuthenticationSchemeTypeAdapter.getGsonInstance().y((PopAuthenticationSchemeInternal) AuthenticationSchemeFactory.createScheme(generateShrCommandParameters.getPlatformComponents(), (INameable) generateShrCommandParameters.getPopParameters()), PopAuthenticationSchemeInternal.class);
        Bundle bundle = new Bundle();
        bundle.putString(AuthenticationConstants.Broker.ACCOUNT_CLIENTID_KEY, clientId);
        bundle.putString("account.home.account.id", homeAccountId);
        bundle.putString(AuthenticationConstants.Broker.AUTH_SCHEME_PARAMS_POP, y10);
        bundle.putString(AuthenticationConstants.Broker.NEGOTIATED_BP_VERSION_KEY, str);
        return bundle;
    }

    public Bundle getRequestBundleForGetAccounts(CommandParameters commandParameters, String str) {
        Bundle bundle = new Bundle();
        bundle.putString(AuthenticationConstants.Broker.ACCOUNT_CLIENTID_KEY, commandParameters.getClientId());
        bundle.putString(AuthenticationConstants.Broker.ACCOUNT_REDIRECT, commandParameters.getRedirectUri());
        bundle.putString(AuthenticationConstants.Broker.NEGOTIATED_BP_VERSION_KEY, str);
        bundle.putBoolean(AuthenticationConstants.Broker.CAN_FOCI_APPS_CONSTRUCT_ACCOUNTS_FROM_PRT_ID_TOKEN_KEY, BrokerProtocolVersionUtil.canFociAppsConstructAccountsFromPrtIdTokens(commandParameters.getRequiredBrokerProtocolVersion()));
        return bundle;
    }

    public Bundle getRequestBundleForHello(CommandParameters commandParameters) {
        Bundle bundle = new Bundle();
        bundle.putString(AuthenticationConstants.Broker.CLIENT_ADVERTISED_MAXIMUM_BP_VERSION_KEY, AuthenticationConstants.Broker.MSAL_TO_BROKER_PROTOCOL_VERSION_CODE);
        if (!StringUtil.isNullOrEmpty(commandParameters.getRequiredBrokerProtocolVersion())) {
            bundle.putString(AuthenticationConstants.Broker.CLIENT_CONFIGURED_MINIMUM_BP_VERSION_KEY, commandParameters.getRequiredBrokerProtocolVersion());
        }
        return bundle;
    }

    public Bundle getRequestBundleForRemoveAccount(RemoveAccountCommandParameters removeAccountCommandParameters, String str) {
        Bundle bundle = new Bundle();
        if (removeAccountCommandParameters.getAccount() != null) {
            bundle.putString(AuthenticationConstants.Broker.ACCOUNT_CLIENTID_KEY, removeAccountCommandParameters.getClientId());
            bundle.putString("environment", removeAccountCommandParameters.getAccount().getEnvironment());
            bundle.putString("account.home.account.id", removeAccountCommandParameters.getAccount().getHomeAccountId());
        }
        bundle.putString(AuthenticationConstants.Broker.NEGOTIATED_BP_VERSION_KEY, str);
        return bundle;
    }

    public Bundle getRequestBundleForRemoveAccountFromSharedDevice(RemoveAccountCommandParameters removeAccountCommandParameters, String str) {
        Bundle bundle = new Bundle();
        bundle.putString(AuthenticationConstants.Broker.NEGOTIATED_BP_VERSION_KEY, str);
        return bundle;
    }

    public Bundle getRequestBundleForSsoToken(AcquirePrtSsoTokenCommandParameters acquirePrtSsoTokenCommandParameters, String str) {
        Bundle bundle = new Bundle();
        bundle.putString(AuthenticationConstants.Broker.ACCOUNT_NAME, acquirePrtSsoTokenCommandParameters.getAccountName());
        bundle.putString("account.home.account.id", acquirePrtSsoTokenCommandParameters.getHomeAccountId());
        bundle.putString("account.local.account.id", acquirePrtSsoTokenCommandParameters.getLocalAccountId());
        if (acquirePrtSsoTokenCommandParameters.getRequestAuthority() != null) {
            bundle.putString(AuthenticationConstants.Broker.REQUEST_AUTHORITY, acquirePrtSsoTokenCommandParameters.getRequestAuthority());
        }
        if (acquirePrtSsoTokenCommandParameters.getSsoUrl() != null) {
            bundle.putString(AuthenticationConstants.Broker.BROKER_SSO_URL_KEY, acquirePrtSsoTokenCommandParameters.getSsoUrl());
        }
        bundle.putString(AuthenticationConstants.Broker.NEGOTIATED_BP_VERSION_KEY, str);
        bundle.putString(AuthenticationConstants.Broker.ACCOUNT_CORRELATIONID, acquirePrtSsoTokenCommandParameters.getCorrelationId());
        return bundle;
    }
}
