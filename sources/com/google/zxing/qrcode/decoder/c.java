package com.google.zxing.qrcode.decoder;

import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.common.CharacterSetECI;
import he.k;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
/* compiled from: DecodedBitStreamParser.java */
/* loaded from: classes2.dex */
final class c {

    /* renamed from: a  reason: collision with root package name */
    private static final char[] f20510a = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ $%*+-./:".toCharArray();

    /* compiled from: DecodedBitStreamParser.java */
    /* loaded from: classes2.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f20511a;

        static {
            int[] iArr = new int[Mode.values().length];
            f20511a = iArr;
            try {
                iArr[Mode.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20511a[Mode.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20511a[Mode.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20511a[Mode.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f20511a[Mode.TERMINATOR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f20511a[Mode.FNC1_FIRST_POSITION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f20511a[Mode.FNC1_SECOND_POSITION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f20511a[Mode.STRUCTURED_APPEND.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f20511a[Mode.ECI.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f20511a[Mode.HANZI.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static he.d a(byte[] bArr, g gVar, ErrorCorrectionLevel errorCorrectionLevel, Map<DecodeHintType, ?> map) {
        Mode forBits;
        Mode mode;
        ArrayList arrayList;
        String obj;
        he.c cVar = new he.c(bArr);
        StringBuilder sb2 = new StringBuilder(50);
        boolean z10 = true;
        ArrayList arrayList2 = new ArrayList(1);
        int i10 = -1;
        int i11 = -1;
        boolean z11 = false;
        CharacterSetECI characterSetECI = null;
        while (true) {
            try {
                if (cVar.a() < 4) {
                    forBits = Mode.TERMINATOR;
                } else {
                    forBits = Mode.forBits(cVar.d(4));
                }
                Mode mode2 = forBits;
                int[] iArr = a.f20511a;
                switch (iArr[mode2.ordinal()]) {
                    case 5:
                        mode = mode2;
                        break;
                    case 6:
                    case 7:
                        z11 = z10;
                        mode = mode2;
                        break;
                    case 8:
                        if (cVar.a() >= 16) {
                            int d10 = cVar.d(8);
                            i11 = cVar.d(8);
                            i10 = d10;
                            mode = mode2;
                            break;
                        } else {
                            throw FormatException.a();
                        }
                    case 9:
                        characterSetECI = CharacterSetECI.getCharacterSetECIByValue(g(cVar));
                        if (characterSetECI == null) {
                            throw FormatException.a();
                        }
                        mode = mode2;
                        break;
                    case 10:
                        int d11 = cVar.d(4);
                        int d12 = cVar.d(mode2.getCharacterCountBits(gVar));
                        if (d11 == z10) {
                            d(cVar, sb2, d12);
                        }
                        mode = mode2;
                        break;
                    default:
                        int d13 = cVar.d(mode2.getCharacterCountBits(gVar));
                        int i12 = iArr[mode2.ordinal()];
                        if (i12 != z10) {
                            if (i12 != 2) {
                                if (i12 != 3) {
                                    if (i12 == 4) {
                                        e(cVar, sb2, d13);
                                        mode = mode2;
                                        break;
                                    } else {
                                        throw FormatException.a();
                                    }
                                } else {
                                    mode = mode2;
                                    c(cVar, sb2, d13, characterSetECI, arrayList2, map);
                                    break;
                                }
                            } else {
                                mode = mode2;
                                b(cVar, sb2, d13, z11);
                                break;
                            }
                        } else {
                            mode = mode2;
                            f(cVar, sb2, d13);
                            break;
                        }
                }
                if (mode == Mode.TERMINATOR) {
                    String sb3 = sb2.toString();
                    if (arrayList2.isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = arrayList2;
                    }
                    if (errorCorrectionLevel == null) {
                        obj = null;
                    } else {
                        obj = errorCorrectionLevel.toString();
                    }
                    return new he.d(bArr, sb3, arrayList, obj, i10, i11);
                }
                z10 = true;
            } catch (IllegalArgumentException unused) {
                throw FormatException.a();
            }
        }
    }

    private static void b(he.c cVar, StringBuilder sb2, int i10, boolean z10) {
        while (i10 > 1) {
            if (cVar.a() >= 11) {
                int d10 = cVar.d(11);
                sb2.append(h(d10 / 45));
                sb2.append(h(d10 % 45));
                i10 -= 2;
            } else {
                throw FormatException.a();
            }
        }
        if (i10 == 1) {
            if (cVar.a() >= 6) {
                sb2.append(h(cVar.d(6)));
            } else {
                throw FormatException.a();
            }
        }
        if (z10) {
            for (int length = sb2.length(); length < sb2.length(); length++) {
                if (sb2.charAt(length) == '%') {
                    if (length < sb2.length() - 1) {
                        int i11 = length + 1;
                        if (sb2.charAt(i11) == '%') {
                            sb2.deleteCharAt(i11);
                        }
                    }
                    sb2.setCharAt(length, (char) 29);
                }
            }
        }
    }

    private static void c(he.c cVar, StringBuilder sb2, int i10, CharacterSetECI characterSetECI, Collection<byte[]> collection, Map<DecodeHintType, ?> map) {
        String name;
        if ((i10 << 3) <= cVar.a()) {
            byte[] bArr = new byte[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                bArr[i11] = (byte) cVar.d(8);
            }
            if (characterSetECI == null) {
                name = k.a(bArr, map);
            } else {
                name = characterSetECI.name();
            }
            try {
                sb2.append(new String(bArr, name));
                collection.add(bArr);
                return;
            } catch (UnsupportedEncodingException unused) {
                throw FormatException.a();
            }
        }
        throw FormatException.a();
    }

    private static void d(he.c cVar, StringBuilder sb2, int i10) {
        int i11;
        if (i10 * 13 <= cVar.a()) {
            byte[] bArr = new byte[i10 * 2];
            int i12 = 0;
            while (i10 > 0) {
                int d10 = cVar.d(13);
                int i13 = (d10 % 96) | ((d10 / 96) << 8);
                if (i13 < 959) {
                    i11 = 41377;
                } else {
                    i11 = 42657;
                }
                int i14 = i13 + i11;
                bArr[i12] = (byte) (i14 >> 8);
                bArr[i12 + 1] = (byte) i14;
                i12 += 2;
                i10--;
            }
            try {
                sb2.append(new String(bArr, "GB2312"));
                return;
            } catch (UnsupportedEncodingException unused) {
                throw FormatException.a();
            }
        }
        throw FormatException.a();
    }

    private static void e(he.c cVar, StringBuilder sb2, int i10) {
        int i11;
        if (i10 * 13 <= cVar.a()) {
            byte[] bArr = new byte[i10 * 2];
            int i12 = 0;
            while (i10 > 0) {
                int d10 = cVar.d(13);
                int i13 = (d10 % 192) | ((d10 / 192) << 8);
                if (i13 < 7936) {
                    i11 = 33088;
                } else {
                    i11 = 49472;
                }
                int i14 = i13 + i11;
                bArr[i12] = (byte) (i14 >> 8);
                bArr[i12 + 1] = (byte) i14;
                i12 += 2;
                i10--;
            }
            try {
                sb2.append(new String(bArr, "SJIS"));
                return;
            } catch (UnsupportedEncodingException unused) {
                throw FormatException.a();
            }
        }
        throw FormatException.a();
    }

    private static void f(he.c cVar, StringBuilder sb2, int i10) {
        while (i10 >= 3) {
            if (cVar.a() >= 10) {
                int d10 = cVar.d(10);
                if (d10 < 1000) {
                    sb2.append(h(d10 / 100));
                    sb2.append(h((d10 / 10) % 10));
                    sb2.append(h(d10 % 10));
                    i10 -= 3;
                } else {
                    throw FormatException.a();
                }
            } else {
                throw FormatException.a();
            }
        }
        if (i10 == 2) {
            if (cVar.a() >= 7) {
                int d11 = cVar.d(7);
                if (d11 < 100) {
                    sb2.append(h(d11 / 10));
                    sb2.append(h(d11 % 10));
                    return;
                }
                throw FormatException.a();
            }
            throw FormatException.a();
        } else if (i10 == 1) {
            if (cVar.a() >= 4) {
                int d12 = cVar.d(4);
                if (d12 < 10) {
                    sb2.append(h(d12));
                    return;
                }
                throw FormatException.a();
            }
            throw FormatException.a();
        }
    }

    private static int g(he.c cVar) {
        int d10 = cVar.d(8);
        if ((d10 & 128) == 0) {
            return d10 & 127;
        }
        if ((d10 & 192) == 128) {
            return cVar.d(8) | ((d10 & 63) << 8);
        }
        if ((d10 & 224) == 192) {
            return cVar.d(16) | ((d10 & 31) << 16);
        }
        throw FormatException.a();
    }

    private static char h(int i10) {
        char[] cArr = f20510a;
        if (i10 < cArr.length) {
            return cArr[i10];
        }
        throw FormatException.a();
    }
}
