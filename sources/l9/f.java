package l9;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
import java.io.IOException;
import java.io.Reader;
/* compiled from: ReaderBasedJsonParser.java */
/* loaded from: classes2.dex */
public class f extends j9.b {
    protected static final int[] U = k9.a.g();
    protected Reader L;
    protected char[] M;
    protected boolean N;
    protected final m9.b O;
    protected final int P;
    protected boolean Q;
    protected long R;
    protected int S;
    protected int T;

    public f(k9.b bVar, int i10, Reader reader, com.fasterxml.jackson.core.e eVar, m9.b bVar2, char[] cArr, int i11, int i12, boolean z10) {
        super(bVar, i10);
        this.L = reader;
        this.M = cArr;
        this.f47049e = i11;
        this.f47050f = i12;
        this.O = bVar2;
        this.P = bVar2.l();
        this.N = z10;
    }

    private boolean A2() {
        if (!a0(JsonParser.Feature.ALLOW_YAML_COMMENTS)) {
            return false;
        }
        w2();
        return true;
    }

    private final void B2() {
        int i10 = this.f47049e;
        this.f47054j = this.f47051g + i10;
        this.f47055k = this.f47052h;
        this.f47056l = i10 - this.f47053i;
    }

    private final void C2() {
        int i10 = this.f47049e;
        this.R = i10;
        this.S = this.f47052h;
        this.T = i10 - this.f47053i;
    }

    private char D2() {
        char c10;
        if ((this.f47049e >= this.f47050f && !G1()) || (c10 = this.M[this.f47049e]) < '0' || c10 > '9') {
            return '0';
        }
        if (!a0(JsonParser.Feature.ALLOW_NUMERIC_LEADING_ZEROS)) {
            K1("Leading zeroes not allowed");
        }
        this.f47049e++;
        if (c10 == '0') {
            do {
                if (this.f47049e >= this.f47050f && !G1()) {
                    break;
                }
                char[] cArr = this.M;
                int i10 = this.f47049e;
                c10 = cArr[i10];
                if (c10 < '0' || c10 > '9') {
                    return '0';
                }
                this.f47049e = i10 + 1;
            } while (c10 == '0');
        }
        return c10;
    }

    private final char E2() {
        char c10;
        int i10 = this.f47049e;
        if (i10 < this.f47050f && ((c10 = this.M[i10]) < '0' || c10 > '9')) {
            return '0';
        }
        return D2();
    }

    private final void F2(int i10) {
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
                r2();
                return;
            }
            this.f47052h++;
            this.f47053i = i11;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0061 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String Z1(int r5, int r6, int[] r7) {
        /*
            r4 = this;
            n9.f r0 = r4.f47059o
            char[] r1 = r4.M
            int r2 = r4.f47049e
            int r2 = r2 - r5
            r0.t(r1, r5, r2)
            n9.f r5 = r4.f47059o
            char[] r5 = r5.m()
            n9.f r0 = r4.f47059o
            int r0 = r0.n()
            int r1 = r7.length
        L17:
            int r2 = r4.f47049e
            int r3 = r4.f47050f
            if (r2 < r3) goto L24
            boolean r2 = r4.G1()
            if (r2 != 0) goto L24
            goto L37
        L24:
            char[] r2 = r4.M
            int r3 = r4.f47049e
            char r2 = r2[r3]
            if (r2 > r1) goto L31
            r3 = r7[r2]
            if (r3 == 0) goto L51
            goto L37
        L31:
            boolean r3 = java.lang.Character.isJavaIdentifierPart(r2)
            if (r3 != 0) goto L51
        L37:
            n9.f r5 = r4.f47059o
            r5.x(r0)
            n9.f r5 = r4.f47059o
            char[] r7 = r5.o()
            int r0 = r5.p()
            int r5 = r5.y()
            m9.b r1 = r4.O
            java.lang.String r5 = r1.k(r7, r0, r5, r6)
            return r5
        L51:
            int r3 = r4.f47049e
            int r3 = r3 + 1
            r4.f47049e = r3
            int r6 = r6 * 33
            int r6 = r6 + r2
            int r3 = r0 + 1
            r5[r0] = r2
            int r0 = r5.length
            if (r3 < r0) goto L69
            n9.f r5 = r4.f47059o
            char[] r5 = r5.l()
            r0 = 0
            goto L17
        L69:
            r0 = r3
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: l9.f.Z1(int, int, int[]):java.lang.String");
    }

    private final void b2() {
        int i10;
        char c10;
        int i11 = this.f47049e;
        if (i11 + 4 < this.f47050f) {
            char[] cArr = this.M;
            if (cArr[i11] == 'a') {
                int i12 = i11 + 1;
                if (cArr[i12] == 'l') {
                    int i13 = i12 + 1;
                    if (cArr[i13] == 's') {
                        int i14 = i13 + 1;
                        if (cArr[i14] == 'e' && ((c10 = cArr[(i10 = i14 + 1)]) < '0' || c10 == ']' || c10 == '}')) {
                            this.f47049e = i10;
                            return;
                        }
                    }
                }
            }
        }
        d2(TelemetryEventStrings.Value.FALSE, 1);
    }

    private final void c2() {
        int i10;
        char c10;
        int i11 = this.f47049e;
        if (i11 + 3 < this.f47050f) {
            char[] cArr = this.M;
            if (cArr[i11] == 'u') {
                int i12 = i11 + 1;
                if (cArr[i12] == 'l') {
                    int i13 = i12 + 1;
                    if (cArr[i13] == 'l' && ((c10 = cArr[(i10 = i13 + 1)]) < '0' || c10 == ']' || c10 == '}')) {
                        this.f47049e = i10;
                        return;
                    }
                }
            }
        }
        d2("null", 1);
    }

    private final void e2() {
        int i10;
        char c10;
        int i11 = this.f47049e;
        if (i11 + 3 < this.f47050f) {
            char[] cArr = this.M;
            if (cArr[i11] == 'r') {
                int i12 = i11 + 1;
                if (cArr[i12] == 'u') {
                    int i13 = i12 + 1;
                    if (cArr[i13] == 'e' && ((c10 = cArr[(i10 = i13 + 1)]) < '0' || c10 == ']' || c10 == '}')) {
                        this.f47049e = i10;
                        return;
                    }
                }
            }
        }
        d2("true", 1);
    }

    private final JsonToken f2() {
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

    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r9v0 ??, r9v1 ??, r9v18 ??, r9v12 ??, r9v5 ??, r9v3 ??, r9v9 ??, r9v7 ??, r9v10 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x006e -> B:30:0x0050). Please submit an issue!!! */
    private final com.fasterxml.jackson.core.JsonToken h2(
    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r9v0 ??, r9v1 ??, r9v18 ??, r9v12 ??, r9v5 ??, r9v3 ??, r9v9 ??, r9v7 ??, r9v10 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r9v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:227)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:222)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:167)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:372)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:306)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:272)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
        */

    private String j2(int i10, int i11, int i12) {
        this.f47059o.t(this.M, i10, this.f47049e - i10);
        char[] m10 = this.f47059o.m();
        int n10 = this.f47059o.n();
        while (true) {
            if (this.f47049e >= this.f47050f && !G1()) {
                I0(": was expecting closing '" + ((char) i12) + "' for name");
            }
            char[] cArr = this.M;
            int i13 = this.f47049e;
            this.f47049e = i13 + 1;
            char c10 = cArr[i13];
            if (c10 <= '\\') {
                if (c10 == '\\') {
                    c10 = s1();
                } else if (c10 <= i12) {
                    if (c10 == i12) {
                        this.f47059o.x(n10);
                        n9.f fVar = this.f47059o;
                        return this.O.k(fVar.o(), fVar.p(), fVar.y(), i11);
                    } else if (c10 < ' ') {
                        b1(c10, "name");
                    }
                }
            }
            i11 = (i11 * 33) + c10;
            int i14 = n10 + 1;
            m10[n10] = c10;
            if (i14 >= m10.length) {
                m10 = this.f47059o.l();
                n10 = 0;
            } else {
                n10 = i14;
            }
        }
    }

    private final JsonToken l2(boolean z10, int i10) {
        int i11;
        char G2;
        boolean z11;
        int i12;
        char G22;
        if (z10) {
            i10++;
        }
        this.f47049e = i10;
        char[] i13 = this.f47059o.i();
        int i14 = 0;
        if (z10) {
            i13[0] = '-';
            i11 = 1;
        } else {
            i11 = 0;
        }
        int i15 = this.f47049e;
        if (i15 < this.f47050f) {
            char[] cArr = this.M;
            this.f47049e = i15 + 1;
            G2 = cArr[i15];
        } else {
            G2 = G2("No digit following minus sign");
        }
        if (G2 == '0') {
            G2 = E2();
        }
        int i16 = 0;
        while (G2 >= '0' && G2 <= '9') {
            i16++;
            if (i11 >= i13.length) {
                i13 = this.f47059o.l();
                i11 = 0;
            }
            int i17 = i11 + 1;
            i13[i11] = G2;
            if (this.f47049e >= this.f47050f && !G1()) {
                G2 = 0;
                i11 = i17;
                z11 = true;
                break;
            }
            char[] cArr2 = this.M;
            int i18 = this.f47049e;
            this.f47049e = i18 + 1;
            G2 = cArr2[i18];
            i11 = i17;
        }
        z11 = false;
        if (i16 == 0) {
            return X1(G2, z10);
        }
        if (G2 == '.') {
            i13[i11] = G2;
            i11++;
            i12 = 0;
            while (true) {
                if (this.f47049e >= this.f47050f && !G1()) {
                    z11 = true;
                    break;
                }
                char[] cArr3 = this.M;
                int i19 = this.f47049e;
                this.f47049e = i19 + 1;
                G2 = cArr3[i19];
                if (G2 < '0' || G2 > '9') {
                    break;
                }
                i12++;
                if (i11 >= i13.length) {
                    i13 = this.f47059o.l();
                    i11 = 0;
                }
                i13[i11] = G2;
                i11++;
            }
            if (i12 == 0) {
                N1(G2, "Decimal point not followed by a digit");
            }
        } else {
            i12 = 0;
        }
        if (G2 == 'e' || G2 == 'E') {
            if (i11 >= i13.length) {
                i13 = this.f47059o.l();
                i11 = 0;
            }
            int i20 = i11 + 1;
            i13[i11] = G2;
            int i21 = this.f47049e;
            if (i21 < this.f47050f) {
                char[] cArr4 = this.M;
                this.f47049e = i21 + 1;
                G22 = cArr4[i21];
            } else {
                G22 = G2("expected a digit for number exponent");
            }
            if (G22 == '-' || G22 == '+') {
                if (i20 >= i13.length) {
                    i13 = this.f47059o.l();
                    i20 = 0;
                }
                int i22 = i20 + 1;
                i13[i20] = G22;
                int i23 = this.f47049e;
                if (i23 < this.f47050f) {
                    char[] cArr5 = this.M;
                    this.f47049e = i23 + 1;
                    G22 = cArr5[i23];
                } else {
                    G22 = G2("expected a digit for number exponent");
                }
                i20 = i22;
            }
            int i24 = 0;
            G2 = G22;
            while (G2 <= '9' && G2 >= '0') {
                i24++;
                if (i20 >= i13.length) {
                    i13 = this.f47059o.l();
                    i20 = 0;
                }
                i11 = i20 + 1;
                i13[i20] = G2;
                if (this.f47049e >= this.f47050f && !G1()) {
                    i14 = i24;
                    z11 = true;
                    break;
                }
                char[] cArr6 = this.M;
                int i25 = this.f47049e;
                this.f47049e = i25 + 1;
                G2 = cArr6[i25];
                i20 = i11;
            }
            i14 = i24;
            i11 = i20;
            if (i14 == 0) {
                N1(G2, "Exponent indicator not followed by a digit");
            }
        }
        if (!z11) {
            this.f47049e--;
            if (this.f47057m.f()) {
                F2(G2);
            }
        }
        this.f47059o.x(i11);
        return O1(z10, i16, i12, i14);
    }

    private final int p2() {
        char c10;
        while (true) {
            if (this.f47049e >= this.f47050f && !G1()) {
                throw b("Unexpected end-of-input within/between " + this.f47057m.c() + " entries");
            }
            char[] cArr = this.M;
            int i10 = this.f47049e;
            int i11 = i10 + 1;
            this.f47049e = i11;
            c10 = cArr[i10];
            if (c10 > ' ') {
                if (c10 == '/') {
                    v2();
                } else if (c10 != '#' || !A2()) {
                    break;
                }
            } else if (c10 < ' ') {
                if (c10 == '\n') {
                    this.f47052h++;
                    this.f47053i = i11;
                } else if (c10 == '\r') {
                    r2();
                } else if (c10 != '\t') {
                    a1(c10);
                }
            }
        }
        return c10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0026, code lost:
        I0(" in a comment");
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002b, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void q2() {
        /*
            r3 = this;
        L0:
            int r0 = r3.f47049e
            int r1 = r3.f47050f
            if (r0 < r1) goto Lc
            boolean r0 = r3.G1()
            if (r0 == 0) goto L26
        Lc:
            char[] r0 = r3.M
            int r1 = r3.f47049e
            int r2 = r1 + 1
            r3.f47049e = r2
            char r0 = r0[r1]
            r1 = 42
            if (r0 > r1) goto L0
            if (r0 != r1) goto L3b
            int r0 = r3.f47050f
            if (r2 < r0) goto L2c
            boolean r0 = r3.G1()
            if (r0 != 0) goto L2c
        L26:
            java.lang.String r0 = " in a comment"
            r3.I0(r0)
            return
        L2c:
            char[] r0 = r3.M
            int r1 = r3.f47049e
            char r0 = r0[r1]
            r2 = 47
            if (r0 != r2) goto L0
            int r1 = r1 + 1
            r3.f47049e = r1
            return
        L3b:
            r1 = 32
            if (r0 >= r1) goto L0
            r1 = 10
            if (r0 != r1) goto L4c
            int r0 = r3.f47052h
            int r0 = r0 + 1
            r3.f47052h = r0
            r3.f47053i = r2
            goto L0
        L4c:
            r1 = 13
            if (r0 != r1) goto L54
            r3.r2()
            goto L0
        L54:
            r1 = 9
            if (r0 == r1) goto L0
            r3.a1(r0)
            goto L0
        */
        throw new UnsupportedOperationException("Method not decompiled: l9.f.q2():void");
    }

    private final int s2() {
        int i10 = this.f47049e;
        if (i10 + 4 >= this.f47050f) {
            return t2(false);
        }
        char[] cArr = this.M;
        char c10 = cArr[i10];
        if (c10 == ':') {
            int i11 = i10 + 1;
            this.f47049e = i11;
            char c11 = cArr[i11];
            if (c11 > ' ') {
                if (c11 != '/' && c11 != '#') {
                    this.f47049e = i11 + 1;
                    return c11;
                }
                return t2(true);
            }
            if (c11 == ' ' || c11 == '\t') {
                int i12 = i11 + 1;
                this.f47049e = i12;
                char c12 = cArr[i12];
                if (c12 > ' ') {
                    if (c12 != '/' && c12 != '#') {
                        this.f47049e = i12 + 1;
                        return c12;
                    }
                    return t2(true);
                }
            }
            return t2(true);
        }
        if (c10 == ' ' || c10 == '\t') {
            int i13 = i10 + 1;
            this.f47049e = i13;
            c10 = cArr[i13];
        }
        if (c10 == ':') {
            int i14 = this.f47049e + 1;
            this.f47049e = i14;
            char c13 = cArr[i14];
            if (c13 > ' ') {
                if (c13 != '/' && c13 != '#') {
                    this.f47049e = i14 + 1;
                    return c13;
                }
                return t2(true);
            }
            if (c13 == ' ' || c13 == '\t') {
                int i15 = i14 + 1;
                this.f47049e = i15;
                char c14 = cArr[i15];
                if (c14 > ' ') {
                    if (c14 != '/' && c14 != '#') {
                        this.f47049e = i15 + 1;
                        return c14;
                    }
                    return t2(true);
                }
            }
            return t2(true);
        }
        return t2(false);
    }

    private final int t2(boolean z10) {
        while (true) {
            if (this.f47049e >= this.f47050f) {
                H1();
            }
            char[] cArr = this.M;
            int i10 = this.f47049e;
            int i11 = i10 + 1;
            this.f47049e = i11;
            char c10 = cArr[i10];
            if (c10 > ' ') {
                if (c10 == '/') {
                    v2();
                } else if (c10 != '#' || !A2()) {
                    if (z10) {
                        return c10;
                    }
                    if (c10 != ':') {
                        if (c10 < ' ') {
                            a1(c10);
                        }
                        X0(c10, "was expecting a colon to separate field name and value");
                    }
                    z10 = true;
                }
            } else if (c10 < ' ') {
                if (c10 == '\n') {
                    this.f47052h++;
                    this.f47053i = i11;
                } else if (c10 == '\r') {
                    r2();
                } else if (c10 != '\t') {
                    a1(c10);
                }
            }
        }
    }

    private final int u2(int i10) {
        if (i10 != 44) {
            X0(i10, "was expecting comma to separate " + this.f47057m.c() + " entries");
        }
        while (true) {
            int i11 = this.f47049e;
            if (i11 < this.f47050f) {
                char[] cArr = this.M;
                int i12 = i11 + 1;
                this.f47049e = i12;
                char c10 = cArr[i11];
                if (c10 > ' ') {
                    if (c10 != '/' && c10 != '#') {
                        return c10;
                    }
                    this.f47049e = i12 - 1;
                    return p2();
                } else if (c10 < ' ') {
                    if (c10 == '\n') {
                        this.f47052h++;
                        this.f47053i = i12;
                    } else if (c10 == '\r') {
                        r2();
                    } else if (c10 != '\t') {
                        a1(c10);
                    }
                }
            } else {
                return p2();
            }
        }
    }

    private void v2() {
        if (!a0(JsonParser.Feature.ALLOW_COMMENTS)) {
            X0(47, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_COMMENTS' not enabled for parser)");
        }
        if (this.f47049e >= this.f47050f && !G1()) {
            I0(" in a comment");
        }
        char[] cArr = this.M;
        int i10 = this.f47049e;
        this.f47049e = i10 + 1;
        char c10 = cArr[i10];
        if (c10 == '/') {
            w2();
        } else if (c10 == '*') {
            q2();
        } else {
            X0(c10, "was expecting either '*' or '/' for a comment");
        }
    }

    private void w2() {
        while (true) {
            if (this.f47049e < this.f47050f || G1()) {
                char[] cArr = this.M;
                int i10 = this.f47049e;
                int i11 = i10 + 1;
                this.f47049e = i11;
                char c10 = cArr[i10];
                if (c10 < ' ') {
                    if (c10 == '\n') {
                        this.f47052h++;
                        this.f47053i = i11;
                        return;
                    } else if (c10 == '\r') {
                        r2();
                        return;
                    } else if (c10 != '\t') {
                        a1(c10);
                    }
                }
            } else {
                return;
            }
        }
    }

    private final int y2() {
        if (this.f47049e >= this.f47050f && !G1()) {
            return t1();
        }
        char[] cArr = this.M;
        int i10 = this.f47049e;
        int i11 = i10 + 1;
        this.f47049e = i11;
        char c10 = cArr[i10];
        if (c10 > ' ') {
            if (c10 != '/' && c10 != '#') {
                return c10;
            }
            this.f47049e = i11 - 1;
            return z2();
        }
        if (c10 != ' ') {
            if (c10 == '\n') {
                this.f47052h++;
                this.f47053i = i11;
            } else if (c10 == '\r') {
                r2();
            } else if (c10 != '\t') {
                a1(c10);
            }
        }
        while (true) {
            int i12 = this.f47049e;
            if (i12 < this.f47050f) {
                char[] cArr2 = this.M;
                int i13 = i12 + 1;
                this.f47049e = i13;
                char c11 = cArr2[i12];
                if (c11 > ' ') {
                    if (c11 != '/' && c11 != '#') {
                        return c11;
                    }
                    this.f47049e = i13 - 1;
                    return z2();
                } else if (c11 != ' ') {
                    if (c11 == '\n') {
                        this.f47052h++;
                        this.f47053i = i13;
                    } else if (c11 == '\r') {
                        r2();
                    } else if (c11 != '\t') {
                        a1(c11);
                    }
                }
            } else {
                return z2();
            }
        }
    }

    private int z2() {
        char c10;
        while (true) {
            if (this.f47049e >= this.f47050f && !G1()) {
                return t1();
            }
            char[] cArr = this.M;
            int i10 = this.f47049e;
            int i11 = i10 + 1;
            this.f47049e = i11;
            c10 = cArr[i10];
            if (c10 > ' ') {
                if (c10 == '/') {
                    v2();
                } else if (c10 != '#' || !A2()) {
                    break;
                }
            } else if (c10 != ' ') {
                if (c10 == '\n') {
                    this.f47052h++;
                    this.f47053i = i11;
                } else if (c10 == '\r') {
                    r2();
                } else if (c10 != '\t') {
                    a1(c10);
                }
            }
        }
        return c10;
    }

    @Override // j9.b
    protected boolean G1() {
        int i10 = this.f47050f;
        long j10 = i10;
        this.f47051g += j10;
        this.f47053i -= i10;
        this.R -= j10;
        Reader reader = this.L;
        if (reader != null) {
            char[] cArr = this.M;
            int read = reader.read(cArr, 0, cArr.length);
            if (read > 0) {
                this.f47049e = 0;
                this.f47050f = read;
                return true;
            }
            f1();
            if (read == 0) {
                throw new IOException("Reader returned 0 characters when trying to read " + this.f47050f);
            }
        }
        return false;
    }

    protected char G2(String str) {
        if (this.f47049e >= this.f47050f && !G1()) {
            I0(str);
        }
        char[] cArr = this.M;
        int i10 = this.f47049e;
        this.f47049e = i10 + 1;
        return cArr[i10];
    }

    protected byte[] S1(com.fasterxml.jackson.core.a aVar) {
        n9.b u12 = u1();
        while (true) {
            if (this.f47049e >= this.f47050f) {
                H1();
            }
            char[] cArr = this.M;
            int i10 = this.f47049e;
            this.f47049e = i10 + 1;
            char c10 = cArr[i10];
            if (c10 > ' ') {
                int d10 = aVar.d(c10);
                if (d10 < 0) {
                    if (c10 == '\"') {
                        return u12.r();
                    }
                    d10 = k1(aVar, c10, 0);
                    if (d10 < 0) {
                        continue;
                    }
                }
                if (this.f47049e >= this.f47050f) {
                    H1();
                }
                char[] cArr2 = this.M;
                int i11 = this.f47049e;
                this.f47049e = i11 + 1;
                char c11 = cArr2[i11];
                int d11 = aVar.d(c11);
                if (d11 < 0) {
                    d11 = k1(aVar, c11, 1);
                }
                int i12 = (d10 << 6) | d11;
                if (this.f47049e >= this.f47050f) {
                    H1();
                }
                char[] cArr3 = this.M;
                int i13 = this.f47049e;
                this.f47049e = i13 + 1;
                char c12 = cArr3[i13];
                int d12 = aVar.d(c12);
                if (d12 < 0) {
                    if (d12 != -2) {
                        if (c12 == '\"' && !aVar.g()) {
                            u12.c(i12 >> 4);
                            return u12.r();
                        }
                        d12 = k1(aVar, c12, 2);
                    }
                    if (d12 == -2) {
                        if (this.f47049e >= this.f47050f) {
                            H1();
                        }
                        char[] cArr4 = this.M;
                        int i14 = this.f47049e;
                        this.f47049e = i14 + 1;
                        char c13 = cArr4[i14];
                        if (aVar.h(c13)) {
                            u12.c(i12 >> 4);
                        } else {
                            throw J1(aVar, c13, 3, "expected padding character '" + aVar.f() + "'");
                        }
                    }
                }
                int i15 = (i12 << 6) | d12;
                if (this.f47049e >= this.f47050f) {
                    H1();
                }
                char[] cArr5 = this.M;
                int i16 = this.f47049e;
                this.f47049e = i16 + 1;
                char c14 = cArr5[i16];
                int d13 = aVar.d(c14);
                if (d13 < 0) {
                    if (d13 != -2) {
                        if (c14 == '\"' && !aVar.g()) {
                            u12.f(i15 >> 2);
                            return u12.r();
                        }
                        d13 = k1(aVar, c14, 3);
                    }
                    if (d13 == -2) {
                        u12.f(i15 >> 2);
                    }
                }
                u12.d((i15 << 6) | d13);
            }
        }
    }

    @Override // j9.c, com.fasterxml.jackson.core.JsonParser
    public final String T() {
        JsonToken jsonToken = this.f47071b;
        if (jsonToken == JsonToken.VALUE_STRING) {
            if (this.Q) {
                this.Q = false;
                T1();
            }
            return this.f47059o.h();
        }
        return V1(jsonToken);
    }

    protected final void T1() {
        int i10 = this.f47049e;
        int i11 = this.f47050f;
        if (i10 < i11) {
            int[] iArr = U;
            int length = iArr.length;
            while (true) {
                char[] cArr = this.M;
                char c10 = cArr[i10];
                if (c10 < length && iArr[c10] != 0) {
                    if (c10 == '\"') {
                        n9.f fVar = this.f47059o;
                        int i12 = this.f47049e;
                        fVar.t(cArr, i12, i10 - i12);
                        this.f47049e = i10 + 1;
                        return;
                    }
                } else {
                    i10++;
                    if (i10 >= i11) {
                        break;
                    }
                }
            }
        }
        n9.f fVar2 = this.f47059o;
        char[] cArr2 = this.M;
        int i13 = this.f47049e;
        fVar2.r(cArr2, i13, i10 - i13);
        this.f47049e = i10;
        U1();
    }

    protected void U1() {
        char[] m10 = this.f47059o.m();
        int n10 = this.f47059o.n();
        int[] iArr = U;
        int length = iArr.length;
        while (true) {
            if (this.f47049e >= this.f47050f && !G1()) {
                I0(": was expecting closing quote for a string value");
            }
            char[] cArr = this.M;
            int i10 = this.f47049e;
            this.f47049e = i10 + 1;
            char c10 = cArr[i10];
            if (c10 < length && iArr[c10] != 0) {
                if (c10 == '\"') {
                    this.f47059o.x(n10);
                    return;
                } else if (c10 == '\\') {
                    c10 = s1();
                } else if (c10 < ' ') {
                    b1(c10, "string value");
                }
            }
            if (n10 >= m10.length) {
                m10 = this.f47059o.l();
                n10 = 0;
            }
            m10[n10] = c10;
            n10++;
        }
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public com.fasterxml.jackson.core.c V() {
        Object k10 = this.f47047c.k();
        if (this.f47071b == JsonToken.FIELD_NAME) {
            return new com.fasterxml.jackson.core.c(k10, -1L, (this.R - 1) + this.f47051g, this.S, this.T);
        }
        return new com.fasterxml.jackson.core.c(k10, -1L, this.f47054j - 1, this.f47055k, this.f47056l);
    }

    protected final String V1(JsonToken jsonToken) {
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

    protected JsonToken W1() {
        char[] i10 = this.f47059o.i();
        int n10 = this.f47059o.n();
        while (true) {
            if (this.f47049e >= this.f47050f && !G1()) {
                I0(": was expecting closing quote for a string value");
            }
            char[] cArr = this.M;
            int i11 = this.f47049e;
            this.f47049e = i11 + 1;
            char c10 = cArr[i11];
            if (c10 <= '\\') {
                if (c10 == '\\') {
                    c10 = s1();
                } else if (c10 <= '\'') {
                    if (c10 == '\'') {
                        this.f47059o.x(n10);
                        return JsonToken.VALUE_STRING;
                    } else if (c10 < ' ') {
                        b1(c10, "string value");
                    }
                }
            }
            if (n10 >= i10.length) {
                i10 = this.f47059o.l();
                n10 = 0;
            }
            i10[n10] = c10;
            n10++;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r9v0 ??, r9v1 ??, r9v5 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    protected com.fasterxml.jackson.core.JsonToken X1(
    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r9v0 ??, r9v1 ??, r9v5 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r9v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:227)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:222)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:167)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:372)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:306)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:272)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
        */

    protected String Y1(int i10) {
        boolean isJavaIdentifierPart;
        if (i10 == 39 && a0(JsonParser.Feature.ALLOW_SINGLE_QUOTES)) {
            return g2();
        }
        if (!a0(JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES)) {
            X0(i10, "was expecting double-quote to start field name");
        }
        int[] h10 = k9.a.h();
        int length = h10.length;
        if (i10 < length) {
            if (h10[i10] == 0) {
                isJavaIdentifierPart = true;
            } else {
                isJavaIdentifierPart = false;
            }
        } else {
            isJavaIdentifierPart = Character.isJavaIdentifierPart((char) i10);
        }
        if (!isJavaIdentifierPart) {
            X0(i10, "was expecting either valid name character (for unquoted name) or double-quote (for quoted) to start field name");
        }
        int i11 = this.f47049e;
        int i12 = this.P;
        int i13 = this.f47050f;
        if (i11 < i13) {
            do {
                char[] cArr = this.M;
                char c10 = cArr[i11];
                if (c10 < length) {
                    if (h10[c10] != 0) {
                        int i14 = this.f47049e - 1;
                        this.f47049e = i11;
                        return this.O.k(cArr, i14, i11 - i14, i12);
                    }
                } else if (!Character.isJavaIdentifierPart(c10)) {
                    int i15 = this.f47049e - 1;
                    this.f47049e = i11;
                    return this.O.k(this.M, i15, i11 - i15, i12);
                }
                i12 = (i12 * 33) + c10;
                i11++;
            } while (i11 < i13);
            this.f47049e = i11;
            return Z1(this.f47049e - 1, i12, h10);
        }
        this.f47049e = i11;
        return Z1(this.f47049e - 1, i12, h10);
    }

    protected JsonToken a2(int i10) {
        if (i10 != 39) {
            if (i10 != 43) {
                if (i10 != 73) {
                    if (i10 == 78) {
                        d2("NaN", 1);
                        if (a0(JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS)) {
                            return P1("NaN", Double.NaN);
                        }
                        C0("Non-standard token 'NaN': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow");
                    }
                } else {
                    d2("Infinity", 1);
                    if (a0(JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS)) {
                        return P1("Infinity", Double.POSITIVE_INFINITY);
                    }
                    C0("Non-standard token 'Infinity': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow");
                }
            } else {
                if (this.f47049e >= this.f47050f && !G1()) {
                    R0();
                }
                char[] cArr = this.M;
                int i11 = this.f47049e;
                this.f47049e = i11 + 1;
                return X1(cArr[i11], false);
            }
        } else if (a0(JsonParser.Feature.ALLOW_SINGLE_QUOTES)) {
            return W1();
        }
        if (Character.isJavaIdentifierStart(i10)) {
            o2("" + ((char) i10), "('true', 'false' or 'null')");
        }
        X0(i10, "expected a valid value (number, String, array, object, 'true', 'false' or 'null')");
        return null;
    }

    @Override // j9.c, com.fasterxml.jackson.core.JsonParser
    public final JsonToken c0() {
        JsonToken jsonToken;
        String Y1;
        JsonToken jsonToken2 = this.f47071b;
        JsonToken jsonToken3 = JsonToken.FIELD_NAME;
        if (jsonToken2 == jsonToken3) {
            return f2();
        }
        this.f47064t = 0;
        if (this.Q) {
            x2();
        }
        int y22 = y2();
        if (y22 < 0) {
            close();
            this.f47071b = null;
            return null;
        }
        this.f47063s = null;
        if (y22 == 93) {
            B2();
            if (!this.f47057m.d()) {
                A1(y22, '}');
            }
            this.f47057m = this.f47057m.h();
            JsonToken jsonToken4 = JsonToken.END_ARRAY;
            this.f47071b = jsonToken4;
            return jsonToken4;
        } else if (y22 == 125) {
            B2();
            if (!this.f47057m.e()) {
                A1(y22, ']');
            }
            this.f47057m = this.f47057m.h();
            JsonToken jsonToken5 = JsonToken.END_OBJECT;
            this.f47071b = jsonToken5;
            return jsonToken5;
        } else {
            if (this.f47057m.l()) {
                y22 = u2(y22);
            }
            boolean e10 = this.f47057m.e();
            if (e10) {
                C2();
                if (y22 == 34) {
                    Y1 = i2();
                } else {
                    Y1 = Y1(y22);
                }
                this.f47057m.q(Y1);
                this.f47071b = jsonToken3;
                y22 = s2();
            }
            B2();
            if (y22 != 34) {
                if (y22 != 45) {
                    if (y22 != 91) {
                        if (y22 != 93) {
                            if (y22 != 102) {
                                if (y22 != 110) {
                                    if (y22 != 116) {
                                        if (y22 != 123) {
                                            if (y22 != 125) {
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
                                                        jsonToken = m2(y22);
                                                        break;
                                                    default:
                                                        jsonToken = a2(y22);
                                                        break;
                                                }
                                            }
                                        } else {
                                            if (!e10) {
                                                this.f47057m = this.f47057m.j(this.f47055k, this.f47056l);
                                            }
                                            jsonToken = JsonToken.START_OBJECT;
                                        }
                                    }
                                    e2();
                                    jsonToken = JsonToken.VALUE_TRUE;
                                } else {
                                    c2();
                                    jsonToken = JsonToken.VALUE_NULL;
                                }
                            } else {
                                b2();
                                jsonToken = JsonToken.VALUE_FALSE;
                            }
                        }
                        X0(y22, "expected a value");
                        e2();
                        jsonToken = JsonToken.VALUE_TRUE;
                    } else {
                        if (!e10) {
                            this.f47057m = this.f47057m.i(this.f47055k, this.f47056l);
                        }
                        jsonToken = JsonToken.START_ARRAY;
                    }
                } else {
                    jsonToken = k2();
                }
            } else {
                this.Q = true;
                jsonToken = JsonToken.VALUE_STRING;
            }
            if (e10) {
                this.f47058n = jsonToken;
                return this.f47071b;
            }
            this.f47071b = jsonToken;
            return jsonToken;
        }
    }

    protected final void d2(String str, int i10) {
        int i11;
        char c10;
        int length = str.length();
        do {
            if (this.f47049e >= this.f47050f && !G1()) {
                n2(str.substring(0, i10));
            }
            if (this.M[this.f47049e] != str.charAt(i10)) {
                n2(str.substring(0, i10));
            }
            i11 = this.f47049e + 1;
            this.f47049e = i11;
            i10++;
        } while (i10 < length);
        if ((i11 < this.f47050f || G1()) && (c10 = this.M[this.f47049e]) >= '0' && c10 != ']' && c10 != '}' && Character.isJavaIdentifierPart(c10)) {
            n2(str.substring(0, i10));
        }
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public byte[] f(com.fasterxml.jackson.core.a aVar) {
        JsonToken jsonToken = this.f47071b;
        if (jsonToken != JsonToken.VALUE_STRING && (jsonToken != JsonToken.VALUE_EMBEDDED_OBJECT || this.f47063s == null)) {
            C0("Current token (" + this.f47071b + ") not VALUE_STRING or VALUE_EMBEDDED_OBJECT, can not access as binary");
        }
        if (this.Q) {
            try {
                this.f47063s = S1(aVar);
                this.Q = false;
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
        if (this.L != null) {
            if (this.f47047c.l() || a0(JsonParser.Feature.AUTO_CLOSE_SOURCE)) {
                this.L.close();
            }
            this.L = null;
        }
    }

    protected String g2() {
        int i10 = this.f47049e;
        int i11 = this.P;
        int i12 = this.f47050f;
        if (i10 < i12) {
            int[] iArr = U;
            int length = iArr.length;
            do {
                char[] cArr = this.M;
                char c10 = cArr[i10];
                if (c10 == '\'') {
                    int i13 = this.f47049e;
                    this.f47049e = i10 + 1;
                    return this.O.k(cArr, i13, i10 - i13, i11);
                } else if (c10 < length && iArr[c10] != 0) {
                    break;
                } else {
                    i11 = (i11 * 33) + c10;
                    i10++;
                }
            } while (i10 < i12);
        }
        int i14 = this.f47049e;
        this.f47049e = i10;
        return j2(i14, i11, 39);
    }

    protected final String i2() {
        int i10 = this.f47049e;
        int i11 = this.P;
        int[] iArr = U;
        while (true) {
            if (i10 >= this.f47050f) {
                break;
            }
            char[] cArr = this.M;
            char c10 = cArr[i10];
            if (c10 < iArr.length && iArr[c10] != 0) {
                if (c10 == '\"') {
                    int i12 = this.f47049e;
                    this.f47049e = i10 + 1;
                    return this.O.k(cArr, i12, i10 - i12, i11);
                }
            } else {
                i11 = (i11 * 33) + c10;
                i10++;
            }
        }
        int i13 = this.f47049e;
        this.f47049e = i10;
        return j2(i13, i11, 34);
    }

    protected final JsonToken k2() {
        int i10 = this.f47049e;
        int i11 = i10 - 1;
        int i12 = this.f47050f;
        if (i10 >= i12) {
            return l2(true, i11);
        }
        int i13 = i10 + 1;
        char c10 = this.M[i10];
        if (c10 <= '9' && c10 >= '0') {
            if (c10 == '0') {
                return l2(true, i11);
            }
            int i14 = 1;
            while (i13 < i12) {
                int i15 = i13 + 1;
                char c11 = this.M[i13];
                if (c11 >= '0' && c11 <= '9') {
                    i14++;
                    i13 = i15;
                } else if (c11 != '.' && c11 != 'e' && c11 != 'E') {
                    int i16 = i15 - 1;
                    this.f47049e = i16;
                    if (this.f47057m.f()) {
                        F2(c11);
                    }
                    this.f47059o.t(this.M, i11, i16 - i11);
                    return R1(true, i14);
                } else {
                    this.f47049e = i15;
                    return h2(c11, i11, i15, true, i14);
                }
            }
            return l2(true, i11);
        }
        this.f47049e = i13;
        return X1(c10, true);
    }

    protected final JsonToken m2(int i10) {
        int i11 = this.f47049e;
        int i12 = i11 - 1;
        int i13 = this.f47050f;
        if (i10 == 48) {
            return l2(false, i12);
        }
        int i14 = 1;
        while (i11 < i13) {
            int i15 = i11 + 1;
            char c10 = this.M[i11];
            if (c10 >= '0' && c10 <= '9') {
                i14++;
                i11 = i15;
            } else if (c10 != '.' && c10 != 'e' && c10 != 'E') {
                int i16 = i15 - 1;
                this.f47049e = i16;
                if (this.f47057m.f()) {
                    F2(c10);
                }
                this.f47059o.t(this.M, i12, i16 - i12);
                return R1(false, i14);
            } else {
                this.f47049e = i15;
                return h2(c10, i12, i15, false, i14);
            }
        }
        this.f47049e = i12;
        return l2(false, i12);
    }

    protected void n2(String str) {
        o2(str, "'null', 'true', 'false' or NaN");
    }

    protected void o2(String str, String str2) {
        StringBuilder sb2 = new StringBuilder(str);
        while (true) {
            if (this.f47049e >= this.f47050f && !G1()) {
                break;
            }
            char c10 = this.M[this.f47049e];
            if (!Character.isJavaIdentifierPart(c10)) {
                break;
            }
            this.f47049e++;
            sb2.append(c10);
        }
        C0("Unrecognized token '" + sb2.toString() + "': was expecting " + str2);
    }

    @Override // com.fasterxml.jackson.core.JsonParser
    public com.fasterxml.jackson.core.c q() {
        return new com.fasterxml.jackson.core.c(this.f47047c.k(), -1L, this.f47051g + this.f47049e, this.f47052h, (this.f47049e - this.f47053i) + 1);
    }

    protected final void r2() {
        if (this.f47049e < this.f47050f || G1()) {
            char[] cArr = this.M;
            int i10 = this.f47049e;
            if (cArr[i10] == '\n') {
                this.f47049e = i10 + 1;
            }
        }
        this.f47052h++;
        this.f47053i = this.f47049e;
    }

    @Override // j9.b
    protected char s1() {
        if (this.f47049e >= this.f47050f && !G1()) {
            I0(" in character escape sequence");
        }
        char[] cArr = this.M;
        int i10 = this.f47049e;
        this.f47049e = i10 + 1;
        char c10 = cArr[i10];
        if (c10 != '\"' && c10 != '/' && c10 != '\\') {
            if (c10 != 'b') {
                if (c10 != 'f') {
                    if (c10 != 'n') {
                        if (c10 != 'r') {
                            if (c10 != 't') {
                                if (c10 != 'u') {
                                    return B0(c10);
                                }
                                int i11 = 0;
                                for (int i12 = 0; i12 < 4; i12++) {
                                    if (this.f47049e >= this.f47050f && !G1()) {
                                        I0(" in character escape sequence");
                                    }
                                    char[] cArr2 = this.M;
                                    int i13 = this.f47049e;
                                    this.f47049e = i13 + 1;
                                    char c11 = cArr2[i13];
                                    int b10 = k9.a.b(c11);
                                    if (b10 < 0) {
                                        X0(c11, "expected a hex-digit for character escape sequence");
                                    }
                                    i11 = (i11 << 4) | b10;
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
        return c10;
    }

    protected final void x2() {
        this.Q = false;
        int i10 = this.f47049e;
        int i11 = this.f47050f;
        char[] cArr = this.M;
        while (true) {
            if (i10 >= i11) {
                this.f47049e = i10;
                if (!G1()) {
                    I0(": was expecting closing quote for a string value");
                }
                i10 = this.f47049e;
                i11 = this.f47050f;
            }
            int i12 = i10 + 1;
            char c10 = cArr[i10];
            if (c10 <= '\\') {
                if (c10 == '\\') {
                    this.f47049e = i12;
                    s1();
                    i10 = this.f47049e;
                    i11 = this.f47050f;
                } else if (c10 <= '\"') {
                    if (c10 == '\"') {
                        this.f47049e = i12;
                        return;
                    } else if (c10 < ' ') {
                        this.f47049e = i12;
                        b1(c10, "string value");
                    }
                }
            }
            i10 = i12;
        }
    }

    @Override // j9.b
    protected void z1() {
        char[] cArr;
        super.z1();
        this.O.s();
        if (this.N && (cArr = this.M) != null) {
            this.M = null;
            this.f47047c.p(cArr);
        }
    }

    public f(k9.b bVar, int i10, Reader reader, com.fasterxml.jackson.core.e eVar, m9.b bVar2) {
        super(bVar, i10);
        this.L = reader;
        this.M = bVar.f();
        this.f47049e = 0;
        this.f47050f = 0;
        this.O = bVar2;
        this.P = bVar2.l();
        this.N = true;
    }
}
