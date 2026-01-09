package com.microsoft.identity.common.java.commands;

import java.util.Map;
import lombok.NonNull;
import md.c;
/* loaded from: classes4.dex */
public class AcquirePrtSsoTokenResult {
    @c("accountAuthority")
    private final String mAccountAuthority;
    @c("accountName")
    private final String mAccountName;
    @c("ssoToken")
    private final String mCookieContent;
    @c("cookieName")
    private final String mCookieName;
    @c("error")
    private final String mError;
    @c("homeAccountId")
    private final String mHomeAccountId;
    @c("localAccountId")
    private final String mLocalAccountId;
    @NonNull
    @c("telemetry")
    private final Map<String, Object> mTelemetry;

    /* loaded from: classes4.dex */
    public static class AcquirePrtSsoTokenResultBuilder {
        private String accountAuthority;
        private String accountName;
        private String cookieContent;
        private String cookieName;
        private String error;
        private String homeAccountId;
        private String localAccountId;
        private Map<String, Object> telemetry;

        AcquirePrtSsoTokenResultBuilder() {
        }

        public AcquirePrtSsoTokenResultBuilder accountAuthority(String str) {
            this.accountAuthority = str;
            return this;
        }

        public AcquirePrtSsoTokenResultBuilder accountName(String str) {
            this.accountName = str;
            return this;
        }

        public AcquirePrtSsoTokenResult build() {
            return new AcquirePrtSsoTokenResult(this.homeAccountId, this.localAccountId, this.accountName, this.error, this.accountAuthority, this.cookieName, this.cookieContent, this.telemetry);
        }

        public AcquirePrtSsoTokenResultBuilder cookieContent(String str) {
            this.cookieContent = str;
            return this;
        }

        public AcquirePrtSsoTokenResultBuilder cookieName(String str) {
            this.cookieName = str;
            return this;
        }

        public AcquirePrtSsoTokenResultBuilder error(String str) {
            this.error = str;
            return this;
        }

        public AcquirePrtSsoTokenResultBuilder homeAccountId(String str) {
            this.homeAccountId = str;
            return this;
        }

        public AcquirePrtSsoTokenResultBuilder localAccountId(String str) {
            this.localAccountId = str;
            return this;
        }

        public AcquirePrtSsoTokenResultBuilder telemetry(@NonNull Map<String, Object> map) {
            if (map != null) {
                this.telemetry = map;
                return this;
            }
            throw new NullPointerException("telemetry is marked non-null but is null");
        }

        public String toString() {
            return "AcquirePrtSsoTokenResult.AcquirePrtSsoTokenResultBuilder(homeAccountId=" + this.homeAccountId + ", localAccountId=" + this.localAccountId + ", accountName=" + this.accountName + ", error=" + this.error + ", accountAuthority=" + this.accountAuthority + ", cookieName=" + this.cookieName + ", cookieContent=" + this.cookieContent + ", telemetry=" + this.telemetry + ")";
        }
    }

    AcquirePrtSsoTokenResult(String str, String str2, String str3, String str4, String str5, String str6, String str7, @NonNull Map<String, Object> map) {
        if (map != null) {
            this.mHomeAccountId = str;
            this.mLocalAccountId = str2;
            this.mAccountName = str3;
            this.mError = str4;
            this.mAccountAuthority = str5;
            this.mCookieName = str6;
            this.mCookieContent = str7;
            this.mTelemetry = map;
            return;
        }
        throw new NullPointerException("telemetry is marked non-null but is null");
    }

    public static AcquirePrtSsoTokenResultBuilder builder() {
        return new AcquirePrtSsoTokenResultBuilder();
    }

    public String getAccountAuthority() {
        return this.mAccountAuthority;
    }

    public String getAccountName() {
        return this.mAccountName;
    }

    public String getCookieContent() {
        return this.mCookieContent;
    }

    public String getCookieName() {
        return this.mCookieName;
    }

    public String getError() {
        return this.mError;
    }

    public String getHomeAccountId() {
        return this.mHomeAccountId;
    }

    public String getLocalAccountId() {
        return this.mLocalAccountId;
    }

    @NonNull
    public Map<String, Object> getTelemetry() {
        return this.mTelemetry;
    }
}
