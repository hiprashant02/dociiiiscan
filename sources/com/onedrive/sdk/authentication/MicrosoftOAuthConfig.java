package com.onedrive.sdk.authentication;

import android.net.Uri;
import com.microsoft.services.msa.h;
/* loaded from: classes3.dex */
class MicrosoftOAuthConfig implements h {
    public static final String HTTPS_LOGIN_LIVE_COM = "https://login.microsoftonline.com/common/oauth2/";
    private final Uri mOAuthAuthorizeUri = Uri.parse("https://login.microsoftonline.com/common/oauth2/authorize");
    private final Uri mOAuthDesktopUri = Uri.parse("https://login.microsoftonline.com/common/oauth2/desktop");
    private final Uri mOAuthLogoutUri = Uri.parse("https://login.microsoftonline.com/common/oauth2/logout");
    private final Uri mOAuthTokenUri = Uri.parse("https://login.microsoftonline.com/common/oauth2/token");

    @Override // com.microsoft.services.msa.h
    public Uri getAuthorizeUri() {
        return this.mOAuthAuthorizeUri;
    }

    @Override // com.microsoft.services.msa.h
    public Uri getDesktopUri() {
        return this.mOAuthDesktopUri;
    }

    @Override // com.microsoft.services.msa.h
    public Uri getLogoutUri() {
        return this.mOAuthLogoutUri;
    }

    @Override // com.microsoft.services.msa.h
    public Uri getTokenUri() {
        return this.mOAuthTokenUri;
    }
}
