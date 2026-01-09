package com.microsoft.identity.common.components;

import com.microsoft.identity.common.java.cache.IMultiTypeNameValueStorage;
import com.microsoft.identity.common.java.cache.MapBackedPreferencesManager;
import com.microsoft.identity.common.java.crypto.IKeyAccessor;
import com.microsoft.identity.common.java.interfaces.INameValueStorage;
import com.microsoft.identity.common.java.interfaces.IStorageSupplier;
import com.microsoft.identity.common.java.util.ported.InMemoryStorage;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class InMemoryStorageSupplier implements IStorageSupplier {
    private final Map<String, INameValueStorage<?>> mStores = new ConcurrentHashMap();
    private final Map<String, IMultiTypeNameValueStorage> mEncryptedFileStores = new ConcurrentHashMap();
    private final Map<String, IMultiTypeNameValueStorage> mFileStores = new ConcurrentHashMap();

    @Override // com.microsoft.identity.common.java.interfaces.IStorageSupplier
    public synchronized IMultiTypeNameValueStorage getEncryptedFileStore(@NonNull String str, @NonNull IKeyAccessor iKeyAccessor) {
        IMultiTypeNameValueStorage iMultiTypeNameValueStorage;
        if (str != null) {
            if (iKeyAccessor != null) {
                iMultiTypeNameValueStorage = this.mEncryptedFileStores.get(str);
                if (iMultiTypeNameValueStorage == null) {
                    this.mEncryptedFileStores.put(str, MapBackedPreferencesManager.builder().name(str).build());
                    iMultiTypeNameValueStorage = this.mEncryptedFileStores.get(str);
                }
            } else {
                throw new NullPointerException("helper is marked non-null but is null");
            }
        } else {
            throw new NullPointerException("storeName is marked non-null but is null");
        }
        return iMultiTypeNameValueStorage;
    }

    @Override // com.microsoft.identity.common.java.interfaces.IStorageSupplier
    @NonNull
    public <T> INameValueStorage<T> getEncryptedNameValueStore(@NonNull String str, IKeyAccessor iKeyAccessor, @NonNull Class<T> cls) {
        if (str != null) {
            if (cls != null) {
                INameValueStorage<T> iNameValueStorage = (INameValueStorage<T>) this.mStores.get(str);
                if (iNameValueStorage == null) {
                    this.mStores.put(str, new InMemoryStorage());
                    return (INameValueStorage<T>) this.mStores.get(str);
                }
                return iNameValueStorage;
            }
            throw new NullPointerException("clazz is marked non-null but is null");
        }
        throw new NullPointerException("storeName is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.interfaces.IStorageSupplier
    public IMultiTypeNameValueStorage getFileStore(@NonNull String str) {
        if (str != null) {
            IMultiTypeNameValueStorage iMultiTypeNameValueStorage = this.mFileStores.get(str);
            if (iMultiTypeNameValueStorage == null) {
                this.mFileStores.put(str, MapBackedPreferencesManager.builder().name(str).build());
                return this.mFileStores.get(str);
            }
            return iMultiTypeNameValueStorage;
        }
        throw new NullPointerException("storeName is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.interfaces.IStorageSupplier
    public INameValueStorage<String> getMultiProcessStringStore(@NonNull String str) {
        if (str != null) {
            INameValueStorage iNameValueStorage = this.mStores.get(str);
            if (iNameValueStorage == null) {
                this.mStores.put(str, new InMemoryStorage());
                return this.mStores.get(str);
            }
            return iNameValueStorage;
        }
        throw new NullPointerException("storeName is marked non-null but is null");
    }
}
