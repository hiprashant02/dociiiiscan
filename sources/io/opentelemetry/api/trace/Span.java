package io.opentelemetry.api.trace;

import io.opentelemetry.api.common.AttributeKey;
import io.opentelemetry.api.common.Attributes;
import io.opentelemetry.api.internal.ValidationUtil;
import io.opentelemetry.context.Context;
import io.opentelemetry.context.ImplicitContextKeyed;
import java.time.Instant;
import java.util.concurrent.TimeUnit;
/* loaded from: classes5.dex */
public interface Span extends ImplicitContextKeyed {
    static Span current() {
        Span span = (Span) Context.current().get(SpanContextKey.KEY);
        if (span == null) {
            return getInvalid();
        }
        return span;
    }

    static Span fromContext(Context context) {
        if (context == null) {
            ValidationUtil.log("context is null");
            return getInvalid();
        }
        Span span = (Span) context.get(SpanContextKey.KEY);
        if (span == null) {
            return getInvalid();
        }
        return span;
    }

    static Span fromContextOrNull(Context context) {
        if (context == null) {
            ValidationUtil.log("context is null");
            return null;
        }
        return (Span) context.get(SpanContextKey.KEY);
    }

    static Span getInvalid() {
        return PropagatedSpan.INVALID;
    }

    /* synthetic */ default void lambda$setAllAttributes$0(AttributeKey attributeKey, Object obj) {
        setAttribute((AttributeKey<AttributeKey>) attributeKey, (AttributeKey) obj);
    }

    static Span wrap(SpanContext spanContext) {
        if (spanContext == null) {
            ValidationUtil.log("context is null");
            return getInvalid();
        } else if (!spanContext.isValid()) {
            return getInvalid();
        } else {
            return PropagatedSpan.create(spanContext);
        }
    }

    default Span addEvent(String str) {
        return addEvent(str, Attributes.empty());
    }

    Span addEvent(String str, Attributes attributes);

    Span addEvent(String str, Attributes attributes, long j10, TimeUnit timeUnit);

    void end();

    void end(long j10, TimeUnit timeUnit);

    default void end(Instant instant) {
        long epochSecond;
        int nano;
        if (instant == null) {
            end();
            return;
        }
        TimeUnit timeUnit = TimeUnit.SECONDS;
        epochSecond = instant.getEpochSecond();
        long nanos = timeUnit.toNanos(epochSecond);
        nano = instant.getNano();
        end(nanos + nano, TimeUnit.NANOSECONDS);
    }

    SpanContext getSpanContext();

    boolean isRecording();

    default Span recordException(Throwable th2) {
        return recordException(th2, Attributes.empty());
    }

    Span recordException(Throwable th2, Attributes attributes);

    default Span setAllAttributes(Attributes attributes) {
        if (attributes != null && !attributes.isEmpty()) {
            attributes.forEach(new c(this));
        }
        return this;
    }

    <T> Span setAttribute(AttributeKey<T> attributeKey, T t10);

    default Span setAttribute(String str, String str2) {
        return setAttribute((AttributeKey<AttributeKey<String>>) AttributeKey.stringKey(str), (AttributeKey<String>) str2);
    }

    default Span setStatus(StatusCode statusCode) {
        return setStatus(statusCode, "");
    }

    Span setStatus(StatusCode statusCode, String str);

    @Override // io.opentelemetry.context.ImplicitContextKeyed
    default Context storeInContext(Context context) {
        return context.with(SpanContextKey.KEY, this);
    }

    Span updateName(String str);

    default Span addEvent(String str, long j10, TimeUnit timeUnit) {
        return addEvent(str, Attributes.empty(), j10, timeUnit);
    }

    default Span setAttribute(String str, long j10) {
        return setAttribute((AttributeKey<AttributeKey<Long>>) AttributeKey.longKey(str), (AttributeKey<Long>) Long.valueOf(j10));
    }

    default Span addEvent(String str, Instant instant) {
        long epochSecond;
        int nano;
        if (instant == null) {
            return addEvent(str);
        }
        TimeUnit timeUnit = TimeUnit.SECONDS;
        epochSecond = instant.getEpochSecond();
        long nanos = timeUnit.toNanos(epochSecond);
        nano = instant.getNano();
        return addEvent(str, nanos + nano, TimeUnit.NANOSECONDS);
    }

    default Span setAttribute(String str, double d10) {
        return setAttribute((AttributeKey<AttributeKey<Double>>) AttributeKey.doubleKey(str), (AttributeKey<Double>) Double.valueOf(d10));
    }

    default Span setAttribute(String str, boolean z10) {
        return setAttribute((AttributeKey<AttributeKey<Boolean>>) AttributeKey.booleanKey(str), (AttributeKey<Boolean>) Boolean.valueOf(z10));
    }

    default Span setAttribute(AttributeKey<Long> attributeKey, int i10) {
        return setAttribute((AttributeKey<AttributeKey<Long>>) attributeKey, (AttributeKey<Long>) Long.valueOf(i10));
    }

    default Span addEvent(String str, Attributes attributes, Instant instant) {
        long epochSecond;
        int nano;
        if (instant == null) {
            return addEvent(str, attributes);
        }
        TimeUnit timeUnit = TimeUnit.SECONDS;
        epochSecond = instant.getEpochSecond();
        long nanos = timeUnit.toNanos(epochSecond);
        nano = instant.getNano();
        return addEvent(str, attributes, nanos + nano, TimeUnit.NANOSECONDS);
    }
}
