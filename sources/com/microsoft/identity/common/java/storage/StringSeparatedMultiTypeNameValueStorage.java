package com.microsoft.identity.common.java.storage;

import com.microsoft.identity.common.java.cache.IMultiTypeNameValueStorage;
import com.microsoft.identity.common.java.interfaces.AbstractPerSeparatorMultiTypeNameValueStorage;
import com.microsoft.identity.common.java.interfaces.IPlatformComponents;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class StringSeparatedMultiTypeNameValueStorage extends AbstractPerSeparatorMultiTypeNameValueStorage<String> {
    private static final int MAX_ITEM_COUNT = 25;
    private static final Map<String, IMultiTypeNameValueStorage> sStringSeparatedStorageCache = Collections.synchronizedMap(new AnonymousClass1(2, 0.75f, true));
    @NonNull
    private final IPlatformComponents mPlatformComponents;
    private final boolean mShouldEncrypt;

    /* renamed from: com.microsoft.identity.common.java.storage.StringSeparatedMultiTypeNameValueStorage$1 */
    /* loaded from: classes4.dex */
    class AnonymousClass1 extends LinkedHashMap<String, IMultiTypeNameValueStorage> {
        AnonymousClass1(int i10, float f10, boolean z10) {
            super(i10, f10, z10);
        }

        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry<String, IMultiTypeNameValueStorage> entry) {
            if (size() > 25) {
                return true;
            }
            return false;
        }
    }

    public StringSeparatedMultiTypeNameValueStorage(@NonNull IPlatformComponents iPlatformComponents, boolean z10) {
        if (iPlatformComponents != null) {
            this.mPlatformComponents = iPlatformComponents;
            this.mShouldEncrypt = z10;
            return;
        }
        throw new NullPointerException("mPlatformComponents is marked non-null but is null");
    }

    public /* synthetic */ IMultiTypeNameValueStorage lambda$getStoreForSeparator$0(String str, String str2) {
        if (this.mShouldEncrypt) {
            IPlatformComponents iPlatformComponents = this.mPlatformComponents;
            return iPlatformComponents.getEncryptedFileStore(str, iPlatformComponents.getStorageEncryptionManager());
        }
        return this.mPlatformComponents.getFileStore(str);
    }

    @Override // com.microsoft.identity.common.java.interfaces.AbstractPerSeparatorMultiTypeNameValueStorage
    @NonNull
    public synchronized IMultiTypeNameValueStorage getStoreForSeparator(@NonNull String str) {
        if (str != null) {
        } else {
            throw new NullPointerException("separator is marked non-null but is null");
        }
        return sStringSeparatedStorageCache.computeIfAbsent(str, new a(this, str));
    }
}
