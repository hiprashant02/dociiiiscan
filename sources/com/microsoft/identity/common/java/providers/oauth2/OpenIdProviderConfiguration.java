package com.microsoft.identity.common.java.providers.oauth2;

import java.util.List;
import md.c;
/* loaded from: classes4.dex */
public class OpenIdProviderConfiguration {
    @c(SerializedNames.ACR_VALUES_SUPPORTED)
    private List<String> mAcrValuesSupported;
    @c(SerializedNames.AUTHORIZATION_ENDPOINT)
    private String mAuthorizationEndpoint;
    @c(SerializedNames.CHECK_SESSION_IFRAME)
    private String mCheckSessionIFrame;
    @c(SerializedNames.CLAIM_TYPES_SUPPORTED)
    private List<String> mClaimTypesSupported;
    @c(SerializedNames.CLAIMS_LOCALES_SUPPORTED)
    private List<String> mClaimsLocalesSupported;
    @c(SerializedNames.CLAIMS_PARAMETER_SUPPORTED)
    private Boolean mClaimsParameterSupported;
    @c(SerializedNames.CLAIMS_SUPPORTED)
    private List<String> mClaimsSupported;
    @c("cloud_graph_host_name")
    private String mCloudGraphHostName;
    @c("cloud_instance_name")
    private String mCloudInstanceName;
    @c(SerializedNames.DEVICE_AUTHORIZATION_ENDPOINT)
    private String mDeviceAuthorizationEndpoint;
    @c(SerializedNames.DISPLAY_VALUES_SUPPORTED)
    private List<String> mDisplayValuesSupported;
    @c(SerializedNames.END_SESSION_ENDPOINT)
    private String mEndSessionEndpoint;
    @c(SerializedNames.FRONTCHANNEL_LOGOUT_SUPPORTED)
    private Boolean mFrontChannelLogoutSupported;
    @c(SerializedNames.GRANT_TYPES_SUPPORTED)
    private List<String> mGrantTypesSupported;
    @c(SerializedNames.HTTP_LOGOUT_SUPPORTED)
    private Boolean mHttpLogoutSupported;
    @c(SerializedNames.ID_TOKEN_ENCRYPTION_ALG_VALUES_SUPPORTED)
    private List<String> mIdTokenEncryptionAlgValuesSupported;
    @c(SerializedNames.ID_TOKEN_ENCRYPTION_ENC_VALUES_SUPPORTED)
    private List<String> mIdTokenEncryptionEncValuesSupported;
    @c(SerializedNames.ID_TOKEN_SIGNING_ALG_VALUES_SUPPORTED)
    private List<String> mIdTokenSigningAlgValuesSupported;
    @c(SerializedNames.ISSUER)
    private String mIssuer;
    @c(SerializedNames.JWKS_URI)
    private String mJwksUri;
    @c(SerializedNames.MSGRAPH_HOST)
    private String mMsGraphHost;
    @c(SerializedNames.OP_POLICY_URI)
    private String mOpPolicyUri;
    @c(SerializedNames.OP_TOS_URI)
    private String mOpTosUri;
    @c(SerializedNames.RBAC_URL)
    private String mRbacUrl;
    @c(SerializedNames.REGISTRATION_ENDPOINT)
    private String mRegistrationEndpoint;
    @c(SerializedNames.REQUEST_OBJECT_ENCRYPTION_ALG_VALUES_SUPPORTED)
    private List<String> mRequestObjectEncryptionAlgValuesSupported;
    @c(SerializedNames.REQUEST_OBJECT_ENCRYPTION_ENC_VALUES_SUPPORTED)
    private List<String> mRequestObjectEncryptionEncValuesSupported;
    @c(SerializedNames.REQUEST_OBJECT_SIGNING_ALG_VALUES_SUPPORTED)
    private List<String> mRequestObjectSigningAlgValuesSupported;
    @c(SerializedNames.REQUEST_PARAMETER_SUPPORTED)
    private Boolean mRequestParameterSupported;
    @c(SerializedNames.REQUEST_URI_PARAMETER_SUPPORTED)
    private Boolean mRequestUriParameterSupported;
    @c(SerializedNames.REQUIRE_REQUEST_URI_REGISTRATION)
    private Boolean mRequireRequestUriRegistration;
    @c(SerializedNames.RESPONSE_MODES_SUPPORTED)
    private List<String> mResponseModesSupported;
    @c(SerializedNames.RESPONSE_TYPES_SUPPORTED)
    private List<String> mResponseTypesSupported;
    @c(SerializedNames.SCOPES_SUPPORTED)
    private List<String> mScopesSupported;
    @c(SerializedNames.SERVICE_DOCUMENTATION)
    private String mServiceDocumentation;
    @c(SerializedNames.SUBJECT_TYPES_SUPPORTED)
    private List<String> mSubjectTypesSupported;
    @c(SerializedNames.TENANT_REGION_SCOPE)
    private String mTenantRegionScope;
    @c(SerializedNames.TENANT_REGION_SUB_SCOPE)
    private String mTenantRegionSubScope;
    @c(SerializedNames.TOKEN_ENDPOINT)
    private String mTokenEndpoint;
    @c(SerializedNames.TOKEN_ENDPOINT_AUTH_METHODS_SUPPORTED)
    private List<String> mTokenEndpointAuthMethodsSupported;
    @c(SerializedNames.TOKEN_ENDPOINT_AUTH_SIGNING_ALG_VALUES_SUPPORTED)
    private List<String> mTokenEndpointAuthSigningAlgValuesSupported;
    @c(SerializedNames.UI_LOCALES_SUPPORTED)
    private List<String> mUiLocalesSupported;
    @c(SerializedNames.USERINFO_ENCRYPTION_ALG_VALUES_SUPPORTED)
    private List<String> mUserInfoEncryptionAlgValuesSupported;
    @c(SerializedNames.USERINFO_ENCRYPTION_ENC_VALUES_SUPPORTED)
    private List<String> mUserInfoEncryptionEncValueSupported;
    @c(SerializedNames.USERINFO_ENDPOINT)
    private String mUserInfoEndpoint;
    @c(SerializedNames.USERINFO_SIGNING_ALG_VALUES_SUPPORTED)
    private List<String> mUserInfoSigningAlgValuesSupported;

    /* loaded from: classes4.dex */
    public static final class SerializedNames {
        public static final String ACR_VALUES_SUPPORTED = "acr_values_supported";
        public static final String AUTHORIZATION_ENDPOINT = "authorization_endpoint";
        public static final String CHECK_SESSION_IFRAME = "check_session_iframe";
        public static final String CLAIMS_LOCALES_SUPPORTED = "claims_locales_supported";
        public static final String CLAIMS_PARAMETER_SUPPORTED = "claims_parameter_supported";
        public static final String CLAIMS_SUPPORTED = "claims_supported";
        public static final String CLAIM_TYPES_SUPPORTED = "claim_types_supported";
        public static final String CLOUD_GRAPH_HOST_NAME = "cloud_graph_host_name";
        public static final String CLOUD_INSTANCE_NAME = "cloud_instance_name";
        public static final String DEVICE_AUTHORIZATION_ENDPOINT = "device_authorization_endpoint";
        public static final String DISPLAY_VALUES_SUPPORTED = "display_values_supported";
        public static final String END_SESSION_ENDPOINT = "end_session_endpoint";
        public static final String FRONTCHANNEL_LOGOUT_SUPPORTED = "frontchannel_logout_supported";
        public static final String GRANT_TYPES_SUPPORTED = "grant_types_supported";
        public static final String HTTP_LOGOUT_SUPPORTED = "http_logout_supported";
        public static final String ID_TOKEN_ENCRYPTION_ALG_VALUES_SUPPORTED = "id_token_encryption_alg_values_supported";
        public static final String ID_TOKEN_ENCRYPTION_ENC_VALUES_SUPPORTED = "id_token_encryption_enc_values_supported";
        public static final String ID_TOKEN_SIGNING_ALG_VALUES_SUPPORTED = "id_token_signing_alg_values_supported";
        public static final String ISSUER = "issuer";
        public static final String JWKS_URI = "jwks_uri";
        public static final String MSGRAPH_HOST = "msgraph_host";
        public static final String OP_POLICY_URI = "op_policy_uri";
        public static final String OP_TOS_URI = "op_tos_uri";
        public static final String RBAC_URL = "rbac_url";
        public static final String REGISTRATION_ENDPOINT = "registration_endpoint";
        public static final String REQUEST_OBJECT_ENCRYPTION_ALG_VALUES_SUPPORTED = "request_object_encryption_alg_values_supported";
        public static final String REQUEST_OBJECT_ENCRYPTION_ENC_VALUES_SUPPORTED = "request_object_encryption_enc_values_supported";
        public static final String REQUEST_OBJECT_SIGNING_ALG_VALUES_SUPPORTED = "request_object_signing_alg_values_supported";
        public static final String REQUEST_PARAMETER_SUPPORTED = "request_parameter_supported";
        public static final String REQUEST_URI_PARAMETER_SUPPORTED = "request_uri_parameter_supported";
        public static final String REQUIRE_REQUEST_URI_REGISTRATION = "require_request_uri_registration";
        public static final String RESPONSE_MODES_SUPPORTED = "response_modes_supported";
        public static final String RESPONSE_TYPES_SUPPORTED = "response_types_supported";
        public static final String SCOPES_SUPPORTED = "scopes_supported";
        public static final String SERVICE_DOCUMENTATION = "service_documentation";
        public static final String SUBJECT_TYPES_SUPPORTED = "subject_types_supported";
        public static final String TENANT_REGION_SCOPE = "tenant_region_scope";
        public static final String TENANT_REGION_SUB_SCOPE = "tenant_region_sub_scope";
        public static final String TOKEN_ENDPOINT = "token_endpoint";
        public static final String TOKEN_ENDPOINT_AUTH_METHODS_SUPPORTED = "token_endpoint_auth_methods_supported";
        public static final String TOKEN_ENDPOINT_AUTH_SIGNING_ALG_VALUES_SUPPORTED = "token_endpoint_auth_signing_alg_values_supported";
        public static final String UI_LOCALES_SUPPORTED = "ui_locales_supported";
        public static final String USERINFO_ENCRYPTION_ALG_VALUES_SUPPORTED = "userinfo_encryption_alg_values_supported";
        public static final String USERINFO_ENCRYPTION_ENC_VALUES_SUPPORTED = "userinfo_encryption_enc_values_supported";
        public static final String USERINFO_ENDPOINT = "userinfo_endpoint";
        public static final String USERINFO_SIGNING_ALG_VALUES_SUPPORTED = "userinfo_signing_alg_values_supported";
    }

    public List<String> getAcrValuesSupported() {
        return this.mAcrValuesSupported;
    }

    public String getAuthorizationEndpoint() {
        return this.mAuthorizationEndpoint;
    }

    public String getCheckSessionIFrame() {
        return this.mCheckSessionIFrame;
    }

    public List<String> getClaimTypesSupported() {
        return this.mClaimTypesSupported;
    }

    public List<String> getClaimsLocalesSupported() {
        return this.mClaimsLocalesSupported;
    }

    public Boolean getClaimsParameterSupported() {
        return this.mClaimsParameterSupported;
    }

    public List<String> getClaimsSupported() {
        return this.mClaimsSupported;
    }

    public String getCloudGraphHostName() {
        return this.mCloudGraphHostName;
    }

    public String getCloudInstanceName() {
        return this.mCloudInstanceName;
    }

    public String getDeviceAuthorizationEndpoint() {
        return this.mDeviceAuthorizationEndpoint;
    }

    public List<String> getDisplayValuesSupported() {
        return this.mDisplayValuesSupported;
    }

    public String getEndSessionEndpoint() {
        return this.mEndSessionEndpoint;
    }

    public Boolean getFrontChannelLogoutSupported() {
        return this.mFrontChannelLogoutSupported;
    }

    public List<String> getGrantTypesSupported() {
        return this.mGrantTypesSupported;
    }

    public Boolean getHttpLogoutSupported() {
        return this.mHttpLogoutSupported;
    }

    public List<String> getIdTokenEncryptionAlgValuesSupported() {
        return this.mIdTokenEncryptionAlgValuesSupported;
    }

    public List<String> getIdTokenEncryptionEncValuesSupported() {
        return this.mIdTokenEncryptionEncValuesSupported;
    }

    public List<String> getIdTokenSigningAlgValuesSupported() {
        return this.mIdTokenSigningAlgValuesSupported;
    }

    public String getIssuer() {
        return this.mIssuer;
    }

    public String getJwksUri() {
        return this.mJwksUri;
    }

    public String getMsGraphHost() {
        return this.mMsGraphHost;
    }

    public String getOpPolicyUri() {
        return this.mOpPolicyUri;
    }

    public String getOpTosUri() {
        return this.mOpTosUri;
    }

    public String getRbacUrl() {
        return this.mRbacUrl;
    }

    public String getRegistrationEndpoint() {
        return this.mRegistrationEndpoint;
    }

    public List<String> getRequestObjectEncryptionAlgValuesSupported() {
        return this.mRequestObjectEncryptionAlgValuesSupported;
    }

    public List<String> getRequestObjectEncryptionEncValuesSupported() {
        return this.mRequestObjectEncryptionEncValuesSupported;
    }

    public List<String> getRequestObjectSigningAlgValuesSupported() {
        return this.mRequestObjectSigningAlgValuesSupported;
    }

    public Boolean getRequestParameterSupported() {
        return this.mRequestParameterSupported;
    }

    public Boolean getRequestUriParameterSupported() {
        return this.mRequestUriParameterSupported;
    }

    public Boolean getRequireRequestUriRegistration() {
        return this.mRequireRequestUriRegistration;
    }

    public List<String> getResponseModesSupported() {
        return this.mResponseModesSupported;
    }

    public List<String> getResponseTypesSupported() {
        return this.mResponseTypesSupported;
    }

    public List<String> getScopesSupported() {
        return this.mScopesSupported;
    }

    public String getServiceDocumentation() {
        return this.mServiceDocumentation;
    }

    public List<String> getSubjectTypesSupported() {
        return this.mSubjectTypesSupported;
    }

    public String getTenantRegionScope() {
        return this.mTenantRegionScope;
    }

    public String getTenantRegionSubScope() {
        return this.mTenantRegionSubScope;
    }

    public String getTokenEndpoint() {
        return this.mTokenEndpoint;
    }

    public List<String> getTokenEndpointAuthMethodsSupported() {
        return this.mTokenEndpointAuthMethodsSupported;
    }

    public List<String> getTokenEndpointAuthSigningAlgValuesSupported() {
        return this.mTokenEndpointAuthSigningAlgValuesSupported;
    }

    public List<String> getUiLocalesSupported() {
        return this.mUiLocalesSupported;
    }

    public List<String> getUserInfoEncryptionAlgValuesSupported() {
        return this.mUserInfoEncryptionAlgValuesSupported;
    }

    public List<String> getUserInfoEncryptionEncValueSupported() {
        return this.mUserInfoEncryptionEncValueSupported;
    }

    public String getUserInfoEndpoint() {
        return this.mUserInfoEndpoint;
    }

    public List<String> getUserInfoSigningAlgValuesSupported() {
        return this.mUserInfoSigningAlgValuesSupported;
    }
}
