package io.opentelemetry.api.internal;

import io.opentelemetry.api.trace.SpanContext;
import io.opentelemetry.api.trace.SpanId;
import io.opentelemetry.api.trace.TraceFlags;
import io.opentelemetry.api.trace.TraceId;
import io.opentelemetry.api.trace.TraceState;
import javax.annotation.concurrent.Immutable;
@Immutable
/* loaded from: classes5.dex */
public abstract class ImmutableSpanContext implements SpanContext {
    public static final SpanContext INVALID = createInternal(TraceId.getInvalid(), SpanId.getInvalid(), TraceFlags.getDefault(), TraceState.getDefault(), false, false);

    public static SpanContext create(String str, String str2, TraceFlags traceFlags, TraceState traceState, boolean z10, boolean z11) {
        if (!z11 && (!SpanId.isValid(str2) || !TraceId.isValid(str))) {
            return createInternal(TraceId.getInvalid(), SpanId.getInvalid(), traceFlags, traceState, z10, false);
        }
        return createInternal(str, str2, traceFlags, traceState, z10, true);
    }

    private static AutoValue_ImmutableSpanContext createInternal(String str, String str2, TraceFlags traceFlags, TraceState traceState, boolean z10, boolean z11) {
        return new AutoValue_ImmutableSpanContext(str, str2, traceFlags, traceState, z10, z11);
    }

    @Override // io.opentelemetry.api.trace.SpanContext
    public abstract boolean isValid();
}
