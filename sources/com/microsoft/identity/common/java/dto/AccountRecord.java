package com.microsoft.identity.common.java.dto;

import md.c;
/* loaded from: classes4.dex */
public class AccountRecord extends AccountCredentialBase implements IAccountRecord {
    @c(SerializedNames.ALTERNATIVE_ACCOUNT_ID)
    private String mAlternativeAccountId;
    @c(SerializedNames.AUTHORITY_TYPE)
    private String mAuthorityType;
    @c("avatar_url")
    private String mAvatarUrl;
    @c("client_info")
    private String mClientInfo;
    @c("environment")
    private String mEnvironment;
    @c("family_name")
    private String mFamilyName;
    @c(SerializedNames.FIRST_NAME)
    private String mFirstName;
    @c("home_account_id")
    private String mHomeAccountId;
    @c(SerializedNames.LOCAL_ACCOUNT_ID)
    private String mLocalAccountId;
    @c("middle_name")
    private String mMiddleName;
    @c("name")
    private String mName;
    @c("realm")
    private String mRealm;
    @c("username")
    private String mUsername;

    /* loaded from: classes4.dex */
    public static class SerializedNames {
        public static final String ALTERNATIVE_ACCOUNT_ID = "alternative_account_id";
        public static final String AUTHORITY_TYPE = "authority_type";
        public static final String AVATAR_URL = "avatar_url";
        public static final String CLIENT_INFO = "client_info";
        public static final String ENVIRONMENT = "environment";
        public static final String FAMILY_NAME = "family_name";
        public static final String FIRST_NAME = "first_name";
        public static final String HOME_ACCOUNT_ID = "home_account_id";
        public static final String LOCAL_ACCOUNT_ID = "local_account_id";
        public static final String MIDDLE_NAME = "middle_name";
        public static final String NAME = "name";
        public static final String REALM = "realm";
        public static final String USERNAME = "username";
    }

    public AccountRecord() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AccountRecord accountRecord = (AccountRecord) obj;
        String str = this.mHomeAccountId;
        if (str == null ? accountRecord.mHomeAccountId != null : !str.equals(accountRecord.mHomeAccountId)) {
            return false;
        }
        String str2 = this.mEnvironment;
        if (str2 == null ? accountRecord.mEnvironment != null : !str2.equals(accountRecord.mEnvironment)) {
            return false;
        }
        String str3 = this.mRealm;
        if (str3 == null ? accountRecord.mRealm != null : !str3.equals(accountRecord.mRealm)) {
            return false;
        }
        String str4 = this.mLocalAccountId;
        if (str4 == null ? accountRecord.mLocalAccountId != null : !str4.equals(accountRecord.mLocalAccountId)) {
            return false;
        }
        String str5 = this.mUsername;
        if (str5 == null ? accountRecord.mUsername != null : !str5.equals(accountRecord.mUsername)) {
            return false;
        }
        String str6 = this.mAuthorityType;
        if (str6 == null ? accountRecord.mAuthorityType != null : !str6.equals(accountRecord.mAuthorityType)) {
            return false;
        }
        String str7 = this.mAlternativeAccountId;
        if (str7 == null ? accountRecord.mAlternativeAccountId != null : !str7.equals(accountRecord.mAlternativeAccountId)) {
            return false;
        }
        String str8 = this.mFirstName;
        if (str8 == null ? accountRecord.mFirstName != null : !str8.equals(accountRecord.mFirstName)) {
            return false;
        }
        String str9 = this.mFamilyName;
        if (str9 == null ? accountRecord.mFamilyName != null : !str9.equals(accountRecord.mFamilyName)) {
            return false;
        }
        String str10 = this.mAvatarUrl;
        String str11 = accountRecord.mAvatarUrl;
        if (str10 != null) {
            return str10.equals(str11);
        }
        if (str11 == null) {
            return true;
        }
        return false;
    }

    @Override // com.microsoft.identity.common.java.dto.IAccountRecord
    public String getAlternativeAccountId() {
        return this.mAlternativeAccountId;
    }

    @Override // com.microsoft.identity.common.java.dto.IAccountRecord
    public String getAuthorityType() {
        return this.mAuthorityType;
    }

    @Override // com.microsoft.identity.common.java.dto.IAccountRecord
    public String getAvatarUrl() {
        return this.mAvatarUrl;
    }

    @Override // com.microsoft.identity.common.java.dto.IAccountRecord
    public String getClientInfo() {
        return this.mClientInfo;
    }

    @Override // com.microsoft.identity.common.java.dto.IAccountRecord
    public String getEnvironment() {
        return this.mEnvironment;
    }

    @Override // com.microsoft.identity.common.java.dto.IAccountRecord
    public String getFamilyName() {
        return this.mFamilyName;
    }

    @Override // com.microsoft.identity.common.java.dto.IAccountRecord
    public String getFirstName() {
        return this.mFirstName;
    }

    @Override // com.microsoft.identity.common.java.dto.IAccountRecord
    public String getHomeAccountId() {
        return this.mHomeAccountId;
    }

    @Override // com.microsoft.identity.common.java.dto.IAccountRecord
    public String getLocalAccountId() {
        return this.mLocalAccountId;
    }

    @Override // com.microsoft.identity.common.java.dto.IAccountRecord
    public String getMiddleName() {
        return this.mMiddleName;
    }

    @Override // com.microsoft.identity.common.java.dto.IAccountRecord
    public String getName() {
        return this.mName;
    }

    @Override // com.microsoft.identity.common.java.dto.IAccountRecord
    public String getRealm() {
        return this.mRealm;
    }

    @Override // com.microsoft.identity.common.java.dto.IAccountRecord
    public String getUsername() {
        return this.mUsername;
    }

    public int hashCode() {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        String str = this.mHomeAccountId;
        int i19 = 0;
        if (str != null) {
            i10 = str.hashCode();
        } else {
            i10 = 0;
        }
        int i20 = i10 * 31;
        String str2 = this.mEnvironment;
        if (str2 != null) {
            i11 = str2.hashCode();
        } else {
            i11 = 0;
        }
        int i21 = (i20 + i11) * 31;
        String str3 = this.mRealm;
        if (str3 != null) {
            i12 = str3.hashCode();
        } else {
            i12 = 0;
        }
        int i22 = (i21 + i12) * 31;
        String str4 = this.mLocalAccountId;
        if (str4 != null) {
            i13 = str4.hashCode();
        } else {
            i13 = 0;
        }
        int i23 = (i22 + i13) * 31;
        String str5 = this.mUsername;
        if (str5 != null) {
            i14 = str5.hashCode();
        } else {
            i14 = 0;
        }
        int i24 = (i23 + i14) * 31;
        String str6 = this.mAuthorityType;
        if (str6 != null) {
            i15 = str6.hashCode();
        } else {
            i15 = 0;
        }
        int i25 = (i24 + i15) * 31;
        String str7 = this.mAlternativeAccountId;
        if (str7 != null) {
            i16 = str7.hashCode();
        } else {
            i16 = 0;
        }
        int i26 = (i25 + i16) * 31;
        String str8 = this.mFirstName;
        if (str8 != null) {
            i17 = str8.hashCode();
        } else {
            i17 = 0;
        }
        int i27 = (i26 + i17) * 31;
        String str9 = this.mFamilyName;
        if (str9 != null) {
            i18 = str9.hashCode();
        } else {
            i18 = 0;
        }
        int i28 = (i27 + i18) * 31;
        String str10 = this.mAvatarUrl;
        if (str10 != null) {
            i19 = str10.hashCode();
        }
        return i28 + i19;
    }

    public void setAlternativeAccountId(String str) {
        this.mAlternativeAccountId = str;
    }

    public void setAuthorityType(String str) {
        this.mAuthorityType = str;
    }

    public void setAvatarUrl(String str) {
        this.mAvatarUrl = str;
    }

    public void setClientInfo(String str) {
        this.mClientInfo = str;
    }

    public void setEnvironment(String str) {
        this.mEnvironment = str;
    }

    public void setFamilyName(String str) {
        this.mFamilyName = str;
    }

    public void setFirstName(String str) {
        this.mFirstName = str;
    }

    public void setHomeAccountId(String str) {
        this.mHomeAccountId = str;
    }

    public void setLocalAccountId(String str) {
        this.mLocalAccountId = str;
    }

    public void setMiddleName(String str) {
        this.mMiddleName = str;
    }

    public void setName(String str) {
        this.mName = str;
    }

    public void setRealm(String str) {
        this.mRealm = str;
    }

    public void setUsername(String str) {
        this.mUsername = str;
    }

    public AccountRecord(IAccountRecord iAccountRecord) {
        setHomeAccountId(iAccountRecord.getHomeAccountId());
        setEnvironment(iAccountRecord.getEnvironment());
        setRealm(iAccountRecord.getRealm());
        setLocalAccountId(iAccountRecord.getLocalAccountId());
        setUsername(iAccountRecord.getUsername());
        setAuthorityType(iAccountRecord.getAuthorityType());
        setClientInfo(iAccountRecord.getClientInfo());
        setAlternativeAccountId(iAccountRecord.getAlternativeAccountId());
        setFirstName(iAccountRecord.getFirstName());
        setFamilyName(iAccountRecord.getFamilyName());
        setMiddleName(iAccountRecord.getMiddleName());
        setName(iAccountRecord.getName());
        setAvatarUrl(iAccountRecord.getAvatarUrl());
        if (iAccountRecord instanceof AccountCredentialBase) {
            setAdditionalFields(((AccountCredentialBase) iAccountRecord).getAdditionalFields());
        }
    }
}
