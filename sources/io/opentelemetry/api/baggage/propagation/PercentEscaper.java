package io.opentelemetry.api.baggage.propagation;

import io.opentelemetry.api.internal.TemporaryBuffers;
/* loaded from: classes5.dex */
final class PercentEscaper {
    private static final int DEST_PAD = 32;
    private static final char[] UPPER_HEX_DIGITS = "0123456789ABCDEF".toCharArray();
    private static final String SAFE_CHARS = "-._~!$'()*&@:abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final boolean[] safeOctets = createSafeOctets(SAFE_CHARS);

    PercentEscaper() {
    }

    private static int codePointAt(CharSequence charSequence, int i10, int i11) {
        if (i10 < i11) {
            int i12 = i10 + 1;
            char charAt = charSequence.charAt(i10);
            if (charAt >= 55296 && charAt <= 57343) {
                if (charAt <= 56319) {
                    if (i12 == i11) {
                        return -charAt;
                    }
                    char charAt2 = charSequence.charAt(i12);
                    if (Character.isLowSurrogate(charAt2)) {
                        return Character.toCodePoint(charAt, charAt2);
                    }
                    throw new IllegalArgumentException("Expected low surrogate but got char '" + charAt2 + "' with value " + ((int) charAt2) + " at index " + i12 + " in '" + ((Object) charSequence) + "'");
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Unexpected low surrogate character '");
                sb2.append(charAt);
                sb2.append("' with value ");
                sb2.append((int) charAt);
                sb2.append(" at index ");
                sb2.append(i12 - 1);
                sb2.append(" in '");
                sb2.append((Object) charSequence);
                sb2.append("'");
                throw new IllegalArgumentException(sb2.toString());
            }
            return charAt;
        }
        throw new IndexOutOfBoundsException("Index exceeds specified range");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static PercentEscaper create() {
        return new PercentEscaper();
    }

    private static boolean[] createSafeOctets(String str) {
        char[] charArray = str.toCharArray();
        int i10 = -1;
        for (char c10 : charArray) {
            i10 = Math.max((int) c10, i10);
        }
        boolean[] zArr = new boolean[i10 + 1];
        for (char c11 : charArray) {
            zArr[c11] = true;
        }
        return zArr;
    }

    private static String escapeSlow(String str, int i10) {
        int i11;
        int length = str.length();
        char[] chars = TemporaryBuffers.chars(1024);
        int i12 = 0;
        int i13 = 0;
        while (i10 < length) {
            int codePointAt = codePointAt(str, i10, length);
            if (codePointAt >= 0) {
                char[] escape = escape(codePointAt);
                if (Character.isSupplementaryCodePoint(codePointAt)) {
                    i11 = 2;
                } else {
                    i11 = 1;
                }
                int i14 = i11 + i10;
                if (escape != null) {
                    int i15 = i10 - i12;
                    int i16 = i13 + i15;
                    int length2 = escape.length + i16;
                    if (chars.length < length2) {
                        chars = growBuffer(chars, i13, length2 + (length - i10) + 32);
                    }
                    if (i15 > 0) {
                        str.getChars(i12, i10, chars, i13);
                        i13 = i16;
                    }
                    if (escape.length > 0) {
                        System.arraycopy(escape, 0, chars, i13, escape.length);
                        i13 += escape.length;
                    }
                    i12 = i14;
                }
                i10 = nextEscapeIndex(str, i14, length);
            } else {
                throw new IllegalArgumentException("Trailing high surrogate at end of input");
            }
        }
        int i17 = length - i12;
        if (i17 > 0) {
            int i18 = i17 + i13;
            if (chars.length < i18) {
                chars = growBuffer(chars, i13, i18);
            }
            str.getChars(i12, length, chars, i13);
            i13 = i18;
        }
        return new String(chars, 0, i13);
    }

    private static char[] growBuffer(char[] cArr, int i10, int i11) {
        if (i11 >= 0) {
            char[] cArr2 = new char[i11];
            if (i10 > 0) {
                System.arraycopy(cArr, 0, cArr2, 0, i10);
            }
            return cArr2;
        }
        throw new AssertionError("Cannot increase internal buffer any further");
    }

    private static int nextEscapeIndex(CharSequence charSequence, int i10, int i11) {
        while (i10 < i11) {
            char charAt = charSequence.charAt(i10);
            boolean[] zArr = safeOctets;
            if (charAt >= zArr.length || !zArr[charAt]) {
                break;
            }
            i10++;
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String escape(String str) {
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char charAt = str.charAt(i10);
            boolean[] zArr = safeOctets;
            if (charAt >= zArr.length || !zArr[charAt]) {
                return escapeSlow(str, i10);
            }
        }
        return str;
    }

    private static char[] escape(int i10) {
        boolean[] zArr = safeOctets;
        if (i10 >= zArr.length || !zArr[i10]) {
            if (i10 <= 127) {
                char[] cArr = UPPER_HEX_DIGITS;
                return new char[]{'%', cArr[i10 >>> 4], cArr[i10 & 15]};
            } else if (i10 <= 2047) {
                char[] cArr2 = UPPER_HEX_DIGITS;
                char[] cArr3 = {'%', cArr2[(r13 >>> 4) | 12], cArr2[r13 & 15], '%', cArr2[(r13 & 3) | 8], cArr2[i10 & 15]};
                int i11 = i10 >>> 4;
                int i12 = i11 >>> 2;
                return cArr3;
            } else if (i10 <= 65535) {
                char[] cArr4 = UPPER_HEX_DIGITS;
                char[] cArr5 = {'%', 'E', cArr4[r13 >>> 2], '%', cArr4[(r13 & 3) | 8], cArr4[r13 & 15], '%', cArr4[(r13 & 3) | 8], cArr4[i10 & 15]};
                int i13 = i10 >>> 4;
                int i14 = i13 >>> 2;
                int i15 = i14 >>> 4;
                return cArr5;
            } else if (i10 <= 1114111) {
                char[] cArr6 = UPPER_HEX_DIGITS;
                char[] cArr7 = {'%', 'F', cArr6[(r13 >>> 2) & 7], '%', cArr6[(r13 & 3) | 8], cArr6[r13 & 15], '%', cArr6[(r13 & 3) | 8], cArr6[r13 & 15], '%', cArr6[(r13 & 3) | 8], cArr6[i10 & 15]};
                int i16 = i10 >>> 4;
                int i17 = i16 >>> 2;
                int i18 = i17 >>> 4;
                int i19 = i18 >>> 2;
                int i20 = i19 >>> 4;
                return cArr7;
            } else {
                throw new IllegalArgumentException("Invalid unicode character value " + i10);
            }
        }
        return null;
    }
}
