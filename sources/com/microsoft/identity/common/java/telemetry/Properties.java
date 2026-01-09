package com.microsoft.identity.common.java.telemetry;

import com.microsoft.identity.common.java.util.StringUtil;
import java.util.concurrent.ConcurrentHashMap;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class Properties {
    private ConcurrentHashMap<String, String> mProperties;

    Properties(@NonNull ConcurrentHashMap<String, String> concurrentHashMap) {
        if (concurrentHashMap != null) {
            this.mProperties = concurrentHashMap;
            return;
        }
        throw new NullPointerException("properties is marked non-null but is null");
    }

    public ConcurrentHashMap<String, String> getProperties() {
        return this.mProperties;
    }

    public Properties put(String str, String str2) {
        if (this.mProperties == null) {
            this.mProperties = new ConcurrentHashMap<>();
        }
        if (!StringUtil.isNullOrEmpty(str) && !StringUtil.isNullOrEmpty(str2)) {
            this.mProperties.put(str, str2);
        }
        return this;
    }

    public Properties remove(String str) {
        this.mProperties.remove(str);
        return this;
    }

    public Properties remove(String str, String str2) {
        this.mProperties.remove(str, str2);
        return this;
    }

    public Properties() {
        this.mProperties = new ConcurrentHashMap<>(16, 0.75f, 1);
    }

    public Properties put(Properties properties) {
        ConcurrentHashMap<String, String> concurrentHashMap = this.mProperties;
        if (concurrentHashMap == null) {
            this.mProperties = properties.getProperties();
        } else {
            concurrentHashMap.putAll(properties.getProperties());
        }
        return this;
    }
}
