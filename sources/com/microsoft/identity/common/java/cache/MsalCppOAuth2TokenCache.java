package com.microsoft.identity.common.java.cache;

import com.microsoft.identity.common.java.BaseAccount;
import com.microsoft.identity.common.java.dto.AccessTokenRecord;
import com.microsoft.identity.common.java.dto.AccountRecord;
import com.microsoft.identity.common.java.dto.Credential;
import com.microsoft.identity.common.java.dto.CredentialType;
import com.microsoft.identity.common.java.dto.RefreshTokenRecord;
import com.microsoft.identity.common.java.exception.ClientException;
import com.microsoft.identity.common.java.exception.ErrorStrings;
import com.microsoft.identity.common.java.interfaces.IPlatformComponents;
import com.microsoft.identity.common.java.logging.Logger;
import com.microsoft.identity.common.java.providers.microsoft.MicrosoftAccount;
import com.microsoft.identity.common.java.providers.microsoft.MicrosoftRefreshToken;
import com.microsoft.identity.common.java.providers.microsoft.microsoftsts.MicrosoftStsAuthorizationRequest;
import com.microsoft.identity.common.java.providers.microsoft.microsoftsts.MicrosoftStsOAuth2Strategy;
import com.microsoft.identity.common.java.providers.microsoft.microsoftsts.MicrosoftStsTokenResponse;
import com.microsoft.identity.common.java.providers.oauth2.AuthorizationRequest;
import com.microsoft.identity.common.java.providers.oauth2.OAuth2Strategy;
import com.microsoft.identity.common.java.providers.oauth2.RefreshToken;
import com.microsoft.identity.common.java.providers.oauth2.TokenResponse;
import com.microsoft.identity.common.java.util.StringUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class MsalCppOAuth2TokenCache<GenericOAuth2Strategy extends OAuth2Strategy, GenericAuthorizationRequest extends AuthorizationRequest, GenericTokenResponse extends TokenResponse, GenericAccount extends BaseAccount, GenericRefreshToken extends RefreshToken> extends MsalOAuth2TokenCache<GenericOAuth2Strategy, GenericAuthorizationRequest, GenericTokenResponse, GenericAccount, GenericRefreshToken> {
    private static final String TAG = "com.microsoft.identity.common.java.cache.MsalCppOAuth2TokenCache";

    private MsalCppOAuth2TokenCache(IPlatformComponents iPlatformComponents, IAccountCredentialCache iAccountCredentialCache, IAccountCredentialAdapter iAccountCredentialAdapter) {
        super(iPlatformComponents, iAccountCredentialCache, iAccountCredentialAdapter);
    }

    public static MsalCppOAuth2TokenCache create(@NonNull IPlatformComponents iPlatformComponents) {
        if (iPlatformComponents != null) {
            return create(iPlatformComponents, false);
        }
        throw new NullPointerException("platformComponents is marked non-null but is null");
    }

    public void clearCache() {
        getAccountCredentialCache().clearAll();
    }

    public synchronized AccountDeletionRecord forceRemoveAccount(@NonNull String str, String str2, String str3) {
        boolean z10;
        boolean z11;
        ArrayList arrayList;
        if (str != null) {
            validateNonNull(str, "homeAccountId");
            if (!StringUtil.isNullOrEmpty(str2)) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!StringUtil.isNullOrEmpty(str3)) {
                z11 = true;
            } else {
                z11 = false;
            }
            arrayList = new ArrayList();
            for (AccountRecord accountRecord : getAllAccounts()) {
                boolean equals = accountRecord.getHomeAccountId().equals(str);
                if (z10) {
                    if (equals && accountRecord.getEnvironment().equals(str2)) {
                        equals = true;
                    } else {
                        equals = false;
                    }
                }
                if (z11) {
                    if (equals && accountRecord.getRealm().equals(str3)) {
                        equals = true;
                    } else {
                        equals = false;
                    }
                }
                if (equals && getAccountCredentialCache().removeAccount(accountRecord)) {
                    arrayList.add(accountRecord);
                }
            }
        } else {
            throw new NullPointerException("homeAccountId is marked non-null but is null");
        }
        return new AccountDeletionRecord(arrayList);
    }

    public AccountRecord getAccount(@NonNull String str, @NonNull String str2, @NonNull String str3) {
        if (str != null) {
            if (str2 != null) {
                if (str3 != null) {
                    validateNonNull(str, "homeAccountId");
                    validateNonNull(str2, "environment");
                    validateNonNull(str3, "realm");
                    List<AccountRecord> accountsFilteredBy = getAccountCredentialCache().getAccountsFilteredBy(str, str2, str3);
                    if (accountsFilteredBy != null && !accountsFilteredBy.isEmpty()) {
                        return accountsFilteredBy.get(0);
                    }
                    Logger.info(TAG + ":getAccount", "No account found for the passing in homeAccountId: " + str + " environment: " + str2 + " realm: " + str3);
                    return null;
                }
                throw new NullPointerException("realm is marked non-null but is null");
            }
            throw new NullPointerException("environment is marked non-null but is null");
        }
        throw new NullPointerException("homeAccountId is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.cache.MsalOAuth2TokenCache
    public IAccountCredentialCache getAccountCredentialCache() {
        return super.getAccountCredentialCache();
    }

    public List<AccountRecord> getAllAccounts() {
        return Collections.unmodifiableList(getAccountCredentialCache().getAccounts());
    }

    public List<Credential> getCredentials() {
        return Collections.unmodifiableList(getAccountCredentialCache().getCredentials());
    }

    public synchronized AccountDeletionRecord removeAccount(@NonNull String str, @NonNull String str2, @NonNull String str3) {
        if (str != null) {
            if (str2 != null) {
                if (str3 != null) {
                    validateNonNull(str, "homeAccountId");
                    validateNonNull(str2, "environment");
                    validateNonNull(str3, "realm");
                    if (str2.equals("")) {
                        str2 = null;
                    }
                    if (str3.equals("")) {
                        str3 = null;
                    }
                    List<Credential> credentialsFilteredBy = getAccountCredentialCache().getCredentialsFilteredBy(str, str2, CredentialType.RefreshToken, null, null, null, str3, null, "Bearer");
                    if (credentialsFilteredBy != null && !credentialsFilteredBy.isEmpty()) {
                        return removeAccount(str2, credentialsFilteredBy.get(0).getClientId(), str, str3, CredentialType.AccessToken, CredentialType.AccessToken_With_AuthScheme, CredentialType.IdToken, CredentialType.V1IdToken);
                    }
                    return forceRemoveAccount(str, str2, str3);
                }
                throw new NullPointerException("realm is marked non-null but is null");
            }
            throw new NullPointerException("environment is marked non-null but is null");
        }
        throw new NullPointerException("homeAccountId is marked non-null but is null");
    }

    public void saveAccountRecord(@NonNull AccountRecord accountRecord) {
        if (accountRecord != null) {
            getAccountCredentialCache().saveAccount(accountRecord);
            return;
        }
        throw new NullPointerException("accountRecord is marked non-null but is null");
    }

    public synchronized void saveCredentials(@NonNull Credential... credentialArr) {
        try {
            if (credentialArr != null) {
                if (credentialArr.length != 0) {
                    for (Credential credential : credentialArr) {
                        if (credential instanceof RefreshTokenRecord) {
                            RefreshTokenRecord refreshTokenRecord = (RefreshTokenRecord) credential;
                        }
                        if ((credential instanceof AccessTokenRecord) && !isAccessTokenSchemaCompliant((AccessTokenRecord) credential)) {
                            throw new ClientException(ErrorStrings.CREDENTIAL_IS_SCHEMA_NONCOMPLIANT, "AT is missing a required property.");
                        }
                    }
                    saveCredentialsInternal(credentialArr);
                } else {
                    throw new ClientException("Credential array passed in is null or empty");
                }
            } else {
                throw new NullPointerException("credentials is marked non-null but is null");
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static MsalCppOAuth2TokenCache create(@NonNull IPlatformComponents iPlatformComponents, boolean z10) {
        if (iPlatformComponents != null) {
            MsalOAuth2TokenCache<MicrosoftStsOAuth2Strategy, MicrosoftStsAuthorizationRequest, MicrosoftStsTokenResponse, MicrosoftAccount, MicrosoftRefreshToken> create = MsalOAuth2TokenCache.create(iPlatformComponents, z10);
            return new MsalCppOAuth2TokenCache(iPlatformComponents, create.getAccountCredentialCache(), create.getAccountCredentialAdapter());
        }
        throw new NullPointerException("platformComponents is marked non-null but is null");
    }
}
