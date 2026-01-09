package com.microsoft.identity.common.java.dto;

import com.microsoft.identity.common.java.dto.Credential;
import java.util.Calendar;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import md.c;
/* loaded from: classes4.dex */
public class AccessTokenRecord extends Credential {
    @c(alternate = {SerializedNames.ACCESS_TOKEN_TYPE}, value = "token_type")
    private String mAccessTokenType;
    @c(SerializedNames.APPLICATION_IDENTIFIER)
    private String mApplicationIdentifier;
    @c("authority")
    private String mAuthority;
    @c(Credential.SerializedNames.EXPIRES_ON)
    private String mExpiresOn;
    @c(SerializedNames.EXTENDED_EXPIRES_ON)
    private String mExtendedExpiresOn;
    @c("kid")
    private String mKid;
    @c(SerializedNames.MAM_ENROLLMENT_IDENTIFIER)
    private String mMamEnrollmentIdentifier;
    @c("realm")
    private String mRealm;
    @c(SerializedNames.REFRESH_ON)
    private String mRefreshOn;
    @c(SerializedNames.REQUESTED_CLAIMS)
    private String mRequestedClaims;
    @c("target")
    private String mTarget;

    /* loaded from: classes4.dex */
    public static class SerializedNames extends Credential.SerializedNames {
        @Deprecated
        public static final String ACCESS_TOKEN_TYPE = "access_token_type";
        public static final String APPLICATION_IDENTIFIER = "application_identifier";
        public static final String AUTHORITY = "authority";
        public static final String EXTENDED_EXPIRES_ON = "extended_expires_on";
        public static final String KID = "kid";
        public static final String MAM_ENROLLMENT_IDENTIFIER = "mam_enrollment_identifier";
        public static final String REALM = "realm";
        public static final String REFRESH_ON = "refresh_on";
        public static final String REQUESTED_CLAIMS = "requested_claims";
        public static final String TARGET = "target";
        public static final String TOKEN_TYPE = "token_type";
    }

    private boolean isExpired(String str) {
        return new Date(TimeUnit.SECONDS.toMillis(Long.parseLong(str))).before(Calendar.getInstance().getTime());
    }

    protected boolean canEqual(Object obj) {
        return obj instanceof AccessTokenRecord;
    }

    @Override // com.microsoft.identity.common.java.dto.Credential
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AccessTokenRecord)) {
            return false;
        }
        AccessTokenRecord accessTokenRecord = (AccessTokenRecord) obj;
        if (!accessTokenRecord.canEqual(this) || !super.equals(obj)) {
            return false;
        }
        String str = this.mRequestedClaims;
        String str2 = accessTokenRecord.mRequestedClaims;
        if (str != null ? !str.equals(str2) : str2 != null) {
            return false;
        }
        String str3 = this.mKid;
        String str4 = accessTokenRecord.mKid;
        if (str3 != null ? !str3.equals(str4) : str4 != null) {
            return false;
        }
        String str5 = this.mAccessTokenType;
        String str6 = accessTokenRecord.mAccessTokenType;
        if (str5 != null ? !str5.equals(str6) : str6 != null) {
            return false;
        }
        String str7 = this.mAuthority;
        String str8 = accessTokenRecord.mAuthority;
        if (str7 != null ? !str7.equals(str8) : str8 != null) {
            return false;
        }
        String str9 = this.mExtendedExpiresOn;
        String str10 = accessTokenRecord.mExtendedExpiresOn;
        if (str9 != null ? !str9.equals(str10) : str10 != null) {
            return false;
        }
        String str11 = this.mRealm;
        String str12 = accessTokenRecord.mRealm;
        if (str11 != null ? !str11.equals(str12) : str12 != null) {
            return false;
        }
        String str13 = this.mTarget;
        String str14 = accessTokenRecord.mTarget;
        if (str13 != null ? !str13.equals(str14) : str14 != null) {
            return false;
        }
        String str15 = this.mExpiresOn;
        String str16 = accessTokenRecord.mExpiresOn;
        if (str15 != null ? !str15.equals(str16) : str16 != null) {
            return false;
        }
        String str17 = this.mRefreshOn;
        String str18 = accessTokenRecord.mRefreshOn;
        if (str17 != null ? !str17.equals(str18) : str18 != null) {
            return false;
        }
        String str19 = this.mApplicationIdentifier;
        String str20 = accessTokenRecord.mApplicationIdentifier;
        if (str19 != null ? !str19.equals(str20) : str20 != null) {
            return false;
        }
        String str21 = this.mMamEnrollmentIdentifier;
        String str22 = accessTokenRecord.mMamEnrollmentIdentifier;
        if (str21 != null ? str21.equals(str22) : str22 == null) {
            return true;
        }
        return false;
    }

    public String getAccessTokenType() {
        return this.mAccessTokenType;
    }

    public String getApplicationIdentifier() {
        return this.mApplicationIdentifier;
    }

    public String getAuthority() {
        return this.mAuthority;
    }

    public String getExpiresOn() {
        return this.mExpiresOn;
    }

    public String getExtendedExpiresOn() {
        return this.mExtendedExpiresOn;
    }

    public String getKid() {
        return this.mKid;
    }

    public String getMamEnrollmentIdentifier() {
        return this.mMamEnrollmentIdentifier;
    }

    public String getRealm() {
        return this.mRealm;
    }

    public String getRefreshOn() {
        return this.mRefreshOn;
    }

    public String getRequestedClaims() {
        return this.mRequestedClaims;
    }

    public String getTarget() {
        return this.mTarget;
    }

    @Override // com.microsoft.identity.common.java.dto.Credential
    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int hashCode7;
        int hashCode8;
        int hashCode9;
        int hashCode10;
        int hashCode11 = super.hashCode();
        String str = this.mRequestedClaims;
        int i10 = hashCode11 * 59;
        int i11 = 43;
        if (str == null) {
            hashCode = 43;
        } else {
            hashCode = str.hashCode();
        }
        int i12 = i10 + hashCode;
        String str2 = this.mKid;
        int i13 = i12 * 59;
        if (str2 == null) {
            hashCode2 = 43;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i14 = i13 + hashCode2;
        String str3 = this.mAccessTokenType;
        int i15 = i14 * 59;
        if (str3 == null) {
            hashCode3 = 43;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i16 = i15 + hashCode3;
        String str4 = this.mAuthority;
        int i17 = i16 * 59;
        if (str4 == null) {
            hashCode4 = 43;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i18 = i17 + hashCode4;
        String str5 = this.mExtendedExpiresOn;
        int i19 = i18 * 59;
        if (str5 == null) {
            hashCode5 = 43;
        } else {
            hashCode5 = str5.hashCode();
        }
        int i20 = i19 + hashCode5;
        String str6 = this.mRealm;
        int i21 = i20 * 59;
        if (str6 == null) {
            hashCode6 = 43;
        } else {
            hashCode6 = str6.hashCode();
        }
        int i22 = i21 + hashCode6;
        String str7 = this.mTarget;
        int i23 = i22 * 59;
        if (str7 == null) {
            hashCode7 = 43;
        } else {
            hashCode7 = str7.hashCode();
        }
        int i24 = i23 + hashCode7;
        String str8 = this.mExpiresOn;
        int i25 = i24 * 59;
        if (str8 == null) {
            hashCode8 = 43;
        } else {
            hashCode8 = str8.hashCode();
        }
        int i26 = i25 + hashCode8;
        String str9 = this.mRefreshOn;
        int i27 = i26 * 59;
        if (str9 == null) {
            hashCode9 = 43;
        } else {
            hashCode9 = str9.hashCode();
        }
        int i28 = i27 + hashCode9;
        String str10 = this.mApplicationIdentifier;
        int i29 = i28 * 59;
        if (str10 == null) {
            hashCode10 = 43;
        } else {
            hashCode10 = str10.hashCode();
        }
        int i30 = i29 + hashCode10;
        String str11 = this.mMamEnrollmentIdentifier;
        int i31 = i30 * 59;
        if (str11 != null) {
            i11 = str11.hashCode();
        }
        return i31 + i11;
    }

    public boolean refreshOnIsActive() {
        return !getExpiresOn().equals(getRefreshOn());
    }

    public void setAccessTokenType(String str) {
        this.mAccessTokenType = str;
    }

    public void setApplicationIdentifier(String str) {
        this.mApplicationIdentifier = str;
    }

    public void setAuthority(String str) {
        this.mAuthority = str;
    }

    public void setExpiresOn(String str) {
        this.mExpiresOn = str;
    }

    public void setExtendedExpiresOn(String str) {
        this.mExtendedExpiresOn = str;
    }

    public void setKid(String str) {
        this.mKid = str;
    }

    public void setMamEnrollmentIdentifier(String str) {
        this.mMamEnrollmentIdentifier = str;
    }

    public void setRealm(String str) {
        this.mRealm = str;
    }

    public void setRefreshOn(String str) {
        this.mRefreshOn = str;
    }

    public void setRequestedClaims(String str) {
        this.mRequestedClaims = str;
    }

    public void setTarget(String str) {
        this.mTarget = str;
    }

    public boolean shouldRefresh() {
        String refreshOn = getRefreshOn();
        if (refreshOn != null && !refreshOn.isEmpty()) {
            return isExpired(refreshOn);
        }
        return isExpired();
    }

    @Override // com.microsoft.identity.common.java.dto.Credential
    public boolean isExpired() {
        return isExpired(getExpiresOn());
    }
}
