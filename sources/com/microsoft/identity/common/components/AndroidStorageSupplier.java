package com.microsoft.identity.common.components;

import android.content.Context;
import android.content.SharedPreferences;
import com.microsoft.identity.common.internal.cache.SharedPreferencesFileManager;
import com.microsoft.identity.common.internal.util.SharedPrefStringNameValueStorage;
import com.microsoft.identity.common.internal.util.SharedPreferenceLongStorage;
import com.microsoft.identity.common.java.cache.IMultiTypeNameValueStorage;
import com.microsoft.identity.common.java.crypto.IKeyAccessor;
import com.microsoft.identity.common.java.interfaces.INameValueStorage;
import com.microsoft.identity.common.java.interfaces.IStorageSupplier;
import com.microsoft.identity.common.java.util.ported.Predicate;
import java.util.Iterator;
import java.util.Map;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class AndroidStorageSupplier implements IStorageSupplier {
    @NonNull
    private final Context mContext;

    /* renamed from: com.microsoft.identity.common.components.AndroidStorageSupplier$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 implements IMultiTypeNameValueStorage {
        final /* synthetic */ SharedPreferences val$sharedPreferences;

        AnonymousClass1(SharedPreferences sharedPreferences) {
            this.val$sharedPreferences = sharedPreferences;
        }

        @Override // com.microsoft.identity.common.java.cache.IMultiTypeNameValueStorage
        public void clear() {
            this.val$sharedPreferences.edit().clear().commit();
        }

        @Override // com.microsoft.identity.common.java.cache.IMultiTypeNameValueStorage
        public boolean contains(String str) {
            return this.val$sharedPreferences.contains(str);
        }

        @Override // com.microsoft.identity.common.java.cache.IMultiTypeNameValueStorage
        public Map<String, String> getAll() {
            return this.val$sharedPreferences.getAll();
        }

        @Override // com.microsoft.identity.common.java.cache.IMultiTypeNameValueStorage
        public Iterator<Map.Entry<String, String>> getAllFilteredByKey(Predicate<String> predicate) {
            return null;
        }

        @Override // com.microsoft.identity.common.java.cache.IMultiTypeNameValueStorage
        public long getLong(String str) {
            try {
                if (!this.val$sharedPreferences.contains(str)) {
                    return 0L;
                }
                return Long.parseLong(this.val$sharedPreferences.getString(str, "0"));
            } catch (NumberFormatException unused) {
                return 0L;
            }
        }

        @Override // com.microsoft.identity.common.java.cache.IMultiTypeNameValueStorage
        public String getString(String str) {
            return this.val$sharedPreferences.getString(str, null);
        }

        @Override // com.microsoft.identity.common.java.cache.IMultiTypeNameValueStorage
        public void putLong(String str, long j10) {
            this.val$sharedPreferences.edit().putString(str, Long.toString(j10)).apply();
        }

        @Override // com.microsoft.identity.common.java.cache.IMultiTypeNameValueStorage
        public void putString(String str, String str2) {
            this.val$sharedPreferences.edit().putString(str, str2).apply();
        }

        @Override // com.microsoft.identity.common.java.cache.IMultiTypeNameValueStorage
        public void remove(String str) {
            this.val$sharedPreferences.edit().remove(str).commit();
        }
    }

    public AndroidStorageSupplier(@NonNull Context context) {
        if (context != null) {
            this.mContext = context;
            return;
        }
        throw new NullPointerException("mContext is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.interfaces.IStorageSupplier
    @NonNull
    public IMultiTypeNameValueStorage getEncryptedFileStore(@NonNull String str, @NonNull IKeyAccessor iKeyAccessor) {
        if (str != null) {
            if (iKeyAccessor != null) {
                return SharedPreferencesFileManager.getSharedPreferences(this.mContext, str, iKeyAccessor);
            }
            throw new NullPointerException("helper is marked non-null but is null");
        }
        throw new NullPointerException("storeName is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.interfaces.IStorageSupplier
    @NonNull
    public <T> INameValueStorage<T> getEncryptedNameValueStore(@NonNull String str, IKeyAccessor iKeyAccessor, @NonNull Class<T> cls) {
        if (str != null) {
            if (cls != null) {
                SharedPreferencesFileManager sharedPreferences = SharedPreferencesFileManager.getSharedPreferences(this.mContext, str, iKeyAccessor);
                if (Long.class.isAssignableFrom(cls)) {
                    return new SharedPreferenceLongStorage(sharedPreferences);
                }
                if (String.class.isAssignableFrom(cls)) {
                    return new SharedPrefStringNameValueStorage(sharedPreferences);
                }
                throw new UnsupportedOperationException("Only Long and String are natively supported as types");
            }
            throw new NullPointerException("clazz is marked non-null but is null");
        }
        throw new NullPointerException("storeName is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.interfaces.IStorageSupplier
    @NonNull
    public IMultiTypeNameValueStorage getFileStore(@NonNull String str) {
        if (str != null) {
            return SharedPreferencesFileManager.getSharedPreferences(this.mContext, str, null);
        }
        throw new NullPointerException("storeName is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.interfaces.IStorageSupplier
    @NonNull
    public INameValueStorage<String> getMultiProcessStringStore(@NonNull String str) {
        if (str != null) {
            return new SharedPrefStringNameValueStorage(new AnonymousClass1(this.mContext.getSharedPreferences(str, 4)));
        }
        throw new NullPointerException("storeName is marked non-null but is null");
    }
}
