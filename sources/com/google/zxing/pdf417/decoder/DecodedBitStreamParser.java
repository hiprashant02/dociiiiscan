package com.google.zxing.pdf417.decoder;

import com.google.zxing.FormatException;
import java.math.BigInteger;
import java.util.Arrays;
/* loaded from: classes2.dex */
final class DecodedBitStreamParser {

    /* renamed from: a  reason: collision with root package name */
    private static final char[] f20471a = ";<>@[\\]_`~!\r\t,:\n-.$/\"|*()?{}'".toCharArray();

    /* renamed from: b  reason: collision with root package name */
    private static final char[] f20472b = "0123456789&\r\t,:#-.$/+%*=^".toCharArray();

    /* renamed from: c  reason: collision with root package name */
    private static final BigInteger[] f20473c;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public enum Mode {
        ALPHA,
        LOWER,
        MIXED,
        PUNCT,
        ALPHA_SHIFT,
        PUNCT_SHIFT
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f20474a;

        static {
            int[] iArr = new int[Mode.values().length];
            f20474a = iArr;
            try {
                iArr[Mode.ALPHA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20474a[Mode.LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20474a[Mode.MIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20474a[Mode.PUNCT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f20474a[Mode.ALPHA_SHIFT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f20474a[Mode.PUNCT_SHIFT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    static {
        BigInteger[] bigIntegerArr = new BigInteger[16];
        f20473c = bigIntegerArr;
        bigIntegerArr[0] = BigInteger.ONE;
        BigInteger valueOf = BigInteger.valueOf(900L);
        bigIntegerArr[1] = valueOf;
        int i10 = 2;
        while (true) {
            BigInteger[] bigIntegerArr2 = f20473c;
            if (i10 < bigIntegerArr2.length) {
                bigIntegerArr2[i10] = bigIntegerArr2[i10 - 1].multiply(valueOf);
                i10++;
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0045 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0021 A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int a(int r16, int[] r17, java.nio.charset.Charset r18, int r19, java.lang.StringBuilder r20) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DecodedBitStreamParser.a(int, int[], java.nio.charset.Charset, int, java.lang.StringBuilder):int");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static he.d b(int[] r6, java.lang.String r7) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r6.length
            r2 = 1
            int r1 = r1 << r2
            r0.<init>(r1)
            java.nio.charset.Charset r1 = java.nio.charset.StandardCharsets.ISO_8859_1
            r2 = r6[r2]
            re.c r3 = new re.c
            r3.<init>()
            r4 = 2
        L12:
            r5 = 0
            r5 = r6[r5]
            if (r4 >= r5) goto L6d
            r5 = 913(0x391, float:1.28E-42)
            if (r2 == r5) goto L58
            switch(r2) {
                case 900: goto L53;
                case 901: goto L4e;
                case 902: goto L49;
                default: goto L1e;
            }
        L1e:
            switch(r2) {
                case 922: goto L44;
                case 923: goto L44;
                case 924: goto L4e;
                case 925: goto L41;
                case 926: goto L3e;
                case 927: goto L2d;
                case 928: goto L28;
                default: goto L21;
            }
        L21:
            int r4 = r4 + (-1)
            int r2 = g(r6, r4, r0)
            goto L60
        L28:
            int r2 = d(r6, r4, r3)
            goto L60
        L2d:
            int r2 = r4 + 1
            r1 = r6[r4]
            com.google.zxing.common.CharacterSetECI r1 = com.google.zxing.common.CharacterSetECI.getCharacterSetECIByValue(r1)
            java.lang.String r1 = r1.name()
            java.nio.charset.Charset r1 = java.nio.charset.Charset.forName(r1)
            goto L60
        L3e:
            int r2 = r4 + 2
            goto L60
        L41:
            int r2 = r4 + 1
            goto L60
        L44:
            com.google.zxing.FormatException r6 = com.google.zxing.FormatException.a()
            throw r6
        L49:
            int r2 = f(r6, r4, r0)
            goto L60
        L4e:
            int r2 = a(r2, r6, r1, r4, r0)
            goto L60
        L53:
            int r2 = g(r6, r4, r0)
            goto L60
        L58:
            int r2 = r4 + 1
            r4 = r6[r4]
            char r4 = (char) r4
            r0.append(r4)
        L60:
            int r4 = r6.length
            if (r2 >= r4) goto L68
            int r4 = r2 + 1
            r2 = r6[r2]
            goto L12
        L68:
            com.google.zxing.FormatException r6 = com.google.zxing.FormatException.a()
            throw r6
        L6d:
            int r6 = r0.length()
            if (r6 == 0) goto L81
            he.d r6 = new he.d
            java.lang.String r0 = r0.toString()
            r1 = 0
            r6.<init>(r1, r0, r1, r7)
            r6.m(r3)
            return r6
        L81:
            com.google.zxing.FormatException r6 = com.google.zxing.FormatException.a()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.DecodedBitStreamParser.b(int[], java.lang.String):he.d");
    }

    private static String c(int[] iArr, int i10) {
        BigInteger bigInteger = BigInteger.ZERO;
        for (int i11 = 0; i11 < i10; i11++) {
            bigInteger = bigInteger.add(f20473c[(i10 - i11) - 1].multiply(BigInteger.valueOf(iArr[i11])));
        }
        String bigInteger2 = bigInteger.toString();
        if (bigInteger2.charAt(0) == '1') {
            return bigInteger2.substring(1);
        }
        throw FormatException.a();
    }

    static int d(int[] iArr, int i10, re.c cVar) {
        int i11;
        if (i10 + 2 <= iArr[0]) {
            int[] iArr2 = new int[2];
            int i12 = 0;
            while (i12 < 2) {
                iArr2[i12] = iArr[i10];
                i12++;
                i10++;
            }
            cVar.j(Integer.parseInt(c(iArr2, 2)));
            StringBuilder sb2 = new StringBuilder();
            int g10 = g(iArr, i10, sb2);
            cVar.d(sb2.toString());
            if (iArr[g10] == 923) {
                i11 = g10 + 1;
            } else {
                i11 = -1;
            }
            while (g10 < iArr[0]) {
                int i13 = iArr[g10];
                if (i13 != 922) {
                    if (i13 == 923) {
                        int i14 = g10 + 1;
                        switch (iArr[i14]) {
                            case 0:
                                StringBuilder sb3 = new StringBuilder();
                                g10 = g(iArr, i14 + 1, sb3);
                                cVar.e(sb3.toString());
                                continue;
                            case 1:
                                StringBuilder sb4 = new StringBuilder();
                                g10 = f(iArr, i14 + 1, sb4);
                                cVar.i(Integer.parseInt(sb4.toString()));
                                continue;
                            case 2:
                                StringBuilder sb5 = new StringBuilder();
                                g10 = f(iArr, i14 + 1, sb5);
                                cVar.l(Long.parseLong(sb5.toString()));
                                continue;
                            case 3:
                                StringBuilder sb6 = new StringBuilder();
                                g10 = g(iArr, i14 + 1, sb6);
                                cVar.k(sb6.toString());
                                continue;
                            case 4:
                                StringBuilder sb7 = new StringBuilder();
                                g10 = g(iArr, i14 + 1, sb7);
                                cVar.b(sb7.toString());
                                continue;
                            case 5:
                                StringBuilder sb8 = new StringBuilder();
                                g10 = f(iArr, i14 + 1, sb8);
                                cVar.f(Long.parseLong(sb8.toString()));
                                continue;
                            case 6:
                                StringBuilder sb9 = new StringBuilder();
                                g10 = f(iArr, i14 + 1, sb9);
                                cVar.c(Integer.parseInt(sb9.toString()));
                                continue;
                            default:
                                throw FormatException.a();
                        }
                    } else {
                        throw FormatException.a();
                    }
                } else {
                    g10++;
                    cVar.g(true);
                }
            }
            if (i11 != -1) {
                int i15 = g10 - i11;
                if (cVar.a()) {
                    i15--;
                }
                cVar.h(Arrays.copyOfRange(iArr, i11, i15 + i11));
            }
            return g10;
        }
        throw FormatException.a();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static void e(int[] iArr, int[] iArr2, int i10, StringBuilder sb2) {
        Mode mode;
        int i11;
        Mode mode2 = Mode.ALPHA;
        Mode mode3 = mode2;
        for (int i12 = 0; i12 < i10; i12++) {
            int i13 = iArr[i12];
            char c10 = ' ';
            switch (a.f20474a[mode2.ordinal()]) {
                case 1:
                    if (i13 < 26) {
                        i11 = i13 + 65;
                        c10 = (char) i11;
                        break;
                    } else {
                        if (i13 != 900) {
                            if (i13 != 913) {
                                switch (i13) {
                                    case 27:
                                        mode2 = Mode.LOWER;
                                        break;
                                    case 28:
                                        mode2 = Mode.MIXED;
                                        break;
                                    case 29:
                                        mode = Mode.PUNCT_SHIFT;
                                        c10 = 0;
                                        Mode mode4 = mode;
                                        mode3 = mode2;
                                        mode2 = mode4;
                                        break;
                                }
                            } else {
                                sb2.append((char) iArr2[i12]);
                            }
                        } else {
                            mode2 = Mode.ALPHA;
                        }
                        c10 = 0;
                        break;
                    }
                case 2:
                    if (i13 < 26) {
                        i11 = i13 + 97;
                        c10 = (char) i11;
                        break;
                    } else {
                        if (i13 != 900) {
                            if (i13 != 913) {
                                switch (i13) {
                                    case 27:
                                        mode = Mode.ALPHA_SHIFT;
                                        c10 = 0;
                                        Mode mode42 = mode;
                                        mode3 = mode2;
                                        mode2 = mode42;
                                        break;
                                    case 28:
                                        mode2 = Mode.MIXED;
                                        break;
                                    case 29:
                                        mode = Mode.PUNCT_SHIFT;
                                        c10 = 0;
                                        Mode mode422 = mode;
                                        mode3 = mode2;
                                        mode2 = mode422;
                                        break;
                                }
                            } else {
                                sb2.append((char) iArr2[i12]);
                            }
                        } else {
                            mode2 = Mode.ALPHA;
                        }
                        c10 = 0;
                        break;
                    }
                case 3:
                    if (i13 < 25) {
                        c10 = f20472b[i13];
                        break;
                    } else {
                        if (i13 != 900) {
                            if (i13 != 913) {
                                switch (i13) {
                                    case 25:
                                        mode2 = Mode.PUNCT;
                                        break;
                                    case 27:
                                        mode2 = Mode.LOWER;
                                        break;
                                    case 28:
                                        mode2 = Mode.ALPHA;
                                        break;
                                    case 29:
                                        mode = Mode.PUNCT_SHIFT;
                                        c10 = 0;
                                        Mode mode4222 = mode;
                                        mode3 = mode2;
                                        mode2 = mode4222;
                                        break;
                                }
                            } else {
                                sb2.append((char) iArr2[i12]);
                            }
                        } else {
                            mode2 = Mode.ALPHA;
                        }
                        c10 = 0;
                        break;
                    }
                case 4:
                    if (i13 < 29) {
                        c10 = f20471a[i13];
                        break;
                    } else {
                        if (i13 != 29) {
                            if (i13 != 900) {
                                if (i13 == 913) {
                                    sb2.append((char) iArr2[i12]);
                                }
                            } else {
                                mode2 = Mode.ALPHA;
                            }
                        } else {
                            mode2 = Mode.ALPHA;
                        }
                        c10 = 0;
                        break;
                    }
                case 5:
                    if (i13 < 26) {
                        c10 = (char) (i13 + 65);
                    } else if (i13 != 26) {
                        if (i13 != 900) {
                            mode2 = mode3;
                        } else {
                            mode2 = Mode.ALPHA;
                        }
                        c10 = 0;
                        break;
                    }
                    mode2 = mode3;
                    break;
                case 6:
                    if (i13 < 29) {
                        c10 = f20471a[i13];
                    } else {
                        if (i13 != 29) {
                            if (i13 != 900) {
                                if (i13 == 913) {
                                    sb2.append((char) iArr2[i12]);
                                }
                                c10 = 0;
                            } else {
                                mode2 = Mode.ALPHA;
                            }
                        } else {
                            mode2 = Mode.ALPHA;
                        }
                        c10 = 0;
                        break;
                    }
                    mode2 = mode3;
                    break;
                default:
                    c10 = 0;
                    break;
            }
            if (c10 != 0) {
                sb2.append(c10);
            }
        }
    }

    private static int f(int[] iArr, int i10, StringBuilder sb2) {
        int[] iArr2 = new int[15];
        boolean z10 = false;
        int i11 = 0;
        while (true) {
            int i12 = iArr[0];
            if (i10 < i12 && !z10) {
                int i13 = i10 + 1;
                int i14 = iArr[i10];
                if (i13 == i12) {
                    z10 = true;
                }
                if (i14 < 900) {
                    iArr2[i11] = i14;
                    i11++;
                } else {
                    if (i14 != 900 && i14 != 901 && i14 != 928) {
                        switch (i14) {
                        }
                    }
                    i13--;
                    z10 = true;
                }
                if ((i11 % 15 == 0 || i14 == 902 || z10) && i11 > 0) {
                    sb2.append(c(iArr2, i11));
                    i11 = 0;
                }
                i10 = i13;
            }
        }
        return i10;
    }

    private static int g(int[] iArr, int i10, StringBuilder sb2) {
        int i11 = iArr[0];
        int[] iArr2 = new int[(i11 - i10) << 1];
        int[] iArr3 = new int[(i11 - i10) << 1];
        boolean z10 = false;
        int i12 = 0;
        while (i10 < iArr[0] && !z10) {
            int i13 = i10 + 1;
            int i14 = iArr[i10];
            if (i14 < 900) {
                iArr2[i12] = i14 / 30;
                iArr2[i12 + 1] = i14 % 30;
                i12 += 2;
            } else if (i14 != 913) {
                if (i14 != 928) {
                    switch (i14) {
                        case 900:
                            iArr2[i12] = 900;
                            i12++;
                            break;
                        case 901:
                        case 902:
                            break;
                        default:
                            switch (i14) {
                            }
                    }
                }
                i10 = i13 - 1;
                z10 = true;
            } else {
                iArr2[i12] = 913;
                i10 = i13 + 1;
                iArr3[i12] = iArr[i13];
                i12++;
            }
            i10 = i13;
        }
        e(iArr2, iArr3, i12, sb2);
        return i10;
    }
}
