package com.microsoft.identity.common.java.providers.oauth2;

import com.microsoft.identity.common.java.exception.ClientException;
import com.microsoft.identity.common.java.providers.oauth2.AuthorizationRequest;
import com.microsoft.identity.common.java.util.CommonURIBuilder;
import com.microsoft.identity.common.java.util.ObjectMapper;
import com.microsoft.identity.common.java.util.StringUtil;
import java.io.Serializable;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public abstract class AuthorizationRequest<T extends AuthorizationRequest<T>> implements Serializable {
    private static final String TAG = "AuthorizationRequest";
    private static final long serialVersionUID = 6171895895590170062L;
    @a
    @c("claims")
    private final String mClaims;
    @a
    @c("client_id")
    private final String mClientId;
    private final transient List<Map.Entry<String, String>> mExtraQueryParams;
    @c("redirect_uri")
    private final String mRedirectUri;
    private final transient HashMap<String, String> mRequestHeaders;
    @a
    @c("response_type")
    private final String mResponseType;
    @a
    @c("scope")
    private final String mScope;
    @a
    @c("state")
    private final String mState;
    @a
    private final transient boolean mWebViewZoomControlsEnabled;
    @a
    private final transient boolean mWebViewZoomEnabled;

    /* loaded from: classes4.dex */
    public static abstract class Builder<B extends Builder<B>> {
        private String mClaims;
        private String mClientId;
        public List<Map.Entry<String, String>> mExtraQueryParams;
        private String mRedirectUri;
        private HashMap<String, String> mRequestHeaders;
        private String mScope;
        private String mState;
        private String mResponseType = "code";
        private boolean mWebViewZoomControlsEnabled = false;
        private boolean mWebViewZoomEnabled = false;

        public abstract AuthorizationRequest build();

        public abstract B self();

        public B setClaims(String str) {
            this.mClaims = str;
            return self();
        }

        public B setClientId(String str) {
            this.mClientId = str;
            return self();
        }

        public B setExtraQueryParams(List<Map.Entry<String, String>> list) {
            this.mExtraQueryParams = list;
            return self();
        }

        public B setRedirectUri(String str) {
            this.mRedirectUri = str;
            return self();
        }

        public B setRequestHeaders(HashMap<String, String> hashMap) {
            this.mRequestHeaders = hashMap;
            return self();
        }

        public B setResponseType(String str) {
            this.mResponseType = str;
            return self();
        }

        public B setScope(String str) {
            this.mScope = str;
            return self();
        }

        public B setState(String str) {
            this.mState = str;
            return self();
        }

        public B setWebViewZoomControlsEnabled(boolean z10) {
            this.mWebViewZoomControlsEnabled = z10;
            return self();
        }

        public B setWebViewZoomEnabled(boolean z10) {
            this.mWebViewZoomEnabled = z10;
            return self();
        }
    }

    /* loaded from: classes4.dex */
    public static final class ResponseType {
        public static final String CODE = "code";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AuthorizationRequest(Builder builder) {
        String encodeUrlSafeString;
        this.mResponseType = builder.mResponseType;
        this.mClientId = builder.mClientId;
        this.mRedirectUri = builder.mRedirectUri;
        if (builder.mState == null) {
            encodeUrlSafeString = null;
        } else {
            encodeUrlSafeString = StringUtil.encodeUrlSafeString(builder.mState);
        }
        this.mState = encodeUrlSafeString;
        this.mScope = builder.mScope;
        this.mExtraQueryParams = builder.mExtraQueryParams;
        this.mRequestHeaders = builder.mRequestHeaders;
        this.mClaims = builder.mClaims;
        this.mWebViewZoomEnabled = builder.mWebViewZoomEnabled;
        this.mWebViewZoomControlsEnabled = builder.mWebViewZoomControlsEnabled;
    }

    public abstract String getAuthorizationEndpoint();

    public URI getAuthorizationRequestAsHttpRequest() {
        try {
            CommonURIBuilder commonURIBuilder = new CommonURIBuilder(getAuthorizationEndpoint());
            commonURIBuilder.addParametersIfAbsent(ObjectMapper.serializeObjectHashMap(this));
            commonURIBuilder.addParametersIfAbsent(this.mExtraQueryParams);
            return commonURIBuilder.build();
        } catch (URISyntaxException e10) {
            throw new ClientException("malformed_url", e10.getMessage(), e10);
        }
    }

    public String getClaims() {
        return this.mClaims;
    }

    public String getClientId() {
        return this.mClientId;
    }

    public List<Map.Entry<String, String>> getExtraQueryParams() {
        return this.mExtraQueryParams;
    }

    public String getRedirectUri() {
        return this.mRedirectUri;
    }

    public HashMap<String, String> getRequestHeaders() {
        return this.mRequestHeaders;
    }

    public String getResponseType() {
        return this.mResponseType;
    }

    public String getScope() {
        return this.mScope;
    }

    public String getState() {
        return this.mState;
    }

    public boolean isWebViewZoomControlsEnabled() {
        return this.mWebViewZoomControlsEnabled;
    }

    public boolean isWebViewZoomEnabled() {
        return this.mWebViewZoomEnabled;
    }

    public String toString() {
        return "AuthorizationRequest{mResponseType='" + this.mResponseType + "', mClientId='" + this.mClientId + "', mRedirectUri='" + this.mRedirectUri + "', mScope='" + this.mScope + "', mState='" + this.mState + "'}";
    }
}
