package com.microsoft.identity.common.java.providers.oauth2;

import com.microsoft.identity.common.java.commands.parameters.IHasExtraParameters;
import java.util.Map;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TokenRequest implements IHasExtraParameters {
    @c("client_assertion")
    private String mClientAssertion;
    @a
    @c("client_assertion_type")
    private String mClientAssertionType;
    @a
    @c("client_id")
    private String mClientId;
    @c("client_secret")
    private String mClientSecret;
    @c("code")
    private String mCode;
    private transient Iterable<Map.Entry<String, String>> mExtendedParameters;
    @a
    @c("grant_type")
    private String mGrantType;
    @a
    @c("redirect_uri")
    private String mRedirectUri;
    @c("refresh_token")
    private String mRefreshToken;
    @c("req_cnf")
    private String mRequestConfirmation;
    @a
    @c("scope")
    private String mScope;
    @a
    @c("token_type")
    private String mTokenType;

    /* loaded from: classes4.dex */
    public static class GrantTypes {
        public static final String AUTHORIZATION_CODE = "authorization_code";
        public static final String CLIENT_CREDENTIALS = "client_credentials";
        public static final String DEVICE_CODE = "urn:ietf:params:oauth:grant-type:device_code";
        public static final String JWT_BEARER = "urn:ietf:params:oauth:grant-type:jwt-bearer";
        public static final String PASSWORD = "password";
        public static final String REFRESH_TOKEN = "refresh_token";
    }

    /* loaded from: classes4.dex */
    public static class TokenType {
        public static final String POP = "pop";
    }

    public String getClientAssertion() {
        return this.mClientAssertion;
    }

    public String getClientAssertionType() {
        return this.mClientAssertionType;
    }

    public String getClientId() {
        return this.mClientId;
    }

    public String getClientSecret() {
        return this.mClientSecret;
    }

    public String getCode() {
        return this.mCode;
    }

    @Override // com.microsoft.identity.common.java.commands.parameters.IHasExtraParameters
    public synchronized Iterable<Map.Entry<String, String>> getExtraParameters() {
        return this.mExtendedParameters;
    }

    public String getGrantType() {
        return this.mGrantType;
    }

    public String getRedirectUri() {
        return this.mRedirectUri;
    }

    public String getRefreshToken() {
        return this.mRefreshToken;
    }

    public String getRequestConfirmation() {
        return this.mRequestConfirmation;
    }

    public String getScope() {
        return this.mScope;
    }

    public String getTokenType() {
        return this.mTokenType;
    }

    public void setClientAssertion(String str) {
        this.mClientAssertion = str;
    }

    public void setClientAssertionType(String str) {
        this.mClientAssertionType = str;
    }

    public void setClientId(String str) {
        this.mClientId = str;
    }

    public void setClientSecret(String str) {
        this.mClientSecret = str;
    }

    public void setCode(String str) {
        this.mCode = str;
    }

    @Override // com.microsoft.identity.common.java.commands.parameters.IHasExtraParameters
    public synchronized void setExtraParameters(Iterable<Map.Entry<String, String>> iterable) {
        this.mExtendedParameters = iterable;
    }

    public void setGrantType(String str) {
        this.mGrantType = str;
    }

    public void setRedirectUri(String str) {
        this.mRedirectUri = str;
    }

    public void setRefreshToken(String str) {
        this.mRefreshToken = str;
    }

    public void setRequestConfirmation(String str) {
        this.mRequestConfirmation = str;
    }

    public void setScope(String str) {
        this.mScope = str;
    }

    public void setTokenType(String str) {
        this.mTokenType = str;
    }
}
