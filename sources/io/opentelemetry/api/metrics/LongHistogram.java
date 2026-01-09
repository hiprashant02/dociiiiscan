package io.opentelemetry.api.metrics;

import io.opentelemetry.api.common.Attributes;
import io.opentelemetry.context.Context;
/* loaded from: classes5.dex */
public interface LongHistogram {
    void record(long j10);

    void record(long j10, Attributes attributes);

    void record(long j10, Attributes attributes, Context context);
}
