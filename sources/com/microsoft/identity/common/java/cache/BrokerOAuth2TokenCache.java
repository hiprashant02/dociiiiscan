package com.microsoft.identity.common.java.cache;

import com.ironsource.b9;
import com.microsoft.identity.common.java.authscheme.AbstractAuthenticationScheme;
import com.microsoft.identity.common.java.cache.CacheRecord;
import com.microsoft.identity.common.java.dto.AccessTokenRecord;
import com.microsoft.identity.common.java.dto.AccountRecord;
import com.microsoft.identity.common.java.dto.Credential;
import com.microsoft.identity.common.java.dto.CredentialType;
import com.microsoft.identity.common.java.dto.IdTokenRecord;
import com.microsoft.identity.common.java.dto.RefreshTokenRecord;
import com.microsoft.identity.common.java.exception.ClientException;
import com.microsoft.identity.common.java.interfaces.INameValueStorage;
import com.microsoft.identity.common.java.interfaces.IPlatformComponents;
import com.microsoft.identity.common.java.logging.Logger;
import com.microsoft.identity.common.java.providers.microsoft.MicrosoftAccount;
import com.microsoft.identity.common.java.providers.microsoft.MicrosoftRefreshToken;
import com.microsoft.identity.common.java.providers.microsoft.MicrosoftTokenResponse;
import com.microsoft.identity.common.java.providers.oauth2.AuthorizationRequest;
import com.microsoft.identity.common.java.providers.oauth2.OAuth2Strategy;
import com.microsoft.identity.common.java.providers.oauth2.OAuth2TokenCache;
import com.microsoft.identity.common.java.providers.oauth2.TokenResponse;
import com.microsoft.identity.common.java.util.StringUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class BrokerOAuth2TokenCache<GenericOAuth2Strategy extends OAuth2Strategy, GenericAuthorizationRequest extends AuthorizationRequest, GenericTokenResponse extends MicrosoftTokenResponse, GenericAccount extends MicrosoftAccount, GenericRefreshToken extends MicrosoftRefreshToken> extends OAuth2TokenCache<GenericOAuth2Strategy, GenericAuthorizationRequest, GenericTokenResponse> {
    private static final String TAG = "BrokerOAuth2TokenCache";
    private static final String UNCHECKED = "unchecked";
    private final IBrokerApplicationMetadataCache mApplicationMetadataCache;
    private ProcessUidCacheFactory mDelegate;
    private final MicrosoftFamilyOAuth2TokenCache mFociCache;
    private final int mUid;

    /* loaded from: classes4.dex */
    public interface ProcessUidCacheFactory {
        MsalOAuth2TokenCache getTokenCache(IPlatformComponents iPlatformComponents, int i10);
    }

    public BrokerOAuth2TokenCache(@NonNull IPlatformComponents iPlatformComponents, int i10, @NonNull IBrokerApplicationMetadataCache iBrokerApplicationMetadataCache) {
        super(iPlatformComponents);
        this.mDelegate = null;
        if (iPlatformComponents == null) {
            throw new NullPointerException("components is marked non-null but is null");
        }
        if (iBrokerApplicationMetadataCache != null) {
            StringBuilder sb2 = new StringBuilder();
            String str = TAG;
            sb2.append(str);
            sb2.append("ctor");
            String sb3 = sb2.toString();
            Logger.verbose(sb3, "Init::" + str);
            this.mUid = i10;
            this.mFociCache = initializeFociCache(getComponents());
            this.mApplicationMetadataCache = iBrokerApplicationMetadataCache;
            return;
        }
        throw new NullPointerException("applicationMetadataCache is marked non-null but is null");
    }

    private static <T extends MsalOAuth2TokenCache> T getTokenCache(@NonNull IPlatformComponents iPlatformComponents, @NonNull INameValueStorage<String> iNameValueStorage, boolean z10) {
        if (iPlatformComponents != null) {
            if (iNameValueStorage != null) {
                SharedPreferencesAccountCredentialCache sharedPreferencesAccountCredentialCache = new SharedPreferencesAccountCredentialCache(new CacheKeyValueDelegate(), iNameValueStorage);
                MicrosoftStsAccountCredentialAdapter microsoftStsAccountCredentialAdapter = new MicrosoftStsAccountCredentialAdapter();
                if (z10) {
                    return new MicrosoftFamilyOAuth2TokenCache(iPlatformComponents, sharedPreferencesAccountCredentialCache, microsoftStsAccountCredentialAdapter);
                }
                return (T) new MsalOAuth2TokenCache(iPlatformComponents, sharedPreferencesAccountCredentialCache, microsoftStsAccountCredentialAdapter);
            }
            throw new NullPointerException("spfm is marked non-null but is null");
        }
        throw new NullPointerException("components is marked non-null but is null");
    }

    private MsalOAuth2TokenCache getTokenCacheForClient(BrokerApplicationMetadata brokerApplicationMetadata) {
        MsalOAuth2TokenCache msalOAuth2TokenCache;
        if (brokerApplicationMetadata != null) {
            boolean z10 = brokerApplicationMetadata.getFoci() != null;
            Logger.verbose(TAG + ":getTokenCacheForClient(bam)", "is Foci? [" + z10 + b9.i.f23668e);
            if (z10) {
                msalOAuth2TokenCache = this.mFociCache;
            } else {
                msalOAuth2TokenCache = initializeProcessUidCache(getComponents(), brokerApplicationMetadata.getUid());
            }
        } else {
            msalOAuth2TokenCache = null;
        }
        if (msalOAuth2TokenCache == null) {
            Logger.warn(TAG + ":getTokenCacheForClient(bam)", "Could not locate a cache for this app.");
        }
        return msalOAuth2TokenCache;
    }

    private List<OAuth2TokenCache> getTokenCachesForClientId(@NonNull String str) {
        MsalOAuth2TokenCache initializeProcessUidCache;
        if (str != null) {
            List<BrokerApplicationMetadata> all = this.mApplicationMetadataCache.getAll();
            ArrayList arrayList = new ArrayList();
            boolean z10 = false;
            boolean z11 = false;
            for (BrokerApplicationMetadata brokerApplicationMetadata : all) {
                if (str.equals(brokerApplicationMetadata.getClientId())) {
                    if (brokerApplicationMetadata.getFoci() != null && !z10) {
                        arrayList.add(this.mFociCache);
                        z10 = true;
                    } else if (!z11 && (initializeProcessUidCache = initializeProcessUidCache(getComponents(), this.mUid)) != null) {
                        arrayList.add(initializeProcessUidCache);
                        z11 = true;
                    }
                }
            }
            return arrayList;
        }
        throw new NullPointerException("clientId is marked non-null but is null");
    }

    private static MicrosoftFamilyOAuth2TokenCache initializeFociCache(@NonNull IPlatformComponents iPlatformComponents) {
        if (iPlatformComponents != null) {
            Logger.verbose(TAG + ":initializeFociCache", "Initializing foci cache");
            return (MicrosoftFamilyOAuth2TokenCache) getTokenCache(iPlatformComponents, iPlatformComponents.getEncryptedNameValueStore(SharedPreferencesAccountCredentialCache.BROKER_FOCI_ACCOUNT_CREDENTIAL_SHARED_PREFERENCES, iPlatformComponents.getStorageEncryptionManager(), String.class), true);
        }
        throw new NullPointerException("components is marked non-null but is null");
    }

    private MsalOAuth2TokenCache initializeProcessUidCache(@NonNull IPlatformComponents iPlatformComponents, int i10) {
        if (iPlatformComponents != null) {
            StringBuilder sb2 = new StringBuilder();
            String str = TAG;
            sb2.append(str);
            sb2.append(":initializeProcessUidCache");
            Logger.verbose(sb2.toString(), "Initializing uid cache.");
            if (this.mDelegate != null) {
                Logger.warn(str + ":initializeProcessUidCache", "Using swapped delegate cache.");
                return this.mDelegate.getTokenCache(iPlatformComponents, i10);
            }
            return getTokenCache(iPlatformComponents, iPlatformComponents.getEncryptedNameValueStore(SharedPreferencesAccountCredentialCache.getBrokerUidSequesteredFilename(i10), iPlatformComponents.getStorageEncryptionManager(), String.class), false);
        }
        throw new NullPointerException("components is marked non-null but is null");
    }

    private List<ICacheRecord> loadAggregatedAccountData(@NonNull AbstractAuthenticationScheme abstractAuthenticationScheme, @NonNull ICacheRecord iCacheRecord) {
        if (abstractAuthenticationScheme != null) {
            if (iCacheRecord != null) {
                String clientId = iCacheRecord.getAccessToken().getClientId();
                String target = iCacheRecord.getAccessToken().getTarget();
                String environment = iCacheRecord.getAccessToken().getEnvironment();
                String applicationIdentifier = iCacheRecord.getAccessToken().getApplicationIdentifier();
                String mamEnrollmentIdentifier = iCacheRecord.getAccessToken().getMamEnrollmentIdentifier();
                MsalOAuth2TokenCache tokenCacheForClient = getTokenCacheForClient(clientId, environment, this.mUid);
                if (tokenCacheForClient == null) {
                    Logger.warn(TAG + ":loadAggregatedAccountData", "Cache not found for clientid: " + clientId + "environment:" + environment + "processUid: " + this.mUid);
                    return null;
                }
                return tokenCacheForClient.loadWithAggregatedAccountData(clientId, applicationIdentifier, mamEnrollmentIdentifier, target, iCacheRecord.getAccount(), abstractAuthenticationScheme);
            }
            throw new NullPointerException("cacheRecord is marked non-null but is null");
        }
        throw new NullPointerException("authScheme is marked non-null but is null");
    }

    private AccountDeletionRecord removeAccountInternal(String str, String str2, String str3, String str4, boolean z10) {
        int i10;
        List<BrokerApplicationMetadata> all = this.mApplicationMetadataCache.getAll();
        ArrayList<AccountDeletionRecord> arrayList = new ArrayList();
        for (BrokerApplicationMetadata brokerApplicationMetadata : all) {
            String clientId = brokerApplicationMetadata.getClientId();
            String environment = brokerApplicationMetadata.getEnvironment();
            if (z10) {
                i10 = brokerApplicationMetadata.getUid();
            } else {
                i10 = this.mUid;
            }
            MsalOAuth2TokenCache tokenCacheForClient = getTokenCacheForClient(clientId, environment, i10);
            if (tokenCacheForClient != null) {
                arrayList.add(tokenCacheForClient.removeAccount(str, str2, str3, str4));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (AccountDeletionRecord accountDeletionRecord : arrayList) {
            arrayList2.addAll(accountDeletionRecord);
        }
        Logger.info(TAG + ":removeAccountInternal", "Deleted [" + arrayList2.size() + "] AccountRecords.");
        return new AccountDeletionRecord(arrayList2);
    }

    private void targetCacheSetSingleSignOnState(@NonNull GenericAccount genericaccount, @NonNull GenericRefreshToken genericrefreshtoken, MsalOAuth2TokenCache msalOAuth2TokenCache) {
        if (genericaccount != null) {
            if (genericrefreshtoken != null) {
                msalOAuth2TokenCache.setSingleSignOnState(genericaccount, genericrefreshtoken);
                return;
            }
            throw new NullPointerException("refreshToken is marked non-null but is null");
        }
        throw new NullPointerException("account is marked non-null but is null");
    }

    private void updateApplicationMetadataCache(@NonNull String str, @NonNull String str2, String str3, int i10) {
        if (str != null) {
            if (str2 != null) {
                BrokerApplicationMetadata brokerApplicationMetadata = new BrokerApplicationMetadata();
                brokerApplicationMetadata.setClientId(str);
                brokerApplicationMetadata.setEnvironment(str2);
                brokerApplicationMetadata.setFoci(str3);
                brokerApplicationMetadata.setUid(i10);
                StringBuilder sb2 = new StringBuilder();
                String str4 = TAG;
                sb2.append(str4);
                sb2.append(":updateApplicationMetadataCache");
                Logger.verbose(sb2.toString(), "Adding cache entry for clientId: [" + str + b9.i.f23668e);
                String str5 = str4 + ":updateApplicationMetadataCache";
                Logger.info(str5, "Cache updated successfully? [" + this.mApplicationMetadataCache.insert(brokerApplicationMetadata) + b9.i.f23668e);
                return;
            }
            throw new NullPointerException("environment is marked non-null but is null");
        }
        throw new NullPointerException("clientId is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2TokenCache
    public void clearAll() {
        for (BrokerApplicationMetadata brokerApplicationMetadata : this.mApplicationMetadataCache.getAll()) {
            MsalOAuth2TokenCache tokenCacheForClient = getTokenCacheForClient(brokerApplicationMetadata.getClientId(), brokerApplicationMetadata.getEnvironment(), brokerApplicationMetadata.getUid());
            if (tokenCacheForClient != null) {
                tokenCacheForClient.clearAll();
            }
        }
        this.mFociCache.clearAll();
        this.mApplicationMetadataCache.clear();
    }

    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2TokenCache
    public AccountRecord getAccount(String str, @NonNull String str2, @NonNull String str3, String str4) {
        if (str2 != null) {
            if (str3 != null) {
                if (str != null) {
                    OAuth2TokenCache tokenCacheForClient = getTokenCacheForClient(str2, str, this.mUid);
                    if (tokenCacheForClient == null) {
                        Logger.verbose(TAG + ":getAccount", "Target cache was null. Using FOCI cache.");
                        tokenCacheForClient = this.mFociCache;
                    }
                    return tokenCacheForClient.getAccount(str, str2, str3, str4);
                }
                Iterator<OAuth2TokenCache> it2 = getTokenCachesForClientId(str2).iterator();
                AccountRecord accountRecord = null;
                while (accountRecord == null && it2.hasNext()) {
                    accountRecord = it2.next().getAccount(null, str2, str3, str4);
                }
                return accountRecord;
            }
            throw new NullPointerException("homeAccountId is marked non-null but is null");
        }
        throw new NullPointerException("clientId is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2TokenCache
    public AccountRecord getAccountByHomeAccountId(String str, @NonNull String str2, @NonNull String str3) {
        boolean z10;
        if (str2 != null) {
            if (str3 != null) {
                StringBuilder sb2 = new StringBuilder();
                String str4 = TAG;
                sb2.append(str4);
                sb2.append("getAccountByHomeAccountId");
                Logger.verbose(sb2.toString(), "Loading account by home account id.");
                if (str != null) {
                    MsalOAuth2TokenCache tokenCacheForClient = getTokenCacheForClient(str2, str, this.mUid);
                    String str5 = str4 + "getAccountByHomeAccountId";
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("Loading from FOCI cache? [");
                    if (tokenCacheForClient == null) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    sb3.append(z10);
                    sb3.append(b9.i.f23668e);
                    Logger.info(str5, sb3.toString());
                    if (tokenCacheForClient != null) {
                        return tokenCacheForClient.getAccountByHomeAccountId(str, str2, str3);
                    }
                    return this.mFociCache.getAccountByHomeAccountId(str, str2, str3);
                }
                Iterator<OAuth2TokenCache> it2 = getTokenCachesForClientId(str2).iterator();
                AccountRecord accountRecord = null;
                while (accountRecord == null && it2.hasNext()) {
                    accountRecord = it2.next().getAccountByHomeAccountId(null, str2, str3);
                }
                return accountRecord;
            }
            throw new NullPointerException("homeAccountId is marked non-null but is null");
        }
        throw new NullPointerException("clientId is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2TokenCache
    public AccountRecord getAccountByLocalAccountId(String str, @NonNull String str2, @NonNull String str3) {
        boolean z10;
        if (str2 != null) {
            if (str3 != null) {
                StringBuilder sb2 = new StringBuilder();
                String str4 = TAG;
                sb2.append(str4);
                sb2.append(":getAccountByLocalAccountId");
                Logger.verbose(sb2.toString(), "Loading account by local account id.");
                if (str != null) {
                    MsalOAuth2TokenCache tokenCacheForClient = getTokenCacheForClient(str2, str, this.mUid);
                    String str5 = str4 + ":getAccountByLocalAccountId";
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("Loading from FOCI cache? [");
                    if (tokenCacheForClient == null) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    sb3.append(z10);
                    sb3.append(b9.i.f23668e);
                    Logger.info(str5, sb3.toString());
                    if (tokenCacheForClient != null) {
                        return tokenCacheForClient.getAccountByLocalAccountId(str, str2, str3);
                    }
                    return this.mFociCache.getAccountByLocalAccountId(str, str2, str3);
                }
                Iterator<OAuth2TokenCache> it2 = getTokenCachesForClientId(str2).iterator();
                AccountRecord accountRecord = null;
                while (accountRecord == null && it2.hasNext()) {
                    accountRecord = it2.next().getAccountByLocalAccountId(null, str2, str3);
                }
                return accountRecord;
            }
            throw new NullPointerException("localAccountId is marked non-null but is null");
        }
        throw new NullPointerException("clientId is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2TokenCache
    public ICacheRecord getAccountWithAggregatedAccountDataByLocalAccountId(String str, @NonNull String str2, @NonNull String str3) {
        boolean z10;
        if (str2 != null) {
            if (str3 != null) {
                if (str != null) {
                    MsalOAuth2TokenCache tokenCacheForClient = getTokenCacheForClient(str2, str, this.mUid);
                    String str4 = TAG + ":getAccountWithAggregatedAccountDataByLocalAccountId";
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Loading from FOCI cache? [");
                    if (tokenCacheForClient == null) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    sb2.append(z10);
                    sb2.append(b9.i.f23668e);
                    Logger.info(str4, sb2.toString());
                    if (tokenCacheForClient != null) {
                        return tokenCacheForClient.getAccountWithAggregatedAccountDataByLocalAccountId(str, str2, str3);
                    }
                    return this.mFociCache.getAccountWithAggregatedAccountDataByLocalAccountId(str, str2, str3);
                }
                Iterator<OAuth2TokenCache> it2 = getTokenCachesForClientId(str2).iterator();
                ICacheRecord iCacheRecord = null;
                while (iCacheRecord == null && it2.hasNext()) {
                    iCacheRecord = it2.next().getAccountWithAggregatedAccountDataByLocalAccountId(null, str2, str3);
                }
                return iCacheRecord;
            }
            throw new NullPointerException("localAccountId is marked non-null but is null");
        }
        throw new NullPointerException("clientId is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2TokenCache
    public List<AccountRecord> getAccounts(String str, @NonNull String str2) {
        if (str2 != null) {
            ArrayList arrayList = new ArrayList();
            if (str != null) {
                MsalOAuth2TokenCache tokenCacheForClient = getTokenCacheForClient(str2, str, this.mUid);
                if (tokenCacheForClient != null) {
                    arrayList.addAll(tokenCacheForClient.getAccounts(str, str2));
                } else {
                    Logger.warn(TAG + ":getAccounts (2 param)", "No caches to inspect.");
                }
            } else {
                for (OAuth2TokenCache oAuth2TokenCache : getTokenCachesForClientId(str2)) {
                    if (oAuth2TokenCache != null) {
                        arrayList.addAll(oAuth2TokenCache.getAccounts(null, str2));
                    }
                }
                Logger.verbose(TAG + ":getAccounts (2 param)", "Found [" + arrayList.size() + "] accounts.");
            }
            return arrayList;
        }
        throw new NullPointerException("clientId is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2TokenCache
    public List<ICacheRecord> getAccountsWithAggregatedAccountData(String str, @NonNull String str2, @NonNull String str3) {
        if (str2 != null) {
            if (str3 != null) {
                if (str != null) {
                    OAuth2TokenCache tokenCacheForClient = getTokenCacheForClient(str2, str, this.mUid);
                    if (tokenCacheForClient == null) {
                        Logger.verbose(TAG + ":getAccountsWithAggregatedAccountData", "Falling back to FoCI cache...");
                        tokenCacheForClient = this.mFociCache;
                    }
                    return tokenCacheForClient.getAccountsWithAggregatedAccountData(str, str2, str3);
                }
                List<OAuth2TokenCache> tokenCachesForClientId = getTokenCachesForClientId(str2);
                ArrayList arrayList = new ArrayList();
                for (OAuth2TokenCache oAuth2TokenCache : tokenCachesForClientId) {
                    arrayList.addAll(oAuth2TokenCache.getAccountsWithAggregatedAccountData(null, str2, str3));
                }
                return arrayList;
            }
            throw new NullPointerException("homeAccountId is marked non-null but is null");
        }
        throw new NullPointerException("clientId is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2TokenCache
    protected Set<String> getAllClientIds() {
        return this.mApplicationMetadataCache.getAllClientIds();
    }

    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2TokenCache
    public List<AccountRecord> getAllTenantAccountsForAccountByClientId(@NonNull String str, @NonNull AccountRecord accountRecord) {
        if (str != null) {
            if (accountRecord != null) {
                MsalOAuth2TokenCache tokenCacheForClient = getTokenCacheForClient(str, accountRecord.getEnvironment(), this.mUid);
                if (tokenCacheForClient == null) {
                    Logger.warn(TAG + ":getAllTenantAccountsForAccountByClientId", "Cache not found for clientid: " + str + "environment:" + accountRecord.getEnvironment() + "processUid: " + this.mUid);
                    return Collections.emptyList();
                }
                return tokenCacheForClient.getAllTenantAccountsForAccountByClientId(str, accountRecord);
            }
            throw new NullPointerException("accountRecord is marked non-null but is null");
        }
        throw new NullPointerException("clientId is marked non-null but is null");
    }

    public List<ICacheRecord> getFociCacheRecords() {
        ArrayList arrayList = new ArrayList();
        for (BrokerApplicationMetadata brokerApplicationMetadata : this.mApplicationMetadataCache.getAllFociApplicationMetadata()) {
            for (AccountRecord accountRecord : this.mFociCache.getAccounts(brokerApplicationMetadata.getEnvironment(), brokerApplicationMetadata.getClientId())) {
                String homeAccountId = accountRecord.getHomeAccountId();
                String environment = accountRecord.getEnvironment();
                String clientId = brokerApplicationMetadata.getClientId();
                String realm = accountRecord.getRealm();
                List<Credential> credentialsFilteredBy = this.mFociCache.getAccountCredentialCache().getCredentialsFilteredBy(homeAccountId, environment, CredentialType.RefreshToken, clientId, null, null, null, null, null);
                List<Credential> credentialsFilteredBy2 = this.mFociCache.getAccountCredentialCache().getCredentialsFilteredBy(homeAccountId, environment, CredentialType.V1IdToken, clientId, null, null, realm, null, null);
                List<Credential> credentialsFilteredBy3 = this.mFociCache.getAccountCredentialCache().getCredentialsFilteredBy(homeAccountId, environment, CredentialType.IdToken, clientId, null, null, realm, null, null);
                if (!credentialsFilteredBy.isEmpty()) {
                    CacheRecord.CacheRecordBuilder builder = CacheRecord.builder();
                    builder.account(accountRecord);
                    builder.refreshToken((RefreshTokenRecord) credentialsFilteredBy.get(0));
                    if (!credentialsFilteredBy2.isEmpty()) {
                        Logger.verbose(TAG + ":getFociCacheRecords", "Found [" + credentialsFilteredBy2.size() + "] V1IdTokens");
                        builder.v1IdToken((IdTokenRecord) credentialsFilteredBy2.get(0));
                    } else {
                        Logger.warn(TAG + ":getFociCacheRecords", "No V1IdTokens exist for this account.");
                    }
                    if (!credentialsFilteredBy3.isEmpty()) {
                        Logger.verbose(TAG + ":getFociCacheRecords", "Found [" + credentialsFilteredBy3.size() + "] IdTokens");
                        builder.idToken((IdTokenRecord) credentialsFilteredBy3.get(0));
                    } else {
                        Logger.warn(TAG + ":getFociCacheRecords", "No IdTokens exist for this account.");
                    }
                    arrayList.add(builder.build());
                }
            }
        }
        return arrayList;
    }

    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2TokenCache
    public List<IdTokenRecord> getIdTokensForAccountRecord(@NonNull String str, @NonNull AccountRecord accountRecord) {
        if (str != null) {
            if (accountRecord != null) {
                MsalOAuth2TokenCache tokenCacheForClient = getTokenCacheForClient(str, accountRecord.getEnvironment(), this.mUid);
                if (tokenCacheForClient == null) {
                    Logger.warn(TAG + ":getIdTokensForAccountRecord", "Cache not found for clientid: " + str + "environment:" + accountRecord.getEnvironment() + "processUid: " + this.mUid);
                    return Collections.emptyList();
                }
                return tokenCacheForClient.getIdTokensForAccountRecord(str, accountRecord);
            }
            throw new NullPointerException("accountRecord is marked non-null but is null");
        }
        throw new NullPointerException("clientId is marked non-null but is null");
    }

    public boolean isClientIdKnownToCache(@NonNull String str) {
        if (str != null) {
            return getAllClientIds().contains(str);
        }
        throw new NullPointerException("clientId is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2TokenCache
    public ICacheRecord load(@NonNull String str, @NonNull String str2, String str3, String str4, @NonNull AccountRecord accountRecord, @NonNull AbstractAuthenticationScheme abstractAuthenticationScheme) {
        boolean z10;
        boolean z11;
        ICacheRecord load;
        if (str != null) {
            if (str2 != null) {
                if (accountRecord != null) {
                    if (abstractAuthenticationScheme != null) {
                        StringBuilder sb2 = new StringBuilder();
                        String str5 = TAG;
                        sb2.append(str5);
                        sb2.append(":load");
                        Logger.verbose(sb2.toString(), "Performing lookup in app-specific cache.");
                        BrokerApplicationMetadata metadata = this.mApplicationMetadataCache.getMetadata(str, accountRecord.getEnvironment(), this.mUid);
                        boolean z12 = true;
                        if (metadata != null) {
                            if (metadata.getFoci() != null) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            Logger.info(str5 + ":load", "App is known foci? " + z10);
                        } else {
                            z10 = false;
                        }
                        MsalOAuth2TokenCache tokenCacheForClient = getTokenCacheForClient(str, accountRecord.getEnvironment(), this.mUid);
                        if (tokenCacheForClient != null && !z10) {
                            z11 = false;
                        } else {
                            z11 = true;
                        }
                        Logger.info(str5 + ":load", "Loading from FOCI cache? [" + z11 + b9.i.f23668e);
                        if (z11) {
                            load = this.mFociCache.loadByFamilyId(str, str4, accountRecord, abstractAuthenticationScheme);
                        } else {
                            load = tokenCacheForClient.load(str, str2, str3, str4, accountRecord, abstractAuthenticationScheme);
                        }
                        if (load.getRefreshToken() == null) {
                            z12 = false;
                        }
                        Logger.verbose(str5 + ":load", "Result found? [" + z12 + b9.i.f23668e);
                        return load;
                    }
                    throw new NullPointerException("authScheme is marked non-null but is null");
                }
                throw new NullPointerException("account is marked non-null but is null");
            }
            throw new NullPointerException("applicationIdentifier is marked non-null but is null");
        }
        throw new NullPointerException("clientId is marked non-null but is null");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0092 A[Catch: all -> 0x00f9, TryCatch #0 {, blocks: (B:8:0x0011, B:10:0x0021, B:14:0x002a, B:16:0x0053, B:20:0x005c, B:26:0x0081, B:28:0x0092, B:32:0x00b9, B:34:0x00bf, B:38:0x00cd, B:39:0x00f7, B:30:0x00a3, B:31:0x00aa), top: B:52:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a1  */
    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2TokenCache
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<com.microsoft.identity.common.java.cache.ICacheRecord> loadWithAggregatedAccountData(@lombok.NonNull java.lang.String r15, @lombok.NonNull java.lang.String r16, java.lang.String r17, java.lang.String r18, @lombok.NonNull com.microsoft.identity.common.java.dto.AccountRecord r19, @lombok.NonNull com.microsoft.identity.common.java.authscheme.AbstractAuthenticationScheme r20) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.identity.common.java.cache.BrokerOAuth2TokenCache.loadWithAggregatedAccountData(java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.microsoft.identity.common.java.dto.AccountRecord, com.microsoft.identity.common.java.authscheme.AbstractAuthenticationScheme):java.util.List");
    }

    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2TokenCache
    public AccountDeletionRecord removeAccount(String str, String str2, String str3, String str4) {
        return removeAccountInternal(str, str2, str3, str4, false);
    }

    public AccountDeletionRecord removeAccountFromDevice(@NonNull AccountRecord accountRecord) {
        if (accountRecord != null) {
            Set<String> allClientIds = this.mApplicationMetadataCache.getAllClientIds();
            Logger.info(TAG + ":removeAccountFromDevice", "Found [" + allClientIds.size() + "] client ids.");
            ArrayList<AccountDeletionRecord> arrayList = new ArrayList();
            for (String str : allClientIds) {
                arrayList.add(removeAccountInternal(accountRecord.getEnvironment(), str, accountRecord.getHomeAccountId(), null, true));
            }
            ArrayList arrayList2 = new ArrayList();
            for (AccountDeletionRecord accountDeletionRecord : arrayList) {
                arrayList2.addAll(accountDeletionRecord);
            }
            Logger.info(TAG + ":removeAccountFromDevice", "Deleted [" + arrayList2.size() + "] AccountRecords.");
            return new AccountDeletionRecord(arrayList2);
        }
        throw new NullPointerException("accountRecord is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2TokenCache
    public boolean removeCredential(@NonNull Credential credential) {
        boolean z10;
        if (credential != null) {
            MsalOAuth2TokenCache tokenCacheForClient = getTokenCacheForClient(credential.getClientId(), credential.getEnvironment(), this.mUid);
            if (tokenCacheForClient != null) {
                z10 = tokenCacheForClient.removeCredential(credential);
            } else {
                Logger.warn(TAG + ":removeCredential", "Could not remove credential. Cache not found.");
                z10 = false;
            }
            Logger.verbose(TAG + ":removeCredential", "Credential removed? [" + z10 + b9.i.f23668e);
            return z10;
        }
        throw new NullPointerException("credential is marked non-null but is null");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2TokenCache
    public /* bridge */ /* synthetic */ ICacheRecord save(@NonNull OAuth2Strategy oAuth2Strategy, @NonNull AuthorizationRequest authorizationRequest, @NonNull TokenResponse tokenResponse) {
        return save((BrokerOAuth2TokenCache<GenericOAuth2Strategy, GenericAuthorizationRequest, GenericTokenResponse, GenericAccount, GenericRefreshToken>) oAuth2Strategy, (OAuth2Strategy) authorizationRequest, (AuthorizationRequest) ((MicrosoftTokenResponse) tokenResponse));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2TokenCache
    public /* bridge */ /* synthetic */ List saveAndLoadAggregatedAccountData(@NonNull OAuth2Strategy oAuth2Strategy, @NonNull AuthorizationRequest authorizationRequest, @NonNull TokenResponse tokenResponse) {
        return saveAndLoadAggregatedAccountData((BrokerOAuth2TokenCache<GenericOAuth2Strategy, GenericAuthorizationRequest, GenericTokenResponse, GenericAccount, GenericRefreshToken>) oAuth2Strategy, (OAuth2Strategy) authorizationRequest, (AuthorizationRequest) ((MicrosoftTokenResponse) tokenResponse));
    }

    public void setSingleSignOnState(@NonNull String str, @NonNull GenericAccount genericaccount, @NonNull GenericRefreshToken genericrefreshtoken) {
        MsalOAuth2TokenCache initializeProcessUidCache;
        if (str != null) {
            if (genericaccount != null) {
                if (genericrefreshtoken != null) {
                    boolean isFamilyRefreshToken = genericrefreshtoken.getIsFamilyRefreshToken();
                    int parseInt = Integer.parseInt(str);
                    if (isFamilyRefreshToken) {
                        Logger.verbose(TAG + ":setSingleSignOnState", "Saving tokens to foci cache.");
                        initializeProcessUidCache = this.mFociCache;
                    } else {
                        initializeProcessUidCache = initializeProcessUidCache(getComponents(), parseInt);
                    }
                    try {
                        targetCacheSetSingleSignOnState(genericaccount, genericrefreshtoken, initializeProcessUidCache);
                        updateApplicationMetadataCache(genericrefreshtoken.getClientId(), genericrefreshtoken.getEnvironment(), genericrefreshtoken.getFamilyId(), parseInt);
                        return;
                    } catch (ClientException unused) {
                        Logger.warn(TAG + ":setSingleSignOnState", "Failed to save account/refresh token. Skipping.");
                        return;
                    }
                }
                throw new NullPointerException("refreshToken is marked non-null but is null");
            }
            throw new NullPointerException("account is marked non-null but is null");
        }
        throw new NullPointerException("uidStr is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2TokenCache
    public AccountDeletionRecord removeAccount(String str, String str2, String str3, String str4, CredentialType... credentialTypeArr) {
        throw new UnsupportedOperationException(OAuth2TokenCache.ERR_UNSUPPORTED_OPERATION);
    }

    @Deprecated
    public ICacheRecord save(@NonNull AccountRecord accountRecord, @NonNull IdTokenRecord idTokenRecord, @NonNull AccessTokenRecord accessTokenRecord, String str) {
        ICacheRecord save;
        if (accountRecord != null) {
            if (idTokenRecord != null) {
                if (accessTokenRecord != null) {
                    boolean z10 = !StringUtil.isNullOrEmpty(str);
                    StringBuilder sb2 = new StringBuilder();
                    String str2 = TAG;
                    sb2.append(str2);
                    sb2.append(":save (4 args)");
                    Logger.info(sb2.toString(), "Saving to FOCI cache? [" + z10 + b9.i.f23668e);
                    if (z10) {
                        save = this.mFociCache.save(accountRecord, idTokenRecord, accessTokenRecord);
                    } else {
                        MsalOAuth2TokenCache tokenCacheForClient = getTokenCacheForClient(idTokenRecord.getClientId(), idTokenRecord.getEnvironment(), this.mUid);
                        if (tokenCacheForClient == null) {
                            Logger.warn(str2 + ":save (4 args)", "Existing cache not found. A new one will be created.");
                            tokenCacheForClient = initializeProcessUidCache(getComponents(), this.mUid);
                        }
                        save = tokenCacheForClient.save(accountRecord, idTokenRecord, accessTokenRecord);
                    }
                    updateApplicationMetadataCache(save.getAccessToken().getClientId(), save.getAccessToken().getEnvironment(), str, this.mUid);
                    return save;
                }
                throw new NullPointerException("accessTokenRecord is marked non-null but is null");
            }
            throw new NullPointerException("idTokenRecord is marked non-null but is null");
        }
        throw new NullPointerException("accountRecord is marked non-null but is null");
    }

    @Deprecated
    public synchronized List<ICacheRecord> saveAndLoadAggregatedAccountData(@NonNull AccountRecord accountRecord, @NonNull IdTokenRecord idTokenRecord, @NonNull AccessTokenRecord accessTokenRecord, String str, @NonNull AbstractAuthenticationScheme abstractAuthenticationScheme) {
        List<ICacheRecord> loadAggregatedAccountData;
        if (accountRecord != null) {
            if (idTokenRecord != null) {
                if (accessTokenRecord != null) {
                    if (abstractAuthenticationScheme != null) {
                        synchronized (this) {
                            loadAggregatedAccountData = loadAggregatedAccountData(abstractAuthenticationScheme, save(accountRecord, idTokenRecord, accessTokenRecord, str));
                        }
                        return loadAggregatedAccountData;
                    }
                    throw new NullPointerException("authScheme is marked non-null but is null");
                }
                throw new NullPointerException("accessTokenRecord is marked non-null but is null");
            }
            throw new NullPointerException("idTokenRecord is marked non-null but is null");
        }
        throw new NullPointerException("accountRecord is marked non-null but is null");
        return loadAggregatedAccountData;
    }

    private MsalOAuth2TokenCache getTokenCacheForClient(@NonNull String str, @NonNull String str2, int i10) {
        if (str != null) {
            if (str2 != null) {
                BrokerApplicationMetadata metadata = this.mApplicationMetadataCache.getMetadata(str, str2, i10);
                String str3 = TAG + ":getTokenCacheForClient(id, env, uid)";
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Found metadata? ");
                sb2.append(metadata != null);
                Logger.info(str3, sb2.toString());
                return getTokenCacheForClient(metadata);
            }
            throw new NullPointerException("environment is marked non-null but is null");
        }
        throw new NullPointerException("clientId is marked non-null but is null");
    }

    public BrokerOAuth2TokenCache(@NonNull IPlatformComponents iPlatformComponents, int i10, @NonNull IBrokerApplicationMetadataCache iBrokerApplicationMetadataCache, @NonNull ProcessUidCacheFactory processUidCacheFactory, @NonNull MicrosoftFamilyOAuth2TokenCache microsoftFamilyOAuth2TokenCache) {
        super(iPlatformComponents);
        this.mDelegate = null;
        if (iPlatformComponents == null) {
            throw new NullPointerException("components is marked non-null but is null");
        }
        if (iBrokerApplicationMetadataCache == null) {
            throw new NullPointerException("applicationMetadataCache is marked non-null but is null");
        }
        if (processUidCacheFactory == null) {
            throw new NullPointerException("delegate is marked non-null but is null");
        }
        if (microsoftFamilyOAuth2TokenCache != null) {
            StringBuilder sb2 = new StringBuilder();
            String str = TAG;
            sb2.append(str);
            sb2.append("ctor");
            String sb3 = sb2.toString();
            Logger.verbose(sb3, "Init::" + str);
            this.mApplicationMetadataCache = iBrokerApplicationMetadataCache;
            this.mUid = i10;
            this.mDelegate = processUidCacheFactory;
            this.mFociCache = microsoftFamilyOAuth2TokenCache;
            return;
        }
        throw new NullPointerException("fociCache is marked non-null but is null");
    }

    public synchronized List<ICacheRecord> saveAndLoadAggregatedAccountData(@NonNull AccountRecord accountRecord, @NonNull IdTokenRecord idTokenRecord, @NonNull AccessTokenRecord accessTokenRecord, RefreshTokenRecord refreshTokenRecord, String str, @NonNull AbstractAuthenticationScheme abstractAuthenticationScheme) {
        List<ICacheRecord> loadAggregatedAccountData;
        if (accountRecord != null) {
            if (idTokenRecord != null) {
                if (accessTokenRecord != null) {
                    if (abstractAuthenticationScheme != null) {
                        synchronized (this) {
                            loadAggregatedAccountData = loadAggregatedAccountData(abstractAuthenticationScheme, save(accountRecord, idTokenRecord, accessTokenRecord, refreshTokenRecord, str));
                        }
                        return loadAggregatedAccountData;
                    }
                    throw new NullPointerException("authScheme is marked non-null but is null");
                }
                throw new NullPointerException("accessTokenRecord is marked non-null but is null");
            }
            throw new NullPointerException("idTokenRecord is marked non-null but is null");
        }
        throw new NullPointerException("accountRecord is marked non-null but is null");
        return loadAggregatedAccountData;
    }

    @Override // com.microsoft.identity.common.java.providers.oauth2.OAuth2TokenCache
    public List<ICacheRecord> getAccountsWithAggregatedAccountData(String str, @NonNull String str2) {
        if (str2 != null) {
            if (str != null) {
                OAuth2TokenCache tokenCacheForClient = getTokenCacheForClient(str2, str, this.mUid);
                if (tokenCacheForClient == null) {
                    Logger.verbose(TAG + ":getAccountsWithAggregatedAccountData", "Falling back to FoCI cache...");
                    tokenCacheForClient = this.mFociCache;
                }
                return tokenCacheForClient.getAccountsWithAggregatedAccountData(str, str2);
            }
            List<OAuth2TokenCache> tokenCachesForClientId = getTokenCachesForClientId(str2);
            ArrayList arrayList = new ArrayList();
            for (OAuth2TokenCache oAuth2TokenCache : tokenCachesForClientId) {
                arrayList.addAll(oAuth2TokenCache.getAccountsWithAggregatedAccountData(null, str2));
            }
            return arrayList;
        }
        throw new NullPointerException("clientId is marked non-null but is null");
    }

    public List<AccountRecord> getAccounts() {
        HashSet hashSet = new HashSet();
        for (BrokerApplicationMetadata brokerApplicationMetadata : this.mApplicationMetadataCache.getAll()) {
            MsalOAuth2TokenCache tokenCacheForClient = getTokenCacheForClient(brokerApplicationMetadata);
            if (tokenCacheForClient != null) {
                hashSet.addAll(tokenCacheForClient.getAccountCredentialCache().getAccounts());
            }
        }
        hashSet.addAll(this.mFociCache.getAccountCredentialCache().getAccounts());
        ArrayList arrayList = new ArrayList(hashSet);
        Logger.verbose(TAG + ":getAccounts", "Found [" + arrayList.size() + "] accounts.");
        return arrayList;
    }

    public ICacheRecord save(@NonNull AccountRecord accountRecord, @NonNull IdTokenRecord idTokenRecord, @NonNull AccessTokenRecord accessTokenRecord, RefreshTokenRecord refreshTokenRecord, String str) {
        ICacheRecord save;
        if (accountRecord != null) {
            if (idTokenRecord != null) {
                if (accessTokenRecord != null) {
                    boolean z10 = !StringUtil.isNullOrEmpty(str);
                    Logger.info(TAG + ":save (5 args)", "Saving to FOCI cache? [" + z10 + b9.i.f23668e);
                    if (z10) {
                        save = this.mFociCache.save(accountRecord, idTokenRecord, accessTokenRecord, refreshTokenRecord);
                    } else {
                        save = initializeProcessUidCache(getComponents(), this.mUid).save(accountRecord, idTokenRecord, accessTokenRecord, refreshTokenRecord);
                    }
                    updateApplicationMetadataCache(save.getAccessToken().getClientId(), save.getAccessToken().getEnvironment(), str, this.mUid);
                    return save;
                }
                throw new NullPointerException("accessTokenRecord is marked non-null but is null");
            }
            throw new NullPointerException("idTokenRecord is marked non-null but is null");
        }
        throw new NullPointerException("accountRecord is marked non-null but is null");
    }

    public List<ICacheRecord> saveAndLoadAggregatedAccountData(@NonNull GenericOAuth2Strategy genericoauth2strategy, @NonNull GenericAuthorizationRequest genericauthorizationrequest, @NonNull GenericTokenResponse generictokenresponse) {
        OAuth2TokenCache initializeProcessUidCache;
        List<ICacheRecord> saveAndLoadAggregatedAccountData;
        if (genericoauth2strategy != null) {
            if (genericauthorizationrequest != null) {
                if (generictokenresponse != null) {
                    synchronized (this) {
                        boolean z10 = !StringUtil.isNullOrEmpty(generictokenresponse.getFamilyId());
                        Logger.info(TAG + ":saveAndLoadAggregatedAccountData", "Saving to FOCI cache? [" + z10 + b9.i.f23668e);
                        if (z10) {
                            initializeProcessUidCache = this.mFociCache;
                        } else {
                            initializeProcessUidCache = initializeProcessUidCache(getComponents(), this.mUid);
                        }
                        saveAndLoadAggregatedAccountData = initializeProcessUidCache.saveAndLoadAggregatedAccountData(genericoauth2strategy, genericauthorizationrequest, generictokenresponse);
                        ICacheRecord iCacheRecord = saveAndLoadAggregatedAccountData.get(0);
                        updateApplicationMetadataCache(iCacheRecord.getRefreshToken().getClientId(), iCacheRecord.getRefreshToken().getEnvironment(), iCacheRecord.getRefreshToken().getFamilyId(), this.mUid);
                    }
                    return saveAndLoadAggregatedAccountData;
                }
                throw new NullPointerException("response is marked non-null but is null");
            }
            throw new NullPointerException("request is marked non-null but is null");
        }
        throw new NullPointerException("oAuth2Strategy is marked non-null but is null");
    }

    public ICacheRecord save(@NonNull GenericOAuth2Strategy genericoauth2strategy, @NonNull GenericAuthorizationRequest genericauthorizationrequest, @NonNull GenericTokenResponse generictokenresponse) {
        OAuth2TokenCache initializeProcessUidCache;
        if (genericoauth2strategy != null) {
            if (genericauthorizationrequest != null) {
                if (generictokenresponse != null) {
                    boolean z10 = !StringUtil.isNullOrEmpty(generictokenresponse.getFamilyId());
                    if (z10) {
                        Logger.verbose(TAG + ":save", "Received FOCI value: [" + generictokenresponse.getFamilyId() + b9.i.f23668e);
                    }
                    Logger.info(TAG + ":save", "Saving to FOCI cache? [" + z10 + b9.i.f23668e);
                    if (z10) {
                        initializeProcessUidCache = this.mFociCache;
                    } else {
                        initializeProcessUidCache = initializeProcessUidCache(getComponents(), this.mUid);
                    }
                    ICacheRecord save = initializeProcessUidCache.save(genericoauth2strategy, genericauthorizationrequest, generictokenresponse);
                    updateApplicationMetadataCache(save.getRefreshToken().getClientId(), save.getRefreshToken().getEnvironment(), save.getRefreshToken().getFamilyId(), this.mUid);
                    return save;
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
            if (idTokenRecord == null) {
                throw new NullPointerException("idTokenRecord is marked non-null but is null");
            }
            throw new UnsupportedOperationException(OAuth2TokenCache.ERR_UNSUPPORTED_OPERATION);
        }
        throw new NullPointerException("accountRecord is marked non-null but is null");
    }
}
