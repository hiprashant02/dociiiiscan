package com.microsoft.identity.common.java.providers.microsoft;

import com.microsoft.identity.common.java.providers.oauth2.TokenRequest;
import java.util.UUID;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class MicrosoftTokenRequest extends TokenRequest {
    public static final String CLAIMS = "claims";
    public static final String CLIENT_APP_NAME = "x-app-name";
    public static final String CLIENT_APP_VERSION = "x-app-ver";
    public static final String CLIENT_INFO = "client_info";
    public static final String CODE_VERIFIER = "code_verifier";
    public static final String CORRELATION_ID = "client-request-id";
    public static final String DEVICE_CODE = "device_code";
    public static final String ID_TOKEN_VERSION = "itver";
    public static final String INSTANCE_AWARE = "instance_aware";
    public static final String MAM_VERSION = "mamver";
    public static final String MICROSOFT_ENROLLMENT_ID = "microsoft_enrollment_id";
    private transient String mBrokerVersion;
    @a
    @c("claims")
    private String mClaims;
    @a
    @c("x-app-name")
    private String mClientAppName;
    @a
    @c("x-app-ver")
    private String mClientAppVersion;
    @a
    @c("client_info")
    private String mClientInfoEnabled = "1";
    @c(CODE_VERIFIER)
    private String mCodeVerifier;
    @a
    @c("client-request-id")
    private UUID mCorrelationId;
    @a
    @c("device_code")
    private String mDeviceCode;
    @a
    @c("itver")
    private String mIdTokenVersion;
    @a
    @c("instance_aware")
    private String mInstanceAware;
    @a
    @c(MAM_VERSION)
    private String mMamVersion;
    @a
    @c(MICROSOFT_ENROLLMENT_ID)
    private String mMicrosoftEnrollmentId;
    private boolean mPKeyAuthHeaderAllowed;
    private String mTokenScope;

    public String getBrokerVersion() {
        return this.mBrokerVersion;
    }

    public String getClaims() {
        return this.mClaims;
    }

    public String getClientAppName() {
        return this.mClientAppName;
    }

    public String getClientAppVersion() {
        return this.mClientAppVersion;
    }

    public String getClientInfoEnabled() {
        return this.mClientInfoEnabled;
    }

    public String getCodeVerifier() {
        return this.mCodeVerifier;
    }

    public UUID getCorrelationId() {
        return this.mCorrelationId;
    }

    public String getDeviceCode() {
        return this.mDeviceCode;
    }

    public String getIdTokenVersion() {
        return this.mIdTokenVersion;
    }

    public String getInstanceAware() {
        return this.mInstanceAware;
    }

    public String getMamVersion() {
        return this.mMamVersion;
    }

    public String getMicrosoftEnrollmentId() {
        return this.mMicrosoftEnrollmentId;
    }

    public String getTokenScope() {
        return this.mTokenScope;
    }

    public boolean isPKeyAuthHeaderAllowed() {
        return this.mPKeyAuthHeaderAllowed;
    }

    public void setBrokerVersion(String str) {
        this.mBrokerVersion = str;
    }

    public void setClaims(String str) {
        this.mClaims = str;
    }

    public void setClientAppName(String str) {
        this.mClientAppName = str;
    }

    public void setClientAppVersion(String str) {
        this.mClientAppVersion = str;
    }

    public void setCodeVerifier(String str) {
        this.mCodeVerifier = str;
    }

    public void setCorrelationId(UUID uuid) {
        this.mCorrelationId = uuid;
    }

    public void setDeviceCode(String str) {
        this.mDeviceCode = str;
    }

    public void setIdTokenVersion(String str) {
        this.mIdTokenVersion = str;
    }

    public void setInstanceAware(String str) {
        this.mInstanceAware = str;
    }

    public void setMamversion(String str) {
        this.mMamVersion = str;
    }

    public void setMicrosoftEnrollmentId(String str) {
        this.mMicrosoftEnrollmentId = str;
    }

    public void setPKeyAuthHeaderAllowed(boolean z10) {
        this.mPKeyAuthHeaderAllowed = z10;
    }

    public void setTokenScope(String str) {
        this.mTokenScope = str;
    }
}
