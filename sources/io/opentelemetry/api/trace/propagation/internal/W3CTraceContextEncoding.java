package io.opentelemetry.api.trace.propagation.internal;

import io.opentelemetry.api.internal.Utils;
import io.opentelemetry.api.trace.TraceState;
import io.opentelemetry.api.trace.TraceStateBuilder;
import java.util.regex.Pattern;
import javax.annotation.concurrent.Immutable;
@Immutable
/* loaded from: classes5.dex */
public final class W3CTraceContextEncoding {
    private static final char TRACESTATE_ENTRY_DELIMITER = ',';
    private static final Pattern TRACESTATE_ENTRY_DELIMITER_SPLIT_PATTERN = Pattern.compile("[ \t]*,[ \t]*");
    private static final char TRACESTATE_KEY_VALUE_DELIMITER = '=';
    private static final int TRACESTATE_MAX_MEMBERS = 32;
    private static final int TRACESTATE_MAX_SIZE = 512;

    private W3CTraceContextEncoding() {
    }

    public static TraceState decodeTraceState(String str) {
        boolean z10;
        boolean z11;
        TraceStateBuilder builder = TraceState.builder();
        String[] split = TRACESTATE_ENTRY_DELIMITER_SPLIT_PATTERN.split(str);
        if (split.length <= 32) {
            z10 = true;
        } else {
            z10 = false;
        }
        Utils.checkArgument(z10, "TraceState has too many elements.");
        for (int length = split.length - 1; length >= 0; length--) {
            String str2 = split[length];
            int indexOf = str2.indexOf(61);
            if (indexOf != -1) {
                z11 = true;
            } else {
                z11 = false;
            }
            Utils.checkArgument(z11, "Invalid TraceState list-member format.");
            builder.put(str2.substring(0, indexOf), str2.substring(indexOf + 1));
        }
        TraceState build = builder.build();
        if (build.size() != split.length) {
            return TraceState.getDefault();
        }
        return build;
    }

    public static String encodeTraceState(TraceState traceState) {
        if (traceState.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(512);
        traceState.forEach(new a(sb2));
        return sb2.toString();
    }

    public static /* synthetic */ void lambda$encodeTraceState$0(StringBuilder sb2, String str, String str2) {
        if (sb2.length() != 0) {
            sb2.append(TRACESTATE_ENTRY_DELIMITER);
        }
        sb2.append(str);
        sb2.append('=');
        sb2.append(str2);
    }
}
