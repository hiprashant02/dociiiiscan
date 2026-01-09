package io.opentelemetry.api.metrics;

import io.opentelemetry.api.common.Attributes;
import io.opentelemetry.context.Context;
/* loaded from: classes5.dex */
public interface LongUpDownCounter {
    void add(long j10);

    void add(long j10, Attributes attributes);

    void add(long j10, Attributes attributes, Context context);
}
