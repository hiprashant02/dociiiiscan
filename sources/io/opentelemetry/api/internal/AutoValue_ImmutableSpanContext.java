package io.opentelemetry.api.internal;

import io.opentelemetry.api.trace.TraceFlags;
import io.opentelemetry.api.trace.TraceState;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public final class AutoValue_ImmutableSpanContext extends ImmutableSpanContext {
    private final boolean remote;
    private final String spanId;
    private final TraceFlags traceFlags;
    private final String traceId;
    private final TraceState traceState;
    private final boolean valid;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AutoValue_ImmutableSpanContext(String str, String str2, TraceFlags traceFlags, TraceState traceState, boolean z10, boolean z11) {
        if (str != null) {
            this.traceId = str;
            if (str2 != null) {
                this.spanId = str2;
                if (traceFlags != null) {
                    this.traceFlags = traceFlags;
                    if (traceState != null) {
                        this.traceState = traceState;
                        this.remote = z10;
                        this.valid = z11;
                        return;
                    }
                    throw new NullPointerException("Null traceState");
                }
                throw new NullPointerException("Null traceFlags");
            }
            throw new NullPointerException("Null spanId");
        }
        throw new NullPointerException("Null traceId");
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImmutableSpanContext)) {
            return false;
        }
        ImmutableSpanContext immutableSpanContext = (ImmutableSpanContext) obj;
        if (this.traceId.equals(immutableSpanContext.getTraceId()) && this.spanId.equals(immutableSpanContext.getSpanId()) && this.traceFlags.equals(immutableSpanContext.getTraceFlags()) && this.traceState.equals(immutableSpanContext.getTraceState()) && this.remote == immutableSpanContext.isRemote() && this.valid == immutableSpanContext.isValid()) {
            return true;
        }
        return false;
    }

    @Override // io.opentelemetry.api.trace.SpanContext
    public String getSpanId() {
        return this.spanId;
    }

    @Override // io.opentelemetry.api.trace.SpanContext
    public TraceFlags getTraceFlags() {
        return this.traceFlags;
    }

    @Override // io.opentelemetry.api.trace.SpanContext
    public String getTraceId() {
        return this.traceId;
    }

    @Override // io.opentelemetry.api.trace.SpanContext
    public TraceState getTraceState() {
        return this.traceState;
    }

    public int hashCode() {
        int i10;
        int hashCode = (((((((this.traceId.hashCode() ^ 1000003) * 1000003) ^ this.spanId.hashCode()) * 1000003) ^ this.traceFlags.hashCode()) * 1000003) ^ this.traceState.hashCode()) * 1000003;
        int i11 = 1231;
        if (this.remote) {
            i10 = 1231;
        } else {
            i10 = 1237;
        }
        int i12 = (hashCode ^ i10) * 1000003;
        if (!this.valid) {
            i11 = 1237;
        }
        return i12 ^ i11;
    }

    @Override // io.opentelemetry.api.trace.SpanContext
    public boolean isRemote() {
        return this.remote;
    }

    @Override // io.opentelemetry.api.internal.ImmutableSpanContext, io.opentelemetry.api.trace.SpanContext
    public boolean isValid() {
        return this.valid;
    }

    public String toString() {
        return "ImmutableSpanContext{traceId=" + this.traceId + ", spanId=" + this.spanId + ", traceFlags=" + this.traceFlags + ", traceState=" + this.traceState + ", remote=" + this.remote + ", valid=" + this.valid + "}";
    }
}
