package com.microsoft.identity.common.java.storage;

import com.microsoft.identity.common.java.crypto.IKeyAccessor;
import com.microsoft.identity.common.java.crypto.KeyAccessorStringAdapter;
import com.microsoft.identity.common.java.exception.ClientException;
import com.microsoft.identity.common.java.interfaces.INameValueStorage;
import com.microsoft.identity.common.java.logging.Logger;
import com.microsoft.identity.common.java.util.StringUtil;
import com.microsoft.identity.common.java.util.ported.Predicate;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class EncryptedNameValueStorage<T> implements INameValueStorage<T> {
    private static final String TAG = "EncryptedNameValueStorage";
    @NonNull
    private final KeyAccessorStringAdapter mEncryptionManager;
    @NonNull
    private final INameValueStorage<String> mRawNameValueStorage;
    @NonNull
    private final IGenericTypeStringAdapter<T> mStringAdapter;

    public EncryptedNameValueStorage(@NonNull INameValueStorage<String> iNameValueStorage, @NonNull IKeyAccessor iKeyAccessor, @NonNull IGenericTypeStringAdapter<T> iGenericTypeStringAdapter) {
        if (iNameValueStorage != null) {
            if (iKeyAccessor != null) {
                if (iGenericTypeStringAdapter != null) {
                    this.mRawNameValueStorage = iNameValueStorage;
                    this.mEncryptionManager = new KeyAccessorStringAdapter(iKeyAccessor);
                    this.mStringAdapter = iGenericTypeStringAdapter;
                    return;
                }
                throw new NullPointerException("stringAdapter is marked non-null but is null");
            }
            throw new NullPointerException("encryptionManager is marked non-null but is null");
        }
        throw new NullPointerException("rawNameValueStringStorage is marked non-null but is null");
    }

    private String decrypt(@NonNull String str) {
        if (str != null) {
            return encryptDecryptInternal(str, false);
        }
        throw new NullPointerException("encryptedBlob is marked non-null but is null");
    }

    private String encrypt(@NonNull String str) {
        if (str != null) {
            return encryptDecryptInternal(str, true);
        }
        throw new NullPointerException("clearText is marked non-null but is null");
    }

    private String encryptDecryptInternal(@NonNull String str, boolean z10) {
        String str2;
        if (str != null) {
            try {
                if (z10) {
                    return this.mEncryptionManager.encrypt(str);
                }
                return this.mEncryptionManager.decrypt(str);
            } catch (ClientException e10) {
                e = e10;
                String str3 = TAG + ":encryptDecryptInternal";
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
        throw new NullPointerException("inputText is marked non-null but is null");
    }

    private void logWarningAndRemoveKey(@NonNull String str) {
        if (str != null) {
            Logger.warn(TAG, "Failed to decrypt value! This usually signals an issue with KeyStore or the provided SecretKeys.");
            remove(str);
            return;
        }
        throw new NullPointerException("key is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.interfaces.INameValueStorage
    public void clear() {
        this.mRawNameValueStorage.clear();
    }

    @Override // com.microsoft.identity.common.java.interfaces.INameValueStorage
    public T get(@NonNull String str) {
        if (str != null) {
            String str2 = this.mRawNameValueStorage.get(str);
            if (StringUtil.isNullOrEmpty(str2)) {
                return null;
            }
            String decrypt = decrypt(str2);
            if (StringUtil.isNullOrEmpty(decrypt)) {
                logWarningAndRemoveKey(str);
                return null;
            }
            return this.mStringAdapter.adapt(decrypt);
        }
        throw new NullPointerException("name is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.interfaces.INameValueStorage
    @NonNull
    public Map<String, T> getAll() {
        Map<String, String> all = this.mRawNameValueStorage.getAll();
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, String> entry : all.entrySet()) {
            T t10 = get(entry.getKey());
            if (t10 != null) {
                hashMap.put(entry.getKey(), t10);
            }
        }
        return hashMap;
    }

    @Override // com.microsoft.identity.common.java.interfaces.INameValueStorage
    public Iterator<Map.Entry<String, T>> getAllFilteredByKey(@NonNull Predicate<String> predicate) {
        if (predicate != null) {
            HashMap hashMap = new HashMap();
            for (Map.Entry<String, T> entry : getAll().entrySet()) {
                if (predicate.test(entry.getKey())) {
                    hashMap.put(entry.getKey(), entry.getValue());
                }
            }
            return hashMap.entrySet().iterator();
        }
        throw new NullPointerException("keyFilter is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.interfaces.INameValueStorage
    @NonNull
    public Set<String> keySet() {
        return this.mRawNameValueStorage.keySet();
    }

    @Override // com.microsoft.identity.common.java.interfaces.INameValueStorage
    public void put(@NonNull String str, T t10) {
        if (str != null) {
            if (t10 == null) {
                this.mRawNameValueStorage.put(str, null);
                return;
            }
            String adapt = this.mStringAdapter.adapt((IGenericTypeStringAdapter<T>) t10);
            if (StringUtil.isNullOrEmpty(adapt)) {
                this.mRawNameValueStorage.put(str, adapt);
                return;
            }
            this.mRawNameValueStorage.put(str, encrypt(adapt));
            return;
        }
        throw new NullPointerException("name is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.interfaces.INameValueStorage
    public void remove(@NonNull String str) {
        if (str != null) {
            this.mRawNameValueStorage.remove(str);
            return;
        }
        throw new NullPointerException("name is marked non-null but is null");
    }
}
