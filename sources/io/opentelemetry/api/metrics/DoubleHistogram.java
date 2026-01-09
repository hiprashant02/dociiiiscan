package io.opentelemetry.api.metrics;

import io.opentelemetry.api.common.Attributes;
import io.opentelemetry.context.Context;
/* loaded from: classes5.dex */
public interface DoubleHistogram {
    void record(double d10);

    void record(double d10, Attributes attributes);

    void record(double d10, Attributes attributes, Context context);
}
