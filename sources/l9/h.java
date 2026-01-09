package l9;

import com.facebook.spectrum.image.ImageSize;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.inmobi.commons.core.configs.AdConfig;
import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
/* compiled from: UTF8StreamJsonParser.java */
/* loaded from: classes2.dex */
public class h extends j9.b {
    private static final int[] V = k9.a.i();
    protected static final int[] W = k9.a.g();
    protected final m9.a L;
    protected int[] M;
    protected boolean N;
    private int O;
    protected int P;
    protected int Q;
    protected int R;
    protected InputStream S;
    protected byte[] T;
    protected boolean U;

    public h(k9.b bVar, int i10, InputStream inputStream, com.fasterxml.jackson.core.e eVar, m9.a aVar, byte[] bArr, int i11, int i12, boolean z10) {
        super(bVar, i10);
        this.M = new int[16];
        this.S = inputStream;
        this.L = aVar;
        this.T = bArr;
        this.f47049e = i11;
        this.f47050f = i12;
        this.f47053i = i11;
        this.f47051g = -i11;
        this.U = z10;
    }

    private final void A2() {
        if (!a0(JsonParser.Feature.ALLOW_COMMENTS)) {
            X0(47, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_COMMENTS' not enabled for parser)");
        }
        if (this.f47049e >= this.f47050f && !G1()) {
            I0(" in a comment");
        }
        byte[] bArr = this.T;
        int i10 = this.f47049e;
        this.f47049e = i10 + 1;
        int i11 = bArr[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (i11 == 47) {
            B2();
        } else if (i11 == 42) {
            w2();
        } else {
            X0(i11, "was expecting either '*' or '/' for a comment");
        }
    }

    private final void B2() {
        int[] f10 = k9.a.f();
        while (true) {
            if (this.f47049e >= this.f47050f && !G1()) {
                return;
            }
            byte[] bArr = this.T;
            int i10 = this.f47049e;
            int i11 = i10 + 1;
            this.f47049e = i11;
            int i12 = bArr[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            int i13 = f10[i12];
            if (i13 != 0) {
                if (i13 != 2) {
                    if (i13 != 3) {
                        if (i13 != 4) {
                            if (i13 != 10) {
                                if (i13 != 13) {
                                    if (i13 != 42 && i13 < 0) {
                                        q2(i12);
                                    }
                                } else {
                                    x2();
                                    return;
                                }
                            } else {
                                this.f47052h++;
                                this.f47053i = i11;
                                return;
                            }
                        } else {
                            F2(i12);
                        }
                    } else {
                        E2(i12);
                    }
                } else {
                    D2(i12);
                }
            }
        }
    }

    private final void D2(int i10) {
        if (this.f47049e >= this.f47050f) {
            H1();
        }
        byte[] bArr = this.T;
        int i11 = this.f47049e;
        int i12 = i11 + 1;
        this.f47049e = i12;
        byte b10 = bArr[i11];
        if ((b10 & 192) != 128) {
            t2(b10 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED, i12);
        }
    }

    private final void E2(int i10) {
        if (this.f47049e >= this.f47050f) {
            H1();
        }
        byte[] bArr = this.T;
        int i11 = this.f47049e;
        int i12 = i11 + 1;
        this.f47049e = i12;
        byte b10 = bArr[i11];
        if ((b10 & 192) != 128) {
            t2(b10 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED, i12);
        }
        if (this.f47049e >= this.f47050f) {
            H1();
        }
        byte[] bArr2 = this.T;
        int i13 = this.f47049e;
        int i14 = i13 + 1;
        this.f47049e = i14;
        byte b11 = bArr2[i13];
        if ((b11 & 192) != 128) {
            t2(b11 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED, i14);
        }
    }

    private final void F2(int i10) {
        if (this.f47049e >= this.f47050f) {
            H1();
        }
        byte[] bArr = this.T;
        int i11 = this.f47049e;
        int i12 = i11 + 1;
        this.f47049e = i12;
        byte b10 = bArr[i11];
        if ((b10 & 192) != 128) {
            t2(b10 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED, i12);
        }
        if (this.f47049e >= this.f47050f) {
            H1();
        }
        byte[] bArr2 = this.T;
        int i13 = this.f47049e;
        int i14 = i13 + 1;
        this.f47049e = i14;
        byte b11 = bArr2[i13];
        if ((b11 & 192) != 128) {
            t2(b11 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED, i14);
        }
        if (this.f47049e >= this.f47050f) {
            H1();
        }
        byte[] bArr3 = this.T;
        int i15 = this.f47049e;
        int i16 = i15 + 1;
        this.f47049e = i16;
        byte b12 = bArr3[i15];
        if ((b12 & 192) != 128) {
            t2(b12 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED, i16);
        }
    }

    private final int G2() {
        while (true) {
            int i10 = this.f47049e;
            if (i10 < this.f47050f) {
                byte[] bArr = this.T;
                int i11 = i10 + 1;
                this.f47049e = i11;
                int i12 = bArr[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                if (i12 > 32) {
                    if (i12 != 47 && i12 != 35) {
                        return i12;
                    }
                    this.f47049e = i11 - 1;
                    return H2();
                } else if (i12 != 32) {
                    if (i12 == 10) {
                        this.f47052h++;
                        this.f47053i = i11;
                    } else if (i12 == 13) {
                        x2();
                    } else if (i12 != 9) {
                        a1(i12);
                    }
                }
            } else {
                return H2();
            }
        }
    }

    private final int H2() {
        int i10;
        while (true) {
            if (this.f47049e >= this.f47050f && !G1()) {
                throw b("Unexpected end-of-input within/between " + this.f47057m.c() + " entries");
            }
            byte[] bArr = this.T;
            int i11 = this.f47049e;
            int i12 = i11 + 1;
            this.f47049e = i12;
            i10 = bArr[i11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            if (i10 > 32) {
                if (i10 == 47) {
                    A2();
                } else if (i10 != 35 || !K2()) {
                    break;
                }
            } else if (i10 != 32) {
                if (i10 == 10) {
                    this.f47052h++;
                    this.f47053i = i12;
                } else if (i10 == 13) {
                    x2();
                } else if (i10 != 9) {
                    a1(i10);
                }
            }
        }
        return i10;
    }

    private final int I2() {
        if (this.f47049e >= this.f47050f && !G1()) {
            return t1();
        }
        byte[] bArr = this.T;
        int i10 = this.f47049e;
        int i11 = i10 + 1;
        this.f47049e = i11;
        int i12 = bArr[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (i12 > 32) {
            if (i12 != 47 && i12 != 35) {
                return i12;
            }
            this.f47049e = i11 - 1;
            return J2();
        }
        if (i12 != 32) {
            if (i12 == 10) {
                this.f47052h++;
                this.f47053i = i11;
            } else if (i12 == 13) {
                x2();
            } else if (i12 != 9) {
                a1(i12);
            }
        }
        while (true) {
            int i13 = this.f47049e;
            if (i13 < this.f47050f) {
                byte[] bArr2 = this.T;
                int i14 = i13 + 1;
                this.f47049e = i14;
                int i15 = bArr2[i13] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                if (i15 > 32) {
                    if (i15 != 47 && i15 != 35) {
                        return i15;
                    }
                    this.f47049e = i14 - 1;
                    return J2();
                } else if (i15 != 32) {
                    if (i15 == 10) {
                        this.f47052h++;
                        this.f47053i = i14;
                    } else if (i15 == 13) {
                        x2();
                    } else if (i15 != 9) {
                        a1(i15);
                    }
                }
            } else {
                return J2();
            }
        }
    }

    private final int J2() {
        int i10;
        while (true) {
            if (this.f47049e >= this.f47050f && !G1()) {
                return t1();
            }
            byte[] bArr = this.T;
            int i11 = this.f47049e;
            int i12 = i11 + 1;
            this.f47049e = i12;
            i10 = bArr[i11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            if (i10 > 32) {
                if (i10 == 47) {
                    A2();
                } else if (i10 != 35 || !K2()) {
                    break;
                }
            } else if (i10 != 32) {
                if (i10 == 10) {
                    this.f47052h++;
                    this.f47053i = i12;
                } else if (i10 == 13) {
                    x2();
                } else if (i10 != 9) {
                    a1(i10);
                }
            }
        }
        return i10;
    }

    private final boolean K2() {
        if (!a0(JsonParser.Feature.ALLOW_YAML_COMMENTS)) {
            return false;
        }
        B2();
        return true;
    }

    private final void L2() {
        this.f47055k = this.f47052h;
        int i10 = this.f47049e;
        this.f47054j = this.f47051g + i10;
        this.f47056l = i10 - this.f47053i;
    }

    private final void M2() {
        this.Q = this.f47052h;
        int i10 = this.f47049e;
        this.P = i10;
        this.R = i10 - this.f47053i;
    }

    private final int N2() {
        int i10;
        if ((this.f47049e >= this.f47050f && !G1()) || (i10 = this.T[this.f47049e] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) < 48 || i10 > 57) {
            return 48;
        }
        if (!a0(JsonParser.Feature.ALLOW_NUMERIC_LEADING_ZEROS)) {
            K1("Leading zeroes not allowed");
        }
        this.f47049e++;
        if (i10 == 48) {
            do {
                if (this.f47049e >= this.f47050f && !G1()) {
                    break;
                }
                byte[] bArr = this.T;
                int i11 = this.f47049e;
                i10 = bArr[i11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                if (i10 < 48 || i10 > 57) {
                    return 48;
                }
                this.f47049e = i11 + 1;
            } while (i10 == 48);
        }
        return i10;
    }

    private final void O2(int i10) {
        int i11 = this.f47049e + 1;
        this.f47049e = i11;
        if (i10 != 9) {
            if (i10 != 10) {
                if (i10 != 13) {
                    if (i10 != 32) {
                        T0(i10);
                        return;
                    }
                    return;
                }
                x2();
                return;
            }
            this.f47052h++;
            this.f47053i = i11;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String P2(int[] r18, int r19, int r20) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l9.h.P2(int[], int, int):java.lang.String");
    }

    private final String Q2(int i10, int i11) {
        int W2 = W2(i10, i11);
        String v10 = this.L.v(W2);
        if (v10 != null) {
            return v10;
        }
        int[] iArr = this.M;
        iArr[0] = W2;
        return P2(iArr, 1, i11);
    }

    private final String R2(int i10, int i11, int i12) {
        int W2 = W2(i11, i12);
        String w10 = this.L.w(i10, W2);
        if (w10 != null) {
            return w10;
        }
        int[] iArr = this.M;
        iArr[0] = i10;
        iArr[1] = W2;
        return P2(iArr, 2, i12);
    }

    private final void S1(String str, int i10, int i11) {
        if (Character.isJavaIdentifierPart((char) U1(i11))) {
            u2(str.substring(0, i10));
        }
    }

    private final String S2(int i10, int i11, int i12, int i13) {
        int W2 = W2(i12, i13);
        String x10 = this.L.x(i10, i11, W2);
        if (x10 != null) {
            return x10;
        }
        int[] iArr = this.M;
        iArr[0] = i10;
        iArr[1] = i11;
        iArr[2] = W2(W2, i13);
        return P2(iArr, 3, i13);
    }

    private final String T2(int[] iArr, int i10, int i11, int i12) {
        if (i10 >= iArr.length) {
            iArr = U2(iArr, iArr.length);
            this.M = iArr;
        }
        int i13 = i10 + 1;
        iArr[i10] = W2(i11, i12);
        String y10 = this.L.y(iArr, i13);
        if (y10 == null) {
            return P2(iArr, i13, i12);
        }
        return y10;
    }

    public static int[] U2(int[] iArr, int i10) {
        if (iArr == null) {
            return new int[i10];
        }
        return Arrays.copyOf(iArr, iArr.length + i10);
    }

    private final int V1(int i10) {
        if (this.f47049e >= this.f47050f) {
            H1();
        }
        byte[] bArr = this.T;
        int i11 = this.f47049e;
        int i12 = i11 + 1;
        this.f47049e = i12;
        byte b10 = bArr[i11];
        if ((b10 & 192) != 128) {
            t2(b10 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED, i12);
        }
        return ((i10 & 31) << 6) | (b10 & 63);
    }

    private int V2() {
        if (this.f47049e >= this.f47050f) {
            H1();
        }
        byte[] bArr = this.T;
        int i10 = this.f47049e;
        this.f47049e = i10 + 1;
        return bArr[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    private final int W1(int i10) {
        if (this.f47049e >= this.f47050f) {
            H1();
        }
        int i11 = i10 & 15;
        byte[] bArr = this.T;
        int i12 = this.f47049e;
        int i13 = i12 + 1;
        this.f47049e = i13;
        byte b10 = bArr[i12];
        if ((b10 & 192) != 128) {
            t2(b10 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED, i13);
        }
        int i14 = (i11 << 6) | (b10 & 63);
        if (this.f47049e >= this.f47050f) {
            H1();
        }
        byte[] bArr2 = this.T;
        int i15 = this.f47049e;
        int i16 = i15 + 1;
        this.f47049e = i16;
        byte b11 = bArr2[i15];
        if ((b11 & 192) != 128) {
            t2(b11 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED, i16);
        }
        return (i14 << 6) | (b11 & 63);
    }

    private static final int W2(int i10, int i11) {
        if (i11 != 4) {
            return i10 | ((-1) << (i11 << 3));
        }
        return i10;
    }

    private final int X1(int i10) {
        int i11 = i10 & 15;
        byte[] bArr = this.T;
        int i12 = this.f47049e;
        int i13 = i12 + 1;
        this.f47049e = i13;
        byte b10 = bArr[i12];
        if ((b10 & 192) != 128) {
            t2(b10 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED, i13);
        }
        int i14 = (i11 << 6) | (b10 & 63);
        byte[] bArr2 = this.T;
        int i15 = this.f47049e;
        int i16 = i15 + 1;
        this.f47049e = i16;
        byte b11 = bArr2[i15];
        if ((b11 & 192) != 128) {
            t2(b11 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED, i16);
        }
        return (i14 << 6) | (b11 & 63);
    }

    private final int Y1(int i10) {
        if (this.f47049e >= this.f47050f) {
            H1();
        }
        byte[] bArr = this.T;
        int i11 = this.f47049e;
        int i12 = i11 + 1;
        this.f47049e = i12;
        byte b10 = bArr[i11];
        if ((b10 & 192) != 128) {
            t2(b10 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED, i12);
        }
        int i13 = ((i10 & 7) << 6) | (b10 & 63);
        if (this.f47049e >= this.f47050f) {
            H1();
        }
        byte[] bArr2 = this.T;
        int i14 = this.f47049e;
        int i15 = i14 + 1;
        this.f47049e = i15;
        byte b11 = bArr2[i14];
        if ((b11 & 192) != 128) {
            t2(b11 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED, i15);
        }
        int i16 = (i13 << 6) | (b11 & 63);
        if (this.f47049e >= this.f47050f) {
            H1();
        }
        byte[] bArr3 = this.T;
        int i17 = this.f47049e;
        int i18 = i17 + 1;
        this.f47049e = i18;
        byte b12 = bArr3[i17];
        if ((b12 & 192) != 128) {
            t2(b12 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED, i18);
        }
        return ((i16 << 6) | (b12 & 63)) - ImageSize.MAX_IMAGE_SIDE_DIMENSION;
    }

    private final void a2(char[] cArr, int i10) {
        int[] iArr = V;
        byte[] bArr = this.T;
        while (true) {
            int i11 = this.f47049e;
            if (i11 >= this.f47050f) {
                H1();
                i11 = this.f47049e;
            }
            int i12 = 0;
            if (i10 >= cArr.length) {
                cArr = this.f47059o.l();
                i10 = 0;
            }
            int min = Math.min(this.f47050f, (cArr.length - i10) + i11);
            while (true) {
                if (i11 < min) {
                    int i13 = i11 + 1;
                    int i14 = bArr[i11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                    int i15 = iArr[i14];
                    if (i15 != 0) {
                        this.f47049e = i13;
                        if (i14 == 34) {
                            this.f47059o.x(i10);
                            return;
                        }
                        if (i15 != 1) {
                            if (i15 != 2) {
                                if (i15 != 3) {
                                    if (i15 != 4) {
                                        if (i14 < 32) {
                                            b1(i14, "string value");
                                        } else {
                                            q2(i14);
                                        }
                                    } else {
                                        int Y1 = Y1(i14);
                                        int i16 = i10 + 1;
                                        cArr[i10] = (char) ((Y1 >> 10) | 55296);
                                        if (i16 >= cArr.length) {
                                            cArr = this.f47059o.l();
                                            i10 = 0;
                                        } else {
                                            i10 = i16;
                                        }
                                        i14 = (Y1 & 1023) | 56320;
                                    }
                                } else {
                                    i14 = this.f47050f - i13 >= 2 ? X1(i14) : W1(i14);
                                }
                            } else {
                                i14 = V1(i14);
                            }
                        } else {
                            i14 = s1();
                        }
                        if (i10 >= cArr.length) {
                            cArr = this.f47059o.l();
                        } else {
                            i12 = i10;
                        }
                        i10 = i12 + 1;
                        cArr[i12] = (char) i14;
                    } else {
                        cArr[i10] = (char) i14;
                        i11 = i13;
                        i10++;
                    }
                } else {
                    this.f47049e = i11;
                    break;
                }
            }
        }
    }

    private final String b3(int i10, int i11, int i12) {
        return X2(this.M, 0, i10, i11, i12);
    }

    private final String c3(int i10, int i11, int i12, int i13) {
        int[] iArr = this.M;
        iArr[0] = i10;
        return X2(iArr, 1, i11, i12, i13);
    }

    private final String d3(int i10, int i11, int i12, int i13, int i14) {
        int[] iArr = this.M;
        iArr[0] = i10;
        iArr[1] = i11;
        return X2(iArr, 2, i12, i13, i14);
    }

    private final void h2(String str, int i10) {
        int i11;
        int i12;
        int length = str.length();
        do {
            if ((this.f47049e >= this.f47050f && !G1()) || this.T[this.f47049e] != str.charAt(i10)) {
                u2(str.substring(0, i10));
            }
            i11 = this.f47049e + 1;
            this.f47049e = i11;
            i10++;
        } while (i10 < length);
        if ((i11 < this.f47050f || G1()) && (i12 = this.T[this.f47049e] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >= 48 && i12 != 93 && i12 != 125) {
            S1(str, i10, i12);
        }
    }

    private final JsonToken i2() {
        this.f47061q = false;
        JsonToken jsonToken = this.f47058n;
        this.f47058n = null;
        if (jsonToken == JsonToken.START_ARRAY) {
            this.f47057m = this.f47057m.i(this.f47055k, this.f47056l);
        } else if (jsonToken == JsonToken.START_OBJECT) {
            this.f47057m = this.f47057m.j(this.f47055k, this.f47056l);
        }
        this.f47071b = jsonToken;
        return jsonToken;
    }

    private final JsonToken j2(int i10) {
        if (i10 == 34) {
            this.N = true;
            JsonToken jsonToken = JsonToken.VALUE_STRING;
            this.f47071b = jsonToken;
            return jsonToken;
        } else if (i10 != 45) {
            if (i10 != 91) {
                if (i10 != 102) {
                    if (i10 != 110) {
                        if (i10 != 116) {
                            if (i10 != 123) {
                                switch (i10) {
                                    case 48:
                                    case 49:
                                    case 50:
                                    case 51:
                                    case 52:
                                    case 53:
                                    case 54:
                                    case 55:
                                    case 56:
                                    case 57:
                                        JsonToken p22 = p2(i10);
                                        this.f47071b = p22;
                                        return p22;
                                    default:
                                        JsonToken f22 = f2(i10);
                                        this.f47071b = f22;
                                        return f22;
                                }
                            }
                            this.f47057m = this.f47057m.j(this.f47055k, this.f47056l);
                            JsonToken jsonToken2 = JsonToken.START_OBJECT;
                            this.f47071b = jsonToken2;
                            return jsonToken2;
                        }
                        g2("true", 1);
                        JsonToken jsonToken3 = JsonToken.VALUE_TRUE;
                        this.f47071b = jsonToken3;
                        return jsonToken3;
                    }
                    g2("null", 1);
                    JsonToken jsonToken4 = JsonToken.VALUE_NULL;
                    this.f47071b = jsonToken4;
                    return jsonToken4;
                }
                g2(TelemetryEventStrings.Value.FALSE, 1);
                JsonToken jsonToken5 = JsonToken.VALUE_FALSE;
                this.f47071b = jsonToken5;
                return jsonToken5;
            }
            this.f47057m = this.f47057m.i(this.f47055k, this.f47056l);
            JsonToken jsonToken6 = JsonToken.START_ARRAY;
            this.f47071b = jsonToken6;
            return jsonToken6;
        } else {
            JsonToken n22 = n2();
            this.f47071b = n22;
            return n22;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0043, code lost:
        r5 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.fasterxml.jackson.core.JsonToken l2(char[] r10, int r11, int r12, boolean r13, int r14) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l9.h.l2(char[], int, int, boolean, int):com.fasterxml.jackson.core.JsonToken");
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0044, code lost:
        if (r3 == 46) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0048, code lost:
        if (r3 == 101) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004c, code lost:
        if (r3 != 69) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004f, code lost:
        r6.f47049e = r10 - 1;
        r6.f47059o.x(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
        if (r6.f47057m.f() == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0060, code lost:
        r7 = r6.T;
        r8 = r6.f47049e;
        r6.f47049e = r8 + 1;
        O2(r7[r8] & com.inmobi.commons.core.configs.AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0073, code lost:
        return R1(r9, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007a, code lost:
        return l2(r1, r2, r3, r9, r5);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.fasterxml.jackson.core.JsonToken o2(char[] r7, int r8, boolean r9, int r10) {
        /*
            r6 = this;
            r1 = r7
            r2 = r8
            r5 = r10
        L3:
            int r7 = r6.f47049e
            int r8 = r6.f47050f
            if (r7 < r8) goto L19
            boolean r7 = r6.G1()
            if (r7 != 0) goto L19
            n9.f r7 = r6.f47059o
            r7.x(r2)
            com.fasterxml.jackson.core.JsonToken r7 = r6.R1(r9, r5)
            return r7
        L19:
            byte[] r7 = r6.T
            int r8 = r6.f47049e
            int r10 = r8 + 1
            r6.f47049e = r10
            r7 = r7[r8]
            r3 = r7 & 255(0xff, float:3.57E-43)
            r7 = 57
            if (r3 > r7) goto L42
            r7 = 48
            if (r3 >= r7) goto L2e
            goto L42
        L2e:
            int r7 = r1.length
            if (r2 < r7) goto L39
            n9.f r7 = r6.f47059o
            char[] r7 = r7.l()
            r2 = 0
            r1 = r7
        L39:
            int r7 = r2 + 1
            char r8 = (char) r3
            r1[r2] = r8
            int r5 = r5 + 1
            r2 = r7
            goto L3
        L42:
            r7 = 46
            if (r3 == r7) goto L74
            r7 = 101(0x65, float:1.42E-43)
            if (r3 == r7) goto L74
            r7 = 69
            if (r3 != r7) goto L4f
            goto L74
        L4f:
            int r10 = r10 + (-1)
            r6.f47049e = r10
            n9.f r7 = r6.f47059o
            r7.x(r2)
            l9.d r7 = r6.f47057m
            boolean r7 = r7.f()
            if (r7 == 0) goto L6f
            byte[] r7 = r6.T
            int r8 = r6.f47049e
            int r10 = r8 + 1
            r6.f47049e = r10
            r7 = r7[r8]
            r7 = r7 & 255(0xff, float:3.57E-43)
            r6.O2(r7)
        L6f:
            com.fasterxml.jackson.core.JsonToken r7 = r6.R1(r9, r5)
            return r7
        L74:
            r0 = r6
            r4 = r9
            com.fasterxml.jackson.core.JsonToken r7 = r0.l2(r1, r2, r3, r4, r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: l9.h.o2(char[], int, boolean, int):com.fasterxml.jackson.core.JsonToken");
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0043, code lost:
        I0(" in a comment");
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0048, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void w2() {
        /*
            r5 = this;
            int[] r0 = k9.a.f()
        L4:
            int r1 = r5.f47049e
            int r2 = r5.f47050f
            if (r1 < r2) goto L10
            boolean r1 = r5.G1()
            if (r1 == 0) goto L43
        L10:
            byte[] r1 = r5.T
            int r2 = r5.f47049e
            int r3 = r2 + 1
            r5.f47049e = r3
            r1 = r1[r2]
            r1 = r1 & 255(0xff, float:3.57E-43)
            r2 = r0[r1]
            if (r2 == 0) goto L4
            r4 = 2
            if (r2 == r4) goto L6d
            r4 = 3
            if (r2 == r4) goto L69
            r4 = 4
            if (r2 == r4) goto L65
            r4 = 10
            if (r2 == r4) goto L5c
            r4 = 13
            if (r2 == r4) goto L58
            r4 = 42
            if (r2 == r4) goto L39
            r5.q2(r1)
            goto L4
        L39:
            int r1 = r5.f47050f
            if (r3 < r1) goto L49
            boolean r1 = r5.G1()
            if (r1 != 0) goto L49
        L43:
            java.lang.String r0 = " in a comment"
            r5.I0(r0)
            return
        L49:
            byte[] r1 = r5.T
            int r2 = r5.f47049e
            r1 = r1[r2]
            r3 = 47
            if (r1 != r3) goto L4
            int r2 = r2 + 1
            r5.f47049e = r2
            return
        L58:
            r5.x2()
            goto L4
        L5c:
            int r1 = r5.f47052h
            int r1 = r1 + 1
            r5.f47052h = r1
            r5.f47053i = r3
            goto L4
        L65:
            r5.F2(r1)
            goto L4
        L69:
            r5.E2(r1)
            goto L4
        L6d:
            r5.D2(r1)
            goto L4
        */
        throw new UnsupportedOperationException("Method not decompiled: l9.h.w2():void");
    }

    private final int y2() {
        int i10 = this.f47049e;
        if (i10 + 4 >= this.f47050f) {
            return z2(false);
        }
        byte[] bArr = this.T;
        byte b10 = bArr[i10];
        if (b10 == 58) {
            int i11 = i10 + 1;
            this.f47049e = i11;
            byte b11 = bArr[i11];
            if (b11 > 32) {
                if (b11 != 47 && b11 != 35) {
                    this.f47049e = i11 + 1;
                    return b11;
                }
                return z2(true);
            }
            if (b11 == 32 || b11 == 9) {
                int i12 = i11 + 1;
                this.f47049e = i12;
                byte b12 = bArr[i12];
                if (b12 > 32) {
                    if (b12 != 47 && b12 != 35) {
                        this.f47049e = i12 + 1;
                        return b12;
                    }
                    return z2(true);
                }
            }
            return z2(true);
        }
        if (b10 == 32 || b10 == 9) {
            int i13 = i10 + 1;
            this.f47049e = i13;
            b10 = bArr[i13];
        }
        if (b10 == 58) {
            int i14 = this.f47049e + 1;
            this.f47049e = i14;
            byte b13 = bArr[i14];
            if (b13 > 32) {
                if (b13 != 47 && b13 != 35) {
                    this.f47049e = i14 + 1;
                    return b13;
                }
                return z2(true);
            }
            if (b13 == 32 || b13 == 9) {
                int i15 = i14 + 1;
                this.f47049e = i15;
                byte b14 = bArr[i15];
                if (b14 > 32) {
                    if (b14 != 47 && b14 != 35) {
                        this.f47049e = i15 + 1;
                        return b14;
                    }
                    return z2(true);
                }
            }
            return z2(true);
        }
        return z2(false);
    }

    private final int z2(boolean z10) {
        while (true) {
            if (this.f47049e >= this.f47050f && !G1()) {
                throw b("Unexpected end-of-input within/between " + this.f47057m.c() + " entries");
            }
            byte[] bArr = this.T;
            int i10 = this.f47049e;
            int i11 = i10 + 1;
            this.f47049e = i11;
            int i12 = bArr[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            if (i12 > 32) {
                if (i12 == 47) {
                    A2();
                } else if (i12 != 35 || !K2()) {
                    if (z10) {
                        return i12;
                    }
                    if (i12 != 58) {
                        if (i12 < 32) {
                            a1(i12);
                        }
                        X0(i12, "was expecting a colon to separate field name and value");
                    }
                    z10 = true;
                }
            } else if (i12 != 32) {
                if (i12 == 10) {
                    this.f47052h++;
                    this.f47053i = i11;
                } else if (i12 == 13) {
                    x2();
                } else if (i12 != 9) {
                    a1(i12);
                }
            }
        }
    }

    protected void C2() {
        this.N = false;
        int[] iArr = V;
        byte[] bArr = this.T;
        while (true) {
            int i10 = this.f47049e;
            int i11 = this.f47050f;
            if (i10 >= i11) {
                H1();
                i10 = this.f47049e;
                i11 = this.f47050f;
            }
            while (true) {
                if (i10 < i11) {
                    int i12 = i10 + 1;
                    int i13 = bArr[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                    int i14 = iArr[i13];
                    if (i14 != 0) {
                        this.f47049e = i12;
                        if (i13 == 34) {
                            return;
                        }
                        if (i14 != 1) {
                            if (i14 != 2) {
                                if (i14 != 3) {
                                    if (i14 != 4) {
                                        if (i13 < 32) {
                                            b1(i13, "string value");
                                        } else {
                                            q2(i13);
                                        }
                                    } else {
                                        F2(i13);
                                    }
                                } else {
                                    E2(i13);
                                }
                            } else {
                                D2(i13);
                            }
                        } else {
                            s1();
                        }
                    } else {
                        i10 = i12;
                    }
                } else {
                    this.f47049e = i10;
                    break;
                }
            }
        }
    }

    @Override // j9.b
    protected final boolean G1() {
        byte[] bArr;
        int length;
        int i10 = this.f47050f;
        this.f47051g += i10;
        this.f47053i -= i10;
        this.P -= i10;
        InputStream inputStream = this.S;
        if (inputStream == null || (length = (bArr = this.T).length) == 0) {
            return false;
        }
        int read = inputStream.read(bArr, 0, length);
        if (read > 0) {
            this.f47049e = 0;
            this.f47050f = read;
            return true;
        }
        f1();
        if (read == 0) {
            throw new IOException("InputStream.read() returned 0 characters when trying to read " + this.T.length + " bytes");
        }
        return false;
    }

    @Override // j9.c, com.fasterxml.jackson.core.JsonParser
    public String T() {
        JsonToken jsonToken = this.f47071b;
        if (jsonToken == JsonToken.VALUE_STRING) {
            if (this.N) {
                this.N = false;
                return Z1();
            }
            return this.f47059o.h();
        }
        return b2(jsonToken);
    }

    protected final byte[] T1(com.fasterxml.jackson.core.a aVar) {
        n9.b u12 = u1();
        while (true) {
            if (this.f47049e >= this.f47050f) {
                H1();
            }
            byte[] bArr = this.T;
            int i10 = this.f47049e;
            this.f47049e = i10 + 1;
            int i11 = bArr[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            if (i11 > 32) {
                int e10 = aVar.e(i11);
                if (e10 < 0) {
                    if (i11 == 34) {
                        return u12.r();
                    }
                    e10 = m1(aVar, i11, 0);
                    if (e10 < 0) {
                        continue;
                    }
                }
                if (this.f47049e >= this.f47050f) {
                    H1();
                }
                byte[] bArr2 = this.T;
                int i12 = this.f47049e;
                this.f47049e = i12 + 1;
                int i13 = bArr2[i12] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                int e11 = aVar.e(i13);
                if (e11 < 0) {
                    e11 = m1(aVar, i13, 1);
                }
                int i14 = (e10 << 6) | e11;
                if (this.f47049e >= this.f47050f) {
                    H1();
                }
                byte[] bArr3 = this.T;
                int i15 = this.f47049e;
                this.f47049e = i15 + 1;
                int i16 = bArr3[i15] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                int e12 = aVar.e(i16);
                if (e12 < 0) {
                    if (e12 != -2) {
                        if (i16 == 34 && !aVar.g()) {
                            u12.c(i14 >> 4);
                            return u12.r();
                        }
                        e12 = m1(aVar, i16, 2);
                    }
                    if (e12 == -2) {
                        if (this.f47049e >= this.f47050f) {
                            H1();
                        }
                        byte[] bArr4 = this.T;
                        int i17 = this.f47049e;
                        this.f47049e = i17 + 1;
                        int i18 = bArr4[i17] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                        if (aVar.i(i18)) {
                            u12.c(i14 >> 4);
                        } else {
                            throw J1(aVar, i18, 3, "expected padding character '" + aVar.f() + "'");
                        }
                    }
                }
                int i19 = (i14 << 6) | e12;
                if (this.f47049e >= this.f47050f) {
                    H1();
                }
                byte[] bArr5 = this.T;
                int i20 = this.f47049e;
                this.f47049e = i20 + 1;
                int i21 = bArr5[i20] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                int e13 = aVar.e(i21);
                if (e13 < 0) {
                    if (e13 != -2) {
                        if (i21 == 34 && !aVar.g()) {
                            u12.f(i19 >> 2);
                            return u12.r();
                        }
                        e13 = m1(aVar, i21, 3);
                    }
                    if (e13 == -2) {
                        u12.f(i19 >> 2);
                    }
                }
                u12.d((i19 << 6) | e13);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected int U1(int r7) {
        /*
            r6 = this;
            r7 = r7 & 255(0xff, float:3.57E-43)
            r0 = 127(0x7f, float:1.78E-43)
            if (r7 <= r0) goto L68
            r0 = r7 & 224(0xe0, float:3.14E-43)
            r1 = 2
            r2 = 1
            r3 = 192(0xc0, float:2.69E-43)
            if (r0 != r3) goto L12
            r7 = r7 & 31
        L10:
            r0 = r2
            goto L2c
        L12:
            r0 = r7 & 240(0xf0, float:3.36E-43)
            r3 = 224(0xe0, float:3.14E-43)
            if (r0 != r3) goto L1c
            r7 = r7 & 15
            r0 = r1
            goto L2c
        L1c:
            r0 = r7 & 248(0xf8, float:3.48E-43)
            r3 = 240(0xf0, float:3.36E-43)
            if (r0 != r3) goto L26
            r7 = r7 & 7
            r0 = 3
            goto L2c
        L26:
            r0 = r7 & 255(0xff, float:3.57E-43)
            r6.r2(r0)
            goto L10
        L2c:
            int r3 = r6.V2()
            r4 = r3 & 192(0xc0, float:2.69E-43)
            r5 = 128(0x80, float:1.794E-43)
            if (r4 == r5) goto L3b
            r4 = r3 & 255(0xff, float:3.57E-43)
            r6.s2(r4)
        L3b:
            int r7 = r7 << 6
            r3 = r3 & 63
            r7 = r7 | r3
            if (r0 <= r2) goto L68
            int r2 = r6.V2()
            r3 = r2 & 192(0xc0, float:2.69E-43)
            if (r3 == r5) goto L4f
            r3 = r2 & 255(0xff, float:3.57E-43)
            r6.s2(r3)
        L4f:
            int r7 = r7 << 6
            r2 = r2 & 63
            r7 = r7 | r2
            if (r0 <= r1) goto L68
            int r0 = r6.V2()
            r1 = r0 & 192(0xc0, float:2.69E-43)
            if (r1 == r5) goto L63
            r1 = r0 & 255(0xff, float:3.57E-43)
            r6.s2(r1)
        L63:
            int r7 = r7 << 6
            r0 = r0 & 63
            r7 = r7 | r0
        L68:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: l9.h.U1(int):int");
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public com.fasterxml.jackson.core.c V() {
        Object k10 = this.f47047c.k();
        if (this.f47071b == JsonToken.FIELD_NAME) {
            return new com.fasterxml.jackson.core.c(k10, (this.P - 1) + this.f47051g, -1L, this.Q, this.R);
        }
        return new com.fasterxml.jackson.core.c(k10, this.f47054j - 1, -1L, this.f47055k, this.f47056l);
    }

    protected final String X2(int[] iArr, int i10, int i11, int i12, int i13) {
        int[] iArr2 = W;
        while (true) {
            if (iArr2[i12] != 0) {
                if (i12 == 34) {
                    break;
                }
                if (i12 != 92) {
                    b1(i12, "name");
                } else {
                    i12 = s1();
                }
                if (i12 > 127) {
                    int i14 = 0;
                    if (i13 >= 4) {
                        if (i10 >= iArr.length) {
                            iArr = U2(iArr, iArr.length);
                            this.M = iArr;
                        }
                        iArr[i10] = i11;
                        i10++;
                        i11 = 0;
                        i13 = 0;
                    }
                    if (i12 < 2048) {
                        i11 = (i11 << 8) | (i12 >> 6) | 192;
                        i13++;
                    } else {
                        int i15 = (i11 << 8) | (i12 >> 12) | 224;
                        int i16 = i13 + 1;
                        if (i16 >= 4) {
                            if (i10 >= iArr.length) {
                                iArr = U2(iArr, iArr.length);
                                this.M = iArr;
                            }
                            iArr[i10] = i15;
                            i10++;
                            i16 = 0;
                        } else {
                            i14 = i15;
                        }
                        i11 = (i14 << 8) | ((i12 >> 6) & 63) | 128;
                        i13 = i16 + 1;
                    }
                    i12 = (i12 & 63) | 128;
                }
            }
            if (i13 < 4) {
                i13++;
                i11 = (i11 << 8) | i12;
            } else {
                if (i10 >= iArr.length) {
                    iArr = U2(iArr, iArr.length);
                    this.M = iArr;
                }
                iArr[i10] = i11;
                i11 = i12;
                i10++;
                i13 = 1;
            }
            if (this.f47049e >= this.f47050f && !G1()) {
                I0(" in field name");
            }
            byte[] bArr = this.T;
            int i17 = this.f47049e;
            this.f47049e = i17 + 1;
            i12 = bArr[i17] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        }
        if (i13 > 0) {
            if (i10 >= iArr.length) {
                iArr = U2(iArr, iArr.length);
                this.M = iArr;
            }
            iArr[i10] = W2(i11, i13);
            i10++;
        }
        String y10 = this.L.y(iArr, i10);
        if (y10 == null) {
            return P2(iArr, i10, i13);
        }
        return y10;
    }

    protected final String Y2(int i10, int i11, int i12) {
        int[] iArr = this.M;
        iArr[0] = this.O;
        iArr[1] = i11;
        iArr[2] = i12;
        byte[] bArr = this.T;
        int[] iArr2 = W;
        int i13 = i10;
        int i14 = 3;
        while (true) {
            int i15 = this.f47049e;
            if (i15 + 4 <= this.f47050f) {
                int i16 = i15 + 1;
                this.f47049e = i16;
                int i17 = bArr[i15] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                if (iArr2[i17] != 0) {
                    if (i17 == 34) {
                        return T2(this.M, i14, i13, 1);
                    }
                    return X2(this.M, i14, i13, i17, 1);
                }
                int i18 = (i13 << 8) | i17;
                int i19 = i16 + 1;
                this.f47049e = i19;
                int i20 = bArr[i16] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                if (iArr2[i20] != 0) {
                    if (i20 == 34) {
                        return T2(this.M, i14, i18, 2);
                    }
                    return X2(this.M, i14, i18, i20, 2);
                }
                int i21 = (i18 << 8) | i20;
                int i22 = i19 + 1;
                this.f47049e = i22;
                int i23 = bArr[i19] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                if (iArr2[i23] != 0) {
                    if (i23 == 34) {
                        return T2(this.M, i14, i21, 3);
                    }
                    return X2(this.M, i14, i21, i23, 3);
                }
                int i24 = (i21 << 8) | i23;
                this.f47049e = i22 + 1;
                int i25 = bArr[i22] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                if (iArr2[i25] != 0) {
                    if (i25 == 34) {
                        return T2(this.M, i14, i24, 4);
                    }
                    return X2(this.M, i14, i24, i25, 4);
                }
                int[] iArr3 = this.M;
                if (i14 >= iArr3.length) {
                    this.M = U2(iArr3, i14);
                }
                this.M[i14] = i24;
                i13 = i25;
                i14++;
            } else {
                return X2(this.M, i14, 0, i13, 0);
            }
        }
    }

    protected String Z1() {
        int i10 = this.f47049e;
        if (i10 >= this.f47050f) {
            H1();
            i10 = this.f47049e;
        }
        char[] i11 = this.f47059o.i();
        int[] iArr = V;
        int min = Math.min(this.f47050f, i11.length + i10);
        byte[] bArr = this.T;
        int i12 = 0;
        while (true) {
            if (i10 >= min) {
                break;
            }
            int i13 = bArr[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            if (iArr[i13] != 0) {
                if (i13 == 34) {
                    this.f47049e = i10 + 1;
                    return this.f47059o.w(i12);
                }
            } else {
                i10++;
                i11[i12] = (char) i13;
                i12++;
            }
        }
        this.f47049e = i10;
        a2(i11, i12);
        return this.f47059o.h();
    }

    protected final String Z2(int i10) {
        byte[] bArr = this.T;
        int[] iArr = W;
        int i11 = this.f47049e;
        int i12 = i11 + 1;
        this.f47049e = i12;
        int i13 = bArr[i11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (iArr[i13] != 0) {
            if (i13 == 34) {
                return R2(this.O, i10, 1);
            }
            return c3(this.O, i10, i13, 1);
        }
        int i14 = (i10 << 8) | i13;
        int i15 = i12 + 1;
        this.f47049e = i15;
        int i16 = bArr[i12] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (iArr[i16] != 0) {
            if (i16 == 34) {
                return R2(this.O, i14, 2);
            }
            return c3(this.O, i14, i16, 2);
        }
        int i17 = (i14 << 8) | i16;
        int i18 = i15 + 1;
        this.f47049e = i18;
        int i19 = bArr[i15] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (iArr[i19] != 0) {
            if (i19 == 34) {
                return R2(this.O, i17, 3);
            }
            return c3(this.O, i17, i19, 3);
        }
        int i20 = (i17 << 8) | i19;
        this.f47049e = i18 + 1;
        int i21 = bArr[i18] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (iArr[i21] != 0) {
            if (i21 == 34) {
                return R2(this.O, i20, 4);
            }
            return c3(this.O, i20, i21, 4);
        }
        return a3(i21, i20);
    }

    protected final String a3(int i10, int i11) {
        byte[] bArr = this.T;
        int[] iArr = W;
        int i12 = this.f47049e;
        int i13 = i12 + 1;
        this.f47049e = i13;
        int i14 = bArr[i12] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (iArr[i14] != 0) {
            if (i14 == 34) {
                return S2(this.O, i11, i10, 1);
            }
            return d3(this.O, i11, i10, i14, 1);
        }
        int i15 = (i10 << 8) | i14;
        int i16 = i13 + 1;
        this.f47049e = i16;
        int i17 = bArr[i13] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (iArr[i17] != 0) {
            if (i17 == 34) {
                return S2(this.O, i11, i15, 2);
            }
            return d3(this.O, i11, i15, i17, 2);
        }
        int i18 = (i15 << 8) | i17;
        int i19 = i16 + 1;
        this.f47049e = i19;
        int i20 = bArr[i16] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (iArr[i20] != 0) {
            if (i20 == 34) {
                return S2(this.O, i11, i18, 3);
            }
            return d3(this.O, i11, i18, i20, 3);
        }
        int i21 = (i18 << 8) | i20;
        this.f47049e = i19 + 1;
        int i22 = bArr[i19] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (iArr[i22] != 0) {
            if (i22 == 34) {
                return S2(this.O, i11, i21, 4);
            }
            return d3(this.O, i11, i21, i22, 4);
        }
        return Y2(i22, i11, i21);
    }

    protected final String b2(JsonToken jsonToken) {
        if (jsonToken == null) {
            return null;
        }
        int id2 = jsonToken.id();
        if (id2 != 5) {
            if (id2 != 6 && id2 != 7 && id2 != 8) {
                return jsonToken.asString();
            }
            return this.f47059o.h();
        }
        return this.f47057m.m();
    }

    @Override // j9.c, com.fasterxml.jackson.core.JsonParser
    public JsonToken c0() {
        JsonToken n22;
        JsonToken jsonToken = this.f47071b;
        JsonToken jsonToken2 = JsonToken.FIELD_NAME;
        if (jsonToken == jsonToken2) {
            return i2();
        }
        this.f47064t = 0;
        if (this.N) {
            C2();
        }
        int I2 = I2();
        if (I2 < 0) {
            close();
            this.f47071b = null;
            return null;
        }
        this.f47063s = null;
        if (I2 == 93) {
            L2();
            if (!this.f47057m.d()) {
                A1(I2, '}');
            }
            this.f47057m = this.f47057m.h();
            JsonToken jsonToken3 = JsonToken.END_ARRAY;
            this.f47071b = jsonToken3;
            return jsonToken3;
        } else if (I2 == 125) {
            L2();
            if (!this.f47057m.e()) {
                A1(I2, ']');
            }
            this.f47057m = this.f47057m.h();
            JsonToken jsonToken4 = JsonToken.END_OBJECT;
            this.f47071b = jsonToken4;
            return jsonToken4;
        } else {
            if (this.f47057m.l()) {
                if (I2 != 44) {
                    X0(I2, "was expecting comma to separate " + this.f47057m.c() + " entries");
                }
                I2 = G2();
            }
            if (!this.f47057m.e()) {
                L2();
                return j2(I2);
            }
            M2();
            this.f47057m.q(m2(I2));
            this.f47071b = jsonToken2;
            int y22 = y2();
            L2();
            if (y22 == 34) {
                this.N = true;
                this.f47058n = JsonToken.VALUE_STRING;
                return this.f47071b;
            }
            if (y22 != 45) {
                if (y22 != 91) {
                    if (y22 != 102) {
                        if (y22 != 110) {
                            if (y22 != 116) {
                                if (y22 != 123) {
                                    switch (y22) {
                                        case 48:
                                        case 49:
                                        case 50:
                                        case 51:
                                        case 52:
                                        case 53:
                                        case 54:
                                        case 55:
                                        case 56:
                                        case 57:
                                            n22 = p2(y22);
                                            break;
                                        default:
                                            n22 = f2(y22);
                                            break;
                                    }
                                } else {
                                    n22 = JsonToken.START_OBJECT;
                                }
                            } else {
                                g2("true", 1);
                                n22 = JsonToken.VALUE_TRUE;
                            }
                        } else {
                            g2("null", 1);
                            n22 = JsonToken.VALUE_NULL;
                        }
                    } else {
                        g2(TelemetryEventStrings.Value.FALSE, 1);
                        n22 = JsonToken.VALUE_FALSE;
                    }
                } else {
                    n22 = JsonToken.START_ARRAY;
                }
            } else {
                n22 = n2();
            }
            this.f47058n = n22;
            return this.f47071b;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0045, code lost:
        if (r6 != 39) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
        r10.f47059o.x(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004e, code lost:
        return com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004f, code lost:
        r5 = r1[r6];
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0052, code lost:
        if (r5 == 1) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0055, code lost:
        if (r5 == 2) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0058, code lost:
        if (r5 == 3) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005b, code lost:
        if (r5 == 4) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005f, code lost:
        if (r6 >= 32) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0061, code lost:
        b1(r6, "string value");
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0066, code lost:
        q2(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x006a, code lost:
        r5 = Y1(r6);
        r6 = r4 + 1;
        r0[r4] = (char) ((r5 >> 10) | 55296);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007a, code lost:
        if (r6 < r0.length) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x007c, code lost:
        r0 = r10.f47059o.l();
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0084, code lost:
        r4 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0085, code lost:
        r6 = 56320 | (r5 & 1023);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x008f, code lost:
        if ((r10.f47050f - r7) < 2) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0091, code lost:
        r6 = X1(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0096, code lost:
        r6 = W1(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x009b, code lost:
        r6 = V1(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a0, code lost:
        if (r6 == 39) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a2, code lost:
        r6 = s1();
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a7, code lost:
        if (r4 < r0.length) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a9, code lost:
        r0 = r10.f47059o.l();
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b0, code lost:
        r0[r4] = (char) r6;
        r4 = r4 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected com.fasterxml.jackson.core.JsonToken c2() {
        /*
            r10 = this;
            n9.f r0 = r10.f47059o
            char[] r0 = r0.i()
            int[] r1 = l9.h.V
            byte[] r2 = r10.T
            r3 = 0
            r4 = r3
        Lc:
            int r5 = r10.f47049e
            int r6 = r10.f47050f
            if (r5 < r6) goto L15
            r10.H1()
        L15:
            int r5 = r0.length
            if (r4 < r5) goto L1f
            n9.f r0 = r10.f47059o
            char[] r0 = r0.l()
            r4 = r3
        L1f:
            int r5 = r10.f47050f
            int r6 = r10.f47049e
            int r7 = r0.length
            int r7 = r7 - r4
            int r6 = r6 + r7
            if (r6 >= r5) goto L29
            r5 = r6
        L29:
            int r6 = r10.f47049e
            if (r6 >= r5) goto Lc
            int r7 = r6 + 1
            r10.f47049e = r7
            r6 = r2[r6]
            r6 = r6 & 255(0xff, float:3.57E-43)
            r8 = 39
            if (r6 == r8) goto L45
            r9 = r1[r6]
            if (r9 == 0) goto L3e
            goto L45
        L3e:
            int r7 = r4 + 1
            char r6 = (char) r6
            r0[r4] = r6
            r4 = r7
            goto L29
        L45:
            if (r6 != r8) goto L4f
            n9.f r0 = r10.f47059o
            r0.x(r4)
            com.fasterxml.jackson.core.JsonToken r0 = com.fasterxml.jackson.core.JsonToken.VALUE_STRING
            return r0
        L4f:
            r5 = r1[r6]
            r9 = 1
            if (r5 == r9) goto La0
            r8 = 2
            if (r5 == r8) goto L9b
            r9 = 3
            if (r5 == r9) goto L8c
            r7 = 4
            if (r5 == r7) goto L6a
            r5 = 32
            if (r6 >= r5) goto L66
            java.lang.String r5 = "string value"
            r10.b1(r6, r5)
        L66:
            r10.q2(r6)
            goto La6
        L6a:
            int r5 = r10.Y1(r6)
            int r6 = r4 + 1
            int r7 = r5 >> 10
            r8 = 55296(0xd800, float:7.7486E-41)
            r7 = r7 | r8
            char r7 = (char) r7
            r0[r4] = r7
            int r4 = r0.length
            if (r6 < r4) goto L84
            n9.f r0 = r10.f47059o
            char[] r0 = r0.l()
            r4 = r3
            goto L85
        L84:
            r4 = r6
        L85:
            r5 = r5 & 1023(0x3ff, float:1.434E-42)
            r6 = 56320(0xdc00, float:7.8921E-41)
            r6 = r6 | r5
            goto La6
        L8c:
            int r5 = r10.f47050f
            int r5 = r5 - r7
            if (r5 < r8) goto L96
            int r6 = r10.X1(r6)
            goto La6
        L96:
            int r6 = r10.W1(r6)
            goto La6
        L9b:
            int r6 = r10.V1(r6)
            goto La6
        La0:
            if (r6 == r8) goto La6
            char r6 = r10.s1()
        La6:
            int r5 = r0.length
            if (r4 < r5) goto Lb0
            n9.f r0 = r10.f47059o
            char[] r0 = r0.l()
            r4 = r3
        Lb0:
            int r5 = r4 + 1
            char r6 = (char) r6
            r0[r4] = r6
            r4 = r5
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: l9.h.c2():com.fasterxml.jackson.core.JsonToken");
    }

    protected JsonToken d2(int i10, boolean z10) {
        String str;
        double d10;
        while (i10 == 73) {
            if (this.f47049e >= this.f47050f && !G1()) {
                R0();
            }
            byte[] bArr = this.T;
            int i11 = this.f47049e;
            this.f47049e = i11 + 1;
            i10 = bArr[i11];
            if (i10 == 78) {
                if (z10) {
                    str = "-INF";
                } else {
                    str = "+INF";
                }
            } else if (i10 != 110) {
                break;
            } else if (z10) {
                str = "-Infinity";
            } else {
                str = "+Infinity";
            }
            g2(str, 3);
            if (a0(JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS)) {
                if (z10) {
                    d10 = Double.NEGATIVE_INFINITY;
                } else {
                    d10 = Double.POSITIVE_INFINITY;
                }
                return P1(str, d10);
            }
            C0("Non-standard token '" + str + "': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow");
        }
        N1(i10, "expected digit (0-9) to follow minus sign, for valid numeric value");
        return null;
    }

    protected String e2(int i10) {
        if (i10 == 39 && a0(JsonParser.Feature.ALLOW_SINGLE_QUOTES)) {
            return k2();
        }
        if (!a0(JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES)) {
            X0((char) U1(i10), "was expecting double-quote to start field name");
        }
        int[] j10 = k9.a.j();
        if (j10[i10] != 0) {
            X0(i10, "was expecting either valid name character (for unquoted name) or double-quote (for quoted) to start field name");
        }
        int[] iArr = this.M;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            if (i11 < 4) {
                i11++;
                i13 = i10 | (i13 << 8);
            } else {
                if (i12 >= iArr.length) {
                    iArr = U2(iArr, iArr.length);
                    this.M = iArr;
                }
                iArr[i12] = i13;
                i13 = i10;
                i12++;
                i11 = 1;
            }
            if (this.f47049e >= this.f47050f && !G1()) {
                I0(" in field name");
            }
            byte[] bArr = this.T;
            int i14 = this.f47049e;
            i10 = bArr[i14] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            if (j10[i10] != 0) {
                break;
            }
            this.f47049e = i14 + 1;
        }
        if (i11 > 0) {
            if (i12 >= iArr.length) {
                int[] U2 = U2(iArr, iArr.length);
                this.M = U2;
                iArr = U2;
            }
            iArr[i12] = i13;
            i12++;
        }
        String y10 = this.L.y(iArr, i12);
        if (y10 == null) {
            return P2(iArr, i12, i11);
        }
        return y10;
    }

    protected String e3() {
        if (this.f47049e >= this.f47050f && !G1()) {
            I0(": was expecting closing '\"' for name");
        }
        byte[] bArr = this.T;
        int i10 = this.f47049e;
        this.f47049e = i10 + 1;
        int i11 = bArr[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (i11 == 34) {
            return "";
        }
        return X2(this.M, 0, 0, i11, 0);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public byte[] f(com.fasterxml.jackson.core.a aVar) {
        JsonToken jsonToken = this.f47071b;
        if (jsonToken != JsonToken.VALUE_STRING && (jsonToken != JsonToken.VALUE_EMBEDDED_OBJECT || this.f47063s == null)) {
            C0("Current token (" + this.f47071b + ") not VALUE_STRING or VALUE_EMBEDDED_OBJECT, can not access as binary");
        }
        if (this.N) {
            try {
                this.f47063s = T1(aVar);
                this.N = false;
            } catch (IllegalArgumentException e10) {
                throw b("Failed to decode VALUE_STRING as base64 (" + aVar + "): " + e10.getMessage());
            }
        } else if (this.f47063s == null) {
            n9.b u12 = u1();
            q0(T(), u12, aVar);
            this.f47063s = u12.r();
        }
        return this.f47063s;
    }

    @Override // j9.b
    protected void f1() {
        if (this.S != null) {
            if (this.f47047c.l() || a0(JsonParser.Feature.AUTO_CLOSE_SOURCE)) {
                this.S.close();
            }
            this.S = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected com.fasterxml.jackson.core.JsonToken f2(int r4) {
        /*
            r3 = this;
            r0 = 39
            if (r4 == r0) goto L75
            r0 = 43
            if (r4 == r0) goto L54
            r0 = 73
            r1 = 1
            if (r4 == r0) goto L3a
            r0 = 78
            if (r4 == r0) goto L20
            r0 = 93
            if (r4 == r0) goto L1a
            r0 = 125(0x7d, float:1.75E-43)
            if (r4 == r0) goto L1a
            goto L82
        L1a:
            java.lang.String r0 = "expected a value"
            r3.X0(r4, r0)
            goto L75
        L20:
            java.lang.String r0 = "NaN"
            r3.g2(r0, r1)
            com.fasterxml.jackson.core.JsonParser$Feature r1 = com.fasterxml.jackson.core.JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS
            boolean r1 = r3.a0(r1)
            if (r1 == 0) goto L34
            r1 = 9221120237041090560(0x7ff8000000000000, double:NaN)
            com.fasterxml.jackson.core.JsonToken r4 = r3.P1(r0, r1)
            return r4
        L34:
            java.lang.String r0 = "Non-standard token 'NaN': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow"
            r3.C0(r0)
            goto L82
        L3a:
            java.lang.String r0 = "Infinity"
            r3.g2(r0, r1)
            com.fasterxml.jackson.core.JsonParser$Feature r1 = com.fasterxml.jackson.core.JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS
            boolean r1 = r3.a0(r1)
            if (r1 == 0) goto L4e
            r1 = 9218868437227405312(0x7ff0000000000000, double:Infinity)
            com.fasterxml.jackson.core.JsonToken r4 = r3.P1(r0, r1)
            return r4
        L4e:
            java.lang.String r0 = "Non-standard token 'Infinity': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow"
            r3.C0(r0)
            goto L82
        L54:
            int r4 = r3.f47049e
            int r0 = r3.f47050f
            if (r4 < r0) goto L63
            boolean r4 = r3.G1()
            if (r4 != 0) goto L63
            r3.R0()
        L63:
            byte[] r4 = r3.T
            int r0 = r3.f47049e
            int r1 = r0 + 1
            r3.f47049e = r1
            r4 = r4[r0]
            r4 = r4 & 255(0xff, float:3.57E-43)
            r0 = 0
            com.fasterxml.jackson.core.JsonToken r4 = r3.d2(r4, r0)
            return r4
        L75:
            com.fasterxml.jackson.core.JsonParser$Feature r0 = com.fasterxml.jackson.core.JsonParser.Feature.ALLOW_SINGLE_QUOTES
            boolean r0 = r3.a0(r0)
            if (r0 == 0) goto L82
            com.fasterxml.jackson.core.JsonToken r4 = r3.c2()
            return r4
        L82:
            boolean r0 = java.lang.Character.isJavaIdentifierStart(r4)
            if (r0 == 0) goto L9f
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = ""
            r0.append(r1)
            char r1 = (char) r4
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "('true', 'false' or 'null')"
            r3.v2(r0, r1)
        L9f:
            java.lang.String r0 = "expected a valid value (number, String, array, object, 'true', 'false' or 'null')"
            r3.X0(r4, r0)
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: l9.h.f2(int):com.fasterxml.jackson.core.JsonToken");
    }

    protected final void g2(String str, int i10) {
        int i11;
        int length = str.length();
        if (this.f47049e + length >= this.f47050f) {
            h2(str, i10);
            return;
        }
        do {
            if (this.T[this.f47049e] != str.charAt(i10)) {
                u2(str.substring(0, i10));
            }
            i11 = this.f47049e + 1;
            this.f47049e = i11;
            i10++;
        } while (i10 < length);
        int i12 = this.T[i11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (i12 >= 48 && i12 != 93 && i12 != 125) {
            S1(str, i10, i12);
        }
    }

    protected String k2() {
        if (this.f47049e >= this.f47050f && !G1()) {
            I0(": was expecting closing ''' for name");
        }
        byte[] bArr = this.T;
        int i10 = this.f47049e;
        this.f47049e = i10 + 1;
        int i11 = bArr[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (i11 == 39) {
            return "";
        }
        int[] iArr = this.M;
        int[] iArr2 = W;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (i11 != 39) {
            if (i11 != 34 && iArr2[i11] != 0) {
                if (i11 != 92) {
                    b1(i11, "name");
                } else {
                    i11 = s1();
                }
                if (i11 > 127) {
                    if (i12 >= 4) {
                        if (i13 >= iArr.length) {
                            iArr = U2(iArr, iArr.length);
                            this.M = iArr;
                        }
                        iArr[i13] = i14;
                        i14 = 0;
                        i13++;
                        i12 = 0;
                    }
                    if (i11 < 2048) {
                        i14 = (i14 << 8) | (i11 >> 6) | 192;
                        i12++;
                    } else {
                        int i15 = (i14 << 8) | (i11 >> 12) | 224;
                        int i16 = i12 + 1;
                        if (i16 >= 4) {
                            if (i13 >= iArr.length) {
                                iArr = U2(iArr, iArr.length);
                                this.M = iArr;
                            }
                            iArr[i13] = i15;
                            i15 = 0;
                            i13++;
                            i16 = 0;
                        }
                        i14 = (i15 << 8) | ((i11 >> 6) & 63) | 128;
                        i12 = i16 + 1;
                    }
                    i11 = (i11 & 63) | 128;
                }
            }
            if (i12 < 4) {
                i12++;
                i14 = i11 | (i14 << 8);
            } else {
                if (i13 >= iArr.length) {
                    iArr = U2(iArr, iArr.length);
                    this.M = iArr;
                }
                iArr[i13] = i14;
                i14 = i11;
                i13++;
                i12 = 1;
            }
            if (this.f47049e >= this.f47050f && !G1()) {
                I0(" in field name");
            }
            byte[] bArr2 = this.T;
            int i17 = this.f47049e;
            this.f47049e = i17 + 1;
            i11 = bArr2[i17] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        }
        if (i12 > 0) {
            if (i13 >= iArr.length) {
                int[] U2 = U2(iArr, iArr.length);
                this.M = U2;
                iArr = U2;
            }
            iArr[i13] = W2(i14, i12);
            i13++;
        }
        String y10 = this.L.y(iArr, i13);
        if (y10 == null) {
            return P2(iArr, i13, i12);
        }
        return y10;
    }

    protected final String m2(int i10) {
        if (i10 != 34) {
            return e2(i10);
        }
        int i11 = this.f47049e;
        if (i11 + 13 > this.f47050f) {
            return e3();
        }
        byte[] bArr = this.T;
        int[] iArr = W;
        int i12 = i11 + 1;
        this.f47049e = i12;
        int i13 = bArr[i11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (iArr[i13] == 0) {
            int i14 = i12 + 1;
            this.f47049e = i14;
            int i15 = bArr[i12] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            if (iArr[i15] == 0) {
                int i16 = (i13 << 8) | i15;
                int i17 = i14 + 1;
                this.f47049e = i17;
                int i18 = bArr[i14] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                if (iArr[i18] == 0) {
                    int i19 = (i16 << 8) | i18;
                    int i20 = i17 + 1;
                    this.f47049e = i20;
                    int i21 = bArr[i17] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                    if (iArr[i21] == 0) {
                        int i22 = (i19 << 8) | i21;
                        this.f47049e = i20 + 1;
                        int i23 = bArr[i20] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                        if (iArr[i23] == 0) {
                            this.O = i22;
                            return Z2(i23);
                        } else if (i23 == 34) {
                            return Q2(i22, 4);
                        } else {
                            return b3(i22, i23, 4);
                        }
                    } else if (i21 == 34) {
                        return Q2(i19, 3);
                    } else {
                        return b3(i19, i21, 3);
                    }
                } else if (i18 == 34) {
                    return Q2(i16, 2);
                } else {
                    return b3(i16, i18, 2);
                }
            } else if (i15 == 34) {
                return Q2(i13, 1);
            } else {
                return b3(i13, i15, 1);
            }
        } else if (i13 == 34) {
            return "";
        } else {
            return b3(0, i13, 0);
        }
    }

    protected JsonToken n2() {
        int i10;
        int i11;
        char[] i12 = this.f47059o.i();
        i12[0] = '-';
        if (this.f47049e >= this.f47050f) {
            H1();
        }
        byte[] bArr = this.T;
        int i13 = this.f47049e;
        this.f47049e = i13 + 1;
        int i14 = bArr[i13] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (i14 >= 48 && i14 <= 57) {
            if (i14 == 48) {
                i14 = N2();
            }
            i12[1] = (char) i14;
            int i15 = 2;
            int length = (this.f47049e + i12.length) - 2;
            int i16 = this.f47050f;
            if (length > i16) {
                length = i16;
            }
            int i17 = 1;
            while (true) {
                int i18 = this.f47049e;
                if (i18 >= length) {
                    return o2(i12, i15, true, i17);
                }
                byte[] bArr2 = this.T;
                i10 = i18 + 1;
                this.f47049e = i10;
                i11 = bArr2[i18] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                if (i11 < 48 || i11 > 57) {
                    break;
                }
                i17++;
                i12[i15] = (char) i11;
                i15++;
            }
            if (i11 != 46 && i11 != 101 && i11 != 69) {
                this.f47049e = i10 - 1;
                this.f47059o.x(i15);
                if (this.f47057m.f()) {
                    O2(i11);
                }
                return R1(true, i17);
            }
            return l2(i12, i15, i11, true, i17);
        }
        return d2(i14, true);
    }

    protected JsonToken p2(int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        char[] i15 = this.f47059o.i();
        if (i10 == 48) {
            i10 = N2();
        }
        i15[0] = (char) i10;
        int length = (this.f47049e + i15.length) - 1;
        int i16 = this.f47050f;
        if (length > i16) {
            i12 = 1;
            length = i16;
            i11 = 1;
        } else {
            i11 = 1;
            i12 = 1;
        }
        while (true) {
            int i17 = this.f47049e;
            if (i17 >= length) {
                return o2(i15, i11, false, i12);
            }
            byte[] bArr = this.T;
            i13 = i17 + 1;
            this.f47049e = i13;
            i14 = bArr[i17] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            if (i14 < 48 || i14 > 57) {
                break;
            }
            i12++;
            i15[i11] = (char) i14;
            i11++;
        }
        if (i14 != 46 && i14 != 101 && i14 != 69) {
            this.f47049e = i13 - 1;
            this.f47059o.x(i11);
            if (this.f47057m.f()) {
                O2(i14);
            }
            return R1(false, i12);
        }
        return l2(i15, i11, i14, false, i12);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public com.fasterxml.jackson.core.c q() {
        return new com.fasterxml.jackson.core.c(this.f47047c.k(), this.f47051g + this.f47049e, -1L, this.f47052h, (this.f47049e - this.f47053i) + 1);
    }

    protected void q2(int i10) {
        if (i10 < 32) {
            a1(i10);
        }
        r2(i10);
    }

    protected void r2(int i10) {
        C0("Invalid UTF-8 start byte 0x" + Integer.toHexString(i10));
    }

    @Override // j9.b
    protected char s1() {
        if (this.f47049e >= this.f47050f && !G1()) {
            I0(" in character escape sequence");
        }
        byte[] bArr = this.T;
        int i10 = this.f47049e;
        this.f47049e = i10 + 1;
        byte b10 = bArr[i10];
        if (b10 != 34 && b10 != 47 && b10 != 92) {
            if (b10 != 98) {
                if (b10 != 102) {
                    if (b10 != 110) {
                        if (b10 != 114) {
                            if (b10 != 116) {
                                if (b10 != 117) {
                                    return B0((char) U1(b10));
                                }
                                int i11 = 0;
                                for (int i12 = 0; i12 < 4; i12++) {
                                    if (this.f47049e >= this.f47050f && !G1()) {
                                        I0(" in character escape sequence");
                                    }
                                    byte[] bArr2 = this.T;
                                    int i13 = this.f47049e;
                                    this.f47049e = i13 + 1;
                                    byte b11 = bArr2[i13];
                                    int b12 = k9.a.b(b11);
                                    if (b12 < 0) {
                                        X0(b11, "expected a hex-digit for character escape sequence");
                                    }
                                    i11 = (i11 << 4) | b12;
                                }
                                return (char) i11;
                            }
                            return '\t';
                        }
                        return '\r';
                    }
                    return '\n';
                }
                return '\f';
            }
            return '\b';
        }
        return (char) b10;
    }

    protected void s2(int i10) {
        C0("Invalid UTF-8 middle byte 0x" + Integer.toHexString(i10));
    }

    protected void t2(int i10, int i11) {
        this.f47049e = i11;
        s2(i10);
    }

    protected void u2(String str) {
        v2(str, "'null', 'true', 'false' or NaN");
    }

    protected void v2(String str, String str2) {
        StringBuilder sb2 = new StringBuilder(str);
        while (true) {
            if (this.f47049e >= this.f47050f && !G1()) {
                break;
            }
            byte[] bArr = this.T;
            int i10 = this.f47049e;
            this.f47049e = i10 + 1;
            char U1 = (char) U1(bArr[i10]);
            if (!Character.isJavaIdentifierPart(U1)) {
                break;
            }
            sb2.append(U1);
        }
        C0("Unrecognized token '" + sb2.toString() + "': was expecting " + str2);
    }

    protected final void x2() {
        if (this.f47049e < this.f47050f || G1()) {
            byte[] bArr = this.T;
            int i10 = this.f47049e;
            if (bArr[i10] == 10) {
                this.f47049e = i10 + 1;
            }
        }
        this.f47052h++;
        this.f47053i = this.f47049e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // j9.b
    public void z1() {
        byte[] bArr;
        super.z1();
        this.L.F();
        if (this.U && (bArr = this.T) != null) {
            this.T = n9.b.f49182f;
            this.f47047c.o(bArr);
        }
    }
}
