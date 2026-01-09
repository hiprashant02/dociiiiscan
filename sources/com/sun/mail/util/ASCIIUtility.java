package com.sun.mail.util;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
/* loaded from: classes3.dex */
public class ASCIIUtility {
    private ASCIIUtility() {
    }

    public static byte[] getBytes(String str) {
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            bArr[i10] = (byte) charArray[i10];
        }
        return bArr;
    }

    public static int parseInt(byte[] bArr, int i10, int i11, int i12) {
        int i13;
        int i14;
        boolean z10;
        if (bArr != null) {
            if (i11 > i10) {
                int i15 = 0;
                if (bArr[i10] == 45) {
                    i14 = i10 + 1;
                    i13 = Integer.MIN_VALUE;
                    z10 = true;
                } else {
                    i13 = -2147483647;
                    i14 = i10;
                    z10 = false;
                }
                int i16 = i13 / i12;
                if (i14 < i11) {
                    int i17 = i14 + 1;
                    int digit = Character.digit((char) bArr[i14], i12);
                    if (digit < 0) {
                        throw new NumberFormatException("illegal number: " + toString(bArr, i10, i11));
                    }
                    i15 = -digit;
                    i14 = i17;
                }
                while (i14 < i11) {
                    int i18 = i14 + 1;
                    int digit2 = Character.digit((char) bArr[i14], i12);
                    if (digit2 < 0) {
                        throw new NumberFormatException("illegal number");
                    }
                    if (i15 < i16) {
                        throw new NumberFormatException("illegal number");
                    }
                    int i19 = i15 * i12;
                    if (i19 < i13 + digit2) {
                        throw new NumberFormatException("illegal number");
                    }
                    i15 = i19 - digit2;
                    i14 = i18;
                }
                if (z10) {
                    if (i14 > i10 + 1) {
                        return i15;
                    }
                    throw new NumberFormatException("illegal number");
                }
                return -i15;
            }
            throw new NumberFormatException("illegal number");
        }
        throw new NumberFormatException("null");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0076 -> B:15:0x0033). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long parseLong(byte[] r18, int r19, int r20, int r21) {
        /*
            r0 = r19
            r1 = r20
            r2 = r21
            if (r18 == 0) goto L94
            java.lang.String r3 = "illegal number"
            if (r1 <= r0) goto L8e
            r4 = r18[r0]
            r5 = 45
            r6 = 1
            if (r4 != r5) goto L19
            int r4 = r0 + 1
            r7 = -9223372036854775808
            r5 = r6
            goto L21
        L19:
            r4 = 0
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5 = r4
            r4 = r0
        L21:
            long r9 = (long) r2
            long r11 = r7 / r9
            if (r4 >= r1) goto L4d
            int r13 = r4 + 1
            r4 = r18[r4]
            char r4 = (char) r4
            int r4 = java.lang.Character.digit(r4, r2)
            if (r4 < 0) goto L35
            int r4 = -r4
            long r14 = (long) r4
        L33:
            r4 = r13
            goto L4f
        L35:
            java.lang.NumberFormatException r2 = new java.lang.NumberFormatException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "illegal number: "
            r3.<init>(r4)
            java.lang.String r0 = toString(r18, r19, r20)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r2.<init>(r0)
            throw r2
        L4d:
            r14 = 0
        L4f:
            if (r4 < r1) goto L5f
            if (r5 == 0) goto L5d
            int r0 = r0 + r6
            if (r4 <= r0) goto L57
            return r14
        L57:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            r0.<init>(r3)
            throw r0
        L5d:
            long r0 = -r14
            return r0
        L5f:
            int r13 = r4 + 1
            r4 = r18[r4]
            char r4 = (char) r4
            int r4 = java.lang.Character.digit(r4, r2)
            if (r4 < 0) goto L88
            int r16 = (r14 > r11 ? 1 : (r14 == r11 ? 0 : -1))
            if (r16 < 0) goto L82
            long r14 = r14 * r9
            long r0 = (long) r4
            long r16 = r7 + r0
            int r4 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r4 < 0) goto L7c
            long r14 = r14 - r0
            r0 = r19
            r1 = r20
            goto L33
        L7c:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            r0.<init>(r3)
            throw r0
        L82:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            r0.<init>(r3)
            throw r0
        L88:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            r0.<init>(r3)
            throw r0
        L8e:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            r0.<init>(r3)
            throw r0
        L94:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.String r1 = "null"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sun.mail.util.ASCIIUtility.parseLong(byte[], int, int, int):long");
    }

    public static String toString(byte[] bArr, int i10, int i11) {
        int i12 = i11 - i10;
        char[] cArr = new char[i12];
        int i13 = 0;
        while (i13 < i12) {
            cArr[i13] = (char) (bArr[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            i13++;
            i10++;
        }
        return new String(cArr);
    }

    public static String toString(ByteArrayInputStream byteArrayInputStream) {
        int available = byteArrayInputStream.available();
        char[] cArr = new char[available];
        byte[] bArr = new byte[available];
        byteArrayInputStream.read(bArr, 0, available);
        for (int i10 = 0; i10 < available; i10++) {
            cArr[i10] = (char) (bArr[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        }
        return new String(cArr);
    }

    public static byte[] getBytes(InputStream inputStream) {
        if (inputStream instanceof ByteArrayInputStream) {
            int available = inputStream.available();
            byte[] bArr = new byte[available];
            inputStream.read(bArr, 0, available);
            return bArr;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr2 = new byte[1024];
        while (true) {
            int read = inputStream.read(bArr2, 0, 1024);
            if (read == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr2, 0, read);
        }
    }

    public static int parseInt(byte[] bArr, int i10, int i11) {
        return parseInt(bArr, i10, i11, 10);
    }

    public static long parseLong(byte[] bArr, int i10, int i11) {
        return parseLong(bArr, i10, i11, 10);
    }
}
