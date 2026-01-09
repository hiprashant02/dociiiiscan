package io.opentelemetry.api.trace;

import io.opentelemetry.api.internal.OtelEncodingUtils;
import io.opentelemetry.api.internal.TemporaryBuffers;
import io.opentelemetry.api.internal.ValidationUtil;
import javax.annotation.concurrent.Immutable;
@Immutable
/* loaded from: classes5.dex */
public final class SpanId {
    private static final int BYTES_LENGTH = 8;
    private static final int HEX_LENGTH = 16;
    private static final String INVALID = "0000000000000000";

    private SpanId() {
    }

    public static String fromBytes(byte[] bArr) {
        if (bArr != null && bArr.length >= 8) {
            char[] chars = TemporaryBuffers.chars(16);
            OtelEncodingUtils.bytesToBase16(bArr, chars, 8);
            return new String(chars, 0, 16);
        }
        ValidationUtil.log("spanIdBytes is null or too short");
        return INVALID;
    }

    public static String fromLong(long j10) {
        if (j10 == 0) {
            return getInvalid();
        }
        char[] chars = TemporaryBuffers.chars(16);
        OtelEncodingUtils.longToBase16String(j10, chars, 0);
        return new String(chars, 0, 16);
    }

    public static String getInvalid() {
        return INVALID;
    }

    public static int getLength() {
        return 16;
    }

    public static boolean isValid(CharSequence charSequence) {
        if (charSequence != null && charSequence.length() == 16 && !INVALID.contentEquals(charSequence) && OtelEncodingUtils.isValidBase16String(charSequence)) {
            return true;
        }
        return false;
    }
}
