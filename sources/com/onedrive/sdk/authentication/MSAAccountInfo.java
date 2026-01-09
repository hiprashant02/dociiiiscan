package com.onedrive.sdk.authentication;

import com.microsoft.services.msa.e;
import com.onedrive.sdk.logger.ILogger;
/* loaded from: classes3.dex */
public class MSAAccountInfo implements IAccountInfo {
    public static final String ONE_DRIVE_PERSONAL_SERVICE_ROOT = "https://api.onedrive.com/v1.0";
    private final MSAAuthenticator mAuthenticator;
    private final ILogger mLogger;
    private e mSession;

    public MSAAccountInfo(MSAAuthenticator mSAAuthenticator, e eVar, ILogger iLogger) {
        this.mAuthenticator = mSAAuthenticator;
        this.mSession = eVar;
        this.mLogger = iLogger;
    }

    @Override // com.onedrive.sdk.authentication.IAccountInfo
    public String getAccessToken() {
        return this.mSession.b();
    }

    @Override // com.onedrive.sdk.authentication.IAccountInfo
    public AccountType getAccountType() {
        return AccountType.MicrosoftAccount;
    }

    @Override // com.onedrive.sdk.authentication.IAccountInfo
    public String getServiceRoot() {
        return ONE_DRIVE_PERSONAL_SERVICE_ROOT;
    }

    @Override // com.onedrive.sdk.authentication.IAccountInfo
    public boolean isExpired() {
        return this.mSession.d();
    }

    @Override // com.onedrive.sdk.authentication.IAccountInfo
    public void refresh() {
        this.mLogger.logDebug("Refreshing access token...");
        this.mSession = ((MSAAccountInfo) this.mAuthenticator.loginSilent()).mSession;
    }
}
