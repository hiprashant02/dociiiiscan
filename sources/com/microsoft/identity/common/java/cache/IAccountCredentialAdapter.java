package com.microsoft.identity.common.java.cache;

import com.microsoft.identity.common.java.BaseAccount;
import com.microsoft.identity.common.java.commands.parameters.TokenCommandParameters;
import com.microsoft.identity.common.java.dto.AccessTokenRecord;
import com.microsoft.identity.common.java.dto.AccountRecord;
import com.microsoft.identity.common.java.dto.IdTokenRecord;
import com.microsoft.identity.common.java.dto.RefreshTokenRecord;
import com.microsoft.identity.common.java.providers.oauth2.AuthorizationRequest;
import com.microsoft.identity.common.java.providers.oauth2.OAuth2Strategy;
import com.microsoft.identity.common.java.providers.oauth2.RefreshToken;
import com.microsoft.identity.common.java.providers.oauth2.TokenResponse;
import com.microsoft.identity.common.java.request.SdkType;
/* loaded from: classes4.dex */
public interface IAccountCredentialAdapter<T extends OAuth2Strategy, U extends AuthorizationRequest, V extends TokenResponse, W extends BaseAccount, X extends RefreshToken> {
    AccountRecord asAccount(W w10);

    IdTokenRecord asIdToken(W w10, X x10);

    RefreshTokenRecord asRefreshToken(X x10);

    AccessTokenRecord createAccessToken(T t10, U u10, V v10);

    AccessTokenRecord createAccessTokenRecord(TokenCommandParameters tokenCommandParameters, AccountRecord accountRecord, V v10);

    AccountRecord createAccount(T t10, U u10, V v10);

    AccountRecord createAccountRecord(TokenCommandParameters tokenCommandParameters, SdkType sdkType, V v10);

    IdTokenRecord createIdToken(T t10, U u10, V v10);

    IdTokenRecord createIdTokenRecord(TokenCommandParameters tokenCommandParameters, AccountRecord accountRecord, V v10);

    RefreshTokenRecord createRefreshToken(T t10, U u10, V v10);

    RefreshTokenRecord createRefreshTokenRecord(TokenCommandParameters tokenCommandParameters, AccountRecord accountRecord, V v10);
}
