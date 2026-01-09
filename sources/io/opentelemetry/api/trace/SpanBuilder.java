package io.opentelemetry.api.trace;

import io.opentelemetry.api.common.AttributeKey;
import io.opentelemetry.api.common.Attributes;
import io.opentelemetry.context.Context;
import java.time.Instant;
import java.util.concurrent.TimeUnit;
/* loaded from: classes5.dex */
public interface SpanBuilder {
    /* JADX INFO: Access modifiers changed from: private */
    /* synthetic */ default void lambda$setAllAttributes$0(AttributeKey attributeKey, Object obj) {
        setAttribute((AttributeKey<AttributeKey>) attributeKey, (AttributeKey) obj);
    }

    SpanBuilder addLink(SpanContext spanContext);

    SpanBuilder addLink(SpanContext spanContext, Attributes attributes);

    default SpanBuilder setAllAttributes(Attributes attributes) {
        if (attributes != null && !attributes.isEmpty()) {
            attributes.forEach(new d(this));
        }
        return this;
    }

    <T> SpanBuilder setAttribute(AttributeKey<T> attributeKey, T t10);

    SpanBuilder setAttribute(String str, double d10);

    SpanBuilder setAttribute(String str, long j10);

    SpanBuilder setAttribute(String str, String str2);

    SpanBuilder setAttribute(String str, boolean z10);

    SpanBuilder setNoParent();

    SpanBuilder setParent(Context context);

    SpanBuilder setSpanKind(SpanKind spanKind);

    SpanBuilder setStartTimestamp(long j10, TimeUnit timeUnit);

    default SpanBuilder setStartTimestamp(Instant instant) {
        long epochSecond;
        int nano;
        if (instant == null) {
            return this;
        }
        TimeUnit timeUnit = TimeUnit.SECONDS;
        epochSecond = instant.getEpochSecond();
        long nanos = timeUnit.toNanos(epochSecond);
        nano = instant.getNano();
        return setStartTimestamp(nanos + nano, TimeUnit.NANOSECONDS);
    }

    Span startSpan();
}
