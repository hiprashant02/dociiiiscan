package io.opentelemetry.api.trace;

import com.inmobi.commons.core.configs.AdConfig;
import io.opentelemetry.api.internal.OtelEncodingUtils;
import java.util.Objects;
import javax.annotation.concurrent.Immutable;
@Immutable
/* loaded from: classes5.dex */
final class ImmutableTraceFlags implements TraceFlags {
    static final int HEX_LENGTH = 2;
    private static final byte SAMPLED_BIT = 1;
    private final byte byteRep;
    private final String hexRep;
    private static final ImmutableTraceFlags[] INSTANCES = buildInstances();
    static final ImmutableTraceFlags DEFAULT = fromByte((byte) 0);
    static final ImmutableTraceFlags SAMPLED = fromByte((byte) 1);

    private ImmutableTraceFlags(byte b10) {
        char[] cArr = new char[2];
        OtelEncodingUtils.byteToBase16(b10, cArr, 0);
        this.hexRep = new String(cArr);
        this.byteRep = b10;
    }

    private static ImmutableTraceFlags[] buildInstances() {
        ImmutableTraceFlags[] immutableTraceFlagsArr = new ImmutableTraceFlags[256];
        for (int i10 = 0; i10 < 256; i10++) {
            immutableTraceFlagsArr[i10] = new ImmutableTraceFlags((byte) i10);
        }
        return immutableTraceFlagsArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ImmutableTraceFlags fromByte(byte b10) {
        return INSTANCES[b10 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ImmutableTraceFlags fromHex(CharSequence charSequence, int i10) {
        Objects.requireNonNull(charSequence, "src");
        return fromByte(OtelEncodingUtils.byteFromBase16(charSequence.charAt(i10), charSequence.charAt(i10 + 1)));
    }

    @Override // io.opentelemetry.api.trace.TraceFlags
    public byte asByte() {
        return this.byteRep;
    }

    @Override // io.opentelemetry.api.trace.TraceFlags
    public String asHex() {
        return this.hexRep;
    }

    @Override // io.opentelemetry.api.trace.TraceFlags
    public boolean isSampled() {
        if ((this.byteRep & 1) != 0) {
            return true;
        }
        return false;
    }

    public String toString() {
        return asHex();
    }
}
