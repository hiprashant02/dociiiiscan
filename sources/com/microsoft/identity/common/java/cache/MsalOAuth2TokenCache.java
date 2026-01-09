package com.microsoft.identity.common.java.cache;

import com.ironsource.b9;
import com.microsoft.identity.common.java.AuthenticationConstants;
import com.microsoft.identity.common.java.BaseAccount;
import com.microsoft.identity.common.java.authscheme.AbstractAuthenticationScheme;
import com.microsoft.identity.common.java.authscheme.PopAuthenticationSchemeWithClientKeyInternal;
import com.microsoft.identity.common.java.cache.CacheRecord;
import com.microsoft.identity.common.java.dto.AccessTokenRecord;
import com.microsoft.identity.common.java.dto.AccountRecord;
import com.microsoft.identity.common.java.dto.Credential;
import com.microsoft.identity.common.java.dto.CredentialType;
import com.microsoft.identity.common.java.dto.IdTokenRecord;
import com.microsoft.identity.common.java.dto.RefreshTokenRecord;
import com.microsoft.identity.common.java.exception.ClientException;
import com.microsoft.identity.common.java.exception.ErrorStrings;
import com.microsoft.identity.common.java.interfaces.INameValueStorage;
import com.microsoft.identity.common.java.interfaces.IPlatformComponents;
import com.microsoft.identity.common.java.logging.Logger;
import com.microsoft.identity.common.java.providers.microsoft.MicrosoftAccount;
import com.microsoft.identity.common.java.providers.microsoft.MicrosoftRefreshToken;
import com.microsoft.identity.common.java.providers.microsoft.microsoftsts.MicrosoftStsAuthorizationRequest;
import com.microsoft.identity.common.java.providers.microsoft.microsoftsts.MicrosoftStsOAuth2Strategy;
import com.microsoft.identity.common.java.providers.microsoft.microsoftsts.MicrosoftStsTokenResponse;
import com.microsoft.identity.common.java.providers.oauth2.AuthorizationRequest;
import com.microsoft.identity.common.java.providers.oauth2.OAuth2Strategy;
import com.microsoft.identity.common.java.providers.oauth2.OAuth2TokenCache;
import com.microsoft.identity.common.java.providers.oauth2.RefreshToken;
import com.microsoft.identity.common.java.providers.oauth2.TokenResponse;
import com.microsoft.identity.common.java.telemetry.Telemetry;
import com.microsoft.identity.common.java.telemetry.events.CacheEndEvent;
import com.microsoft.identity.common.java.telemetry.events.CacheStartEvent;
import com.microsoft.identity.common.java.util.StringUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class MsalOAuth2TokenCache<GenericOAuth2Strategy extends OAuth2Strategy, GenericAuthorizationRequest extends AuthorizationRequest, GenericTokenResponse extends TokenResponse, GenericAccount extends BaseAccount, GenericRefreshToken extends RefreshToken> extends OAuth2TokenCache<GenericOAuth2Strategy, GenericAuthorizationRequest, GenericTokenResponse> implements IShareSingleSignOnState<GenericAccount, GenericRefreshToken> {
    private static final String TAG = "MsalOAuth2TokenCache";
    private static final Object sCacheLock = new Object();
    private final IAccountCredentialAdapter<GenericOAuth2Strategy, GenericAuthorizationRequest, GenericTokenResponse, GenericAccount, GenericRefreshToken> mAccountCredentialAdapter;
    private IAccountCredentialCache mAccountCredentialCache;

    public MsalOAuth2TokenCache(IPlatformComponents iPlatformComponents, IAccountCredentialCache iAccountCredentialCache, IAccountCredentialAdapter<GenericOAuth2Strategy, GenericAuthorizationRequest, GenericTokenResponse, GenericAccount, GenericRefreshToken> iAccountCredentialAdapter) {
        super(iPlatformComponents);
        String str = TAG;
        Logger.verbose(str, "Init: " + str);
        this.mAccountCredentialCache = iAccountCredentialCache;
        this.mAccountCredentialAdapter = iAccountCredentialAdapter;
    }

    private boolean accountHasCredential(@NonNull AccountRecord accountRecord, @NonNull List<Credential> list) {
        if (accountRecord != null) {
            if (list != null) {
                String homeAccountId = accountRecord.getHomeAccountId();
                String environment = accountRecord.getEnvironment();
                Logger.verbosePII(TAG + ":accountHasCredential", "HomeAccountId: [" + homeAccountId + "]\nEnvironment: [" + environment + b9.i.f23668e);
                for (Credential credential : list) {
                    if (homeAccountId.equals(credential.getHomeAccountId()) && environment.equals(credential.getEnvironment())) {
                        Logger.verbose(TAG + ":accountHasCredential", "Credentials located for account.");
                        return true;
                    }
                }
                return false;
            }
            throw new NullPointerException("appCredentials is marked non-null but is null");
        }
        throw new NullPointerException("account is marked non-null but is null");
    }

    public static MsalOAuth2TokenCache<MicrosoftStsOAuth2Strategy, MicrosoftStsAuthorizationRequest, MicrosoftStsTokenResponse, MicrosoftAccount, MicrosoftRefreshToken> create(@NonNull IPlatformComponents iPlatformComponents) {
        if (iPlatformComponents != null) {
            return create(iPlatformComponents, false);
        }
        throw new NullPointerException("components is marked non-null but is null");
    }

    private void deleteAccessTokensWithIntersectingScopes(AccessTokenRecord accessTokenRecord) {
        List<Credential> credentialsFilteredBy = this.mAccountCredentialCache.getCredentialsFilteredBy(accessTokenRecord.getHomeAccountId(), accessTokenRecord.getEnvironment(), CredentialType.fromString(accessTokenRecord.getCredentialType()), accessTokenRecord.getClientId(), accessTokenRecord.getApplicationIdentifier(), accessTokenRecord.getMamEnrollmentIdentifier(), accessTokenRecord.getRealm(), null, accessTokenRecord.getAccessTokenType(), accessTokenRecord.getRequestedClaims(), this.mAccountCredentialCache.getCredentials());
        Logger.verbose(TAG + ":deleteAccessTokensWithIntersectingScopes", "Inspecting " + credentialsFilteredBy.size() + " accessToken[s].");
        for (Credential credential : credentialsFilteredBy) {
            if (scopesIntersect(accessTokenRecord, (AccessTokenRecord) credential, true)) {
                Logger.infoPII(TAG + ":deleteAccessTokensWithIntersectingScopes", "Removing credential: " + credential);
                this.mAccountCredentialCache.removeCredential(credential);
            }
        }
    }

    private CredentialType getAccessTokenCredentialTypeForAuthenticationScheme(@NonNull AbstractAuthenticationScheme abstractAuthenticationScheme) {
        if (abstractAuthenticationScheme != null) {
            if ("Bearer".equalsIgnoreCase(abstractAuthenticationScheme.getName())) {
                return CredentialType.AccessToken;
            }
            return CredentialType.AccessToken_With_AuthScheme;
        }
        throw new NullPointerException("authScheme is marked non-null but is null");
    }

    private RefreshTokenRecord getFamilyRefreshTokenForAccount(@NonNull AccountRecord accountRecord) {
        if (accountRecord != null) {
            List<Credential> credentialsFilteredBy = this.mAccountCredentialCache.getCredentialsFilteredBy(accountRecord.getHomeAccountId(), accountRecord.getEnvironment(), CredentialType.RefreshToken, null, null, null, null, null, null);
            if (!credentialsFilteredBy.isEmpty()) {
                Logger.verbose(TAG + ":getFamilyRefreshTokensForAccount", "Inspecting fallback RTs for a FoCI match.");
                for (Credential credential : credentialsFilteredBy) {
                    if (credential instanceof RefreshTokenRecord) {
                        RefreshTokenRecord refreshTokenRecord = (RefreshTokenRecord) credential;
                        if (!StringUtil.isNullOrEmpty(refreshTokenRecord.getFamilyId())) {
                            Logger.verbose(TAG + ":getFamilyRefreshTokensForAccount", "Fallback RT found.");
                            return refreshTokenRecord;
                        }
                    }
                }
            }
            return null;
        }
        throw new NullPointerException("account is marked non-null but is null");
    }

    private boolean isAccountSchemaCompliant(@NonNull AccountRecord accountRecord) {
        if (accountRecord != null) {
            return isSchemaCompliant(accountRecord.getClass(), new String[][]{new String[]{"home_account_id", accountRecord.getHomeAccountId()}, new String[]{"environment", accountRecord.getEnvironment()}, new String[]{AccountRecord.SerializedNames.LOCAL_ACCOUNT_ID, accountRecord.getLocalAccountId()}, new String[]{"username", accountRecord.getUsername()}, new String[]{AccountRecord.SerializedNames.AUTHORITY_TYPE, accountRecord.getAuthorityType()}});
        }
        throw new NullPointerException("account is marked non-null but is null");
    }

    private boolean isIdTokenSchemaCompliant(@NonNull IdTokenRecord idTokenRecord) {
        if (idTokenRecord != null) {
            return isSchemaCompliant(idTokenRecord.getClass(), new String[][]{new String[]{"home_account_id", idTokenRecord.getHomeAccountId()}, new String[]{"environment", idTokenRecord.getEnvironment()}, new String[]{Credential.SerializedNames.CREDENTIAL_TYPE, idTokenRecord.getCredentialType()}, new String[]{"client_id", idTokenRecord.getClientId()}, new String[]{Credential.SerializedNames.SECRET, idTokenRecord.getSecret()}});
        }
        throw new NullPointerException("idToken is marked non-null but is null");
    }

    private boolean isRefreshTokenSchemaCompliant(@NonNull RefreshTokenRecord refreshTokenRecord) {
        if (refreshTokenRecord != null) {
            return isSchemaCompliant(refreshTokenRecord.getClass(), new String[][]{new String[]{Credential.SerializedNames.CREDENTIAL_TYPE, refreshTokenRecord.getCredentialType()}, new String[]{"environment", refreshTokenRecord.getEnvironment()}, new String[]{"home_account_id", refreshTokenRecord.getHomeAccountId()}, new String[]{"client_id", refreshTokenRecord.getClientId()}, new String[]{Credential.SerializedNames.SECRET, refreshTokenRecord.getSecret()}});
        }
        throw new NullPointerException("refreshToken is marked non-null but is null");
    }

    private static boolean isSchemaCompliant(Class<?> cls, String[][] strArr) {
        boolean z10 = true;
        for (String[] strArr2 : strArr) {
            if (z10 && !StringUtil.isNullOrEmpty(strArr2[1])) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        if (!z10) {
            Logger.warn(TAG + ":isSchemaCompliant", cls.getSimpleName() + " does not contain all required fields.");
            int length = strArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                String[] strArr3 = strArr[i10];
                Logger.warn(TAG + ":isSchemaCompliant", strArr3[0] + " is null? [" + StringUtil.isNullOrEmpty(strArr3[1]) + b9.i.f23668e);
            }
        }
        return z10;
    }

    @NonNull
    private List<ICacheRecord> mergeCacheRecordWithOtherTenantCacheRecords(@NonNull ICacheRecord iCacheRecord) {
        if (iCacheRecord != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(iCacheRecord);
            ArrayList<AccountRecord> arrayList2 = new ArrayList(getAllTenantAccountsForAccountByClientId(iCacheRecord.getRefreshToken().getClientId(), iCacheRecord.getAccount()));
            if (!arrayList2.isEmpty()) {
                arrayList2.remove(0);
                for (AccountRecord accountRecord : arrayList2) {
                    arrayList.add(getSparseCacheRecordForAccount(iCacheRecord.getRefreshToken().getClientId(), accountRecord));
                }
            }
            return arrayList;
        }
        throw new NullPointerException("savedCacheRecord is marked non-null but is null");
    }

    private void removeAllRefreshTokensExcept(@NonNull AccountRecord accountRecord, @NonNull RefreshTokenRecord refreshTokenRecord) {
        if (accountRecord != null) {
            if (refreshTokenRecord != null) {
                boolean z10 = !StringUtil.isNullOrEmpty(refreshTokenRecord.getFamilyId());
                StringBuilder sb2 = new StringBuilder();
                String str = TAG;
                sb2.append(str);
                sb2.append(":removeAllRefreshTokensExcept");
                Logger.info(sb2.toString(), "isFamilyRefreshToken? [" + z10 + b9.i.f23668e);
                boolean equals = MicrosoftAccount.AUTHORITY_TYPE_MS_STS.equals(accountRecord.getAuthorityType());
                Logger.info(str + ":removeAllRefreshTokensExcept", "isMultiResourceCapable? [" + equals + b9.i.f23668e);
                if (z10 || equals) {
                    String environment = accountRecord.getEnvironment();
                    String clientId = refreshTokenRecord.getClientId();
                    if (z10) {
                        clientId = null;
                    }
                    int removeCredentialsOfTypeForAccountExcept = removeCredentialsOfTypeForAccountExcept(environment, clientId, CredentialType.RefreshToken, accountRecord, true, refreshTokenRecord);
                    Logger.info(str + ":removeAllRefreshTokensExcept", "Refresh tokens removed: [" + removeCredentialsOfTypeForAccountExcept + b9.i.f23668e);
                    if (removeCredentialsOfTypeForAccountExcept > 1) {
                        Logger.warn(str + ":removeAllRefreshTokensExcept", "Multiple refresh tokens found for Account.");
                        return;
                    }
                    return;
                }
                return;
            }
            throw new NullPointerException("deletionExemptRefreshToken is marked non-null but is null");
        }
        throw new NullPointerException("accountRecord is marked non-null but is null");
    }

    private int removeCredentialsOfTypeForAccount(String str, String str2, @NonNull CredentialType credentialType, @NonNull AccountRecord accountRecord, boolean z10) {
        String realm;
        if (credentialType != null) {
            if (accountRecord != null) {
                IAccountCredentialCache iAccountCredentialCache = this.mAccountCredentialCache;
                String homeAccountId = accountRecord.getHomeAccountId();
                if (z10) {
                    realm = null;
                } else {
                    realm = accountRecord.getRealm();
                }
                int i10 = 0;
                for (Credential credential : iAccountCredentialCache.getCredentialsFilteredBy(homeAccountId, str, credentialType, str2, null, null, realm, null, null)) {
                    if (this.mAccountCredentialCache.removeCredential(credential)) {
                        i10++;
                    }
                }
                return i10;
            }
            throw new NullPointerException("targetAccount is marked non-null but is null");
        }
        throw new NullPointerException("credentialType is marked non-null but is null");
    }

    private int removeCredentialsOfTypeForAccountExcept(@NonNull String str, String str2, @NonNull CredentialType credentialType, @NonNull AccountRecord accountRecord, boolean z10, @NonNull Credential credential) {
        String realm;
        if (str != null) {
            if (credentialType != null) {
                if (accountRecord != null) {
                    if (credential != null) {
                        IAccountCredentialCache iAccountCredentialCache = this.mAccountCredentialCache;
                        String homeAccountId = accountRecord.getHomeAccountId();
                        if (z10) {
                            realm = null;
                        } else {
                            realm = accountRecord.getRealm();
                        }
                        int i10 = 0;
                        for (Credential credential2 : iAccountCredentialCache.getCredentialsFilteredBy(homeAccountId, str, credentialType, str2, null, null, realm, null, null)) {
                            if (!credential.equals(credential2) && this.mAccountCredentialCache.removeCredential(credential2)) {
                                i10++;
                            }
                        }
                        return i10;
                    }
                    throw new NullPointerException("deletionExemptRecord is marked non-null but is null");
                }
                throw new NullPointerException("targetAccount is marked non-null but is null");
            }
            throw new NullPointerException("credentialType is marked non-null but is null");
        }
        throw new NullPointerException("environment is marked non-null but is null");
    }

    private int removeRefreshTokensForAccount(@NonNull AccountRecord accountRecord, boolean z10, @NonNull String str, String str2) {
        if (accountRecord != null) {
            if (str != null) {
                if (z10) {
                    str2 = null;
                }
                return removeCredentialsOfTypeForAccount(str, str2, CredentialType.RefreshToken, accountRecord, true);
            }
            throw new NullPointerException("environment is marked non-null but is null");
        }
        throw new NullPointerException("accountToSave is marked non-null but is null");
    }

    private void saveAccounts(AccountRecord... accountRecordArr) {
        for (AccountRecord accountRecord : accountRecordArr) {
            this.mAccountCredentialCache.saveAccount(accountRecord);
        }
    }

    private Set<String> scopesAsSet(AccessTokenRecord accessTokenRecord) {
        HashSet hashSet = new HashSet();
        String target = accessTokenRecord.getTarget();
        if (!StringUtil.isNullOrEmpty(target)) {
            hashSet.addAll(Arrays.asList(target.split("\\s+")));
        }
        return hashSet;
    }

    private boolean scopesIntersect(AccessTokenRecord accessTokenRecord, AccessTokenRecord accessTokenRecord2, boolean z10) {
        Set<String> scopesAsSet = scopesAsSet(accessTokenRecord);
        Set<String> scopesAsSet2 = scopesAsSet(accessTokenRecord2);
        if (z10) {
            Set<String> set = AuthenticationConstants.DEFAULT_SCOPES;
            scopesAsSet.removeAll(set);
            scopesAsSet2.removeAll(set);
        }
        for (String str : scopesAsSet2) {
            if (scopesAsSet.contains(str)) {
                StringBuilder sb2 = new StringBuilder();
                String str2 = TAG;
                sb2.append(str2);
                sb2.append(":");
                sb2.append("scopesIntersect");
                Logger.info(sb2.toString(), "Scopes intersect.");
                Logger.infoPII(str2 + ":scopesIntersect", scopesAsSet.toString() + " contains [" + str + b9.i.f23668e);
                return true;
            }
        }
        return false;
    }

    private void setToCacheRecord(@NonNull CacheRecord.CacheRecordBuilder cacheRecordBuilder, @NonNull IdTokenRecord idTokenRecord) {
        if (cacheRecordBuilder != null) {
            if (idTokenRecord != null) {
                CredentialType fromString = CredentialType.fromString(idTokenRecord.getCredentialType());
                if (fromString != null) {
                    if (CredentialType.V1IdToken == fromString) {
                        cacheRecordBuilder.v1IdToken(idTokenRecord);
                        return;
                    } else if (CredentialType.IdToken == fromString) {
                        cacheRecordBuilder.idToken(idTokenRecord);
                        return;
                    } else {
                        Logger.warn(TAG + ":setToCacheRecord", "Unrecognized IdToken type: " + idTokenRecord.getCredentialType());
                        return;
                    }
                }
                return;
            }
            throw new NullPointerException("idTokenRecord is marked non-null but is null");
        }
        throw new NullPointerException("target is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2TokenCache
    public void clearAll() {
        Logger.warn(TAG + ":clearAll", "Clearing cache.");
        this.mAccountCredentialCache.clearAll();
    }

    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2TokenCache
    public AccountRecord getAccount(String str, @NonNull String str2, @NonNull String str3, String str4) {
        if (str2 != null) {
            if (str3 != null) {
                StringBuilder sb2 = new StringBuilder();
                String str5 = TAG;
                sb2.append(str5);
                sb2.append(":getAccount");
                String sb3 = sb2.toString();
                Logger.verbosePII(sb3, "Environment: [" + str + "]\nClientId: [" + str2 + "]\nHomeAccountId: [" + str3 + "]\nRealm: [" + str4 + b9.i.f23668e);
                List<AccountRecord> accounts = getAccounts(str, str2);
                StringBuilder sb4 = new StringBuilder();
                sb4.append(str5);
                sb4.append(":getAccount");
                String sb5 = sb4.toString();
                StringBuilder sb6 = new StringBuilder();
                sb6.append("Found ");
                sb6.append(accounts.size());
                sb6.append(" accounts");
                Logger.info(sb5, sb6.toString());
                for (AccountRecord accountRecord : accounts) {
                    if (str3.equals(accountRecord.getHomeAccountId()) && (str4 == null || str4.equals(accountRecord.getRealm()))) {
                        return accountRecord;
                    }
                }
                Logger.warn(TAG + ":getAccount", "No matching account found.");
                return null;
            }
            throw new NullPointerException("homeAccountId is marked non-null but is null");
        }
        throw new NullPointerException("clientId is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2TokenCache
    public AccountRecord getAccountByHomeAccountId(String str, @NonNull String str2, @NonNull String str3) {
        if (str2 != null) {
            if (str3 != null) {
                List<AccountRecord> accounts = getAccounts(str, str2);
                Logger.verbosePII(TAG + ":getAccountByHomeAccountId", "homeAccountId: [" + str3 + b9.i.f23668e);
                for (AccountRecord accountRecord : accounts) {
                    if (str3.equals(accountRecord.getHomeAccountId())) {
                        return accountRecord;
                    }
                }
                return null;
            }
            throw new NullPointerException("homeAccountId is marked non-null but is null");
        }
        throw new NullPointerException("clientId is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2TokenCache
    public AccountRecord getAccountByLocalAccountId(String str, @NonNull String str2, @NonNull String str3) {
        if (str2 != null) {
            if (str3 != null) {
                List<AccountRecord> accounts = getAccounts(str, str2);
                Logger.verbosePII(TAG + ":getAccountByLocalAccountId", "LocalAccountId: [" + str3 + b9.i.f23668e);
                for (AccountRecord accountRecord : accounts) {
                    if (str3.equals(accountRecord.getLocalAccountId())) {
                        return accountRecord;
                    }
                }
                return null;
            }
            throw new NullPointerException("localAccountId is marked non-null but is null");
        }
        throw new NullPointerException("clientId is marked non-null but is null");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public IAccountCredentialAdapter<GenericOAuth2Strategy, GenericAuthorizationRequest, GenericTokenResponse, GenericAccount, GenericRefreshToken> getAccountCredentialAdapter() {
        return this.mAccountCredentialAdapter;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public IAccountCredentialCache getAccountCredentialCache() {
        return this.mAccountCredentialCache;
    }

    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2TokenCache
    public ICacheRecord getAccountWithAggregatedAccountDataByLocalAccountId(String str, @NonNull String str2, @NonNull String str3) {
        if (str2 != null) {
            if (str3 != null) {
                AccountRecord accountByLocalAccountId = getAccountByLocalAccountId(str, str2, str3);
                if (accountByLocalAccountId != null) {
                    List<IdTokenRecord> idTokensForAccountRecord = getIdTokensForAccountRecord(str2, accountByLocalAccountId);
                    CacheRecord.CacheRecordBuilder builder = CacheRecord.builder();
                    builder.account(accountByLocalAccountId);
                    for (IdTokenRecord idTokenRecord : idTokensForAccountRecord) {
                        setToCacheRecord(builder, idTokenRecord);
                    }
                    return builder.build();
                }
                return null;
            }
            throw new NullPointerException("localAccountId is marked non-null but is null");
        }
        throw new NullPointerException("clientId is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2TokenCache
    public List<AccountRecord> getAccounts(String str, @NonNull String str2) {
        if (str2 != null) {
            StringBuilder sb2 = new StringBuilder();
            String str3 = TAG;
            sb2.append(str3);
            sb2.append(":getAccounts");
            Logger.verbosePII(sb2.toString(), "Environment: [" + str + "]\nClientId: [" + str2 + b9.i.f23668e);
            ArrayList arrayList = new ArrayList();
            List<AccountRecord> accountsFilteredBy = this.mAccountCredentialCache.getAccountsFilteredBy(null, str, null);
            StringBuilder sb3 = new StringBuilder();
            sb3.append(str3);
            sb3.append(":getAccounts");
            Logger.verbose(sb3.toString(), "Found " + accountsFilteredBy.size() + " accounts for this environment");
            List<Credential> credentialsFilteredBy = this.mAccountCredentialCache.getCredentialsFilteredBy((String) null, str, new HashSet(Arrays.asList(CredentialType.IdToken, CredentialType.V1IdToken, CredentialType.RefreshToken)), str2, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null);
            for (AccountRecord accountRecord : accountsFilteredBy) {
                if (accountHasCredential(accountRecord, credentialsFilteredBy)) {
                    arrayList.add(accountRecord);
                }
            }
            Logger.verbose(TAG + ":getAccounts", "Found " + arrayList.size() + " accounts for this clientId");
            return Collections.unmodifiableList(arrayList);
        }
        throw new NullPointerException("clientId is marked non-null but is null");
    }

    public List<AccountRecord> getAccountsByUsername(String str, @NonNull String str2, @NonNull String str3) {
        List<AccountRecord> accounts;
        if (str2 != null) {
            if (str3 != null) {
                ArrayList arrayList = new ArrayList();
                for (AccountRecord accountRecord : getAccounts(str, str2)) {
                    if (StringUtil.equalsIgnoreCase(accountRecord.getUsername(), str3)) {
                        arrayList.add(accountRecord);
                    }
                }
                Logger.verbose(TAG + ":getAccountsByUsername", "Found " + accounts.size() + " accounts matching username.");
                return arrayList;
            }
            throw new NullPointerException("username is marked non-null but is null");
        }
        throw new NullPointerException("clientId is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2TokenCache
    public List<ICacheRecord> getAccountsWithAggregatedAccountData(String str, @NonNull String str2, @NonNull String str3) {
        if (str2 != null) {
            if (str3 != null) {
                ArrayList arrayList = new ArrayList();
                AccountRecord account = getAccount(str, str2, str3, null);
                if (account != null) {
                    for (AccountRecord accountRecord : getAllTenantAccountsForAccountByClientId(str2, account)) {
                        arrayList.add(getSparseCacheRecordForAccount(str2, accountRecord));
                    }
                }
                return Collections.unmodifiableList(arrayList);
            }
            throw new NullPointerException("homeAccountId is marked non-null but is null");
        }
        throw new NullPointerException("clientId is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2TokenCache
    protected Set<String> getAllClientIds() {
        HashSet hashSet = new HashSet();
        for (Credential credential : this.mAccountCredentialCache.getCredentials()) {
            hashSet.add(credential.getClientId());
        }
        Logger.verbose(TAG + ":getAllClientIds", "Found [" + hashSet.size() + "] clientIds/");
        return hashSet;
    }

    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2TokenCache
    public List<AccountRecord> getAllTenantAccountsForAccountByClientId(@NonNull String str, @NonNull AccountRecord accountRecord) {
        if (str != null) {
            if (accountRecord != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(accountRecord);
                List<AccountRecord> accountsFilteredBy = this.mAccountCredentialCache.getAccountsFilteredBy(accountRecord.getHomeAccountId(), accountRecord.getEnvironment(), null);
                for (AccountRecord accountRecord2 : getAccounts(accountRecord.getEnvironment(), str)) {
                    if (accountsFilteredBy.contains(accountRecord2) && !accountRecord.equals(accountRecord2)) {
                        arrayList.add(accountRecord2);
                    }
                }
                return Collections.unmodifiableList(arrayList);
            }
            throw new NullPointerException("accountRecord is marked non-null but is null");
        }
        throw new NullPointerException("clientId is marked non-null but is null");
    }

    public RefreshTokenRecord getFamilyRefreshTokenForHomeAccountId(@NonNull String str) {
        if (str != null) {
            for (AccountRecord accountRecord : this.mAccountCredentialCache.getAccounts()) {
                if (accountRecord.getHomeAccountId().equals(str)) {
                    return getFamilyRefreshTokenForAccount(accountRecord);
                }
            }
            return null;
        }
        throw new NullPointerException("homeAccountId is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2TokenCache
    public List<IdTokenRecord> getIdTokensForAccountRecord(String str, @NonNull AccountRecord accountRecord) {
        if (accountRecord != null) {
            ArrayList arrayList = new ArrayList();
            List<Credential> credentials = this.mAccountCredentialCache.getCredentials();
            List<Credential> credentialsFilteredBy = this.mAccountCredentialCache.getCredentialsFilteredBy(accountRecord.getHomeAccountId(), accountRecord.getEnvironment(), CredentialType.IdToken, str, (String) null, (String) null, accountRecord.getRealm(), (String) null, (String) null, credentials);
            credentialsFilteredBy.addAll(this.mAccountCredentialCache.getCredentialsFilteredBy(accountRecord.getHomeAccountId(), accountRecord.getEnvironment(), CredentialType.V1IdToken, str, (String) null, (String) null, accountRecord.getRealm(), (String) null, (String) null, credentials));
            for (Credential credential : credentialsFilteredBy) {
                if (credential instanceof IdTokenRecord) {
                    arrayList.add((IdTokenRecord) credential);
                }
            }
            return Collections.unmodifiableList(arrayList);
        }
        throw new NullPointerException("accountRecord is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.cache.IShareSingleSignOnState
    public GenericRefreshToken getSingleSignOnState(GenericAccount genericaccount) {
        throw new UnsupportedOperationException("Unimplemented!");
    }

    ICacheRecord getSparseCacheRecordForAccount(@NonNull String str, @NonNull AccountRecord accountRecord) {
        if (str != null) {
            if (accountRecord != null) {
                List<IdTokenRecord> idTokensForAccountRecord = getIdTokensForAccountRecord(str, accountRecord);
                if (idTokensForAccountRecord.size() > CredentialType.ID_TOKEN_TYPES.size()) {
                    Logger.warn(TAG + ":getSparseCacheRecordForAccount", "Found more IdTokens than expected.\nFound: [" + idTokensForAccountRecord.size() + b9.i.f23668e);
                }
                CacheRecord.CacheRecordBuilder builder = CacheRecord.builder();
                builder.account(accountRecord);
                for (IdTokenRecord idTokenRecord : idTokensForAccountRecord) {
                    setToCacheRecord(builder, idTokenRecord);
                }
                return builder.build();
            }
            throw new NullPointerException("acct is marked non-null but is null");
        }
        throw new NullPointerException("clientId is marked non-null but is null");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isAccessTokenSchemaCompliant(@NonNull AccessTokenRecord accessTokenRecord) {
        if (accessTokenRecord != null) {
            return isSchemaCompliant(accessTokenRecord.getClass(), new String[][]{new String[]{Credential.SerializedNames.CREDENTIAL_TYPE, accessTokenRecord.getCredentialType()}, new String[]{"home_account_id", accessTokenRecord.getHomeAccountId()}, new String[]{"environment", accessTokenRecord.getEnvironment()}, new String[]{"client_id", accessTokenRecord.getClientId()}, new String[]{"target", accessTokenRecord.getTarget()}, new String[]{Credential.SerializedNames.CACHED_AT, accessTokenRecord.getCachedAt()}, new String[]{Credential.SerializedNames.EXPIRES_ON, accessTokenRecord.getExpiresOn()}, new String[]{Credential.SerializedNames.SECRET, accessTokenRecord.getSecret()}});
        }
        throw new NullPointerException("accessToken is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2TokenCache
    public ICacheRecord load(@NonNull String str, @NonNull String str2, String str3, String str4, @NonNull AccountRecord accountRecord, @NonNull AbstractAuthenticationScheme abstractAuthenticationScheme) {
        String str5;
        String realm;
        String str6;
        AccessTokenRecord accessTokenRecord;
        RefreshTokenRecord refreshTokenRecord;
        IdTokenRecord idTokenRecord;
        RefreshTokenRecord familyRefreshTokenForAccount;
        if (str != null) {
            if (str2 != null) {
                if (accountRecord != null) {
                    if (abstractAuthenticationScheme != null) {
                        Telemetry.emit(new CacheStartEvent());
                        boolean equals = MicrosoftAccount.AUTHORITY_TYPE_MS_STS.equals(accountRecord.getAuthorityType());
                        List<Credential> credentials = this.mAccountCredentialCache.getCredentials();
                        IdTokenRecord idTokenRecord2 = null;
                        if (abstractAuthenticationScheme instanceof PopAuthenticationSchemeWithClientKeyInternal) {
                            str5 = ((PopAuthenticationSchemeWithClientKeyInternal) abstractAuthenticationScheme).getKid();
                        } else {
                            str5 = null;
                        }
                        List<Credential> credentialsFilteredBy = this.mAccountCredentialCache.getCredentialsFilteredBy(credentials, accountRecord.getHomeAccountId(), accountRecord.getEnvironment(), getAccessTokenCredentialTypeForAuthenticationScheme(abstractAuthenticationScheme), str, str2, str3, accountRecord.getRealm(), str4, abstractAuthenticationScheme.getName(), null, str5);
                        IAccountCredentialCache iAccountCredentialCache = this.mAccountCredentialCache;
                        String homeAccountId = accountRecord.getHomeAccountId();
                        String environment = accountRecord.getEnvironment();
                        CredentialType credentialType = CredentialType.RefreshToken;
                        if (equals) {
                            realm = null;
                        } else {
                            realm = accountRecord.getRealm();
                        }
                        if (equals) {
                            str6 = null;
                        } else {
                            str6 = str4;
                        }
                        List<Credential> credentialsFilteredBy2 = iAccountCredentialCache.getCredentialsFilteredBy(homeAccountId, environment, credentialType, str, (String) null, (String) null, realm, str6, (String) null, credentials);
                        if (credentialsFilteredBy2.isEmpty() && (familyRefreshTokenForAccount = getFamilyRefreshTokenForAccount(accountRecord)) != null) {
                            credentialsFilteredBy2 = new ArrayList<>();
                            credentialsFilteredBy2.add(familyRefreshTokenForAccount);
                        }
                        List<Credential> list = credentialsFilteredBy2;
                        List<Credential> credentialsFilteredBy3 = this.mAccountCredentialCache.getCredentialsFilteredBy(accountRecord.getHomeAccountId(), accountRecord.getEnvironment(), CredentialType.IdToken, str, (String) null, (String) null, accountRecord.getRealm(), (String) null, (String) null, credentials);
                        List<Credential> credentialsFilteredBy4 = this.mAccountCredentialCache.getCredentialsFilteredBy(accountRecord.getHomeAccountId(), accountRecord.getEnvironment(), CredentialType.V1IdToken, str, (String) null, (String) null, accountRecord.getRealm(), (String) null, (String) null, credentials);
                        CacheRecord.CacheRecordBuilder builder = CacheRecord.builder();
                        builder.account(accountRecord);
                        if (credentialsFilteredBy.isEmpty()) {
                            accessTokenRecord = null;
                        } else {
                            accessTokenRecord = (AccessTokenRecord) credentialsFilteredBy.get(0);
                        }
                        builder.accessToken(accessTokenRecord);
                        if (list.isEmpty()) {
                            refreshTokenRecord = null;
                        } else {
                            refreshTokenRecord = (RefreshTokenRecord) list.get(0);
                        }
                        builder.refreshToken(refreshTokenRecord);
                        if (credentialsFilteredBy3.isEmpty()) {
                            idTokenRecord = null;
                        } else {
                            idTokenRecord = (IdTokenRecord) credentialsFilteredBy3.get(0);
                        }
                        builder.idToken(idTokenRecord);
                        if (!credentialsFilteredBy4.isEmpty()) {
                            idTokenRecord2 = (IdTokenRecord) credentialsFilteredBy4.get(0);
                        }
                        builder.v1IdToken(idTokenRecord2);
                        Telemetry.emit(new CacheEndEvent().putCacheRecordStatus(builder.build()));
                        return builder.build();
                    }
                    throw new NullPointerException("authScheme is marked non-null but is null");
                }
                throw new NullPointerException("account is marked non-null but is null");
            }
            throw new NullPointerException("applicationIdentifier is marked non-null but is null");
        }
        throw new NullPointerException("clientId is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2TokenCache
    public List<ICacheRecord> loadWithAggregatedAccountData(@NonNull String str, @NonNull String str2, String str3, String str4, @NonNull AccountRecord accountRecord, @NonNull AbstractAuthenticationScheme abstractAuthenticationScheme) {
        ArrayList arrayList;
        if (str != null) {
            if (str2 != null) {
                if (accountRecord != null) {
                    if (abstractAuthenticationScheme != null) {
                        synchronized (this) {
                            arrayList = new ArrayList();
                            arrayList.add(load(str, str2, str3, str4, accountRecord, abstractAuthenticationScheme));
                            for (ICacheRecord iCacheRecord : getAccountsWithAggregatedAccountData(accountRecord.getEnvironment(), str, accountRecord.getHomeAccountId())) {
                                if (!accountRecord.equals(iCacheRecord.getAccount())) {
                                    arrayList.add(iCacheRecord);
                                }
                            }
                        }
                        return arrayList;
                    }
                    throw new NullPointerException("authScheme is marked non-null but is null");
                }
                throw new NullPointerException("account is marked non-null but is null");
            }
            throw new NullPointerException("applicationIdentifier is marked non-null but is null");
        }
        throw new NullPointerException("clientId is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2TokenCache
    public AccountDeletionRecord removeAccount(String str, String str2, String str3, String str4) {
        return removeAccount(str, str2, str3, str4, CredentialType.AccessToken, CredentialType.AccessToken_With_AuthScheme, CredentialType.RefreshToken, CredentialType.IdToken, CredentialType.V1IdToken);
    }

    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2TokenCache
    public boolean removeCredential(Credential credential) {
        StringBuilder sb2 = new StringBuilder();
        String str = TAG;
        sb2.append(str);
        sb2.append(":removeCredential");
        Logger.info(sb2.toString(), "Removing credential...");
        Logger.verbosePII(str + ":removeCredential", "ClientId: [" + credential.getClientId() + "]\nCredentialType: [" + credential.getCredentialType() + "]\nCachedAt: [" + credential.getCachedAt() + "]\nEnvironment: [" + credential.getEnvironment() + "]\nHomeAccountId: [" + credential.getHomeAccountId() + "]\nIsExpired?: [" + credential.isExpired() + b9.i.f23668e);
        return this.mAccountCredentialCache.removeCredential(credential);
    }

    void removeRefreshTokenIfNeeded(@NonNull AccountRecord accountRecord, @NonNull RefreshTokenRecord refreshTokenRecord) {
        if (accountRecord != null) {
            if (refreshTokenRecord != null) {
                boolean z10 = !StringUtil.isNullOrEmpty(refreshTokenRecord.getFamilyId());
                StringBuilder sb2 = new StringBuilder();
                String str = TAG;
                sb2.append(str);
                sb2.append(":removeRefreshTokenIfNeeded");
                Logger.info(sb2.toString(), "isFamilyRefreshToken? [" + z10 + b9.i.f23668e);
                boolean equals = MicrosoftAccount.AUTHORITY_TYPE_MS_STS.equals(accountRecord.getAuthorityType());
                Logger.info(str + ":removeRefreshTokenIfNeeded", "isMultiResourceCapable? [" + equals + b9.i.f23668e);
                if (z10 || equals) {
                    int removeRefreshTokensForAccount = removeRefreshTokensForAccount(accountRecord, z10, accountRecord.getEnvironment(), refreshTokenRecord.getClientId());
                    Logger.info(str + ":removeRefreshTokenIfNeeded", "Refresh tokens removed: [" + removeRefreshTokensForAccount + b9.i.f23668e);
                    if (removeRefreshTokensForAccount > 1) {
                        Logger.warn(str + ":removeRefreshTokenIfNeeded", "Multiple refresh tokens found for Account.");
                        return;
                    }
                    return;
                }
                return;
            }
            throw new NullPointerException("refreshTokenRecord is marked non-null but is null");
        }
        throw new NullPointerException("accountRecord is marked non-null but is null");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Deprecated
    public ICacheRecord save(@NonNull AccountRecord accountRecord, @NonNull IdTokenRecord idTokenRecord, @NonNull AccessTokenRecord accessTokenRecord) {
        if (accountRecord != null) {
            if (idTokenRecord != null) {
                if (accessTokenRecord != null) {
                    boolean isAccountSchemaCompliant = isAccountSchemaCompliant(accountRecord);
                    boolean isIdTokenSchemaCompliant = isIdTokenSchemaCompliant(idTokenRecord);
                    boolean isAccessTokenSchemaCompliant = isAccessTokenSchemaCompliant(accessTokenRecord);
                    if (isAccountSchemaCompliant) {
                        if (isIdTokenSchemaCompliant) {
                            if (isAccessTokenSchemaCompliant) {
                                Logger.verbose(TAG + ":save (3 arg)", "Accounts/Credentials are valid.... proceeding");
                                saveAccounts(accountRecord);
                                saveCredentialsInternal(idTokenRecord, accessTokenRecord);
                                CacheRecord.CacheRecordBuilder builder = CacheRecord.builder();
                                builder.account(accountRecord);
                                builder.accessToken(accessTokenRecord);
                                if (CredentialType.V1IdToken.name().equalsIgnoreCase(idTokenRecord.getCredentialType())) {
                                    builder.v1IdToken(idTokenRecord);
                                } else {
                                    builder.idToken(idTokenRecord);
                                }
                                return builder.build();
                            }
                            throw new ClientException(ErrorStrings.CREDENTIAL_IS_SCHEMA_NONCOMPLIANT, "[(AT)]");
                        }
                        throw new ClientException(ErrorStrings.CREDENTIAL_IS_SCHEMA_NONCOMPLIANT, "[(ID)]");
                    }
                    throw new ClientException(ErrorStrings.ACCOUNT_IS_SCHEMA_NONCOMPLIANT);
                }
                throw new NullPointerException("accessTokenRecord is marked non-null but is null");
            }
            throw new NullPointerException("idTokenRecord is marked non-null but is null");
        }
        throw new NullPointerException("accountRecord is marked non-null but is null");
    }

    @NonNull
    List<ICacheRecord> saveAndLoadAggregatedAccountData(@NonNull AccountRecord accountRecord, @NonNull IdTokenRecord idTokenRecord, @NonNull AccessTokenRecord accessTokenRecord) {
        if (accountRecord != null) {
            if (idTokenRecord != null) {
                if (accessTokenRecord != null) {
                    return mergeCacheRecordWithOtherTenantCacheRecords(save(accountRecord, idTokenRecord, accessTokenRecord));
                }
                throw new NullPointerException("accessTokenRecord is marked non-null but is null");
            }
            throw new NullPointerException("idTokenRecord is marked non-null but is null");
        }
        throw new NullPointerException("accountRecord is marked non-null but is null");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void saveCredentialsInternal(Credential... credentialArr) {
        for (Credential credential : credentialArr) {
            if (credential != null) {
                if (credential instanceof AccessTokenRecord) {
                    deleteAccessTokensWithIntersectingScopes((AccessTokenRecord) credential);
                }
                this.mAccountCredentialCache.saveCredential(credential);
            }
        }
    }

    @Override // com.microsoft.identity.common.java.cache.IShareSingleSignOnState
    public void setSingleSignOnState(GenericAccount genericaccount, GenericRefreshToken genericrefreshtoken) {
        Logger.info(TAG + ":setSingleSignOnState", "Set SSO state called.");
        AccountRecord asAccount = this.mAccountCredentialAdapter.asAccount(genericaccount);
        RefreshTokenRecord asRefreshToken = this.mAccountCredentialAdapter.asRefreshToken(genericrefreshtoken);
        IdTokenRecord asIdToken = this.mAccountCredentialAdapter.asIdToken(genericaccount, genericrefreshtoken);
        validateCacheArtifacts(asAccount, null, asRefreshToken, asIdToken);
        saveAccounts(asAccount);
        synchronized (sCacheLock) {
            saveCredentialsInternal(asIdToken, asRefreshToken);
            removeAllRefreshTokensExcept(asAccount, asRefreshToken);
        }
    }

    void validateCacheArtifacts(@NonNull AccountRecord accountRecord, AccessTokenRecord accessTokenRecord, @NonNull RefreshTokenRecord refreshTokenRecord, @NonNull IdTokenRecord idTokenRecord) {
        boolean z10;
        if (accountRecord != null) {
            if (refreshTokenRecord != null) {
                if (idTokenRecord != null) {
                    Logger.verbose(TAG + ":validateCacheArtifacts", "Validating cache artifacts...");
                    boolean isAccountSchemaCompliant = isAccountSchemaCompliant(accountRecord);
                    if (accessTokenRecord != null && !isAccessTokenSchemaCompliant(accessTokenRecord)) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    boolean isRefreshTokenSchemaCompliant = isRefreshTokenSchemaCompliant(refreshTokenRecord);
                    boolean isIdTokenSchemaCompliant = isIdTokenSchemaCompliant(idTokenRecord);
                    if (isAccountSchemaCompliant) {
                        if (z10 && isRefreshTokenSchemaCompliant && isIdTokenSchemaCompliant) {
                            return;
                        }
                        String str = b9.i.f23666d;
                        if (!z10) {
                            str = b9.i.f23666d + "(AT)";
                        }
                        if (!isRefreshTokenSchemaCompliant) {
                            str = str + "(RT)";
                        }
                        if (!isIdTokenSchemaCompliant) {
                            str = str + "(ID)";
                        }
                        throw new ClientException(ErrorStrings.CREDENTIAL_IS_SCHEMA_NONCOMPLIANT, str + b9.i.f23668e);
                    }
                    throw new ClientException(ErrorStrings.ACCOUNT_IS_SCHEMA_NONCOMPLIANT);
                }
                throw new NullPointerException("idTokenToSave is marked non-null but is null");
            }
            throw new NullPointerException("refreshTokenToSave is marked non-null but is null");
        }
        throw new NullPointerException("accountToSave is marked non-null but is null");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void validateNonNull(Object obj, @NonNull String str) {
        if (str != null) {
            String str2 = str + " passed in is Null";
            if (obj != null) {
                return;
            }
            Logger.warn(TAG, str2);
            throw new ClientException(str2);
        }
        throw new NullPointerException("type is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2TokenCache
    public AccountDeletionRecord removeAccount(String str, String str2, String str3, String str4, CredentialType... credentialTypeArr) {
        AccountRecord account;
        StringBuilder sb2 = new StringBuilder();
        String str5 = TAG;
        sb2.append(str5);
        sb2.append(":removeAccount");
        Logger.verbosePII(sb2.toString(), "Environment: [" + str + "]\nClientId: [" + str2 + "]\nHomeAccountId: [" + str3 + "]\nRealm: [" + str4 + "]\nCredentialTypes to delete: [" + Arrays.toString(credentialTypeArr) + b9.i.f23668e);
        if (str2 != null && str3 != null && (account = getAccount(str, str2, str3, str4)) != null) {
            boolean z10 = str4 == null;
            Logger.verbose(str5 + ":removeAccount", "IsRealmAgnostic? " + z10);
            if (credentialTypeArr != null && credentialTypeArr.length > 0) {
                for (CredentialType credentialType : credentialTypeArr) {
                    Logger.info(TAG + ":removeAccount", "Removed " + removeCredentialsOfTypeForAccount(str, str2, credentialType, account, z10) + " credentials of type: " + credentialType);
                }
            } else {
                Logger.warn(str5 + ":removeAccount", "removeAccount called, but no CredentialTypes to remove specified");
            }
            ArrayList arrayList = new ArrayList();
            if (z10) {
                for (AccountRecord accountRecord : this.mAccountCredentialCache.getAccountsFilteredBy(str3, str, null)) {
                    if (this.mAccountCredentialCache.removeAccount(accountRecord)) {
                        arrayList.add(accountRecord);
                    }
                }
            } else if (this.mAccountCredentialCache.removeAccount(account)) {
                arrayList.add(account);
            }
            return new AccountDeletionRecord(arrayList);
        }
        Logger.warn(str5 + ":removeAccount", "Insufficient filtering provided for account removal - preserving Account.");
        return new AccountDeletionRecord(null);
    }

    public static MsalOAuth2TokenCache<MicrosoftStsOAuth2Strategy, MicrosoftStsAuthorizationRequest, MicrosoftStsTokenResponse, MicrosoftAccount, MicrosoftRefreshToken> create(@NonNull IPlatformComponents iPlatformComponents, boolean z10) {
        IAccountCredentialCache sharedPreferencesAccountCredentialCache;
        if (iPlatformComponents != null) {
            Logger.verbose(TAG + ":create", "Creating MsalOAuth2TokenCache");
            CacheKeyValueDelegate cacheKeyValueDelegate = new CacheKeyValueDelegate();
            INameValueStorage encryptedNameValueStore = iPlatformComponents.getEncryptedNameValueStore(SharedPreferencesAccountCredentialCache.DEFAULT_ACCOUNT_CREDENTIAL_SHARED_PREFERENCES, iPlatformComponents.getStorageEncryptionManager(), String.class);
            if (z10) {
                sharedPreferencesAccountCredentialCache = new SharedPreferencesAccountCredentialCacheWithMemoryCache(cacheKeyValueDelegate, encryptedNameValueStore);
            } else {
                sharedPreferencesAccountCredentialCache = new SharedPreferencesAccountCredentialCache(cacheKeyValueDelegate, encryptedNameValueStore);
            }
            return new MsalOAuth2TokenCache<>(iPlatformComponents, sharedPreferencesAccountCredentialCache, new MicrosoftStsAccountCredentialAdapter());
        }
        throw new NullPointerException("components is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2TokenCache
    @NonNull
    public List<ICacheRecord> saveAndLoadAggregatedAccountData(@NonNull GenericOAuth2Strategy genericoauth2strategy, @NonNull GenericAuthorizationRequest genericauthorizationrequest, @NonNull GenericTokenResponse generictokenresponse) {
        List<ICacheRecord> mergeCacheRecordWithOtherTenantCacheRecords;
        if (genericoauth2strategy != null) {
            if (genericauthorizationrequest != null) {
                if (generictokenresponse != null) {
                    synchronized (this) {
                        mergeCacheRecordWithOtherTenantCacheRecords = mergeCacheRecordWithOtherTenantCacheRecords(save((MsalOAuth2TokenCache<GenericOAuth2Strategy, GenericAuthorizationRequest, GenericTokenResponse, GenericAccount, GenericRefreshToken>) genericoauth2strategy, (GenericOAuth2Strategy) genericauthorizationrequest, (GenericAuthorizationRequest) generictokenresponse));
                    }
                    return mergeCacheRecordWithOtherTenantCacheRecords;
                }
                throw new NullPointerException("response is marked non-null but is null");
            }
            throw new NullPointerException("request is marked non-null but is null");
        }
        throw new NullPointerException("oAuth2Strategy is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2TokenCache
    public List<ICacheRecord> getAccountsWithAggregatedAccountData(String str, @NonNull String str2) {
        if (str2 != null) {
            ArrayList arrayList = new ArrayList();
            for (AccountRecord accountRecord : getAccounts(str, str2)) {
                List<IdTokenRecord> idTokensForAccountRecord = getIdTokensForAccountRecord(str2, accountRecord);
                if (idTokensForAccountRecord != null && idTokensForAccountRecord.size() != 0) {
                    CacheRecord.CacheRecordBuilder builder = CacheRecord.builder();
                    builder.account(accountRecord);
                    for (IdTokenRecord idTokenRecord : idTokensForAccountRecord) {
                        setToCacheRecord(builder, idTokenRecord);
                    }
                    arrayList.add(builder.build());
                }
            }
            Logger.verbose(TAG + ":getAccountsWithAggregatedAccountData", "Found " + arrayList.size() + " accounts with IdTokens");
            return Collections.unmodifiableList(arrayList);
        }
        throw new NullPointerException("clientId is marked non-null but is null");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ICacheRecord save(@NonNull AccountRecord accountRecord, @NonNull IdTokenRecord idTokenRecord, @NonNull AccessTokenRecord accessTokenRecord, RefreshTokenRecord refreshTokenRecord) {
        if (accountRecord != null) {
            if (idTokenRecord != null) {
                if (accessTokenRecord != null) {
                    if (isAccountSchemaCompliant(accountRecord)) {
                        if (isIdTokenSchemaCompliant(idTokenRecord)) {
                            if (isAccessTokenSchemaCompliant(accessTokenRecord)) {
                                if (refreshTokenRecord != null && !isRefreshTokenSchemaCompliant(refreshTokenRecord)) {
                                    throw new ClientException(ErrorStrings.CREDENTIAL_IS_SCHEMA_NONCOMPLIANT, "[(RT)]");
                                }
                                Logger.verbose(TAG + ":save (4 arg)", "Accounts/Credentials are valid.... proceeding");
                                saveAccounts(accountRecord);
                                saveCredentialsInternal(idTokenRecord, accessTokenRecord, refreshTokenRecord);
                                CacheRecord.CacheRecordBuilder builder = CacheRecord.builder();
                                builder.account(accountRecord);
                                builder.accessToken(accessTokenRecord);
                                builder.refreshToken(refreshTokenRecord);
                                if (CredentialType.V1IdToken.name().equalsIgnoreCase(idTokenRecord.getCredentialType())) {
                                    builder.v1IdToken(idTokenRecord);
                                } else {
                                    builder.idToken(idTokenRecord);
                                }
                                return builder.build();
                            }
                            throw new ClientException(ErrorStrings.CREDENTIAL_IS_SCHEMA_NONCOMPLIANT, "[(AT)]");
                        }
                        throw new ClientException(ErrorStrings.CREDENTIAL_IS_SCHEMA_NONCOMPLIANT, "[(ID)]");
                    }
                    throw new ClientException(ErrorStrings.ACCOUNT_IS_SCHEMA_NONCOMPLIANT);
                }
                throw new NullPointerException("accessTokenRecord is marked non-null but is null");
            }
            throw new NullPointerException("idTokenRecord is marked non-null but is null");
        }
        throw new NullPointerException("accountRecord is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2TokenCache
    public ICacheRecord save(@NonNull GenericOAuth2Strategy genericoauth2strategy, @NonNull GenericAuthorizationRequest genericauthorizationrequest, @NonNull GenericTokenResponse generictokenresponse) {
        if (genericoauth2strategy != null) {
            if (genericauthorizationrequest != null) {
                if (generictokenresponse != null) {
                    AccountRecord createAccount = this.mAccountCredentialAdapter.createAccount(genericoauth2strategy, genericauthorizationrequest, generictokenresponse);
                    AccessTokenRecord createAccessToken = this.mAccountCredentialAdapter.createAccessToken(genericoauth2strategy, genericauthorizationrequest, generictokenresponse);
                    RefreshTokenRecord createRefreshToken = this.mAccountCredentialAdapter.createRefreshToken(genericoauth2strategy, genericauthorizationrequest, generictokenresponse);
                    IdTokenRecord createIdToken = this.mAccountCredentialAdapter.createIdToken(genericoauth2strategy, genericauthorizationrequest, generictokenresponse);
                    validateCacheArtifacts(createAccount, createAccessToken, createRefreshToken, createIdToken);
                    saveAccounts(createAccount);
                    synchronized (sCacheLock) {
                        saveCredentialsInternal(createAccessToken, createRefreshToken, createIdToken);
                        removeAllRefreshTokensExcept(createAccount, createRefreshToken);
                    }
                    CacheRecord.CacheRecordBuilder builder = CacheRecord.builder();
                    builder.account(createAccount);
                    builder.accessToken(createAccessToken);
                    builder.refreshToken(createRefreshToken);
                    setToCacheRecord(builder, createIdToken);
                    return builder.build();
                }
                throw new NullPointerException("response is marked non-null but is null");
            }
            throw new NullPointerException("request is marked non-null but is null");
        }
        throw new NullPointerException("oAuth2Strategy is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2TokenCache
    public ICacheRecord save(@NonNull AccountRecord accountRecord, @NonNull IdTokenRecord idTokenRecord) {
        if (accountRecord != null) {
            if (idTokenRecord != null) {
                StringBuilder sb2 = new StringBuilder();
                String str = TAG;
                sb2.append(str);
                sb2.append(":save");
                Logger.verbose(sb2.toString(), "Importing AccountRecord, IdTokenRecord (direct)");
                boolean isAccountSchemaCompliant = isAccountSchemaCompliant(accountRecord);
                boolean isIdTokenSchemaCompliant = isIdTokenSchemaCompliant(idTokenRecord);
                CacheRecord.CacheRecordBuilder builder = CacheRecord.builder();
                if (isAccountSchemaCompliant && isIdTokenSchemaCompliant) {
                    saveAccounts(accountRecord);
                    saveCredentialsInternal(idTokenRecord);
                    builder.account(accountRecord);
                    if (CredentialType.V1IdToken.name().equalsIgnoreCase(idTokenRecord.getCredentialType())) {
                        builder.v1IdToken(idTokenRecord);
                    } else {
                        builder.idToken(idTokenRecord);
                    }
                } else {
                    String str2 = b9.i.f23666d;
                    if (!isAccountSchemaCompliant) {
                        str2 = b9.i.f23666d + "(Account)";
                    }
                    if (!isIdTokenSchemaCompliant) {
                        str2 = str2 + "(ID)";
                    }
                    String str3 = str + ":save";
                    Logger.warn(str3, "Skipping persistence of non-compliant credentials: " + (str2 + b9.i.f23668e));
                }
                return builder.build();
            }
            throw new NullPointerException("idTokenToSave is marked non-null but is null");
        }
        throw new NullPointerException("accountToSave is marked non-null but is null");
    }
}
