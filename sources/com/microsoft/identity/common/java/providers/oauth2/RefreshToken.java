package com.microsoft.identity.common.java.providers.oauth2;

import com.microsoft.identity.common.java.dto.IRefreshTokenRecord;
/* loaded from: classes4.dex */
public abstract class RefreshToken implements IRefreshTokenRecord {
    private String mRawRefreshToken;
    private long mTokenReceivedTime;

    public RefreshToken(String str) {
        this.mRawRefreshToken = str;
    }

    public String getRefreshToken() {
        return this.mRawRefreshToken;
    }

    public long getTokenReceivedTime() {
        return this.mTokenReceivedTime;
    }

    protected void setRawRefreshToken(String str) {
        this.mRawRefreshToken = str;
    }

    protected void setTokenReceivedTime(long j10) {
        this.mTokenReceivedTime = j10;
    }

    public RefreshToken(TokenResponse tokenResponse) {
        this.mTokenReceivedTime = tokenResponse.getResponseReceivedTime();
        this.mRawRefreshToken = tokenResponse.getRefreshToken();
    }
}
