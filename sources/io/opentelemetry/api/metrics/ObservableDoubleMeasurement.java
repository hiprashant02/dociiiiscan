package io.opentelemetry.api.metrics;

import io.opentelemetry.api.common.Attributes;
/* loaded from: classes5.dex */
public interface ObservableDoubleMeasurement extends ObservableMeasurement {
    void record(double d10);

    void record(double d10, Attributes attributes);
}
