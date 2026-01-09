package com.microsoft.identity.common.java.cache;

import com.ironsource.b9;
import com.microsoft.identity.common.java.BaseAccount;
import com.microsoft.identity.common.java.authscheme.AbstractAuthenticationScheme;
import com.microsoft.identity.common.java.authscheme.AuthenticationSchemeFactory;
import com.microsoft.identity.common.java.cache.CacheRecord;
import com.microsoft.identity.common.java.dto.AccessTokenRecord;
import com.microsoft.identity.common.java.dto.AccountRecord;
import com.microsoft.identity.common.java.dto.Credential;
import com.microsoft.identity.common.java.dto.CredentialType;
import com.microsoft.identity.common.java.dto.IdTokenRecord;
import com.microsoft.identity.common.java.dto.RefreshTokenRecord;
import com.microsoft.identity.common.java.interfaces.IPlatformComponents;
import com.microsoft.identity.common.java.logging.Logger;
import com.microsoft.identity.common.java.providers.oauth2.AuthorizationRequest;
import com.microsoft.identity.common.java.providers.oauth2.OAuth2Strategy;
import com.microsoft.identity.common.java.providers.oauth2.RefreshToken;
import com.microsoft.identity.common.java.providers.oauth2.TokenResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class MicrosoftFamilyOAuth2TokenCache<GenericOAuth2Strategy extends OAuth2Strategy, GenericAuthorizationRequest extends AuthorizationRequest, GenericTokenResponse extends TokenResponse, GenericAccount extends BaseAccount, GenericRefreshToken extends RefreshToken> extends MsalOAuth2TokenCache<GenericOAuth2Strategy, GenericAuthorizationRequest, GenericTokenResponse, GenericAccount, GenericRefreshToken> {
    private static final String TAG = "MicrosoftFamilyOAuth2TokenCache";

    public MicrosoftFamilyOAuth2TokenCache(IPlatformComponents iPlatformComponents, IAccountCredentialCache iAccountCredentialCache, IAccountCredentialAdapter<GenericOAuth2Strategy, GenericAuthorizationRequest, GenericTokenResponse, GenericAccount, GenericRefreshToken> iAccountCredentialAdapter) {
        super(iPlatformComponents, iAccountCredentialCache, iAccountCredentialAdapter);
    }

    public ICacheRecord loadByFamilyId(String str, String str2, @NonNull AccountRecord accountRecord, AbstractAuthenticationScheme abstractAuthenticationScheme) {
        AccessTokenRecord accessTokenRecord;
        RefreshTokenRecord refreshTokenRecord;
        if (accountRecord != null) {
            Logger.verbose(TAG + ":loadByFamilyId", "ClientId[" + str + ", 1" + b9.i.f23668e);
            List<Credential> credentials = getAccountCredentialCache().getCredentials();
            Iterator<Credential> it2 = credentials.iterator();
            while (true) {
                accessTokenRecord = null;
                if (it2.hasNext()) {
                    Credential next = it2.next();
                    if (next instanceof RefreshTokenRecord) {
                        refreshTokenRecord = (RefreshTokenRecord) next;
                        if ("1".equals(refreshTokenRecord.getFamilyId()) && accountRecord.getEnvironment().equals(refreshTokenRecord.getEnvironment()) && accountRecord.getHomeAccountId().equals(refreshTokenRecord.getHomeAccountId())) {
                            break;
                        }
                    }
                } else {
                    refreshTokenRecord = null;
                    break;
                }
            }
            IdTokenRecord idTokenRecord = null;
            IdTokenRecord idTokenRecord2 = null;
            for (Credential credential : credentials) {
                if (credential instanceof IdTokenRecord) {
                    IdTokenRecord idTokenRecord3 = (IdTokenRecord) credential;
                    if (str != null && str.equals(idTokenRecord3.getClientId()) && accountRecord.getEnvironment().equals(idTokenRecord3.getEnvironment()) && accountRecord.getHomeAccountId().equals(idTokenRecord3.getHomeAccountId()) && accountRecord.getRealm().equals(idTokenRecord3.getRealm())) {
                        if (CredentialType.V1IdToken.name().equalsIgnoreCase(idTokenRecord3.getCredentialType())) {
                            idTokenRecord2 = idTokenRecord3;
                        } else {
                            idTokenRecord = idTokenRecord3;
                        }
                    }
                }
            }
            if (str2 != null && abstractAuthenticationScheme != null) {
                for (Credential credential2 : credentials) {
                    if (credential2 instanceof AccessTokenRecord) {
                        AccessTokenRecord accessTokenRecord2 = (AccessTokenRecord) credential2;
                        if (str != null && str.equals(accessTokenRecord2.getClientId()) && accountRecord.getEnvironment().equals(accessTokenRecord2.getEnvironment()) && accountRecord.getHomeAccountId().equals(accessTokenRecord2.getHomeAccountId()) && accountRecord.getRealm().equals(accessTokenRecord2.getRealm()) && AbstractAccountCredentialCache.targetsIntersect(str2, accessTokenRecord2.getTarget(), true) && ((CredentialType.AccessToken.name().equalsIgnoreCase(accessTokenRecord2.getCredentialType()) && "Bearer".equalsIgnoreCase(abstractAuthenticationScheme.getName())) || (CredentialType.AccessToken_With_AuthScheme.name().equalsIgnoreCase(accessTokenRecord2.getCredentialType()) && AuthenticationSchemeFactory.isPopAuthenticationScheme(abstractAuthenticationScheme)))) {
                            accessTokenRecord = accessTokenRecord2;
                            break;
                        }
                    }
                }
            }
            CacheRecord.CacheRecordBuilder builder = CacheRecord.builder();
            builder.account(accountRecord);
            builder.refreshToken(refreshTokenRecord);
            builder.accessToken(accessTokenRecord);
            builder.v1IdToken(idTokenRecord2);
            builder.idToken(idTokenRecord);
            return builder.build();
        }
        throw new NullPointerException("accountRecord is marked non-null but is null");
    }

    public List<ICacheRecord> loadByFamilyIdWithAggregatedAccountData(@NonNull String str, String str2, @NonNull AccountRecord accountRecord, AbstractAuthenticationScheme abstractAuthenticationScheme) {
        if (str != null) {
            if (accountRecord != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(loadByFamilyId(str, str2, accountRecord, abstractAuthenticationScheme));
                ArrayList<AccountRecord> arrayList2 = new ArrayList(getAllTenantAccountsForAccountByClientId(str, accountRecord));
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Found ");
                sb2.append(arrayList2.size() - 1);
                sb2.append(" profiles for this account");
                Logger.info(TAG + ":loadByFamilyIdWithAggregatedAccountData", sb2.toString());
                arrayList2.remove(0);
                if (!arrayList2.isEmpty()) {
                    for (AccountRecord accountRecord2 : arrayList2) {
                        CacheRecord.CacheRecordBuilder builder = CacheRecord.builder();
                        builder.account(accountRecord2);
                        builder.refreshToken(((ICacheRecord) arrayList.get(0)).getRefreshToken());
                        for (IdTokenRecord idTokenRecord : getIdTokensForAccountRecord(str, accountRecord2)) {
                            if (CredentialType.V1IdToken.name().equalsIgnoreCase(idTokenRecord.getCredentialType())) {
                                builder.v1IdToken(idTokenRecord);
                            } else {
                                builder.idToken(idTokenRecord);
                            }
                        }
                        arrayList.add(builder.build());
                    }
                }
                return arrayList;
            }
            throw new NullPointerException("account is marked non-null but is null");
        }
        throw new NullPointerException("clientId is marked non-null but is null");
    }
}
