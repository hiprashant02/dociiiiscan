package l9;

import com.fasterxml.jackson.core.JsonGenerator;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: WriterBasedJsonGenerator.java */
/* loaded from: classes2.dex */
public final class i extends c {

    /* renamed from: z  reason: collision with root package name */
    protected static final char[] f48445z = k9.a.d();

    /* renamed from: s  reason: collision with root package name */
    protected final Writer f48446s;

    /* renamed from: t  reason: collision with root package name */
    protected char[] f48447t;

    /* renamed from: u  reason: collision with root package name */
    protected int f48448u;

    /* renamed from: v  reason: collision with root package name */
    protected int f48449v;

    /* renamed from: w  reason: collision with root package name */
    protected int f48450w;

    /* renamed from: x  reason: collision with root package name */
    protected char[] f48451x;

    /* renamed from: y  reason: collision with root package name */
    protected com.fasterxml.jackson.core.g f48452y;

    public i(k9.b bVar, int i10, com.fasterxml.jackson.core.e eVar, Writer writer) {
        super(bVar, i10, eVar);
        this.f48446s = writer;
        char[] d10 = bVar.d();
        this.f48447t = d10;
        this.f48450w = d10.length;
    }

    private void A1(String str) {
        if (this.f48449v >= this.f48450w) {
            e1();
        }
        char[] cArr = this.f48447t;
        int i10 = this.f48449v;
        this.f48449v = i10 + 1;
        cArr[i10] = '\"';
        q0(str);
        if (this.f48449v >= this.f48450w) {
            e1();
        }
        char[] cArr2 = this.f48447t;
        int i11 = this.f48449v;
        this.f48449v = i11 + 1;
        cArr2[i11] = '\"';
    }

    private void B1(int i10) {
        char[] cArr;
        char c10;
        int[] iArr = this.f48420n;
        int length = iArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < i10) {
            do {
                cArr = this.f48447t;
                c10 = cArr[i11];
                if (c10 < length && iArr[c10] != 0) {
                    break;
                }
                i11++;
            } while (i11 < i10);
            int i13 = i11 - i12;
            if (i13 > 0) {
                this.f48446s.write(cArr, i12, i13);
                if (i11 >= i10) {
                    return;
                }
            }
            i11++;
            i12 = f1(this.f48447t, i11, i10, c10, iArr[c10]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0021 A[EDGE_INSN: B:26:0x0021->B:13:0x0021 ?: BREAK  , SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void C1(int r13, int r14) {
        /*
            r12 = this;
            int[] r0 = r12.f48420n
            int r1 = r0.length
            int r2 = r14 + 1
            int r1 = java.lang.Math.min(r1, r2)
            r2 = 0
            r3 = r2
            r4 = r3
        Lc:
            if (r2 >= r13) goto L3a
        Le:
            char[] r5 = r12.f48447t
            char r10 = r5[r2]
            if (r10 >= r1) goto L19
            r4 = r0[r10]
            if (r4 == 0) goto L1d
            goto L21
        L19:
            if (r10 <= r14) goto L1d
            r4 = -1
            goto L21
        L1d:
            int r2 = r2 + 1
            if (r2 < r13) goto Le
        L21:
            int r6 = r2 - r3
            if (r6 <= 0) goto L2d
            java.io.Writer r7 = r12.f48446s
            r7.write(r5, r3, r6)
            if (r2 < r13) goto L2d
            goto L3a
        L2d:
            int r2 = r2 + 1
            char[] r7 = r12.f48447t
            r6 = r12
            r8 = r2
            r9 = r13
            r11 = r4
            int r3 = r6.f1(r7, r8, r9, r10, r11)
            goto Lc
        L3a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: l9.i.C1(int, int):void");
    }

    private void D1(String str) {
        int length = str.length();
        int i10 = this.f48450w;
        if (length > i10) {
            v1(str);
            return;
        }
        if (this.f48449v + length > i10) {
            e1();
        }
        str.getChars(0, length, this.f48447t, this.f48449v);
        int i11 = this.f48421o;
        if (i11 != 0) {
            F1(length, i11);
        } else {
            E1(length);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0019, code lost:
        if (r3 <= 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001b, code lost:
        r6.f48446s.write(r2, r4, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0020, code lost:
        r2 = r6.f48447t;
        r3 = r6.f48449v;
        r6.f48449v = r3 + 1;
        r2 = r2[r3];
        k1(r2, r7[r2]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0016, code lost:
        r4 = r6.f48448u;
        r3 = r3 - r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void E1(int r7) {
        /*
            r6 = this;
            int r0 = r6.f48449v
            int r0 = r0 + r7
            int[] r7 = r6.f48420n
            int r1 = r7.length
        L6:
            int r2 = r6.f48449v
            if (r2 >= r0) goto L36
        La:
            char[] r2 = r6.f48447t
            int r3 = r6.f48449v
            char r4 = r2[r3]
            if (r4 >= r1) goto L30
            r4 = r7[r4]
            if (r4 == 0) goto L30
            int r4 = r6.f48448u
            int r3 = r3 - r4
            if (r3 <= 0) goto L20
            java.io.Writer r5 = r6.f48446s
            r5.write(r2, r4, r3)
        L20:
            char[] r2 = r6.f48447t
            int r3 = r6.f48449v
            int r4 = r3 + 1
            r6.f48449v = r4
            char r2 = r2[r3]
            r3 = r7[r2]
            r6.k1(r2, r3)
            goto L6
        L30:
            int r3 = r3 + 1
            r6.f48449v = r3
            if (r3 < r0) goto La
        L36:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: l9.i.E1(int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void F1(int r9, int r10) {
        /*
            r8 = this;
            int r0 = r8.f48449v
            int r0 = r0 + r9
            int[] r9 = r8.f48420n
            int r1 = r9.length
            int r2 = r10 + 1
            int r1 = java.lang.Math.min(r1, r2)
        Lc:
            int r2 = r8.f48449v
            if (r2 >= r0) goto L3a
        L10:
            char[] r2 = r8.f48447t
            int r3 = r8.f48449v
            char r4 = r2[r3]
            if (r4 >= r1) goto L1d
            r5 = r9[r4]
            if (r5 == 0) goto L34
            goto L20
        L1d:
            if (r4 <= r10) goto L34
            r5 = -1
        L20:
            int r6 = r8.f48448u
            int r3 = r3 - r6
            if (r3 <= 0) goto L2a
            java.io.Writer r7 = r8.f48446s
            r7.write(r2, r6, r3)
        L2a:
            int r2 = r8.f48449v
            int r2 = r2 + 1
            r8.f48449v = r2
            r8.k1(r4, r5)
            goto Lc
        L34:
            int r3 = r3 + 1
            r8.f48449v = r3
            if (r3 < r0) goto L10
        L3a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: l9.i.F1(int, int):void");
    }

    private void G1(String str) {
        int i10 = this.f48450w;
        int i11 = this.f48449v;
        int i12 = i10 - i11;
        str.getChars(0, i12, this.f48447t, i11);
        this.f48449v += i12;
        e1();
        int length = str.length() - i12;
        while (true) {
            int i13 = this.f48450w;
            if (length > i13) {
                int i14 = i12 + i13;
                str.getChars(i12, i14, this.f48447t, 0);
                this.f48448u = 0;
                this.f48449v = i13;
                e1();
                length -= i13;
                i12 = i14;
            } else {
                str.getChars(i12, i12 + length, this.f48447t, 0);
                this.f48448u = 0;
                this.f48449v = length;
                return;
            }
        }
    }

    private char[] b1() {
        char[] cArr = {'\\', 0, '\\', 'u', '0', '0', 0, 0, '\\', 'u'};
        this.f48451x = cArr;
        return cArr;
    }

    private int f1(char[] cArr, int i10, int i11, char c10, int i12) {
        int i13;
        if (i12 >= 0) {
            if (i10 > 1 && i10 < i11) {
                int i14 = i10 - 2;
                cArr[i14] = '\\';
                cArr[i14 + 1] = (char) i12;
                return i14;
            }
            char[] cArr2 = this.f48451x;
            if (cArr2 == null) {
                cArr2 = b1();
            }
            cArr2[1] = (char) i12;
            this.f48446s.write(cArr2, 0, 2);
            return i10;
        } else if (i12 != -2) {
            if (i10 > 5 && i10 < i11) {
                int i15 = i10 - 6;
                int i16 = i15 + 1;
                cArr[i15] = '\\';
                int i17 = i16 + 1;
                cArr[i16] = 'u';
                if (c10 > 255) {
                    int i18 = (c10 >> '\b') & LoaderCallbackInterface.INIT_FAILED;
                    int i19 = i17 + 1;
                    char[] cArr3 = f48445z;
                    cArr[i17] = cArr3[i18 >> 4];
                    i13 = i19 + 1;
                    cArr[i19] = cArr3[i18 & 15];
                    c10 = (char) (c10 & 255);
                } else {
                    int i20 = i17 + 1;
                    cArr[i17] = '0';
                    i13 = i20 + 1;
                    cArr[i20] = '0';
                }
                int i21 = i13 + 1;
                char[] cArr4 = f48445z;
                cArr[i13] = cArr4[c10 >> 4];
                cArr[i21] = cArr4[c10 & 15];
                return i21 - 5;
            }
            char[] cArr5 = this.f48451x;
            if (cArr5 == null) {
                cArr5 = b1();
            }
            this.f48448u = this.f48449v;
            if (c10 > 255) {
                int i22 = (c10 >> '\b') & LoaderCallbackInterface.INIT_FAILED;
                int i23 = c10 & 255;
                char[] cArr6 = f48445z;
                cArr5[10] = cArr6[i22 >> 4];
                cArr5[11] = cArr6[i22 & 15];
                cArr5[12] = cArr6[i23 >> 4];
                cArr5[13] = cArr6[i23 & 15];
                this.f48446s.write(cArr5, 8, 6);
                return i10;
            }
            char[] cArr7 = f48445z;
            cArr5[6] = cArr7[c10 >> 4];
            cArr5[7] = cArr7[c10 & 15];
            this.f48446s.write(cArr5, 2, 6);
            return i10;
        } else {
            com.fasterxml.jackson.core.g gVar = this.f48452y;
            gVar.getClass();
            String value = gVar.getValue();
            this.f48452y = null;
            int length = value.length();
            if (i10 >= length && i10 < i11) {
                int i24 = i10 - length;
                value.getChars(0, length, cArr, i24);
                return i24;
            }
            this.f48446s.write(value);
            return i10;
        }
    }

    private void k1(char c10, int i10) {
        int i11;
        if (i10 >= 0) {
            int i12 = this.f48449v;
            if (i12 >= 2) {
                int i13 = i12 - 2;
                this.f48448u = i13;
                char[] cArr = this.f48447t;
                cArr[i13] = '\\';
                cArr[i13 + 1] = (char) i10;
                return;
            }
            char[] cArr2 = this.f48451x;
            if (cArr2 == null) {
                cArr2 = b1();
            }
            this.f48448u = this.f48449v;
            cArr2[1] = (char) i10;
            this.f48446s.write(cArr2, 0, 2);
        } else if (i10 != -2) {
            int i14 = this.f48449v;
            if (i14 >= 6) {
                char[] cArr3 = this.f48447t;
                int i15 = i14 - 6;
                this.f48448u = i15;
                cArr3[i15] = '\\';
                int i16 = i15 + 1;
                cArr3[i16] = 'u';
                if (c10 > 255) {
                    int i17 = (c10 >> '\b') & LoaderCallbackInterface.INIT_FAILED;
                    int i18 = i16 + 1;
                    char[] cArr4 = f48445z;
                    cArr3[i18] = cArr4[i17 >> 4];
                    i11 = i18 + 1;
                    cArr3[i11] = cArr4[i17 & 15];
                    c10 = (char) (c10 & 255);
                } else {
                    int i19 = i16 + 1;
                    cArr3[i19] = '0';
                    i11 = i19 + 1;
                    cArr3[i11] = '0';
                }
                int i20 = i11 + 1;
                char[] cArr5 = f48445z;
                cArr3[i20] = cArr5[c10 >> 4];
                cArr3[i20 + 1] = cArr5[c10 & 15];
                return;
            }
            char[] cArr6 = this.f48451x;
            if (cArr6 == null) {
                cArr6 = b1();
            }
            this.f48448u = this.f48449v;
            if (c10 > 255) {
                int i21 = (c10 >> '\b') & LoaderCallbackInterface.INIT_FAILED;
                int i22 = c10 & 255;
                char[] cArr7 = f48445z;
                cArr6[10] = cArr7[i21 >> 4];
                cArr6[11] = cArr7[i21 & 15];
                cArr6[12] = cArr7[i22 >> 4];
                cArr6[13] = cArr7[i22 & 15];
                this.f48446s.write(cArr6, 8, 6);
                return;
            }
            char[] cArr8 = f48445z;
            cArr6[6] = cArr8[c10 >> 4];
            cArr6[7] = cArr8[c10 & 15];
            this.f48446s.write(cArr6, 2, 6);
        } else {
            com.fasterxml.jackson.core.g gVar = this.f48452y;
            gVar.getClass();
            String value = gVar.getValue();
            this.f48452y = null;
            int length = value.length();
            int i23 = this.f48449v;
            if (i23 >= length) {
                int i24 = i23 - length;
                this.f48448u = i24;
                value.getChars(0, length, this.f48447t, i24);
                return;
            }
            this.f48448u = i23;
            this.f48446s.write(value);
        }
    }

    private void v1(String str) {
        e1();
        int length = str.length();
        int i10 = 0;
        while (true) {
            int i11 = this.f48450w;
            if (i10 + i11 > length) {
                i11 = length - i10;
            }
            int i12 = i10 + i11;
            str.getChars(i10, i12, this.f48447t, 0);
            int i13 = this.f48421o;
            if (i13 != 0) {
                C1(i11, i13);
            } else {
                B1(i11);
            }
            if (i12 >= length) {
                return;
            }
            i10 = i12;
        }
    }

    private final void w1() {
        if (this.f48449v + 4 >= this.f48450w) {
            e1();
        }
        int i10 = this.f48449v;
        char[] cArr = this.f48447t;
        cArr[i10] = 'n';
        int i11 = i10 + 1;
        cArr[i11] = 'u';
        int i12 = i11 + 1;
        cArr[i12] = 'l';
        int i13 = i12 + 1;
        cArr[i13] = 'l';
        this.f48449v = i13 + 1;
    }

    private void y1(int i10) {
        if (this.f48449v + 13 >= this.f48450w) {
            e1();
        }
        char[] cArr = this.f48447t;
        int i11 = this.f48449v;
        int i12 = i11 + 1;
        this.f48449v = i12;
        cArr[i11] = '\"';
        int g10 = k9.f.g(i10, cArr, i12);
        char[] cArr2 = this.f48447t;
        this.f48449v = g10 + 1;
        cArr2[g10] = '\"';
    }

    private void z1(long j10) {
        if (this.f48449v + 23 >= this.f48450w) {
            e1();
        }
        char[] cArr = this.f48447t;
        int i10 = this.f48449v;
        int i11 = i10 + 1;
        this.f48449v = i11;
        cArr[i10] = '\"';
        int i12 = k9.f.i(j10, cArr, i11);
        char[] cArr2 = this.f48447t;
        this.f48449v = i12 + 1;
        cArr2[i12] = '\"';
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void C0() {
        t1("start an object");
        this.f47045j = this.f47045j.k();
        com.fasterxml.jackson.core.f fVar = this.f16088a;
        if (fVar != null) {
            fVar.a(this);
            return;
        }
        if (this.f48449v >= this.f48450w) {
            e1();
        }
        char[] cArr = this.f48447t;
        int i10 = this.f48449v;
        this.f48449v = i10 + 1;
        cArr[i10] = '{';
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void G0(String str) {
        t1("write a string");
        if (str == null) {
            w1();
            return;
        }
        if (this.f48449v >= this.f48450w) {
            e1();
        }
        char[] cArr = this.f48447t;
        int i10 = this.f48449v;
        this.f48449v = i10 + 1;
        cArr[i10] = '\"';
        D1(str);
        if (this.f48449v >= this.f48450w) {
            e1();
        }
        char[] cArr2 = this.f48447t;
        int i11 = this.f48449v;
        this.f48449v = i11 + 1;
        cArr2[i11] = '\"';
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void T(String str) {
        t1("write a number");
        if (this.f47044i) {
            A1(str);
        } else {
            q0(str);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void V(BigDecimal bigDecimal) {
        String bigDecimal2;
        t1("write a number");
        if (bigDecimal == null) {
            w1();
        } else if (this.f47044i) {
            if (Z0(JsonGenerator.Feature.WRITE_BIGDECIMAL_AS_PLAIN)) {
                bigDecimal2 = bigDecimal.toPlainString();
            } else {
                bigDecimal2 = bigDecimal.toString();
            }
            A1(bigDecimal2);
        } else if (Z0(JsonGenerator.Feature.WRITE_BIGDECIMAL_AS_PLAIN)) {
            q0(bigDecimal.toPlainString());
        } else {
            q0(bigDecimal.toString());
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void a0(BigInteger bigInteger) {
        t1("write a number");
        if (bigInteger == null) {
            w1();
        } else if (this.f47044i) {
            A1(bigInteger.toString());
        } else {
            q0(bigInteger.toString());
        }
    }

    @Override // j9.a, com.fasterxml.jackson.core.JsonGenerator, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        super.close();
        if (this.f48447t != null && Z0(JsonGenerator.Feature.AUTO_CLOSE_JSON_CONTENT)) {
            while (true) {
                e X0 = X0();
                if (X0.d()) {
                    r();
                } else if (!X0.e()) {
                    break;
                } else {
                    s();
                }
            }
        }
        e1();
        this.f48448u = 0;
        this.f48449v = 0;
        if (this.f48446s != null) {
            if (!this.f48419m.l() && !Z0(JsonGenerator.Feature.AUTO_CLOSE_TARGET)) {
                if (Z0(JsonGenerator.Feature.FLUSH_PASSED_TO_STREAM)) {
                    this.f48446s.flush();
                }
            } else {
                this.f48446s.close();
            }
        }
        m1();
    }

    protected void e1() {
        int i10 = this.f48449v;
        int i11 = this.f48448u;
        int i12 = i10 - i11;
        if (i12 > 0) {
            this.f48448u = 0;
            this.f48449v = 0;
            this.f48446s.write(this.f48447t, i11, i12);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator, java.io.Flushable
    public void flush() {
        e1();
        if (this.f48446s != null && Z0(JsonGenerator.Feature.FLUSH_PASSED_TO_STREAM)) {
            this.f48446s.flush();
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void i0(char c10) {
        if (this.f48449v >= this.f48450w) {
            e1();
        }
        char[] cArr = this.f48447t;
        int i10 = this.f48449v;
        this.f48449v = i10 + 1;
        cArr[i10] = c10;
    }

    protected void m1() {
        char[] cArr = this.f48447t;
        if (cArr != null) {
            this.f48447t = null;
            this.f48419m.m(cArr);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void o0(com.fasterxml.jackson.core.g gVar) {
        q0(gVar.getValue());
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void q(boolean z10) {
        int i10;
        t1("write a boolean value");
        if (this.f48449v + 5 >= this.f48450w) {
            e1();
        }
        int i11 = this.f48449v;
        char[] cArr = this.f48447t;
        if (z10) {
            cArr[i11] = 't';
            int i12 = i11 + 1;
            cArr[i12] = 'r';
            int i13 = i12 + 1;
            cArr[i13] = 'u';
            i10 = i13 + 1;
            cArr[i10] = 'e';
        } else {
            cArr[i11] = 'f';
            int i14 = i11 + 1;
            cArr[i14] = 'a';
            int i15 = i14 + 1;
            cArr[i15] = 'l';
            int i16 = i15 + 1;
            cArr[i16] = 's';
            i10 = i16 + 1;
            cArr[i10] = 'e';
        }
        this.f48449v = i10 + 1;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void q0(String str) {
        int length = str.length();
        int i10 = this.f48450w - this.f48449v;
        if (i10 == 0) {
            e1();
            i10 = this.f48450w - this.f48449v;
        }
        if (i10 >= length) {
            str.getChars(0, length, this.f48447t, this.f48449v);
            this.f48449v += length;
            return;
        }
        G1(str);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void r() {
        if (!this.f47045j.d()) {
            b("Current context not an ARRAY but " + this.f47045j.c());
        }
        com.fasterxml.jackson.core.f fVar = this.f16088a;
        if (fVar != null) {
            fVar.g(this, this.f47045j.b());
        } else {
            if (this.f48449v >= this.f48450w) {
                e1();
            }
            char[] cArr = this.f48447t;
            int i10 = this.f48449v;
            this.f48449v = i10 + 1;
            cArr[i10] = ']';
        }
        this.f47045j = this.f47045j.i();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void s() {
        if (!this.f47045j.e()) {
            b("Current context not an object but " + this.f47045j.c());
        }
        com.fasterxml.jackson.core.f fVar = this.f16088a;
        if (fVar != null) {
            fVar.i(this, this.f47045j.b());
        } else {
            if (this.f48449v >= this.f48450w) {
                e1();
            }
            char[] cArr = this.f48447t;
            int i10 = this.f48449v;
            this.f48449v = i10 + 1;
            cArr[i10] = '}';
        }
        this.f47045j = this.f47045j.i();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void s0(char[] cArr, int i10, int i11) {
        if (i11 < 32) {
            if (i11 > this.f48450w - this.f48449v) {
                e1();
            }
            System.arraycopy(cArr, i10, this.f48447t, this.f48449v, i11);
            this.f48449v += i11;
            return;
        }
        e1();
        this.f48446s.write(cArr, i10, i11);
    }

    protected void s1(String str) {
        int o10 = this.f47045j.o();
        if (o10 == 5) {
            b("Can not " + str + ", expecting field name");
        }
        if (o10 != 0) {
            if (o10 != 1) {
                if (o10 != 2) {
                    if (o10 != 3) {
                        c();
                        return;
                    } else {
                        this.f16088a.b(this);
                        return;
                    }
                }
                this.f16088a.h(this);
                return;
            }
            this.f16088a.c(this);
        } else if (this.f47045j.d()) {
            this.f16088a.e(this);
        } else if (this.f47045j.e()) {
            this.f16088a.d(this);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void t(String str) {
        int n10 = this.f47045j.n(str);
        if (n10 == 4) {
            b("Can not write a field name, expecting a value");
        }
        boolean z10 = true;
        if (n10 != 1) {
            z10 = false;
        }
        u1(str, z10);
    }

    protected void t1(String str) {
        char c10;
        com.fasterxml.jackson.core.g gVar;
        if (this.f16088a != null) {
            s1(str);
            return;
        }
        int o10 = this.f47045j.o();
        if (o10 == 5) {
            b("Can not " + str + ", expecting field name");
        }
        if (o10 != 1) {
            if (o10 != 2) {
                if (o10 == 3 && (gVar = this.f48422p) != null) {
                    q0(gVar.getValue());
                    return;
                }
                return;
            }
            c10 = ':';
        } else {
            c10 = ',';
        }
        if (this.f48449v >= this.f48450w) {
            e1();
        }
        char[] cArr = this.f48447t;
        int i10 = this.f48449v;
        cArr[i10] = c10;
        this.f48449v = i10 + 1;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void u() {
        t1("write a null");
        w1();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void u0() {
        t1("start an array");
        this.f47045j = this.f47045j.j();
        com.fasterxml.jackson.core.f fVar = this.f16088a;
        if (fVar != null) {
            fVar.j(this);
            return;
        }
        if (this.f48449v >= this.f48450w) {
            e1();
        }
        char[] cArr = this.f48447t;
        int i10 = this.f48449v;
        this.f48449v = i10 + 1;
        cArr[i10] = '[';
    }

    protected void u1(String str, boolean z10) {
        if (this.f16088a != null) {
            x1(str, z10);
            return;
        }
        if (this.f48449v + 1 >= this.f48450w) {
            e1();
        }
        if (z10) {
            char[] cArr = this.f48447t;
            int i10 = this.f48449v;
            this.f48449v = i10 + 1;
            cArr[i10] = ',';
        }
        if (this.f48423q) {
            D1(str);
            return;
        }
        char[] cArr2 = this.f48447t;
        int i11 = this.f48449v;
        this.f48449v = i11 + 1;
        cArr2[i11] = '\"';
        D1(str);
        if (this.f48449v >= this.f48450w) {
            e1();
        }
        char[] cArr3 = this.f48447t;
        int i12 = this.f48449v;
        this.f48449v = i12 + 1;
        cArr3[i12] = '\"';
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void v(double d10) {
        if (!this.f47044i && (!Z0(JsonGenerator.Feature.QUOTE_NON_NUMERIC_NUMBERS) || (!Double.isNaN(d10) && !Double.isInfinite(d10)))) {
            t1("write a number");
            q0(String.valueOf(d10));
            return;
        }
        G0(String.valueOf(d10));
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void w(float f10) {
        if (!this.f47044i && (!Z0(JsonGenerator.Feature.QUOTE_NON_NUMERIC_NUMBERS) || (!Float.isNaN(f10) && !Float.isInfinite(f10)))) {
            t1("write a number");
            q0(String.valueOf(f10));
            return;
        }
        G0(String.valueOf(f10));
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void x(int i10) {
        t1("write a number");
        if (this.f47044i) {
            y1(i10);
            return;
        }
        if (this.f48449v + 11 >= this.f48450w) {
            e1();
        }
        this.f48449v = k9.f.g(i10, this.f48447t, this.f48449v);
    }

    protected void x1(String str, boolean z10) {
        if (z10) {
            this.f16088a.f(this);
        } else {
            this.f16088a.d(this);
        }
        if (this.f48423q) {
            D1(str);
            return;
        }
        if (this.f48449v >= this.f48450w) {
            e1();
        }
        char[] cArr = this.f48447t;
        int i10 = this.f48449v;
        this.f48449v = i10 + 1;
        cArr[i10] = '\"';
        D1(str);
        if (this.f48449v >= this.f48450w) {
            e1();
        }
        char[] cArr2 = this.f48447t;
        int i11 = this.f48449v;
        this.f48449v = i11 + 1;
        cArr2[i11] = '\"';
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void y(long j10) {
        t1("write a number");
        if (this.f47044i) {
            z1(j10);
            return;
        }
        if (this.f48449v + 21 >= this.f48450w) {
            e1();
        }
        this.f48449v = k9.f.i(j10, this.f48447t, this.f48449v);
    }
}
