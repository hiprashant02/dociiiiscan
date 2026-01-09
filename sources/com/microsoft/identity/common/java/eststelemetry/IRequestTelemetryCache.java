package com.microsoft.identity.common.java.eststelemetry;

import com.microsoft.identity.common.java.eststelemetry.IRequestTelemetry;
/* loaded from: classes4.dex */
public interface IRequestTelemetryCache<T extends IRequestTelemetry> {
    void clear();

    T getRequestTelemetryFromCache();

    void saveRequestTelemetryToCache(T t10);
}
