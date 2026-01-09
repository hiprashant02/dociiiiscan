package io.opentelemetry.api.trace.propagation;

import io.opentelemetry.api.internal.OtelEncodingUtils;
import io.opentelemetry.api.internal.TemporaryBuffers;
import io.opentelemetry.api.trace.Span;
import io.opentelemetry.api.trace.SpanContext;
import io.opentelemetry.api.trace.SpanId;
import io.opentelemetry.api.trace.TraceFlags;
import io.opentelemetry.api.trace.TraceId;
import io.opentelemetry.api.trace.TraceState;
import io.opentelemetry.api.trace.propagation.internal.W3CTraceContextEncoding;
import io.opentelemetry.context.Context;
import io.opentelemetry.context.propagation.TextMapGetter;
import io.opentelemetry.context.propagation.TextMapPropagator;
import io.opentelemetry.context.propagation.TextMapSetter;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.logging.Logger;
import javax.annotation.concurrent.Immutable;
@Immutable
/* loaded from: classes5.dex */
public final class W3CTraceContextPropagator implements TextMapPropagator {
    private static final W3CTraceContextPropagator INSTANCE;
    private static final int SPAN_ID_HEX_SIZE;
    private static final int SPAN_ID_OFFSET;
    private static final char TRACEPARENT_DELIMITER = '-';
    private static final int TRACEPARENT_DELIMITER_SIZE = 1;
    private static final int TRACEPARENT_HEADER_SIZE;
    private static final int TRACE_ID_HEX_SIZE;
    private static final int TRACE_ID_OFFSET = 3;
    private static final int TRACE_OPTION_HEX_SIZE;
    private static final int TRACE_OPTION_OFFSET;
    private static final Set<String> VALID_VERSIONS;
    private static final String VERSION = "00";
    private static final String VERSION_00 = "00";
    private static final int VERSION_SIZE = 2;
    private static final Logger logger = Logger.getLogger(W3CTraceContextPropagator.class.getName());
    static final String TRACE_PARENT = "traceparent";
    static final String TRACE_STATE = "tracestate";
    private static final List<String> FIELDS = Collections.unmodifiableList(Arrays.asList(TRACE_PARENT, TRACE_STATE));

    static {
        int length = TraceId.getLength();
        TRACE_ID_HEX_SIZE = length;
        int length2 = SpanId.getLength();
        SPAN_ID_HEX_SIZE = length2;
        int length3 = TraceFlags.getLength();
        TRACE_OPTION_HEX_SIZE = length3;
        int i10 = length + 3 + 1;
        SPAN_ID_OFFSET = i10;
        int i11 = i10 + length2 + 1;
        TRACE_OPTION_OFFSET = i11;
        TRACEPARENT_HEADER_SIZE = i11 + length3;
        INSTANCE = new W3CTraceContextPropagator();
        VALID_VERSIONS = new HashSet();
        for (int i12 = 0; i12 < 255; i12++) {
            String hexString = Long.toHexString(i12);
            if (hexString.length() < 2) {
                hexString = '0' + hexString;
            }
            VALID_VERSIONS.add(hexString);
        }
    }

    private W3CTraceContextPropagator() {
    }

    private static SpanContext extractContextFromTraceParent(String str) {
        boolean z10;
        int length = str.length();
        int i10 = TRACEPARENT_HEADER_SIZE;
        if ((length == i10 || (str.length() > i10 && str.charAt(i10) == '-')) && str.charAt(2) == '-' && str.charAt(SPAN_ID_OFFSET - 1) == '-' && str.charAt(TRACE_OPTION_OFFSET - 1) == '-') {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            logger.fine("Unparseable traceparent header. Returning INVALID span context.");
            return SpanContext.getInvalid();
        }
        String substring = str.substring(0, 2);
        if (!VALID_VERSIONS.contains(substring)) {
            return SpanContext.getInvalid();
        }
        if (substring.equals("00") && str.length() > i10) {
            return SpanContext.getInvalid();
        }
        String substring2 = str.substring(3, TraceId.getLength() + 3);
        int i11 = SPAN_ID_OFFSET;
        String substring3 = str.substring(i11, SpanId.getLength() + i11);
        int i12 = TRACE_OPTION_OFFSET;
        char charAt = str.charAt(i12);
        char charAt2 = str.charAt(i12 + 1);
        if (OtelEncodingUtils.isValidBase16Character(charAt) && OtelEncodingUtils.isValidBase16Character(charAt2)) {
            return SpanContext.createFromRemoteParent(substring2, substring3, TraceFlags.fromByte(OtelEncodingUtils.byteFromBase16(charAt, charAt2)), TraceState.getDefault());
        }
        return SpanContext.getInvalid();
    }

    private static <C> SpanContext extractImpl(C c10, TextMapGetter<C> textMapGetter) {
        String str = textMapGetter.get(c10, TRACE_PARENT);
        if (str == null) {
            return SpanContext.getInvalid();
        }
        SpanContext extractContextFromTraceParent = extractContextFromTraceParent(str);
        if (!extractContextFromTraceParent.isValid()) {
            return extractContextFromTraceParent;
        }
        String str2 = textMapGetter.get(c10, TRACE_STATE);
        if (str2 != null && !str2.isEmpty()) {
            try {
                return SpanContext.createFromRemoteParent(extractContextFromTraceParent.getTraceId(), extractContextFromTraceParent.getSpanId(), extractContextFromTraceParent.getTraceFlags(), W3CTraceContextEncoding.decodeTraceState(str2));
            } catch (IllegalArgumentException unused) {
                logger.fine("Unparseable tracestate header. Returning span context without state.");
            }
        }
        return extractContextFromTraceParent;
    }

    public static W3CTraceContextPropagator getInstance() {
        return INSTANCE;
    }

    @Override // io.opentelemetry.context.propagation.TextMapPropagator
    public <C> Context extract(Context context, C c10, TextMapGetter<C> textMapGetter) {
        if (context == null) {
            return Context.root();
        }
        if (textMapGetter == null) {
            return context;
        }
        SpanContext extractImpl = extractImpl(c10, textMapGetter);
        if (!extractImpl.isValid()) {
            return context;
        }
        return context.with(Span.wrap(extractImpl));
    }

    @Override // io.opentelemetry.context.propagation.TextMapPropagator
    public Collection<String> fields() {
        return FIELDS;
    }

    @Override // io.opentelemetry.context.propagation.TextMapPropagator
    public <C> void inject(Context context, C c10, TextMapSetter<C> textMapSetter) {
        if (context != null && textMapSetter != null) {
            SpanContext spanContext = Span.fromContext(context).getSpanContext();
            if (!spanContext.isValid()) {
                return;
            }
            int i10 = TRACEPARENT_HEADER_SIZE;
            char[] chars = TemporaryBuffers.chars(i10);
            chars[0] = "00".charAt(0);
            chars[1] = "00".charAt(1);
            chars[2] = TRACEPARENT_DELIMITER;
            String traceId = spanContext.getTraceId();
            traceId.getChars(0, traceId.length(), chars, 3);
            int i11 = SPAN_ID_OFFSET;
            chars[i11 - 1] = TRACEPARENT_DELIMITER;
            String spanId = spanContext.getSpanId();
            spanId.getChars(0, spanId.length(), chars, i11);
            int i12 = TRACE_OPTION_OFFSET;
            chars[i12 - 1] = TRACEPARENT_DELIMITER;
            String asHex = spanContext.getTraceFlags().asHex();
            chars[i12] = asHex.charAt(0);
            chars[i12 + 1] = asHex.charAt(1);
            textMapSetter.set(c10, TRACE_PARENT, new String(chars, 0, i10));
            TraceState traceState = spanContext.getTraceState();
            if (traceState.isEmpty()) {
                return;
            }
            textMapSetter.set(c10, TRACE_STATE, W3CTraceContextEncoding.encodeTraceState(traceState));
        }
    }
}
