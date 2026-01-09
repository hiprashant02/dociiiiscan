package com.microsoft.identity.common;

import android.content.Context;
import com.microsoft.identity.common.internal.cache.SharedPreferencesFileManager;
import com.microsoft.identity.common.internal.util.AbstractSharedPrefNameValueStorage;
import com.microsoft.identity.common.java.util.ported.Predicate;
import java.util.Iterator;
import java.util.Map;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class SharedPreferenceStringStorage extends AbstractSharedPrefNameValueStorage<String> {
    public SharedPreferenceStringStorage(@NonNull Context context, @NonNull String str) {
        super(SharedPreferencesFileManager.getSharedPreferences(context, str, null));
        if (context != null) {
            if (str != null) {
                return;
            }
            throw new NullPointerException("sharedPrefFileName is marked non-null but is null");
        }
        throw new NullPointerException("context is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.interfaces.INameValueStorage
    @NonNull
    public Map<String, String> getAll() {
        return this.mManager.getAll();
    }

    @Override // com.microsoft.identity.common.java.interfaces.INameValueStorage
    public Iterator<Map.Entry<String, String>> getAllFilteredByKey(Predicate<String> predicate) {
        return this.mManager.getAllFilteredByKey(predicate);
    }

    @Override // com.microsoft.identity.common.java.interfaces.INameValueStorage
    public String get(@NonNull String str) {
        if (str != null) {
            return this.mManager.getString(str);
        }
        throw new NullPointerException("name is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.interfaces.INameValueStorage
    public void put(@NonNull String str, String str2) {
        if (str != null) {
            this.mManager.putString(str, str2);
            return;
        }
        throw new NullPointerException("name is marked non-null but is null");
    }
}
