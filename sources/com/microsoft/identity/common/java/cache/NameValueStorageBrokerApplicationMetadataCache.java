package com.microsoft.identity.common.java.cache;

import com.ironsource.b9;
import com.microsoft.identity.common.java.interfaces.IPlatformComponents;
import com.microsoft.identity.common.java.logging.Logger;
import com.microsoft.identity.common.java.util.StringUtil;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class NameValueStorageBrokerApplicationMetadataCache extends NameValueStorageFileManagerSimpleCacheImpl<BrokerApplicationMetadata> implements IBrokerApplicationMetadataCache {
    private static final String DEFAULT_APP_METADATA_CACHE_NAME = "com.microsoft.identity.app-meta-cache";
    private static final String KEY_CACHE_LIST = "app-meta-cache";
    private static final String TAG = "NameValueStorageBrokerApplicationMetadataCache";

    public NameValueStorageBrokerApplicationMetadataCache(@NonNull IPlatformComponents iPlatformComponents) {
        super(iPlatformComponents, DEFAULT_APP_METADATA_CACHE_NAME, KEY_CACHE_LIST, true);
        if (iPlatformComponents != null) {
            return;
        }
        throw new NullPointerException("context is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.cache.IBrokerApplicationMetadataCache
    public Set<String> getAllClientIds() {
        HashSet hashSet = new HashSet();
        for (BrokerApplicationMetadata brokerApplicationMetadata : getAll()) {
            hashSet.add(brokerApplicationMetadata.getClientId());
        }
        Logger.verbose(TAG + ":getAllClientIds", "Found [" + hashSet.size() + "] client ids.");
        return hashSet;
    }

    @Override // com.microsoft.identity.common.java.cache.IBrokerApplicationMetadataCache
    public List<BrokerApplicationMetadata> getAllFociApplicationMetadata() {
        Set<String> allFociClientIds = getAllFociClientIds();
        ArrayList arrayList = new ArrayList();
        for (BrokerApplicationMetadata brokerApplicationMetadata : getAll()) {
            if (allFociClientIds.contains(brokerApplicationMetadata.getClientId())) {
                arrayList.add(brokerApplicationMetadata);
            }
        }
        return arrayList;
    }

    @Override // com.microsoft.identity.common.java.cache.IBrokerApplicationMetadataCache
    public Set<String> getAllFociClientIds() {
        return getAllFociClientIds(false);
    }

    @Override // com.microsoft.identity.common.java.cache.IBrokerApplicationMetadataCache
    public Set<String> getAllNonFociClientIds() {
        return getAllFociClientIds(true);
    }

    @Override // com.microsoft.identity.common.java.cache.IListTypeToken
    public Type getListTypeToken() {
        return com.google.gson.reflect.a.getParameterized(List.class, BrokerApplicationMetadata.class).getType();
    }

    @Override // com.microsoft.identity.common.java.cache.IBrokerApplicationMetadataCache
    public BrokerApplicationMetadata getMetadata(@NonNull String str, @NonNull String str2, int i10) {
        BrokerApplicationMetadata brokerApplicationMetadata;
        if (str != null) {
            if (str2 != null) {
                Iterator<BrokerApplicationMetadata> it2 = getAll().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        brokerApplicationMetadata = it2.next();
                        if (str.equals(brokerApplicationMetadata.getClientId()) && str2.equals(brokerApplicationMetadata.getEnvironment()) && i10 == brokerApplicationMetadata.getUid()) {
                            Logger.verbose(TAG + brokerApplicationMetadata, "Metadata located.");
                            break;
                        }
                    } else {
                        brokerApplicationMetadata = null;
                        break;
                    }
                }
                if (brokerApplicationMetadata == null) {
                    Logger.warn(TAG + ":getMetadata", "Metadata could not be found for clientId, environment: [" + str + ", " + str2 + b9.i.f23668e);
                }
                return brokerApplicationMetadata;
            }
            throw new NullPointerException("environment is marked non-null but is null");
        }
        throw new NullPointerException("clientId is marked non-null but is null");
    }

    public void remove(@NonNull String str, int i10) {
        if (str != null) {
            for (BrokerApplicationMetadata brokerApplicationMetadata : getAll()) {
                if (str.equalsIgnoreCase(brokerApplicationMetadata.getClientId()) && i10 == brokerApplicationMetadata.getUid()) {
                    remove(brokerApplicationMetadata);
                }
            }
            return;
        }
        throw new NullPointerException("clientId is marked non-null but is null");
    }

    private Set<String> getAllFociClientIds(boolean z10) {
        HashSet hashSet = new HashSet();
        for (BrokerApplicationMetadata brokerApplicationMetadata : getAll()) {
            if (!z10) {
                if (!StringUtil.isNullOrEmpty(brokerApplicationMetadata.getFoci())) {
                    hashSet.add(brokerApplicationMetadata.getClientId());
                }
            } else if (StringUtil.isNullOrEmpty(brokerApplicationMetadata.getFoci())) {
                hashSet.add(brokerApplicationMetadata.getClientId());
            }
        }
        Logger.verbose(TAG + ":getAllFociClientIds", "Found [" + hashSet.size() + "] client ids.");
        return hashSet;
    }
}
