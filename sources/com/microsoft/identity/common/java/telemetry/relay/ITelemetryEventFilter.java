package com.microsoft.identity.common.java.telemetry.relay;

import lombok.NonNull;
/* loaded from: classes4.dex */
public interface ITelemetryEventFilter<T> {
    T apply(@NonNull T t10);
}
