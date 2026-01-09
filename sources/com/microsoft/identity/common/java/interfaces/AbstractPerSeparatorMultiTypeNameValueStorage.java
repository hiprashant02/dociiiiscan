package com.microsoft.identity.common.java.interfaces;

import com.microsoft.identity.common.java.cache.IMultiTypeNameValueStorage;
import com.microsoft.identity.common.java.util.ported.Predicate;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import lombok.NonNull;
/* loaded from: classes4.dex */
public abstract class AbstractPerSeparatorMultiTypeNameValueStorage<T> implements IPerSeparatorMultiTypeNameValueStorage<T> {
    @Override // com.microsoft.identity.common.java.interfaces.IPerSeparatorMultiTypeNameValueStorage
    public void clear(@NonNull T t10) {
        if (t10 != null) {
            getStoreForSeparator(t10).clear();
            return;
        }
        throw new NullPointerException("separator is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.interfaces.IPerSeparatorMultiTypeNameValueStorage
    @NonNull
    public Map<String, String> getAll(@NonNull T t10) {
        if (t10 != null) {
            return getStoreForSeparator(t10).getAll();
        }
        throw new NullPointerException("separator is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.interfaces.IPerSeparatorMultiTypeNameValueStorage
    public Iterator<Map.Entry<String, String>> getAllFilteredByKey(@NonNull T t10, @NonNull Predicate<String> predicate) {
        if (t10 != null) {
            if (predicate != null) {
                return getStoreForSeparator(t10).getAllFilteredByKey(predicate);
            }
            throw new NullPointerException("keyFilter is marked non-null but is null");
        }
        throw new NullPointerException("separator is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.interfaces.IPerSeparatorMultiTypeNameValueStorage
    public long getLong(@NonNull T t10, @NonNull String str) {
        if (t10 != null) {
            if (str != null) {
                return getStoreForSeparator(t10).getLong(str);
            }
            throw new NullPointerException("name is marked non-null but is null");
        }
        throw new NullPointerException("separator is marked non-null but is null");
    }

    @NonNull
    protected abstract IMultiTypeNameValueStorage getStoreForSeparator(@NonNull T t10);

    @Override // com.microsoft.identity.common.java.interfaces.IPerSeparatorMultiTypeNameValueStorage
    public String getString(@NonNull T t10, @NonNull String str) {
        if (t10 != null) {
            if (str != null) {
                return getStoreForSeparator(t10).getString(str);
            }
            throw new NullPointerException("name is marked non-null but is null");
        }
        throw new NullPointerException("separator is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.interfaces.IPerSeparatorMultiTypeNameValueStorage
    @NonNull
    public Set<String> keySet(@NonNull T t10) {
        if (t10 != null) {
            return getStoreForSeparator(t10).getAll().keySet();
        }
        throw new NullPointerException("separator is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.interfaces.IPerSeparatorMultiTypeNameValueStorage
    public void putLong(@NonNull T t10, @NonNull String str, long j10) {
        if (t10 != null) {
            if (str != null) {
                getStoreForSeparator(t10).putLong(str, j10);
                return;
            }
            throw new NullPointerException("name is marked non-null but is null");
        }
        throw new NullPointerException("separator is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.interfaces.IPerSeparatorMultiTypeNameValueStorage
    public void putString(@NonNull T t10, @NonNull String str, String str2) {
        if (t10 != null) {
            if (str != null) {
                getStoreForSeparator(t10).putString(str, str2);
                return;
            }
            throw new NullPointerException("name is marked non-null but is null");
        }
        throw new NullPointerException("separator is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.interfaces.IPerSeparatorMultiTypeNameValueStorage
    public void remove(@NonNull T t10, @NonNull String str) {
        if (t10 != null) {
            if (str != null) {
                getStoreForSeparator(t10).remove(str);
                return;
            }
            throw new NullPointerException("name is marked non-null but is null");
        }
        throw new NullPointerException("separator is marked non-null but is null");
    }
}
