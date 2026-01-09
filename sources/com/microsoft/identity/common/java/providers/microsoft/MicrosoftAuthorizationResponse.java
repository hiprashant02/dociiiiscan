package com.microsoft.identity.common.java.providers.microsoft;

import com.microsoft.identity.common.java.providers.oauth2.AuthorizationResponse;
import md.a;
/* loaded from: classes4.dex */
public class MicrosoftAuthorizationResponse extends AuthorizationResponse {
    public static final String CLOUD_GRAPH_HOST_NAME = "cloud_graph_host_name";
    public static final String CLOUD_INSTANCE_HOST_NAME = "cloud_instance_host_name";
    public static final String CLOUD_INSTANCE_NAME = "cloud_instance_name";
    public static final String DEVICE_CODE = "device_code";
    public static final String EXPIRES_IN = "expires_in";
    public static final String INTERVAL = "interval";
    public static final String MESSAGE = "message";
    public static final String SESSION_STATE = "session_state";
    public static final String USER_CODE = "user_code";
    public static final String VERIFICATION_URI = "verification_uri";
    @a
    protected String mCloudGraphHostName;
    @a
    protected String mCloudInstanceHostName;
    @a
    protected String mCloudInstanceName;
    @a
    protected String mCorrelationId;
    @a
    protected String mDeviceCode;
    @a
    protected String mExpiresIn;
    @a
    protected String mInterval;
    @a
    protected String mMessage;
    @a
    protected String mSessionState;
    @a
    protected String mUserCode;
    @a
    protected String mVerificationUri;

    public MicrosoftAuthorizationResponse(String str, String str2) {
        super(str, str2);
    }

    public String getCloudGraphHostName() {
        return this.mCloudGraphHostName;
    }

    public String getCloudInstanceHostName() {
        return this.mCloudInstanceHostName;
    }

    public String getCloudInstanceName() {
        return this.mCloudInstanceName;
    }

    public String getCorrelationId() {
        return this.mCorrelationId;
    }

    public String getDeviceCode() {
        return this.mDeviceCode;
    }

    public String getExpiresIn() {
        return this.mExpiresIn;
    }

    public String getInterval() {
        return this.mInterval;
    }

    public String getMessage() {
        return this.mMessage;
    }

    public String getSessionState() {
        return this.mSessionState;
    }

    public String getUserCode() {
        return this.mUserCode;
    }

    public String getVerificationUri() {
        return this.mVerificationUri;
    }

    public void setCorrelationId(String str) {
        this.mCorrelationId = str;
    }
}
