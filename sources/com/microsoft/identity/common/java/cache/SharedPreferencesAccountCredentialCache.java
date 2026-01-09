package com.microsoft.identity.common.java.cache;

import com.ironsource.b9;
import com.microsoft.identity.common.java.dto.AccessTokenRecord;
import com.microsoft.identity.common.java.dto.AccountRecord;
import com.microsoft.identity.common.java.dto.Credential;
import com.microsoft.identity.common.java.dto.CredentialType;
import com.microsoft.identity.common.java.dto.IdTokenRecord;
import com.microsoft.identity.common.java.dto.RefreshTokenRecord;
import com.microsoft.identity.common.java.interfaces.INameValueStorage;
import com.microsoft.identity.common.java.logging.Logger;
import com.microsoft.identity.common.java.util.StringUtil;
import com.microsoft.identity.common.java.util.ported.Predicate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class SharedPreferencesAccountCredentialCache extends AbstractAccountCredentialCache {
    public static final String BROKER_FOCI_ACCOUNT_CREDENTIAL_SHARED_PREFERENCES = "com.microsoft.identity.client.account_credential_cache.foci-1";
    public static final String DEFAULT_ACCOUNT_CREDENTIAL_SHARED_PREFERENCES = "com.microsoft.identity.client.account_credential_cache";
    private static final String TAG = "SharedPreferencesAccountCredentialCache";
    private final ICacheKeyValueDelegate mCacheValueDelegate;
    private final INameValueStorage<String> mSharedPreferencesFileManager;
    public static final AccountRecord EMPTY_ACCOUNT = new AccountRecord();
    public static final AccessTokenRecord EMPTY_AT = new AccessTokenRecord();
    public static final RefreshTokenRecord EMPTY_RT = new RefreshTokenRecord();
    public static final IdTokenRecord EMPTY_ID = new IdTokenRecord();
    public static final String DESERIALIZATION_FAILED = "Deserialization failed. Skipping ";
    public static final String ACCOUNT_RECORD_DESERIALIZATION_FAILED = DESERIALIZATION_FAILED + AccountRecord.class.getSimpleName();
    public static final String CREDENTIAL_DESERIALIZATION_FAILED = DESERIALIZATION_FAILED + Credential.class.getSimpleName();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.java.cache.SharedPreferencesAccountCredentialCache$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements Predicate<String> {
        AnonymousClass1() {
        }

        @Override // com.microsoft.identity.common.java.util.ported.Predicate
        public boolean test(String str) {
            return SharedPreferencesAccountCredentialCache.isAccount(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.java.cache.SharedPreferencesAccountCredentialCache$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass2 implements Predicate<String> {
        AnonymousClass2() {
        }

        @Override // com.microsoft.identity.common.java.util.ported.Predicate
        public boolean test(String str) {
            return SharedPreferencesAccountCredentialCache.isCredential(str);
        }
    }

    public SharedPreferencesAccountCredentialCache(@NonNull ICacheKeyValueDelegate iCacheKeyValueDelegate, @NonNull INameValueStorage<String> iNameValueStorage) {
        if (iCacheKeyValueDelegate != null) {
            if (iNameValueStorage != null) {
                String str = TAG;
                Logger.verbose(str, "Init: " + str);
                this.mSharedPreferencesFileManager = iNameValueStorage;
                this.mCacheValueDelegate = iCacheKeyValueDelegate;
                return;
            }
            throw new NullPointerException("sharedPreferencesFileManager is marked non-null but is null");
        }
        throw new NullPointerException("accountCacheValueDelegate is marked non-null but is null");
    }

    private Class<? extends Credential> credentialClassForType(@NonNull String str) {
        if (str != null) {
            String str2 = TAG + ":credentialClassForType";
            Logger.verbose(str2, "Resolving class for key/CredentialType...");
            Logger.verbosePII(str2, "Supplied key: [" + str + b9.i.f23668e);
            CredentialType credentialTypeForCredentialCacheKey = getCredentialTypeForCredentialCacheKey(str);
            if (credentialTypeForCredentialCacheKey == null) {
                return null;
            }
            Logger.verbose(str2, "CredentialType matched: [" + credentialTypeForCredentialCacheKey + b9.i.f23668e);
            return getTargetClassForCredentialType(str, credentialTypeForCredentialCacheKey);
        }
        throw new NullPointerException("cacheKey is marked non-null but is null");
    }

    @NonNull
    private Map<String, AccountRecord> getAccountsWithKeys() {
        Logger.verbose(TAG, "Loading Accounts + keys...");
        Iterator<Map.Entry<String, String>> allFilteredByKey = this.mSharedPreferencesFileManager.getAllFilteredByKey(new AnonymousClass1());
        HashMap hashMap = new HashMap();
        if (allFilteredByKey != null) {
            while (allFilteredByKey.hasNext()) {
                Map.Entry<String, String> next = allFilteredByKey.next();
                String key = next.getKey();
                AccountRecord accountRecord = (AccountRecord) this.mCacheValueDelegate.fromCacheValue(next.getValue().toString(), AccountRecord.class);
                if (accountRecord == null) {
                    Logger.warn(TAG, ACCOUNT_RECORD_DESERIALIZATION_FAILED);
                } else {
                    hashMap.put(key, accountRecord);
                }
            }
        }
        String str = TAG;
        Logger.verbose(str, "Returning [" + hashMap.size() + "] Accounts w/ keys...");
        return hashMap;
    }

    public static String getBrokerUidSequesteredFilename(int i10) {
        return "com.microsoft.identity.client.account_credential_cache.uid-" + i10;
    }

    public static CredentialType getCredentialTypeForCredentialCacheKey(@NonNull String str) {
        CredentialType credentialType;
        if (str != null) {
            String str2 = TAG + ":getCredentialTypeForCredentialCacheKey";
            if (!StringUtil.isNullOrEmpty(str)) {
                Logger.verbosePII(str2, "Evaluating cache key for CredentialType [" + str + b9.i.f23668e);
                HashSet hashSet = new HashSet();
                for (String str3 : CredentialType.valueSet()) {
                    hashSet.add(str3.toLowerCase(Locale.US));
                }
                Iterator it2 = hashSet.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        String str4 = (String) it2.next();
                        if (str.contains(CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR + str4 + CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR)) {
                            Logger.verbose(str2, "Cache key is a Credential type...");
                            credentialType = CredentialType.AccessToken;
                            if (credentialType.name().equalsIgnoreCase(str4)) {
                                break;
                            }
                            credentialType = CredentialType.AccessToken_With_AuthScheme;
                            if (credentialType.name().equalsIgnoreCase(str4)) {
                                break;
                            }
                            credentialType = CredentialType.RefreshToken;
                            if (credentialType.name().equalsIgnoreCase(str4)) {
                                break;
                            }
                            credentialType = CredentialType.IdToken;
                            if (credentialType.name().equalsIgnoreCase(str4)) {
                                break;
                            }
                            credentialType = CredentialType.V1IdToken;
                            if (credentialType.name().equalsIgnoreCase(str4)) {
                                break;
                            }
                            credentialType = CredentialType.PrimaryRefreshToken;
                            if (credentialType.name().equalsIgnoreCase(str4)) {
                                break;
                            }
                            Logger.warn(str2, "Unexpected credential type.");
                        }
                    } else {
                        credentialType = null;
                        break;
                    }
                }
                Logger.verbose(str2, "Cache key was type: [" + credentialType + b9.i.f23668e);
                return credentialType;
            }
            throw new IllegalArgumentException("Param [cacheKey] cannot be null.");
        }
        throw new NullPointerException("cacheKey is marked non-null but is null");
    }

    @NonNull
    private Map<String, Credential> getCredentialsWithKeys() {
        String str = TAG + ":getCredentialsWithKeys";
        Logger.verbose(str, "Loading Credentials with keys...");
        HashMap hashMap = new HashMap();
        Iterator<Map.Entry<String, String>> allFilteredByKey = this.mSharedPreferencesFileManager.getAllFilteredByKey(new AnonymousClass2());
        while (allFilteredByKey.hasNext()) {
            Map.Entry<String, String> next = allFilteredByKey.next();
            String key = next.getKey();
            Credential credential = (Credential) this.mCacheValueDelegate.fromCacheValue(next.getValue().toString(), credentialClassForType(key));
            if (credential == null) {
                Logger.warn(str, CREDENTIAL_DESERIALIZATION_FAILED);
            } else {
                hashMap.put(key, credential);
            }
        }
        Logger.verbose(str, "Loaded [" + hashMap.size() + "] Credentials...");
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isAccount(@NonNull String str) {
        boolean z10;
        if (str != null) {
            String str2 = TAG + ":isAccount";
            Logger.verbosePII(str2, "Evaluating cache key: [" + str + b9.i.f23668e);
            if (getCredentialTypeForCredentialCacheKey(str) == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            Logger.verbose(str2, "isAccount? [" + z10 + b9.i.f23668e);
            return z10;
        }
        throw new NullPointerException("cacheKey is marked non-null but is null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isCredential(@NonNull String str) {
        boolean z10;
        if (str != null) {
            String str2 = TAG + ":isCredential";
            Logger.verbosePII(str2, "Evaluating cache key: [" + str + b9.i.f23668e);
            if (getCredentialTypeForCredentialCacheKey(str) != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            Logger.verbose(str2, "isCredential? [" + z10 + b9.i.f23668e);
            return z10;
        }
        throw new NullPointerException("cacheKey is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.cache.IAccountCredentialCache
    public void clearAll() {
        String str = TAG + ":clearAll";
        Logger.info(str, "Clearing all SharedPreferences entries...");
        this.mSharedPreferencesFileManager.clear();
        Logger.info(str, "SharedPreferences cleared.");
    }

    @Override // com.microsoft.identity.common.java.cache.IAccountCredentialCache
    public AccountRecord getAccount(@NonNull String str) {
        if (str != null) {
            String str2 = TAG;
            Logger.verbose(str2, "Loading Account by key...");
            AccountRecord accountRecord = (AccountRecord) this.mCacheValueDelegate.fromCacheValue(this.mSharedPreferencesFileManager.get(str), AccountRecord.class);
            if (accountRecord == null) {
                Logger.warn(str2, ACCOUNT_RECORD_DESERIALIZATION_FAILED);
                return accountRecord;
            } else if (EMPTY_ACCOUNT.equals(accountRecord)) {
                Logger.warn(str2, "The returned Account was uninitialized. Removing...");
                this.mSharedPreferencesFileManager.remove(str);
                return null;
            } else {
                return accountRecord;
            }
        }
        throw new NullPointerException("cacheKey is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.cache.IAccountCredentialCache
    @NonNull
    public List<AccountRecord> getAccounts() {
        String str = TAG + ":getAccounts";
        Logger.verbose(str, "Loading Accounts...(no arg)");
        ArrayList arrayList = new ArrayList(getAccountsWithKeys().values());
        Logger.info(str, "Found [" + arrayList.size() + "] Accounts...");
        return arrayList;
    }

    @Override // com.microsoft.identity.common.java.cache.IAccountCredentialCache
    @NonNull
    public List<AccountRecord> getAccountsFilteredBy(String str, String str2, String str3) {
        String str4 = TAG + ":getAccountsFilteredBy";
        Logger.verbose(str4, "Loading Accounts...");
        List<AccountRecord> accountsFilteredByInternal = getAccountsFilteredByInternal(str, str2, str3, getAccounts());
        Logger.verbose(str4, "Found [" + accountsFilteredByInternal.size() + "] matching Accounts...");
        return accountsFilteredByInternal;
    }

    @Override // com.microsoft.identity.common.java.cache.IAccountCredentialCache
    public Credential getCredential(@NonNull String str) {
        Class<? extends Credential> cls;
        Credential credential;
        if (str != null) {
            String str2 = TAG;
            Logger.verbose(str2, "getCredential()");
            Logger.verbosePII(str2, "Using cache key: [" + str + b9.i.f23668e);
            CredentialType credentialTypeForCredentialCacheKey = getCredentialTypeForCredentialCacheKey(str);
            if (credentialTypeForCredentialCacheKey != null) {
                cls = getTargetClassForCredentialType(str, credentialTypeForCredentialCacheKey);
            } else {
                cls = null;
            }
            if (cls != null) {
                credential = (Credential) this.mCacheValueDelegate.fromCacheValue(this.mSharedPreferencesFileManager.get(str), cls);
            } else {
                credential = null;
            }
            if (credential == null) {
                Logger.warn(str2, CREDENTIAL_DESERIALIZATION_FAILED);
            } else if ((AccessTokenRecord.class == cls && EMPTY_AT.equals(credential)) || ((RefreshTokenRecord.class == cls && EMPTY_RT.equals(credential)) || (IdTokenRecord.class == cls && EMPTY_ID.equals(credential)))) {
                Logger.warn(str2, "The returned Credential was uninitialized. Removing...");
                this.mSharedPreferencesFileManager.remove(str);
                return null;
            }
            return credential;
        }
        throw new NullPointerException("cacheKey is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.cache.IAccountCredentialCache
    @NonNull
    public List<Credential> getCredentials() {
        Logger.verbose(TAG + ":getCredentials", "Loading Credentials...");
        return new ArrayList(getCredentialsWithKeys().values());
    }

    @Override // com.microsoft.identity.common.java.cache.IAccountCredentialCache
    @NonNull
    public List<Credential> getCredentialsFilteredBy(String str, String str2, CredentialType credentialType, String str3, String str4, String str5, String str6, String str7, String str8) {
        String str9 = TAG + ":getCredentialsFilteredBy";
        Logger.verbose(str9, "getCredentialsFilteredBy()");
        List<Credential> credentialsFilteredByInternal = getCredentialsFilteredByInternal(getCredentials(), str, str2, credentialType, str3, str4, str5, str6, str7, str8, null, null);
        Logger.verbose(str9, "Found [" + credentialsFilteredByInternal.size() + "] matching Credentials...");
        return credentialsFilteredByInternal;
    }

    @Override // com.microsoft.identity.common.java.cache.IAccountCredentialCache
    public boolean removeAccount(@NonNull AccountRecord accountRecord) {
        boolean z10;
        if (accountRecord != null) {
            String str = TAG + ":removeAccount";
            Logger.info(str, "Removing Account...");
            String generateCacheKey = this.mCacheValueDelegate.generateCacheKey(accountRecord);
            if (this.mSharedPreferencesFileManager.keySet().contains(generateCacheKey)) {
                this.mSharedPreferencesFileManager.remove(generateCacheKey);
                z10 = true;
            } else {
                z10 = false;
            }
            Logger.info(str, "Account was removed? [" + z10 + b9.i.f23668e);
            return z10;
        }
        throw new NullPointerException("accountToRemove is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.cache.IAccountCredentialCache
    public boolean removeCredential(@NonNull Credential credential) {
        boolean z10;
        if (credential != null) {
            String str = TAG + ":removeCredential";
            Logger.info(str, "Removing Credential...");
            String generateCacheKey = this.mCacheValueDelegate.generateCacheKey(credential);
            if (this.mSharedPreferencesFileManager.keySet().contains(generateCacheKey)) {
                this.mSharedPreferencesFileManager.remove(generateCacheKey);
                z10 = true;
            } else {
                z10 = false;
            }
            Logger.info(str, "Credential was removed? [" + z10 + b9.i.f23668e);
            return z10;
        }
        throw new NullPointerException("credentialToRemove is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.cache.IAccountCredentialCache
    public synchronized void saveAccount(@NonNull AccountRecord accountRecord) {
        if (accountRecord != null) {
            String str = TAG;
            Logger.verbose(str, "Saving Account...");
            Logger.verbose(str, "Account type: [" + accountRecord.getClass().getSimpleName() + b9.i.f23668e);
            String generateCacheKey = this.mCacheValueDelegate.generateCacheKey(accountRecord);
            Logger.verbosePII(str, "Generated cache key: [" + generateCacheKey + b9.i.f23668e);
            AccountRecord account = getAccount(generateCacheKey);
            if (account != null) {
                accountRecord.mergeAdditionalFields(account);
            }
            this.mSharedPreferencesFileManager.put(generateCacheKey, this.mCacheValueDelegate.generateCacheValue(accountRecord));
        } else {
            throw new NullPointerException("accountToSave is marked non-null but is null");
        }
    }

    @Override // com.microsoft.identity.common.java.cache.IAccountCredentialCache
    public synchronized void saveCredential(@NonNull Credential credential) {
        if (credential != null) {
            String str = TAG;
            Logger.verbose(str, "Saving credential...");
            String generateCacheKey = this.mCacheValueDelegate.generateCacheKey(credential);
            Logger.verbosePII(str, "Generated cache key: [" + generateCacheKey + b9.i.f23668e);
            Credential credential2 = getCredential(generateCacheKey);
            if (credential2 != null) {
                credential.mergeAdditionalFields(credential2);
            }
            this.mSharedPreferencesFileManager.put(generateCacheKey, this.mCacheValueDelegate.generateCacheValue(credential));
        } else {
            throw new NullPointerException("credentialToSave is marked non-null but is null");
        }
    }

    @Override // com.microsoft.identity.common.java.cache.IAccountCredentialCache
    public List<Credential> getCredentialsFilteredBy(String str, String str2, CredentialType credentialType, String str3, String str4, String str5, String str6, String str7, String str8, @NonNull List<Credential> list) {
        if (list != null) {
            String str9 = TAG + ":getCredentialsFilteredBy";
            Logger.verbose(str9, "getCredentialsFilteredBy() -- with input list");
            List<Credential> credentialsFilteredByInternal = getCredentialsFilteredByInternal(list, str, str2, credentialType, str3, str4, str5, str6, str7, str8, null, null);
            Logger.verbose(str9, "Found [" + credentialsFilteredByInternal.size() + "] matching Credentials...");
            return credentialsFilteredByInternal;
        }
        throw new NullPointerException("inputCredentials is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.cache.IAccountCredentialCache
    @NonNull
    public List<Credential> getCredentialsFilteredBy(String str, String str2, CredentialType credentialType, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        String str10 = TAG + ":getCredentialsFilteredBy";
        Logger.verbose(str10, "getCredentialsFilteredBy()");
        List<Credential> credentialsFilteredByInternal = getCredentialsFilteredByInternal(getCredentials(), str, str2, credentialType, str3, str4, str5, str6, str7, str8, str9, null);
        Logger.verbose(str10, "Found [" + credentialsFilteredByInternal.size() + "] matching Credentials...");
        return credentialsFilteredByInternal;
    }

    @Override // com.microsoft.identity.common.java.cache.IAccountCredentialCache
    @NonNull
    public List<Credential> getCredentialsFilteredBy(String str, String str2, CredentialType credentialType, String str3, String str4, String str5, String str6, String str7, String str8, String str9, List<Credential> list) {
        String str10 = TAG + ":getCredentialsFilteredBy";
        Logger.verbose(str10, "getCredentialsFilteredBy()");
        List<Credential> credentialsFilteredByInternal = getCredentialsFilteredByInternal(list, str, str2, credentialType, str3, str4, str5, str6, str7, str8, str9, null);
        Logger.verbose(str10, "Found [" + credentialsFilteredByInternal.size() + "] matching Credentials...");
        return credentialsFilteredByInternal;
    }

    @Override // com.microsoft.identity.common.java.cache.IAccountCredentialCache
    public List<Credential> getCredentialsFilteredBy(String str, String str2, @NonNull Set<CredentialType> set, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        if (set != null) {
            List<Credential> credentials = getCredentials();
            ArrayList arrayList = new ArrayList();
            for (CredentialType credentialType : set) {
                arrayList.addAll(getCredentialsFilteredByInternal(credentials, str, str2, credentialType, str3, str4, str5, str6, str7, str8, str9, null));
            }
            return arrayList;
        }
        throw new NullPointerException("credentialTypes is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.cache.IAccountCredentialCache
    public List<Credential> getCredentialsFilteredBy(List<Credential> list, String str, String str2, CredentialType credentialType, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(getCredentialsFilteredByInternal(list, str, str2, credentialType, str3, str4, str5, str6, str7, str8, str9, str10));
        return arrayList;
    }
}
