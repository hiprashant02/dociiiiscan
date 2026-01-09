package com.microsoft.identity.common.internal.cache;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.LruCache;
import com.ironsource.b9;
import com.microsoft.identity.common.java.cache.IMultiTypeNameValueStorage;
import com.microsoft.identity.common.java.crypto.IKeyAccessor;
import com.microsoft.identity.common.java.crypto.KeyAccessorStringAdapter;
import com.microsoft.identity.common.java.exception.ClientException;
import com.microsoft.identity.common.java.util.StringUtil;
import com.microsoft.identity.common.java.util.ported.Predicate;
import com.microsoft.identity.common.logging.Logger;
import java.util.AbstractMap;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
/* loaded from: classes4.dex */
public class SharedPreferencesFileManager implements IMultiTypeNameValueStorage {
    private static final String TAG = "SharedPreferencesFileManager";
    private static final ConcurrentMap<String, SharedPreferencesFileManager> objectCache = new ConcurrentHashMap(16, 0.75f, 1);
    private final Object cacheLock = new Object();
    private final LruCache<String, String> fileCache = new LruCache<>(256);
    private final KeyAccessorStringAdapter mEncryptionManager;
    private final SharedPreferences mSharedPreferences;
    private final String mSharedPreferencesFileName;

    /* renamed from: com.microsoft.identity.common.internal.cache.SharedPreferencesFileManager$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 implements Iterator<Map.Entry<String, String>> {
        final Iterator<Map.Entry<String, String>> iterator;
        Map.Entry<String, String> nextEntry = null;
        final /* synthetic */ Map val$entries;
        final /* synthetic */ Predicate val$keyFilter;

        AnonymousClass1(Map map, Predicate predicate) {
            this.val$entries = map;
            this.val$keyFilter = predicate;
            this.iterator = map.entrySet().iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.nextEntry != null) {
                return true;
            }
            if (!this.iterator.hasNext()) {
                return false;
            }
            do {
                Map.Entry<String, String> next = this.iterator.next();
                if (this.val$keyFilter.test(next.getKey())) {
                    if (SharedPreferencesFileManager.this.mEncryptionManager != null) {
                        String string = SharedPreferencesFileManager.this.getString(next.getKey());
                        if (!StringUtil.isNullOrEmpty(string)) {
                            this.nextEntry = new AbstractMap.SimpleEntry(next.getKey(), string);
                        }
                    } else {
                        this.nextEntry = next;
                    }
                }
                if (this.nextEntry != null) {
                    break;
                }
            } while (this.iterator.hasNext());
            if (this.nextEntry != null) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Removal is not supported");
        }

        @Override // java.util.Iterator
        public Map.Entry<String, String> next() {
            if (this.nextEntry == null && !hasNext()) {
                throw new NoSuchElementException();
            }
            Map.Entry<String, String> entry = this.nextEntry;
            this.nextEntry = null;
            return entry;
        }
    }

    public SharedPreferencesFileManager(Context context, String str, IKeyAccessor iKeyAccessor) {
        if (iKeyAccessor == null) {
            Logger.verbose(TAG, "Init: ");
        } else {
            String str2 = TAG;
            Logger.verbose(str2, "Init with storage helper:  " + str2);
        }
        this.mSharedPreferences = context.getSharedPreferences(str, 0);
        this.mSharedPreferencesFileName = str;
        if (iKeyAccessor != null) {
            this.mEncryptionManager = new KeyAccessorStringAdapter(iKeyAccessor);
        } else {
            this.mEncryptionManager = null;
        }
    }

    public static void clearSingletonCache() {
        objectCache.clear();
    }

    private String decrypt(String str) {
        return encryptDecryptInternal(str, false);
    }

    private String encrypt(String str) {
        return encryptDecryptInternal(str, true);
    }

    private String encryptDecryptInternal(String str, boolean z10) {
        String str2;
        String decrypt;
        String str3 = TAG + ":encryptDecryptInternal";
        try {
            if (z10) {
                decrypt = this.mEncryptionManager.encrypt(str);
            } else {
                decrypt = this.mEncryptionManager.decrypt(str);
            }
            return decrypt;
        } catch (ClientException e10) {
            e = e10;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Failed to ");
            if (z10) {
                str2 = "encrypt";
            } else {
                str2 = "decrypt";
            }
            sb2.append(str2);
            sb2.append(" value");
            String sb3 = sb2.toString();
            if (z10) {
                e = null;
            }
            Logger.error(str3, sb3, e);
            return null;
        }
    }

    public static SharedPreferencesFileManager getSharedPreferences(Context context, String str, IKeyAccessor iKeyAccessor) {
        String canonicalName;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append("/");
        sb2.append(context.getPackageName());
        sb2.append("/");
        sb2.append(0);
        sb2.append("/");
        if (iKeyAccessor == null) {
            canonicalName = "clear";
        } else {
            canonicalName = iKeyAccessor.getClass().getCanonicalName();
        }
        sb2.append(canonicalName);
        String sb3 = sb2.toString();
        ConcurrentMap<String, SharedPreferencesFileManager> concurrentMap = objectCache;
        SharedPreferencesFileManager sharedPreferencesFileManager = concurrentMap.get(sb3);
        if (sharedPreferencesFileManager == null) {
            SharedPreferencesFileManager putIfAbsent = concurrentMap.putIfAbsent(sb3, new SharedPreferencesFileManager(context, str, iKeyAccessor));
            if (putIfAbsent == null) {
                return concurrentMap.get(sb3);
            }
            return putIfAbsent;
        }
        return sharedPreferencesFileManager;
    }

    private void logWarningAndRemoveKey(String str) {
        Logger.warn(TAG + ":logWarningAndRemoveKey", "Failed to decrypt value! This usually signals an issue with KeyStore or the provided SecretKeys.");
        remove(str);
    }

    @Override // com.microsoft.identity.common.java.cache.IMultiTypeNameValueStorage
    public final void clear() {
        synchronized (this.cacheLock) {
            SharedPreferences.Editor edit = this.mSharedPreferences.edit();
            edit.clear();
            this.fileCache.evictAll();
            edit.apply();
        }
    }

    @Override // com.microsoft.identity.common.java.cache.IMultiTypeNameValueStorage
    public final boolean contains(String str) {
        return !StringUtil.isNullOrEmpty(getString(str));
    }

    @Override // com.microsoft.identity.common.java.cache.IMultiTypeNameValueStorage
    public final Map<String, String> getAll() {
        Map all = this.mSharedPreferences.getAll();
        if (this.mEncryptionManager != null) {
            for (Map.Entry entry : all.entrySet()) {
                String string = getString((String) entry.getKey());
                if (!StringUtil.isNullOrEmpty(string)) {
                    entry.setValue(string);
                }
            }
        }
        return all;
    }

    @Override // com.microsoft.identity.common.java.cache.IMultiTypeNameValueStorage
    public final Iterator<Map.Entry<String, String>> getAllFilteredByKey(Predicate<String> predicate) {
        return new AnonymousClass1(this.mSharedPreferences.getAll(), predicate);
    }

    @Override // com.microsoft.identity.common.java.cache.IMultiTypeNameValueStorage
    public long getLong(String str) {
        String string = getString(str);
        if (!StringUtil.isNullOrEmpty(string)) {
            return Long.parseLong(string);
        }
        return 0L;
    }

    public final String getSharedPreferencesFileName() {
        return this.mSharedPreferencesFileName;
    }

    @Override // com.microsoft.identity.common.java.cache.IMultiTypeNameValueStorage
    public final String getString(String str) {
        synchronized (this.cacheLock) {
            String str2 = this.fileCache.get(str);
            if (str2 != null) {
                return str2;
            }
            String string = this.mSharedPreferences.getString(str, null);
            if (this.mEncryptionManager != null && !StringUtil.isNullOrEmpty(string)) {
                string = decrypt(string);
                if (StringUtil.isNullOrEmpty(string)) {
                    logWarningAndRemoveKey(str);
                }
            }
            return string;
        }
    }

    @Override // com.microsoft.identity.common.java.cache.IMultiTypeNameValueStorage
    public void putLong(String str, long j10) {
        putString(str, String.valueOf(j10));
    }

    @Override // com.microsoft.identity.common.java.cache.IMultiTypeNameValueStorage
    public final void putString(String str, String str2) {
        synchronized (this.cacheLock) {
            if (str2 != null) {
                this.fileCache.put(str, str2);
            } else {
                this.fileCache.remove(str);
            }
            SharedPreferences.Editor edit = this.mSharedPreferences.edit();
            if (this.mEncryptionManager != null && !StringUtil.isNullOrEmpty(str2)) {
                edit.putString(str, encrypt(str2));
                edit.apply();
            }
            edit.putString(str, str2);
            edit.apply();
        }
    }

    @Override // com.microsoft.identity.common.java.cache.IMultiTypeNameValueStorage
    public void remove(String str) {
        String str2 = TAG + ":remove";
        Logger.info(str2, "Removing cache key");
        synchronized (this.cacheLock) {
            this.fileCache.remove(str);
            SharedPreferences.Editor edit = this.mSharedPreferences.edit();
            edit.remove(str);
            edit.apply();
        }
        Logger.infoPII(str2, "Removed cache key [" + str + b9.i.f23668e);
    }
}
