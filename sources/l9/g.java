package l9;

import com.fasterxml.jackson.core.JsonGenerator;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: UTF8JsonGenerator.java */
/* loaded from: classes2.dex */
public class g extends c {
    private static final byte[] A = k9.a.c();
    private static final byte[] B = {110, 117, 108, 108};
    private static final byte[] C = {116, 114, 117, 101};
    private static final byte[] D = {102, 97, 108, 115, 101};

    /* renamed from: s  reason: collision with root package name */
    protected final OutputStream f48437s;

    /* renamed from: t  reason: collision with root package name */
    protected byte[] f48438t;

    /* renamed from: u  reason: collision with root package name */
    protected int f48439u;

    /* renamed from: v  reason: collision with root package name */
    protected final int f48440v;

    /* renamed from: w  reason: collision with root package name */
    protected final int f48441w;

    /* renamed from: x  reason: collision with root package name */
    protected char[] f48442x;

    /* renamed from: y  reason: collision with root package name */
    protected final int f48443y;

    /* renamed from: z  reason: collision with root package name */
    protected boolean f48444z;

    public g(k9.b bVar, int i10, com.fasterxml.jackson.core.e eVar, OutputStream outputStream) {
        super(bVar, i10, eVar);
        this.f48437s = outputStream;
        this.f48444z = true;
        byte[] h10 = bVar.h();
        this.f48438t = h10;
        int length = h10.length;
        this.f48440v = length;
        this.f48441w = length >> 3;
        char[] d10 = bVar.d();
        this.f48442x = d10;
        this.f48443y = d10.length;
        if (Z0(JsonGenerator.Feature.ESCAPE_NON_ASCII)) {
            f(127);
        }
    }

    private final void A1(String str) {
        if (this.f48439u >= this.f48440v) {
            b1();
        }
        byte[] bArr = this.f48438t;
        int i10 = this.f48439u;
        this.f48439u = i10 + 1;
        bArr[i10] = 34;
        q0(str);
        if (this.f48439u >= this.f48440v) {
            b1();
        }
        byte[] bArr2 = this.f48438t;
        int i11 = this.f48439u;
        this.f48439u = i11 + 1;
        bArr2[i11] = 34;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001d, code lost:
        if (r9 >= 2048) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001f, code lost:
        r4 = r7.f48439u;
        r5 = r4 + 1;
        r1[r4] = (byte) ((r9 >> 6) | 192);
        r7.f48439u = r5 + 1;
        r1[r5] = (byte) ((r9 & '?') | 128);
        r9 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0036, code lost:
        r9 = f1(r9, r8, r2, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0012, code lost:
        if ((r7.f48439u + 3) < r7.f48440v) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0014, code lost:
        b1();
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0017, code lost:
        r2 = r9 + 1;
        r9 = r8[r9];
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void B1(char[] r8, int r9, int r10) {
        /*
            r7 = this;
            int r0 = r7.f48440v
            byte[] r1 = r7.f48438t
        L4:
            if (r9 >= r10) goto L4f
        L6:
            char r2 = r8[r9]
            r3 = 128(0x80, float:1.794E-43)
            if (r2 < r3) goto L3b
            int r2 = r7.f48439u
            int r2 = r2 + 3
            int r4 = r7.f48440v
            if (r2 < r4) goto L17
            r7.b1()
        L17:
            int r2 = r9 + 1
            char r9 = r8[r9]
            r4 = 2048(0x800, float:2.87E-42)
            if (r9 >= r4) goto L36
            int r4 = r7.f48439u
            int r5 = r4 + 1
            int r6 = r9 >> 6
            r6 = r6 | 192(0xc0, float:2.69E-43)
            byte r6 = (byte) r6
            r1[r4] = r6
            int r4 = r5 + 1
            r7.f48439u = r4
            r9 = r9 & 63
            r9 = r9 | r3
            byte r9 = (byte) r9
            r1[r5] = r9
            r9 = r2
            goto L4
        L36:
            int r9 = r7.f1(r9, r8, r2, r10)
            goto L4
        L3b:
            int r3 = r7.f48439u
            if (r3 < r0) goto L42
            r7.b1()
        L42:
            int r3 = r7.f48439u
            int r4 = r3 + 1
            r7.f48439u = r4
            byte r2 = (byte) r2
            r1[r3] = r2
            int r9 = r9 + 1
            if (r9 < r10) goto L6
        L4f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: l9.g.B1(char[], int, int):void");
    }

    private final void C1(String str, int i10, int i11) {
        int i12 = i11 + i10;
        int i13 = this.f48439u;
        byte[] bArr = this.f48438t;
        int[] iArr = this.f48420n;
        while (i10 < i12) {
            char charAt = str.charAt(i10);
            if (charAt > 127 || iArr[charAt] != 0) {
                break;
            }
            bArr[i13] = (byte) charAt;
            i10++;
            i13++;
        }
        this.f48439u = i13;
        if (i10 < i12) {
            if (this.f48421o == 0) {
                E1(str, i10, i12);
            } else {
                G1(str, i10, i12);
            }
        }
    }

    private final void D1(char[] cArr, int i10, int i11) {
        int i12 = i11 + i10;
        int i13 = this.f48439u;
        byte[] bArr = this.f48438t;
        int[] iArr = this.f48420n;
        while (i10 < i12) {
            char c10 = cArr[i10];
            if (c10 > 127 || iArr[c10] != 0) {
                break;
            }
            bArr[i13] = (byte) c10;
            i10++;
            i13++;
        }
        this.f48439u = i13;
        if (i10 < i12) {
            if (this.f48421o == 0) {
                F1(cArr, i10, i12);
            } else {
                H1(cArr, i10, i12);
            }
        }
    }

    private final void E1(String str, int i10, int i11) {
        if (this.f48439u + ((i11 - i10) * 6) > this.f48440v) {
            b1();
        }
        int i12 = this.f48439u;
        byte[] bArr = this.f48438t;
        int[] iArr = this.f48420n;
        while (i10 < i11) {
            int i13 = i10 + 1;
            char charAt = str.charAt(i10);
            if (charAt <= 127) {
                int i14 = iArr[charAt];
                if (i14 == 0) {
                    bArr[i12] = (byte) charAt;
                    i10 = i13;
                    i12++;
                } else if (i14 > 0) {
                    int i15 = i12 + 1;
                    bArr[i12] = 92;
                    i12 = i15 + 1;
                    bArr[i15] = (byte) i14;
                } else {
                    i12 = v1(charAt, i12);
                }
            } else if (charAt <= 2047) {
                int i16 = i12 + 1;
                bArr[i12] = (byte) ((charAt >> 6) | 192);
                i12 = i16 + 1;
                bArr[i16] = (byte) ((charAt & '?') | 128);
            } else {
                i12 = e1(charAt, i12);
            }
            i10 = i13;
        }
        this.f48439u = i12;
    }

    private final void F1(char[] cArr, int i10, int i11) {
        if (this.f48439u + ((i11 - i10) * 6) > this.f48440v) {
            b1();
        }
        int i12 = this.f48439u;
        byte[] bArr = this.f48438t;
        int[] iArr = this.f48420n;
        while (i10 < i11) {
            int i13 = i10 + 1;
            char c10 = cArr[i10];
            if (c10 <= 127) {
                int i14 = iArr[c10];
                if (i14 == 0) {
                    bArr[i12] = (byte) c10;
                    i10 = i13;
                    i12++;
                } else if (i14 > 0) {
                    int i15 = i12 + 1;
                    bArr[i12] = 92;
                    i12 = i15 + 1;
                    bArr[i15] = (byte) i14;
                } else {
                    i12 = v1(c10, i12);
                }
            } else if (c10 <= 2047) {
                int i16 = i12 + 1;
                bArr[i12] = (byte) ((c10 >> 6) | 192);
                i12 = i16 + 1;
                bArr[i16] = (byte) ((c10 & '?') | 128);
            } else {
                i12 = e1(c10, i12);
            }
            i10 = i13;
        }
        this.f48439u = i12;
    }

    private final void G1(String str, int i10, int i11) {
        if (this.f48439u + ((i11 - i10) * 6) > this.f48440v) {
            b1();
        }
        int i12 = this.f48439u;
        byte[] bArr = this.f48438t;
        int[] iArr = this.f48420n;
        int i13 = this.f48421o;
        while (i10 < i11) {
            int i14 = i10 + 1;
            char charAt = str.charAt(i10);
            if (charAt <= 127) {
                int i15 = iArr[charAt];
                if (i15 == 0) {
                    bArr[i12] = (byte) charAt;
                    i10 = i14;
                    i12++;
                } else if (i15 > 0) {
                    int i16 = i12 + 1;
                    bArr[i12] = 92;
                    i12 = i16 + 1;
                    bArr[i16] = (byte) i15;
                } else {
                    i12 = v1(charAt, i12);
                }
            } else if (charAt > i13) {
                i12 = v1(charAt, i12);
            } else if (charAt <= 2047) {
                int i17 = i12 + 1;
                bArr[i12] = (byte) ((charAt >> 6) | 192);
                i12 = i17 + 1;
                bArr[i17] = (byte) ((charAt & '?') | 128);
            } else {
                i12 = e1(charAt, i12);
            }
            i10 = i14;
        }
        this.f48439u = i12;
    }

    private final void H1(char[] cArr, int i10, int i11) {
        if (this.f48439u + ((i11 - i10) * 6) > this.f48440v) {
            b1();
        }
        int i12 = this.f48439u;
        byte[] bArr = this.f48438t;
        int[] iArr = this.f48420n;
        int i13 = this.f48421o;
        while (i10 < i11) {
            int i14 = i10 + 1;
            char c10 = cArr[i10];
            if (c10 <= 127) {
                int i15 = iArr[c10];
                if (i15 == 0) {
                    bArr[i12] = (byte) c10;
                    i10 = i14;
                    i12++;
                } else if (i15 > 0) {
                    int i16 = i12 + 1;
                    bArr[i12] = 92;
                    i12 = i16 + 1;
                    bArr[i16] = (byte) i15;
                } else {
                    i12 = v1(c10, i12);
                }
            } else if (c10 > i13) {
                i12 = v1(c10, i12);
            } else if (c10 <= 2047) {
                int i17 = i12 + 1;
                bArr[i12] = (byte) ((c10 >> 6) | 192);
                i12 = i17 + 1;
                bArr[i17] = (byte) ((c10 & '?') | 128);
            } else {
                i12 = e1(c10, i12);
            }
            i10 = i14;
        }
        this.f48439u = i12;
    }

    private final void I1(String str, int i10, int i11) {
        do {
            int min = Math.min(this.f48441w, i11);
            if (this.f48439u + min > this.f48440v) {
                b1();
            }
            C1(str, i10, min);
            i10 += min;
            i11 -= min;
        } while (i11 > 0);
    }

    private final void J1(String str, boolean z10) {
        if (z10) {
            if (this.f48439u >= this.f48440v) {
                b1();
            }
            byte[] bArr = this.f48438t;
            int i10 = this.f48439u;
            this.f48439u = i10 + 1;
            bArr[i10] = 34;
        }
        int length = str.length();
        int i11 = 0;
        while (length > 0) {
            int min = Math.min(this.f48441w, length);
            if (this.f48439u + min > this.f48440v) {
                b1();
            }
            C1(str, i11, min);
            i11 += min;
            length -= min;
        }
        if (z10) {
            if (this.f48439u >= this.f48440v) {
                b1();
            }
            byte[] bArr2 = this.f48438t;
            int i12 = this.f48439u;
            this.f48439u = i12 + 1;
            bArr2[i12] = 34;
        }
    }

    private final void K1(char[] cArr, int i10, int i11) {
        do {
            int min = Math.min(this.f48441w, i11);
            if (this.f48439u + min > this.f48440v) {
                b1();
            }
            D1(cArr, i10, min);
            i10 += min;
            i11 -= min;
        } while (i11 > 0);
    }

    private final int e1(int i10, int i11) {
        byte[] bArr = this.f48438t;
        if (i10 >= 55296 && i10 <= 57343) {
            int i12 = i11 + 1;
            bArr[i11] = 92;
            int i13 = i12 + 1;
            bArr[i12] = 117;
            int i14 = i13 + 1;
            byte[] bArr2 = A;
            bArr[i13] = bArr2[(i10 >> 12) & 15];
            int i15 = i14 + 1;
            bArr[i14] = bArr2[(i10 >> 8) & 15];
            int i16 = i15 + 1;
            bArr[i15] = bArr2[(i10 >> 4) & 15];
            int i17 = i16 + 1;
            bArr[i16] = bArr2[i10 & 15];
            return i17;
        }
        int i18 = i11 + 1;
        bArr[i11] = (byte) ((i10 >> 12) | 224);
        int i19 = i18 + 1;
        bArr[i18] = (byte) (((i10 >> 6) & 63) | 128);
        int i20 = i19 + 1;
        bArr[i19] = (byte) ((i10 & 63) | 128);
        return i20;
    }

    private final int f1(int i10, char[] cArr, int i11, int i12) {
        if (i10 >= 55296 && i10 <= 57343) {
            if (i11 >= i12 || cArr == null) {
                b("Split surrogate on writeRaw() input (last character)");
            }
            k1(i10, cArr[i11]);
            return i11 + 1;
        }
        byte[] bArr = this.f48438t;
        int i13 = this.f48439u;
        int i14 = i13 + 1;
        bArr[i13] = (byte) ((i10 >> 12) | 224);
        int i15 = i14 + 1;
        bArr[i14] = (byte) (((i10 >> 6) & 63) | 128);
        this.f48439u = i15 + 1;
        bArr[i15] = (byte) ((i10 & 63) | 128);
        return i11;
    }

    private final void u1(byte[] bArr) {
        int length = bArr.length;
        if (this.f48439u + length > this.f48440v) {
            b1();
            if (length > 512) {
                this.f48437s.write(bArr, 0, length);
                return;
            }
        }
        System.arraycopy(bArr, 0, this.f48438t, this.f48439u, length);
        this.f48439u += length;
    }

    private int v1(int i10, int i11) {
        int i12;
        byte[] bArr = this.f48438t;
        int i13 = i11 + 1;
        bArr[i11] = 92;
        int i14 = i13 + 1;
        bArr[i13] = 117;
        if (i10 > 255) {
            int i15 = 255 & (i10 >> 8);
            int i16 = i14 + 1;
            byte[] bArr2 = A;
            bArr[i14] = bArr2[i15 >> 4];
            i12 = i16 + 1;
            bArr[i16] = bArr2[i15 & 15];
            i10 &= LoaderCallbackInterface.INIT_FAILED;
        } else {
            int i17 = i14 + 1;
            bArr[i14] = 48;
            i12 = i17 + 1;
            bArr[i17] = 48;
        }
        int i18 = i12 + 1;
        byte[] bArr3 = A;
        bArr[i12] = bArr3[i10 >> 4];
        int i19 = i18 + 1;
        bArr[i18] = bArr3[i10 & 15];
        return i19;
    }

    private final void w1() {
        if (this.f48439u + 4 >= this.f48440v) {
            b1();
        }
        System.arraycopy(B, 0, this.f48438t, this.f48439u, 4);
        this.f48439u += 4;
    }

    private final void y1(int i10) {
        if (this.f48439u + 13 >= this.f48440v) {
            b1();
        }
        byte[] bArr = this.f48438t;
        int i11 = this.f48439u;
        int i12 = i11 + 1;
        this.f48439u = i12;
        bArr[i11] = 34;
        int f10 = k9.f.f(i10, bArr, i12);
        byte[] bArr2 = this.f48438t;
        this.f48439u = f10 + 1;
        bArr2[f10] = 34;
    }

    private final void z1(long j10) {
        if (this.f48439u + 23 >= this.f48440v) {
            b1();
        }
        byte[] bArr = this.f48438t;
        int i10 = this.f48439u;
        int i11 = i10 + 1;
        this.f48439u = i11;
        bArr[i10] = 34;
        int h10 = k9.f.h(j10, bArr, i11);
        byte[] bArr2 = this.f48438t;
        this.f48439u = h10 + 1;
        bArr2[h10] = 34;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public final void C0() {
        t1("start an object");
        this.f47045j = this.f47045j.k();
        com.fasterxml.jackson.core.f fVar = this.f16088a;
        if (fVar != null) {
            fVar.a(this);
            return;
        }
        if (this.f48439u >= this.f48440v) {
            b1();
        }
        byte[] bArr = this.f48438t;
        int i10 = this.f48439u;
        this.f48439u = i10 + 1;
        bArr[i10] = 123;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void G0(String str) {
        t1("write a string");
        if (str == null) {
            w1();
            return;
        }
        int length = str.length();
        if (length > this.f48441w) {
            J1(str, true);
            return;
        }
        if (this.f48439u + length >= this.f48440v) {
            b1();
        }
        byte[] bArr = this.f48438t;
        int i10 = this.f48439u;
        this.f48439u = i10 + 1;
        bArr[i10] = 34;
        C1(str, 0, length);
        if (this.f48439u >= this.f48440v) {
            b1();
        }
        byte[] bArr2 = this.f48438t;
        int i11 = this.f48439u;
        this.f48439u = i11 + 1;
        bArr2[i11] = 34;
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
            if (JsonGenerator.Feature.WRITE_BIGDECIMAL_AS_PLAIN.enabledIn(this.f47043h)) {
                bigDecimal2 = bigDecimal.toPlainString();
            } else {
                bigDecimal2 = bigDecimal.toString();
            }
            A1(bigDecimal2);
        } else if (JsonGenerator.Feature.WRITE_BIGDECIMAL_AS_PLAIN.enabledIn(this.f47043h)) {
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

    protected final void b1() {
        int i10 = this.f48439u;
        if (i10 > 0) {
            this.f48439u = 0;
            this.f48437s.write(this.f48438t, 0, i10);
        }
    }

    @Override // j9.a, com.fasterxml.jackson.core.JsonGenerator, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        super.close();
        if (this.f48438t != null && Z0(JsonGenerator.Feature.AUTO_CLOSE_JSON_CONTENT)) {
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
        b1();
        this.f48439u = 0;
        if (this.f48437s != null) {
            if (!this.f48419m.l() && !Z0(JsonGenerator.Feature.AUTO_CLOSE_TARGET)) {
                if (Z0(JsonGenerator.Feature.FLUSH_PASSED_TO_STREAM)) {
                    this.f48437s.flush();
                }
            } else {
                this.f48437s.close();
            }
        }
        m1();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator, java.io.Flushable
    public void flush() {
        b1();
        if (this.f48437s != null && Z0(JsonGenerator.Feature.FLUSH_PASSED_TO_STREAM)) {
            this.f48437s.flush();
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void i0(char c10) {
        if (this.f48439u + 3 >= this.f48440v) {
            b1();
        }
        byte[] bArr = this.f48438t;
        if (c10 <= 127) {
            int i10 = this.f48439u;
            this.f48439u = i10 + 1;
            bArr[i10] = (byte) c10;
        } else if (c10 < 2048) {
            int i11 = this.f48439u;
            int i12 = i11 + 1;
            bArr[i11] = (byte) ((c10 >> 6) | 192);
            this.f48439u = i12 + 1;
            bArr[i12] = (byte) ((c10 & '?') | 128);
        } else {
            f1(c10, null, 0, 0);
        }
    }

    protected final void k1(int i10, int i11) {
        int T0 = T0(i10, i11);
        if (this.f48439u + 4 > this.f48440v) {
            b1();
        }
        byte[] bArr = this.f48438t;
        int i12 = this.f48439u;
        int i13 = i12 + 1;
        bArr[i12] = (byte) ((T0 >> 18) | 240);
        int i14 = i13 + 1;
        bArr[i13] = (byte) (((T0 >> 12) & 63) | 128);
        int i15 = i14 + 1;
        bArr[i14] = (byte) (((T0 >> 6) & 63) | 128);
        this.f48439u = i15 + 1;
        bArr[i15] = (byte) ((T0 & 63) | 128);
    }

    protected void m1() {
        byte[] bArr = this.f48438t;
        if (bArr != null && this.f48444z) {
            this.f48438t = null;
            this.f48419m.q(bArr);
        }
        char[] cArr = this.f48442x;
        if (cArr != null) {
            this.f48442x = null;
            this.f48419m.m(cArr);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void o0(com.fasterxml.jackson.core.g gVar) {
        byte[] a10 = gVar.a();
        if (a10.length > 0) {
            u1(a10);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void q(boolean z10) {
        byte[] bArr;
        t1("write a boolean value");
        if (this.f48439u + 5 >= this.f48440v) {
            b1();
        }
        if (z10) {
            bArr = C;
        } else {
            bArr = D;
        }
        int length = bArr.length;
        System.arraycopy(bArr, 0, this.f48438t, this.f48439u, length);
        this.f48439u += length;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void q0(String str) {
        int length = str.length();
        int i10 = 0;
        while (length > 0) {
            char[] cArr = this.f48442x;
            int length2 = cArr.length;
            if (length < length2) {
                length2 = length;
            }
            int i11 = i10 + length2;
            str.getChars(i10, i11, cArr, 0);
            s0(cArr, 0, length2);
            length -= length2;
            i10 = i11;
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public final void r() {
        if (!this.f47045j.d()) {
            b("Current context not an ARRAY but " + this.f47045j.c());
        }
        com.fasterxml.jackson.core.f fVar = this.f16088a;
        if (fVar != null) {
            fVar.g(this, this.f47045j.b());
        } else {
            if (this.f48439u >= this.f48440v) {
                b1();
            }
            byte[] bArr = this.f48438t;
            int i10 = this.f48439u;
            this.f48439u = i10 + 1;
            bArr[i10] = 93;
        }
        this.f47045j = this.f47045j.i();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public final void s() {
        if (!this.f47045j.e()) {
            b("Current context not an object but " + this.f47045j.c());
        }
        com.fasterxml.jackson.core.f fVar = this.f16088a;
        if (fVar != null) {
            fVar.i(this, this.f47045j.b());
        } else {
            if (this.f48439u >= this.f48440v) {
                b1();
            }
            byte[] bArr = this.f48438t;
            int i10 = this.f48439u;
            this.f48439u = i10 + 1;
            bArr[i10] = 125;
        }
        this.f47045j = this.f47045j.i();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001c, code lost:
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0020, code lost:
        if (r0 >= 2048) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0022, code lost:
        r1 = r5.f48438t;
        r2 = r5.f48439u;
        r3 = r2 + 1;
        r1[r2] = (byte) ((r0 >> 6) | 192);
        r5.f48439u = r3 + 1;
        r1[r3] = (byte) ((r0 & '?') | 128);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003b, code lost:
        r7 = f1(r0, r6, r7, r8);
     */
    @Override // com.fasterxml.jackson.core.JsonGenerator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void s0(char[] r6, int r7, int r8) {
        /*
            r5 = this;
            int r0 = r8 + r8
            int r0 = r0 + r8
            int r1 = r5.f48439u
            int r1 = r1 + r0
            int r2 = r5.f48440v
            if (r1 <= r2) goto L13
            if (r2 >= r0) goto L10
            r5.B1(r6, r7, r8)
            return
        L10:
            r5.b1()
        L13:
            int r8 = r8 + r7
        L14:
            if (r7 >= r8) goto L4f
        L16:
            char r0 = r6[r7]
            r1 = 127(0x7f, float:1.78E-43)
            if (r0 <= r1) goto L40
            int r7 = r7 + 1
            r1 = 2048(0x800, float:2.87E-42)
            if (r0 >= r1) goto L3b
            byte[] r1 = r5.f48438t
            int r2 = r5.f48439u
            int r3 = r2 + 1
            int r4 = r0 >> 6
            r4 = r4 | 192(0xc0, float:2.69E-43)
            byte r4 = (byte) r4
            r1[r2] = r4
            int r2 = r3 + 1
            r5.f48439u = r2
            r0 = r0 & 63
            r0 = r0 | 128(0x80, float:1.794E-43)
            byte r0 = (byte) r0
            r1[r3] = r0
            goto L14
        L3b:
            int r7 = r5.f1(r0, r6, r7, r8)
            goto L14
        L40:
            byte[] r1 = r5.f48438t
            int r2 = r5.f48439u
            int r3 = r2 + 1
            r5.f48439u = r3
            byte r0 = (byte) r0
            r1[r2] = r0
            int r7 = r7 + 1
            if (r7 < r8) goto L16
        L4f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: l9.g.s0(char[], int, int):void");
    }

    protected final void s1(String str, int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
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
        if (this.f16088a != null) {
            x1(str);
            return;
        }
        int n10 = this.f47045j.n(str);
        if (n10 == 4) {
            b("Can not write a field name, expecting a value");
        }
        if (n10 == 1) {
            if (this.f48439u >= this.f48440v) {
                b1();
            }
            byte[] bArr = this.f48438t;
            int i10 = this.f48439u;
            this.f48439u = i10 + 1;
            bArr[i10] = 44;
        }
        if (this.f48423q) {
            J1(str, false);
            return;
        }
        int length = str.length();
        if (length > this.f48443y) {
            J1(str, true);
            return;
        }
        if (this.f48439u >= this.f48440v) {
            b1();
        }
        byte[] bArr2 = this.f48438t;
        int i11 = this.f48439u;
        int i12 = i11 + 1;
        this.f48439u = i12;
        bArr2[i11] = 34;
        if (length <= this.f48441w) {
            if (i12 + length > this.f48440v) {
                b1();
            }
            C1(str, 0, length);
        } else {
            I1(str, 0, length);
        }
        if (this.f48439u >= this.f48440v) {
            b1();
        }
        byte[] bArr3 = this.f48438t;
        int i13 = this.f48439u;
        this.f48439u = i13 + 1;
        bArr3[i13] = 34;
    }

    protected final void t1(String str) {
        byte b10;
        com.fasterxml.jackson.core.g gVar;
        int o10 = this.f47045j.o();
        if (o10 == 5) {
            b("Can not " + str + ", expecting field name");
        }
        if (this.f16088a == null) {
            if (o10 != 1) {
                if (o10 != 2) {
                    if (o10 == 3 && (gVar = this.f48422p) != null) {
                        byte[] a10 = gVar.a();
                        if (a10.length > 0) {
                            u1(a10);
                            return;
                        }
                        return;
                    }
                    return;
                }
                b10 = 58;
            } else {
                b10 = 44;
            }
            if (this.f48439u >= this.f48440v) {
                b1();
            }
            byte[] bArr = this.f48438t;
            int i10 = this.f48439u;
            bArr[i10] = b10;
            this.f48439u = i10 + 1;
            return;
        }
        s1(str, o10);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void u() {
        t1("write a null");
        w1();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public final void u0() {
        t1("start an array");
        this.f47045j = this.f47045j.j();
        com.fasterxml.jackson.core.f fVar = this.f16088a;
        if (fVar != null) {
            fVar.j(this);
            return;
        }
        if (this.f48439u >= this.f48440v) {
            b1();
        }
        byte[] bArr = this.f48438t;
        int i10 = this.f48439u;
        this.f48439u = i10 + 1;
        bArr[i10] = 91;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void v(double d10) {
        if (!this.f47044i && ((!Double.isNaN(d10) && !Double.isInfinite(d10)) || !JsonGenerator.Feature.QUOTE_NON_NUMERIC_NUMBERS.enabledIn(this.f47043h))) {
            t1("write a number");
            q0(String.valueOf(d10));
            return;
        }
        G0(String.valueOf(d10));
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void w(float f10) {
        if (!this.f47044i && ((!Float.isNaN(f10) && !Float.isInfinite(f10)) || !JsonGenerator.Feature.QUOTE_NON_NUMERIC_NUMBERS.enabledIn(this.f47043h))) {
            t1("write a number");
            q0(String.valueOf(f10));
            return;
        }
        G0(String.valueOf(f10));
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void x(int i10) {
        t1("write a number");
        if (this.f48439u + 11 >= this.f48440v) {
            b1();
        }
        if (this.f47044i) {
            y1(i10);
        } else {
            this.f48439u = k9.f.f(i10, this.f48438t, this.f48439u);
        }
    }

    protected final void x1(String str) {
        int n10 = this.f47045j.n(str);
        if (n10 == 4) {
            b("Can not write a field name, expecting a value");
        }
        if (n10 == 1) {
            this.f16088a.f(this);
        } else {
            this.f16088a.d(this);
        }
        if (this.f48423q) {
            J1(str, false);
            return;
        }
        int length = str.length();
        if (length > this.f48443y) {
            J1(str, true);
            return;
        }
        if (this.f48439u >= this.f48440v) {
            b1();
        }
        byte[] bArr = this.f48438t;
        int i10 = this.f48439u;
        this.f48439u = i10 + 1;
        bArr[i10] = 34;
        str.getChars(0, length, this.f48442x, 0);
        if (length <= this.f48441w) {
            if (this.f48439u + length > this.f48440v) {
                b1();
            }
            D1(this.f48442x, 0, length);
        } else {
            K1(this.f48442x, 0, length);
        }
        if (this.f48439u >= this.f48440v) {
            b1();
        }
        byte[] bArr2 = this.f48438t;
        int i11 = this.f48439u;
        this.f48439u = i11 + 1;
        bArr2[i11] = 34;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    public void y(long j10) {
        t1("write a number");
        if (this.f47044i) {
            z1(j10);
            return;
        }
        if (this.f48439u + 21 >= this.f48440v) {
            b1();
        }
        this.f48439u = k9.f.h(j10, this.f48438t, this.f48439u);
    }
}
