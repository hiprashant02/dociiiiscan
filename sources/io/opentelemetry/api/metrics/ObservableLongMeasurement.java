package io.opentelemetry.api.metrics;

import io.opentelemetry.api.common.Attributes;
/* loaded from: classes5.dex */
public interface ObservableLongMeasurement extends ObservableMeasurement {
    void record(long j10);

    void record(long j10, Attributes attributes);
}
