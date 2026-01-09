package com.microsoft.identity.common.java.opentelemetry;

import io.opentelemetry.api.trace.SpanContext;
import io.opentelemetry.api.trace.TraceFlags;
import io.opentelemetry.api.trace.TraceState;
import java.io.Serializable;
import lombok.NonNull;
import md.c;
/* loaded from: classes4.dex */
public class SerializableSpanContext implements SpanContext, Serializable {
    @NonNull
    @c(SerializedNames.SPAN_ID)
    private final String mSpanId;
    @c(SerializedNames.TRACE_FLAGS)
    private final byte mTraceFlags;
    @NonNull
    @c(SerializedNames.TRACE_ID)
    private final String mTraceId;

    /* loaded from: classes4.dex */
    public static class SerializableSpanContextBuilder {
        private String spanId;
        private byte traceFlags;
        private String traceId;

        SerializableSpanContextBuilder() {
        }

        public SerializableSpanContext build() {
            return new SerializableSpanContext(this.traceId, this.spanId, this.traceFlags);
        }

        public SerializableSpanContextBuilder spanId(@NonNull String str) {
            if (str != null) {
                this.spanId = str;
                return this;
            }
            throw new NullPointerException("spanId is marked non-null but is null");
        }

        public String toString() {
            return "SerializableSpanContext.SerializableSpanContextBuilder(traceId=" + this.traceId + ", spanId=" + this.spanId + ", traceFlags=" + ((int) this.traceFlags) + ")";
        }

        public SerializableSpanContextBuilder traceFlags(byte b10) {
            this.traceFlags = b10;
            return this;
        }

        public SerializableSpanContextBuilder traceId(@NonNull String str) {
            if (str != null) {
                this.traceId = str;
                return this;
            }
            throw new NullPointerException("traceId is marked non-null but is null");
        }
    }

    /* loaded from: classes4.dex */
    public static class SerializedNames {
        public static final String PARENT_SPAN_NAME = "parent_span_name";
        public static final String SPAN_ID = "span_id";
        public static final String TRACE_FLAGS = "trace_flags";
        public static final String TRACE_ID = "trace_id";
    }

    SerializableSpanContext(@NonNull String str, @NonNull String str2, byte b10) {
        if (str != null) {
            if (str2 != null) {
                this.mTraceId = str;
                this.mSpanId = str2;
                this.mTraceFlags = b10;
                return;
            }
            throw new NullPointerException("spanId is marked non-null but is null");
        }
        throw new NullPointerException("traceId is marked non-null but is null");
    }

    public static SerializableSpanContextBuilder builder() {
        return new SerializableSpanContextBuilder();
    }

    @Override // io.opentelemetry.api.trace.SpanContext
    public String getSpanId() {
        return this.mSpanId;
    }

    @Override // io.opentelemetry.api.trace.SpanContext
    public TraceFlags getTraceFlags() {
        return TraceFlags.fromByte(this.mTraceFlags);
    }

    @Override // io.opentelemetry.api.trace.SpanContext
    public String getTraceId() {
        return this.mTraceId;
    }

    @Override // io.opentelemetry.api.trace.SpanContext
    public TraceState getTraceState() {
        return TraceState.getDefault();
    }

    @Override // io.opentelemetry.api.trace.SpanContext
    public boolean isRemote() {
        return false;
    }
}
