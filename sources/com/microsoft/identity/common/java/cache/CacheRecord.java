package com.microsoft.identity.common.java.cache;

import com.microsoft.identity.common.java.dto.AccessTokenRecord;
import com.microsoft.identity.common.java.dto.AccountRecord;
import com.microsoft.identity.common.java.dto.IdTokenRecord;
import com.microsoft.identity.common.java.dto.RefreshTokenRecord;
import lombok.NonNull;
/* loaded from: classes4.dex */
public final class CacheRecord implements ICacheRecord {
    private final AccessTokenRecord mAccessToken;
    @NonNull
    private final AccountRecord mAccount;
    private final IdTokenRecord mIdToken;
    private final RefreshTokenRecord mRefreshToken;
    private final IdTokenRecord mV1IdToken;

    /* loaded from: classes4.dex */
    public static class CacheRecordBuilder {
        private AccessTokenRecord accessToken;
        private AccountRecord account;
        private IdTokenRecord idToken;
        private RefreshTokenRecord refreshToken;
        private IdTokenRecord v1IdToken;

        CacheRecordBuilder() {
        }

        public CacheRecordBuilder accessToken(AccessTokenRecord accessTokenRecord) {
            this.accessToken = accessTokenRecord;
            return this;
        }

        public CacheRecordBuilder account(@NonNull AccountRecord accountRecord) {
            if (accountRecord != null) {
                this.account = accountRecord;
                return this;
            }
            throw new NullPointerException("account is marked non-null but is null");
        }

        public CacheRecord build() {
            return new CacheRecord(this.account, this.accessToken, this.refreshToken, this.idToken, this.v1IdToken);
        }

        public CacheRecordBuilder idToken(IdTokenRecord idTokenRecord) {
            this.idToken = idTokenRecord;
            return this;
        }

        @Deprecated
        public CacheRecordBuilder mAccount(@NonNull AccountRecord accountRecord) {
            if (accountRecord != null) {
                this.account = accountRecord;
                return this;
            }
            throw new NullPointerException("The account record for a CacheRecord may not be null");
        }

        public CacheRecordBuilder refreshToken(RefreshTokenRecord refreshTokenRecord) {
            this.refreshToken = refreshTokenRecord;
            return this;
        }

        public String toString() {
            return "CacheRecord.CacheRecordBuilder(account=" + this.account + ", accessToken=" + this.accessToken + ", refreshToken=" + this.refreshToken + ", idToken=" + this.idToken + ", v1IdToken=" + this.v1IdToken + ")";
        }

        public CacheRecordBuilder v1IdToken(IdTokenRecord idTokenRecord) {
            this.v1IdToken = idTokenRecord;
            return this;
        }
    }

    CacheRecord(@NonNull AccountRecord accountRecord, AccessTokenRecord accessTokenRecord, RefreshTokenRecord refreshTokenRecord, IdTokenRecord idTokenRecord, IdTokenRecord idTokenRecord2) {
        if (accountRecord != null) {
            this.mAccount = accountRecord;
            this.mAccessToken = accessTokenRecord;
            this.mRefreshToken = refreshTokenRecord;
            this.mIdToken = idTokenRecord;
            this.mV1IdToken = idTokenRecord2;
            return;
        }
        throw new NullPointerException("account is marked non-null but is null");
    }

    public static CacheRecordBuilder builder() {
        return new CacheRecordBuilder();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || CacheRecord.class != obj.getClass()) {
            return false;
        }
        CacheRecord cacheRecord = (CacheRecord) obj;
        AccountRecord accountRecord = this.mAccount;
        if (accountRecord == null ? cacheRecord.mAccount != null : !accountRecord.equals(cacheRecord.mAccount)) {
            return false;
        }
        AccessTokenRecord accessTokenRecord = this.mAccessToken;
        if (accessTokenRecord == null ? cacheRecord.mAccessToken != null : !accessTokenRecord.equals(cacheRecord.mAccessToken)) {
            return false;
        }
        RefreshTokenRecord refreshTokenRecord = this.mRefreshToken;
        if (refreshTokenRecord == null ? cacheRecord.mRefreshToken != null : !refreshTokenRecord.equals(cacheRecord.mRefreshToken)) {
            return false;
        }
        IdTokenRecord idTokenRecord = this.mIdToken;
        IdTokenRecord idTokenRecord2 = cacheRecord.mIdToken;
        if (idTokenRecord != null) {
            return idTokenRecord.equals(idTokenRecord2);
        }
        if (idTokenRecord2 == null) {
            return true;
        }
        return false;
    }

    @Override // com.microsoft.identity.common.java.cache.ICacheRecord
    public AccessTokenRecord getAccessToken() {
        return this.mAccessToken;
    }

    @Override // com.microsoft.identity.common.java.cache.ICacheRecord
    @NonNull
    public AccountRecord getAccount() {
        return this.mAccount;
    }

    @Override // com.microsoft.identity.common.java.cache.ICacheRecord
    public IdTokenRecord getIdToken() {
        return this.mIdToken;
    }

    @Override // com.microsoft.identity.common.java.cache.ICacheRecord
    public RefreshTokenRecord getRefreshToken() {
        return this.mRefreshToken;
    }

    @Override // com.microsoft.identity.common.java.cache.ICacheRecord
    public IdTokenRecord getV1IdToken() {
        return this.mV1IdToken;
    }

    public int hashCode() {
        int i10;
        int i11;
        int i12;
        AccountRecord accountRecord = this.mAccount;
        int i13 = 0;
        if (accountRecord != null) {
            i10 = accountRecord.hashCode();
        } else {
            i10 = 0;
        }
        int i14 = i10 * 31;
        AccessTokenRecord accessTokenRecord = this.mAccessToken;
        if (accessTokenRecord != null) {
            i11 = accessTokenRecord.hashCode();
        } else {
            i11 = 0;
        }
        int i15 = (i14 + i11) * 31;
        RefreshTokenRecord refreshTokenRecord = this.mRefreshToken;
        if (refreshTokenRecord != null) {
            i12 = refreshTokenRecord.hashCode();
        } else {
            i12 = 0;
        }
        int i16 = (i15 + i12) * 31;
        IdTokenRecord idTokenRecord = this.mIdToken;
        if (idTokenRecord != null) {
            i13 = idTokenRecord.hashCode();
        }
        return i16 + i13;
    }

    public String toString() {
        return "CacheRecord(mAccount=" + getAccount() + ", mAccessToken=" + getAccessToken() + ", mRefreshToken=" + getRefreshToken() + ", mIdToken=" + getIdToken() + ", mV1IdToken=" + getV1IdToken() + ")";
    }
}
