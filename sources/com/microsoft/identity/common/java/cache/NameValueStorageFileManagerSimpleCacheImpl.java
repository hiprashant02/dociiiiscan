package com.microsoft.identity.common.java.cache;

import com.google.gson.Gson;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import com.microsoft.identity.common.java.interfaces.INameValueStorage;
import com.microsoft.identity.common.java.interfaces.IPlatformComponents;
import com.microsoft.identity.common.java.logging.Logger;
import com.microsoft.identity.common.java.util.StringUtil;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import lombok.NonNull;
/* loaded from: classes4.dex */
public abstract class NameValueStorageFileManagerSimpleCacheImpl<T> implements ISimpleCache<T>, IListTypeToken {
    private static final String EMTPY_ARRAY = "[]";
    private static final String TAG = "NameValueStorageFileManagerSimpleCacheImpl";
    private static final String TIMING_TAG = "execWithTiming";
    private final IPlatformComponents mComponents;
    private final boolean mForceReinsertionOfDuplicates;
    private final Gson mGson;
    private final String mKeySingleEntry;
    private final INameValueStorage<String> mStorage;

    /* renamed from: com.microsoft.identity.common.java.cache.NameValueStorageFileManagerSimpleCacheImpl$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 implements NamedRunnable<Boolean> {
        final /* synthetic */ Object val$t;

        AnonymousClass1(Object obj) {
            this.val$t = obj;
        }

        @Override // com.microsoft.identity.common.java.cache.NameValueStorageFileManagerSimpleCacheImpl.NamedRunnable
        public String getName() {
            return "insert";
        }

        @Override // java.util.concurrent.Callable
        public Boolean call() {
            HashSet hashSet = new HashSet(NameValueStorageFileManagerSimpleCacheImpl.this.getAll());
            if (NameValueStorageFileManagerSimpleCacheImpl.this.mForceReinsertionOfDuplicates) {
                hashSet.remove(this.val$t);
            }
            hashSet.add(this.val$t);
            NameValueStorageFileManagerSimpleCacheImpl.this.mStorage.put(NameValueStorageFileManagerSimpleCacheImpl.this.mKeySingleEntry, NameValueStorageFileManagerSimpleCacheImpl.this.mGson.x(hashSet));
            return Boolean.TRUE;
        }
    }

    /* renamed from: com.microsoft.identity.common.java.cache.NameValueStorageFileManagerSimpleCacheImpl$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass2 implements NamedRunnable<Boolean> {
        final /* synthetic */ Object val$t;

        AnonymousClass2(Object obj) {
            this.val$t = obj;
        }

        @Override // com.microsoft.identity.common.java.cache.NameValueStorageFileManagerSimpleCacheImpl.NamedRunnable
        public String getName() {
            return "remove";
        }

        @Override // java.util.concurrent.Callable
        public Boolean call() {
            HashSet hashSet = new HashSet(NameValueStorageFileManagerSimpleCacheImpl.this.getAll());
            hashSet.remove(this.val$t);
            NameValueStorageFileManagerSimpleCacheImpl.this.mStorage.put(NameValueStorageFileManagerSimpleCacheImpl.this.mKeySingleEntry, NameValueStorageFileManagerSimpleCacheImpl.this.mGson.x(hashSet));
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.java.cache.NameValueStorageFileManagerSimpleCacheImpl$3  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass3 implements NamedRunnable<List<T>> {
        AnonymousClass3() {
        }

        @Override // com.microsoft.identity.common.java.cache.NameValueStorageFileManagerSimpleCacheImpl.NamedRunnable
        public String getName() {
            return "getAll";
        }

        @Override // java.util.concurrent.Callable
        public List<T> call() {
            String str = (String) NameValueStorageFileManagerSimpleCacheImpl.this.mStorage.get(NameValueStorageFileManagerSimpleCacheImpl.this.mKeySingleEntry);
            if (StringUtil.isNullOrEmpty(str)) {
                str = "[]";
            }
            return (List) NameValueStorageFileManagerSimpleCacheImpl.this.mGson.p(str, NameValueStorageFileManagerSimpleCacheImpl.this.getListTypeToken());
        }
    }

    /* renamed from: com.microsoft.identity.common.java.cache.NameValueStorageFileManagerSimpleCacheImpl$4  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass4 implements NamedRunnable<Boolean> {
        AnonymousClass4() {
        }

        @Override // com.microsoft.identity.common.java.cache.NameValueStorageFileManagerSimpleCacheImpl.NamedRunnable
        public String getName() {
            return "clear";
        }

        @Override // java.util.concurrent.Callable
        public Boolean call() {
            NameValueStorageFileManagerSimpleCacheImpl.this.mStorage.clear();
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public interface NamedRunnable<V> extends Callable<V> {
        String getName();
    }

    public NameValueStorageFileManagerSimpleCacheImpl(@NonNull IPlatformComponents iPlatformComponents, @NonNull String str, @NonNull String str2) {
        this(iPlatformComponents, str, str2, false);
        if (iPlatformComponents == null) {
            throw new NullPointerException("components is marked non-null but is null");
        }
        if (str == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
        if (str2 == null) {
            throw new NullPointerException("singleKey is marked non-null but is null");
        }
    }

    private <V> V execWithTiming(@NonNull NamedRunnable<V> namedRunnable) {
        if (namedRunnable != null) {
            long nanosecondTime = this.mComponents.getPlatformUtil().getNanosecondTime();
            try {
                try {
                    return namedRunnable.call();
                } catch (Exception e10) {
                    if (e10 instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    StringBuilder sb2 = new StringBuilder();
                    String str = TAG;
                    sb2.append(str);
                    sb2.append(TIMING_TAG);
                    Logger.error(sb2.toString(), "Error during operation", e10);
                    String str2 = str + TIMING_TAG;
                    Logger.verbose(str2, namedRunnable.getName() + " finished in: " + (this.mComponents.getPlatformUtil().getNanosecondTime() - nanosecondTime) + TokenAuthenticationScheme.SCHEME_DELIMITER + TimeUnit.NANOSECONDS.name());
                    return null;
                }
            } finally {
                String str3 = TAG + TIMING_TAG;
                Logger.verbose(str3, namedRunnable.getName() + " finished in: " + (this.mComponents.getPlatformUtil().getNanosecondTime() - nanosecondTime) + TokenAuthenticationScheme.SCHEME_DELIMITER + TimeUnit.NANOSECONDS.name());
            }
        }
        throw new NullPointerException("runnable is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.cache.ISimpleCache
    public boolean clear() {
        return ((Boolean) execWithTiming(new AnonymousClass4())).booleanValue();
    }

    @Override // com.microsoft.identity.common.java.cache.ISimpleCache
    public List<T> getAll() {
        return (List) execWithTiming(new AnonymousClass3());
    }

    @Override // com.microsoft.identity.common.java.cache.ISimpleCache
    public boolean insert(T t10) {
        return ((Boolean) execWithTiming(new AnonymousClass1(t10))).booleanValue();
    }

    @Override // com.microsoft.identity.common.java.cache.ISimpleCache
    public boolean remove(T t10) {
        return ((Boolean) execWithTiming(new AnonymousClass2(t10))).booleanValue();
    }

    public NameValueStorageFileManagerSimpleCacheImpl(@NonNull IPlatformComponents iPlatformComponents, @NonNull String str, @NonNull String str2, boolean z10) {
        this.mGson = new Gson();
        if (iPlatformComponents == null) {
            throw new NullPointerException("components is marked non-null but is null");
        }
        if (str == null) {
            throw new NullPointerException("name is marked non-null but is null");
        }
        if (str2 != null) {
            Logger.verbose(TAG + "::ctor", "Init");
            this.mComponents = iPlatformComponents;
            this.mStorage = iPlatformComponents.getNameValueStore(str, String.class);
            this.mKeySingleEntry = str2;
            this.mForceReinsertionOfDuplicates = z10;
            return;
        }
        throw new NullPointerException("singleKey is marked non-null but is null");
    }
}
