package com.microsoft.identity.common.java.registry;

import com.google.gson.reflect.a;
import com.ironsource.b9;
import com.microsoft.identity.common.java.cache.NameValueStorageFileManagerSimpleCacheImpl;
import com.microsoft.identity.common.java.interfaces.IPlatformComponents;
import com.microsoft.identity.common.java.logging.Logger;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.List;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class DefaultBrokerApplicationRegistry extends NameValueStorageFileManagerSimpleCacheImpl<BrokerApplicationRegistryData> implements IBrokerApplicationRegistry {
    private static final String DEFAULT_APP_REGISTRY_CACHE_NAME = "com.microsoft.identity.app-registry";
    private static final String KEY_APP_REGISTRY = "app-registry";
    private static final String TAG = "DefaultBrokerApplicationRegistry";

    public DefaultBrokerApplicationRegistry(@NonNull IPlatformComponents iPlatformComponents) {
        super(iPlatformComponents, DEFAULT_APP_REGISTRY_CACHE_NAME, KEY_APP_REGISTRY);
        if (iPlatformComponents != null) {
            return;
        }
        throw new NullPointerException("context is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.cache.IListTypeToken
    public Type getListTypeToken() {
        return a.getParameterized(List.class, BrokerApplicationRegistryData.class).getType();
    }

    @Override // com.microsoft.identity.common.java.registry.IBrokerApplicationRegistry
    public BrokerApplicationRegistryData getMetadata(@NonNull String str, String str2, int i10) {
        BrokerApplicationRegistryData brokerApplicationRegistryData;
        if (str != null) {
            Iterator<BrokerApplicationRegistryData> it2 = getAll().iterator();
            while (it2.hasNext()) {
                brokerApplicationRegistryData = it2.next();
                if (str.equals(brokerApplicationRegistryData.getClientId()) && i10 == brokerApplicationRegistryData.getUid() && (str2 == null || str2.equals(brokerApplicationRegistryData.getEnvironment()))) {
                    Logger.verbose(TAG + brokerApplicationRegistryData, "Metadata located.");
                    break;
                }
            }
            brokerApplicationRegistryData = null;
            if (brokerApplicationRegistryData == null) {
                Logger.warn(TAG + ":getMetadata", "Metadata could not be found for clientId, environment: [" + str + ", " + str2 + b9.i.f23668e);
            }
            return brokerApplicationRegistryData;
        }
        throw new NullPointerException("clientId is marked non-null but is null");
    }
}
