package io.opentelemetry.api.trace;

import javax.annotation.concurrent.Immutable;
@Immutable
/* loaded from: classes5.dex */
public interface TraceFlags {
    static TraceFlags fromByte(byte b10) {
        return ImmutableTraceFlags.fromByte(b10);
    }

    static TraceFlags fromHex(CharSequence charSequence, int i10) {
        return ImmutableTraceFlags.fromHex(charSequence, i10);
    }

    static TraceFlags getDefault() {
        return ImmutableTraceFlags.DEFAULT;
    }

    static int getLength() {
        return 2;
    }

    static TraceFlags getSampled() {
        return ImmutableTraceFlags.SAMPLED;
    }

    byte asByte();

    String asHex();

    boolean isSampled();
}
