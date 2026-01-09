package com.microsoft.identity.common.java.providers;

import com.microsoft.identity.common.java.AuthenticationConstants;
import com.microsoft.identity.common.java.exception.BaseException;
import com.microsoft.identity.common.java.exception.ClientException;
import com.microsoft.identity.common.java.logging.Logger;
import com.microsoft.identity.common.java.util.StringUtil;
import com.microsoft.identity.common.java.util.UrlUtil;
import com.microsoft.identity.common.java.util.ported.PropertyBag;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Map;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class RawAuthorizationResult {
    private static final String TAG = "RawAuthorizationResult";
    private final URI mAuthorizationFinalUri;
    private final BaseException mException;
    private final ResultCode mResultCode;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public static class RawAuthorizationResultBuilder {
        private URI authorizationFinalUri;
        private BaseException exception;
        private ResultCode resultCode;

        RawAuthorizationResultBuilder() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public RawAuthorizationResultBuilder authorizationFinalUri(URI uri) {
            this.authorizationFinalUri = uri;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public RawAuthorizationResult build() {
            return new RawAuthorizationResult(this.resultCode, this.authorizationFinalUri, this.exception);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public RawAuthorizationResultBuilder exception(BaseException baseException) {
            this.exception = baseException;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public RawAuthorizationResultBuilder resultCode(ResultCode resultCode) {
            this.resultCode = resultCode;
            return this;
        }

        public String toString() {
            return "RawAuthorizationResult.RawAuthorizationResultBuilder(resultCode=" + this.resultCode + ", authorizationFinalUri=" + this.authorizationFinalUri + ", exception=" + this.exception + ")";
        }
    }

    /* loaded from: classes4.dex */
    public enum ResultCode {
        UNKNOWN(-1),
        CANCELLED(2001),
        NON_OAUTH_ERROR(2002),
        COMPLETED(2003),
        BROKER_INSTALLATION_TRIGGERED(2006),
        DEVICE_REGISTRATION_REQUIRED(2007),
        SDK_CANCELLED(2008),
        MDM_FLOW(2009);
        
        private final int mCode;

        ResultCode(int i10) {
            this.mCode = i10;
        }

        static ResultCode fromInteger(Integer num) {
            ResultCode[] values;
            if (num == null) {
                return UNKNOWN;
            }
            for (ResultCode resultCode : values()) {
                if (resultCode.mCode == num.intValue()) {
                    return resultCode;
                }
            }
            return null;
        }
    }

    RawAuthorizationResult(ResultCode resultCode, URI uri, BaseException baseException) {
        this.mResultCode = resultCode;
        this.mAuthorizationFinalUri = uri;
        this.mException = baseException;
    }

    private static RawAuthorizationResultBuilder builder() {
        return new RawAuthorizationResultBuilder();
    }

    @NonNull
    public static RawAuthorizationResult fromException(@NonNull BaseException baseException) {
        if (baseException != null) {
            return builder().resultCode(ResultCode.NON_OAUTH_ERROR).exception(baseException).build();
        }
        throw new NullPointerException("e is marked non-null but is null");
    }

    @NonNull
    public static RawAuthorizationResult fromPropertyBag(@NonNull PropertyBag propertyBag) {
        if (propertyBag != null) {
            return builder().resultCode(ResultCode.fromInteger((Integer) propertyBag.get(AuthenticationConstants.LocalBroadcasterFields.RESULT_CODE))).authorizationFinalUri((URI) propertyBag.get("com.microsoft.aad.adal:BrowserFinalUrl")).exception((BaseException) propertyBag.get("com.microsoft.aad.adal:AuthenticationException")).build();
        }
        throw new NullPointerException("propertyBag is marked non-null but is null");
    }

    @NonNull
    public static RawAuthorizationResult fromRedirectUri(@NonNull String str) {
        if (str != null) {
            try {
                URI uri = new URI(str);
                return builder().resultCode(getResultCodeFromFinalRedirectUri(uri)).authorizationFinalUri(uri).build();
            } catch (URISyntaxException e10) {
                return fromException(new ClientException("malformed_url", "Failed to parse redirect URL", e10));
            }
        }
        throw new NullPointerException("redirectUri is marked non-null but is null");
    }

    @NonNull
    public static RawAuthorizationResult fromResultCode(ResultCode resultCode) {
        if (resultCode != ResultCode.NON_OAUTH_ERROR && resultCode != ResultCode.COMPLETED && resultCode != ResultCode.DEVICE_REGISTRATION_REQUIRED && resultCode != ResultCode.BROKER_INSTALLATION_TRIGGERED) {
            return builder().resultCode(resultCode).build();
        }
        throw new IllegalArgumentException("Result code " + resultCode + " should be set via other factory methods");
    }

    @NonNull
    public static RawAuthorizationResult fromThrowable(@NonNull Throwable th2) {
        if (th2 != null) {
            if (!(th2 instanceof BaseException)) {
                RawAuthorizationResultBuilder resultCode = builder().resultCode(ResultCode.NON_OAUTH_ERROR);
                return resultCode.exception(new BaseException("unknown_error", "Unknown error with class: " + th2.getClass().getSimpleName(), th2)).build();
            }
            return fromException((BaseException) th2);
        }
        throw new NullPointerException("e is marked non-null but is null");
    }

    private static ResultCode getResultCodeFromFinalRedirectUri(@NonNull URI uri) {
        if (uri != null) {
            String str = TAG + "getResultCodeFromFinalRedirectUri";
            Map<String, String> parameters = UrlUtil.getParameters(uri);
            if ("msauth".equalsIgnoreCase(uri.getScheme())) {
                if (parameters.containsKey(AuthenticationConstants.AAD.APP_LINK_KEY)) {
                    Logger.info(str, "Return to caller with BROWSER_CODE_WAIT_FOR_BROKER_INSTALL, and waiting for result.");
                    return ResultCode.BROKER_INSTALLATION_TRIGGERED;
                } else if (AuthenticationConstants.AAD.DEVICE_REGISTRATION_REDIRECT_URI_HOSTNAME.equalsIgnoreCase(uri.getHost())) {
                    Logger.info(str, " Device needs to be registered, sending BROWSER_CODE_DEVICE_REGISTER");
                    return ResultCode.DEVICE_REGISTRATION_REQUIRED;
                }
            }
            if (StringUtil.equalsIgnoreCase(parameters.get("error_subcode"), "cancel")) {
                Logger.info(str, "User cancelled the session");
                return ResultCode.CANCELLED;
            }
            return ResultCode.COMPLETED;
        }
        throw new NullPointerException("uri is marked non-null but is null");
    }

    @NonNull
    public static PropertyBag toPropertyBag(@NonNull RawAuthorizationResult rawAuthorizationResult) {
        if (rawAuthorizationResult != null) {
            PropertyBag propertyBag = new PropertyBag();
            propertyBag.put(AuthenticationConstants.LocalBroadcasterFields.RESULT_CODE, Integer.valueOf(rawAuthorizationResult.mResultCode.mCode));
            propertyBag.put("com.microsoft.aad.adal:BrowserFinalUrl", rawAuthorizationResult.mAuthorizationFinalUri);
            propertyBag.put("com.microsoft.aad.adal:AuthenticationException", rawAuthorizationResult.mException);
            return propertyBag;
        }
        throw new NullPointerException("data is marked non-null but is null");
    }

    public URI getAuthorizationFinalUri() {
        return this.mAuthorizationFinalUri;
    }

    public BaseException getException() {
        return this.mException;
    }

    public ResultCode getResultCode() {
        return this.mResultCode;
    }
}
