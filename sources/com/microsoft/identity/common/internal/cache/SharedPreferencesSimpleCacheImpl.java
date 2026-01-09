package com.microsoft.identity.common.internal.cache;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.ironsource.b9;
import com.microsoft.identity.common.java.cache.IListTypeToken;
import com.microsoft.identity.common.java.cache.ISimpleCache;
import com.microsoft.identity.common.logging.Logger;
import java.util.HashSet;
import java.util.List;
/* loaded from: classes4.dex */
public abstract class SharedPreferencesSimpleCacheImpl<T> implements ISimpleCache<T>, IListTypeToken {
    private static final String EMPTY_ARRAY = "[]";
    private static final String TAG = "SharedPreferencesSimpleCacheImpl";
    private final Gson mGson = new Gson();
    private final String mKeySingleEntry;
    private final SharedPreferences mSharedPrefs;

    public SharedPreferencesSimpleCacheImpl(Context context, String str, String str2) {
        Logger.verbose(TAG + "::constructor", "Init");
        this.mSharedPrefs = context.getSharedPreferences(str, 0);
        this.mKeySingleEntry = str2;
    }

    @Override // com.microsoft.identity.common.java.cache.ISimpleCache
    public boolean clear() {
        String str = TAG + ":clear";
        boolean commit = this.mSharedPrefs.edit().clear().commit();
        if (!commit) {
            Logger.warn(str, "Failed to clear cache.");
        } else {
            Logger.verbose(str, "Cache successfully cleared.");
        }
        return commit;
    }

    @Override // com.microsoft.identity.common.java.cache.ISimpleCache
    public List<T> getAll() {
        List<T> list = (List) this.mGson.p(this.mSharedPrefs.getString(this.mKeySingleEntry, "[]"), getListTypeToken());
        Logger.verbose(TAG + ":getAll", "Found [" + list.size() + "] cache entries.");
        return list;
    }

    @Override // com.microsoft.identity.common.java.cache.ISimpleCache
    public boolean insert(T t10) {
        String str = TAG + ":insert";
        HashSet hashSet = new HashSet(getAll());
        Logger.verbose(str, "Existing metadata contained [" + hashSet.size() + "] elements.");
        hashSet.add(t10);
        Logger.verbose(str, "New metadata set size: [" + hashSet.size() + b9.i.f23668e);
        String x10 = this.mGson.x(hashSet);
        Logger.verbose(str, "Writing cache entry.");
        boolean commit = this.mSharedPrefs.edit().putString(this.mKeySingleEntry, x10).commit();
        if (commit) {
            Logger.verbose(str, "Cache successfully updated.");
        } else {
            Logger.warn(str, "Error writing to cache.");
        }
        return commit;
    }

    @Override // com.microsoft.identity.common.java.cache.ISimpleCache
    public boolean remove(T t10) {
        String str = TAG + ":remove";
        HashSet hashSet = new HashSet(getAll());
        Logger.verbose(str, "Existing metadata contained [" + hashSet.size() + "] elements.");
        boolean remove = hashSet.remove(t10);
        Logger.verbose(str, "New metadata set size: [" + hashSet.size() + b9.i.f23668e);
        if (!remove) {
            Logger.warn(str, "Nothing to delete -- cache entry is missing!");
            return true;
        }
        String x10 = this.mGson.x(hashSet);
        Logger.verbose(str, "Writing new cache values...");
        boolean commit = this.mSharedPrefs.edit().putString(this.mKeySingleEntry, x10).commit();
        Logger.verbose(str, "Updated cache contents written? [" + commit + b9.i.f23668e);
        return commit;
    }
}
