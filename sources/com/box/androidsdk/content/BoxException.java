package com.box.androidsdk.content;

import com.box.androidsdk.content.models.BoxError;
import com.microsoft.identity.common.java.exception.ErrorStrings;
import java.net.ConnectException;
import java.net.UnknownHostException;
import javax.net.ssl.SSLException;
/* loaded from: classes.dex */
public class BoxException extends Exception {

    /* renamed from: a  reason: collision with root package name */
    private final int f9283a;

    /* renamed from: b  reason: collision with root package name */
    private String f9284b;

    /* renamed from: c  reason: collision with root package name */
    private com.box.androidsdk.content.requests.b f9285c;

    /* loaded from: classes.dex */
    public static class CacheImplementationNotFound extends BoxException {
        public CacheImplementationNotFound() {
            super("");
        }
    }

    /* loaded from: classes.dex */
    public static class CacheResultUnavailable extends BoxException {
        public CacheResultUnavailable() {
            super("");
        }
    }

    @Deprecated
    /* loaded from: classes.dex */
    public static class CacheResultUnavilable extends BoxException {
        public CacheResultUnavilable() {
            super("");
        }
    }

    /* loaded from: classes.dex */
    public static class CorruptedContentException extends BoxException {
    }

    /* loaded from: classes.dex */
    public static class DownloadSSLException extends BoxException {
        @Override // com.box.androidsdk.content.BoxException
        public ErrorType c() {
            if (getCause() instanceof SSLException) {
                return ErrorType.NETWORK_ERROR;
            }
            return super.c();
        }
    }

    /* loaded from: classes.dex */
    public enum ErrorType {
        INVALID_GRANT_TOKEN_EXPIRED("invalid_grant", 400),
        INVALID_GRANT_INVALID_TOKEN("invalid_grant", 400),
        ACCOUNT_DEACTIVATED("account_deactivated", 400),
        ACCESS_DENIED("access_denied", 403),
        INVALID_REQUEST("invalid_request", 400),
        INVALID_CLIENT(ErrorStrings.INVALID_CLIENT, 400),
        PASSWORD_RESET_REQUIRED("password_reset_required", 400),
        TERMS_OF_SERVICE_REQUIRED("terms_of_service_required", 400),
        NO_CREDIT_CARD_TRIAL_ENDED("no_credit_card_trial_ended", 400),
        TEMPORARILY_UNAVAILABLE("temporarily_unavailable", 429),
        SERVICE_BLOCKED("service_blocked", 400),
        SERVICE_BLOCKED_2("service_blocked", 403),
        UNAUTHORIZED_DEVICE("unauthorized_device", 400),
        GRACE_PERIOD_EXPIRED("grace_period_expired", 403),
        NETWORK_ERROR("bad_connection_network_error", 0),
        LOCATION_BLOCKED("access_from_location_blocked", 403),
        IP_BLOCKED("error_access_from_ip_not_allowed", 403),
        UNAUTHORIZED("unauthorized", 401),
        NEW_OWNER_NOT_COLLABORATOR("new_owner_not_collaborator", 400),
        INTERNAL_ERROR("internal_server_error", 500),
        CORRUPTED_FILE_TRANSFER("file corrupted", 0),
        OTHER("", 0);
        
        private final int mStatusCode;
        private final String mValue;

        ErrorType(String str, int i10) {
            this.mValue = str;
            this.mStatusCode = i10;
        }

        public static ErrorType fromErrorInfo(String str, int i10) {
            ErrorType[] values;
            if (i10 == 500) {
                return INTERNAL_ERROR;
            }
            for (ErrorType errorType : values()) {
                if (errorType.mStatusCode == i10 && errorType.mValue.equals(str)) {
                    return errorType;
                }
            }
            return OTHER;
        }
    }

    /* loaded from: classes.dex */
    public static class MaxAttemptsExceeded extends BoxException {

        /* renamed from: d  reason: collision with root package name */
        private final int f9286d;

        public MaxAttemptsExceeded(String str, int i10, com.box.androidsdk.content.requests.b bVar) {
            super(str + i10, bVar);
            this.f9286d = i10;
        }
    }

    /* loaded from: classes.dex */
    public static class RateLimitAttemptsExceeded extends MaxAttemptsExceeded {
        public RateLimitAttemptsExceeded(String str, int i10, com.box.androidsdk.content.requests.b bVar) {
            super(str, i10, bVar);
        }
    }

    /* loaded from: classes.dex */
    public static class RefreshFailure extends BoxException {

        /* renamed from: d  reason: collision with root package name */
        private static final ErrorType[] f9287d = {ErrorType.INVALID_GRANT_INVALID_TOKEN, ErrorType.INVALID_GRANT_TOKEN_EXPIRED, ErrorType.ACCESS_DENIED, ErrorType.NO_CREDIT_CARD_TRIAL_ENDED, ErrorType.SERVICE_BLOCKED, ErrorType.SERVICE_BLOCKED_2, ErrorType.INVALID_CLIENT, ErrorType.UNAUTHORIZED_DEVICE, ErrorType.GRACE_PERIOD_EXPIRED, ErrorType.UNAUTHORIZED, ErrorType.ACCOUNT_DEACTIVATED};

        public RefreshFailure(BoxException boxException) {
            super(boxException.getMessage(), boxException.f9283a, boxException.d(), boxException);
        }

        public boolean g() {
            ErrorType c10 = c();
            for (ErrorType errorType : f9287d) {
                if (c10 == errorType) {
                    return true;
                }
            }
            return false;
        }
    }

    public BoxException(String str) {
        super(str);
        this.f9283a = 0;
        this.f9285c = null;
        this.f9284b = null;
    }

    private static Throwable f(Throwable th2) {
        if (th2 instanceof BoxException) {
            return th2.getCause();
        }
        return th2;
    }

    public BoxError b() {
        try {
            BoxError boxError = new BoxError();
            boxError.createFromJson(d());
            return boxError;
        } catch (Exception unused) {
            return null;
        }
    }

    public ErrorType c() {
        String str;
        if (!(getCause() instanceof UnknownHostException) && !(getCause() instanceof ConnectException)) {
            if (this instanceof CorruptedContentException) {
                return ErrorType.CORRUPTED_FILE_TRANSFER;
            }
            BoxError b10 = b();
            if (b10 != null) {
                str = b10.getError();
            } else {
                str = null;
            }
            return ErrorType.fromErrorInfo(str, e());
        }
        return ErrorType.NETWORK_ERROR;
    }

    public String d() {
        return this.f9284b;
    }

    public int e() {
        return this.f9283a;
    }

    public BoxException(String str, com.box.androidsdk.content.requests.b bVar) {
        super(str, null);
        this.f9285c = bVar;
        if (bVar != null) {
            this.f9283a = bVar.c();
        } else {
            this.f9283a = 0;
        }
        try {
            this.f9284b = bVar.d();
        } catch (Exception unused) {
            this.f9284b = null;
        }
    }

    public BoxException(String str, Throwable th2) {
        super(str, f(th2));
        this.f9283a = 0;
        this.f9284b = null;
    }

    public BoxException(String str, int i10, String str2, Throwable th2) {
        super(str, f(th2));
        this.f9283a = i10;
        this.f9284b = str2;
    }
}
