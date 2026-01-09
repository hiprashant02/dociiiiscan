package com.microsoft.identity.common.java.providers.oauth2;

import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import java.util.UUID;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class DefaultStateGenerator implements IStateGenerator {
    @Override // com.microsoft.identity.common.java.providers.oauth2.IStateGenerator
    @NonNull
    public String generate() {
        UUID randomUUID = UUID.randomUUID();
        UUID randomUUID2 = UUID.randomUUID();
        return randomUUID.toString() + CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR + randomUUID2.toString();
    }
}
