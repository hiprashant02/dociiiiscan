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
public class SharedPreferencesAccountCredentialCacheWithMemoryCache extends AbstractAccountCredentialCache {
    private static final String TAG = "SharedPreferencesAccountCredentialCacheWithMemoryCache";
    private final ICacheKeyValueDelegate mCacheValueDelegate;
    private final INameValueStorage<String> mSharedPreferencesFileManager;
    private final Object mCacheLock = new Object();
    private boolean mLoaded = false;
    private Map<String, AccountRecord> mCachedAccountRecordsWithKeys = new HashMap();
    private Map<String, Credential> mCachedCredentialsWithKeys = new HashMap();

    /* renamed from: com.microsoft.identity.common.java.cache.SharedPreferencesAccountCredentialCacheWithMemoryCache$1 */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements Predicate<String> {
        AnonymousClass1() {
            SharedPreferencesAccountCredentialCacheWithMemoryCache.this = r1;
        }

        @Override // com.microsoft.identity.common.java.util.ported.Predicate
        public boolean test(String str) {
            return SharedPreferencesAccountCredentialCacheWithMemoryCache.isAccount(str);
        }
    }

    /* renamed from: com.microsoft.identity.common.java.cache.SharedPreferencesAccountCredentialCacheWithMemoryCache$2 */
    /* loaded from: classes4.dex */
    public class AnonymousClass2 implements Predicate<String> {
        AnonymousClass2() {
            SharedPreferencesAccountCredentialCacheWithMemoryCache.this = r1;
        }

        @Override // com.microsoft.identity.common.java.util.ported.Predicate
        public boolean test(String str) {
            return SharedPreferencesAccountCredentialCacheWithMemoryCache.isCredential(str);
        }
    }

    public SharedPreferencesAccountCredentialCacheWithMemoryCache(@NonNull ICacheKeyValueDelegate iCacheKeyValueDelegate, @NonNull INameValueStorage<String> iNameValueStorage) {
        if (iCacheKeyValueDelegate != null) {
            if (iNameValueStorage != null) {
                String str = TAG;
                Logger.verbose(str, "Init: " + str);
                this.mSharedPreferencesFileManager = iNameValueStorage;
                this.mCacheValueDelegate = iCacheKeyValueDelegate;
                new Thread(new a(this)).start();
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

    /* renamed from: load */
    public void lambda$new$0() {
        String str = TAG + ":load";
        synchronized (this.mCacheLock) {
            try {
                this.mCachedAccountRecordsWithKeys = loadAccountsWithKeys();
                Logger.info(str, "Loaded " + this.mCachedAccountRecordsWithKeys.size() + " AccountRecords");
                this.mCachedCredentialsWithKeys = loadCredentialsWithKeys();
                Logger.info(str, "Loaded " + this.mCachedCredentialsWithKeys.size() + " Credentials");
                this.mLoaded = true;
                this.mCacheLock.notifyAll();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @NonNull
    private Map<String, AccountRecord> loadAccountsWithKeys() {
        String str = TAG + ":loadAccountsWithKeys";
        Logger.verbose(str, "Loading Accounts + keys...");
        Iterator<Map.Entry<String, String>> allFilteredByKey = this.mSharedPreferencesFileManager.getAllFilteredByKey(new AnonymousClass1());
        HashMap hashMap = new HashMap();
        if (allFilteredByKey != null) {
            while (allFilteredByKey.hasNext()) {
                Map.Entry<String, String> next = allFilteredByKey.next();
                String key = next.getKey();
                AccountRecord accountRecord = (AccountRecord) this.mCacheValueDelegate.fromCacheValue(next.getValue().toString(), AccountRecord.class);
                if (accountRecord == null) {
                    Logger.warn(str, SharedPreferencesAccountCredentialCache.ACCOUNT_RECORD_DESERIALIZATION_FAILED);
                } else if (SharedPreferencesAccountCredentialCache.EMPTY_ACCOUNT.equals(accountRecord)) {
                    Logger.warn(str, "The returned Account was uninitialized. Removing...");
                    this.mSharedPreferencesFileManager.remove(key);
                } else {
                    hashMap.put(key, accountRecord);
                }
            }
        }
        Logger.verbose(str, "Returning [" + hashMap.size() + "] Accounts w/ keys...");
        return hashMap;
    }

    @NonNull
    private Map<String, Credential> loadCredentialsWithKeys() {
        String str = TAG + ":getCredentialsWithKeys";
        Logger.verbose(str, "Loading Credentials with keys...");
        HashMap hashMap = new HashMap();
        Iterator<Map.Entry<String, String>> allFilteredByKey = this.mSharedPreferencesFileManager.getAllFilteredByKey(new AnonymousClass2());
        while (allFilteredByKey.hasNext()) {
            Map.Entry<String, String> next = allFilteredByKey.next();
            String key = next.getKey();
            Class<? extends Credential> credentialClassForType = credentialClassForType(key);
            Credential credential = (Credential) this.mCacheValueDelegate.fromCacheValue(next.getValue().toString(), credentialClassForType);
            if (credential == null) {
                Logger.warn(str, SharedPreferencesAccountCredentialCache.CREDENTIAL_DESERIALIZATION_FAILED);
            } else if ((AccessTokenRecord.class == credentialClassForType && SharedPreferencesAccountCredentialCache.EMPTY_AT.equals(credential)) || ((RefreshTokenRecord.class == credentialClassForType && SharedPreferencesAccountCredentialCache.EMPTY_RT.equals(credential)) || (IdTokenRecord.class == credentialClassForType && SharedPreferencesAccountCredentialCache.EMPTY_ID.equals(credential)))) {
                Logger.warn(str, "The returned Credential was uninitialized. Removing...");
                this.mSharedPreferencesFileManager.remove(key);
            } else {
                hashMap.put(key, credential);
            }
        }
        Logger.verbose(str, "Loaded [" + hashMap.size() + "] Credentials...");
        return hashMap;
    }

    private void waitForInitialLoad() {
        String str = TAG + ":waitForInitialLoad";
        while (!this.mLoaded) {
            try {
                this.mCacheLock.wait();
            } catch (InterruptedException e10) {
                Logger.error(str, "Caught InterruptedException while waiting", e10);
            }
        }
    }

    @Override // com.microsoft.identity.common.java.cache.IAccountCredentialCache
    public void clearAll() {
        String str = TAG + ":clearAll";
        Logger.info(str, "Clearing all SharedPreferences entries...");
        synchronized (this.mCacheLock) {
            waitForInitialLoad();
            this.mSharedPreferencesFileManager.clear();
            this.mCachedCredentialsWithKeys.clear();
            this.mCachedAccountRecordsWithKeys.clear();
        }
        Logger.info(str, "SharedPreferences cleared.");
    }

    @Override // com.microsoft.identity.common.java.cache.IAccountCredentialCache
    public AccountRecord getAccount(@NonNull String str) {
        AccountRecord accountRecord;
        if (str != null) {
            String str2 = TAG + ":getAccount";
            synchronized (this.mCacheLock) {
                waitForInitialLoad();
                accountRecord = this.mCachedAccountRecordsWithKeys.get(str);
            }
            if (accountRecord != null) {
                try {
                    return (AccountRecord) accountRecord.m6clone();
                } catch (CloneNotSupportedException e10) {
                    Logger.error(str2, "Failed to clone AccountRecord", e10);
                    return accountRecord;
                }
            }
            return accountRecord;
        }
        throw new NullPointerException("cacheKey is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.cache.IAccountCredentialCache
    @NonNull
    public List<AccountRecord> getAccounts() {
        ArrayList arrayList;
        String str = TAG + ":getAccounts";
        Logger.verbose(str, "Loading Accounts...(no arg)");
        synchronized (this.mCacheLock) {
            waitForInitialLoad();
            arrayList = new ArrayList();
            for (AccountRecord accountRecord : this.mCachedAccountRecordsWithKeys.values()) {
                try {
                    arrayList.add((AccountRecord) accountRecord.m6clone());
                } catch (CloneNotSupportedException e10) {
                    Logger.error(str, "Failed to clone AccountRecord", e10);
                }
            }
            Logger.info(str, "Found [" + arrayList.size() + "] Accounts...");
        }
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
        Credential credential;
        if (str != null) {
            String str2 = TAG + ":getCredential";
            synchronized (this.mCacheLock) {
                waitForInitialLoad();
                credential = this.mCachedCredentialsWithKeys.get(str);
            }
            if (credential != null) {
                try {
                    return (Credential) credential.m6clone();
                } catch (CloneNotSupportedException e10) {
                    Logger.error(str2, "Failed to clone Credential", e10);
                    return credential;
                }
            }
            return credential;
        }
        throw new NullPointerException("cacheKey is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.cache.IAccountCredentialCache
    @NonNull
    public List<Credential> getCredentials() {
        ArrayList arrayList;
        String str = TAG + ":getCredentials";
        Logger.verbose(str, "Loading Credentials...");
        synchronized (this.mCacheLock) {
            waitForInitialLoad();
            arrayList = new ArrayList();
            for (Credential credential : this.mCachedCredentialsWithKeys.values()) {
                try {
                    arrayList.add((Credential) credential.m6clone());
                } catch (CloneNotSupportedException e10) {
                    Logger.error(str, "Failed to clone Credential", e10);
                }
            }
        }
        return arrayList;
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
            synchronized (this.mCacheLock) {
                waitForInitialLoad();
                if (this.mSharedPreferencesFileManager.keySet().contains(generateCacheKey)) {
                    this.mSharedPreferencesFileManager.remove(generateCacheKey);
                    z10 = true;
                } else {
                    z10 = false;
                }
                Logger.info(str, "Account was removed? [" + z10 + b9.i.f23668e);
                this.mCachedAccountRecordsWithKeys.remove(generateCacheKey);
            }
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
            synchronized (this.mCacheLock) {
                waitForInitialLoad();
                if (this.mSharedPreferencesFileManager.keySet().contains(generateCacheKey)) {
                    this.mSharedPreferencesFileManager.remove(generateCacheKey);
                    z10 = true;
                } else {
                    z10 = false;
                }
                Logger.info(str, "Credential was removed? [" + z10 + b9.i.f23668e);
                this.mCachedCredentialsWithKeys.remove(generateCacheKey);
            }
            return z10;
        }
        throw new NullPointerException("credentialToRemove is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.cache.IAccountCredentialCache
    public void saveAccount(@NonNull AccountRecord accountRecord) {
        if (accountRecord != null) {
            String str = TAG + ":saveAccount";
            try {
                AccountRecord accountRecord2 = (AccountRecord) accountRecord.m6clone();
                Logger.verbose(str, "Saving Account...");
                Logger.verbose(str, "Account type: [" + accountRecord2.getClass().getSimpleName() + b9.i.f23668e);
                String generateCacheKey = this.mCacheValueDelegate.generateCacheKey(accountRecord2);
                Logger.verbosePII(str, "Generated cache key: [" + generateCacheKey + b9.i.f23668e);
                synchronized (this.mCacheLock) {
                    waitForInitialLoad();
                    AccountRecord account = getAccount(generateCacheKey);
                    if (account != null) {
                        accountRecord2.mergeAdditionalFields(account);
                    }
                    this.mSharedPreferencesFileManager.put(generateCacheKey, this.mCacheValueDelegate.generateCacheValue(accountRecord2));
                    this.mCachedAccountRecordsWithKeys.put(generateCacheKey, accountRecord2);
                }
                return;
            } catch (CloneNotSupportedException e10) {
                Logger.error(str, "Failed to clone AccountRecord", e10);
                return;
            }
        }
        throw new NullPointerException("accountInput is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.cache.IAccountCredentialCache
    public void saveCredential(@NonNull Credential credential) {
        if (credential != null) {
            String str = TAG + ":saveCredential";
            try {
                Credential credential2 = (Credential) credential.m6clone();
                Logger.verbose(str, "Saving credential...");
                String generateCacheKey = this.mCacheValueDelegate.generateCacheKey(credential2);
                Logger.verbosePII(str, "Generated cache key: [" + generateCacheKey + b9.i.f23668e);
                synchronized (this.mCacheLock) {
                    waitForInitialLoad();
                    Credential credential3 = getCredential(generateCacheKey);
                    if (credential3 != null) {
                        credential2.mergeAdditionalFields(credential3);
                    }
                    this.mSharedPreferencesFileManager.put(generateCacheKey, this.mCacheValueDelegate.generateCacheValue(credential2));
                    this.mCachedCredentialsWithKeys.put(generateCacheKey, credential2);
                }
                return;
            } catch (CloneNotSupportedException e10) {
                Logger.error(str, "Failed to clone Credential", e10);
                return;
            }
        }
        throw new NullPointerException("credentialInput is marked non-null but is null");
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
