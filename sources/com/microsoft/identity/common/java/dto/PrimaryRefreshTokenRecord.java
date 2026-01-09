package com.microsoft.identity.common.java.dto;

import com.microsoft.identity.common.java.dto.Credential;
import md.c;
/* loaded from: classes4.dex */
public class PrimaryRefreshTokenRecord extends Credential {
    @c(Credential.SerializedNames.EXPIRES_ON)
    private String mExpiresOn;
    @c("family_id")
    private String mFamilyId;
    @c(SerializedNames.PRT_PROTOCOL_VERSION)
    private String mPrtProtocolVersion;
    @c(SerializedNames.SESSION_KEY)
    private String mSessionKey;
    @c(SerializedNames.SESSION_KEY_ROLLING_DATE)
    private String mSessionKeyRollingDate;

    /* loaded from: classes4.dex */
    public static class SerializedNames extends Credential.SerializedNames {
        public static final String FAMILY_ID = "family_id";
        public static final String PRT_PROTOCOL_VERSION = "prt_protocol_version";
        public static final String SESSION_KEY = "session_key";
        public static final String SESSION_KEY_ROLLING_DATE = "session_key_rolling_date";
    }

    protected boolean canEqual(Object obj) {
        return obj instanceof PrimaryRefreshTokenRecord;
    }

    @Override // com.microsoft.identity.common.java.dto.Credential
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PrimaryRefreshTokenRecord)) {
            return false;
        }
        PrimaryRefreshTokenRecord primaryRefreshTokenRecord = (PrimaryRefreshTokenRecord) obj;
        if (!primaryRefreshTokenRecord.canEqual(this) || !super.equals(obj)) {
            return false;
        }
        String str = this.mFamilyId;
        String str2 = primaryRefreshTokenRecord.mFamilyId;
        if (str != null ? !str.equals(str2) : str2 != null) {
            return false;
        }
        String str3 = this.mExpiresOn;
        String str4 = primaryRefreshTokenRecord.mExpiresOn;
        if (str3 != null ? !str3.equals(str4) : str4 != null) {
            return false;
        }
        String str5 = this.mSessionKey;
        String str6 = primaryRefreshTokenRecord.mSessionKey;
        if (str5 != null ? !str5.equals(str6) : str6 != null) {
            return false;
        }
        String str7 = this.mPrtProtocolVersion;
        String str8 = primaryRefreshTokenRecord.mPrtProtocolVersion;
        if (str7 != null ? !str7.equals(str8) : str8 != null) {
            return false;
        }
        String str9 = this.mSessionKeyRollingDate;
        String str10 = primaryRefreshTokenRecord.mSessionKeyRollingDate;
        if (str9 != null ? str9.equals(str10) : str10 == null) {
            return true;
        }
        return false;
    }

    public String getExpiresOn() {
        return this.mExpiresOn;
    }

    public String getFamilyId() {
        return this.mFamilyId;
    }

    public String getPrtProtocolVersion() {
        return this.mPrtProtocolVersion;
    }

    public String getSessionKey() {
        return this.mSessionKey;
    }

    public String getSessionKeyRollingDate() {
        return this.mSessionKeyRollingDate;
    }

    @Override // com.microsoft.identity.common.java.dto.Credential
    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5 = super.hashCode();
        String str = this.mFamilyId;
        int i10 = hashCode5 * 59;
        int i11 = 43;
        if (str == null) {
            hashCode = 43;
        } else {
            hashCode = str.hashCode();
        }
        int i12 = i10 + hashCode;
        String str2 = this.mExpiresOn;
        int i13 = i12 * 59;
        if (str2 == null) {
            hashCode2 = 43;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i14 = i13 + hashCode2;
        String str3 = this.mSessionKey;
        int i15 = i14 * 59;
        if (str3 == null) {
            hashCode3 = 43;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i16 = i15 + hashCode3;
        String str4 = this.mPrtProtocolVersion;
        int i17 = i16 * 59;
        if (str4 == null) {
            hashCode4 = 43;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i18 = i17 + hashCode4;
        String str5 = this.mSessionKeyRollingDate;
        int i19 = i18 * 59;
        if (str5 != null) {
            i11 = str5.hashCode();
        }
        return i19 + i11;
    }

    public boolean isExpired(String str) {
        return Long.parseLong(str) * 1000 < System.currentTimeMillis();
    }

    public void setExpiresOn(String str) {
        this.mExpiresOn = str;
    }

    public void setFamilyId(String str) {
        this.mFamilyId = str;
    }

    public void setPrtProtocolVersion(String str) {
        this.mPrtProtocolVersion = str;
    }

    public void setSessionKey(String str) {
        this.mSessionKey = str;
    }

    public void setSessionKeyRollingDate(String str) {
        this.mSessionKeyRollingDate = str;
    }

    @Override // com.microsoft.identity.common.java.dto.AccountCredentialBase
    public String toString() {
        return "PrimaryRefreshTokenRecord{mFamilyId='" + this.mFamilyId + "', mExpiresOn='" + this.mExpiresOn + "', mSessionKey='" + this.mSessionKey + "', mPrtProtocolVersion='" + this.mPrtProtocolVersion + "', mSessionKeyRollingDate='" + this.mSessionKeyRollingDate + "'} " + super.toString();
    }

    @Override // com.microsoft.identity.common.java.dto.Credential
    public boolean isExpired() {
        return isExpired(getExpiresOn());
    }
}
