package com.google.zxing.aztec.decoder;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.zxing.FormatException;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import com.ironsource.b9;
import com.ironsource.cc;
import com.ironsource.io;
import com.microsoft.identity.client.internal.MsalUtils;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import com.vungle.ads.internal.e;
import he.b;
import he.d;
import java.util.Arrays;
import je.c;
/* loaded from: classes2.dex */
public final class Decoder {

    /* renamed from: b  reason: collision with root package name */
    private static final String[] f20337b = {"CTRL_PS", TokenAuthenticationScheme.SCHEME_DELIMITER, "A", "B", "C", "D", "E", "F", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "U", "V", "W", "X", "Y", "Z", "CTRL_LL", "CTRL_ML", "CTRL_DL", "CTRL_BS"};

    /* renamed from: c  reason: collision with root package name */
    private static final String[] f20338c = {"CTRL_PS", TokenAuthenticationScheme.SCHEME_DELIMITER, dh.a.f41463a, "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", cc.f23844q, "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z", "CTRL_US", "CTRL_ML", "CTRL_DL", "CTRL_BS"};

    /* renamed from: d  reason: collision with root package name */
    private static final String[] f20339d = {"CTRL_PS", TokenAuthenticationScheme.SCHEME_DELIMITER, "\u0001", "\u0002", "\u0003", "\u0004", "\u0005", "\u0006", "\u0007", "\b", "\t", "\n", "\u000b", "\f", "\r", "\u001b", "\u001c", "\u001d", "\u001e", "\u001f", "@", "\\", "^", "_", "`", "|", "~", "\u007f", "CTRL_LL", "CTRL_UL", "CTRL_PL", "CTRL_BS"};

    /* renamed from: e  reason: collision with root package name */
    private static final String[] f20340e = {"", "\r", "\r\n", ". ", ", ", ": ", "!", "\"", "#", "$", "%", "&", "'", "(", ")", "*", "+", SchemaConstants.SEPARATOR_COMMA, CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR, ".", "/", ":", AuthenticationConstants.Broker.CHALLENGE_REQUEST_CERT_AUTH_DELIMETER, "<", b9.i.f23662b, ">", MsalUtils.QUERY_STRING_SYMBOL, b9.i.f23666d, b9.i.f23668e, "{", "}", "CTRL_UL"};

    /* renamed from: f  reason: collision with root package name */
    private static final String[] f20341f = {"CTRL_PS", TokenAuthenticationScheme.SCHEME_DELIMITER, "0", "1", "2", e.AD_VISIBILITY_VISIBLE_LATER, "4", "5", "6", io.f24811e, "8", "9", SchemaConstants.SEPARATOR_COMMA, ".", "CTRL_UL", "CTRL_US"};

    /* renamed from: a  reason: collision with root package name */
    private ee.a f20342a;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public enum Table {
        UPPER,
        LOWER,
        MIXED,
        DIGIT,
        PUNCT,
        BINARY
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f20343a;

        static {
            int[] iArr = new int[Table.values().length];
            f20343a = iArr;
            try {
                iArr[Table.UPPER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20343a[Table.LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20343a[Table.MIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20343a[Table.PUNCT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f20343a[Table.DIGIT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    static byte[] a(boolean[] zArr) {
        int length = (zArr.length + 7) / 8;
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            bArr[i10] = h(zArr, i10 << 3);
        }
        return bArr;
    }

    private boolean[] b(boolean[] zArr) {
        int i10;
        je.a aVar;
        boolean z10;
        boolean z11;
        if (this.f20342a.d() <= 2) {
            aVar = je.a.f47132j;
            i10 = 6;
        } else {
            i10 = 8;
            if (this.f20342a.d() <= 8) {
                aVar = je.a.f47136n;
            } else if (this.f20342a.d() <= 22) {
                aVar = je.a.f47131i;
                i10 = 10;
            } else {
                aVar = je.a.f47130h;
                i10 = 12;
            }
        }
        int c10 = this.f20342a.c();
        int length = zArr.length / i10;
        if (length >= c10) {
            int length2 = zArr.length % i10;
            int[] iArr = new int[length];
            int i11 = 0;
            while (i11 < length) {
                iArr[i11] = i(zArr, length2, i10);
                i11++;
                length2 += i10;
            }
            try {
                new c(aVar).a(iArr, length - c10);
                int i12 = (1 << i10) - 1;
                int i13 = 0;
                for (int i14 = 0; i14 < c10; i14++) {
                    int i15 = iArr[i14];
                    if (i15 != 0 && i15 != i12) {
                        if (i15 == 1 || i15 == i12 - 1) {
                            i13++;
                        }
                    } else {
                        throw FormatException.a();
                    }
                }
                boolean[] zArr2 = new boolean[(c10 * i10) - i13];
                int i16 = 0;
                for (int i17 = 0; i17 < c10; i17++) {
                    int i18 = iArr[i17];
                    if (i18 != 1 && i18 != i12 - 1) {
                        int i19 = i10 - 1;
                        while (i19 >= 0) {
                            int i20 = i16 + 1;
                            if (((1 << i19) & i18) != 0) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            zArr2[i16] = z11;
                            i19--;
                            i16 = i20;
                        }
                    } else {
                        int i21 = (i16 + i10) - 1;
                        if (i18 > 1) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        Arrays.fill(zArr2, i16, i21, z10);
                        i16 += i10 - 1;
                    }
                }
                return zArr2;
            } catch (ReedSolomonException e10) {
                throw FormatException.b(e10);
            }
        }
        throw FormatException.a();
    }

    private boolean[] d(b bVar) {
        int i10;
        int i11;
        boolean e10 = this.f20342a.e();
        int d10 = this.f20342a.d();
        if (e10) {
            i10 = 11;
        } else {
            i10 = 14;
        }
        int i12 = i10 + (d10 << 2);
        int[] iArr = new int[i12];
        boolean[] zArr = new boolean[j(d10, e10)];
        int i13 = 2;
        if (e10) {
            for (int i14 = 0; i14 < i12; i14++) {
                iArr[i14] = i14;
            }
        } else {
            int i15 = i12 / 2;
            int i16 = ((i12 + 1) + (((i15 - 1) / 15) * 2)) / 2;
            for (int i17 = 0; i17 < i15; i17++) {
                int i18 = (i17 / 15) + i17;
                iArr[(i15 - i17) - 1] = (i16 - i18) - 1;
                iArr[i15 + i17] = i18 + i16 + 1;
            }
        }
        int i19 = 0;
        int i20 = 0;
        while (i19 < d10) {
            int i21 = (d10 - i19) << i13;
            if (e10) {
                i11 = 9;
            } else {
                i11 = 12;
            }
            int i22 = i21 + i11;
            int i23 = i19 << 1;
            int i24 = (i12 - 1) - i23;
            int i25 = 0;
            while (i25 < i22) {
                int i26 = i25 << 1;
                int i27 = 0;
                while (i27 < i13) {
                    int i28 = i23 + i27;
                    int i29 = i23 + i25;
                    zArr[i20 + i26 + i27] = bVar.e(iArr[i28], iArr[i29]);
                    int i30 = iArr[i29];
                    int i31 = i24 - i27;
                    boolean z10 = e10;
                    zArr[(i22 * 2) + i20 + i26 + i27] = bVar.e(i30, iArr[i31]);
                    int i32 = iArr[i31];
                    int i33 = i24 - i25;
                    zArr[(i22 * 4) + i20 + i26 + i27] = bVar.e(i32, iArr[i33]);
                    zArr[(i22 * 6) + i20 + i26 + i27] = bVar.e(iArr[i33], iArr[i28]);
                    i27++;
                    d10 = d10;
                    e10 = z10;
                    i13 = 2;
                }
                i25++;
                i13 = 2;
            }
            i20 += i22 << 3;
            i19++;
            i13 = 2;
        }
        return zArr;
    }

    private static String e(Table table, int i10) {
        int i11 = a.f20343a[table.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 4) {
                        if (i11 == 5) {
                            return f20341f[i10];
                        }
                        throw new IllegalStateException("Bad table");
                    }
                    return f20340e[i10];
                }
                return f20339d[i10];
            }
            return f20338c[i10];
        }
        return f20337b[i10];
    }

    private static String f(boolean[] zArr) {
        int i10;
        int length = zArr.length;
        Table table = Table.UPPER;
        StringBuilder sb2 = new StringBuilder(20);
        Table table2 = table;
        int i11 = 0;
        while (i11 < length) {
            if (table == Table.BINARY) {
                if (length - i11 < 5) {
                    break;
                }
                int i12 = i(zArr, i11, 5);
                i11 += 5;
                if (i12 == 0) {
                    if (length - i11 < 11) {
                        break;
                    }
                    i12 = i(zArr, i11, 11) + 31;
                    i11 += 11;
                }
                int i13 = 0;
                while (true) {
                    if (i13 >= i12) {
                        break;
                    } else if (length - i11 < 8) {
                        i11 = length;
                        break;
                    } else {
                        sb2.append((char) i(zArr, i11, 8));
                        i11 += 8;
                        i13++;
                    }
                }
                table = table2;
            } else {
                if (table == Table.DIGIT) {
                    i10 = 4;
                } else {
                    i10 = 5;
                }
                if (length - i11 < i10) {
                    break;
                }
                int i14 = i(zArr, i11, i10);
                i11 += i10;
                String e10 = e(table, i14);
                if (e10.startsWith("CTRL_")) {
                    table2 = g(e10.charAt(5));
                    if (e10.charAt(6) != 'L') {
                        table2 = table;
                        table = table2;
                    }
                } else {
                    sb2.append(e10);
                }
                table = table2;
            }
        }
        return sb2.toString();
    }

    private static Table g(char c10) {
        if (c10 != 'B') {
            if (c10 != 'D') {
                if (c10 != 'P') {
                    if (c10 != 'L') {
                        if (c10 != 'M') {
                            return Table.UPPER;
                        }
                        return Table.MIXED;
                    }
                    return Table.LOWER;
                }
                return Table.PUNCT;
            }
            return Table.DIGIT;
        }
        return Table.BINARY;
    }

    private static byte h(boolean[] zArr, int i10) {
        int i11;
        int length = zArr.length - i10;
        if (length >= 8) {
            i11 = i(zArr, i10, 8);
        } else {
            i11 = i(zArr, i10, length) << (8 - length);
        }
        return (byte) i11;
    }

    private static int i(boolean[] zArr, int i10, int i11) {
        int i12 = 0;
        for (int i13 = i10; i13 < i10 + i11; i13++) {
            i12 <<= 1;
            if (zArr[i13]) {
                i12 |= 1;
            }
        }
        return i12;
    }

    private static int j(int i10, boolean z10) {
        int i11;
        if (z10) {
            i11 = 88;
        } else {
            i11 = 112;
        }
        return (i11 + (i10 << 4)) * i10;
    }

    public d c(ee.a aVar) {
        this.f20342a = aVar;
        boolean[] b10 = b(d(aVar.a()));
        d dVar = new d(a(b10), f(b10), null, null);
        dVar.l(b10.length);
        return dVar;
    }
}
