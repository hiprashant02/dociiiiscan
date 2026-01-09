package com.nimbusds.jose.util;

import com.inmobi.commons.core.configs.AdConfig;
import java.util.Arrays;
/* loaded from: classes2.dex */
final class Base64Codec {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    Base64Codec() {
    }

    private static int checkedCast(long j10) {
        int i10 = (int) j10;
        if (i10 == j10) {
            return i10;
        }
        throw new IllegalArgumentException(j10 + " cannot be cast to int without changing its value.");
    }

    static int computeEncodedLength(int i10, boolean z10) {
        if (i10 == 0) {
            return 0;
        }
        if (z10) {
            int i11 = (i10 / 3) << 2;
            int i12 = i10 % 3;
            if (i12 != 0) {
                return i11 + i12 + 1;
            }
            return i11;
        }
        return (((i10 - 1) / 3) + 1) << 2;
    }

    public static byte[] decode(String str) {
        if (str != null && !str.isEmpty()) {
            byte[] bytes = str.getBytes(StandardCharset.UTF_8);
            int length = bytes.length;
            byte[] bArr = new byte[checkedCast((length * 6) >> 3)];
            int i10 = 0;
            int i11 = 0;
            while (i10 < bytes.length) {
                int i12 = 0;
                int i13 = 0;
                while (i12 < 4 && i10 < length) {
                    int i14 = i10 + 1;
                    int decodeDigit = decodeDigit(bytes[i10]);
                    if (decodeDigit >= 0) {
                        i13 |= decodeDigit << (18 - (i12 * 6));
                        i12++;
                    }
                    i10 = i14;
                }
                if (i12 >= 2) {
                    int i15 = i11 + 1;
                    bArr[i11] = (byte) (i13 >> 16);
                    if (i12 >= 3) {
                        i11 = i15 + 1;
                        bArr[i15] = (byte) (i13 >> 8);
                        if (i12 >= 4) {
                            bArr[i11] = (byte) i13;
                            i11++;
                        }
                    } else {
                        i11 = i15;
                    }
                }
            }
            return Arrays.copyOf(bArr, i11);
        }
        return new byte[0];
    }

    static int decodeDigit(byte b10) {
        int tpGT = tpGT(b10, 64) & tpLT(b10, 91);
        int tpGT2 = tpGT(b10, 96) & tpLT(b10, 123);
        int tpGT3 = tpGT(b10, 47) & tpLT(b10, 58);
        int tpEq = tpEq(b10, 45) | tpEq(b10, 43);
        int tpEq2 = tpEq(b10, 47) | tpEq(b10, 95);
        return tpSelect(tpGT3, (b10 - 48) + 52, 0) | tpSelect(tpGT, (b10 - 65) + 0, 0) | tpSelect(tpGT2, (b10 - 97) + 26, 0) | tpSelect(tpEq, 62, 0) | tpSelect(tpEq2, 63, 0) | tpSelect(tpGT | tpGT2 | tpGT3 | tpEq | tpEq2, 0, -1);
    }

    static byte encodeDigitBase64(int i10) {
        int tpLT = tpLT(i10, 26);
        int tpGT = tpGT(i10, 25) & tpLT(i10, 52);
        int tpGT2 = tpGT(i10, 51) & tpLT(i10, 62);
        int tpEq = tpEq(i10, 62);
        int tpEq2 = tpEq(i10, 63);
        return (byte) (tpSelect(tpGT2, (i10 - 52) + 48, 0) | tpSelect(tpLT, i10 + 0 + 65, 0) | tpSelect(tpGT, (i10 - 26) + 97, 0) | tpSelect(tpEq, 43, 0) | tpSelect(tpEq2, 47, 0));
    }

    static byte encodeDigitBase64URL(int i10) {
        int tpLT = tpLT(i10, 26);
        int tpGT = tpGT(i10, 25) & tpLT(i10, 52);
        int tpGT2 = tpGT(i10, 51) & tpLT(i10, 62);
        int tpEq = tpEq(i10, 62);
        int tpEq2 = tpEq(i10, 63);
        return (byte) (tpSelect(tpGT2, (i10 - 52) + 48, 0) | tpSelect(tpLT, i10 + 0 + 65, 0) | tpSelect(tpGT, (i10 - 26) + 97, 0) | tpSelect(tpEq, 45, 0) | tpSelect(tpEq2, 95, 0));
    }

    public static String encodeToString(byte[] bArr, boolean z10) {
        int i10;
        byte b10;
        int i11 = 0;
        if (bArr != null) {
            i10 = bArr.length;
        } else {
            i10 = 0;
        }
        if (i10 == 0) {
            return "";
        }
        int i12 = (i10 / 3) * 3;
        int computeEncodedLength = computeEncodedLength(i10, z10);
        byte[] bArr2 = new byte[computeEncodedLength];
        int i13 = 0;
        int i14 = 0;
        while (i13 < i12) {
            int i15 = i13 + 1;
            int i16 = i15 + 1;
            int i17 = ((bArr[i13] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((bArr[i15] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
            int i18 = i16 + 1;
            int i19 = i17 | (bArr[i16] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            if (z10) {
                int i20 = i14 + 1;
                bArr2[i14] = encodeDigitBase64URL((i19 >>> 18) & 63);
                int i21 = i20 + 1;
                bArr2[i20] = encodeDigitBase64URL((i19 >>> 12) & 63);
                int i22 = i21 + 1;
                bArr2[i21] = encodeDigitBase64URL((i19 >>> 6) & 63);
                i14 = i22 + 1;
                bArr2[i22] = encodeDigitBase64URL(i19 & 63);
            } else {
                int i23 = i14 + 1;
                bArr2[i14] = encodeDigitBase64((i19 >>> 18) & 63);
                int i24 = i23 + 1;
                bArr2[i23] = encodeDigitBase64((i19 >>> 12) & 63);
                int i25 = i24 + 1;
                bArr2[i24] = encodeDigitBase64((i19 >>> 6) & 63);
                i14 = i25 + 1;
                bArr2[i25] = encodeDigitBase64(i19 & 63);
            }
            i13 = i18;
        }
        int i26 = i10 - i12;
        if (i26 > 0) {
            int i27 = (bArr[i12] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 10;
            if (i26 == 2) {
                i11 = (bArr[i10 - 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 2;
            }
            int i28 = i27 | i11;
            if (z10) {
                if (i26 == 2) {
                    bArr2[computeEncodedLength - 3] = encodeDigitBase64URL(i28 >> 12);
                    bArr2[computeEncodedLength - 2] = encodeDigitBase64URL((i28 >>> 6) & 63);
                    bArr2[computeEncodedLength - 1] = encodeDigitBase64URL(i28 & 63);
                } else {
                    bArr2[computeEncodedLength - 2] = encodeDigitBase64URL(i28 >> 12);
                    bArr2[computeEncodedLength - 1] = encodeDigitBase64URL((i28 >>> 6) & 63);
                }
            } else {
                bArr2[computeEncodedLength - 4] = encodeDigitBase64(i28 >> 12);
                bArr2[computeEncodedLength - 3] = encodeDigitBase64((i28 >>> 6) & 63);
                int i29 = computeEncodedLength - 2;
                if (i26 == 2) {
                    b10 = encodeDigitBase64(i28 & 63);
                } else {
                    b10 = 61;
                }
                bArr2[i29] = b10;
                bArr2[computeEncodedLength - 1] = 61;
            }
        }
        return new String(bArr2, StandardCharset.UTF_8);
    }

    static int tpEq(int i10, int i11) {
        int i12 = i10 ^ i11;
        return ((~i12) & (i12 - 1)) >>> 63;
    }

    static int tpGT(int i10, int i11) {
        return (int) ((i11 - i10) >>> 63);
    }

    static int tpLT(int i10, int i11) {
        return (int) ((i10 - i11) >>> 63);
    }

    static int tpSelect(int i10, int i11, int i12) {
        return ((i10 - 1) & (i12 ^ i11)) ^ i11;
    }
}
